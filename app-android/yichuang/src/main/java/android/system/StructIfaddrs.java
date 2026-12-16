package android.system;

import java.net.InetAddress;
import libcore.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class StructIfaddrs {
    public final byte[] hwaddr;
    public final InetAddress ifa_addr;
    public final InetAddress ifa_broadaddr;
    public final int ifa_flags;
    public final String ifa_name;
    public final InetAddress ifa_netmask;

    public StructIfaddrs(String ifa_name, int ifa_flags, InetAddress ifa_addr, InetAddress ifa_netmask, InetAddress ifa_broadaddr, byte[] hwaddr) {
        this.ifa_name = ifa_name;
        this.ifa_flags = ifa_flags;
        this.ifa_addr = ifa_addr;
        this.ifa_netmask = ifa_netmask;
        this.ifa_broadaddr = ifa_broadaddr;
        this.hwaddr = hwaddr;
    }

    public String toString() {
        return Objects.toString(this);
    }
}
