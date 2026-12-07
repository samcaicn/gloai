package com.yunke.api.live;
public abstract class LiveService {

    public LiveService()
    {
        return;
    }

    public static synthetic Object restartLiveProcess$suspendImpl(com.yunke.api.live.LiveService p0, kotlin.coroutines.c p1)
    {
        return d4.a.a(1);
    }

    public abstract void closeLiveByRpa(long p0, String p1);

    public abstract void dismissDebugWindowOneTime();

    public abstract int getGreenLevel();

    public abstract int getGreenMax();

    public abstract int getGreenMin();

    public abstract com.yunke.api.live.model.LiveInfo getLivingInfo();

    public abstract void getRemoteTaskNow();

    public abstract long getStartLiveTime();

    public abstract void init(android.app.Application p0);

    public abstract void initLS();

    public abstract boolean isDebugWindowShow();

    public abstract boolean isGreenMattingAuth();

    public abstract boolean isLayerRenderAuth();

    public abstract boolean isLiving();

    public abstract boolean isPlayOnline();

    public abstract boolean isRoot();

    public abstract void killProcess();

    public Object restartLiveProcess(kotlin.coroutines.c p1)
    {
        return com.yunke.api.live.LiveService.restartLiveProcess$suspendImpl(this, p1);
    }

    public abstract void setPlayOnline(boolean p0);

    public abstract void setPrepareState(boolean p0);

    public abstract void showDebugWindow(boolean p0);

    public abstract void showDebugWindowIfNeed();

    public abstract boolean startLive(com.yunke.api.live.model.LiveInfo p0);

    public abstract void stopCurrentLive();

    public abstract void stopCurrentLiveWithOutRpa();

    public abstract void stopImageHook();

    public void stopTask(com.yunke.api.live.model.LiveInfo p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "liveInfo");
        return;
    }

    public abstract boolean useDyLivePro();

    public abstract boolean useNewInteractionService();
}
