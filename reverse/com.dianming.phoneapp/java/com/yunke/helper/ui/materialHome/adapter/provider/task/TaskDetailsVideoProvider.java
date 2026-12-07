package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class TaskDetailsVideoProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskDetailsVideoProvider()
    {
        return;
    }

    public TaskDetailsVideoProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.helper.entity.TaskMultiEntity p5)
    {
        com.yunke.common.util.GlideUtils v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        if (p5.getTaskEntity().getTui() == null) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        p4.setGone(2131362484, v0_1);
        com.yunke.common.util.GlideUtils.a.B(this.getContext(), p5.getTaskEntity().getVideoUrl(), ((android.widget.ImageView) p4.getView(2131363631)), 1082130432);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.a.l();
    }

    public int getLayoutId()
    {
        return 2131559710;
    }
}
