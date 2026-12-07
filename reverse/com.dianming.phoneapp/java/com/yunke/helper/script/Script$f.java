package com.yunke.helper.script;
final class Script$f extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.script.Script$f a;

    static Script$f()
    {
        com.yunke.helper.script.Script$f.a = new com.yunke.helper.script.Script$f();
        return;
    }

    Script$f()
    {
        super(2);
        return;
    }

    public final void a(String p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "tag");
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((Boolean) p2).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
