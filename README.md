# 元局 · 解盘后端

紫微斗数排盘与 AI 解盘服务（Spring Boot）。排盘在本地确定性完成，解盘环节把排盘结果投影成结构化入参，交给本机 Ollama 上的 S22 模型生成 16 字段 JSON。

配套项目：

- 解盘模型（GGUF + Modelfile）：[mllmm-open-source-s22-model](https://github.com/mango91Ei/mllmm-open-source-s22-model)
- 移动端 H5：[mllmm-open-source-mobile-web](https://github.com/mango91Ei/mllmm-open-source-mobile-web)
- 训练工程：[mllmm-open-source-psa-train](https://github.com/mango91Ei/mllmm-open-source-psa-train)
- S22 模型 20 份完整入参出参：[docs/s22-io-samples-20.md](docs/s22-io-samples-20.md)

在线演示：[元局奇门](http://39.105.88.194/qm/) - [元局紫微](http://39.105.88.194/psa/) - [网页版](http://39.105.88.194/web/)。演示站只放了界面和排盘交互，没有解盘模型；本地按下面的步骤起服务，就能用到完整解盘。

## 启动

需要 JDK 8+、Maven 3+，以及本机 Ollama 里已导入 `wh-ai-psa:latest` 模型（导入方法见模型仓库 README）。

```bash
# 开发运行
mvn spring-boot:run

# 或打包运行
mvn -DskipTests package
java -jar target/mllmm-open-source-backend-psa-0.0.1-SNAPSHOT.jar
```

服务默认监听 `19001`，接口文档在 `http://localhost:19001/doc.html`。

## 配置

配置文件是 `src/main/resources/application.yml`：

| 配置项 | 默认值 | 说明 |
|---|---|---|
| `server.port` | `19001` | 服务端口 |
| `ollama.url` | `http://127.0.0.1:11434/api/chat` | Ollama 对话接口 |
| `ollama.model` | `wh-ai-psa:latest` | 解盘模型 |
| `ollama.num-predict` | `4096` | 最大生成长度 |
| `ollama.temperature` / `top-p` | `0` / `1` | 贪心解码，同一命盘结果固定 |
| `crypto.aes.key` | 演示值 | 通信 AES 密钥 |
| `ratelimit.*` | 见配置文件 | 接口限流 |

`crypto.aes.key` 要和移动端 `src/utils/aes.js` 里的 `DEFAULT_KEY` 一致，否则请求解不开。仓库里前后端两份都是演示值，上线前请一并替换，后端建议从环境变量读取：

```yaml
crypto:
  aes:
    key: ${PSA_AES_KEY}
```

```bash
PSA_AES_KEY=你的密钥 mvn spring-boot:run
```

系统码同理：后端 `GlobalCons.SYS_CODE` 和前端的 `SYS_CODE`（加密后的系统码）是配套的，更换时两处一起改。

## 接口

| 方法 | 路径 | 功能 |
|---|---|---|
| POST | `/api/psa/arrange` | 紫微斗数排盘 |
| POST | `/api/psa/arrangeInModel` | 排盘并生成模型入参 |
| POST | `/api/psa/analyze` | 调用模型生成解盘文本 |

请求体使用 AES 加密（ECB / PKCS5Padding），字段定义见 `BaseEncryptedDto` 和前端 `utils/aes.js`。

排盘覆盖十四主星、四化、十二宫、子午流注和时辰经络，全部由本地规则计算；工程上做了接口限流、统一异常处理和 Knife4j 文档。技术栈：Java 8+、Spring Boot 2.7.12、Maven、Knife4j 4.1.0。

## 目录

```
src/main/java/com/mllmm/opensource/api/
├── ollama/        # Ollama 客户端与解盘 controller / service
├── psa/           # 排盘常量、PO / VO、排盘 controller
├── config/        # CORS、缓存、HTTP 客户端、OllamaProperties
├── error/         # 全局异常处理
├── base/          # 加密 DTO 基类
└── utils/         # 加解密、系统码、常量
```

## 许可

Apache License 2.0，详见 [LICENSE](LICENSE)。项目仅供传统文化研究与学习，不构成任何命理决策、投资、医疗或人生建议。
