package com.yunke.helper.ui.newMain.frag;
final class NewHostingFragment$openWxSearchNickNameMore$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;
    final synthetic com.yunke.helper.ui.newMain.frag.NewHostingFragment c;
    final synthetic String d;

    NewHostingFragment$openWxSearchNickNameMore$1(com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.helper.ui.newMain.frag.NewHostingFragment p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.frag.NewHostingFragment$openWxSearchNickNameMore$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.frag.NewHostingFragment$openWxSearchNickNameMore$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlin.Unit v10_4;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_2 = this.a;
        if (v1_2 == 0) {
            kotlin.ResultKt.throwOnFailure(p10);
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("微信", this.b.getIndex());
            int v1_3 = this.b;
            android.content.Context v8_2 = this.c.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "requireContext()");
            this.a = 1;
            p10 = com.yunke.helper.script.CheckAppInfoScriptSuspend.a.d(v1_3, 1, v8_2, this);
            if (p10 != v0_0) {
                v10_4 = ((String) p10);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((String) p10), "主动中断")) {
                    if (android.text.TextUtils.isEmpty(((String) p10))) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("----当前异常，重启一次");
                        int v1_7 = this.b;
                        android.content.Context v8_4 = this.c.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "requireContext()");
                        this.a = 2;
                        p10 = com.yunke.helper.script.CheckAppInfoScriptSuspend.a.d(v1_7, 1, v8_4, this);
                        if (p10 != v0_0) {
                            v10_4 = ((String) p10);
                        } else {
                            return v0_0;
                        }
                    }
                } else {
                    com.yunke.util.j.c("HostingLog", "----主动中断");
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.ResultKt.throwOnFailure(p10);
            } else {
                if (v1_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p10);
                }
            }
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_4, "主动中断")) {
            com.yunke.helper.ui.newMain.frag.NewHostingFragment.m(this.c);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_4, "未登录")) {
                com.yunke.helper.ui.newMain.frag.NewHostingFragment.t(this.c, this.d, 0);
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前未登录");
            }
            return kotlin.Unit.INSTANCE;
        } else {
            com.yunke.util.j.c("HostingLog", "----主动中断");
            return kotlin.Unit.INSTANCE;
        }
    }
}
