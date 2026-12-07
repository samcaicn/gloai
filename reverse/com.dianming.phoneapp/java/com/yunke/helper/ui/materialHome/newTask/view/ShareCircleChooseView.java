package com.yunke.helper.ui.materialHome.newTask.view;
public final class ShareCircleChooseView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ViewShareCircleChooseBinding a;
    private boolean b;
    private String c;
    private boolean d;

    static ShareCircleChooseView()
    {
        return;
    }

    public ShareCircleChooseView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public ShareCircleChooseView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public ShareCircleChooseView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        super.c = "";
        super.initView();
        return;
    }

    public synthetic ShareCircleChooseView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView.g(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView.f(p0, p1);
        return;
    }

    public static final synthetic boolean d(com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView p0)
    {
        return p0.d;
    }

    public static final synthetic void e(com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView p0, String p1)
    {
        p0.c = p1;
        return;
    }

    private static final void f(com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.setShareMode(1);
        return;
    }

    private static final void g(com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.setShareMode(0);
        return;
    }

    private final void initView()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ViewShareCircleChooseBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_1;
        com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView$initView$3 v1_0 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clShareYes.setOnClickListener(new com.yunke.helper.ui.materialHome.newTask.view.a(this));
        int v0_3 = this.a;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clShareNo.setOnClickListener(new com.yunke.helper.ui.materialHome.newTask.view.b(this));
        int v0_5 = this.a;
        if (v0_5 != 0) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.etShareContent.addTextChangedListener(new com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView$initView$3(this));
        this.setShareMode(0);
        return;
    }

    public final String getShareContent()
    {
        String v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        return kotlin.text.StringsKt.trim(v0_0.etShareContent.getText().toString()).toString();
    }

    public final boolean h()
    {
        return this.b;
    }

    public final void setShareContent(String p4)
    {
        if (p4 == 0) {
            p4 = "";
        }
        this.c = p4;
        android.widget.EditText v0_2 = this.a;
        com.yunke.helper.ui.databinding.ViewShareCircleChooseBinding v1 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.etShareContent.setText(p4);
        android.widget.EditText v0_0 = this.a;
        if (v0_0 != null) {
            v1 = v0_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.etShareContent.setSelection(p4.length());
        return;
    }

    public final void setShareMode(boolean p7)
    {
        com.yunke.helper.ui.databinding.ViewShareCircleChooseBinding v1 = 0;
        if (this.b != p7) {
            int v0_10 = this.a;
            if (v0_10 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_10 = 0;
            }
            this.c = v0_10.etShareContent.getText().toString();
        }
        this.b = p7;
        int v0_3 = this.a;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clShareYes.setSelected(p7);
        int v0_5 = this.a;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        int v5_0;
        int v3 = 8;
        if (p7 == null) {
            v5_0 = 8;
        } else {
            v5_0 = 0;
        }
        v0_5.ivShareYes.setVisibility(v5_0);
        int v0_7 = this.a;
        if (v0_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clShareNo.setSelected((p7 ^ 1));
        int v0_9 = this.a;
        if (v0_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        int v5_2;
        if (p7 != null) {
            v5_2 = 8;
        } else {
            v5_2 = 0;
        }
        v0_9.ivShareNo.setVisibility(v5_2);
        int v0_12 = this.a;
        if (v0_12 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        if (p7 != null) {
            v3 = 0;
        }
        v0_12.etShareContent.setVisibility(v3);
        this.d = 1;
        android.widget.EditText v7_2 = this.a;
        if (v7_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_2 = 0;
        }
        v7_2.etShareContent.setText(this.c);
        android.widget.EditText v7_4 = this.a;
        if (v7_4 != null) {
            v1 = v7_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.etShareContent.setSelection(this.c.length());
        this.d = 0;
        return;
    }
}
