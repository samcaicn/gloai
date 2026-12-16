package io.netty.resolver.dns;

import java.net.InetSocketAddress;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class DefaultDnsServerAddresses extends DnsServerAddresses {
    public final List<InetSocketAddress> addresses;
    private final String strVal;

    public DefaultDnsServerAddresses(String str, List<InetSocketAddress> list) {
        this.addresses = list;
        StringBuilder sb = new StringBuilder(str.length() + 2 + (list.size() * 16));
        sb.append(str);
        sb.append('(');
        Iterator<InetSocketAddress> iterator2 = list.iterator2();
        while (iterator2.getHasNext()) {
            sb.append((Object) iterator2.next());
            sb.append(", ");
        }
        sb.setLength(sb.length() - 2);
        sb.append(')');
        this.strVal = sb.toString();
    }

    public String toString() {
        return this.strVal;
    }
}
