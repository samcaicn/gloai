package com.yunke.helper.ui.function.adapter;
public final class FunctionSendFileAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static FunctionSendFileAdapter()
    {
        return;
    }

    public FunctionSendFileAdapter()
    {
        super(2131559586, 0, 2, 0);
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

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.common.net.entity.MaterialMsgsEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        int v0_5 = ((android.widget.ImageView) p6.getView(2131363549));
        String v1_0 = p7.getFileName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "it");
        if (v1_0.length() <= 0) {
            v1_0 = 0;
        }
        if (v1_0 != null) {
            String v1_1 = kotlin.text.StringsKt.substringAfterLast$default(v1_0, ".", 0, 2, 0);
            String v3_2 = new StringBuilder();
            v3_2.append("---substring");
            v3_2.append(v1_1);
            com.yunke.util.LogUtils.a.c(v3_2.toString());
            this.setFileHead(v0_5, v1_1);
        }
        p6.setText(2131365595, p7.getFileName());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.MaterialMsgsEntity) p2));
        return;
    }
}
