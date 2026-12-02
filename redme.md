01-aliyun-model-access/          ← 项目根目录
├── pom.xml                      ← Maven 配置文件
└── src/
└── main/
├── java/
│   └── com/size/
│       ├── AliyunApplication.java        ← 启动类（主入口）
│       ├── config/
│       │   └── ChatClientConfig.java     ← 配置 ChatClient
│       ├── controller/
│       │   └── ChatController.java       ← HTTP 接口
│       ├── service/
│       │   └── ChatService.java          ← 业务逻辑
│       ├── model/
│       │   ├── ChatRequest.java          ← 请求体
│       │   ├── ChatResponseDto.java      ← 响应体
│       │   └── ApiError.java             ← 错误响应
│       └── exception/
│           ├── GlobalExceptionHandler.java
│           └── ModelCallException.java
└── resources/
└── application.yml                   ← 配置文件