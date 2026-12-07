package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiWorksChooseListItemAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiWorksChooseListItemAdapter()
    {
        return;
    }

    public AiWorksChooseListItemAdapter()
    {
        super(2131559569, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.common.net.entity.MaterialMsgsEntity p10)
    {
        int v10_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        p9.setText(2131365595, p10.getFileName());
        ((android.widget.CheckBox) p9.getView(2131362080)).setChecked(p10.isSelected());
        if (android.text.TextUtils.isEmpty(p10.getFileName())) {
            v10_1 = "";
        } else {
            com.yunke.material.MaterialFileBigEnum$Companion v0_6 = p10.getFileName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "item.fileName");
            if (kotlin.text.StringsKt.endsWith$default(v0_6, ".", 0, 2, 0)) {
            } else {
                com.yunke.material.MaterialFileBigEnum$Companion v0_8 = p10.getFileName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "item.fileName");
                String v2_1 = p10.getFileName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "item.fileName");
                v10_1 = v0_8.substring((kotlin.text.StringsKt.lastIndexOf$default(v2_1, ".", 0, 0, 6, 0) + 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "this as java.lang.String).substring(startIndex)");
            }
        }
        int v10_5;
        android.widget.ImageView v9_2 = ((android.widget.ImageView) p9.getView(2131363625));
        int v10_4 = com.yunke.material.MaterialFileBigEnum.c.a(v10_1);
        if (v10_4 == 0) {
            v10_5 = 2131232539;
        } else {
            v10_5 = v10_4.intValue();
        }
        v9_2.setImageResource(v10_5);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.MaterialMsgsEntity) p2));
        return;
    }
}
