package com.yunke.helper.script;
final class Script$s extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String a;

    Script$s(String p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((String) p1), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "result");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tag");
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", this.a)) {
            com.yunke.helper.script.Script.a.V(p3, p4);
            return;
        } else {
            com.yunke.helper.a0.n().p().T(0);
            return;
        }
    }
}
