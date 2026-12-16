package android.system;

import android.annotation.SystemApi;
import java.net.SocketAddress;
import libcore.util.Objects;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class PacketSocketAddress extends SocketAddress {
    public final byte[] sll_addr;
    public final int sll_hatype;
    public final int sll_ifindex;
    public final int sll_pkttype;
    public final int sll_protocol;

    public PacketSocketAddress(int sll_protocol, int sll_ifindex, int sll_hatype, int sll_pkttype, byte[] sll_addr) {
        this.sll_protocol = sll_protocol;
        this.sll_ifindex = sll_ifindex;
        this.sll_hatype = sll_hatype;
        this.sll_pkttype = sll_pkttype;
        this.sll_addr = sll_addr;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public PacketSocketAddress(int sll_protocol, int sll_ifindex, byte[] sll_addr) {
        this.sll_protocol = sll_protocol;
        this.sll_ifindex = sll_ifindex;
        this.sll_hatype = 0;
        this.sll_pkttype = 0;
        this.sll_addr = sll_addr;
    }

    public PacketSocketAddress(short sll_protocol, int sll_ifindex) {
        this.sll_protocol = sll_protocol;
        this.sll_ifindex = sll_ifindex;
        this.sll_hatype = 0;
        this.sll_pkttype = 0;
        this.sll_addr = null;
    }

    public PacketSocketAddress(int sll_ifindex, byte[] sll_addr) {
        this.sll_protocol = 0;
        this.sll_ifindex = sll_ifindex;
        this.sll_hatype = 0;
        this.sll_pkttype = 0;
        this.sll_addr = sll_addr;
    }

    public String toString() {
        return Objects.toString(this);
    }
}
