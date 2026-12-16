package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: RoomMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class dy extends i {

    @SerializedName("content")
    String a;

    @SerializedName("supprot_landscape")
    boolean b;

    public dy() {
        this.type = MessageType.ROOM;
    }

    public boolean a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }

    public boolean canText() {
        return !StringUtils.isEmpty(this.a);
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }
}
