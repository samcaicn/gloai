package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiNumericalEmployeesAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;
    public static final com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter$Companion Companion;
    private boolean showSetting;

    static AiNumericalEmployeesAdapter()
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter.Companion = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter$Companion(0);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter.$stable = 8;
        return;
    }

    public AiNumericalEmployeesAdapter()
    {
        super(2131559540, 0, 2, 0);
        super.showSetting = 1;
        return;
    }

    private final String truncateString(String p3)
    {
        if ((p3 != null) && (!android.text.TextUtils.isEmpty(p3))) {
            if (p3.length() > 24) {
                String v3_1 = p3.substring(0, 22);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "this as java.lang.String…ing(startIndex, endIndex)");
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append(v3_1);
                v0_2.append("...");
                return v0_2.toString();
            } else {
                return p3;
            }
        } else {
            return "";
        }
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.common.net.entity.EnterpriseEntity p7)
    {
        int v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        p6.setVisible(2131364642, this.showSetting);
        p6.setText(2131365595, p7.getName());
        p6.setText(2131365207, this.truncateString(p7.getAlert()));
        int v0_3 = p7.isChoose();
        android.view.View vtmp8 = p6.getView(2131363572);
        if (v0_3 == 0) {
            v2_0 = 8;
        } else {
            v2_0 = 0;
        }
        ((android.widget.ImageView) vtmp8).setVisibility(v2_0);
        if (!android.text.TextUtils.isEmpty(p7.getIcon())) {
            com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232475))).O(p7.getIcon()).p1(((android.widget.ImageView) p6.getView(2131363571)));
        } else {
            com.bumptech.glide.b.F(this.getContext()).M(Integer.valueOf(2131232475)).p1(((android.widget.ImageView) p6.getView(2131363571)));
        }
        android.widget.ImageView v1_15;
        com.bumptech.glide.l v7_7 = com.bumptech.glide.b.F(this.getContext());
        if (v0_3 != 0) {
            v1_15 = 2131232102;
        } else {
            v1_15 = 2131232101;
        }
        int v0_7;
        v7_7.M(Integer.valueOf(v1_15)).p1(((android.widget.ImageView) p6.getView(2131363479)));
        com.bumptech.glide.l v7_10 = com.bumptech.glide.b.F(this.getContext());
        if (v0_3 != 0) {
            v0_7 = 2131231132;
        } else {
            v0_7 = 2131232097;
        }
        v7_10.M(Integer.valueOf(v0_7)).p1(((android.widget.ImageView) p6.getView(2131363443)));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.EnterpriseEntity) p2));
        return;
    }

    public final boolean getShowSetting()
    {
        return this.showSetting;
    }

    public final void setShowSetting(boolean p1)
    {
        this.showSetting = p1;
        return;
    }
}
