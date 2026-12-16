package io.netty.resolver.dns;

import java.net.InetSocketAddress;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class SequentialDnsServerAddressStream implements DnsServerAddressStream {
    private final List<? extends InetSocketAddress> addresses;

    /* renamed from: i, reason: collision with root package name */
    private int f81863i;

    public SequentialDnsServerAddressStream(List<? extends InetSocketAddress> list, int i2) {
        this.addresses = list;
        this.f81863i = i2;
    }

    public static String toString(String str, int i2, Collection<? extends InetSocketAddress> collection) {
        StringBuilder sb = new StringBuilder(str.length() + 2 + (collection.size() * 16));
        sb.append(str);
        sb.append("(index: ");
        sb.append(i2);
        sb.append(", addrs: (");
        Iterator<? extends InetSocketAddress> iterator2 = collection.iterator2();
        while (iterator2.getHasNext()) {
            sb.append((Object) iterator2.next());
            sb.append(", ");
        }
        sb.setLength(sb.length() - 2);
        sb.append("))");
        return sb.toString();
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public SequentialDnsServerAddressStream duplicate() {
        return new SequentialDnsServerAddressStream(this.addresses, this.f81863i);
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public InetSocketAddress next() {
        int i2 = this.f81863i;
        InetSocketAddress inetSocketAddress = this.addresses.get(i2);
        int i3 = i2 + 1;
        if (i3 < this.addresses.size()) {
            this.f81863i = i3;
        } else {
            this.f81863i = 0;
        }
        return inetSocketAddress;
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public int size() {
        return this.addresses.size();
    }

    public String toString() {
        return toString("sequential", this.f81863i, this.addresses);
    }
}
