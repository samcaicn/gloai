package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: MagicGestureActivityMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class cn extends i {

    @SerializedName("status")
    public int a;

    @SerializedName("effect_id")
    public String b;

    @SerializedName("action_type")
    public int c;

    @SerializedName("action_schema")
    public String d;

    @SerializedName("biz_id")
    public String e;

    public cn() {
        this.type = MessageType.MAGIC_GESTURE_ACTIVITY_MESSAGE;
    }
}
