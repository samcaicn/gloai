package com.yunke.home.ui.script;
final class ScriptComposeFragment$setupScriptList$2$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.model.response.GoodsBean $goods;
    final synthetic com.yunke.home.model.ScriptItem $item;
    final synthetic com.yunke.home.ui.script.ScriptComposeFragment this$0;

    public ScriptComposeFragment$setupScriptList$2$1(com.yunke.home.ui.script.ScriptComposeFragment p1, com.yunke.home.model.response.GoodsBean p2, com.yunke.home.model.ScriptItem p3)
    {
        this.this$0 = p1;
        this.$goods = p2;
        this.$item = p3;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        com.yunke.home.ui.script.ScriptComposeFragment.J(this.this$0).C(this.$goods.getId(), this.$item.getId());
        return;
    }
}
