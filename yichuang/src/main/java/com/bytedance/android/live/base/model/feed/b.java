package com.bytedance.android.live.base.model.feed;

import com.google.gson.annotations.SerializedName;

/* compiled from: FeedPreloadConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("live_feed_preload_style_one")
    private int f2196a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("live_feed_preload_style_two")
    private int f2197b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("live_feed_preload_in_room")
    private int f2198c;

    @SerializedName("live_feed_preload_new_feed")
    private int d = 2;

    public int a() {
        return this.f2196a;
    }

    public int b() {
        return (this.f2197b - 1) * 2;
    }

    public int c() {
        return this.f2198c;
    }
}
