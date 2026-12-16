package com.ss.avframework.transport;

import com.ss.avframework.engine.NativeObject;
import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.TEBundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class RTMPReconnectHelper extends NativeObject {
    private a a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
    }

    private native int nativeCreate(TEBundle tEBundle);

    private native int nativeGetCurrentRetryCount();

    private native int nativeGetStreamRetryCount();

    private native void nativeOnEvent(int i, int i2, long j, String str);

    public RTMPReconnectHelper(TEBundle tEBundle, a aVar) {
        this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        nativeCreate(tEBundle);
        long j = this.h;
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        this.a = null;
        super.a();
    }
}
