package com.yunke.home.ui.script;
final class ScriptComposeFragment$observeViewModel$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.ScriptComposeFragment this$0;

    public ScriptComposeFragment$observeViewModel$2(com.yunke.home.ui.script.ScriptComposeFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Integer) p1));
        return kotlin.l.a;
    }

    public final void invoke(Integer p3)
    {
        int v0_1 = com.yunke.home.ui.script.ScriptComposeFragment.G(this.this$0);
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("goodsAdapter");
            v0_1 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
        v0_1.j(p3.intValue());
        com.yunke.home.ui.script.ScriptComposeFragment.K(this.this$0, p3.intValue());
        return;
    }
}
