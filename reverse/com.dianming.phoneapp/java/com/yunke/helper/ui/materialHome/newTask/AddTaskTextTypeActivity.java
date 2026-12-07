package com.yunke.helper.ui.materialHome.newTask;
public final class AddTaskTextTypeActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ActivityAddTaskTextTypeBinding a;
    private int b;

    static AddTaskTextTypeActivity()
    {
        return;
    }

    public AddTaskTextTypeActivity()
    {
        this.b = -1;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.newTask.AddTaskTextTypeActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.newTask.AddTaskTextTypeActivity.K(p0, p1);
        return;
    }

    private static final void K(com.yunke.helper.ui.materialHome.newTask.AddTaskTextTypeActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.Pair[] v3_3 = p2.a;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        com.demon.corektx.ActivityResultApiKt.finishResult(p2, new kotlin.Pair[] {kotlin.TuplesKt.to("message", v3_3.edit.getText().toString()), kotlin.TuplesKt.to("editPosition", Integer.valueOf(p2.b))}));
        return;
    }

    protected void initView()
    {
        android.widget.EditText v0_0 = this.getIntent();
        com.yunke.helper.ui.databinding.ActivityAddTaskTextTypeBinding v1_0 = -1;
        if (v0_0 != null) {
            v1_0 = v0_0.getIntExtra("editPosition", -1);
        }
        this.b = v1_0;
        android.widget.EditText v0_1 = this.a;
        com.yunke.helper.ui.databinding.ActivityAddTaskTextTypeBinding v1_1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvBtn.setOnClickListener(new com.yunke.helper.ui.materialHome.newTask.a(this));
        android.widget.EditText v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        String v3_3;
        android.widget.EditText v0_4 = v0_3.titleBar;
        String v3_2 = this.getIntent();
        boolean v4 = "";
        if (v3_2 == null) {
            v3_3 = "";
        } else {
            v3_3 = v3_2.getStringExtra("title");
            if (v3_3 == null) {
            }
        }
        v0_4.Y(v3_3);
        android.widget.EditText v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        android.widget.EditText v0_8;
        v0_5.titleBar.D(new com.yunke.helper.ui.materialHome.newTask.AddTaskTextTypeActivity$initView$2(this));
        android.widget.EditText v0_7 = this.getIntent();
        if (v0_7 == null) {
            v0_8 = "";
        } else {
            v0_8 = v0_7.getStringExtra("hint");
            if (v0_8 == null) {
            }
        }
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            String v3_8 = this.a;
            if (v3_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_8 = 0;
            }
            v3_8.edit.setHint(v0_8);
        }
        android.widget.EditText v0_9 = this.getIntent();
        if (v0_9 != null) {
            android.widget.EditText v0_10 = v0_9.getStringExtra("message");
            if (v0_10 != null) {
                v4 = v0_10;
            }
        }
        if (!android.text.TextUtils.isEmpty(v4)) {
            android.widget.EditText v0_12 = this.a;
            if (v0_12 != null) {
                v1_1 = v0_12;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_1.edit.setText(v4);
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAddTaskTextTypeBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…AddTaskTextTypeActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
