package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.avframework.livestreamv2.tinyjson.Serialized;
import kotlin.Metadata;

/* compiled from: CommonParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/ss/avframework/livestreamv2/sdkparams/CommonParams;", "", "()V", "enableProtocolDegrade", "", "getEnableProtocolDegrade", "()Z", "setEnableProtocolDegrade", "(Z)V", "rtsHttpPort", "", "getRtsHttpPort", "()I", "setRtsHttpPort", "(I)V", "sessionId", "", "getSessionId", "()Ljava/lang/String;", "setSessionId", "(Ljava/lang/String;)V", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.i.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class CommonParams {

    @Serialized(name = "sessionId")
    private String a = "";

    @Serialized(name = "enableProtocolDegrade")
    private boolean b = true;

    @Serialized(name = "rtsHttpPort")
    private int c;

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final int getC() {
        return this.c;
    }
}
