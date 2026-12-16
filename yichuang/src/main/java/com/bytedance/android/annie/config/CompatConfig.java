package com.bytedance.android.annie.config;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CompatConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0005\"\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0005\"\u0004\b\u000b\u0010\u0007R\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0005\"\u0004\b\r\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/annie/config/CompatConfig;", "", "()V", "isDigHoleScreen", "", "()Z", "setDigHoleScreen", "(Z)V", "isDouyinLightMode", "setDouyinLightMode", "isPad", "setPad", "isVsFullScreen", "setVsFullScreen", "liveSDKVersion", "", "getLiveSDKVersion", "()Ljava/lang/String;", "setLiveSDKVersion", "(Ljava/lang/String;)V", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CompatConfig {

    /* renamed from: a, reason: collision with root package name */
    private boolean f979a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f980b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f981c;
    private String d = "";
    private boolean e;

    /* renamed from: a, reason: from getter */
    public final boolean getF979a() {
        return this.f979a;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getF980b() {
        return this.f980b;
    }

    public final void a(boolean z) {
        this.f981c = z;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getF981c() {
        return this.f981c;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.d = str;
    }

    /* renamed from: d, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getE() {
        return this.e;
    }
}
