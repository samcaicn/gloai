package com.yunke.home.ui.script;
final class ScriptComposeFragment$setupGoodsList$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.script.ScriptComposeFragment this$0;

    public ScriptComposeFragment$setupGoodsList$2(com.yunke.home.ui.script.ScriptComposeFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.model.response.GoodsBean) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.GoodsBean p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 0>");
        y1.a$a v4_2 = new y1.a$a(this.this$0.requireContext());
        android.content.Context v1_0 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        v4_2.d(new com.yunke.home.ui.script.ScriptComposeMoreDialog(v1_0, new com.yunke.home.ui.script.ScriptComposeFragment$setupGoodsList$2$1(this.this$0, p5))).J();
        return;
    }
}
