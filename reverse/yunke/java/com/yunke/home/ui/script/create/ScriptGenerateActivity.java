package com.yunke.home.ui.script.create;
public final class ScriptGenerateActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.script.create.ScriptGenerateActivity$Companion Companion;
    public final kotlin.c a;
    public final kotlin.c b;
    public String c;
    public String d;

    static ScriptGenerateActivity()
    {
        com.yunke.home.ui.script.create.ScriptGenerateActivity.Companion = new com.yunke.home.ui.script.create.ScriptGenerateActivity$Companion(0);
        return;
    }

    public ScriptGenerateActivity()
    {
        this.a = kotlin.d.a(new com.yunke.home.ui.script.create.ScriptGenerateActivity$vb$2(this));
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.script.create.ScriptGenerateViewModel), new com.yunke.home.ui.script.create.ScriptGenerateActivity$special$$inlined$viewModels$default$2(this), new com.yunke.home.ui.script.create.ScriptGenerateActivity$special$$inlined$viewModels$default$1(this), new com.yunke.home.ui.script.create.ScriptGenerateActivity$special$$inlined$viewModels$default$3(0, this));
        this.c = "";
        this.d = "";
        return;
    }

    public static final void D(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.content.DialogInterface p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.B().f();
        p0.finish();
        return;
    }

    public static final void H(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.B().f();
        p0.finish();
        return;
    }

    public static final void J(com.yunke.home.ui.script.create.ScriptGenerateActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.android.lib.base.utils.l v4_1 = ((String) p3.B().h().getValue());
        if (v4_1 != null) {
            android.content.ClipboardManager v1_0 = 0;
            if (kotlin.text.StringsKt__StringsKt.W(v4_1)) {
                v4_1 = 0;
            }
            if (v4_1 != null) {
                String v0_2 = p3.getSystemService("clipboard");
                if ((v0_2 instanceof android.content.ClipboardManager)) {
                    v1_0 = ((android.content.ClipboardManager) v0_2);
                }
                if (v1_0 != null) {
                    v1_0.setPrimaryClip(android.content.ClipData.newPlainText("剧本", v4_1));
                }
                com.android.lib.base.utils.l.a.d(p3, "已复制到剪贴板");
                return;
            }
        }
        com.android.lib.base.utils.l.a.d(p3, "暂无内容可复制");
        return;
    }

    public static final void L(com.yunke.home.ui.script.create.ScriptGenerateActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if ((!kotlin.text.StringsKt__StringsKt.W(p1.c)) && (!kotlin.text.StringsKt__StringsKt.W(p1.d))) {
            p1.B().j(p1.c, p1.d);
        }
        return;
    }

    public static final void N(com.yunke.home.ui.script.create.ScriptGenerateActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Intent v3_1 = ((String) p2.B().h().getValue());
        if (v3_1 != null) {
            if (kotlin.text.StringsKt__StringsKt.W(v3_1)) {
                v3_1 = 0;
            }
            if (v3_1 != null) {
                p2.setResult(-1, p2.getIntent().putExtra("script_content", v3_1));
                p2.finish();
            }
        }
        return;
    }

    public static final void P(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.content.DialogInterface p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    public static final void R(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.content.DialogInterface p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.A().btnSave.performClick();
        return;
    }

    public static final void S(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.content.DialogInterface p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    public static synthetic void n(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.script.create.ScriptGenerateActivity.D(p0, p1, p2);
        return;
    }

    public static synthetic void o(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.script.create.ScriptGenerateActivity.N(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.script.create.ScriptGenerateActivity.L(p0, p1);
        return;
    }

    public static synthetic void q(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.script.create.ScriptGenerateActivity.S(p0, p1, p2);
        return;
    }

    public static synthetic void r(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.script.create.ScriptGenerateActivity.J(p0, p1);
        return;
    }

    public static synthetic void s(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.script.create.ScriptGenerateActivity.R(p0, p1, p2);
        return;
    }

    public static synthetic void t(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.script.create.ScriptGenerateActivity.P(p0, p1, p2);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.script.create.ScriptGenerateActivity.H(p0, p1);
        return;
    }

    public static final synthetic boolean v(com.yunke.home.ui.script.create.ScriptGenerateActivity p0)
    {
        return p0.z();
    }

    public static final synthetic com.yunke.home.databinding.ActivityScriptGenerateBinding w(com.yunke.home.ui.script.create.ScriptGenerateActivity p0)
    {
        return p0.A();
    }

    public static final synthetic void x(com.yunke.home.ui.script.create.ScriptGenerateActivity p0)
    {
        p0.C();
        return;
    }

    public static final synthetic void y(com.yunke.home.ui.script.create.ScriptGenerateActivity p0, CharSequence p1)
    {
        p0.T(p1);
        return;
    }

    public final com.yunke.home.databinding.ActivityScriptGenerateBinding A()
    {
        return ((com.yunke.home.databinding.ActivityScriptGenerateBinding) this.a.getValue());
    }

    public final com.yunke.home.ui.script.create.ScriptGenerateViewModel B()
    {
        return ((com.yunke.home.ui.script.create.ScriptGenerateViewModel) this.b.getValue());
    }

    public final void C()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.B().i().getValue(), Boolean.TRUE)) {
            if (!this.E()) {
                this.finish();
                return;
            } else {
                this.Q();
                return;
            }
        } else {
            new androidx.appcompat.app.AlertDialog$Builder(this).setTitle("取消生成").setMessage("剧本正在生成中，确定要取消吗？").setPositiveButton("确定", new com.yunke.home.ui.script.create.p(this)).setNegativeButton("继续等待", 0).show();
            return;
        }
    }

    public final boolean E()
    {
        int v0_2;
        int v0_5 = ((CharSequence) this.B().h().getValue());
        if ((v0_5 != 0) && (!kotlin.text.StringsKt__StringsKt.W(v0_5))) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if ((v0_2 != 0) || (this.z())) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void F()
    {
        this.B().i().observe(this, new com.yunke.home.ui.script.create.ScriptGenerateActivity$a(new com.yunke.home.ui.script.create.ScriptGenerateActivity$observeViewModel$1(this)));
        this.B().h().observe(this, new com.yunke.home.ui.script.create.ScriptGenerateActivity$a(new com.yunke.home.ui.script.create.ScriptGenerateActivity$observeViewModel$2(this)));
        this.B().g().observe(this, new com.yunke.home.ui.script.create.ScriptGenerateActivity$a(new com.yunke.home.ui.script.create.ScriptGenerateActivity$observeViewModel$3(this)));
        return;
    }

    public final void G()
    {
        this.A().btnCancel.setOnClickListener(new com.yunke.home.ui.script.create.w(this));
        return;
    }

    public final void I()
    {
        this.A().btnCopy.setOnClickListener(new com.yunke.home.ui.script.create.u(this));
        return;
    }

    public final void K()
    {
        this.A().btnRegenerate.setOnClickListener(new com.yunke.home.ui.script.create.v(this));
        return;
    }

    public final void M()
    {
        this.A().btnSave.setOnClickListener(new com.yunke.home.ui.script.create.t(this));
        return;
    }

    public final void O()
    {
        this.A().titleBar.t(new com.yunke.home.ui.script.create.ScriptGenerateActivity$b(this));
        return;
    }

    public final void Q()
    {
        new androidx.appcompat.app.AlertDialog$Builder(this).setTitle("内容未保存").setMessage("生成的剧本内容尚未保存，确定要放弃吗？").setPositiveButton("放弃并返回", new com.yunke.home.ui.script.create.q(this)).setNeutralButton("取消", 0).setNegativeButton("保存并使用", new com.yunke.home.ui.script.create.r(this)).show();
        return;
    }

    public final void T(CharSequence p3)
    {
        Object[] v3_1;
        if (p3 == null) {
            v3_1 = 0;
        } else {
            v3_1 = p3.length();
        }
        this.A().tvWordCount.setText(this.getString(com.yunke.home.R$string.script_generate_word_count_format, new Object[] {Integer.valueOf(v3_1)})));
        return;
    }

    public Object layout()
    {
        return this.A().getRoot();
    }

    public boolean onKeyDown(int p2, android.view.KeyEvent p3)
    {
        if (p2 != 4) {
            return super.onKeyDown(p2, p3);
        } else {
            this.C();
            return 1;
        }
    }

    public void setupViews(android.os.Bundle p3)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        com.yunke.home.ui.script.create.ScriptGenerateViewModel v3_1 = this.getIntent().getStringExtra("script_prompt");
        String v0_0 = "";
        if (v3_1 == null) {
            v3_1 = "";
        }
        this.c = v3_1;
        com.yunke.home.ui.script.create.ScriptGenerateViewModel v3_3 = this.getIntent().getStringExtra("script_model");
        if (v3_3 != null) {
            v0_0 = v3_3;
        }
        this.d = v0_0;
        if ((!kotlin.text.StringsKt__StringsKt.W(this.c)) && (!kotlin.text.StringsKt__StringsKt.W(this.d))) {
            this.O();
            this.G();
            this.M();
            this.I();
            this.K();
            this.F();
            this.B().j(this.c, this.d);
            return;
        } else {
            new androidx.appcompat.app.AlertDialog$Builder(this).setMessage("缺少提示词或模型，请返回重新选择").setPositiveButton("确定", new com.yunke.home.ui.script.create.s(this)).setCancelable(0).show();
            return;
        }
    }

    public final boolean z()
    {
        return this.getIntent().getBooleanExtra("return_script", 0);
    }
}
