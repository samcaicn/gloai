package com.facebook.imagepipeline.memory;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class NativeMemoryChunk implements t, Closeable {
    private final long a;
    private final int b;
    private boolean c;

    private static native long nativeAllocate(int i);

    private static native void nativeCopyFromByteArray(long j, byte[] bArr, int i, int i2);

    private static native void nativeCopyToByteArray(long j, byte[] bArr, int i, int i2);

    private static native void nativeFree(long j);

    private static native void nativeMemcpy(long j, long j2, int i);

    private static native byte nativeReadByte(long j);

    @Override // com.facebook.imagepipeline.memory.t
    @Nullable
    public ByteBuffer d() {
        return null;
    }

    static {
        com.facebook.imagepipeline.nativecode.a.a();
    }

    public NativeMemoryChunk(int i) {
        com.facebook.common.internal.h.a(i > 0);
        this.b = i;
        this.a = nativeAllocate(i);
        this.c = false;
    }

    public NativeMemoryChunk() {
        this.b = 0;
        this.a = 0L;
        this.c = true;
    }

    @Override // com.facebook.imagepipeline.memory.t, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.c) {
            this.c = true;
            nativeFree(this.a);
        }
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized boolean a() {
        return this.c;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public int b() {
        return this.b;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized int a(int i, byte[] bArr, int i2, int i3) {
        int a;
        com.facebook.common.internal.h.a(bArr);
        com.facebook.common.internal.h.b(!a());
        a = v.a(i, i3, this.b);
        v.a(i, bArr.length, i2, a, this.b);
        nativeCopyFromByteArray(this.a + i, bArr, i2, a);
        return a;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized int b(int i, byte[] bArr, int i2, int i3) {
        int a;
        com.facebook.common.internal.h.a(bArr);
        com.facebook.common.internal.h.b(!a());
        a = v.a(i, i3, this.b);
        v.a(i, bArr.length, i2, a, this.b);
        nativeCopyToByteArray(this.a + i, bArr, i2, a);
        return a;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public synchronized byte a(int i) {
        boolean z = true;
        com.facebook.common.internal.h.b(!a());
        com.facebook.common.internal.h.a(i >= 0);
        if (i >= this.b) {
            z = false;
        }
        com.facebook.common.internal.h.a(z);
        return nativeReadByte(this.a + i);
    }

    @Override // com.facebook.imagepipeline.memory.t
    public long c() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public long e() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.memory.t
    public void a(int i, t tVar, int i2, int i3) {
        t tVar2 = (t) ZeusTransformUtils.wrapperContextForParams(tVar, t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(tVar2);
        if (tVar2.e() == e()) {
            Log.w("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(tVar2)) + " which share the same address " + Long.toHexString(this.a));
            com.facebook.common.internal.h.a(false);
        }
        if (tVar2.e() < e()) {
            synchronized (tVar2) {
                synchronized (this) {
                    b(i, tVar2, i2, i3);
                }
            }
        } else {
            synchronized (this) {
                synchronized (tVar2) {
                    b(i, tVar2, i2, i3);
                }
            }
        }
    }

    private void b(int i, t tVar, int i2, int i3) {
        t tVar2 = (t) ZeusTransformUtils.wrapperContextForParams(tVar, t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(tVar2, NativeMemoryChunk.class)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        com.facebook.common.internal.h.b(!a());
        com.facebook.common.internal.h.b(!tVar2.a());
        v.a(i, tVar2.b(), i2, i3, this.b);
        nativeMemcpy(tVar2.c() + i2, this.a + i, i3);
    }

    public void finalize() throws Throwable {
        if (a()) {
            return;
        }
        Log.w("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
