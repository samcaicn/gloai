package com.lynx.tasm.lepus;

import android.os.Handler;
import android.os.Looper;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class LepusApiActor {
    public long a;
    private Handler b = new Handler(Looper.getMainLooper());

    private native long nativeCreate(long j);

    private native void nativeDestroy(long j);

    private native void nativeOnPseudoStatusChanged(long j, int i, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeSendCustomEvent(long j, String str, int i, ByteBuffer byteBuffer, int i2, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeSendTouchEvent(long j, String str, int i, float f2, float f3, float f4, float f5, float f6, float f7);

    public native void nativeInvokeLepusApiCallback(long j, int i, String str, Object obj);

    public LepusApiActor(long j) {
        this.a = nativeCreate(j);
    }

    public synchronized void a() {
        nativeDestroy(this.a);
        this.a = 0L;
    }

    private void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable2.run();
        } else {
            this.b.post(runnable2);
        }
    }

    public void a(final String str, final int i, final float f2, final float f3, final float f4, final float f5, final float f6, final float f7) {
        a(new Runnable() { // from class: com.lynx.tasm.lepus.LepusApiActor.1
            @Override // java.lang.Runnable
            public void run() {
                if (LepusApiActor.this.a == 0) {
                    LLog.e("LepusApiActor", "SendSendTouchEvent failed since mNativePtr is null");
                } else {
                    LepusApiActor lepusApiActor = LepusApiActor.this;
                    lepusApiActor.nativeSendTouchEvent(lepusApiActor.a, str, i, f2, f3, f4, f5, f6, f7);
                }
            }
        });
    }

    public void a(final String str, final int i, final ByteBuffer byteBuffer, final int i2, final String str2) {
        a(new Runnable() { // from class: com.lynx.tasm.lepus.LepusApiActor.2
            @Override // java.lang.Runnable
            public void run() {
                if (LepusApiActor.this.a == 0) {
                    LLog.e("LepusApiActor", "SendCustomEvent failed since mNativePtr is null");
                } else {
                    LepusApiActor lepusApiActor = LepusApiActor.this;
                    lepusApiActor.nativeSendCustomEvent(lepusApiActor.a, str, i, byteBuffer, i2, str2);
                }
            }
        });
    }
}
