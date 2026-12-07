package com.yunke.helper.script;
final class Script$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.script.Script$d a;

    static Script$d()
    {
        com.yunke.helper.script.Script$d.a = new com.yunke.helper.script.Script$d();
        return;
    }

    Script$d()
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
