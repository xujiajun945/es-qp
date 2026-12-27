package com.xujiajun.qp.model;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.xujiajun.qp.model.constant.SortIntent;

import java.util.List;

public record ProductExtractResult(

        @JsonPropertyDescription("商品类目，未提及为 null")
        String category,

        @JsonPropertyDescription("正向偏好品牌列表，未提及返回空列表 []")
        List<String> brands,

        @JsonPropertyDescription("否定排除品牌列表（如“不要苹果”），未提及返回 []")
        List<String> excludeBrands,

        @JsonPropertyDescription("最低预算（元），未提及为 null")
        Integer minPrice,

        @JsonPropertyDescription("最高预算（元），未提及为 null")
        Integer maxPrice,

        @JsonPropertyDescription("核心属性/卖点标签（如“轻薄”、“续航长”、“拍照好”），未提及返回 []")
        List<String> tags,

        @JsonPropertyDescription("排序意图：DEFAULT(默认), PRICE_ASC(便宜/性价比), PRICE_DESC(高端/贵), SALES_DESC(热销/销量高)")
        SortIntent sortIntent
) {
        public ProductExtractResult {
                brands = brands != null ? brands : List.of();
                excludeBrands = excludeBrands != null ? excludeBrands : List.of();
                tags = tags != null ? tags : List.of();
                sortIntent = sortIntent != null ? sortIntent : SortIntent.DEFAULT;
        }

        public static ProductExtractResult empty() {
            return new ProductExtractResult(null,
                    List.of(),
                    List.of(),
                    null,
                    null,
                    List.of(),
                    SortIntent.DEFAULT);
        }
}
