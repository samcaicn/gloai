package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: PopularCardResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {

    @SerializedName("total")
    private long a;

    @SerializedName("total_enter_number")
    private long b;

    @SerializedName("cards")
    private List<a> c;

    public List<a> a() {
        return this.c;
    }

    /* compiled from: PopularCardResponse.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a {

        @SerializedName(ILiveRoomPlayFragment.EXTRA_CARD_ID)
        private long a;

        @SerializedName(IPerformanceManager.Params.room_id)
        private long b;

        @SerializedName(Api.KEY_USER_ID)
        private long c;

        @SerializedName("start_time")
        private long d;

        @SerializedName("end_time")
        private long e;

        @SerializedName("amount")
        private int f;

        @SerializedName("enter_number")
        private int g;

        @SerializedName("status")
        private int h;

        public long a() {
            return this.e;
        }

        public int b() {
            return this.h;
        }
    }
}
