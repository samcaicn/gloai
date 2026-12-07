package com.yunke.home.ui.script.create;
final class ScriptGenerateActivity$observeViewModel$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.create.ScriptGenerateActivity this$0;

    public ScriptGenerateActivity$observeViewModel$1(com.yunke.home.ui.script.create.ScriptGenerateActivity p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1));
        return kotlin.l.a;
    }

    public final void invoke(Boolean p5)
    {
        int v1_0;
        androidx.constraintlayout.widget.ConstraintLayout v0_8 = com.yunke.home.ui.script.create.ScriptGenerateActivity.w(this.this$0).llLoading;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p5);
        int v2 = 8;
        if (!p5.booleanValue()) {
            v1_0 = 8;
        } else {
            v1_0 = 0;
        }
        int v1_2;
        v0_8.setVisibility(v1_0);
        if (!p5.booleanValue()) {
            v1_2 = 0;
        } else {
            v1_2 = 8;
        }
        int v1_4;
        com.yunke.home.ui.script.create.ScriptGenerateActivity.w(this.this$0).scrollContent.setVisibility(v1_2);
        if (!p5.booleanValue()) {
            v1_4 = 8;
        } else {
            v1_4 = 0;
        }
        int v1_8;
        com.yunke.home.ui.script.create.ScriptGenerateActivity.w(this.this$0).btnCancel.setVisibility(v1_4);
        if ((!com.yunke.home.ui.script.create.ScriptGenerateActivity.v(this.this$0)) || (p5.booleanValue())) {
            v1_8 = 8;
        } else {
            v1_8 = 0;
        }
        com.yunke.home.ui.script.create.ScriptGenerateActivity.w(this.this$0).btnSave.setVisibility(v1_8);
        if ((p5.booleanValue()) || (com.yunke.home.ui.script.create.ScriptGenerateActivity.v(this.this$0))) {
            v2 = 0;
        }
        com.yunke.home.ui.script.create.ScriptGenerateActivity.w(this.this$0).bottomBar.setVisibility(v2);
        return;
    }
}
