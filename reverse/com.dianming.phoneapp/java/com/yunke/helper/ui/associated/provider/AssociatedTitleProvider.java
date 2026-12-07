package com.yunke.helper.ui.associated.provider;
public final class AssociatedTitleProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AssociatedTitleProvider()
    {
        return;
    }

    public AssociatedTitleProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.helper.entity.AssociatedMultiEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        if (!android.text.TextUtils.isEmpty(p3.getTitle())) {
            p2.setText(2131366050, p3.getTitle());
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.AssociatedMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 0;
    }

    public int getLayoutId()
    {
        return 2131559556;
    }
}
