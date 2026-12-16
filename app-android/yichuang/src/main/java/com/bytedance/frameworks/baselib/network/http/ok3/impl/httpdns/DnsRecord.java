package com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns;

import android.os.Bundle;
import android.os.Message;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.collection.WeakHandler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DnsRecord {
    public static final String MSG_DNSRECORD_HOST = "dnsrecord_host";
    public static final int MSG_HTTPDNS_CACHE_EXPIRED = 12;
    public static final int MSG_REFRESH_HTTPDNS_STALE_CACHE = 10;
    public static final int MSG_REMOVE_HTTPDNS_STALE_CACHE = 13;
    public static final int MSG_REMOVE_LOCALDNS_STALE_CACHE = 11;
    private static final String TAG = "DnsRecord";
    private long mFetchTime;
    private final WeakHandler mHandler;
    private String mHost;
    private List<String> mIpv4List;
    private List<String> mIpv6List;
    private long mTTL;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum CacheStaleReason {
        CACHE_UNSET,
        CACHE_VALID,
        CACHE_STALE_BOTH,
        CACHE_STALE_NETCHANGED,
        CACHE_STALE_EXPIRED,
        PRELOAD_BATCH,
        REFRESH_BATCH;

        public static CacheStaleReason valueOf(String str) {
            return (CacheStaleReason) ZeusTransformUtils.preCheckCast(Enum.valueOf(CacheStaleReason.class, str), CacheStaleReason.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public DnsRecord(String str, long j, List<String> list, List<String> list2, int i) {
        List<String> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<String> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHost = str;
        this.mFetchTime = j;
        this.mIpv4List = list3;
        this.mIpv6List = list4;
        this.mTTL = i;
        this.mHandler = new WeakHandler(HttpDns.getService().getHttpDnsHandlerThread().getLooper(), HttpDns.getService());
    }

    private void setHostToMessage(Message message) {
        Bundle bundle = new Bundle();
        bundle.putString(MSG_DNSRECORD_HOST, this.mHost);
        message.setData(bundle);
    }

    public void addHttpDnsRefreshTask() {
        Message obtain = Message.obtain();
        obtain.obj = this;
        obtain.what = 12;
        setHostToMessage(obtain);
        this.mHandler.sendMessageDelayed(obtain, this.mTTL * 1000);
        Message obtain2 = Message.obtain();
        obtain2.obj = this;
        obtain2.what = 10;
        setHostToMessage(obtain2);
        this.mHandler.sendMessageDelayed(obtain2, (this.mTTL * 1000) + (HttpDns.getService().getHttpDnsRefreshStaleCacheInterval().get() * 1000));
    }

    public void addHttpDnsRemoveTask() {
        Message obtain = Message.obtain();
        obtain.obj = this;
        obtain.what = 13;
        setHostToMessage(obtain);
        this.mHandler.sendMessageDelayed(obtain, this.mTTL * 1000);
    }

    public void addLocalDnsRemoveTask() {
        Message obtain = Message.obtain();
        obtain.obj = this;
        obtain.what = 11;
        setHostToMessage(obtain);
        this.mHandler.sendMessageDelayed(obtain, HttpDns.getService().getLocalDnsCacheTTL().get() * 1000);
    }

    public long getFetchTime() {
        return this.mFetchTime;
    }

    public String getHost() {
        return this.mHost;
    }

    public List<String> getIpv4List() {
        return this.mIpv4List;
    }

    public List<String> getIpv6List() {
        return this.mIpv6List;
    }

    public long getTTL() {
        return this.mTTL;
    }

    public void removeHttpDnsRefreshTask() {
        this.mHandler.removeMessages(10);
        this.mHandler.removeMessages(12);
    }

    public void removeHttpDnsRemoveTask() {
        this.mHandler.removeMessages(13);
    }

    public void removeLocalDnsRemoveTask() {
        this.mHandler.removeMessages(11);
    }
}
