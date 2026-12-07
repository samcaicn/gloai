package com.yunke.helper.ui.materialHome.adapter;
public final class MaterialLabelSettingAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable = 8;
    private boolean mIsEdit;

    static MaterialLabelSettingAdapter()
    {
        return;
    }

    public MaterialLabelSettingAdapter(boolean p4)
    {
        super(2131559657, 0, 2, 0);
        super.mIsEdit = p4;
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.common.net.entity.MaterialGroupNameEntity p5)
    {
        int v0_7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        if (!this.mIsEdit) {
            v0_7 = 2131231584;
        } else {
            v0_7 = 2131231583;
        }
        p4.setImageResource(2131363642, v0_7);
        int v0_1 = p5.getMaterialCount();
        int v1_1 = new StringBuilder();
        v1_1.append("(共计");
        v1_1.append(v0_1);
        v1_1.append("条素材)");
        p4.setText(2131365225, v1_1.toString());
        p4.setText(2131365595, p5.getName());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.MaterialGroupNameEntity) p2));
        return;
    }

    public final void setIsEdit(boolean p1)
    {
        this.mIsEdit = p1;
        this.notifyDataSetChanged();
        return;
    }
}
