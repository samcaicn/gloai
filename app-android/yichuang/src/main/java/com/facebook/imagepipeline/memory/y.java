package com.facebook.imagepipeline.memory;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: MemoryPooledByteBufferOutputStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class y extends com.facebook.common.f.k {
    private final u a;
    private com.facebook.common.g.a<t> b;
    private int c;

    public y(u uVar) {
        this(uVar, uVar.f());
    }

    public y(u uVar, int i) {
        com.facebook.common.internal.h.a(i > 0);
        u uVar2 = (u) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(uVar), u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = uVar2;
        this.c = 0;
        this.b = com.facebook.common.g.a.a(uVar2.a(i), uVar2);
    }

    @Override // com.facebook.common.f.k
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public w a() {
        d();
        return new w(this.b, this.c);
    }

    @Override // com.facebook.common.f.k
    public int b() {
        return this.c;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i + "; regionLength=" + i2);
        }
        d();
        a(this.c + i2);
        ((t) ZeusTransformUtils.preCheckCast(this.b.a(), t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.c, bArr, i, i2);
        this.c += i2;
    }

    @Override // com.facebook.common.f.k, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.facebook.common.g.a.c(this.b);
        this.b = null;
        this.c = -1;
        super.close();
    }

    void a(int i) {
        d();
        if (i <= ((t) ZeusTransformUtils.preCheckCast(this.b.a(), t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()) {
            return;
        }
        t tVar = (t) ZeusTransformUtils.preCheckCast(this.a.a(i), t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ((t) ZeusTransformUtils.preCheckCast(this.b.a(), t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(0, tVar, 0, this.c);
        this.b.close();
        this.b = com.facebook.common.g.a.a(tVar, this.a);
    }

    private void d() {
        if (!com.facebook.common.g.a.a((com.facebook.common.g.a<?>) this.b)) {
            throw new a();
        }
    }

    /* compiled from: MemoryPooledByteBufferOutputStream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends RuntimeException {
        public a() {
            super("OutputStream no longer valid");
        }
    }
}
