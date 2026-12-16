package com.bytedance.sdk.component.a.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: ForwardingSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class g implements r {
    private final r a;

    public g(r rVar) {
        r rVar2 = (r) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (rVar2 == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = rVar2;
    }

    @Override // com.bytedance.sdk.component.a.a.r
    public void a_(c cVar, long j) throws IOException {
        this.a.a_(cVar, j);
    }

    @Override // com.bytedance.sdk.component.a.a.r, java.io.Flushable
    public void flush() throws IOException {
        this.a.flush();
    }

    @Override // com.bytedance.sdk.component.a.a.r
    public t a() {
        return this.a.a();
    }

    @Override // com.bytedance.sdk.component.a.a.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.a.toString() + ")";
    }
}
