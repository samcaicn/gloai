package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class HomeTaskLinkProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static HomeTaskLinkProvider()
    {
        return;
    }

    public HomeTaskLinkProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.helper.entity.TaskMultiEntity p7)
    {
        String v7_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        com.yunke.common.h.a().j(this.getContext(), com.yunke.common.utils.o.e(p7.getTaskEntity().getImagePath()), ((android.widget.ImageView) p6.getView(2131363617)), 2131231034);
        if (!android.text.TextUtils.isEmpty(p7.getTaskEntity().getTitle())) {
            v7_2 = p7.getTaskEntity().getTitle();
        } else {
            v7_2 = "";
        }
        p6.setText(2131365477, v7_2);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.a.g();
    }

    public int getLayoutId()
    {
        return 2131559617;
    }
}
