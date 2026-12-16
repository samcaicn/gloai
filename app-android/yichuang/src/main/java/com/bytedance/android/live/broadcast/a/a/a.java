package com.bytedance.android.live.broadcast.a.a;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BroadcastConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("enable_live_audio")
    public boolean f2295a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("enable_live_third_party")
    public boolean f2296b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("enable_live_screenshot")
    public boolean f2297c;

    @SerializedName("toast")
    public C0078a d;

    /* compiled from: BroadcastConfig.java */
    /* renamed from: com.bytedance.android.live.broadcast.a.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class C0078a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("new_anchor")
        public boolean f2298a;
    }

    public boolean equals(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, a.class) && this.f2295a == ((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite")).f2295a && this.f2296b == ((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite")).f2296b && this.f2297c == ((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite")).f2297c;
    }

    public int hashCode() {
        return super.hashCode();
    }
}
