package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.avframework.livestreamv2.tinyjson.Serialized;
import kotlin.Metadata;

/* compiled from: SwitchParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\b¨\u0006\u001e"}, d2 = {"Lcom/ss/avframework/livestreamv2/sdkparams/SwitchParams;", "", "()V", "imPerfAlarm", "", "getImPerfAlarm", "()Z", "setImPerfAlarm", "(Z)V", "rtsAllowIgnoreBrAdjust", "getRtsAllowIgnoreBrAdjust", "setRtsAllowIgnoreBrAdjust", "rtsEnableDtls", "getRtsEnableDtls", "setRtsEnableDtls", "rtsPushEmptyNode", "getRtsPushEmptyNode", "setRtsPushEmptyNode", "rtsPushReleaseSwitch", "getRtsPushReleaseSwitch", "setRtsPushReleaseSwitch", "rtsStartNoBrAdjustMs", "", "getRtsStartNoBrAdjustMs", "()I", "setRtsStartNoBrAdjustMs", "(I)V", "rtsSupportVideoRtx", "getRtsSupportVideoRtx", "setRtsSupportVideoRtx", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.i.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class SwitchParams {

    @Serialized(name = "rtsSupportVideoRtx")
    private boolean b;

    @Serialized(name = "rtsEnableDtls")
    private boolean c;

    /* renamed from: f, reason: collision with root package name */
    @Serialized(name = "rtsPushReleaseSwitch")
    private boolean f847f;

    /* renamed from: g, reason: collision with root package name */
    @Serialized(name = "rtsPushEmptyNode")
    private boolean f848g;

    @Serialized(name = "IMPerfAlarm")
    private boolean a = true;

    /* renamed from: d, reason: collision with root package name */
    @Serialized(name = "rtsAllowIgnoreBrAdjust")
    private boolean f845d = true;

    /* renamed from: e, reason: collision with root package name */
    @Serialized(name = "rtsStartNoBrAdjustMs")
    private int f846e = 5000;

    /* renamed from: a, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getF845d() {
        return this.f845d;
    }

    /* renamed from: d, reason: from getter */
    public final int getF846e() {
        return this.f846e;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getF847f() {
        return this.f847f;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getF848g() {
        return this.f848g;
    }
}
