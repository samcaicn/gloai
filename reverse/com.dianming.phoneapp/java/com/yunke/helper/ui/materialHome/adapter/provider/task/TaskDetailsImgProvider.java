package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class TaskDetailsImgProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskDetailsImgProvider()
    {
        return;
    }

    public TaskDetailsImgProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.helper.entity.TaskMultiEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        com.yunke.common.view.NineGridImageView v2_2 = ((com.yunke.common.view.NineGridImageView) p2.getView(2131363351));
        v2_2.setAdapter(new com.yunke.helper.ui.materialHome.adapter.provider.task.TaskDetailsImgProvider$convert$1(v2_2, p3));
        v2_2.setImagesData(p3.getTaskEntity().getPics());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.a.f();
    }

    public int getLayoutId()
    {
        return 2131559708;
    }
}
