package com.yunke.home.ui.script;
final class ScriptComposeViewModel$removeScript$1$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic long $scriptId;

    public ScriptComposeViewModel$removeScript$1$2(long p1)
    {
        this.$scriptId = p1;
        super(1);
        return;
    }

    public final Boolean invoke(com.yunke.home.model.ScriptItem p3)
    {
        Boolean v2_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        if (p3.getId() != this.$scriptId) {
            v2_4 = 0;
        } else {
            v2_4 = 1;
        }
        return Boolean.valueOf(v2_4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.home.model.ScriptItem) p1));
    }
}
