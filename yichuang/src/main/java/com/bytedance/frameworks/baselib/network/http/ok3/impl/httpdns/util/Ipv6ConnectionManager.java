package com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.util;

import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Ipv6ConnectionManager {
    private static final String TAG = "Ipv6ConnectionManager";
    private static String mIPv6ProbeAddress = "2001:4860:4860::8888";
    private static AtomicBoolean mIsIpv6GloballyReachable = new AtomicBoolean(false);

    public static void detectIpv6Reachable() {
        Logger.d(TAG, "detectIpv6Reachable");
        mIsIpv6GloballyReachable.set(isGloballyIpv6Reachable());
    }

    public static AtomicBoolean getIpv6GloballyReachable() {
        return mIsIpv6GloballyReachable;
    }

    private static boolean isGloballyIpv6Reachable() {
        DatagramSocket datagramSocket;
        boolean z = false;
        DatagramSocket datagramSocket2 = null;
        try {
            datagramSocket = new DatagramSocket();
            try {
                datagramSocket.connect(new InetSocketAddress(mIPv6ProbeAddress, 53));
                InetAddress localAddress = datagramSocket.getLocalAddress();
                if (ZeusTransformUtils.instanceOf(localAddress, Inet6Address.class)) {
                    boolean z2 = !localAddress.isLinkLocalAddress();
                    if (!localAddress.getHostAddress().startsWith("2001:0000")) {
                        z = z2;
                    }
                }
            } catch (IOException unused) {
                datagramSocket2 = datagramSocket;
                if (datagramSocket2 != null) {
                    datagramSocket = datagramSocket2;
                    datagramSocket.close();
                }
                return z;
            } catch (Throwable th) {
                th = th;
                datagramSocket2 = datagramSocket;
                if (datagramSocket2 != null) {
                    datagramSocket2.close();
                }
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        datagramSocket.close();
        return z;
    }
}
