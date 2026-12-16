package com.iflytek.sparkchain.core;

import android.annotation.SuppressLint;
import java.net.URL;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class AiUrl {
    public boolean ssl;
    public String url;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class Builder {
        public String url;
        public boolean ssl = false;
        public int port = 0;

        public AiUrl build() {
            return new AiUrl(this);
        }

        public Builder port(int i) {
            this.port = i;
            return this;
        }

        public Builder ssl(boolean z) {
            this.ssl = z;
            return this;
        }

        public Builder url(String str) {
            this.url = str;
            return this;
        }
    }

    private AiUrl(Builder builder) {
        this.url = builder.url;
        this.ssl = builder.ssl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isSsl() {
        return this.ssl;
    }

    @SuppressLint({"DefaultLocale"})
    public String toJson(String str) {
        URL url = new URL(this.url);
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = new Object[4];
        objArr[0] = url.getHost();
        objArr[1] = url.getPath();
        objArr[2] = url.getProtocol().equals("https") ? "true" : "false";
        objArr[3] = Integer.valueOf(url.getPort() > 0 ? url.getPort() : url.getDefaultPort());
        String format = String.format("{\"host\":\"%s\",\"path\":\"%s\",\"ssl\":%s,\"port\":%d}", objArr);
        sb.append("\"");
        sb.append(str);
        sb.append("\"");
        sb.append(":");
        sb.append(format);
        sb.append("}");
        return sb.toString();
    }
}
