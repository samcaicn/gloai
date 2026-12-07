package com.yunke.helper.script;
final class Script$e extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.script.Script$e a;

    static Script$e()
    {
        com.yunke.helper.script.Script$e.a = new com.yunke.helper.script.Script$e();
        return;
    }

    Script$e()
    {
        super(2);
        return;
    }

    public final void a(boolean p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((Boolean) p1).booleanValue(), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }
}
