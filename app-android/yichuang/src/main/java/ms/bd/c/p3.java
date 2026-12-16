package ms.bd.c;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class p3 {
    private static boolean a;
    private static String b;

    public static String a() {
        try {
            if (!a && c3.c() == 1) {
                a = true;
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (networkInterfaces.hasMoreElements()) {
                    NetworkInterface networkInterface = (NetworkInterface) ZeusTransformUtils.preCheckCast(networkInterfaces.nextElement(), NetworkInterface.class, "com.byted.broadcast.lite");
                    Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddress = (InetAddress) ZeusTransformUtils.preCheckCast(inetAddresses.nextElement(), InetAddress.class, "com.byted.broadcast.lite");
                        String name = networkInterface.getName();
                        if (!TextUtils.isEmpty(name) && !inetAddress.isLoopbackAddress() && ZeusTransformUtils.instanceOf(inetAddress, Inet4Address.class) && name.startsWith("rmnet")) {
                            b = networkInterface.getName();
                            return networkInterface.getName();
                        }
                    }
                }
            }
            return !TextUtils.isEmpty(b) ? b : "";
        } catch (SocketException e2) {
            e2.toString();
            return "";
        }
    }
}
