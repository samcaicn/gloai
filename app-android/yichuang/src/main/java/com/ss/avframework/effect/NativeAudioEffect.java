package com.ss.avframework.effect;

import com.ss.avframework.engine.NativeObject;
import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.TEBundle;
import java.nio.ByteBuffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NativeAudioEffect extends NativeObject {
    private native void nativeCreate(int i, int i2);

    public native TEBundle nativeGetParameter();

    public native int nativeProcessAudioFrame(long j, ByteBuffer byteBuffer, int i, int i2, int i3);

    public native void nativeSetParameter(TEBundle tEBundle);

    public NativeAudioEffect(int i, int i2) {
        nativeCreate(i, i2);
    }

    public TEBundle b() {
        return nativeGetParameter();
    }

    public void a(TEBundle tEBundle) {
        nativeSetParameter(tEBundle);
    }

    public void a(boolean z) {
        TEBundle b = b();
        if (b != null) {
            b.a("adm_enable_karaoke_agc", z);
            a(b);
            b.a();
        }
    }

    public void b(boolean z) {
        TEBundle b = b();
        if (b != null) {
            b.a("adm_enable_shift_pitch", z);
            a(b);
            b.a();
        }
    }
}
