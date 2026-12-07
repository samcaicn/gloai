package com.yunke.helper.ui;
final class SocialMediaScriptTestActivity$runScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic int b;
    final synthetic String c;

    SocialMediaScriptTestActivity$runScript$1(int p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.SocialMediaScriptTestActivity$runScript$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.SocialMediaScriptTestActivity$runScript$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            String v6_10 = this.b;
            if (v6_10 == null) {
                String v6_1 = this.c;
                this.a = 1;
                p6 = com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt.startDaZhongDianPingSocialMediaScript(v6_1, 0, this);
                if (p6 != v0_0) {
                    return ((String) p6);
                }
            } else {
                if (v6_10 == 1) {
                    String v6_2 = this.c;
                    this.a = 2;
                    p6 = com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.startBiliBiliSocialMediaScript(v6_2, 0, this);
                    if (p6 != v0_0) {
                        return ((String) p6);
                    }
                } else {
                    if (v6_10 == 2) {
                        String v6_3 = this.c;
                        this.a = 3;
                        p6 = com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt.startGZHSocialMediaScript(v6_3, 0, this);
                        if (p6 != v0_0) {
                            return ((String) p6);
                        }
                    } else {
                        return "未知脚本类型";
                    }
                }
            }
            return v0_0;
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(p6);
                return ((String) p6);
            } else {
                if (v1_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(p6);
                    return ((String) p6);
                } else {
                    if (v1_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p6);
                    }
                }
            }
        }
        return ((String) p6);
    }
}
