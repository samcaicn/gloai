package com.yunke.helper.ui;
public final class WindowAutoLikeCommentsSetting extends android.widget.FrameLayout implements android.view.View$OnClickListener {
    public static final int g = 8;
    private android.widget.EditText a;
    private android.widget.EditText b;
    private com.kyleduo.switchbutton.SwitchButton c;
    private com.kyleduo.switchbutton.SwitchButton d;
    private com.kyleduo.switchbutton.SwitchButton e;
    private com.liuguangqiang.swipeback.SwipeBackLayout f;

    static WindowAutoLikeCommentsSetting()
    {
        return;
    }

    public WindowAutoLikeCommentsSetting(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.g();
        return;
    }

    public static synthetic void a(int p0, com.yunke.helper.ui.WindowAutoLikeCommentsSetting p1, kotlin.jvm.internal.Ref$ObjectRef p2)
    {
        com.yunke.helper.ui.WindowAutoLikeCommentsSetting.m(p0, p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.WindowAutoLikeCommentsSetting p0, android.view.View p1)
    {
        com.yunke.helper.ui.WindowAutoLikeCommentsSetting.i(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.WindowAutoLikeCommentsSetting p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.WindowAutoLikeCommentsSetting.k(p0, p1, p2);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.WindowAutoLikeCommentsSetting p0)
    {
        com.yunke.helper.ui.WindowAutoLikeCommentsSetting.l(p0);
        return;
    }

    public static synthetic boolean e(com.yunke.helper.ui.WindowAutoLikeCommentsSetting p0, android.view.View p1, android.view.DragEvent p2)
    {
        return com.yunke.helper.ui.WindowAutoLikeCommentsSetting.h(p0, p1, p2);
    }

    public static final synthetic void f(com.yunke.helper.ui.WindowAutoLikeCommentsSetting p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private final void g()
    {
        android.view.LayoutInflater.from(this.getContext()).inflate(2131560519, this);
        this.a = ((android.widget.EditText) this.findViewById(2131363120));
        this.b = ((android.widget.EditText) this.findViewById(2131362969));
        this.f = ((com.liuguangqiang.swipeback.SwipeBackLayout) this.findViewById(2131362831));
        this.c = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364738));
        this.d = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364739));
        this.e = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364741));
        android.view.View v0_17 = this.f;
        if (v0_17 != null) {
            v0_17.setDragEdge(com.liuguangqiang.swipeback.SwipeBackLayout$d.a);
        }
        android.view.View v0_18 = this.f;
        if (v0_18 != null) {
            v0_18.setOnLayoutDismissListener(new com.yunke.helper.ui.w8(this));
        }
        android.view.View v0_20;
        android.view.View v0_19 = this.f;
        if (v0_19 == null) {
            v0_20 = 0;
        } else {
            v0_20 = v0_19.getLayoutParams();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_20, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        android.view.View v0_21 = ((android.view.ViewGroup$MarginLayoutParams) v0_20);
        v0_21.leftMargin = com.yunke.helper.ui.DpUtil.c(this.getContext());
        v0_21.width = com.yunke.helper.ui.DpUtil.c(this.getContext());
        com.yunke.helper.ui.x8 v1_9 = this.f;
        if (v1_9 != null) {
            v1_9.setLayoutParams(v0_21);
        }
        this.findViewById(2131364358).setOnClickListener(new com.yunke.helper.ui.x8(this));
        this.findViewById(2131365927).setOnClickListener(this);
        this.j();
        return;
    }

    private static final boolean h(com.yunke.helper.ui.WindowAutoLikeCommentsSetting p0, android.view.View p1, android.view.DragEvent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.material.t.a(p0.getContext(), p0.a);
        com.yunke.material.t.a(p0.getContext(), p0.b);
        com.yunke.helper.ui.FloatWindowUtils.Q().R("function_auto_like_comment_function_detail");
        return 0;
    }

    private static final void i(com.yunke.helper.ui.WindowAutoLikeCommentsSetting p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.material.t.a(p1.getContext(), p1.a);
        com.yunke.material.t.a(p1.getContext(), p1.b);
        com.yunke.helper.ui.FloatWindowUtils.Q().R("function_auto_like_comment_function_detail");
        return;
    }

    private final void j()
    {
        com.kyleduo.switchbutton.SwitchButton v0_0 = this.e;
        if (v0_0 != null) {
            v0_0.setChecked(1);
        }
        com.kyleduo.switchbutton.SwitchButton v0_2 = this.c;
        if (v0_2 != null) {
            v0_2.setChecked(1);
        }
        com.kyleduo.switchbutton.SwitchButton v0_3 = this.a;
        if (v0_3 != null) {
            v0_3.setVisibility(8);
        }
        com.kyleduo.switchbutton.SwitchButton v0_1 = this.d;
        if (v0_1 != null) {
            v0_1.setOnCheckedChangeListener(new com.yunke.helper.ui.y8(this));
        }
        return;
    }

    private static final void k(com.yunke.helper.ui.WindowAutoLikeCommentsSetting p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        android.widget.EditText v0_1 = p0.a;
        if (v0_1 != null) {
            int v1_1;
            if (!p2) {
                v1_1 = 8;
            } else {
                v1_1 = 0;
            }
            v0_1.setVisibility(v1_1);
            return;
        } else {
            return;
        }
    }

    private static final void l(com.yunke.helper.ui.WindowAutoLikeCommentsSetting p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.setVisibility(0);
        return;
    }

    private static final void m(int p2, com.yunke.helper.ui.WindowAutoLikeCommentsSetting p3, kotlin.jvm.internal.Ref$ObjectRef p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$type");
        boolean v0_2 = p3.e;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        boolean v0_3 = v0_2.isChecked();
        String v4_2 = ((String) p4.element);
        String v3_1 = p3.a;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
        com.yunke.helper.task.m4.M3(0, p2, v0_3, v4_2, v3_1.getText().toString());
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.z8(this), 200);
        return;
    }

    public void onClick(android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "v");
        if (p5.getId() == 2131365927) {
            com.yunke.helper.ui.FloatWindowUtil.Q().D0();
            com.yunke.helper.ui.FloatWindowUtil v5_1 = new kotlin.jvm.internal.Ref$ObjectRef();
            v5_1.element = "";
            int v0_2 = this.c;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            if (!v0_2.isChecked()) {
                int v0_6 = this.c;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
                if (!v0_6.isChecked()) {
                    int v0_8 = this.d;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
                    if (v0_8.isChecked()) {
                        v5_1.element = "2";
                    }
                } else {
                    v5_1.element = "1";
                }
            } else {
                int v0_4 = this.d;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
                if (!v0_4.isChecked()) {
                } else {
                    v5_1.element = "0";
                }
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v5_1.element, "2")) {
                int v0_15 = this.a;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_15);
                if (android.text.TextUtils.isEmpty(v0_15.getText().toString())) {
                    com.yunke.helper.ui.FloatWindowUtil.Q().z0("请输入评论内容");
                    return;
                }
            }
            int v0_29;
            com.yunke.material.t.a(this.getContext(), this.a);
            com.yunke.material.t.a(this.getContext(), this.b);
            com.yunke.helper.ui.FloatWindowUtils.Q().R("function_auto_like_comment_function_detail");
            int v0_22 = this.b;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_22);
            if (!android.text.TextUtils.isEmpty(v0_22.getText().toString())) {
                int v0_26 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_26);
                v0_29 = Integer.parseInt(v0_26.getText().toString());
            } else {
                v0_29 = -1;
            }
            com.yunke.helper.w0.e(300, new com.yunke.helper.ui.v8(v0_29, this, v5_1));
        }
        return;
    }

    public void setVisibility(int p3)
    {
        if (p3 == null) {
            super.setVisibility(p3);
        }
        com.liuguangqiang.swipeback.SwipeBackLayout v3_2;
        android.view.ViewGroup$MarginLayoutParams v0_3 = new android.transition.AutoTransition();
        v0_3.addListener(new com.yunke.helper.ui.WindowAutoLikeCommentsSetting$setVisibility$1(p3, this));
        android.transition.TransitionManager.beginDelayedTransition(this, v0_3);
        android.view.ViewGroup$MarginLayoutParams v0_4 = this.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
        android.view.ViewGroup$MarginLayoutParams v0_0 = v0_4.getLayoutParams();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        android.view.ViewGroup$MarginLayoutParams v0_1 = ((android.view.ViewGroup$MarginLayoutParams) v0_0);
        if (p3 != null) {
            v3_2 = com.yunke.helper.ui.DpUtil.c(this.getContext());
        } else {
            v3_2 = 0;
        }
        v0_1.leftMargin = v3_2;
        com.liuguangqiang.swipeback.SwipeBackLayout v3_3 = this.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3);
        v3_3.setLayoutParams(v0_1);
        return;
    }
}
