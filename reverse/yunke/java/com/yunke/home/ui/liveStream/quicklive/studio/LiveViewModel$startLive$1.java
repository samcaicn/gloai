package com.yunke.home.ui.liveStream.quicklive.studio;
final class LiveViewModel$startLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel this$0;

    public LiveViewModel$startLive$1(com.yunke.api.live.model.LiveInfo p1, com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel p2, kotlin.coroutines.c p3)
    {
        this.$liveInfo = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$startLive$1(this.$liveInfo, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$startLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v3_2 = new IllegalStateException;
            v3_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_2;
        } else {
            kotlin.e.b(p4);
            com.yunke.home.model.MaterialDownloadManager.INSTANCE.cancelAll();
            String v0_1 = this.$liveInfo;
            com.yunke.api.live.model.LiveInfo v1_1 = new StringBuilder();
            v1_1.append("任务：");
            v1_1.append(v0_1);
            com.yunke.api.live.model.LiveInfo v1_3 = new Object[0];
            timber.log.Timber.a.a(v1_1.toString(), v1_3);
            String v4_2 = com.yunke.base.YKAppContext.Companion;
            v4_2.getContext().getLiveService().startLive(this.$liveInfo);
            com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel.A(this.this$0).setValue(d4.a.a(1));
            com.android.lib.base.utils.l.a.d(v4_2.getContext(), "直播任务已开始");
            return kotlin.l.a;
        }
    }
}
