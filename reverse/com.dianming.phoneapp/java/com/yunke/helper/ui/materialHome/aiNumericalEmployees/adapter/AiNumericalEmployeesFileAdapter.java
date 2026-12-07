package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiNumericalEmployeesFileAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable = 8;
    private boolean isShowDetailsView;
    private boolean isShowView;

    static AiNumericalEmployeesFileAdapter()
    {
        return;
    }

    public AiNumericalEmployeesFileAdapter()
    {
        super(2131559541, 0, 2, 0);
        super.isShowDetailsView = 1;
        return;
    }

    private final void setFileHead(android.widget.ImageView p12, String p13)
    {
        int v13_3;
        kotlin.Pair v2 = kotlin.TuplesKt.to("txt", Integer.valueOf(2131231767));
        java.util.Map v0_11 = Integer.valueOf(2131231764);
        kotlin.TuplesKt.to("doc", v0_11);
        kotlin.TuplesKt.to("docx", v0_11);
        java.util.Map v0_2 = Integer.valueOf(2131231769);
        kotlin.TuplesKt.to("xls", v0_2);
        kotlin.TuplesKt.to("xlsx", v0_2);
        kotlin.TuplesKt.to("excel", v0_2);
        java.util.Map v0_5 = Integer.valueOf(2131231766);
        kotlin.TuplesKt.to("ppt", v0_5);
        kotlin.TuplesKt.to("pptx", v0_5);
        int v13_2 = ((Integer) kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v2, kotlin.TuplesKt.to("pdf", Integer.valueOf(2131231765))})).get(p13));
        if (v13_2 == 0) {
            v13_3 = 2131231768;
        } else {
            v13_3 = v13_2.intValue();
        }
        p12.setImageResource(v13_3);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p7, com.yunke.common.net.entity.MaterialMsgsEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        int v0_15 = ((android.widget.ImageView) p7.getView(2131363549));
        android.widget.TextView v1_0 = p8.getFileName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "it");
        if (v1_0.length() <= 0) {
            v1_0 = 0;
        }
        if (v1_0 != null) {
            android.widget.TextView v1_1 = kotlin.text.StringsKt.substringAfterLast$default(v1_0, ".", 0, 2, 0);
            int v3_2 = new StringBuilder();
            v3_2.append("---substring");
            v3_2.append(v1_1);
            com.yunke.util.LogUtils.a.c(v3_2.toString());
            this.setFileHead(v0_15, v1_1);
        }
        int v0_8;
        p7.setText(2131365595, p8.getFileName());
        p7.setText(2131365601, p8.getFileName());
        p7.setText(2131365329, p8.getFileSize());
        if (!android.text.TextUtils.isEmpty(p8.getErrorMsg())) {
            v0_8 = p8.getErrorMsg();
        } else {
            v0_8 = "文件已存在";
        }
        int v3_5;
        p7.setText(2131365318, v0_8);
        android.view.View vtmp18 = p7.getView(2131363534);
        int v4_0 = 0;
        if (!this.isShowView) {
            v3_5 = 8;
        } else {
            v3_5 = 0;
        }
        int v3_7;
        ((android.widget.ImageView) vtmp18).setVisibility(v3_5);
        int v0_13 = p7.getView(2131365329);
        if (!this.isShowView) {
            v3_7 = 8;
        } else {
            v3_7 = 0;
        }
        int v2_6;
        ((android.widget.TextView) v0_13).setVisibility(v3_7);
        if (!p8.isError()) {
            v2_6 = 8;
        } else {
            v2_6 = 0;
        }
        android.widget.TextView v1_6;
        ((android.widget.TextView) p7.getView(2131365318)).setVisibility(v2_6);
        if (p8.isError()) {
            v1_6 = 8;
        } else {
            v1_6 = 0;
        }
        ((android.widget.TextView) p7.getView(2131365329)).setVisibility(v1_6);
        ((android.widget.TextView) p7.getView(2131366069)).setPaintFlags(8);
        if ((android.text.TextUtils.isEmpty(p8.getFileId())) || (!this.isShowDetailsView)) {
            v4_0 = 8;
        }
        ((android.widget.TextView) p7.getView(2131366069)).setVisibility(v4_0);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.MaterialMsgsEntity) p2));
        return;
    }

    public final void refreshShowDetailsView(boolean p1)
    {
        this.isShowDetailsView = p1;
        return;
    }

    public final void refreshShowView(boolean p1)
    {
        this.isShowView = p1;
        return;
    }
}
