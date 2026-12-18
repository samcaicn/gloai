package com.bytedance.android.livesdk;

import android.content.Context;
import com.bytedance.android.live.base.api.DefaultHostPermissionWrapper;
import com.bytedance.android.live.base.api.IHostPermissionWrapper;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livehostapi.IHostService;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.platform.IHostMonitor;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.ar.api.IIdentityVerifyService;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.init.SDKServiceInitTask;
import com.bytedance.android.livesdk.launch.AbsTask;
import com.bytedance.android.livesdk.livestate.LiveStateChecker;
import com.bytedance.android.livesdk.performance.LiveSdkInitHelper;
import com.bytedance.android.livesdk.utils.ai;
import com.bytedance.android.livesdk.utils.bb;
import com.bytedance.android.livesdkapi.AppLifeCycleMonitor;
import com.bytedance.android.livesdkapi.ability.ILiveBasicAbility;
import com.bytedance.android.livesdkapi.customize.IFollowTool;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.util.JavaCalls;
import com.bytedance.android.tools.a.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ab;
import kotlin.jvm.functions.Function0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TTLiveSDKContext {
    private static final String CLASS_AccountAuthService = "com.bytedance.android.livesdk.account.impl.AuthAbilityService";
    private static final String CLASS_AudienceSDKService = "com.bytedance.android.livesdk.chatroom.AudienceSDKServiceImpl";
    private static final String CLASS_AutoService = "com.bytedance.android.livesdk.liveautolite_impl.service.AutoService";
    private static final String CLASS_BarrageService = "com.bytedance.android.livesdk.chatroom.service.BarrageService";
    private static final String CLASS_BroadcastBaseService = "com.bytedance.android.live.broadcast.base.BroadcastBaseService";
    private static final String CLASS_BroadcastMiniAppConstantService = "com.bytedance.android.live.broadcast.miniapp.MiniAppConstantServiceImpl";
    private static final String CLASS_BroadcastMiniAppService = "com.bytedance.android.live.broadcast.miniapp.BroadcastMiniAppService";
    private static final String CLASS_BroadcastSDKService = "com.bytedance.android.livesdk.chatroom.broadcast.BroadcastSDKServiceImpl";
    private static final String CLASS_BroadcastService = "com.bytedance.android.live.broadcast.BroadcastService";
    private static final String CLASS_BroadcastServiceDummy = "com.bytedance.android.live.broadcast.api.dummy.BroadcastServiceDummy";
    private static final String CLASS_CustomizeTool = "com.bytedance.android.openlive.customize.CustomizeTool";
    private static final String CLASS_EmojiService = "com.bytedance.android.live.emoji.EmojiService";
    private static final String CLASS_ExternalFunctionInjectorService = "com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService";
    private static final String CLASS_FeedProviderService = "com.bytedance.android.livesdk.feed.openui.FeedProviderService";
    private static final String CLASS_FeedUrlService = "com.bytedance.android.livesdk.feed.tab.FeedUrlService";
    private static final String CLASS_FloatWindowService = "com.bytedance.android.livesdk.floatview.VideoFloatWindowOuterService";
    private static final String CLASS_FollowTool = "com.bytedance.android.livesdk.customize.FollowTool";
    private static final String CLASS_GiftService = "com.bytedance.android.live.gift.GiftService";
    private static final String CLASS_I18nService = "com.bytedance.android.livesdk.module.I18nServices";
    private static final String CLASS_IFANSSERVICE = "com.bytedance.android.livesdk.fans.FansService";
    private static final String CLASS_IdentityVerifyService = "com.bytedance.android.livesdk.verification.impl.IdentityVerifyServiceImpl";
    private static final String CLASS_InnerAuthRoutine = "com.bytedance.android.openlive.auth.AuthRoutine";
    private static final String CLASS_InteractGameMonitorService = "com.bytedance.android.live.broadcast.game.interactgame.InteractGameMonitorService";
    private static final String CLASS_InteractGameMonitorServiceDummy = "com.bytedance.android.live.broadcast.api.game.InteractGameMonitorServiceDummy";
    private static final String CLASS_InteractGameService = "com.bytedance.android.live.broadcast.game.interactgame.InteractGameService";
    private static final String CLASS_InteractGameServiceDummy = "com.bytedance.android.live.broadcast.api.game.InteractGameServiceDummy";
    private static final String CLASS_InteractService = "com.bytedance.android.live.liveinteract.InteractService";
    private static final String CLASS_InternalFollowTool = "com.bytedance.android.livesdk.customize.InternalFollowTool";
    private static final String CLASS_KtvServiceDummy = "com.bytedance.android.livesdk.KtvServiceDummy";
    private static final String CLASS_LinkPkService = "com.bytedance.android.livesdk.module.LinkPkService";
    private static final String CLASS_LiveActionHandlerImpl = "com.bytedance.android.livesdk.schema.LiveActionHandlerImpl";
    private static final String CLASS_LiveAd = "com.bytedance.android.livesdk.livead.LiveMiniAppService";
    private static final String CLASS_LiveBasicAbility = "com.bytedance.android.livesdk.ability.LiveBasicAbility";
    private static final String CLASS_LiveSDKService = "com.bytedance.android.livesdk.module.LiveSDKService";
    private static final String CLASS_LottieService = "com.bytedance.android.livesdk.lottie.LottieService";
    private static final String CLASS_MediaService = "com.bytedance.android.live.media.impl.MediaService";
    private static final String CLASS_NetworkService = "com.bytedance.android.live.network.impl.NetWorkService";
    private static final String CLASS_PERFORMANCE_MANAGER = "com.bytedance.android.livesdk.performance.LivePerformanceManager";
    private static final String CLASS_PullStreamService = "com.bytedance.android.live.livepullstream.PullStreamService";
    private static final String CLASS_PushStreamService = "com.bytedance.android.live.pushstream.PushStreamService";
    private static final String CLASS_RechargeService = "com.bytedance.android.live.recharge.RechargeService";
    private static final String CLASS_RecommendControllerService = "com.bytedance.android.livesdk.recommend.RecommendController";
    private static final String CLASS_RoomService = "com.bytedance.android.livesdk.module.RoomService";
    private static final String CLASS_SEARCH = "com.bytedance.android.live.search.impl.search.LiveSearchService";
    private static final String CLASS_TextMessageService = "com.bytedance.android.live.textmessage.TextMessageService";
    private static final String CLASS_UserService = "com.bytedance.android.livesdk.module.UserService";
    private static final String CLASS_WalletService = "com.bytedance.android.live.wallet.WalletService";
    private static final String CLASS_XTInternalFollowTool = "com.bytedance.android.livesdk.customize.XTInternalFollowTool";
    private static final String SERVICE_INIT = "com.bytedance.android.live.misc.LiveService$$";
    private static final String TASK_INIT = "com.bytedance.android.live.misc.LiveTask$$";
    private static com.bytedance.android.livesdk.al.d sHostServiceWrapper;
    private static final ConcurrentHashMap<Class, Object> sServices = new ConcurrentHashMap<>();
    private static List<String> moduleList = Arrays.asList("livehybridimpl", "livesdk", "livegiftimpl", "liveprofitimpl", "liverankimpl", "livebroadcastimpl", "livektvimpl", "interactivityimpl", "livetextmessageimpl");

    public static boolean initialize(IHostService iHostService) {
        final IHostService iHostService2 = (IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService, IHostService.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.performance.m.a.a(System.currentTimeMillis());
        com.bytedance.android.livesdk.performance.m.a.b(System.currentTimeMillis());
        checkService(iHostService2);
        if (iHostService2 != null && iHostService2.appContext() != null) {
            initMiddleSdk((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iHostService2.appContext().context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        } else {
            com.bytedance.android.live.core.b_.a.d("TTLiveSDKContext", "init error hostService.appContext() is null");
        }
        com.bytedance.android.live.base.a_.a(new com.bytedance.android.live.base.e.a(iHostService2) { // from class: com.bytedance.android.livesdk.TTLiveSDKContext.1
            final /* synthetic */ IHostService a;

            {
                this.a = (IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService2, IHostService.class, "com.byted.broadcast.lite");
            }

            public <T> T a(Class<T> cls) {
                if (cls == IHostMonitor.class) {
                    return (T) this.a.monitor();
                }
                return (T) TTLiveSDKContext.getService(cls);
            }
        });
        com.bytedance.android.live.core.b_.a.c("TTLiveSDKContext", "isEnableSettingOpt = " + LiveSdkInitHelper.isEnableSettingOpt());
        com.bytedance.android.live.core.b_.a.c("TTLiveSDKContext", "isEnableServiceOpt = " + LiveSdkInitHelper.isEnableServiceOpt());
        com.bytedance.android.live.core.b_.a.c("TTLiveSDKContext", "isEnableLauncherOpt = " + LiveSdkInitHelper.isEnableLauncherOpt());
        if (LiveSdkInitHelper.isEnableSettingOpt()) {
            LiveSdkInitHelper.getLiveExecutor().execute(new Runnable() { // from class: com.bytedance.android.livesdk.TTLiveSDKContext.2
                @Override // java.lang.Runnable
                public void run() {
                    LiveConfigSettingKeys.ENABLE_LIVE_INTERACT.getValue();
                }
            });
        }
        com.bytedance.android.livesdk.performance.m.a.c(System.currentTimeMillis());
        initComponents(iHostService2);
        sHostServiceWrapper = com.bytedance.android.livesdk.al.b.a(iHostService2);
        com.bytedance.android.tools.a.i.a().a(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getHostService().a().context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getFilesDir().getPath() + File.separator + "live_kv").a(false).a(new i.b.a() { // from class: com.bytedance.android.livesdk.TTLiveSDKContext.3
            public void a(int i, String str) {
                b(i, str);
            }

            public void a(int i, String str, Throwable th) {
                b(i, str);
                com.bytedance.android.livesdk.log.j.b().a(6, th.getStackTrace());
            }

            private void b(int i, String str) {
                if (i == 1) {
                    com.bytedance.android.livesdk.log.j.b().a("SuperKV", str);
                } else if (i == 2) {
                    com.bytedance.android.livesdk.log.j.b().d("SuperKV", str);
                } else {
                    com.bytedance.android.livesdk.log.j.b().c("SuperKV", str);
                }
            }
        }).a();
        com.bytedance.android.livesdk.performance.m.a.d(System.currentTimeMillis());
        setupSDKContext();
        setupCertModule();
        com.bytedance.android.livesdk.launch.b.a().a(0, new SDKServiceInitTask(iHostService2));
        if (!LiveSdkInitHelper.isEnableLauncherOpt()) {
            com.bytedance.android.livesdk.launch.b.a().c();
        } else {
            startHighPriorityTask();
        }
        com.bytedance.android.livesdk.performance.m.a.e(System.currentTimeMillis());
        com.bytedance.android.brick.a.a.a.a(com.bytedance.android.livesdk.utils.k.a());
        com.ixigua.downloader.a.a().a(new com.bytedance.android.a(iHostService2.appContext().getServerDeviceId()));
        LiveSDKSlardarLogHelper.a();
        com.bytedance.android.livesdk.performance.m.a.f(System.currentTimeMillis());
        com.bytedance.android.livesdk.performance.m.a.g();
        ay.a(new Function0() { // from class: com.bytedance.android.livesdk.-$$Lambda$TTLiveSDKContext$I_opqoQ7lG7zlk166QMBtoco1Rg
            public final Object invoke() {
                return TTLiveSDKContext.lambda$initialize$0(IHostService.this);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ ab lambda$initialize$0(IHostService iHostService) {
        AppLifeCycleMonitor.INSTANCE.init((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService, IHostService.class, "com.byted.broadcast.lite")).appContext().context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        ai.b().a();
        return ab.a;
    }

    private static void initMiddleSdk(Context context) {
        SettingsInstaller.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    private static void startHighPriorityTask() {
        AbsTask a = com.bytedance.android.livesdk.launch.b.a().a(0);
        if (a != null && a.isIDLE()) {
            a.start();
        }
        AbsTask a2 = com.bytedance.android.livesdk.launch.b.a().a(4);
        if (a2 == null || !a2.isIDLE()) {
            return;
        }
        a2.start();
    }

    private static void checkService(IHostService iHostService) {
        IHostUser user = ((IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService, IHostService.class, "com.byted.broadcast.lite")).user();
        if (user == null || !user.getClass().getName().contains("LiveHostUser")) {
            return;
        }
        com.bytedance.android.live.core.b_.a.d("AuthLogger", "use default user means you wont change user out of live in one start.");
    }

    public static void initComponents(IHostService iHostService) {
        IHostService iHostService2 = (IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService, IHostService.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.live.m.e.a(IHostPermissionWrapper.class) == null) {
            com.bytedance.android.live.m.e.a((Class<DefaultHostPermissionWrapper>) IHostPermissionWrapper.class, new DefaultHostPermissionWrapper());
        }
        try {
            try {
                Iterator<String> it = moduleList.iterator();
                while (it.hasNext()) {
                    try {
                        JavaCalls.callStaticMethodWithClassLoader(SERVICE_INIT + ((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")), "registerService", TTLiveSDKContext.class.getClassLoader(), new Object[0]);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } catch (Exception e2) {
                com.bytedance.android.live.core.b_.a.b("TTLiveSDKContext", "initComponents error", e2);
                try {
                    com.bytedance.android.live.core.b_.a.e("TTLiveSDKContext", "initComponents error reflect success " + ZeusTransformUtils.forName("javax.a.a", "com.byted.broadcast.lite").toString() + ZeusTransformUtils.forName("dagger.internal.c", "com.byted.broadcast.lite").toString() + ZeusTransformUtils.forName("dagger.internal.b", "com.byted.broadcast.lite").toString() + ZeusTransformUtils.forName("com.bytedance.android.live.browser.a.l", "com.byted.broadcast.lite").toString());
                    return;
                } catch (Exception e3) {
                    com.bytedance.android.live.core.b_.a.b("TTLiveSDKContext", "initComponents error reflect error", e3);
                    return;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_KtvServiceDummy, "com.byted.broadcast.lite"));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        JavaCalls.newInstance(ZeusTransformUtils.forName(CLASS_NetworkService, "com.byted.broadcast.lite"), new Object[]{new JavaCalls.JavaParam(IHostNetwork.class, iHostService2.network())});
        JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_IFANSSERVICE, "com.byted.broadcast.lite"));
        JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_LiveActionHandlerImpl, "com.byted.broadcast.lite"));
        initComponent(CLASS_PullStreamService);
        JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_LiveSDKService, "com.byted.broadcast.lite"));
        initComponent(CLASS_InteractService);
        initComponent(CLASS_BarrageService);
        JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_LottieService, "com.byted.broadcast.lite"));
        initComponent(CLASS_FeedUrlService);
        a.a(IPerformanceManager.class, CLASS_PERFORMANCE_MANAGER);
        JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_ExternalFunctionInjectorService, "com.byted.broadcast.lite"));
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_InteractGameService, "com.byted.broadcast.lite"));
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_InteractGameMonitorService, "com.byted.broadcast.lite"));
        } catch (Throwable th2) {
            th2.printStackTrace();
            try {
                JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_InteractGameServiceDummy, "com.byted.broadcast.lite"));
                JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_InteractGameMonitorServiceDummy, "com.byted.broadcast.lite"));
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_RechargeService, "com.byted.broadcast.lite"));
        } catch (Exception e5) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.live.recharge.RechargeService", e5);
        }
        JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_LiveAd, "com.byted.broadcast.lite"));
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_AutoService, "com.byted.broadcast.lite"));
        } catch (Exception e6) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.livesdk.liveautolite_impl.service.AutoService", e6);
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_BroadcastBaseService, "com.byted.broadcast.lite"));
        } catch (Exception e7) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.live.broadcast.base.BroadcastBaseService", e7);
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_BroadcastService, "com.byted.broadcast.lite"));
        } catch (Exception unused) {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_BroadcastServiceDummy, "com.byted.broadcast.lite"));
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_AudienceSDKService, "com.byted.broadcast.lite"));
        } catch (Exception e8) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.livesdk.chatroom.AudienceSDKServiceImpl", e8);
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_PushStreamService, "com.byted.broadcast.lite"));
        } catch (Exception e9) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.live.pushstream.PushStreamService", e9);
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_BroadcastSDKService, "com.byted.broadcast.lite"));
        } catch (Exception e10) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.livesdk.chatroom.broadcast.BroadcastSDKServiceImpl", e10);
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_FloatWindowService, "com.byted.broadcast.lite"));
        } catch (Exception e11) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.livesdk.floatview.VideoFloatWindowOuterService", e11);
        }
        JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_EmojiService, "com.byted.broadcast.lite"));
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_MediaService, "com.byted.broadcast.lite"));
        } catch (Exception e12) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.live.media.impl.MediaService", e12);
        }
        JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_TextMessageService, "com.byted.broadcast.lite"));
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_LiveBasicAbility, "com.byted.broadcast.lite"));
        } catch (Exception e13) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.livesdk.ability.LiveBasicAbility", e13);
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_IdentityVerifyService, "com.byted.broadcast.lite"));
        } catch (Exception e14) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.livesdk.verification.impl.IdentityVerifyServiceImpl", e14);
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_AccountAuthService, "com.byted.broadcast.lite"));
        } catch (Exception e15) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.livesdk.account.impl.AuthAbilityService", e15);
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_InnerAuthRoutine, "com.byted.broadcast.lite"));
        } catch (Exception e16) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.openlive.auth.AuthRoutine", e16);
        }
        a.a(IFollowTool.class, CLASS_FollowTool);
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_InternalFollowTool, "com.byted.broadcast.lite"));
        } catch (Exception e17) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", e17.getStackTrace());
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_CustomizeTool, "com.byted.broadcast.lite"));
        } catch (Exception e18) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", e18.getStackTrace());
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_BroadcastMiniAppService, "com.byted.broadcast.lite"));
        } catch (Exception e19) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.live.broadcast.miniapp.BroadcastMiniAppService", e19);
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_BroadcastMiniAppConstantService, "com.byted.broadcast.lite"));
        } catch (Exception e20) {
            com.bytedance.android.live.core.b_.a.a(4, "LiveSdkInit", "init class error:com.bytedance.android.live.broadcast.miniapp.MiniAppConstantServiceImpl", e20);
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_RecommendControllerService, "com.byted.broadcast.lite"));
        } catch (Exception e21) {
            e21.printStackTrace();
        }
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(CLASS_FeedProviderService, "com.byted.broadcast.lite"));
        } catch (Exception e22) {
            e22.printStackTrace();
        }
        new LiveStateChecker();
    }

    private static void initComponent(String str) {
        initComponent(str, false);
    }

    private static void initComponent(String str, boolean z) {
        try {
            JavaCalls.newEmptyInstance(ZeusTransformUtils.forName(str, "com.byted.broadcast.lite"));
        } catch (Throwable th) {
            if (z) {
                throw new RuntimeException(th);
            }
            th.printStackTrace();
        }
    }

    private static void initLivePlayer() {
        LivePlayer.playerService().inject(new com.bytedance.android.livesdk.player.k());
        com.bytedance.android.live.m.e.a((Class<ILivePlayerService>) ILivePlayerService.class, LivePlayer.playerService());
        com.bytedance.android.live.m.e.a((Class<ILivePlayerClientPool>) ILivePlayerClientPool.class, LivePlayer.playerService().livePlayerClientPool());
    }

    private static void setupSDKContext() {
        ILiveBasicAbility iLiveBasicAbility = (ILiveBasicAbility) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveBasicAbility.class), ILiveBasicAbility.class, "com.byted.broadcast.lite");
        if (iLiveBasicAbility != null) {
            iLiveBasicAbility.setupLiveCoreSDKEnv();
            iLiveBasicAbility.setupLivePlayerSDKEnv();
        }
    }

    private static void setupCertModule() {
        IIdentityVerifyService iIdentityVerifyService = (IIdentityVerifyService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IIdentityVerifyService.class), IIdentityVerifyService.class, "com.byted.broadcast.lite");
        if (iIdentityVerifyService != null) {
            iIdentityVerifyService.a();
        }
    }

    public static void setHostServiceWrapper(com.bytedance.android.livesdk.al.d dVar) {
        sHostServiceWrapper = (com.bytedance.android.livesdk.al.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.livesdk.al.d.class, "com.byted.broadcast.lite");
    }

    public static String getLiveHostDomain() {
        return ((IHostNetwork) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostNetwork.class), IHostNetwork.class, "com.byted.broadcast.lite")).getHostDomain();
    }

    public static com.bytedance.android.livesdk.al.d getHostService() {
        return sHostServiceWrapper;
    }

    public static ILiveService getLiveService() {
        return (ILiveService) ZeusTransformUtils.preCheckCast(getServiceInternal(ILiveService.class), ILiveService.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T getService(Class<T> cls) {
        return (T) sServices.get(cls);
    }

    public static <T> void registerService(Class<T> cls, T t) {
        sServices.put(cls, t);
    }

    static <T> void unRegisterService(Class<T> cls, T t) {
        sServices.remove(cls, t);
    }

    private static <T> T getServiceInternal(Class<T> cls) {
        return (T) sServices.get(cls);
    }

    public static void delayInit() {
        if (LiveSdkInitHelper.isEnableLauncherOpt()) {
            LiveSdkInitHelper.getLiveExecutor().execute(new Runnable() { // from class: com.bytedance.android.livesdk.-$$Lambda$TTLiveSDKContext$WMVc16eX3JXZjAlTAqQVrnswKFc
                @Override // java.lang.Runnable
                public final void run() {
                    com.bytedance.android.livesdk.launch.b.a().c();
                }
            });
        } else {
            com.bytedance.android.livesdk.launch.b.a().c();
        }
        if (isLocalTest(getHostService())) {
            bb.a().b();
        }
    }

    public static void initGiftResource() {
        if (com.bytedance.android.live.m.e.a(IGiftService.class) == null) {
            return;
        }
        ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).initGiftResourceManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getHostService().a().context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.-$$Lambda$TTLiveSDKContext$1xEICTDGU6tUcZ-RPkbuntoo9Wc
            public final void subscribe(ObservableEmitter observableEmitter) {
                TTLiveSDKContext.lambda$initGiftResource$2(observableEmitter);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initGiftResource$2(ObservableEmitter observableEmitter) throws Exception {
        ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).syncGiftList();
    }

    private static boolean isLocalTest(com.bytedance.android.livesdk.al.d dVar) {
        com.bytedance.android.livesdk.al.d dVar2 = (com.bytedance.android.livesdk.al.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.livesdk.al.d.class, "com.byted.broadcast.lite");
        if (dVar2 == null) {
            return false;
        }
        String channel = dVar2.a().getChannel();
        return "local_test".equals(channel) || "test".equals(channel);
    }
}
