package com.ss.avframework.engine;

import com.ss.avframework.statics.StaticsReport;
import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.TEBundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class Transport extends NativeObject {
    private a a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b {
        public ByteBuffer a;
    }

    private static native void nativeEnableVideoFrameStatistics(boolean z);

    private native TEBundle nativeGetParameter();

    private static native void nativeResetSeiMgr();

    private native void nativeSetParameter(TEBundle tEBundle);

    private static native void nativeSetSeiSourceAble(boolean z);

    public int a(String str, Object obj, int i, long j, boolean z, boolean z2, int i2) {
        return 0;
    }

    public long a(int i) {
        return 0L;
    }

    public void a(VsyncModule vsyncModule) {
    }

    public void a(String str, String str2, int i) {
    }

    public boolean a(StaticsReport staticsReport) {
        return false;
    }

    public boolean a(String str) {
        return false;
    }

    public void b() {
    }

    public VsyncModule d() {
        return null;
    }

    public void a(a aVar) {
        this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void a(TEBundle tEBundle) {
        nativeSetParameter(tEBundle);
    }

    public TEBundle c() {
        return nativeGetParameter();
    }

    public static void e() {
        nativeResetSeiMgr();
    }

    public static void a(boolean z) {
        nativeSetSeiSourceAble(z);
    }

    public static void b(boolean z) {
        nativeEnableVideoFrameStatistics(z);
    }
}
