package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.avframework.livestreamv2.tinyjson.Serialized;
import kotlin.Metadata;

/* compiled from: ReconnectConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006!"}, d2 = {"Lcom/ss/avframework/livestreamv2/sdkparams/ReconnectConfig;", "", "()V", "allMaxTimeout", "", "getAllMaxTimeout", "()I", "setAllMaxTimeout", "(I)V", "disableTrace", "getDisableTrace", "setDisableTrace", "maxDelayTime", "getMaxDelayTime", "setMaxDelayTime", "onceMaxTimeout", "getOnceMaxTimeout", "setOnceMaxTimeout", "retryIncreaseRatio", "", "getRetryIncreaseRatio", "()D", "setRetryIncreaseRatio", "(D)V", "retryInitialTime", "getRetryInitialTime", "setRetryInitialTime", "triggerUrlSelectRetryCount", "getTriggerUrlSelectRetryCount", "setTriggerUrlSelectRetryCount", "version", "getVersion", "setVersion", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.i.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ReconnectConfig {

    @Serialized(name = "version")
    private int a = 1;

    @Serialized(name = "retryInitialTime")
    private int b = 1;

    @Serialized(name = "retryIncreaseRatio")
    private double c = 0.8d;

    /* renamed from: d, reason: collision with root package name */
    @Serialized(name = "maxDelayTime")
    private int f834d = 8;

    /* renamed from: e, reason: collision with root package name */
    @Serialized(name = "onceMaxTimeout")
    private int f835e = 10;

    /* renamed from: f, reason: collision with root package name */
    @Serialized(name = "allMaxTimeout")
    private int f836f = 180;

    /* renamed from: g, reason: collision with root package name */
    @Serialized(name = "triggerUrlSelectRetryCount")
    private int f837g = 5;

    @Serialized(name = "disableTrace")
    private int h;

    /* renamed from: a, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final double getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final int getF834d() {
        return this.f834d;
    }

    /* renamed from: e, reason: from getter */
    public final int getF835e() {
        return this.f835e;
    }

    /* renamed from: f, reason: from getter */
    public final int getF836f() {
        return this.f836f;
    }

    /* renamed from: g, reason: from getter */
    public final int getF837g() {
        return this.f837g;
    }

    /* renamed from: h, reason: from getter */
    public final int getH() {
        return this.h;
    }
}
