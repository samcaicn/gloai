package com.bytedance.android.annie.resource;

import com.bytedance.geckox.statistic.IStatisticMonitor;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnnieGeckoConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/annie/resource/AnnieGeckoConfig;", "", "()V", "accessKey", "", "getAccessKey", "()Ljava/lang/String;", "setAccessKey", "(Ljava/lang/String;)V", "group", "getGroup", "setGroup", "statisticMonitor", "Lcom/bytedance/geckox/statistic/IStatisticMonitor;", "getStatisticMonitor", "()Lcom/bytedance/geckox/statistic/IStatisticMonitor;", "setStatisticMonitor", "(Lcom/bytedance/geckox/statistic/IStatisticMonitor;)V", "useGeckoApiV4", "", "getUseGeckoApiV4", "()Z", "setUseGeckoApiV4", "(Z)V", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.h.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieGeckoConfig {

    /* renamed from: a, reason: collision with root package name */
    private IStatisticMonitor f1507a;

    /* renamed from: b, reason: collision with root package name */
    private String f1508b = "default";

    /* renamed from: c, reason: collision with root package name */
    private boolean f1509c = true;
    private String d = "";

    /* renamed from: a, reason: from getter */
    public final IStatisticMonitor getF1507a() {
        return this.f1507a;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.f1508b = str;
    }

    /* renamed from: b, reason: from getter */
    public final String getF1508b() {
        return this.f1508b;
    }

    public final void a(boolean z) {
        this.f1509c = z;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getF1509c() {
        return this.f1509c;
    }

    /* renamed from: d, reason: from getter */
    public final String getD() {
        return this.d;
    }
}
