package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.avframework.livestreamv2.tinyjson.Serialized;
import kotlin.Metadata;

/* compiled from: EncStrategyConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/ss/avframework/livestreamv2/sdkparams/EncStrategyConfig;", "", "()V", "bitrateRatios", "", "getBitrateRatios", "()Ljava/lang/String;", "setBitrateRatios", "(Ljava/lang/String;)V", "categoryParams", "getCategoryParams", "setCategoryParams", "fpsRatios", "getFpsRatios", "setFpsRatios", "qualityMode", "", "getQualityMode", "()I", "setQualityMode", "(I)V", "strategyAdjustMode", "getStrategyAdjustMode", "setStrategyAdjustMode", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.i.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EncStrategyConfig {

    @Serialized(name = "qulity_mode")
    private int a;

    @Serialized(name = "strategy_adjust_mode")
    private int b = 1;

    @Serialized(name = "category_params")
    private String c = "";

    /* renamed from: d, reason: collision with root package name */
    @Serialized(name = "bitrate_ratios")
    private String f809d = "";

    /* renamed from: e, reason: collision with root package name */
    @Serialized(name = "fps_ratios")
    private String f810e = "";

    /* renamed from: a, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final String getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final String getF809d() {
        return this.f809d;
    }

    /* renamed from: e, reason: from getter */
    public final String getF810e() {
        return this.f810e;
    }
}
