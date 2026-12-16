package com.ss.avframework.utils;

import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.ss.avframework.engine.NativeObject;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TEBundle extends NativeObject {
    private native void nativeClear();

    private native long nativeClone();

    private native boolean nativeContains(String str);

    private native long nativeCopyFrom(long j);

    private native void nativeCreate();

    private native void nativeDump();

    private native boolean nativeGetBool(String str);

    private native TEBundle nativeGetBundle(String str);

    private native double nativeGetDouble(String str);

    private native int nativeGetInt(String str);

    private native long nativeGetLong(String str);

    private native Object nativeGetObj(String str);

    private native String nativeGetString(String str);

    private native void nativeRelease();

    private native void nativeRemove(String str);

    private native void nativeSetBool(String str, boolean z);

    private native void nativeSetBundle(String str, TEBundle tEBundle);

    private native void nativeSetDouble(String str, double d2);

    private native void nativeSetInt(String str, int i);

    private native void nativeSetLong(String str, long j);

    private native void nativeSetObj(String str, Object obj);

    private native void nativeSetString(String str, String str2);

    private native String nativeToString();

    private native void nativeUpdateFrom(TEBundle tEBundle);

    public TEBundle() {
        nativeCreate();
    }

    public void a(TEBundle tEBundle) {
        if (tEBundle == null) {
            throw new AndroidRuntimeException("Bad parameters");
        }
        nativeUpdateFrom(tEBundle);
    }

    public void a(String str, int i) {
        nativeSetInt(str, i);
    }

    public void a(String str, long j) {
        nativeSetLong(str, j);
    }

    public void a(String str, boolean z) {
        nativeSetBool(str, z);
    }

    public void a(String str, double d2) {
        nativeSetDouble(str, d2);
    }

    public void a(String str, TEBundle tEBundle) {
        nativeSetBundle(str, tEBundle);
    }

    public int a(String str) {
        return nativeGetInt(str);
    }

    public boolean b(String str) {
        return nativeGetBool(str);
    }

    public double c(String str) {
        return nativeGetDouble(str);
    }

    public boolean d(String str) {
        return nativeContains(str);
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        nativeSetString(str, str2);
    }

    public String e(String str) {
        return nativeGetString(str);
    }

    public void w() {
        nativeDump();
    }

    public void x() {
        nativeClear();
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        if (this.h != 0) {
            nativeRelease();
            this.h = 0L;
        }
    }

    @Override // com.ss.avframework.engine.NativeObject
    public void finalize() {
        a();
    }

    public String toString() {
        return nativeToString();
    }
}
