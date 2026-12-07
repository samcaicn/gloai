package com.yunke.helper.utils;
final class AppUninstallUsageExample$a$e$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function2 a;

    AppUninstallUsageExample$a$e$a(kotlin.jvm.functions.Function2 p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(boolean p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        kotlin.jvm.functions.Function2 v0_3 = new StringBuilder();
        v0_3.append("卸载结果: ");
        v0_3.append(p4);
        com.yunke.util.j.a("AppUninstallUsageExample", v0_3.toString());
        kotlin.jvm.functions.Function2 v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.invoke(Boolean.valueOf(p3), p4);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((Boolean) p1).booleanValue(), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }
}
