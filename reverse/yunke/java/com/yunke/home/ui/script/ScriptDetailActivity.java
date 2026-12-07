package com.yunke.home.ui.script;
public final class ScriptDetailActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.script.ScriptDetailActivity$Companion Companion;
    public final kotlin.c a;
    public String b;

    static ScriptDetailActivity()
    {
        com.yunke.home.ui.script.ScriptDetailActivity.Companion = new com.yunke.home.ui.script.ScriptDetailActivity$Companion(0);
        return;
    }

    public ScriptDetailActivity()
    {
        this.a = kotlin.d.a(new com.yunke.home.ui.script.ScriptDetailActivity$vb$2(this));
        this.b = "";
        return;
    }

    public static synthetic void n(com.yunke.home.ui.script.ScriptDetailActivity p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.script.ScriptDetailActivity.t(p0, p1, p2);
        return;
    }

    public static synthetic void o(com.yunke.home.ui.script.ScriptDetailActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.script.ScriptDetailActivity.x(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.home.ui.script.ScriptDetailActivity p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.script.ScriptDetailActivity.u(p0, p1, p2);
        return;
    }

    public static final synthetic void q(com.yunke.home.ui.script.ScriptDetailActivity p0)
    {
        p0.s();
        return;
    }

    public static final void t(com.yunke.home.ui.script.ScriptDetailActivity p0, android.content.DialogInterface p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.w();
        return;
    }

    public static final void u(com.yunke.home.ui.script.ScriptDetailActivity p0, android.content.DialogInterface p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    public static final void x(com.yunke.home.ui.script.ScriptDetailActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.w();
        return;
    }

    public Object layout()
    {
        return this.r().getRoot();
    }

    public final com.yunke.home.databinding.ActivityScriptDetailBinding r()
    {
        return ((com.yunke.home.databinding.ActivityScriptDetailBinding) this.a.getValue());
    }

    public final void s()
    {
        if (!this.v()) {
            this.finish();
            return;
        } else {
            new android.app.AlertDialog$Builder(this).setTitle("提示").setMessage("内容已修改，是否保存？").setPositiveButton("保存", new com.yunke.home.ui.script.r(this)).setNegativeButton("不保存", new com.yunke.home.ui.script.s(this)).setNeutralButton("取消", 0).show();
            return;
        }
    }

    public void setupViews(android.os.Bundle p3)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        android.widget.TextView v3_1 = this.getIntent().getStringExtra("script_content");
        if (v3_1 == null) {
            v3_1 = "";
        }
        this.b = v3_1;
        this.r().etContent.setText(this.b);
        this.r().etContent.setSelection(this.b.length());
        this.r().titleBar.t(new com.yunke.home.ui.script.ScriptDetailActivity$a(this));
        this.getOnBackPressedDispatcher().addCallback(this, new com.yunke.home.ui.script.ScriptDetailActivity$setupViews$2(this));
        this.r().btnSave.setOnClickListener(new com.yunke.home.ui.script.t(this));
        return;
    }

    public final boolean v()
    {
        String v0_2;
        String v0_4 = this.r().etContent.getText();
        if (v0_4 == null) {
            v0_2 = 0;
        } else {
            String v0_5 = v0_4.toString();
            if (v0_5 == null) {
            } else {
                v0_2 = kotlin.text.StringsKt__StringsKt.T0(v0_5).toString();
            }
        }
        if (v0_2 == null) {
            v0_2 = "";
        }
        return (kotlin.jvm.internal.Intrinsics.areEqual(v0_2, this.b) ^ 1);
    }

    public final void w()
    {
        int v0_2;
        int v0_4 = this.r().etContent.getText();
        if (v0_4 == 0) {
            v0_2 = 0;
        } else {
            int v0_7 = v0_4.toString();
            if (v0_7 == 0) {
            } else {
                v0_2 = kotlin.text.StringsKt__StringsKt.T0(v0_7).toString();
            }
        }
        if (v0_2 == 0) {
            v0_2 = "";
        }
        if (v0_2.length() != 0) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2, this.b)) {
                android.content.Intent v1_4 = new android.content.Intent();
                v1_4.putExtra("script_id", this.getIntent().getLongExtra("script_id", -1));
                v1_4.putExtra("goods_id", this.getIntent().getLongExtra("goods_id", -1));
                v1_4.putExtra("updated_content", v0_2);
                this.setResult(-1, v1_4);
                this.finish();
                return;
            } else {
                this.finish();
                return;
            }
        } else {
            com.android.lib.base.utils.l.a.d(this, "剧本内容不能为空");
            return;
        }
    }
}
