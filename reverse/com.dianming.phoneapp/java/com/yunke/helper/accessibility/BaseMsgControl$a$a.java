package com.yunke.helper.accessibility;
final class BaseMsgControl$a$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.accessibility.BaseMsgControl$a$a a;

    static BaseMsgControl$a$a()
    {
        com.yunke.helper.accessibility.BaseMsgControl$a$a.a = new com.yunke.helper.accessibility.BaseMsgControl$a$a();
        return;
    }

    BaseMsgControl$a$a()
    {
        super(1);
        return;
    }

    public final CharSequence a(com.yunke.repository.entity.ScriptLibraryResult p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return p2.getGroupId();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.entity.ScriptLibraryResult) p1));
    }
}
