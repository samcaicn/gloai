package com.yunke.home.ui.main.quick;
final class MainQuickBroadcastingFragment$subscribeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment this$0;

    public MainQuickBroadcastingFragment$subscribeData$2(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p5)
    {
        if (!(p5 instanceof p.a)) {
            if ((p5 instanceof p.c)) {
                com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment v4_5 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).layoutPreLiveTask;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "layoutPreLiveTask");
                x.c.e(v4_5);
            }
            return;
        } else {
            com.yunke.home.view.DownloadProgress v0_44;
            com.yunke.home.view.DownloadProgress v0_37 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).layoutPreLiveTask;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_37, "layoutPreLiveTask");
            x.c.r(v0_37);
            com.yunke.api.live.model.TaskInfo v5_5 = ((com.yunke.home.model.vo.PreLiveInfoVO) ((p.a) p5).c());
            com.yunke.home.view.DownloadProgress v0_42 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(v5_5.getLiveInfo().getTaskInfo().getLivePlatform());
            int v1_7 = v5_5.getLiveInfo().getTaskType();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_7, "reply")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_7, "grab")) {
                    int v1_10 = new StringBuilder();
                    v1_10.append(v0_42);
                    v1_10.append("直播任务");
                    v0_44 = v1_10.toString();
                    ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).tvLiveCorner.setText("正在直播中");
                } else {
                    int v1_16 = new StringBuilder();
                    v1_16.append(v0_42);
                    v1_16.append("获取评论任务");
                    v0_44 = v1_16.toString();
                    ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).tvLiveCorner.setText("正在执行中");
                }
            } else {
                int v1_22 = new StringBuilder();
                v1_22.append(v0_42);
                v1_22.append("回复任务");
                v0_44 = v1_22.toString();
                ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).tvLiveCorner.setText("正在执行中");
            }
            ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).tvPreLiveTitle.setText(v0_44);
            if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isPlayOnline()) {
                com.yunke.home.view.DownloadProgress v0_4 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).tvPreLiveTitleDesc;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "tvPreLiveTitleDesc");
                x.c.r(v0_4);
                com.yunke.home.view.DownloadProgress v0_8 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).downloadProgress;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "downloadProgress");
                x.c.r(v0_8);
                if (v5_5.getDownloadProgress() != 100) {
                    ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).tvPreLiveTitleDesc.setText("预计延时开始");
                } else {
                    ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).tvPreLiveTitleDesc.setText("预计正常开始");
                }
                if (this.this$0.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.STARTED)) {
                    ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).downloadProgress.setProgress(v5_5.getDownloadProgress());
                }
            } else {
                com.yunke.home.view.DownloadProgress v0_31 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).tvPreLiveTitleDesc;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_31, "tvPreLiveTitleDesc");
                x.c.e(v0_31);
                com.yunke.home.view.DownloadProgress v0_36 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.this$0.getVb()).downloadProgress;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_36, "downloadProgress");
                x.c.e(v0_36);
            }
            com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment.G(this.this$0, v5_5.getLiveInfo().getTaskInfo().getStartTime());
            return;
        }
    }
}
