package com.bytedance.android.livesdk.gift.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: GameGiftData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {

    @SerializedName("data")
    public C0112a a;

    /* compiled from: GameGiftData.java */
    /* renamed from: com.bytedance.android.livesdk.gift.model.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class C0112a {

        @SerializedName("addend")
        public int a;

        @SerializedName("anchor_rank_best_score")
        public int b;

        @SerializedName("anchor_rank_best_user_name")
        public String c;

        @SerializedName("best_score_self")
        public int d;

        @SerializedName("multiplier")
        public int e;

        @SerializedName("seed")
        public long f;

        @SerializedName("token")
        public String g;

        @SerializedName("rangeMap")
        public List<b> h;
    }

    /* compiled from: GameGiftData.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b {

        @SerializedName("max")
        public int a;

        @SerializedName("min")
        public int b;

        @SerializedName("result")
        public int c;
    }
}
