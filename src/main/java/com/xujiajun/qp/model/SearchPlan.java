package com.xujiajun.qp.model;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.xujiajun.qp.model.constant.SortIntent;

import java.util.List;

public record SearchPlan(
        @JsonPropertyDescription("""
                提纯后的核心语义检索词，仅保留品类、场景与卖点描述，必须剔除价格区间、否定排除品牌、排序词等噪声；
                例如：'适合出差办公 续航长 轻薄笔记本'
                """)
        String semanticQuery,

        @JsonPropertyDescription("商品类目，未提及为 null")
        String category,

        @JsonPropertyDescription("正向偏好品牌列表（已归一化，如 Apple），未提及返回 []")
        List<String> brands,

        @JsonPropertyDescription("否定排除品牌列表，未提及返回 []")
        List<String> excludeBrands,

        @JsonPropertyDescription("最低预算（元），未提及为 null")
        Integer minPrice,

        @JsonPropertyDescription("最高预算（元），未提及为 null")
        Integer maxPrice,

        @JsonPropertyDescription("核心卖点标签列表，未提及返回 []")
        List<String> tags,

        @JsonPropertyDescription("排序意图：DEFAULT / PRICE_ASC / PRICE_DESC / SALES_DESC")
        SortIntent sortIntent
) {

    public SearchPlan {
        semanticQuery = semanticQuery != null ? semanticQuery : "";
        brands = brands != null ? brands : List.of();
        excludeBrands = excludeBrands != null ? excludeBrands : List.of();
        tags = tags != null ? tags : List.of();
        sortIntent = sortIntent != null ? sortIntent : SortIntent.DEFAULT;
    }

    public static SearchPlan fallback(String fallbackQuery) {
        return new SearchPlan(fallbackQuery, null,
                List.of(), List.of(), null, null, List.of(), SortIntent.DEFAULT);
    }
}
