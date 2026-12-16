package java.net;

import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface InetAddressImpl {
    InetAddress anyLocalAddress();

    void clearAddressCache();

    String getHostByAddr(byte[] bArr) throws UnknownHostException;

    boolean isReachable(InetAddress inetAddress, int i, NetworkInterface networkInterface, int i2) throws IOException;

    InetAddress[] lookupAllHostAddr(String str, int i) throws UnknownHostException;

    InetAddress[] loopbackAddresses();
}
