package com.bytedance.android.livesdk.feed.context;

import android.content.Context;
import com.bytedance.android.live.core.b_;
import com.bytedance.android.live.core.b_.a;
import com.bytedance.android.live.core.setting.n;
import com.bytedance.android.live.core.utils.v;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.livehostapi.IHostService;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.feed.api.OpenFeedService;
import com.bytedance.android.livesdk.feed.api.d;
import com.bytedance.android.livesdk.feed.tab.b.c;
import com.bytedance.android.livesdk.performance.LiveSdkInitHelper;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.feed.IOpenFeedService;
import com.bytedance.android.livesdkapi.util.JavaCalls;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveFeedContext {
    private static final String CLASS_NetworkService = "com.bytedance.android.live.network.impl.NetWorkService";
    private static volatile Context appContext;
    private static volatile IHostService hostService;
    private static volatile boolean inited;
    private static volatile LiveFeedContext instance = new LiveFeedContext();
    private static v<Locale> localeProxy;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$delayInit$0(List list) throws Exception {
    }

    private LiveFeedContext() {
    }

    public static void init(IHostService iHostService) {
        IHostService iHostService2 = (IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService, IHostService.class, "com.byted.broadcast.lite");
        if (inited) {
            return;
        }
        synchronized (LiveFeedContext.class) {
            if (!inited) {
                inited = true;
                hostService = new FeedHostServiceWrapper(iHostService2);
                appContext = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iHostService2.appContext().context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                initInternal(iHostService2);
            }
        }
    }

    public static Context appContext() {
        if (appContext != null) {
            return appContext;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService().appContext().context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        appContext = context;
        return context;
    }

    public static void setAppContext(Context context) {
        appContext = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
    }

    public static void setLocaleObjectProxy(v<Locale> vVar) {
        localeProxy = (v) ZeusTransformUtils.wrapperContextForParams(vVar, v.class, "com.byted.broadcast.lite");
    }

    public static Locale currentLocale() {
        v<Locale> vVar = localeProxy;
        if (vVar != null) {
            return (Locale) ZeusTransformUtils.preCheckCast(vVar.a(), Locale.class, "com.byted.broadcast.lite");
        }
        if (hostService() != null) {
            return hostService().appContext().currentLocale();
        }
        return Locale.getDefault();
    }

    public static void delayInit() {
        c.a().c().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.context.-$$Lambda$LiveFeedContext$7YNjCSYMKIp3yPc3OOI265I74dI
            public final void accept(Object obj) {
                LiveFeedContext.lambda$delayInit$0((List) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.context.-$$Lambda$LiveFeedContext$O3B5fpc_aLNuMPjDQ9j8cQXN8-g
            public final void accept(Object obj) {
                a.b("Tab Request", (Throwable) obj);
            }
        });
    }

    private static void initInternal(IHostService iHostService) {
        try {
            JavaCalls.newInstance(ZeusTransformUtils.forName(CLASS_NetworkService, "com.byted.broadcast.lite"), new Object[]{new JavaCalls.JavaParam(IHostNetwork.class, ((IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService, IHostService.class, "com.byted.broadcast.lite")).network())});
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            com.bytedance.android.livesdk.feed.log.a.b().c("ttvlive_feed", "NetWorkService init fail");
            com.bytedance.android.livesdk.feed.log.a.b().a(6, e.getStackTrace());
        }
        if (LiveSdkInitHelper.isEnableLauncherOpt()) {
            LiveSdkInitHelper.setLiveFeedProtoDecodersLock(new CountDownLatch(1));
            LiveSdkInitHelper.getLiveExecutor().execute(new Runnable() { // from class: com.bytedance.android.livesdk.feed.context.-$$Lambda$LiveFeedContext$Vs2NRwe0uBA3o4OHbJuRFAd_akc
                @Override // java.lang.Runnable
                public final void run() {
                    LiveFeedContext.lambda$initInternal$2();
                }
            });
        } else {
            ((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).injectProtoDecoders(getProtoDecoders());
        }
        e.a((Class<OpenFeedService>) IOpenFeedService.class, new OpenFeedService());
        b.a(new d());
        if (k.a()) {
            n.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initInternal$2() {
        ((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).injectProtoDecoders(getProtoDecoders());
        LiveSdkInitHelper.getLiveFeedProtoDecodersLock().countDown();
    }

    public static Map<Class, com.bytedance.android.tools.pbadapter.a.b> getProtoDecoders() {
        return com.bytedance.android.live.base.model.proto.a.a();
    }

    public static LiveFeedContext inst() {
        return instance;
    }

    public static com.bytedance.android.livesdk.feed.api.c getService() {
        return new com.bytedance.android.livesdk.feed.api.e();
    }

    public static IHostService hostService() {
        return hostService;
    }
}
