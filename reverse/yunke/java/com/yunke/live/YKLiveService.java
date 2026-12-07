package com.yunke.live;
public final class YKLiveService extends com.yunke.api.live.LiveService {
    public static final com.yunke.live.YKLiveService$Companion Companion;
    private static final com.yunke.live.YKLiveService instance;
    private com.yunke.live.business.DirectorController directorController;
    private final kotlin.c executorService$delegate;
    private com.yunke.live.business.hook.image.BaseImageHookManager imageHookManager;
    private boolean isPreparing;
    private final kotlin.c liveRepository$delegate;
    private k3.a mHomeUICallback;
    private com.yunke.live.business.hook.audio.AudioPCMHookManager pcmHookManager;

    static YKLiveService()
    {
        com.yunke.live.YKLiveService.Companion = new com.yunke.live.YKLiveService$Companion(0);
        com.yunke.live.YKLiveService.instance = com.yunke.live.YKLiveService$a.a.a();
        return;
    }

    private YKLiveService()
    {
        this.liveRepository$delegate = kotlin.d.a(com.yunke.live.YKLiveService$liveRepository$2.INSTANCE);
        this.executorService$delegate = kotlin.d.a(com.yunke.live.YKLiveService$executorService$2.INSTANCE);
        return;
    }

    public synthetic YKLiveService(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic com.yunke.live.business.DirectorController access$getDirectorController$p(com.yunke.live.YKLiveService p0)
    {
        return p0.directorController;
    }

    public static final synthetic com.yunke.live.YKLiveService access$getInstance$cp()
    {
        return com.yunke.live.YKLiveService.instance;
    }

    public static final synthetic com.yunke.live.data.LiveRepository access$getLiveRepository(com.yunke.live.YKLiveService p0)
    {
        return p0.getLiveRepository();
    }

    public static final synthetic void access$notifyMainSaveStartLive(com.yunke.live.YKLiveService p0, com.yunke.api.live.model.LiveInfo p1)
    {
        p0.notifyMainSaveStartLive(p1);
        return;
    }

    public static final synthetic void access$notifyMainSaveStopLive(com.yunke.live.YKLiveService p0, long p1)
    {
        p0.notifyMainSaveStopLive(p1);
        return;
    }

    private final java.util.concurrent.ExecutorService getExecutorService()
    {
        java.util.concurrent.ExecutorService v1_2 = this.executorService$delegate.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getValue(...)");
        return ((java.util.concurrent.ExecutorService) v1_2);
    }

    public static final com.yunke.live.YKLiveService getInstance()
    {
        return com.yunke.live.YKLiveService.Companion.getInstance();
    }

    private final com.yunke.live.data.LiveRepository getLiveRepository()
    {
        return ((com.yunke.live.data.LiveRepository) this.liveRepository$delegate.getValue());
    }

    private final void initDisableVoip()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.live.YKLiveService$initDisableVoip$1(0), 3, 0);
        return;
    }

    private final void initLiveConfig()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.YKLiveService$initLiveConfig$1(0), 3, 0);
        return;
    }

    private final void initMqtt()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.live.YKLiveService$initMqtt$1(this, 0), 3, 0);
        return;
    }

    private final void notifyMainSaveStartLive(com.yunke.api.live.model.LiveInfo p3)
    {
        android.os.RemoteException v2_1 = this.mHomeUICallback;
        if (v2_1 != null) {
            try {
                v2_1.i(com.yunke.base.utils.JsonUtils.a.d(p3));
                return;
            } catch (android.os.RemoteException v2_3) {
                Object[] v0_1 = new Object[0];
                timber.log.Timber.a.t(v2_3, "notifyMainSaveStartLive", v0_1);
                return;
            }
        } else {
            timber.log.Timber$a v3_1 = new Object[0];
            timber.log.Timber.a.r("notifyMainSaveStartLive: IHomeUICallback 未绑定，跳过主进程持久化", v3_1);
            return;
        }
    }

    private final void notifyMainSaveStopLive(long p2)
    {
        android.os.RemoteException v1_1 = this.mHomeUICallback;
        if (v1_1 != null) {
            try {
                v1_1.I(p2);
                return;
            } catch (android.os.RemoteException v1_3) {
                Object[] v3_1 = new Object[0];
                timber.log.Timber.a.t(v1_3, "notifyMainSaveStopLive", v3_1);
                return;
            }
        } else {
            timber.log.Timber$a v2_1 = new Object[0];
            timber.log.Timber.a.r("notifyMainSaveStopLive: IHomeUICallback 未绑定，跳过主进程持久化", v2_1);
            return;
        }
    }

    private final void startUpgradeService()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.YKLiveService$startUpgradeService$1(0), 3, 0);
        return;
    }

    public final void changePickUp(boolean p4)
    {
        int v0_0 = this.getLivingInfo();
        if ((v0_0 == 0) || (v0_0.isNewInfo() != 1)) {
            float v3_4;
            int v0_4 = com.yunke.api.live.LiveConfig.a;
            v0_4.w0(p4);
            com.yunke.api.live.model.TaskInfo v1_0 = this.getAudioPCMHookManager();
            float v3_1 = this.getLivingInfo();
            if (v3_1 == 0) {
                v3_4 = v0_4.x();
            } else {
                float v3_2 = v3_1.getTaskInfo();
                if (v3_2 == 0) {
                } else {
                    float v3_3 = v3_2.getMicVolume();
                    if (v3_3 == 0) {
                    } else {
                        v3_4 = v3_3.floatValue();
                    }
                }
            }
            v1_0.setPickUp(p4, v3_4);
            return;
        } else {
            int v0_3;
            v0_0.getTaskInfo().setLiveRadio(p4);
            float v3_5 = this.getAudioPCMHookManager();
            int v0_2 = v0_0.getTaskInfo().getMicVolume();
            if (v0_2 == 0) {
                v0_3 = 0;
            } else {
                v0_3 = v0_2.floatValue();
            }
            v3_5.setPickUp(p4, v0_3);
            return;
        }
    }

    public final void changePickUp(boolean p4, float p5)
    {
        com.yunke.api.live.model.TaskInfo v0_0 = this.getLivingInfo();
        if ((v0_0 == null) || (v0_0.isNewInfo() != 1)) {
            com.yunke.api.live.model.TaskInfo v0_2 = com.yunke.api.live.LiveConfig.a;
            v0_2.w0(p4);
            v0_2.u0(p5);
            this.getAudioPCMHookManager().setPickUp(p4, p5);
            return;
        } else {
            v0_0.getTaskInfo().setLiveRadio(p4);
            v0_0.getTaskInfo().setMicVolume(Float.valueOf(p5));
            this.getAudioPCMHookManager().setPickUp(p4, p5);
            return;
        }
    }

    public void closeLiveByRpa(long p1, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveTaskId");
        com.yunke.rpa.YKRpaService.Companion.getInstance().stopLive(Long.valueOf(p1), p3);
        return;
    }

    public final void destroy()
    {
        int v3_1 = this.directorController;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("directorController");
            v3_1 = 0;
        }
        com.yunke.live.business.DirectorController.G(v3_1, 0, 1, 0);
        return;
    }

    public void dismissDebugWindowOneTime()
    {
        com.yunke.rpa.YKRpaService.Companion.getInstance().dismissDebugWindowOneTime();
        return;
    }

    public final com.yunke.live.business.hook.audio.AudioPCMHookManager getAudioPCMHookManager()
    {
        int v0_1 = this.pcmHookManager;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("pcmHookManager");
            v0_1 = 0;
        }
        return v0_1;
    }

    public final com.yunke.live.business.DirectorController getDirectorController()
    {
        int v0_1 = this.directorController;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("directorController");
            v0_1 = 0;
        }
        return v0_1;
    }

    public final String getDyTickParams()
    {
        String v1_0 = com.yunke.rpa.business.scripts.douyin.g.b;
        if (v1_0 == null) {
            v1_0 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().b("app_dy_hook_params");
            if ((v1_0 == null) || (kotlin.text.StringsKt__StringsKt.W(v1_0))) {
                v1_0 = 0;
            }
            com.yunke.rpa.business.scripts.douyin.g.b = v1_0;
        }
        if (v1_0 == null) {
            v1_0 = "{\n    \"LiveStreamBuilder\":[\n        {\n            \"version\":390000,\n            \"className\":\"X.0zgW\",\n            \"method\":\"LIZLLL\"\n        },\n        {\n            \"version\":0,\n            \"className\":\"X.0zgW\",\n            \"method\":\"LIZLLL\"\n        }\n    ]\n}";
        }
        return v1_0;
    }

    public int getGreenLevel()
    {
        return com.yunke.api.live.LiveConfig.a.r();
    }

    public int getGreenMax()
    {
        return com.yunke.api.live.LiveConfig.a.s();
    }

    public int getGreenMin()
    {
        return com.yunke.api.live.LiveConfig.a.t();
    }

    public final com.yunke.live.business.hook.image.BaseImageHookManager getImageHookManager()
    {
        int v0_1 = this.imageHookManager;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("imageHookManager");
            v0_1 = 0;
        }
        return v0_1;
    }

    public com.yunke.api.live.model.LiveInfo getLivingInfo()
    {
        com.yunke.api.live.model.LiveInfo v0_1 = this.directorController;
        if (v0_1 != null) {
            return v0_1.h();
        } else {
            return 0;
        }
    }

    public final k3.a getMHomeUICallback()
    {
        return this.mHomeUICallback;
    }

    public void getRemoteTaskNow()
    {
        return;
    }

    public long getStartLiveTime()
    {
        int v2_1 = this.directorController;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("directorController");
            v2_1 = 0;
        }
        return v2_1.j();
    }

    public final java.util.concurrent.ExecutorService getThreadPool()
    {
        return this.getExecutorService();
    }

    public void init(android.app.Application p2)
    {
        com.yunke.live.business.HeadsetDetectionManager v0_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        com.yunke.rpa.YKRpaService.Companion.getInstance().init(p2);
        this.directorController = new com.yunke.live.business.DirectorController();
        this.pcmHookManager = new com.yunke.live.business.hook.audio.AudioPCMHookManager(p2);
        if (!com.yunke.base.utils.o.a.c()) {
            v0_5 = new com.yunke.live.business.hook.image.d(p2);
        } else {
            v0_5 = new com.yunke.live.business.hook.image.c(p2);
        }
        this.imageHookManager = v0_5;
        com.yunke.live.business.HeadsetDetectionManager.a.d(p2);
        this.initDisableVoip();
        this.initMqtt();
        this.startUpgradeService();
        this.initLiveConfig();
        return;
    }

    public void initLS()
    {
        com.yunke.api.live.LanSoContext.m(com.yunke.api.live.LanSoContext.a, com.yunke.api.live.YKLiveAppContext.Companion.getContext(), 0, 0, 6, 0);
        return;
    }

    public final boolean isAudioHookStart()
    {
        boolean v0_1 = this.pcmHookManager;
        if (!v0_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("pcmHookManager");
            v0_1 = 0;
        }
        return v0_1.isAudioHookStart();
    }

    public boolean isDebugWindowShow()
    {
        return com.yunke.rpa.YKRpaService.Companion.getInstance().isDebugWindowShow();
    }

    public boolean isGreenMattingAuth()
    {
        return com.yunke.api.live.LanSoContext.a.n();
    }

    public final boolean isInteractionAudioPlaying()
    {
        boolean v0_1 = this.directorController;
        if (!v0_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("directorController");
            v0_1 = 0;
        }
        return v0_1.r();
    }

    public final boolean isInterceptDanmu(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        boolean v1_1 = this.directorController;
        if (!v1_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("directorController");
            v1_1 = 0;
        }
        return v1_1.s(p2);
    }

    public boolean isLayerRenderAuth()
    {
        return com.yunke.api.live.LanSoContext.a.o();
    }

    public boolean isLiving()
    {
        boolean v0_1 = this.directorController;
        if (v0_1) {
            return v0_1.t();
        } else {
            return 0;
        }
    }

    public boolean isPlayOnline()
    {
        return com.yunke.api.live.LiveConfig.a.y();
    }

    public final boolean isPreparing()
    {
        return this.isPreparing;
    }

    public boolean isRoot()
    {
        if (!com.yunke.base.utils.DeviceBrandUtil.a.k()) {
            return 0;
        } else {
            return com.yunke.base.utils.RootUtils.h();
        }
    }

    public void killProcess()
    {
        android.os.Process.killProcess(android.os.Process.myPid());
        return;
    }

    public final void playInteractionAudio(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        int v1_1 = this.directorController;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("directorController");
            v1_1 = 0;
        }
        v1_1.x(p2);
        return;
    }

    public final void setHomeUICallback(k3.a p1)
    {
        this.mHomeUICallback = p1;
        return;
    }

    public final void setMHomeUICallback(k3.a p1)
    {
        this.mHomeUICallback = p1;
        return;
    }

    public void setPlayOnline(boolean p1)
    {
        com.yunke.api.live.LiveConfig.a.E0(p1);
        return;
    }

    public void setPrepareState(boolean p1)
    {
        this.isPreparing = p1;
        return;
    }

    public final void setPreparing(boolean p1)
    {
        this.isPreparing = p1;
        return;
    }

    public void showDebugWindow(boolean p1)
    {
        com.yunke.rpa.YKRpaService.Companion.getInstance().showDebugWindow(p1);
        return;
    }

    public void showDebugWindowIfNeed()
    {
        com.yunke.rpa.YKRpaService.Companion.getInstance().showDebugWindowIfNeed();
        return;
    }

    public boolean startLive(com.yunke.api.live.model.LiveInfo p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "liveInfo");
        com.yunke.live.business.guitask.TaskExecutor.Companion.getInstance().g();
        timber.log.Timber$a v0_1 = this.directorController;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("directorController");
            v0_1 = 0;
        }
        if (!v0_1.t()) {
            if (p11.getTaskInfo().isTaskValid()) {
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.live.YKLiveService$startLive$1(this, p11, 0), 3, 0);
                return 1;
            } else {
                Object[] v1_0 = new Object[0];
                timber.log.Timber.a.k("无效任务", v1_0);
                this.stopTask(p11);
                return 0;
            }
        } else {
            Object[] v11_1 = new Object[0];
            timber.log.Timber.a.k("正在直播中，忽略", v11_1);
            return 0;
        }
    }

    public void stopCurrentLive()
    {
        int v0_0 = this.directorController;
        String v1 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("directorController");
            v0_0 = 0;
        }
        com.yunke.live.business.DirectorController.G(v0_0, 0, 1, 0);
        String v4_2 = this.imageHookManager;
        if (v4_2 != null) {
            v1 = v4_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("imageHookManager");
        }
        v1.u();
        return;
    }

    public void stopCurrentLiveWithOutRpa()
    {
        int v0_0 = this.getLivingInfo();
        if (v0_0 != 0) {
            this.stopTask(v0_0);
        }
        com.yunke.rpa.YKRpaService.Companion.getInstance().stopLiveManual(this.getLivingInfo());
        int v0_1 = this.directorController;
        String v1_0 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("directorController");
            v0_1 = 0;
        }
        v0_1.F(1);
        String v3_1 = this.imageHookManager;
        if (v3_1 != null) {
            v1_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("imageHookManager");
        }
        v1_0.u();
        return;
    }

    public void stopImageHook()
    {
        com.yunke.live.business.hook.image.BaseImageHookManager v0_1 = this.imageHookManager;
        if (v0_1 != null) {
            v0_1.u();
        }
        return;
    }

    public final void stopInteractionAudio()
    {
        int v0_1 = this.directorController;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("directorController");
            v0_1 = 0;
        }
        v0_1.E();
        return;
    }

    public final void stopTask(long p9, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskId");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.live.YKLiveService$stopTask$2(this, p11, p9, 0), 3, 0);
        return;
    }

    public void stopTask(com.yunke.api.live.model.LiveInfo p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveInfo");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.live.YKLiveService$stopTask$1(p8, this, 0), 3, 0);
        return;
    }

    public final kotlinx.coroutines.flow.y subscribeLiveState()
    {
        return com.yunke.live.business.LiveStateManager.a.a();
    }

    public boolean useDyLivePro()
    {
        return com.yunke.api.live.LiveConfig.a.B();
    }

    public boolean useNewInteractionService()
    {
        return com.yunke.api.home.e.a.p();
    }
}
