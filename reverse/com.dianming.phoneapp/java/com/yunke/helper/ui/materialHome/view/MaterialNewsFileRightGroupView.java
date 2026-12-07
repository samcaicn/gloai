package com.yunke.helper.ui.materialHome.view;
public final class MaterialNewsFileRightGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int $stable = 8;
    private com.yunke.helper.ui.databinding.ItemMaterialNewsFileRightBinding binding;

    static MaterialNewsFileRightGroupView()
    {
        return;
    }

    public MaterialNewsFileRightGroupView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.initView();
        return;
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsFileRightBinding v0_2 = com.yunke.helper.ui.databinding.ItemMaterialNewsFileRightBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = v0_2;
        return;
    }

    private final void setFileHead(String p12)
    {
        int v12_3;
        kotlin.Pair v2 = kotlin.TuplesKt.to("txt", Integer.valueOf(2131231767));
        android.widget.ImageView v0_14 = Integer.valueOf(2131231764);
        kotlin.TuplesKt.to("doc", v0_14);
        kotlin.TuplesKt.to("docx", v0_14);
        android.widget.ImageView v0_2 = Integer.valueOf(2131231769);
        kotlin.TuplesKt.to("xls", v0_2);
        kotlin.TuplesKt.to("xlsx", v0_2);
        kotlin.TuplesKt.to("excel", v0_2);
        android.widget.ImageView v0_5 = Integer.valueOf(2131231766);
        kotlin.TuplesKt.to("ppt", v0_5);
        kotlin.TuplesKt.to("pptx", v0_5);
        int v12_2 = ((Integer) kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v2, kotlin.TuplesKt.to("pdf", Integer.valueOf(2131231765))})).get(p12));
        if (v12_2 == 0) {
            v12_3 = 2131231768;
        } else {
            v12_3 = v12_2.intValue();
        }
        android.widget.ImageView v0_10 = this.binding;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.ivFile.setImageResource(v12_3);
        return;
    }

    private final void setFileName(String p2)
    {
        android.widget.TextView v0_0 = this.binding;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvFileName.setText(p2);
        return;
    }

    public final android.view.View getItemView()
    {
        com.lihang.ShadowLayout v0_0 = this.binding;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.lihang.ShadowLayout v0_2 = v0_0.item;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "binding.item");
        return v0_2;
    }

    public final void setFileView(String p5)
    {
        String v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        if (p5.length() <= 0) {
            v0_3 = 0;
        } else {
            v0_3 = p5;
        }
        if (v0_3 != null) {
            String v0_1 = kotlin.text.StringsKt.substringAfterLast$default(v0_3, ".", 0, 2, 0);
            String v2_1 = new StringBuilder();
            v2_1.append("---substring");
            v2_1.append(v0_1);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            this.setFileHead(v0_1);
        }
        this.setFileName(p5);
        return;
    }

    public final void setNetworkFiles(String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "fileName");
        if (p7.length() <= 0) {
            p7 = 0;
        }
        if (p7 != 0) {
            boolean v0_2 = kotlin.text.StringsKt.substringAfterLast$default(p7, ".", 0, 2, 0);
            String v4_1 = new StringBuilder();
            v4_1.append("---substring");
            v4_1.append(v0_2);
            com.yunke.util.LogUtils.a.c(v4_1.toString());
            this.setFileHead(v0_2);
            if (android.text.TextUtils.isEmpty(p8)) {
                p8 = kotlin.text.StringsKt.substringAfterLast$default(p7, "/", 0, 2, 0);
            }
            this.setFileName(p8);
        }
        return;
    }

    public final void showMsgType(boolean p6)
    {
        com.yunke.common.util.GlideUtils v0_0 = this.binding;
        android.widget.ImageView v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v6_1;
        v0_0.ivType.setVisibility(0);
        android.app.Application v3_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mContext");
        if (p6 == 0) {
            v6_1 = 2131232365;
        } else {
            v6_1 = 2131232367;
        }
        com.yunke.helper.ui.databinding.ItemMaterialNewsFileRightBinding v4_1 = this.binding;
        if (v4_1 != null) {
            v1_0 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.ImageView v1_1 = v1_0.ivType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "binding.ivType");
        com.yunke.common.util.GlideUtils.a.q(v3_0, v6_1, v1_1);
        return;
    }
}
