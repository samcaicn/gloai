package org.chromium.net;

import java.net.InetAddress;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DnsStatus {
    public final List a;
    public final boolean b;
    public final String c;
    public final String d;

    public DnsStatus(List list, boolean z, String str, String str2) {
        this.a = list;
        this.b = z;
        this.c = str == null ? "" : str;
        this.d = str2 == null ? "" : str2;
    }

    public final byte[][] getDnsServers() {
        List list = this.a;
        byte[][] bArr = new byte[list.size()];
        for (int i = 0; i < list.size(); i++) {
            bArr[i] = ((InetAddress) list.get(i)).getAddress();
        }
        return bArr;
    }

    public final boolean getPrivateDnsActive() {
        return this.b;
    }

    public final String getPrivateDnsServerName() {
        return this.c;
    }

    public final String getSearchDomains() {
        return this.d;
    }
}
