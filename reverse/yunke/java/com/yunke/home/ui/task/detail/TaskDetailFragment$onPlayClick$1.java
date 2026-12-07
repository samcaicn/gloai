package com.yunke.home.ui.task.detail;
final class TaskDetailFragment$onPlayClick$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.task.detail.TaskDetailFragment this$0;

    public TaskDetailFragment$onPlayClick$1(com.yunke.home.ui.task.detail.TaskDetailFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.ui.task.detail.c) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.ui.task.detail.c p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        com.yunke.home.ui.videobank.play.VideoPlayFragment v0_2 = new com.yunke.home.ui.videobank.play.VideoPlayFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        java.io.File v2_0 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), p7.c()));
        if (!w.b.a(v2_0)) {
            v1_1.putString("uri", p7.c());
        } else {
            v1_1.putString("uri", v2_0.getAbsolutePath());
        }
        v0_2.setArguments(v1_1);
        v0_2.show(this.this$0.getChildFragmentManager(), "VideoPlayFragment");
        return;
    }
}
