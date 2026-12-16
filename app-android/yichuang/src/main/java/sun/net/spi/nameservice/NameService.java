package sun.net.spi.nameservice;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface NameService {
    String getHostByAddr(byte[] bArr) throws UnknownHostException;

    InetAddress[] lookupAllHostAddr(String str, int i) throws UnknownHostException;
}
