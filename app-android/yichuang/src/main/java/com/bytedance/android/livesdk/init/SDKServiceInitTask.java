package com.bytedance.android.livesdk.init;

import android.content.Context;
import android.util.Log;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.monitor.b;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.setting.n;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.livehostapi.IHostService;
import com.bytedance.android.livehostapi.platform.IHostMonitor;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.launch.AbsTask;
import com.bytedance.android.livesdk.p;
import com.bytedance.android.livesdk.pangle.PangleAdLogger;
import com.bytedance.android.livesdk.provideservices.c;
import com.bytedance.android.livesdk.provideservices.SaaSInternalServiceImpl;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.LiveSaaSInternalService;
import com.bytedance.android.livesdkapi.TTInternalBusinessService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.IInternalBusinessService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ISaaSInternalService;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class SDKServiceInitTask extends AbsTask {
    IHostService mHostService;

    @Override // com.bytedance.android.livesdk.launch.AbsTask
    public int getTaskId() {
        return 0;
    }

    public SDKServiceInitTask(IHostService iHostService) {
        this.mHostService = (IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService, IHostService.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.launch.AbsTask
    public void run() {
        b.a();
        if (RxJavaPlugins.getErrorHandler() == null && !isDebug(this.mHostService)) {
            RxJavaPlugins.setErrorHandler(new Consumer() { // from class: com.bytedance.android.livesdk.init.-$$Lambda$SDKServiceInitTask$KkK0inoFPRUdOU6LBg5LxStfqGw
                public final void accept(Object obj) {
                    SDKServiceInitTask.lambda$run$0((Throwable) obj);
                }
            });
        }
        TTLiveSDKContext.registerService(ILiveService.class, new c());
        TTLiveSDKContext.registerService(IHostService.class, this.mHostService);
        TTLiveSDKContext.registerService(IInternalBusinessService.class, new com.bytedance.android.livesdk.provideservices.b());
        TTLiveSDKContext.registerService(ISaaSInternalService.class, new e());
        final p pVar = new p();
        com.bytedance.android.live.base.a_.a(new com.bytedance.android.live.base.e.a() { // from class: com.bytedance.android.livesdk.init.SDKServiceInitTask.1
            public <T> T a(Class<T> cls) {
                if (cls == IHostMonitor.class) {
                    return (T) SDKServiceInitTask.this.mHostService.monitor();
                }
                return (T) pVar.getService(cls);
            }
        });
        TTLiveService.setSDKContext(pVar);
        LiveSaaSInternalService.setSDKContext(pVar);
        TTInternalBusinessService.Companion.setSDKContext(pVar);
        if (k.a()) {
            n.a(true);
        }
        com.bytedance.android.live.core.b_.a(new com.bytedance.android.live.core.a() { // from class: com.bytedance.android.livesdk.init.SDKServiceInitTask.2
            public Context getContext() {
                return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(SDKServiceInitTask.this.mHostService.appContext().context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            }
        });
        com.bytedance.android.livesdk.n.a();
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        if (iBrowserService != null) {
            TTLiveSDKContext.getHostService().h().setCachePrefix(iBrowserService.getOfflinePatterns());
        }
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog == null || !appLog.isTob()) {
            return;
        }
        tryFetchAdGlobalDid();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$run$0(Throwable th) throws Exception {
        if (th == null) {
            th = new UnknownError("unknown error");
        }
        Log.e("RxJava", "message = " + th.getMessage());
        if (th.getStackTrace() != null) {
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                Log.e("RxJava", "\t\t" + stackTraceElement.toString());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void tryFetchAdGlobalDid() {
        /*
            r6 = this;
            java.lang.Class<com.bytedance.android.live.base.api.MethodChannelServiceWrapper> r0 = com.bytedance.android.live.base.api.MethodChannelServiceWrapper.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.m.e.a(r0)
            java.lang.Class<com.bytedance.android.live.base.api.MethodChannelServiceWrapper> r1 = com.bytedance.android.live.base.api.MethodChannelServiceWrapper.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            com.bytedance.android.live.base.api.MethodChannelServiceWrapper r0 = (com.bytedance.android.live.base.api.MethodChannelServiceWrapper) r0
            java.lang.String r1 = ""
            if (r0 == 0) goto L37
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r4 = "adType"
            java.lang.String r5 = "7"
            r3.put(r4, r5)
            java.lang.String r4 = "getBiddingToken"
            java.lang.Object r0 = r0.invokeMethod(r4, r3)
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            boolean r3 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r3)
            if (r3 == 0) goto L37
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
            java.lang.String r0 = (java.lang.String) r0
            goto L38
        L37:
            r0 = r1
        L38:
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L6f
            com.bytedance.android.live.saas.middleware.applog.IAppLog r1 = com.bytedance.android.live.saas.middleware.BDLiveSdk.appLog()
            java.lang.Class<com.bytedance.android.live.saas.IAppLogExtend> r3 = com.bytedance.android.live.saas.IAppLogExtend.class
            boolean r3 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r1, r3)
            if (r3 == 0) goto L72
            boolean r3 = r1.isTob()
            if (r3 == 0) goto L61
            java.lang.Class<com.bytedance.android.live.saas.IAppLogExtend> r0 = com.bytedance.android.live.saas.IAppLogExtend.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r0, r2)
            com.bytedance.android.live.saas.IAppLogExtend r0 = (com.bytedance.android.live.saas.IAppLogExtend) r0
            com.bytedance.android.livesdk.init.SDKServiceInitTask$3 r1 = new com.bytedance.android.livesdk.init.SDKServiceInitTask$3
            r1.<init>()
            r0.ObserveOaidChanged(r1)
            goto L72
        L61:
            com.bytedance.android.livesdk.ac.a$a r1 = com.bytedance.android.livesdk.pangle.PangleAdLogger.a
            com.bytedance.android.livesdk.ac.a r1 = r1.a()
            java.lang.String r1 = r1.b()
            r6.realAsyncFetchAdGlobalDid(r0, r1)
            goto L72
        L6f:
            r6.realAsyncFetchAdGlobalDid(r0, r1)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.init.SDKServiceInitTask.tryFetchAdGlobalDid():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void realAsyncFetchAdGlobalDid(String str, String str2) {
        ((ISDKInitRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(ISDKInitRetrofitApi.class), ISDKInitRetrofitApi.class, "com.byted.broadcast.lite")).getGlobalIdSign(str, str2).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.init.-$$Lambda$SDKServiceInitTask$o8jy4Adw_16Okg5fGPRpPG6E6Wo
            public final void accept(Object obj) {
                SDKServiceInitTask.lambda$realAsyncFetchAdGlobalDid$1((d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.init.-$$Lambda$SDKServiceInitTask$vIo1llrveYV-3cy__iJareJsrDs
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$realAsyncFetchAdGlobalDid$1(d dVar) throws Exception {
        if (dVar.data != 0) {
            PangleAdLogger.a.a().a(((a) ZeusTransformUtils.preCheckCast(dVar.data, a.class, "com.byted.broadcast.lite")).a);
        }
    }

    private static boolean isDebug(IHostService iHostService) {
        return Logger.debug();
    }
}
