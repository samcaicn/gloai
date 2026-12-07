package com.yunke.helper.script;
final class Script$g extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.script.Script$g a;

    static Script$g()
    {
        com.yunke.helper.script.Script$g.a = new com.yunke.helper.script.Script$g();
        return;
    }

    Script$g()
    {
        super(2);
        return;
    }

    public final void a(boolean p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "tag");
        com.yunke.helper.script.Script.Y(com.yunke.helper.script.Script.a, p10, p11, 0, 0, 0, 28, 0);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((Boolean) p1).booleanValue(), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }
}
