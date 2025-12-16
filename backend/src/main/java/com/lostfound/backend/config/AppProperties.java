package com.lostfound.backend.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public class AppProperties {
    private final Upload upload = new Upload();
    private final Auth auth = new Auth();
    private final Bailian bailian = new Bailian();

    public Upload getUpload() {
        return upload;
    }

    public Auth getAuth() {
        return auth;
    }

    public Bailian getBailian() {
        return bailian;
    }

    public static class Upload {
        private String directory = "uploads";

        public String getDirectory() {
            return directory;
        }

        public void setDirectory(String directory) {
            this.directory = directory;
        }
    }

    public static class Auth {
        private String headerName = "x-auth-token";

        public String getHeaderName() {
            return headerName;
        }

        public void setHeaderName(String headerName) {
            this.headerName = headerName;
        }
    }

    public static class Bailian {
        private String baseUrl = "https://dashscope.aliyuncs.com";
        private String apiKey = "";
        private String vlModel = "qwen-vl-plus";
        private int timeoutMs = 20000;

        public String getBaseUrl() {
            return baseUrl;
        }

        public void setBaseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
        }

        public String getApiKey() {
            return apiKey;
        }

        public void setApiKey(String apiKey) {
            this.apiKey = apiKey;
        }

        public String getVlModel() {
            return vlModel;
        }

        public void setVlModel(String vlModel) {
            this.vlModel = vlModel;
        }

        public int getTimeoutMs() {
            return timeoutMs;
        }

        public void setTimeoutMs(int timeoutMs) {
            this.timeoutMs = timeoutMs;
        }
    }
}

