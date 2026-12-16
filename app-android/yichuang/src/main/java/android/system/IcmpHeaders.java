package android.system;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class IcmpHeaders {
    private IcmpHeaders() {
    }

    public static byte[] createIcmpEchoHdr(boolean ipv4, int seq) {
        byte[] bytes = new byte[8];
        bytes[0] = (byte) (ipv4 ? OsConstants.ICMP_ECHO : OsConstants.ICMP6_ECHO_REQUEST);
        bytes[6] = (byte) (seq >> 8);
        bytes[7] = (byte) seq;
        return bytes;
    }
}
