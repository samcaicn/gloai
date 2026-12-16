package com.facebook.common.f;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: PooledByteStreams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l {
    private final int a;
    private final a b;

    public l(a aVar) {
        this((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 16384);
    }

    public l(a aVar, int i) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(i > 0);
        this.a = i;
        this.b = aVar2;
    }

    public long a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] a = this.b.a(this.a);
        long j = 0;
        while (true) {
            try {
                int read = inputStream.read(a, 0, this.a);
                if (read == -1) {
                    return j;
                }
                outputStream.write(a, 0, read);
                j += read;
            } finally {
                this.b.a((a) a);
            }
        }
    }
}
