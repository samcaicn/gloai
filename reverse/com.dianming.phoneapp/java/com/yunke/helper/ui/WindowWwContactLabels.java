package com.yunke.helper.ui;
public final class WindowWwContactLabels extends androidx.constraintlayout.widget.ConstraintLayout implements android.view.View$OnClickListener, com.yunke.helper.ui.WwCustomerLabelContainer$OnItemClickListener {
    public static final int h = 8;
    private com.yunke.helper.ui.databinding.WindowWeworkContactLabelsBinding a;
    private com.yunke.helper.ui.WwCustomerLabelContainer b;
    private com.zhy.view.flowlayout.b c;
    private com.yunke.common.net.request.WwCustomerInfoBody d;
    private java.util.ArrayList e;
    private java.util.ArrayList f;
    private java.util.ArrayList g;

    static WindowWwContactLabels()
    {
        return;
    }

    public WindowWwContactLabels(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.k(p2);
        super.l();
        return;
    }

    public static synthetic void b(android.view.View p0)
    {
        com.yunke.helper.ui.WindowWwContactLabels.m(p0);
        return;
    }

    public static final synthetic java.util.ArrayList c(com.yunke.helper.ui.WindowWwContactLabels p0)
    {
        return p0.e;
    }

    public static final synthetic com.zhy.view.flowlayout.b d(com.yunke.helper.ui.WindowWwContactLabels p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.WwCustomerLabelContainer e(com.yunke.helper.ui.WindowWwContactLabels p0)
    {
        return p0.b;
    }

    public static final synthetic java.util.ArrayList f(com.yunke.helper.ui.WindowWwContactLabels p0)
    {
        return p0.f;
    }

    public static final synthetic java.util.ArrayList g(com.yunke.helper.ui.WindowWwContactLabels p0)
    {
        return p0.g;
    }

    private final void getSelectData()
    {
        retrofit2.Call v0_0 = com.yunke.common.net.d.with();
        com.yunke.helper.ui.WindowWwContactLabels$getSelectData$1 v1_4 = new com.yunke.common.net.request.WwCustomerBody();
        String v2_1 = this.d;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mContactInfo");
            v2_1 = 0;
        }
        v0_0.j1(v1_4.setFriendPhone(v2_1.getFriendPhone())).enqueue(new com.yunke.helper.ui.WindowWwContactLabels$getSelectData$1(this));
        return;
    }

    public static final synthetic void h(com.yunke.helper.ui.WindowWwContactLabels p0, java.util.ArrayList p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void i(com.yunke.helper.ui.WindowWwContactLabels p0, java.util.ArrayList p1)
    {
        p0.g = p1;
        return;
    }

    private final void j()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_wework_contact_label");
        return;
    }

    private static final void m(android.view.View p1)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_wework_contact_label");
        return;
    }

    public void a(boolean p3, com.yunke.common.net.entity.WwCustomerTagEntity p4)
    {
        boolean v0_0 = com.yunke.util.GsonUtils.a;
        v0_0.d(p4);
        if (p4 != null) {
            if (p3 == null) {
                v0_0.d(this.f);
                com.yunke.util.GsonUtils v3_6 = this.f;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_6);
                v3_6.remove(p4);
                com.yunke.util.GsonUtils v3_7 = this.f;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_7);
                com.yunke.util.GsonUtils v3_1 = v3_7.iterator();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "selectList!!.iterator()");
                while (v3_1.hasNext()) {
                    boolean v0_3 = v3_1.next();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "iterator.next()");
                    if (((com.yunke.common.net.entity.WwCustomerTagEntity) v0_3).getId().equals(p4.getId())) {
                        v3_1.remove();
                    }
                }
                com.yunke.util.GsonUtils.a.d(this.f);
            } else {
                com.yunke.util.GsonUtils v3_3 = this.f;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3);
                v3_3.add(p4);
            }
            com.yunke.util.GsonUtils v3_4 = this.c;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
            v3_4.e();
        }
        return;
    }

    public final void k(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        com.yunke.helper.ui.databinding.WindowWeworkContactLabelsBinding v2_2 = com.yunke.helper.ui.databinding.WindowWeworkContactLabelsBinding.inflate(android.view.LayoutInflater.from(p2), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v2_2;
        return;
    }

    public final void l()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.WindowWeworkContactLabelsBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.title.setText("客户标签");
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clDismiss.setOnClickListener(new com.yunke.helper.ui.qa());
        this.b = new com.yunke.helper.ui.WwCustomerLabelContainer(this.getContext());
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.flContainer.addView(this.b);
        android.widget.TextView v0_7 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
        v0_7.setItemClickListener(this);
        android.widget.TextView v0_9 = new java.util.ArrayList();
        this.f = v0_9;
        this.c = new com.yunke.helper.ui.WindowWwContactLabels$initData$2(this, v0_9);
        android.widget.TextView v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.glLable2.setAdapter(this.c);
        android.widget.TextView v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.tvSave.setOnClickListener(this);
        android.widget.TextView v0_14 = this.a;
        if (v0_14 != null) {
            v1 = v0_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvReset.setOnClickListener(this);
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        return;
    }

    public void onClick(android.view.View p5)
    {
        retrofit2.Call v5_3;
        com.yunke.helper.ui.WindowWwContactLabels$onClick$2 v0_0 = 0;
        if (p5 == null) {
            v5_3 = 0;
        } else {
            v5_3 = Integer.valueOf(p5.getId());
        }
        if ((v5_3 == null) || (v5_3.intValue() != 2131365816)) {
            if ((v5_3 != null) && (v5_3.intValue() == 2131365789)) {
                retrofit2.Call v5_8 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_8);
                v5_8.a();
                retrofit2.Call v5_9 = this.f;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_9);
                v5_9.clear();
                retrofit2.Call v5_10 = this.c;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_10);
                v5_10.e();
            }
            return;
        } else {
            retrofit2.Call v5_2 = new java.util.ArrayList();
            java.util.Iterator v1_0 = this.f;
            if (v1_0 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
                if (v1_0.size() > 0) {
                    com.yunke.util.GsonUtils.a.d(this.f);
                    java.util.Iterator v1_3 = this.f;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                    java.util.Iterator v1_4 = v1_3.iterator();
                    while (v1_4.hasNext()) {
                        v5_2.add(((com.yunke.common.net.entity.WwCustomerTagEntity) v1_4.next()).getId());
                    }
                }
            }
            java.util.Iterator v1_5 = com.yunke.common.net.d.with();
            String v2_5 = new com.yunke.common.net.request.SetCustomerLableBody().setAppType(2);
            boolean v3_1 = this.d;
            if (!v3_1) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mContactInfo");
                v3_1 = 0;
            }
            String v2_6 = v2_5.setQwInfo(v3_1);
            if (!v5_2.isEmpty()) {
                v0_0 = v5_2;
            }
            v1_5.u(v2_6.tagIds(v0_0)).enqueue(new com.yunke.helper.ui.WindowWwContactLabels$onClick$2());
            this.j();
            return;
        }
    }

    protected void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public final void onGetWeChatBody(com.yunke.common.net.request.WwCustomerInfoBody p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "customerInfoBody");
        com.yunke.util.GsonUtils.a.d(p2);
        this.d = p2;
        this.getSelectData();
        if (this.f == null) {
            this.f = new java.util.ArrayList();
        }
        java.util.ArrayList v2_1 = this.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
        v2_1.clear();
        return;
    }
}
