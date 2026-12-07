package com.yunke.home.ui.script;
final class ScriptComposeFragment$setupScriptList$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.ScriptComposeFragment this$0;

    public ScriptComposeFragment$setupScriptList$1(com.yunke.home.ui.script.ScriptComposeFragment p1)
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

    public final void invoke(com.yunke.home.model.ScriptItem p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        androidx.activity.result.ActivityResultLauncher v0_2 = com.yunke.home.ui.script.ScriptComposeFragment.I(this.this$0);
        android.content.Context v2 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
        v0_2.launch(com.yunke.home.ui.script.ScriptDetailActivity.Companion.intentForEdit(v2, p9.getId(), p9.getGoodsId(), p9.getContent()));
        return;
    }
}
