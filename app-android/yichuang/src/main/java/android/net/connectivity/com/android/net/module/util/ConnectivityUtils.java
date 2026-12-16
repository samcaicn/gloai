package android.net.connectivity.com.android.net.module.util;

import android.net.connectivity.com.google.protobuf.Reader;
import java.net.Inet6Address;
import java.net.InetAddress;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class ConnectivityUtils {
    private ConnectivityUtils() {
    }

    public static String addressAndPortToString(InetAddress address, int port) {
        return String.format(address instanceof Inet6Address ? "[%s]:%d" : "%s:%d", address.getHostAddress(), Integer.valueOf(port));
    }

    public static boolean isIPv6ULA(InetAddress addr) {
        return (addr instanceof Inet6Address) && (addr.getAddress()[0] & 254) == 252;
    }

    public static int saturatedCast(long value) {
        if (value > 2147483647L) {
            return Reader.READ_DONE;
        }
        if (value < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) value;
    }
}
