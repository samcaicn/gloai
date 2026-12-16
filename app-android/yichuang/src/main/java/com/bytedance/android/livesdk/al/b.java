package com.bytedance.android.livesdk.al;

import com.bytedance.android.livehostapi.IHostService;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostConfig;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: HostServiceWrapperImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements d {
    private IHostService a;
    private com.bytedance.android.livesdk.user.f b;
    private com.bytedance.android.livesdk.share.a c;
    private IHostApp d;

    private b(IHostService iHostService) {
        IHostService iHostService2 = (IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService, IHostService.class, "com.byted.broadcast.lite");
        this.a = iHostService2;
        if (this.d == null) {
            this.d = new com.bytedance.android.livesdk.d(iHostService2.hostApp());
        }
        com.bytedance.android.live.m.e.a((Class<IHostAction>) IHostAction.class, iHostService2.action());
    }

    public static b a(IHostService iHostService) {
        return new b((IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService, IHostService.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.al.d
    public IHostContext a() {
        return this.a.appContext();
    }

    @Override // com.bytedance.android.livesdk.al.d
    public IHostConfig b() {
        return this.a.config();
    }

    @Override // com.bytedance.android.livesdk.al.d
    public IHostApp c() {
        if (this.d == null) {
            this.d = new com.bytedance.android.livesdk.d(this.a.hostApp());
        }
        return this.d;
    }

    @Override // com.bytedance.android.livesdk.al.d
    public IHostLog d() {
        return this.a.log();
    }

    @Override // com.bytedance.android.livesdk.al.d
    public com.bytedance.android.livesdk.share.a e() {
        if (this.c == null) {
            this.c = com.bytedance.android.livesdk.share.c.a(this.a.share());
        }
        return this.c;
    }

    @Override // com.bytedance.android.livesdk.al.d
    public IHostAction f() {
        return this.a.action();
    }

    @Override // com.bytedance.android.livesdk.al.d
    public com.bytedance.android.livesdk.user.f g() {
        if (this.b == null) {
            this.b = ((IAuthAbility) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IAuthAbility.class), IAuthAbility.class, "com.byted.broadcast.lite")).getUserCenter(this.a.user());
        }
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.al.d
    public IHostWebView h() {
        return this.a.webView();
    }

    @Override // com.bytedance.android.livesdk.al.d
    public IHostCommerceServiceLive i() {
        return (IHostCommerceServiceLive) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostCommerceServiceLive.class), IHostCommerceServiceLive.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.al.d
    public IHostVerify j() {
        return this.a.verify();
    }

    @Override // com.bytedance.android.livesdk.al.d
    public IHostFrescoHelper k() {
        return this.a.frescoHelper();
    }

    @Override // com.bytedance.android.livesdk.al.d
    public IHostPerformanceMonitor l() {
        return this.a.hostPerformanceMonitor();
    }
}
