package com.yunke.helper.script.growupnew;
final class XHSGrowUpBaseScript$n extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    int b;
    final synthetic com.yunke.repository.db.table.AppInstanceModel c;

    XHSGrowUpBaseScript$n(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$n(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.growupnew.XHSGrowUpBaseScript$n) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        int v1_2;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.b) {
            case 0:
                Object v5_4;
                kotlin.ResultKt.throwOnFailure(p5);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动小红书中，请稍等...");
                Object v5_3 = this.c;
                if (v5_3 == null) {
                    v5_4 = 0;
                } else {
                    v5_4 = v5_3.getIndex();
                }
                v1_2 = v5_4;
                com.yunke.helper.utils.AppUtils.a.n("com.xingin.xhs");
                this.a = v1_2;
                this.b = 1;
                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, this) != v0_0) {
                    this.b = 2;
                    if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("小红书", v1_2, this) != v0_0) {
                        this.b = 3;
                        if (com.yunke.helper.script.growupnew.XHSGrowUpBaseScript.a.F(this) != v0_0) {
                            this.b = 4;
                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(3000, this) != v0_0) {
                                if (this.c != null) {
                                } else {
                                    this.b = 5;
                                    if (com.yunke.helper.utils.AppUtils.a.B(this) != v0_0) {
                                        this.b = 6;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, this) != v0_0) {
                                        } else {
                                            return v0_0;
                                        }
                                    } else {
                                        return v0_0;
                                    }
                                }
                            } else {
                                return v0_0;
                            }
                        } else {
                            return v0_0;
                        }
                    } else {
                        return v0_0;
                    }
                } else {
                    return v0_0;
                }
            case 1:
                v1_2 = this.a;
                kotlin.ResultKt.throwOnFailure(p5);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(p5);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(p5);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(p5);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(p5);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(p5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }
}
