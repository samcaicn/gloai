package com.yunke.helper.ui.materialHome.view;
public final class MaterialNewsFileGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int $stable = 8;
    private com.yunke.helper.ui.databinding.ItemMaterialNewsFileBinding a;

    static MaterialNewsFileGroupView()
    {
        return;
    }

    public MaterialNewsFileGroupView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.initView();
        return;
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsFileBinding v0_2 = com.yunke.helper.ui.databinding.ItemMaterialNewsFileBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_2;
        return;
    }

    public static synthetic void updateView$default(com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        p0.updateView(p1, p2, p3);
        return;
    }

    public static synthetic void updateViewNew$default(com.yunke.helper.ui.materialHome.view.MaterialNewsFileGroupView p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        p0.updateViewNew(p1, p2);
        return;
    }

    public final android.view.View getItemView()
    {
        com.lihang.ShadowLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.lihang.ShadowLayout v0_2 = v0_0.item;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "binding.item");
        return v0_2;
    }

    public final void hidePhoto()
    {
        android.widget.ImageView v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivHead.setVisibility(8);
        return;
    }

    public final void updateView(String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "fileName");
        android.widget.ImageView v0_4 = this.a;
        com.yunke.helper.ui.databinding.ItemMaterialNewsFileBinding v1 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        int v14_6;
        v0_4.tvFileName.setText(p14);
        String v4_0 = kotlin.TuplesKt.to("txt", Integer.valueOf(2131231767));
        kotlin.TuplesKt.to("doc", Integer.valueOf(2131231764));
        kotlin.TuplesKt.to("docx", Integer.valueOf(2131231764));
        kotlin.TuplesKt.to("xls", Integer.valueOf(2131231769));
        kotlin.TuplesKt.to("xlsx", Integer.valueOf(2131231769));
        kotlin.TuplesKt.to("excel", Integer.valueOf(2131231769));
        kotlin.TuplesKt.to("ppt", Integer.valueOf(2131231766));
        kotlin.TuplesKt.to("pptx", Integer.valueOf(2131231766));
        android.widget.ImageView v0_13 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v4_0, kotlin.TuplesKt.to("pdf", Integer.valueOf(2131231765))}));
        int v14_3 = p14.substring((kotlin.text.StringsKt.lastIndexOf$default(p14, ".", 0, 0, 6, 0) + 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_3, "this as java.lang.String).substring(startIndex)");
        int v14_5 = ((Integer) v0_13.get(v14_3));
        if (v14_5 == 0) {
            v14_6 = 2131231768;
        } else {
            v14_6 = v14_5.intValue();
        }
        android.widget.ImageView v0_15 = this.a;
        if (v0_15 != null) {
            v1 = v0_15;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.ivFile.setImageResource(v14_6);
        return;
    }

    public final void updateView(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "headUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        com.yunke.util.j.a("任务列表展示", "文件内容");
        this.updateViewNew(p3, p4);
        return;
    }

    public final void updateViewNew(String p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "fileName");
        String v0_2 = this.a;
        Integer v2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        if (android.text.TextUtils.isEmpty(p14)) {
            p14 = p13;
        }
        int v4_4;
        v0_2.tvFileName.setText(p14);
        String v3_1 = kotlin.TuplesKt.to("txt", Integer.valueOf(2131231767));
        kotlin.TuplesKt.to("doc", Integer.valueOf(2131231764));
        kotlin.TuplesKt.to("docx", Integer.valueOf(2131231764));
        kotlin.TuplesKt.to("xls", Integer.valueOf(2131231769));
        kotlin.TuplesKt.to("xlsx", Integer.valueOf(2131231769));
        kotlin.TuplesKt.to("excel", Integer.valueOf(2131231769));
        kotlin.TuplesKt.to("ppt", Integer.valueOf(2131231766));
        kotlin.TuplesKt.to("pptx", Integer.valueOf(2131231766));
        java.util.Map v14_12 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v3_1, kotlin.TuplesKt.to("pdf", Integer.valueOf(2131231765))}));
        int v4_3 = ((Integer) v14_12.get(kotlin.text.StringsKt.substringAfterLast(p13, ".", "")));
        int v5 = 2131231768;
        if (v4_3 == 0) {
            v4_4 = 2131231768;
        } else {
            v4_4 = v4_3.intValue();
        }
        if ((v4_4 == 2131231768) && (kotlin.text.StringsKt.contains$default(p13, "?", 0, 2, 0))) {
            android.widget.ImageView v13_5 = ((Integer) v14_12.get(kotlin.text.StringsKt.substringAfterLast(kotlin.text.StringsKt.substringBefore$default(p13, "?", 0, 2, 0), ".", "")));
            if (v13_5 != null) {
                v5 = v13_5.intValue();
            }
            v4_4 = v5;
        }
        android.widget.ImageView v13_6 = this.a;
        if (v13_6 != null) {
            v2 = v13_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.ivFile.setImageResource(v4_4);
        return;
    }
}
