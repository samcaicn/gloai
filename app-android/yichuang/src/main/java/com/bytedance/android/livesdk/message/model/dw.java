package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: RoomImgMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dw extends i {

    @SerializedName("action")
    public long a;

    @SerializedName("bg_img_url")
    public String b;

    @SerializedName("content")
    public String c;

    public dw() {
        this.type = MessageType.ROOM_IMG_MESSAGE;
    }
}
