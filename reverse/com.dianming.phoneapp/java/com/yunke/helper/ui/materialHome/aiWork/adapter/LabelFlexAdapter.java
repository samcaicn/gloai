package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class LabelFlexAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;
    private final int horizontalMarginDp;
    private final kotlin.jvm.functions.Function1 onAdd;
    private final kotlin.jvm.functions.Function1 onDelete;
    private final int verticalMarginDp;

    static LabelFlexAdapter()
    {
        return;
    }

    public LabelFlexAdapter(kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function1 p5, int p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onDelete");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onAdd");
        super(2131559554, 0, 2, 0);
        super.onDelete = p4;
        super.onAdd = p5;
        super.horizontalMarginDp = p6;
        super.verticalMarginDp = p7;
        return;
    }

    public synthetic LabelFlexAdapter(kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 8;
        }
        if ((p6 & 8) != 0) {
            p5 = 6;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic boolean a(android.widget.EditText p0, com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter p1, android.widget.TextView p2, int p3, android.view.KeyEvent p4)
    {
        return com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter.convert$lambda$2(p0, p1, p2, p3, p4);
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter p0, com.chad.library.adapter.base.viewholder.BaseViewHolder p1, android.view.View p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter.convert$lambda$1(p0, p1, p2);
        return;
    }

    private static final void convert$lambda$1(com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter p0, com.chad.library.adapter.base.viewholder.BaseViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$holder");
        p0.onDelete.invoke(Integer.valueOf(p1.getLayoutPosition()));
        return;
    }

    private static final boolean convert$lambda$2(android.widget.EditText p2, com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter p3, android.widget.TextView p4, int p5, android.view.KeyEvent p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$editText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p5 != 4) {
            return 0;
        } else {
            android.os.IBinder v4_1 = p2.getText().toString();
            if (!android.text.TextUtils.isEmpty(v4_1)) {
                String v0_1 = new StringBuilder();
                v0_1.append("inputContent:");
                v0_1.append(v4_1);
                com.yunke.util.LogUtils.a.c(v0_1.toString());
                p3.onAdd.invoke(v4_1);
            }
            int v3_2 = p3.getContext().getSystemService("input_method");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((android.view.inputmethod.InputMethodManager) v3_2).hideSoftInputFromWindow(p2.getWindowToken(), 0);
            p2.setText(0);
            p2.clearFocus();
            return 1;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((String) p2));
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        android.view.View v0_13 = p6.itemView.getResources().getDisplayMetrics().density;
        int v1_3 = kotlin.math.MathKt.roundToInt((((float) this.horizontalMarginDp) * v0_13));
        android.view.View v0_1 = kotlin.math.MathKt.roundToInt((((float) this.verticalMarginDp) * v0_13));
        android.view.ViewGroup$LayoutParams v2_4 = p6.itemView.getLayoutParams();
        if (!(v2_4 instanceof com.google.android.flexbox.FlexboxLayoutManager$LayoutParams)) {
            if (v2_4 == null) {
                v2_4 = new android.view.ViewGroup$LayoutParams(-2, -2);
            }
            com.google.android.flexbox.FlexboxLayoutManager$LayoutParams v3_2 = new com.google.android.flexbox.FlexboxLayoutManager$LayoutParams(v2_4);
            v3_2.setMargins(v1_3, v0_1, v1_3, v0_1);
            p6.itemView.setLayoutParams(v3_2);
        } else {
            ((com.google.android.flexbox.FlexboxLayoutManager$LayoutParams) v2_4).setMargins(v1_3, v0_1, v1_3, v0_1);
            p6.itemView.setLayoutParams(v2_4);
        }
        p6.setGone(2131364967, (kotlin.jvm.internal.Intrinsics.areEqual(p7, "添加关键词") ^ 1));
        p6.setGone(2131362433, kotlin.jvm.internal.Intrinsics.areEqual(p7, "添加关键词"));
        p6.setText(2131365595, p7);
        ((android.widget.ImageView) p6.getView(2131363534)).setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.adapter.c(this, p6));
        android.widget.EditText v6_2 = ((android.widget.EditText) p6.getView(2131364967));
        v6_2.setOnEditorActionListener(new com.yunke.helper.ui.materialHome.aiWork.adapter.d(v6_2, this));
        return;
    }
}
