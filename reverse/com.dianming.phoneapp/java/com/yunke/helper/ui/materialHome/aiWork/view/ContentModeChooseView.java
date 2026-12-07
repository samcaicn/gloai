package com.yunke.helper.ui.materialHome.aiWork.view;
public final class ContentModeChooseView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ViewContentModeChooseBinding a;
    private boolean b;
    private String c;
    private String d;
    private boolean e;

    static ContentModeChooseView()
    {
        return;
    }

    public ContentModeChooseView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public ContentModeChooseView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public ContentModeChooseView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        super.c = "";
        super.d = "";
        super.initView();
        return;
    }

    public synthetic ContentModeChooseView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic void b(com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView.i(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView.k(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView.j(p0, p1);
        return;
    }

    public static final synthetic boolean e(com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView p0)
    {
        return p0.b;
    }

    public static final synthetic boolean f(com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView p0)
    {
        return p0.e;
    }

    public static final synthetic void g(com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView p0, String p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void h(com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView p0, String p1)
    {
        p0.d = p1;
        return;
    }

    private static final void i(com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.setMode(1);
        return;
    }

    private final void initView()
    {
        android.widget.EditText v0_1 = com.yunke.helper.ui.databinding.ViewContentModeChooseBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_1;
        com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView$initView$4 v2_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clAiRandom.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.view.d(this));
        android.widget.EditText v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clSpecified.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.view.e(this));
        android.widget.EditText v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.clClearBtn.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.view.f(this));
        android.widget.EditText v0_8 = this.a;
        if (v0_8 != null) {
            v2_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.etContentInput.addTextChangedListener(new com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView$initView$4(this));
        this.setMode(1);
        return;
    }

    private static final void j(com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.setMode(0);
        return;
    }

    private static final void k(com.yunke.helper.ui.materialHome.aiWork.view.ContentModeChooseView p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (!p1.b) {
            p1.d = "";
        } else {
            p1.c = "";
        }
        android.widget.EditText v1_1 = p1.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.etContentInput.setText("");
        return;
    }

    public final String getDescription()
    {
        String v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        return v0_0.tvDesc.getText().toString();
    }

    public final String getInputContent()
    {
        String v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_4 = v0_0.etContentInput.getText().toString();
        if (!this.b) {
            this.d = v0_4;
            return v0_4;
        } else {
            this.c = v0_4;
            return v0_4;
        }
    }

    public final boolean getMode()
    {
        return this.b;
    }

    public final void setDescription(String p4)
    {
        android.widget.TextView v4_0 = this.a;
        int v0_0 = 0;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        v4_0.tvDesc.setText("");
        android.widget.TextView v4_3 = this.a;
        if (v4_3 != null) {
            v0_0 = v4_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_0.tvDesc.setVisibility(8);
        return;
    }

    public final void setInputContent(String p2)
    {
        if (p2 == null) {
            p2 = "";
        }
        boolean v0_0 = this.a;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.etContentInput.setText(p2);
        if (!this.b) {
            this.d = p2;
            return;
        } else {
            this.c = p2;
            return;
        }
    }

    public final void setMode(boolean p7)
    {
        com.yunke.helper.ui.databinding.ViewContentModeChooseBinding v1 = 0;
        if (this.b != p7) {
            String v0_9 = this.a;
            if (v0_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_9 = 0;
            }
            String v0_2 = v0_9.etContentInput.getText().toString();
            if (!this.b) {
                this.d = v0_2;
            } else {
                this.c = v0_2;
            }
        }
        this.b = p7;
        String v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clAiRandom.setSelected(p7);
        String v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        int v5_0;
        if (p7 == null) {
            v5_0 = 8;
        } else {
            v5_0 = 0;
        }
        v0_5.ivAiRandom.setVisibility(v5_0);
        String v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clSpecified.setSelected((p7 ^ 1));
        String v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        int v5_2;
        if (p7 != null) {
            v5_2 = 8;
        } else {
            v5_2 = 0;
        }
        v0_10.ivSpecified.setVisibility(v5_2);
        String v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.tvDesc.setVisibility(8);
        String v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.clInputContainer.setVisibility(0);
        this.e = 1;
        if (p7 == null) {
            android.widget.EditText v7_1 = this.a;
            if (v7_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_1 = 0;
            }
            v7_1.etContentInput.setHint("多个私信内容用回车换行隔开");
            android.widget.EditText v7_3 = this.a;
            if (v7_3 != null) {
                v1 = v7_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.etContentInput.setText(this.d);
        } else {
            android.widget.EditText v7_5 = this.a;
            if (v7_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_5 = 0;
            }
            v7_5.etContentInput.setHint("请输入一个仿写内容");
            android.widget.EditText v7_7 = this.a;
            if (v7_7 != null) {
                v1 = v7_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.etContentInput.setText(this.c);
        }
        this.e = 0;
        return;
    }
}
