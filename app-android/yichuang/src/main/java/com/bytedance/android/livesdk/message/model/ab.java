package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: CreateRedPacketMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ab extends i {

    @SerializedName("red_packets")
    public List<Cdo> a;

    public ab() {
        setType(MessageType.CREATE_RED_PACKET);
    }
}
