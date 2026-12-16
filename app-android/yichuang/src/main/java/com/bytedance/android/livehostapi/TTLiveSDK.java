package com.bytedance.android.livehostapi;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.live.m.b;
import com.bytedance.android.livesdkapi.util.JavaCalls;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TTLiveSDK {
    private static final String GAME_LIVE_SDK_CONTEXT = "com.bytedance.android.live.gamelivesdk.common.GameLiveSDKContext";
    private static final String LIVE_SDK_CONTEXT = "com.bytedance.android.livesdk.TTLiveSDKContext";
    private static volatile Context sAppContext = null;
    private static volatile boolean sDelayInited = false;
    private static volatile boolean sGiftResourceInited = false;
    private static volatile IHostService sHostService;

    public static boolean initialize(IBaseHostService iBaseHostService, boolean z) {
        return initialize((IBaseHostService) ZeusTransformUtils.wrapperContextForParams(iBaseHostService, IBaseHostService.class, "com.byted.broadcast.lite"), z, TTLiveSDK.class.getClassLoader(), HostSceneConstants.HOST_SCENE_NORMAL);
    }

    public static boolean initialize(IBaseHostService iBaseHostService, boolean z, ClassLoader classLoader, String str) {
        sHostService = new LiveHostServiceImpl((IBaseHostService) ZeusTransformUtils.wrapperContextForParams(iBaseHostService, IBaseHostService.class, "com.byted.broadcast.lite"));
        sAppContext = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(sHostService.appContext().context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        b.a((Application) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(sAppContext.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"));
        if (!z) {
            return true;
        }
        initSDK(sHostService, classLoader, str);
        return true;
    }

    public static boolean initializeWithScene(IBaseHostService iBaseHostService, boolean z, String str) {
        return initialize((IBaseHostService) ZeusTransformUtils.wrapperContextForParams(iBaseHostService, IBaseHostService.class, "com.byted.broadcast.lite"), z, null, str);
    }

    public static void initSDK(IHostService iHostService) {
        initSDK((IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService, IHostService.class, "com.byted.broadcast.lite"), TTLiveSDK.class.getClassLoader(), HostSceneConstants.HOST_SCENE_NORMAL);
    }

    public static void initSDK(IHostService iHostService, ClassLoader classLoader, String str) {
        IHostService iHostService2 = (IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService, IHostService.class, "com.byted.broadcast.lite");
        String str2 = HostSceneConstants.HOST_SCENE_GAME_LIVE.equals(str) ? GAME_LIVE_SDK_CONTEXT : LIVE_SDK_CONTEXT;
        if (classLoader != null) {
            JavaCalls.callStaticMethodWithClassLoader(str2, "initialize", classLoader, new Object[]{iHostService2});
        } else {
            JavaCalls.callStaticMethod(str2, "initialize", new Object[]{iHostService2});
        }
    }

    public static synchronized boolean delayInit() {
        boolean delayInit;
        synchronized (TTLiveSDK.class) {
            delayInit = delayInit(TTLiveSDK.class.getClassLoader());
        }
        return delayInit;
    }

    public static synchronized boolean delayInit(ClassLoader classLoader) {
        boolean delayInit;
        synchronized (TTLiveSDK.class) {
            delayInit = delayInit(classLoader, HostSceneConstants.HOST_SCENE_NORMAL);
        }
        return delayInit;
    }

    public static synchronized boolean delayInit(ClassLoader classLoader, String str) {
        boolean z;
        synchronized (TTLiveSDK.class) {
            String str2 = LIVE_SDK_CONTEXT;
            if (HostSceneConstants.HOST_SCENE_GAME_LIVE.equals(str)) {
                str2 = GAME_LIVE_SDK_CONTEXT;
            }
            if (!sDelayInited) {
                if (classLoader != null) {
                    JavaCalls.callStaticMethodWithClassLoader(str2, "delayInit", classLoader, new Object[0]);
                } else {
                    JavaCalls.callStaticMethod(str2, "delayInit", new Object[0]);
                }
                sDelayInited = true;
            }
            z = sDelayInited;
        }
        return z;
    }

    public static synchronized void initGiftResource() {
        synchronized (TTLiveSDK.class) {
            if (!sGiftResourceInited) {
                JavaCalls.callStaticMethod(LIVE_SDK_CONTEXT, "initGiftResource", new Object[0]);
                sGiftResourceInited = true;
            }
        }
    }

    public static Context getContext() {
        return sAppContext;
    }

    public static IHostService hostService() {
        return sHostService;
    }
}
