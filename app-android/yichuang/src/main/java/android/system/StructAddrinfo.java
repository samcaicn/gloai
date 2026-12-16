package android.system;

import java.net.InetAddress;
import libcore.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class StructAddrinfo {
    public InetAddress ai_addr;
    public int ai_family;
    public int ai_flags;
    public StructAddrinfo ai_next;
    public int ai_protocol;
    public int ai_socktype;

    public String toString() {
        return Objects.toString(this);
    }
}
