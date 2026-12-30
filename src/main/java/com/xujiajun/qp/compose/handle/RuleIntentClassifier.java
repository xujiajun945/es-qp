package com.xujiajun.qp.compose.handle;

import com.xujiajun.qp.model.constant.QueryIntent;
import com.xujiajun.qp.model.dto.LlmIntentDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Set;

@Slf4j
@Component
public class RuleIntentClassifier {

    private static final Set<String> CHITCHAT_EXACT = Set.of(
            "你好", "您好", "在吗", "在不在", "谢谢", "感谢", "再见", "拜拜", "hi", "hello"
    );

    private static final Set<String> POLICY_KEYWORDS = Set.of(
            "退货", "退款", "换货", "运费险", "保修", "质保", "发票", "售后", "无理由"
    );

    private static final Set<String> PRODUCT_SIGNALS = Set.of(
            "手机", "电脑", "笔记本", "耳机", "推荐", "买", "预算", "对比", "哪个好", "华为", "小米", "苹果"
    );

    public Optional<LlmIntentDTO> classify(String query) {
        long start = System.currentTimeMillis();
        if (query == null || query.isBlank()) {
            return Optional.of(new LlmIntentDTO(QueryIntent.CHITCHAT, QueryIntent.CHITCHAT,
                    1.0d, "RuleIntentClassifier", "RULE", System.currentTimeMillis() - start));
        }
        // 1. 清洗
        String lowerCase = query.trim().toLowerCase();
        String regex = lowerCase.replaceAll("[\\p{Punct}\\p{IsPunctuation}\\s]+", "");
        log.info("清洗用户输入完成，cleanQuery={}, regexQuery={}", lowerCase, regex);
        // 2. 闲聊规则（只做精确匹配，绝不用 contains）
        if (CHITCHAT_EXACT.contains(regex)) {
            return Optional.of(new LlmIntentDTO(QueryIntent.CHITCHAT, QueryIntent.CHITCHAT,
                    1.0d, "RuleIntentClassifier", "RULE", System.currentTimeMillis() - start));
        }
        // 3. 售后规则（强特征词 + 互斥词防御 + 长度限制）
        boolean hitPolicy = POLICY_KEYWORDS.stream().anyMatch(lowerCase::contains);
        boolean hasProductSignal = PRODUCT_SIGNALS.stream().anyMatch(lowerCase::contains);
        if (lowerCase.length() <= 25 && hitPolicy && !hasProductSignal) {
            return Optional.of(new LlmIntentDTO(QueryIntent.POLICY_QA, QueryIntent.POLICY_QA,
                    0.95d, "RuleIntentClassifier", "RULE", System.currentTimeMillis() - start));
        }
        return Optional.empty();
    }
}
