package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.avframework.livestreamv2.tinyjson.Serialized;
import kotlin.Metadata;

/* compiled from: NodeOptParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001e\u0010\u0015\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/ss/avframework/livestreamv2/sdkparams/NodeOptParams;", "", "()V", "log", "", "getLog", "()Z", "setLog", "(Z)V", "preparedIp", "getPreparedIp", "setPreparedIp", "rtmp", "", "getRtmp", "()I", "setRtmp", "(I)V", "rtmpq", "getRtmpq", "setRtmpq", "rtmps", "getRtmps", "setRtmps", "strategyNodeOpt", "getStrategyNodeOpt", "setStrategyNodeOpt", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.i.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class NodeOptParams {

    @Serialized(name = "preparedIp")
    private boolean a;

    @Serialized(name = "rtmp")
    private int b = Integer.MAX_VALUE;

    @Serialized(name = "rtmps")
    private int c = Integer.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    @Serialized(name = "rtmpq")
    private int f819d = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    @Serialized(name = "strategyNodeOpt")
    private boolean f820e;

    /* renamed from: f, reason: collision with root package name */
    @Serialized(name = "log")
    private boolean f821f;

    /* renamed from: a, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final int getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final int getF819d() {
        return this.f819d;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getF820e() {
        return this.f820e;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getF821f() {
        return this.f821f;
    }
}
