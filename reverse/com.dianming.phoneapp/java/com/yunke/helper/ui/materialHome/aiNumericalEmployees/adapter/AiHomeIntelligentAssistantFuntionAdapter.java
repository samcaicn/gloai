package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiHomeIntelligentAssistantFuntionAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static AiHomeIntelligentAssistantFuntionAdapter()
    {
        return;
    }

    public AiHomeIntelligentAssistantFuntionAdapter()
    {
        super(2131559523, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel p4)
    {
        int v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setText(2131365595, p4.i());
        int v0_7 = p4.g();
        android.view.View vtmp4 = p3.getView(2131363816);
        if (v0_7 == 0) {
            v0_1 = 4;
        } else {
            v0_1 = 0;
        }
        ((android.widget.ImageView) vtmp4).setVisibility(v0_1);
        com.bumptech.glide.b.F(this.getContext()).M(Integer.valueOf(p4.h())).p1(((android.widget.ImageView) p3.getView(2131363625)));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel) p2));
        return;
    }
}
