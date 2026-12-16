package com.ss.avframework.transport;

import android.content.Context;
import com.ss.avframework.engine.VsyncModule;
import com.ss.avframework.statics.StaticsReport;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONObject;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class LibRTMPTransport extends a {
    private final Object a = new Object();
    private VsyncModule b;

    private native int nativeAddSeiField(String str, Object obj, int i, long j, boolean z, boolean z2, int i2);

    private native void nativeAddUserMetaData(String str, String str2, int i);

    private native void nativeClearNetInfoInt64Value();

    private native void nativeCreateNative(boolean z, boolean z2, String str);

    private native String nativeGetDnsIP();

    private native long nativeGetInt64Value(int i);

    private native String nativeGetLocalIP();

    private native String nativeGetRemoteIP();

    private native boolean nativeGetStaticsReport(StaticsReport staticsReport);

    private native void nativeInitRtsJniEnv(Context context);

    private native boolean nativeSetupUrl(String str);

    private native void nativeStartTransportInDebug();

    private native void nativeStopTransportInDebug();

    public LibRTMPTransport(boolean z, boolean z2, boolean z3, int i) {
        if (z3) {
            try {
                boolean a = d.a("volcenginertc");
                AVLog.e("LibRTMPTransport", "RtcNativeLibraryLoader load(volcenginertc): " + a);
                if (a) {
                    nativeInitRtsJniEnv((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ContextUtils.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                }
            } catch (Exception e2) {
                AVLog.c(6, "LibRTMPTransport", "RtcNativeLibraryLoader load(volcenginertc) error", e2);
            }
            z3 = false;
        }
        nativeCreateNative(z, z2, z3 ? i == 2 ? "RTSV2Transport" : "RTSTransport" : "LibRTMPTransport");
    }

    @Override // com.ss.avframework.engine.Transport
    public boolean a(String str) {
        boolean nativeSetupUrl = str != null ? nativeSetupUrl(str) : false;
        AVLog.f("LibRTMPTransport", "Setup url " + str);
        TEBundle c = c();
        StringBuilder sb = new StringBuilder();
        sb.append("config:");
        sb.append(c != null ? c.toString() : "null");
        AVLog.f("LibRTMPTransport", sb.toString());
        return nativeSetupUrl;
    }

    @Override // com.ss.avframework.engine.Transport
    public int a(String str, Object obj, int i, long j, boolean z, boolean z2, int i2) {
        if (ZeusTransformUtils.instanceOf(obj, ByteBuffer.class)) {
            ByteBuffer byteBuffer = (ByteBuffer) ZeusTransformUtils.preCheckCast(obj, ByteBuffer.class, "com.byted.broadcast.lite");
            if (!byteBuffer.isDirect() || byteBuffer.remaining() != byteBuffer.capacity()) {
                AVLog.h("LibRTMPTransport", "A DirectByteBuffer is needed and its remaining size should equals to its capacity.");
                return -1;
            }
        } else {
            if (str == null || str.isEmpty()) {
                AVLog.a(6, "LibRTMPTransport", "When value is not a ByteBuffer, a valid key should be specified.", null, "LibRTMPTransport.java::addSeiField", 10000);
                return -2;
            }
            if (obj != null && !ZeusTransformUtils.instanceOf(obj, Boolean.class) && !ZeusTransformUtils.instanceOf(obj, Integer.class) && !ZeusTransformUtils.instanceOf(obj, Long.class) && !ZeusTransformUtils.instanceOf(obj, Float.class) && !ZeusTransformUtils.instanceOf(obj, Double.class) && !ZeusTransformUtils.instanceOf(obj, String.class) && !ZeusTransformUtils.instanceOf(obj, JSONObject.class) && !ZeusTransformUtils.instanceOf(obj, JSONArray.class)) {
                AVLog.h("LibRTMPTransport", "Unsupported value type: " + obj.getClass().getName());
                return -3;
            }
            if ((i2 & 1 & 1) > 0 && !ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
                AVLog.h("LibRTMPTransport", "value type must be JSONObject when seiFlag is:1");
                return -4;
            }
        }
        return nativeAddSeiField(str, obj, i, j, z, z2, i2);
    }

    @Override // com.ss.avframework.engine.Transport
    public void a(String str, String str2, int i) {
        nativeAddUserMetaData(str, str2, i);
    }

    @Override // com.ss.avframework.engine.Transport
    public boolean a(StaticsReport staticsReport) {
        super.a(staticsReport);
        return nativeGetStaticsReport(staticsReport);
    }

    @Override // com.ss.avframework.engine.Transport
    public void b() {
        synchronized (this.a) {
            nativeClearNetInfoInt64Value();
        }
    }

    @Override // com.ss.avframework.engine.Transport
    public long a(int i) {
        long nativeGetInt64Value;
        synchronized (this.a) {
            nativeGetInt64Value = nativeGetInt64Value(i);
        }
        return nativeGetInt64Value;
    }

    @Override // com.ss.avframework.engine.Transport
    public synchronized void a(VsyncModule vsyncModule) {
        VsyncModule vsyncModule2 = this.b;
        if (vsyncModule2 != null) {
            vsyncModule2.a();
        }
        this.b = vsyncModule;
    }

    @Override // com.ss.avframework.engine.Transport
    public VsyncModule d() {
        return this.b;
    }

    @Override // com.ss.avframework.transport.a, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        VsyncModule vsyncModule = this.b;
        if (vsyncModule != null) {
            vsyncModule.a();
            this.b = null;
        }
        synchronized (this.a) {
            super.a();
        }
    }
}
