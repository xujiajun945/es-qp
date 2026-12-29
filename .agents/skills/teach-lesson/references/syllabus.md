# 智能搜索增强 RAG 系统（Java + ES + Query Parsing）课程大纲

## 项目定位与技术选型
- **实战业务场景**：电商智能搜索 + 导购/售后知识库助手（融合版）
  - 兼顾**结构化商品检索**（品牌、类目、价格区间、属性过滤、排序、否定词）与**非结构化知识库问答**（商品深度评测、售后退换货政策）。
- **核心技术栈**：
  - 后端框架：Java 17/21 + Spring Boot 4.x
  - AI 框架：Spring AI 2.x（`ChatClient` / `StructuredOutput` / `EmbeddingModel` / `Advisors` / `MCP`）
  - 大模型接入：Google AI Studio（Gemini API 免费层：Chat + Embedding）
  - 搜索引擎：Elasticsearch 9.5.7（官方 ES Java Client 亲手写混合检索 DSL）
  - 可选加餐中间件：MySQL 8.4 + Canal / RocketMQ（增量同步向量化）+ Valkey（会话记忆与语义缓存）

---

## 课前热身
- [x] **第 0 课：AI Coding 工程化——用 Rules & Skills 定制你的专属 AI 导师**
  - 知识点：Rules（Always-on）vs Skills（渐进式披露）、目录规范、敏感信息隔离。

---

## 第一阶段：基建与大模型接入（打通 P0）
> **阶段目标**：用 Spring Boot 4 + Spring AI 2 跑通 Google AI Studio（Gemini API），掌握大模型核心参数、流式输出与结构化输出。

- [x] **第 1 课：项目初始化与大模型最小接入**
  - 知识点：Spring Boot 4 + Spring AI 2.x 依赖与配置、代理配置（访问 Gemini API）、`ChatClient` 核心抽象、大模型核心参数（Temperature / Top-P / Token / Context Window）、同步调用 vs **SSE 流式输出**。
- [x] **第 2 课：Prompt 工程与结构化输出（Structured Output）** 🔥 **重点**
  - 知识点：System / User / Few-Shot Prompt 设计、JSON Schema 约束、使用 Spring AI `StructuredOutputConverter` / `.entity(Class)` 让大模型稳定输出可反序列化的 Java Record/POJO（这是后续 Query Parsing 的地基）。
- [x] **【阶段一考核】**：概念问答 + 实战小测（编写一个带流式输出和结构化商品标签提取接口的 Spring Boot Demo）。

---

## 第二阶段：Query Parsing 核心实战（核心亮点）
> **阶段目标**：掌握生产级搜索系统“查询理解（Query Understanding）”的分层架构，把模糊的自然语言转化为精准的检索意图与结构化查询指令。

- [x] **第 3 课：Query Parsing 架构设计与意图路由（Intent Routing）** 🔥 **核心重点**
  - 知识点：什么是 Query Parsing、规则/词典/传统 NLP 与 LLM 的分工边界（为什么不能全靠 LLM）、电商常见意图分类（搜商品 / 问售后政策 / 商品对比 / 闲聊）、基于路由的请求分发设计。
- [ ] **第 4 课：多轮对话改写与结构化条件抽取（Self-Querying）** 🔥 **核心重点**
  - 知识点：多轮会话指代消解（结合 Valkey 存储短期会话历史）、Query 拆解与同义词归一化、从自然语言抽取 `SearchPlan`（品牌/类目 Filter、价格 Range、否定条件 `must_not`、排序意图 Sort + 核心语义 Query）。
- [ ] **【阶段二考核】**：给定 10 条复杂电商自然语言 Query（含否定词、区间、多轮指代、政策问答），验证你的 Query Parser 意图路由准确率和结构化抽取正确率。

---

## 第三阶段：ES 9.x 混合检索与 RAG 全链路（核心竞争力 P1）
> **阶段目标**：不依赖框架黑盒，亲手基于 ES 9.5.7 搭建商品混合检索 + 文档 RAG 问答全链路，并掌握从“粗排召回”到“精排防幻觉”的调优方法。

