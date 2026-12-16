package com.lynx.tasm.core;

import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.provider.CanvasProvider;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class JSProxy {
    private long a;
    private long b;
    private final WeakReference<j> c;
    private final ReadWriteLock d = new ReentrantReadWriteLock();

    private native void nativeCallIntersectionObserver(long j, int i, int i2, JavaOnlyMap javaOnlyMap);

    private native void nativeCallJSFunction(long j, String str, String str2, JavaOnlyArray javaOnlyArray);

    private native long nativeCreate(long j, boolean z);

    private static native void nativeCreateCanvasAsyncCallback(long j, int i, long j2);

    private native void nativeDestroy(long j);

    private static native void nativeEvaluateScript(long j, String str, byte[] bArr, int i);

    private static native JSProxy nativeGetProxyById(long j);

    private static native void nativeRejectDynamicComponentLoad(long j, String str, int i, int i2, String str2);

    public JSProxy(long j, WeakReference<j> weakReference, boolean z) {
        this.c = weakReference;
        this.a = nativeCreate(j, z);
    }

    public com.lynx.jsbridge.b a(String str) {
        return new com.lynx.jsbridge.b(str, this);
    }

    public long a() {
        return this.b;
    }

    public void b() {
        CanvasProvider a = LynxEnv.e().a();
        if (a != null) {
            a.b(Long.valueOf(this.b));
        }
        this.d.writeLock().lock();
        nativeDestroy(this.a);
        this.a = 0L;
        this.d.writeLock().unlock();
    }

    public void a(String str, String str2, JavaOnlyArray javaOnlyArray) {
        this.d.readLock().lock();
        long j = this.a;
        if (j != 0) {
            nativeCallJSFunction(j, str, str2, javaOnlyArray);
        }
        this.d.readLock().unlock();
    }

    public void a(int i, int i2, JavaOnlyMap javaOnlyMap) {
        this.d.readLock().lock();
        long j = this.a;
        if (j != 0) {
            nativeCallIntersectionObserver(j, i, i2, javaOnlyMap);
        }
        this.d.readLock().unlock();
    }

    public void a(String str, byte[] bArr, int i) {
        this.d.readLock().lock();
        long j = this.a;
        if (j != 0) {
            nativeEvaluateScript(j, str, bArr, i);
        }
        this.d.readLock().unlock();
    }

    public void a(String str, int i, int i2, String str2) {
        this.d.readLock().lock();
        long j = this.a;
        if (j != 0) {
            nativeRejectDynamicComponentLoad(j, str, i, i2, str2);
        }
        this.d.readLock().unlock();
    }

    private void setRuntimeId(long j) {
        this.b = j;
    }

    private static boolean ensureHeliumLoaded(long j, boolean z) {
        CanvasProvider a = LynxEnv.e().a();
        if (a == null || !a.a(z)) {
            return false;
        }
        a.a(new Long(j));
        return true;
    }

    private static long createCanvas(String str, long j, boolean z, int i) {
        JSProxy nativeGetProxyById = nativeGetProxyById(j);
        if (nativeGetProxyById == null) {
            LLog.e("canvas", "createCanvas error, proxy: null.");
            return 0L;
        }
        CanvasProvider a = LynxEnv.e().a();
        if (a != null) {
            return a.a(str, new Long(j), z, nativeGetProxyById, i);
        }
        LLog.e("canvas", "createCanvas error, CanvasProvider: null.");
        return 0L;
    }
}
