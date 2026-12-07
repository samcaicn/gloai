package com.yunke.helper.script;
final class Script$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;

    Script$a(kotlin.jvm.functions.Function0 p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(boolean p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "tag");
        com.yunke.helper.script.Script v1 = com.yunke.helper.script.Script.a;
        if (v1.k(p11, p10)) {
            v1.P(0);
            com.yunke.helper.script.Script.Y(v1, p10, p11, 0, 0, 0, 28, 0);
            return;
        } else {
            v1.A(this.a, p11);
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((Boolean) p1).booleanValue(), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }
}
