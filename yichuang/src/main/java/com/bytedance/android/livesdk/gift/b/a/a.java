package com.bytedance.android.livesdk.gift.b.a;

import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;

/* compiled from: FreeCellData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {

    @SerializedName("gift_id")
    public long a;

    @SerializedName("time_now_ms")
    public long b;

    @SerializedName("time_start_ms")
    public long c;

    @SerializedName("time_freeze_end_ms")
    public long d;

    @SerializedName("time_double_end_ms")
    public long e;

    @SerializedName("time_end_ms")
    public long f;

    @SerializedName("free_cell_length")
    public long g;

    @SerializedName("is_freeze")
    public boolean h;

    @SerializedName("is_double")
    public boolean i;

    @SerializedName("contribute_most_user")
    public User j;

    @SerializedName("contribute_most_coins")
    public long k;

    @SerializedName("distance_from_previous_one")
    public long l;

    @SerializedName("index_in_day_ranklist")
    public long m;
}
