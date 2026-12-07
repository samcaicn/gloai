package com.yunke.helper.ui;
public class WindowAutoCommentSetting extends android.widget.FrameLayout implements android.view.View$OnClickListener {
    private android.widget.EditText a;
    private android.widget.EditText b;
    private com.liuguangqiang.swipeback.SwipeBackLayout c;

    public WindowAutoCommentSetting(android.content.Context p1)
    {
        super(p1);
        super.f();
        return;
    }

    public static synthetic boolean a(com.yunke.helper.ui.WindowAutoCommentSetting p0, android.view.View p1, android.view.DragEvent p2)
    {
        com.yunke.material.t.a(p0.getContext(), p0.a);
        com.yunke.helper.ui.FloatWindowUtils.Q().R("function_auto_comment_function_detail");
        return 0;
    }

    public static synthetic void b(com.yunke.helper.ui.WindowAutoCommentSetting p1)
    {
        p1.setVisibility(0);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.WindowAutoCommentSetting p4)
    {
        com.yunke.helper.task.m4.M3(0, Integer.parseInt(p4.b.getText().toString()), 1, "2", p4.a.getText().toString());
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.WindowAutoCommentSetting p0, android.view.View p1)
    {
        com.yunke.material.t.a(p0.getContext(), p0.a);
        com.yunke.helper.ui.FloatWindowUtils.Q().R("function_auto_comment_function_detail");
        return;
    }

    static synthetic void e(com.yunke.helper.ui.WindowAutoCommentSetting p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void f()
    {
        android.view.LayoutInflater.from(this.getContext()).inflate(2131560518, this);
        this.a = ((android.widget.EditText) this.findViewById(2131363120));
        this.b = ((android.widget.EditText) this.findViewById(2131363079));
        android.view.View v0_6 = ((com.liuguangqiang.swipeback.SwipeBackLayout) this.findViewById(2131362831));
        this.c = v0_6;
        v0_6.setDragEdge(com.liuguangqiang.swipeback.SwipeBackLayout$d.a);
        this.c.setOnLayoutDismissListener(new com.yunke.helper.ui.t8(this));
        android.view.View v0_11 = ((android.view.ViewGroup$MarginLayoutParams) this.c.getLayoutParams());
        v0_11.leftMargin = com.yunke.helper.ui.DpUtil.c(this.getContext());
        v0_11.width = com.yunke.helper.ui.DpUtil.c(this.getContext());
        this.c.setLayoutParams(v0_11);
        this.findViewById(2131364358).setOnClickListener(new com.yunke.helper.ui.u8(this));
        this.findViewById(2131365927).setOnClickListener(this);
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.s8(this), 200);
        return;
    }

    public void onClick(android.view.View p3)
    {
        if (p3.getId() == 2131365927) {
            com.yunke.helper.ui.FloatWindowUtil.Q().D0();
            if (android.text.TextUtils.isEmpty(this.a.getText())) {
                com.yunke.helper.ui.FloatWindowUtil.Q().z0("请输入评论内容");
                return;
            } else {
                com.yunke.material.t.a(this.getContext(), this.a);
                com.yunke.helper.ui.FloatWindowUtils.Q().R("function_auto_comment_function_detail");
                com.yunke.helper.w0.e(300, new com.yunke.helper.ui.r8(this));
                return;
            }
        } else {
            return;
        }
    }

    public void setVisibility(int p3)
    {
        if (p3 == null) {
            super.setVisibility(p3);
        }
        com.liuguangqiang.swipeback.SwipeBackLayout v3_2;
        android.view.ViewGroup$MarginLayoutParams v0_3 = new android.transition.AutoTransition();
        v0_3.addListener(new com.yunke.helper.ui.WindowAutoCommentSetting$1(this, p3));
        android.transition.TransitionManager.beginDelayedTransition(this, v0_3);
        android.view.ViewGroup$MarginLayoutParams v0_1 = ((android.view.ViewGroup$MarginLayoutParams) this.c.getLayoutParams());
        if (p3 != null) {
            v3_2 = com.yunke.helper.ui.DpUtil.c(this.getContext());
        } else {
            v3_2 = 0;
        }
        v0_1.leftMargin = v3_2;
        this.c.setLayoutParams(v0_1);
        return;
    }
}
