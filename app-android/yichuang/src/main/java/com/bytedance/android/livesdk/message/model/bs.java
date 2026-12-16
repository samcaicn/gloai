package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: LinkMicBattleModeMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bs extends i {

    @SerializedName("mode")
    public int a;

    @SerializedName("steal_tower_data")
    public a b;

    @SerializedName("now")
    public long c;

    /* compiled from: LinkMicBattleModeMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("start_time")
        public long a;

        @SerializedName("finish_time")
        public long b;

        @SerializedName("duration")
        public int c;

        @SerializedName("open_score")
        public int d;

        @SerializedName("target_score")
        public int e;

        @SerializedName("attacker_id")
        public String f;

        @SerializedName("finish")
        public boolean g;

        @SerializedName("win")
        public int h;

        @SerializedName("trigger_time")
        public int i;

        @SerializedName("count")
        public int j;
    }

    public bs() {
        this.type = MessageType.BATTLE_MODE;
    }
}
