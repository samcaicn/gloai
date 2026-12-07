package com.yunke.helper.script;
final class Script$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;

    Script$b(kotlin.jvm.functions.Function0 p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        if (p3 == null) {
            com.yunke.helper.script.Script v3_1 = com.yunke.helper.script.Script.a;
            if (!v3_1.k(p2, 0)) {
                v3_1.A(this.a, p2);
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((Boolean) p2).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
