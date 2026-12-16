package com.ss.avframework.engine;

import android.os.Handler;
import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.TEBundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class SITICalculator extends NativeObject {
    private a a;
    private final Handler b;
    private int c = -1;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
    }

    private native void nativeCreate(int i, int i2, int i3);

    private native String nativeGetPerformance();

    private native void nativeSetParameters(TEBundle tEBundle);

    public SITICalculator(Handler handler, int i, int i2) {
        nativeCreate(1, i, i2);
        this.b = handler;
    }

    public boolean b() {
        return this.h != 0;
    }

    public void a(TEBundle tEBundle) {
        nativeSetParameters(tEBundle);
    }

    public String c() {
        return nativeGetPerformance();
    }

    public void a(a aVar) {
        this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public int d() {
        return this.c;
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        this.b.post(new Runnable() { // from class: com.ss.avframework.engine.SITICalculator.1
            @Override // java.lang.Runnable
            public void run() {
                SITICalculator.super.a();
            }
        });
    }
}
