package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiPhotoChooseDialogAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiPhotoChooseDialogAdapter()
    {
        return;
    }

    public AiPhotoChooseDialogAdapter()
    {
        super(2131559542, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.common.net.entity.EnterpriseEntity p4)
    {
        com.bumptech.glide.m v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        com.bumptech.glide.m v0_9 = p4.isChoose();
        android.view.View vtmp2 = p3.getView(2131363573);
        if (v0_9 == null) {
            v0_1 = 8;
        } else {
            v0_1 = 0;
        }
        ((android.widget.ImageView) vtmp2).setVisibility(v0_1);
        if (!android.text.TextUtils.isEmpty(p4.getIcon())) {
            com.bumptech.glide.b.F(this.getContext()).O(p4.getIcon()).p1(((android.widget.ImageView) p3.getView(2131363571)));
            return;
        } else {
            com.bumptech.glide.b.F(this.getContext()).M(Integer.valueOf(2131232475)).p1(((android.widget.ImageView) p3.getView(2131363571)));
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.EnterpriseEntity) p2));
        return;
    }
}
