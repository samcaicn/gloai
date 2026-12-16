package com.bytedance.android.livesdkapi.message;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MessageJsonPassThroughModel {

    @SerializedName("method")
    public String method;

    @SerializedName("json_msg")
    public JsonObject msg;

    public MessageJsonPassThroughModel(String str, JsonObject jsonObject) {
        this.method = str;
        this.msg = jsonObject;
    }
}
