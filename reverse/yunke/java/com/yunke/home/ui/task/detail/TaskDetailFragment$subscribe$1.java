package com.yunke.home.ui.task.detail;
final class TaskDetailFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.task.detail.TaskDetailFragment this$0;

    public TaskDetailFragment$subscribe$1(com.yunke.home.ui.task.detail.TaskDetailFragment p1)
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
        if (!(p5 instanceof com.android.lib.base.data.a)) {
            if (!(p5 instanceof p.a)) {
                if (!(p5 instanceof p.b)) {
                    if ((p5 instanceof p.c)) {
                        ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.this$0.getVb()).baseStateLayout.q();
                    }
                    return;
                } else {
                    android.content.Context v1_0 = ((p.b) p5).a();
                    com.android.sdk.net.NetContext v2_1 = new StringBuilder();
                    v2_1.append("获取任务详情失败: ");
                    v2_1.append(v1_0);
                    com.android.sdk.net.NetContext v2_3 = new Object[0];
                    timber.log.Timber.a.d(v2_1.toString(), v2_3);
                    android.content.Context v1_3 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
                    String v5_3 = com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p5).a());
                    if (v5_3 == null) {
                        v5_3 = "获取任务详情失败";
                    }
                    com.android.lib.base.utils.l.a.d(v1_3, v5_3);
                    ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.this$0.getVb()).baseStateLayout.h();
                    return;
                }
            } else {
                com.yunke.home.ui.task.detail.TaskDetailFragment.z(this.this$0, ((com.yunke.api.live.model.CurrentTaskResponse) ((p.a) p5).c()));
                ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.this$0.getVb()).baseStateLayout.r();
                return;
            }
        } else {
            ((com.yunke.home.databinding.FragmentTaskDetailBinding) this.this$0.getVb()).baseStateLayout.i();
            return;
        }
    }
}
