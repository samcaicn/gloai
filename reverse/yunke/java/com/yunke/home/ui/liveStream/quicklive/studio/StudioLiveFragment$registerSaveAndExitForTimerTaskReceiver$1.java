package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$registerSaveAndExitForTimerTaskReceiver$1 extends android.content.BroadcastReceiver {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;

    public StudioLiveFragment$registerSaveAndExitForTimerTaskReceiver$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onReceive(android.content.Context p1, android.content.Intent p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$registerSaveAndExitForTimerTaskReceiver$1$onReceive$1 v1_0;
        if (p2 == null) {
            v1_0 = 0;
        } else {
            v1_0 = p2.getAction();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "com.yunke.home.action.SAVE_AND_EXIT_FOR_TIMER_TASK")) {
            this.a.M2(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$registerSaveAndExitForTimerTaskReceiver$1$onReceive$1.INSTANCE);
            return;
        } else {
            return;
        }
    }
}
