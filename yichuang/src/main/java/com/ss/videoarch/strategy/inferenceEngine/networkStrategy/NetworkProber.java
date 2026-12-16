package com.ss.videoarch.strategy.inferenceEngine.networkStrategy;

import com.ss.videoarch.strategy.NativeObject;
import com.ss.videoarch.strategy.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NetworkProber extends NativeObject {
    private static volatile NetworkProber h;
    private boolean b = false;
    private boolean c = false;

    /* renamed from: d, reason: collision with root package name */
    private final String f1377d = "probe_udp";

    /* renamed from: e, reason: collision with root package name */
    private final String f1378e = "probe_quic";

    /* renamed from: f, reason: collision with root package name */
    private final String f1379f = "udp";

    /* renamed from: g, reason: collision with root package name */
    private final String f1380g = "tcp";
    public final int a = 2;

    private native int nativeNetworkReachableProbe(String str, String str2, int i);

    private native long nativeUdpActionByCommand(int i, String str, int i2, String str2);

    public static NetworkProber a() {
        if (h == null) {
            synchronized (NetworkProber.class) {
                if (h == null) {
                    h = new NetworkProber();
                }
            }
        }
        return h;
    }

    public long a(int i, String str, int i2, String str2) {
        if (i == 0) {
            return nativeNetworkReachableProbe(str, "tcp", i2);
        }
        if (i == 1 || i == 2) {
            return nativeUdpActionByCommand(i, str, i2, str2);
        }
        return -1L;
    }
}
