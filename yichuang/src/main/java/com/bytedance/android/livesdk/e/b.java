package com.bytedance.android.livesdk.ITobTaskMgrProxy;

import com.google.gson.annotations.SerializedName;

/* compiled from: AssetIdMap.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private static int m = 746;
    private static int n = 745;
    private static int o = 744;

    @SerializedName("pk_anim_asset_id")
    private long f = a.a();

    @SerializedName("pk_in_room_anim_asset_id")
    private long g = a.b();

    @SerializedName("pk_wait_icon_id")
    private long h = a.c();

    @SerializedName("pk_match_icon_id")
    private long i = a.d();

    @SerializedName("pk_match_random_id")
    private long j = a.e();

    @SerializedName("interact_ic_waiting_colorful_id")
    public long a = a.k();

    @SerializedName("interact_ic_calling_id")
    public long b = a.h();

    @SerializedName("live_broadcast_task_resource_id")
    public long c = a.f();

    @SerializedName("live_broadcast_first_task_resource_id")
    public long d = a.g();

    @SerializedName("cny_bowl_asset_id")
    private long k = 592;

    @SerializedName("cny_tree_asset_id")
    private long l = 593;

    @SerializedName("pk_animation_new_win")
    private long p = 629;

    @SerializedName("pk_animation_new_lose")
    private long q = 628;

    @SerializedName("pk_animation_new_draw")
    private long r = 627;

    @SerializedName("interact_ic_waiting_id")
    public long e = a.j();

    @SerializedName("interact_waiting")
    private long s = a.i();

    public long a() {
        return this.f;
    }

    public long b() {
        return this.g;
    }

    public long c() {
        this.p = 629L;
        return 629L;
    }

    public long d() {
        this.q = 628L;
        return 628L;
    }

    public long e() {
        this.r = 627L;
        return 627L;
    }
}
