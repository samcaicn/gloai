package com.yunke.helper.ui.home.adapter.provider;
public final class HomeFunctionItemProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static HomeFunctionItemProvider()
    {
        return;
    }

    public HomeFunctionItemProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.helper.ui.ActivityIntentEntity p4)
    {
        int v0_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        if (p4.o() != 0) {
            v0_5 = 0;
        } else {
            v0_5 = 1;
        }
        p3.setGone(2131363650, v0_5);
        p3.setText(2131365595, p4.c());
        p3.setImageResource(2131363583, p4.b());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.ui.ActivityIntentEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 2;
    }

    public int getLayoutId()
    {
        return 2131559605;
    }
}
