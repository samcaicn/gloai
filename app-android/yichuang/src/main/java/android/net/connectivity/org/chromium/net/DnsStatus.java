package android.net.connectivity.org.chromium.net;

import android.net.ProxyInfo;
import android.net.connectivity.org.jni_zero.JNINamespace;
import java.net.InetAddress;
import java.util.List;

@JNINamespace("net::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class DnsStatus {
    private final List<InetAddress> mDnsServers;
    private final boolean mPrivateDnsActive;
    private final String mPrivateDnsServerName;
    private final String mSearchDomains;

    public DnsStatus(List<InetAddress> dnsServers, boolean privateDnsActive, String privateDnsServerName, String searchDomains) {
        this.mDnsServers = dnsServers;
        this.mPrivateDnsActive = privateDnsActive;
        String str = ProxyInfo.LOCAL_EXCL_LIST;
        this.mPrivateDnsServerName = privateDnsServerName != null ? privateDnsServerName : ProxyInfo.LOCAL_EXCL_LIST;
        this.mSearchDomains = searchDomains != null ? searchDomains : str;
    }

    public byte[][] getDnsServers() {
        byte[][] dnsServers = new byte[this.mDnsServers.size()];
        for (int i = 0; i < this.mDnsServers.size(); i++) {
            dnsServers[i] = this.mDnsServers.get(i).getAddress();
        }
        return dnsServers;
    }

    public boolean getPrivateDnsActive() {
        return this.mPrivateDnsActive;
    }

    public String getPrivateDnsServerName() {
        return this.mPrivateDnsServerName;
    }

    public String getSearchDomains() {
        return this.mSearchDomains;
    }
}
