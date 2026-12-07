package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiEmployeesListItemAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiEmployeesListItemAdapter()
    {
        return;
    }

    public AiEmployeesListItemAdapter()
    {
        super(2131559568, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.repository.model.GetEnterpriseAiListModel p4)
    {
        String v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        if (!android.text.TextUtils.isEmpty(p4.getName())) {
            v0_1 = p4.getName();
        } else {
            v0_1 = p4.getModel_name();
        }
        String v0_5;
        p3.setText(2131366203, v0_1);
        if (!android.text.TextUtils.isEmpty(p4.getRemark())) {
            v0_5 = p4.getRemark();
        } else {
            v0_5 = p4.getProvider();
        }
        p3.setText(2131365207, v0_5);
        ((android.widget.CheckBox) p3.getView(2131362080)).setChecked(p4.isSelected());
        if (android.text.TextUtils.isEmpty(p4.getIcon())) {
            com.bumptech.glide.b.F(this.getContext()).O("").p1(((android.widget.ImageView) p3.getView(2131363851)));
            return;
        } else {
            com.bumptech.glide.b.F(this.getContext()).O(p4.getIcon()).p1(((android.widget.ImageView) p3.getView(2131363851)));
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.GetEnterpriseAiListModel) p2));
        return;
    }
}
