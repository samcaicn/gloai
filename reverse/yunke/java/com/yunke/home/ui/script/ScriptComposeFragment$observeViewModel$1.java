package com.yunke.home.ui.script;
final class ScriptComposeFragment$observeViewModel$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.ScriptComposeFragment this$0;

    public ScriptComposeFragment$observeViewModel$1(com.yunke.home.ui.script.ScriptComposeFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.l.a;
    }

    public final void invoke(java.util.List p1)
    {
        int v0_2 = com.yunke.home.ui.script.ScriptComposeFragment.G(this.this$0);
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("goodsAdapter");
            v0_2 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(p1);
        v0_2.submitList(kotlin.collections.CollectionsKt___CollectionsKt.F0(p1));
        return;
    }
}
