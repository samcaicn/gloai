package com.yunke.home.ui.liveStream;
final class QuickLiveViewModel$startLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;
    final synthetic com.yunke.home.ui.liveStream.QuickLiveViewModel this$0;

    public QuickLiveViewModel$startLive$1(com.yunke.home.ui.liveStream.QuickLiveViewModel p1, com.yunke.api.live.model.LiveInfo p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$liveInfo = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.QuickLiveViewModel$startLive$1(this.this$0, this.$liveInfo, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel$startLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v4_1 = new IllegalStateException;
            v4_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_1;
        } else {
            kotlin.e.b(p5);
            com.yunke.home.model.MaterialDownloadManager.INSTANCE.cancelAll();
            com.yunke.base.YKAppContext v5_2 = com.yunke.home.ui.liveStream.QuickLiveViewModel.w(this.this$0);
            String v0_2 = this.$liveInfo.getTaskInfo();
            com.yunke.api.live.model.LiveInfo v1_3 = ((Integer) this.this$0.N().getValue());
            if (v1_3 == null) {
                v1_3 = d4.a.c(0);
            }
            v5_2.s(v0_2, v1_3.intValue());
            String v0_3 = this.$liveInfo;
            com.yunke.api.live.model.LiveInfo v1_6 = new StringBuilder();
            v1_6.append("任务：");
            v1_6.append(v0_3);
            com.yunke.api.live.model.LiveInfo v1_7 = new Object[0];
            timber.log.Timber.a.a(v1_6.toString(), v1_7);
            com.yunke.base.YKAppContext v5_5 = com.yunke.base.YKAppContext.Companion;
            v5_5.getContext().getLiveService().startLive(this.$liveInfo);
            com.yunke.home.ui.liveStream.QuickLiveViewModel.A(this.this$0).setValue(d4.a.a(1));
            com.android.lib.base.utils.l.a.d(v5_5.getContext(), "直播任务已开始");
            return kotlin.l.a;
        }
    }
}
