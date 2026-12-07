package com.yunke.helper.ui.home.adapter.provider;
public final class HomeFunctionTitleProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static HomeFunctionTitleProvider()
    {
        return;
    }

    public HomeFunctionTitleProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.helper.ui.ActivityIntentEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        p2.setText(2131365749, p3.c());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.ui.ActivityIntentEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559606;
    }
}
