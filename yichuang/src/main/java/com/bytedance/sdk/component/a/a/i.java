package com.bytedance.sdk.component.a.a;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: ForwardingTimeout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i extends t {
    private t a;

    public i(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = tVar;
    }

    public final t a() {
        return this.a;
    }

    public final i a(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = tVar;
        return this;
    }

    @Override // com.bytedance.sdk.component.a.a.t
    public t a(long j, TimeUnit timeUnit) {
        return this.a.a(j, timeUnit);
    }

    @Override // com.bytedance.sdk.component.a.a.t
    public long S_() {
        return this.a.S_();
    }

    @Override // com.bytedance.sdk.component.a.a.t
    public boolean c() {
        return this.a.c();
    }

    @Override // com.bytedance.sdk.component.a.a.t
    public long T_() {
        return this.a.T_();
    }

    @Override // com.bytedance.sdk.component.a.a.t
    public t a(long j) {
        return this.a.a(j);
    }

    @Override // com.bytedance.sdk.component.a.a.t
    public t e() {
        return this.a.e();
    }

    @Override // com.bytedance.sdk.component.a.a.t
    public t f() {
        return this.a.f();
    }

    @Override // com.bytedance.sdk.component.a.a.t
    public void g() throws IOException {
        this.a.g();
    }
}
