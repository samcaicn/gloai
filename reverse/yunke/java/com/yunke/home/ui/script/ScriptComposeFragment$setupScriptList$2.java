package com.yunke.home.ui.script;
final class ScriptComposeFragment$setupScriptList$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.ScriptComposeFragment this$0;

    public ScriptComposeFragment$setupScriptList$2(com.yunke.home.ui.script.ScriptComposeFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.ScriptItem) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.ScriptItem p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        com.yunke.home.model.response.GoodsBean v0_3 = com.yunke.home.ui.script.ScriptComposeFragment.J(this.this$0).v();
        if (v0_3 != null) {
            y1.a$a v1_0 = new y1.a$a(this.this$0.requireContext());
            android.content.Context v3_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            v1_0.d(new com.yunke.home.ui.script.ScriptComposeMoreDialog(v3_1, new com.yunke.home.ui.script.ScriptComposeFragment$setupScriptList$2$1(this.this$0, v0_3, p6))).J();
            return;
        } else {
            return;
        }
    }
}
