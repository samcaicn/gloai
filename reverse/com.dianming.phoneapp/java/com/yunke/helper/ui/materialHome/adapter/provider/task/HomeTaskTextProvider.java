package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class HomeTaskTextProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static HomeTaskTextProvider()
    {
        return;
    }

    public HomeTaskTextProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.helper.entity.TaskMultiEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        com.yunke.util.LogUtils.a.c("----HomeTaskTextProvider-----immmmm");
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.a.k();
    }

    public int getLayoutId()
    {
        return 2131559621;
    }
}
