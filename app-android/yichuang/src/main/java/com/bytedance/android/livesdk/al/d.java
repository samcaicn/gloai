package com.bytedance.android.livesdk.al;

import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostConfig;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive;

/* compiled from: IHostServiceWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface d {
    IHostContext a();

    IHostConfig b();

    IHostApp c();

    IHostLog d();

    com.bytedance.android.livesdk.share.a e();

    IHostAction f();

    com.bytedance.android.livesdk.user.f g();

    IHostWebView h();

    IHostCommerceServiceLive i();

    IHostVerify j();

    IHostFrescoHelper k();

    IHostPerformanceMonitor l();
}
