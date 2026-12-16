package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: LinkMicBattleTaskMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bw extends i {

    @SerializedName("extra")
    public a a;

    /* compiled from: LinkMicBattleTaskMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("content")
        public String a;
    }

    public bw() {
        setType(MessageType.LINK_MIC_BATTLE_TASK);
    }
}
