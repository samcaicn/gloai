package com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IHttpDnsDepend {
    String getAppId();

    Context getContext();

    String[] getHardCodeIps();

    String getHttpDnsDomain();

    String[] getPreloadDomains();
}
