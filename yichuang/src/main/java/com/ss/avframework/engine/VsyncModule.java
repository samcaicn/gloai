package com.ss.avframework.engine;

import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.TEBundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VsyncModule extends NativeObject {
    private InternalObserver a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
    }

    private native void nativeAdjustLastTimeMills(long j, String str, long j2);

    private native long nativeComputeDiffAtNowMills(long j, String str);

    private native long nativeComputeDiffMs(long j, String str, String str2);

    private native long nativeConvertToNowMills(long j, String str, long j2);

    private native long nativeGetFirstFrameTimestampMs(long j, String str);

    private native long nativeGetMaxIntevalMs(long j, String str);

    private native TEBundle nativeGetOption(long j);

    private native boolean nativeIsEnable(long j);

    private native long nativeLastOriginTimeMills(long j, String str);

    private native long nativeLastTimeMills(long j, String str);

    private static native long nativeNowNanos();

    private native void nativeRegisertObserver(long j, InternalObserver internalObserver);

    private native void nativeRelease(long j);

    private native void nativeReset(long j);

    private native void nativeResetWithTrack(long j, String str);

    private native void nativeSetEnable(long j, boolean z);

    private native void nativeSetOption(long j, TEBundle tEBundle);

    private native void nativeSetupOriginAudioTrackId(long j, String str);

    private native void nativeSetupOriginVideoTrackId(long j, String str);

    private native void nativeUnRegisertObserver(long j, InternalObserver internalObserver);

    private native long nativeUpdateTimeMs(long j, String str, long j2);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private class InternalObserver extends NativeObject implements a {
        private a b;

        public InternalObserver() {
        }

        public synchronized void a(a aVar) {
            this.b = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        }
    }

    public VsyncModule(long j) {
        a_(j);
    }

    public synchronized void a(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (this.a == null) {
            this.a = new InternalObserver();
            nativeRegisertObserver(this.h, this.a);
        }
        this.a.a(aVar2);
    }

    public TEBundle b() {
        return nativeGetOption(this.h);
    }

    public void a(TEBundle tEBundle) {
        nativeSetOption(this.h, tEBundle);
    }

    public void a(boolean z) {
        nativeSetEnable(this.h, z);
    }

    public long a(String str) {
        return nativeLastTimeMills(this.h, str);
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        if (this.a != null) {
            nativeUnRegisertObserver(this.h, this.a);
        }
        nativeRelease(this.h);
        this.h = 0L;
        InternalObserver internalObserver = this.a;
        if (internalObserver != null) {
            internalObserver.a();
            this.a = null;
        }
    }

    public String toString() {
        return super.toString();
    }
}
