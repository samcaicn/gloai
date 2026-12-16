package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: PopularCardMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class da extends i {

    @SerializedName("popular_card_info")
    a a;

    public da() {
        this.type = MessageType.POPULAR_CARD_MESSAGE;
    }

    public a a() {
        return this.a;
    }

    /* compiled from: PopularCardMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("status")
        int a;

        @SerializedName("start_time")
        long b;

        @SerializedName("end_time")
        long c;

        @SerializedName("enter_number")
        int d;

        public int a() {
            return this.a;
        }

        public long b() {
            return this.c;
        }
    }
}
