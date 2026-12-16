package com.bytedance.android.livesdkapi.message;

import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextPiecePatternRef {

    @SerializedName("default_pattern")
    String defaultPattern;

    @SerializedName(Api.KEY_ENCRYPT_RESP_KEY)
    String key;

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public String getDefaultPattern() {
        return this.defaultPattern;
    }

    public void setDefaultPattern(String str) {
        this.defaultPattern = str;
    }
}
