package com.yunke.helper.utils;
final class AppUninstallUtil$c$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    boolean a;
    int b;
    final synthetic com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo c;
    final synthetic android.content.Context d;

    AppUninstallUtil$c$a(com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo p1, android.content.Context p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.utils.AppUninstallUtil$c$a(this.c, this.d, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.AppUninstallUtil$c$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        Boolean v7_5;
        String v0_4;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = this.b;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            Boolean v7_10 = this.c.f();
            Object v1_0 = this.c.h();
            String v3_1 = new StringBuilder();
            v3_1.append("准备卸载应用: ");
            v3_1.append(v7_10);
            v3_1.append(" (");
            v3_1.append(v1_0);
            v3_1.append(")");
            com.yunke.util.j.a("AppUninstallUtil", v3_1.toString());
            v7_5 = com.yunke.helper.utils.AppUninstallUtil.a(com.yunke.helper.utils.AppUninstallUtil.a, this.d, this.c.h(), this.c.f());
            if (v7_5 == null) {
                String v0_2 = this.c.f();
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("卸载应用失败: ");
                v2_2.append(v0_2);
                com.yunke.util.j.a("AppUninstallUtil", v2_2.toString());
            } else {
                String v3_5 = this.c.f();
                StringBuilder v4_4 = new StringBuilder();
                v4_4.append("卸载应用成功: ");
                v4_4.append(v3_5);
                com.yunke.util.j.a("AppUninstallUtil", v4_4.toString());
                this.a = v7_5;
                this.b = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                    v0_4 = v7_5;
                    v7_5 = v0_4;
                } else {
                    return v0_0;
                }
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_4 = this.a;
                kotlin.ResultKt.throwOnFailure(p7);
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_5);
    }
}
