package com.bytedance.sdk.component.a.b.a.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.a.g;
import com.bytedance.sdk.component.a.a.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: FaultHidingSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class e extends g {
    private boolean a;

    public void a(IOException iOException) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(r rVar) {
        super((r) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.sdk.component.a.a.g, com.bytedance.sdk.component.a.a.r
    public void a_(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
        if (this.a) {
            cVar.h(j);
            return;
        }
        try {
            super.a_(cVar, j);
        } catch (IOException e) {
            this.a = true;
            a(e);
        }
    }

    @Override // com.bytedance.sdk.component.a.a.g, com.bytedance.sdk.component.a.a.r, java.io.Flushable
    public void flush() throws IOException {
        if (this.a) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.a = true;
            a(e);
        }
    }

    @Override // com.bytedance.sdk.component.a.a.g, com.bytedance.sdk.component.a.a.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.a) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.a = true;
            a(e);
        }
    }
}
