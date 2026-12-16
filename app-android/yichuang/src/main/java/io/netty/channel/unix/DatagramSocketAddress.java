package io.netty.channel.unix;

import java.net.InetSocketAddress;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class DatagramSocketAddress extends InetSocketAddress {
    private static final long serialVersionUID = 3094819287843178401L;
    private final DatagramSocketAddress localAddress;
    private final int receivedAmount;

    public DatagramSocketAddress(String str, int i2, int i3, DatagramSocketAddress datagramSocketAddress) {
        super(str, i2);
        this.receivedAmount = i3;
        this.localAddress = datagramSocketAddress;
    }

    public DatagramSocketAddress localAddress() {
        return this.localAddress;
    }

    public int receivedAmount() {
        return this.receivedAmount;
    }
}