- [ ] **第 5 课：文档解析、切片（Chunking）与 Embedding 向量化** 🔥 **重点**
  - 知识点：Embedding 向量原理与余弦相似度、为什么“切片决定 RAG 下限”、常见切片策略（固定长度、按标题/段落、Overlap 重叠窗口）、用 Gemini Embedding 模型批量向量化并写入 ES。
- [ ] **第 6 课：ES 9.x 向量索引设计与混合检索实战** 🔥 **核心重点**
  - 知识点：ES `dense_vector` 与 HNSW 参数原理（`m`、`ef_construction`、量化选项）、商品索引与知识库索引 Mapping 设计、使用 ES Java Client 亲手组装 **Filter + BM25 + KNN 向量检索**、**RRF（倒数排名融合）** 原理与实现。
- [ ] **第 7 课：Rerank 精排与防幻觉 RAG 生成** 🔥 **重点**
  - 知识点：Bi-Encoder（Embedding 粗排）vs Cross-Encoder（Rerank 精排）的本质区别、轻量 Rerank 接入方案、RAG 上下文组装技巧、防幻觉 System Prompt 设计、输出带 `[来源编号]` 引用的 SSE 流式回答。
- [ ] **【阶段三考核】**：端到端打通“提问 → Query Parsing → ES 混合检索 / RAG → 带引用流式生成”，并完成 3 类典型场景（复杂条件搜商品、售后政策问答、库中无答案时的拒答防幻觉）的验收演示。

---

## 第四阶段：工程化、评测与进阶拓展（资深后端壁垒 P2）
> **阶段目标**：从“能跑 Demo”迈向“生产可用”，建立量化评测体系、可观测性监控、安全防护与 Agent/MCP 扩展能力。

- [ ] **第 8 课：RAG 与检索效果评测体系（Evals）** 🔥 **重点**
  - 知识点：告别“凭感觉调 Prompt”——构建 Golden Dataset（黄金评测集）、计算检索指标（Recall@K、MRR、NDCG）、用 **LLM-as-a-Judge** 自动化评估忠实度（Faithfulness）与相关性（Relevance）。
- [ ] **第 9 课：生产级治理：拦截器、Token 监控、缓存与安全兜底**
  - 知识点：Spring AI `Advisors` 拦截器链、Token 消耗与延迟统计、超时/熔断降级、Prompt 注入基础防护、基于 Valkey 的语义缓存思路。
- [ ] **第 10 课（拓展）：封装 MCP Server & `pgvector` 快速对比**
  - 知识点：MCP（Model Context Protocol）核心概念，把你的商品搜索/知识库能力封装为标准 MCP Server 供外部 Agent 调用；快速体验 `pgvector` 并总结 ES vs PG 向量选型边界。
- [ ] **【阶段四终极考核】**：输出一份完整的检索评测对比报告（纯 BM25 vs 纯向量 vs Query Parsing + 混合检索）+ 系统架构复盘问答（模拟高级 Java AI 工程面试）。

---

## 生产级可选加餐（主线打通后按需升级）
- [ ] **加餐 1：L2 规则引擎生产级升级（责任链 + AC 自动机 + Nacos 3.2.4 词典热更新）**
  - 知识点：用责任链模式重构可插拔规则链（空值/闲聊/SKU编码/售后互斥规则）、引入 `aho-corasick` 实现万级词典 `O(n)` 匹配与实体预标注、接入远程 Nacos 配置中心 + `volatile` 双缓冲实现词典无锁热更新，并用阶段四评测集量化对比规则拦截率、误杀率与耗时收益。
- [ ] **加餐 2：MySQL + Canal / RocketMQ 实时增量同步向量化入库**
  - 知识点：结合远程虚拟机的 MySQL 8.4、Canal 1.1.8 与 RocketMQ 5.5.1，搭建商品主数据变更 → 异步向量化 → ES 9.5 实时更新的生产级数据管道。
