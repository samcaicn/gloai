package com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.DnsRecord;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class HostResolveManager {
    public static final int MSG_REMOVE_HTTPDNSDOMAIN_DARKROME = 20;
    private static final String TAG = "HostResolveManager";
    private final Handler mHandler;
    private LRUCache<String, DnsRecord> mHttpDnsCacheMap = new LRUCache<>(100);
    private ConcurrentMap<String, DnsRecord> mLocalDnsCacheMap = new ConcurrentHashMap();
    private ConcurrentMap<String, Future<Void>> mHttpDnsResolvingFutureMap = new ConcurrentHashMap();
    private ConcurrentMap<String, Future<Void>> mLocalDnsResolvingFutureMap = new ConcurrentHashMap();
    private ConcurrentMap<String, ConcurrentSkipListSet<HostResolveJob>> mHttpDnsResolveJobs = new ConcurrentHashMap();
    private ConcurrentMap<String, ConcurrentSkipListSet<HostResolveJob>> mLocalDnsResolveJobs = new ConcurrentHashMap();
    private ConcurrentSkipListSet<String> mHttpDnsStaleCacheHosts = new ConcurrentSkipListSet<>();
    private AtomicInteger mDetectedHardCodeipsCnt = new AtomicInteger(0);
    private AtomicInteger mHttpDnsDomainFailedCnt = new AtomicInteger(0);
    private NetworkUtils.NetworkType mLastNetType = NetworkUtils.NetworkType.NONE;
    private final long TIME_IN_DARKROOM = 180000;
    private final int BATCH_REFRESH_CNT = 10;

    public HostResolveManager(Handler handler) {
        this.mHandler = handler;
    }

    public void addHttpDnsCache(String str, DnsRecord dnsRecord) {
        DnsRecord httpDnsCache = getHttpDnsCache(str);
        if (httpDnsCache != null) {
            if (HttpDns.getService().isHttpDnsPrefer().get()) {
                httpDnsCache.removeHttpDnsRefreshTask();
            } else {
                httpDnsCache.removeHttpDnsRemoveTask();
            }
        }
        if (HttpDns.getService().isHttpDnsPrefer().get()) {
            dnsRecord.addHttpDnsRefreshTask();
        } else {
            dnsRecord.addHttpDnsRemoveTask();
        }
        synchronized (this.mHttpDnsCacheMap.map()) {
            this.mHttpDnsCacheMap.put(str, dnsRecord);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addHttpDnsDomainFailedCnt() {
        this.mHttpDnsDomainFailedCnt.getAndIncrement();
        if (this.mHttpDnsDomainFailedCnt.get() >= 2) {
            Message obtain = Message.obtain();
            obtain.what = 20;
            obtain.obj = this;
            this.mHandler.sendMessageDelayed(obtain, 180000L);
        }
    }

    public synchronized void addHttpDnsJob(String str, HostResolveJob hostResolveJob) {
        if (this.mHttpDnsResolveJobs.containsKey(str)) {
            ((ConcurrentSkipListSet) ZeusTransformUtils.preCheckCast(this.mHttpDnsResolveJobs.get(str), ConcurrentSkipListSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).add(hostResolveJob);
        } else {
            ConcurrentSkipListSet<HostResolveJob> concurrentSkipListSet = new ConcurrentSkipListSet<>();
            concurrentSkipListSet.add(hostResolveJob);
            this.mHttpDnsResolveJobs.put(str, concurrentSkipListSet);
        }
    }

    public void addHttpDnsResolvingFuture(String str, Future<Void> future) {
        this.mHttpDnsResolvingFutureMap.put(str, (Future) ZeusTransformUtils.wrapperContextForParams(future, Future.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void addHttpDnsStaleCacheHost(String str) {
        this.mHttpDnsStaleCacheHosts.add(str);
        if (this.mHttpDnsStaleCacheHosts.size() < 10) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mHttpDnsStaleCacheHosts);
        HttpDns.getService().batchRefreshHttpDnsStaleCache(arrayList);
    }

    public void addLocalDnsCache(String str, DnsRecord dnsRecord) {
        DnsRecord localDnsCache = getLocalDnsCache(str);
        if (localDnsCache != null) {
            localDnsCache.removeLocalDnsRemoveTask();
        }
        dnsRecord.addLocalDnsRemoveTask();
        this.mLocalDnsCacheMap.put(str, dnsRecord);
    }

    public synchronized void addLocalDnsJob(String str, HostResolveJob hostResolveJob) {
        if (this.mLocalDnsResolveJobs.containsKey(str)) {
            ((ConcurrentSkipListSet) ZeusTransformUtils.preCheckCast(this.mLocalDnsResolveJobs.get(str), ConcurrentSkipListSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).add(hostResolveJob);
        } else {
            ConcurrentSkipListSet<HostResolveJob> concurrentSkipListSet = new ConcurrentSkipListSet<>();
            concurrentSkipListSet.add(hostResolveJob);
            this.mLocalDnsResolveJobs.put(str, concurrentSkipListSet);
        }
    }

    public void addLocalDnsResolvingFuture(String str, Future<Void> future) {
        this.mLocalDnsResolvingFutureMap.put(str, (Future) ZeusTransformUtils.wrapperContextForParams(future, Future.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AtomicInteger getDetectedHardCodeipsCnt() {
        return this.mDetectedHardCodeipsCnt;
    }

    public DnsRecord getHttpDnsCache(String str) {
        DnsRecord dnsRecord;
        synchronized (this.mHttpDnsCacheMap.map()) {
            dnsRecord = (DnsRecord) ZeusTransformUtils.preCheckCast(this.mHttpDnsCacheMap.get(str), DnsRecord.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return dnsRecord;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AtomicInteger getHttpDnsDomainFailedCnt() {
        return this.mHttpDnsDomainFailedCnt;
    }

    public ConcurrentSkipListSet<HostResolveJob> getHttpDnsJobs(String str) {
        return (ConcurrentSkipListSet) ZeusTransformUtils.preCheckCast(this.mHttpDnsResolveJobs.get(str), ConcurrentSkipListSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Future<Void> getHttpDnsResolvingFuture(String str) {
        if (this.mHttpDnsResolvingFutureMap.containsKey(str)) {
            return (Future) ZeusTransformUtils.preCheckCast(this.mHttpDnsResolvingFutureMap.get(str), Future.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public DnsRecord getLocalDnsCache(String str) {
        if (this.mLocalDnsCacheMap.containsKey(str)) {
            return (DnsRecord) ZeusTransformUtils.preCheckCast(this.mLocalDnsCacheMap.get(str), DnsRecord.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public ConcurrentSkipListSet<HostResolveJob> getLocalDnsJobs(String str) {
        return (ConcurrentSkipListSet) ZeusTransformUtils.preCheckCast(this.mLocalDnsResolveJobs.get(str), ConcurrentSkipListSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Future<Void> getLocalDnsResolvingFuture(String str) {
        if (this.mLocalDnsResolvingFutureMap.containsKey(str)) {
            return (Future) ZeusTransformUtils.preCheckCast(this.mLocalDnsResolvingFutureMap.get(str), Future.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public boolean isHttpDnsResolving(String str) {
        return this.mHttpDnsResolvingFutureMap.containsKey(str);
    }

    public boolean isLocalDnsResolving(String str) {
        return this.mLocalDnsResolvingFutureMap.containsKey(str);
    }

    public void onNetworkChanged(Context context) {
        NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (networkType != this.mLastNetType) {
            Logger.d(TAG, "network changed, clear cache and re-batch-preload preload hosts, current net type is " + networkType);
            synchronized (this.mHttpDnsCacheMap.map()) {
                Iterator<Map.Entry<String, DnsRecord>> it = this.mHttpDnsCacheMap.map().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (entry != null) {
                        if (HttpDns.getService().isHttpDnsPrefer().get()) {
                            ((DnsRecord) ZeusTransformUtils.preCheckCast(entry.getValue(), DnsRecord.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeHttpDnsRefreshTask();
                        } else {
                            ((DnsRecord) ZeusTransformUtils.preCheckCast(entry.getValue(), DnsRecord.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeHttpDnsRemoveTask();
                        }
                    }
                }
                this.mHttpDnsCacheMap.evictAll();
            }
            Iterator<Map.Entry<String, DnsRecord>> it2 = this.mLocalDnsCacheMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (entry2 != null) {
                    ((DnsRecord) ZeusTransformUtils.preCheckCast(entry2.getValue(), DnsRecord.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeLocalDnsRemoveTask();
                }
            }
            this.mLocalDnsCacheMap.clear();
            if (networkType != NetworkUtils.NetworkType.NONE) {
                HttpDns.getService().doHttpDnsPreload(DnsRecord.CacheStaleReason.CACHE_STALE_NETCHANGED);
                HttpDns.getService().submitIpv6Detect();
            }
        }
        this.mLastNetType = networkType;
    }

    public void removeHttpDnsCache(String str) {
        DnsRecord httpDnsCache = getHttpDnsCache(str);
        if (httpDnsCache != null) {
            if (HttpDns.getService().isHttpDnsPrefer().get()) {
                httpDnsCache.removeHttpDnsRefreshTask();
            } else {
                httpDnsCache.removeHttpDnsRemoveTask();
            }
            synchronized (this.mHttpDnsCacheMap.map()) {
                this.mHttpDnsCacheMap.remove(str);
            }
        }
    }

    public void removeHttpDnsJob(HostResolveJob hostResolveJob) {
        String host = hostResolveJob.getHost();
        if (this.mHttpDnsResolveJobs.containsKey(host)) {
            ((ConcurrentSkipListSet) ZeusTransformUtils.preCheckCast(this.mHttpDnsResolveJobs.get(host), ConcurrentSkipListSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).remove(hostResolveJob);
            if (((ConcurrentSkipListSet) ZeusTransformUtils.preCheckCast(this.mHttpDnsResolveJobs.get(host), ConcurrentSkipListSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty()) {
                this.mHttpDnsResolveJobs.remove(host);
            }
        }
    }

    public void removeHttpDnsResolvingFuture(String str) {
        this.mHttpDnsResolvingFutureMap.remove(str);
    }

    public void removeHttpDnsStaleCacheHost(String str) {
        if (this.mHttpDnsStaleCacheHosts.contains(str)) {
            this.mHttpDnsStaleCacheHosts.remove(str);
        }
    }

    public void removeLocalDnsCache(String str) {
        DnsRecord localDnsCache = getLocalDnsCache(str);
        if (localDnsCache != null) {
            localDnsCache.removeLocalDnsRemoveTask();
            this.mLocalDnsCacheMap.remove(str);
        }
    }

    public void removeLocalDnsJob(HostResolveJob hostResolveJob) {
        String host = hostResolveJob.getHost();
        if (this.mLocalDnsResolveJobs.containsKey(host)) {
            ((ConcurrentSkipListSet) ZeusTransformUtils.preCheckCast(this.mLocalDnsResolveJobs.get(host), ConcurrentSkipListSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).remove(hostResolveJob);
            if (((ConcurrentSkipListSet) ZeusTransformUtils.preCheckCast(this.mLocalDnsResolveJobs.get(host), ConcurrentSkipListSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty()) {
                this.mLocalDnsResolveJobs.remove(host);
            }
        }
    }

    public void removeLocalDnsResolvingFuture(String str) {
        this.mLocalDnsResolvingFutureMap.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void resetHttpDnsDomainFailedCnt() {
        this.mHttpDnsDomainFailedCnt.set(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDetectedHardCodeipsCnt() {
        this.mDetectedHardCodeipsCnt.getAndIncrement();
    }

    public boolean shouldHttpDnsCallback(String str) {
        return this.mHttpDnsResolveJobs.containsKey(str);
    }

    public boolean shouldHttpDnsTimeoutCallback(HostResolveJob hostResolveJob) {
        return this.mHttpDnsResolveJobs.containsKey(hostResolveJob.getHost()) && ((ConcurrentSkipListSet) ZeusTransformUtils.preCheckCast(this.mHttpDnsResolveJobs.get(hostResolveJob.getHost()), ConcurrentSkipListSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains(hostResolveJob);
    }

    public boolean shouldLocalDnsCallback(String str) {
        return this.mLocalDnsResolveJobs.containsKey(str);
    }

    public boolean shouldLocalDnsTimeoutCallback(HostResolveJob hostResolveJob) {
        return this.mLocalDnsResolveJobs.containsKey(hostResolveJob.getHost()) && ((ConcurrentSkipListSet) ZeusTransformUtils.preCheckCast(this.mLocalDnsResolveJobs.get(hostResolveJob.getHost()), ConcurrentSkipListSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains(hostResolveJob);
    }
}
