package com.bytedance.sdk.component.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

/* compiled from: ResponseBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class ab implements Closeable {
    public abstract u a();

    public abstract long b();

    public abstract com.bytedance.sdk.component.a.a.e c();

    public final String d() throws IOException {
        com.bytedance.sdk.component.a.a.e c = c();
        try {
            return c.a(com.bytedance.sdk.component.a.b.a_.c_.a(c, e()));
        } finally {
            com.bytedance.sdk.component.a.b.a_.c_.a(c);
        }
    }

    private Charset e() {
        u a = a();
        return a != null ? a.a(com.bytedance.sdk.component.a.b.a_.c_.e) : com.bytedance.sdk.component.a.b.a_.c_.e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.bytedance.sdk.component.a.b.a_.c_.a(c());
    }

    public static ab a(u uVar, byte[] bArr) {
        return a(uVar, bArr.length, new com.bytedance.sdk.component.a.a.c().c(bArr));
    }

    public static ab a(u uVar, long j, com.bytedance.sdk.component.a.a.e eVar) {
        com.bytedance.sdk.component.a.a.e eVar2 = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Objects.requireNonNull(eVar2, "source == null");
        return new ab(j, eVar2) { // from class: com.bytedance.sdk.component.a.b.ab.1
            final /* synthetic */ long b;
            final /* synthetic */ com.bytedance.sdk.component.a.a.e c;

            {
                this.c = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar2, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            @Override // com.bytedance.sdk.component.a.b.ab
            public u a() {
                return u.this;
            }

            @Override // com.bytedance.sdk.component.a.b.ab
            public long b() {
                return this.b;
            }

            @Override // com.bytedance.sdk.component.a.b.ab
            public com.bytedance.sdk.component.a.a.e c() {
                return this.c;
            }
        };
    }
}
