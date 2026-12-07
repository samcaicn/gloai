package com.yunke.home.ui.newai.agents.chat;
public final class DigitalEmployeeChatActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$Companion Companion;
    public com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding a;
    public final kotlin.c b;
    public final com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter c;

    static DigitalEmployeeChatActivity()
    {
        com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity.Companion = new com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$Companion(0);
        return;
    }

    public DigitalEmployeeChatActivity()
    {
        this.b = kotlin.d.a(new com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$viewModel$2(this));
        this.c = new com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter();
        return;
    }

    public static synthetic androidx.core.view.WindowInsetsCompat n(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity p0, android.view.View p1, androidx.core.view.WindowInsetsCompat p2)
    {
        return com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity.u(p0, p1, p2);
    }

    public static synthetic void o(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity.v(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.newai.agents.chat.ChatMessageAdapter p(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding q(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity p0)
    {
        return p0.a;
    }

    public static final synthetic void r(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity p0)
    {
        p0.w();
        return;
    }

    public static final androidx.core.view.WindowInsetsCompat u(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity p6, android.view.View p7, androidx.core.view.WindowInsetsCompat p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "insets");
        int v7_1 = p8.getInsets(androidx.core.view.WindowInsetsCompat$Type.ime()).bottom;
        int v0_3 = p8.getInsets(androidx.core.view.WindowInsetsCompat$Type.navigationBars()).bottom;
        androidx.constraintlayout.widget.ConstraintLayout v1_0 = p6.a;
        com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding v2 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = v1_0.clInput;
        int v4_0 = p6.a;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        int v4_2 = v4_0.clInput.getPaddingLeft();
        int v5_0 = p6.a;
        if (v5_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        int v5_2 = v5_0.clInput.getPaddingTop();
        androidx.core.view.WindowInsetsCompat v6_1 = p6.a;
        if (v6_1 != null) {
            v2 = v6_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int vtmp7 = v2.clInput.getPaddingRight();
        if (v7_1 <= 0) {
            v7_1 = v0_3;
        }
        v1_1.setPadding(v4_2, v5_2, vtmp7, v7_1);
        return new androidx.core.view.WindowInsetsCompat$Builder(p8).setInsets(androidx.core.view.WindowInsetsCompat$Type.ime(), androidx.core.graphics.Insets.NONE).build();
    }

    public static final void v(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    public Object layout()
    {
        return 0;
    }

    public final com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel s()
    {
        return ((com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel) this.b.getValue());
    }

    public void setupViews(android.os.Bundle p8)
    {
        android.widget.ImageView v8_6 = this.getIntent().getStringExtra("agent_id");
        if (v8_6 == null) {
            v8_6 = "";
        }
        com.yunke.home.ui.newai.agents.chat.c v0_0 = this.getIntent().getStringExtra("agent_name");
        if (v0_0 == null) {
            v0_0 = "数字员工";
        }
        com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel v1_7 = this.getIntent().getStringExtra("agent_avatar");
        android.widget.ImageView v8_5 = kotlin.text.s.l(v8_6);
        if (v8_5 != null) {
            com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$b v2_9 = com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding.inflate(this.getLayoutInflater());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "inflate(...)");
            this.a = v2_9;
            com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding v3_0 = 0;
            if (v2_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_9 = 0;
            }
            this.setContentView(v2_9.getRoot());
            com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
            androidx.core.view.WindowCompat.setDecorFitsSystemWindows(this.getWindow(), 0);
            com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$b v2_14 = this.a;
            if (v2_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_14 = 0;
            }
            androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(v2_14.getRoot(), new com.yunke.home.ui.newai.agents.chat.b(this));
            com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$b v2_16 = this.a;
            if (v2_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_16 = 0;
            }
            v2_16.titleBar.H(v0_0);
            com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$b v2_18 = this.a;
            if (v2_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_18 = 0;
            }
            v2_18.titleBar.t(new com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$c(this));
            com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$b v2_20 = this.a;
            if (v2_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_20 = 0;
            }
            v2_20.rvConversation.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
            this.c.f(v1_7);
            com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel v1_8 = this.a;
            if (v1_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_8 = 0;
            }
            v1_8.rvConversation.setAdapter(this.c);
            this.s().k().observe(this, new com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$a(new com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$setupViews$3(this)));
            this.s().i().observe(this, new com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$a(new com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$setupViews$4(this)));
            this.s().j().observe(this, new com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$a(new com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$setupViews$5(this)));
            com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel v1_3 = this.a;
            if (v1_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatViewModel v1_4 = v1_3.etInput;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "etInput");
            v1_4.addTextChangedListener(new com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$b(this));
            this.s().l(v8_5.intValue(), v0_0);
            android.widget.ImageView v8_2 = this.a;
            if (v8_2 != null) {
                v3_0 = v8_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3_0.ivSend.setOnClickListener(new com.yunke.home.ui.newai.agents.chat.c(this));
            return;
        } else {
            com.android.lib.base.utils.l.a.d(this, "该员工不支持对话");
            this.finish();
            return;
        }
    }

    public final void t()
    {
        String v0_0 = this.a;
        android.widget.EditText v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_3 = kotlin.text.StringsKt__StringsKt.T0(v0_0.etInput.getText().toString()).toString();
        if (v0_3.length() != 0) {
            com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding v3_1 = this.a;
            if (v3_1 != null) {
                v1_0 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.etInput.setText("");
            this.s().m(v0_3);
            return;
        } else {
            return;
        }
    }

    public final void w()
    {
        boolean v0_3 = kotlin.jvm.internal.Intrinsics.areEqual(this.s().j().getValue(), Boolean.TRUE);
        android.widget.ImageView v1_0 = this.a;
        com.yunke.home.databinding.ActivityDigitalEmployeeChatBinding v2 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        android.widget.ImageView v1_1 = v1_0.ivSend;
        int v4_1 = this.a;
        if (v4_1 != 0) {
            v2 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if ((kotlin.text.StringsKt__StringsKt.T0(v2.etInput.getText().toString()).toString().length() <= 0) || (v0_3)) {
            int v4_8 = 0;
        } else {
            v4_8 = 1;
        }
        v1_1.setEnabled(v4_8);
        return;
    }
}
