package com.facebook.imagepipeline.memory;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.f.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;

/* compiled from: MemoryPooledByteBuffer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class w implements com.facebook.common.f.h {
    com.facebook.common.g.a<t> a;
    private final int b;

    public w(com.facebook.common.g.a<t> aVar, int i) {
        com.facebook.common.internal.h.a(aVar);
        com.facebook.common.internal.h.a(i >= 0 && i <= ((t) ZeusTransformUtils.preCheckCast(aVar.a(), t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b());
        this.a = aVar.clone();
        this.b = i;
    }

    @Override // com.facebook.common.f.h
    public synchronized int a() {
        e();
        return this.b;
    }

    @Override // com.facebook.common.f.h
    public synchronized byte a(int i) {
        e();
        boolean z = true;
        com.facebook.common.internal.h.a(i >= 0);
        if (i >= this.b) {
            z = false;
        }
        com.facebook.common.internal.h.a(z);
        return ((t) ZeusTransformUtils.preCheckCast(this.a.a(), t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i);
    }

    @Override // com.facebook.common.f.h
    public synchronized int a(int i, byte[] bArr, int i2, int i3) {
        e();
        com.facebook.common.internal.h.a(i + i3 <= this.b);
        return ((t) ZeusTransformUtils.preCheckCast(this.a.a(), t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(i, bArr, i2, i3);
    }

    @Override // com.facebook.common.f.h
    public synchronized long b() throws UnsupportedOperationException {
        e();
        return ((t) ZeusTransformUtils.preCheckCast(this.a.a(), t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
    }

    @Override // com.facebook.common.f.h
    @Nullable
    public synchronized ByteBuffer c() {
        return ((t) ZeusTransformUtils.preCheckCast(this.a.a(), t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
    }

    @Override // com.facebook.common.f.h
    public synchronized boolean d() {
        return !com.facebook.common.g.a.a((com.facebook.common.g.a<?>) this.a);
    }

    @Override // com.facebook.common.f.h, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        com.facebook.common.g.a.c(this.a);
        this.a = null;
    }

    synchronized void e() {
        if (d()) {
            throw new h.a();
        }
    }
}
