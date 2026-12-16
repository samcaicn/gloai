package com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class HostResolveJob implements Serializable, Comparable<HostResolveJob> {
    private long mCreatedTime;
    private String mHost;
    public IHttpDnsCallback mHttpDnsCallback;
    private boolean mIsLocalDnsExpired;

    public HostResolveJob(String str, IHttpDnsCallback iHttpDnsCallback, boolean z) {
        IHttpDnsCallback iHttpDnsCallback2 = (IHttpDnsCallback) ZeusTransformUtils.wrapperContextForParams(iHttpDnsCallback, IHttpDnsCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHost = str;
        this.mHttpDnsCallback = iHttpDnsCallback2;
        this.mCreatedTime = System.currentTimeMillis();
        this.mIsLocalDnsExpired = z;
    }

    /* renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(HostResolveJob hostResolveJob) {
        long j = hostResolveJob.mCreatedTime;
        long j2 = this.mCreatedTime;
        if (j == j2) {
            return 0;
        }
        return j < j2 ? -1 : 1;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(HostResolveJob hostResolveJob) {
        return compareTo2((HostResolveJob) ZeusTransformUtils.preCheckCast(hostResolveJob, HostResolveJob.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public String getHost() {
        return this.mHost;
    }

    public boolean isLocalDnsExpired() {
        return this.mIsLocalDnsExpired;
    }
}
