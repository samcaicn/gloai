package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: ShortTouchAreaMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class eh extends i {

    @SerializedName("message_type")
    public int a;

    @SerializedName("short_touch_area_data")
    public com.bytedance.android.live.base.model.f b;

    public eh() {
        this.type = MessageType.SHORT_TOUCH_AREA_MESSAGE;
    }
}
