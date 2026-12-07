package com.yunke.home.ui.script;
public final class ManualInputScriptActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.script.ManualInputScriptActivity$Companion Companion;
    public android.widget.EditText a;
    public android.widget.EditText b;

    static ManualInputScriptActivity()
    {
        com.yunke.home.ui.script.ManualInputScriptActivity.Companion = new com.yunke.home.ui.script.ManualInputScriptActivity$Companion(0);
        return;
    }

    public ManualInputScriptActivity()
    {
        return;
    }

    public static synthetic void n(com.yunke.home.ui.script.ManualInputScriptActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.script.ManualInputScriptActivity.p(p0, p1);
        return;
    }

    public static final void p(com.yunke.home.ui.script.ManualInputScriptActivity p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v5_4 = p4.a;
        String v0_0 = 0;
        if (v5_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etScriptTitle");
            v5_4 = 0;
        }
        int v5_3 = kotlin.text.StringsKt__StringsKt.T0(v5_4.getText().toString()).toString();
        android.content.Intent v1_0 = p4.b;
        if (v1_0 != null) {
            v0_0 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("etScriptContent");
        }
        String v0_4 = kotlin.text.StringsKt__StringsKt.T0(v0_0.getText().toString()).toString();
        if (v5_3.length() != 0) {
            if (v0_4.length() != 0) {
                android.content.Intent v1_5 = new android.content.Intent();
                v1_5.putExtra("script_title", v5_3);
                v1_5.putExtra("script_content", v0_4);
                v1_5.putExtra("goods_id", p4.o());
                p4.setResult(-1, v1_5);
                p4.finish();
                return;
            } else {
                com.android.lib.base.utils.l.a.d(p4, "请输入剧本内容");
                return;
            }
        } else {
            com.android.lib.base.utils.l.a.d(p4, "请输入剧本标题");
            return;
        }
    }

    public Integer layout()
    {
        return Integer.valueOf(com.yunke.home.R$layout.activity_manual_input_script);
    }

    public bridge synthetic Object layout()
    {
        return this.layout();
    }

    public final long o()
    {
        return this.getIntent().getLongExtra("goods_id", -1);
    }

    public void setupViews(android.os.Bundle p3)
    {
        android.view.View v3_4 = ((com.hjq.bar.TitleBar) this.findViewById(com.yunke.home.R$id.title_bar));
        com.yunke.home.ui.script.a v0_8 = this.findViewById(com.yunke.home.R$id.et_script_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "findViewById(...)");
        this.a = ((android.widget.EditText) v0_8);
        com.yunke.home.ui.script.a v0_1 = this.findViewById(com.yunke.home.R$id.et_script_content);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "findViewById(...)");
        this.b = ((android.widget.EditText) v0_1);
        v3_4.t(new com.yunke.home.ui.script.ManualInputScriptActivity$a(this));
        this.findViewById(com.yunke.home.R$id.btn_save).setOnClickListener(new com.yunke.home.ui.script.a(this));
        return;
    }
}
