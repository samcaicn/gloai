package com.yunke.helper.ui.wxcontacts.view;
public final class WechatLabelView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int g = 8;
    private android.widget.TextView a;
    private com.zhy.view.flowlayout.TagFlowLayout b;
    private com.zhy.view.flowlayout.b c;
    private java.util.ArrayList d;
    private com.yunke.helper.ui.wxcontacts.Entity.WechatIdLabelEntity e;
    private androidx.fragment.app.FragmentManager f;

    static WechatLabelView()
    {
        return;
    }

    public WechatLabelView(android.content.Context p2, com.yunke.helper.ui.wxcontacts.Entity.WechatIdLabelEntity p3, androidx.fragment.app.FragmentManager p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "entity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "manager");
        super(p2);
        super.e = p3;
        super.f = p4;
        super.initView();
        return;
    }

    public static synthetic boolean b(com.yunke.helper.ui.wxcontacts.view.WechatLabelView p0, android.view.View p1, int p2, com.zhy.view.flowlayout.FlowLayout p3)
    {
        return com.yunke.helper.ui.wxcontacts.view.WechatLabelView.e(p0, p1, p2, p3);
    }

    public static final synthetic java.util.ArrayList c(com.yunke.helper.ui.wxcontacts.view.WechatLabelView p0)
    {
        return p0.d;
    }

    public static final synthetic com.zhy.view.flowlayout.b d(com.yunke.helper.ui.wxcontacts.view.WechatLabelView p0)
    {
        return p0.c;
    }

    private static final boolean e(com.yunke.helper.ui.wxcontacts.view.WechatLabelView p7, android.view.View p8, int p9, com.zhy.view.flowlayout.FlowLayout p10)
    {
        com.yunke.helper.ui.wxcontacts.view.WechatLabelView$initView$2$1 v1_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        android.widget.CheckedTextView v10_2 = p8.findViewById(2131365595);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v10_2, "null cannot be cast to non-null type android.widget.CheckedTextView");
        android.widget.CheckedTextView v10_3 = ((android.widget.CheckedTextView) v10_2);
        String v0_5 = com.yunke.util.LogUtils.a;
        v0_5.c(Boolean.valueOf(v10_3.isChecked()));
        com.yunke.helper.ui.wxcontacts.view.WechatLabelView$initView$2$1 v1_2 = p7.d;
        Boolean v2 = 0;
        if (v1_2 == null) {
            v1_3 = 0;
        } else {
            v1_3 = ((com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity) v1_2.get(p9));
        }
        boolean v3_0;
        if (v1_3 == null) {
            v3_0 = 0;
        } else {
            v3_0 = v1_3.a();
        }
        boolean v5 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "点击添加标签")) {
            if (v1_3 != null) {
                v1_3.d((v1_3.b() ^ 1));
            }
            if (v1_3 != null) {
                v2 = Boolean.valueOf(v1_3.b());
            }
            com.zhy.view.flowlayout.TagView v7_5 = new StringBuilder();
            v7_5.append("-----333----");
            v7_5.append(v2);
            v0_5.c(v7_5.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNull(p8, "null cannot be cast to non-null type com.zhy.view.flowlayout.TagView");
            if (v1_3 != null) {
                v5 = v1_3.b();
            }
            ((com.zhy.view.flowlayout.TagView) p8).setChecked(v5);
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p8, "null cannot be cast to non-null type com.zhy.view.flowlayout.TagView");
            ((com.zhy.view.flowlayout.TagView) p8).setChecked(0);
            v0_5.c("点击了新建标签");
            new com.yunke.helper.ui.wxcontacts.dialog.AddressBookCustomerAddLabelDialog().o().r(new com.yunke.helper.ui.wxcontacts.view.WechatLabelView$initView$2$1(p7, p9)).show(p7.f, "");
        }
        v10_3.setChecked(((com.zhy.view.flowlayout.TagView) p8).isChecked());
        return 1;
    }

    private final void initView()
    {
        com.zhy.view.flowlayout.TagFlowLayout v0_9 = android.view.LayoutInflater.from(this.getContext()).inflate(2131560456, this);
        this.d = new java.util.ArrayList();
        this.a = ((android.widget.TextView) v0_9.findViewById(2131366145));
        this.b = ((com.zhy.view.flowlayout.TagFlowLayout) v0_9.findViewById(2131366377));
        com.zhy.view.flowlayout.TagFlowLayout v0_3 = this.a;
        if (v0_3 != null) {
            com.yunke.helper.ui.wxcontacts.view.a v1_5 = this.e.b();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("微信号：");
            v2_1.append(v1_5);
            v0_3.setText(v2_1.toString());
        }
        com.zhy.view.flowlayout.TagFlowLayout v0_5 = this.d;
        if (v0_5 != null) {
            v0_5.addAll(this.e.a());
        }
        com.yunke.helper.ui.wxcontacts.view.a v1_11 = new com.yunke.helper.ui.wxcontacts.view.WechatLabelView$initView$1(this, this.d);
        this.c = v1_11;
        com.zhy.view.flowlayout.TagFlowLayout v0_7 = this.b;
        if (v0_7 != null) {
            v0_7.setAdapter(v1_11);
        }
        com.zhy.view.flowlayout.TagFlowLayout v0_8 = this.b;
        if (v0_8 != null) {
            v0_8.setOnTagClickListener(new com.yunke.helper.ui.wxcontacts.view.a(this));
        }
        return;
    }

    public final com.yunke.helper.ui.wxcontacts.Entity.WechatIdLabelEntity getData()
    {
        java.util.ArrayList v1_3;
        com.yunke.helper.ui.wxcontacts.Entity.WechatIdLabelEntity v0_1 = new com.yunke.helper.ui.wxcontacts.Entity.WechatIdLabelEntity();
        java.util.ArrayList v1_2 = this.a;
        if (v1_2 == null) {
            v1_3 = 0;
        } else {
            v1_3 = v1_2.getText();
        }
        java.util.ArrayList v1_0 = String.valueOf(v1_3).substring("微信号：".length());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "this as java.lang.String).substring(startIndex)");
        v0_1.d(v1_0);
        v0_1.c(this.d);
        return v0_1;
    }
}
