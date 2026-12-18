package com.bytedance.sdk.component.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

/* compiled from: RequestBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class z {
    public abstract u a();

    public abstract void a(com.bytedance.sdk.component.a.a.d dVar) throws IOException;

    public long b() throws IOException {
        return -1L;
    }

    public static z a(u uVar, String str) {
        Charset charset = com.bytedance.sdk.component.a.b.a_.c_.e;
        if (uVar != null && (charset = uVar.a()) == null) {
            charset = com.bytedance.sdk.component.a.b.a_.c_.e;
            uVar = u.a(uVar + "; charset=utf-8");
        }
        return a(uVar, str.getBytes(charset));
    }

    public static z a(u uVar, byte[] bArr) {
        return a(uVar, bArr, 0, bArr.length);
    }

    public static z a(final u uVar, final byte[] bArr, final int i, final int i2) {
        Objects.requireNonNull(bArr, "content == null");
        com.bytedance.sdk.component.a.b.a_.c_.a(bArr.length, i, i2);
        return new z() { // from class: com.bytedance.sdk.component.a.b.z.1
            @Override // com.bytedance.sdk.component.a.b.z
            public u a() {
                return u.this;
            }

            @Override // com.bytedance.sdk.component.a.b.z
            public long b() {
                return i2;
            }

            @Override // com.bytedance.sdk.component.a.b.z
            public void a(com.bytedance.sdk.component.a.a.d dVar) throws IOException {
                ((com.bytedance.sdk.component.a.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.sdk.component.a.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(bArr, i, i2);
            }
        };
    }
}
