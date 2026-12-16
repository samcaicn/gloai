package android.net.connectivity.android.net;

import android.os.IBinder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class DnsResolverServiceManager {
    public static final String DNS_RESOLVER_SERVICE = "dnsresolver";
    private final IBinder mResolver;

    public DnsResolverServiceManager(IBinder resolver) {
        this.mResolver = resolver;
    }

    public IBinder getService() {
        return this.mResolver;
    }
}
