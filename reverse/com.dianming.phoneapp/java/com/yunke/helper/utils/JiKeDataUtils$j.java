package com.yunke.helper.utils;
final class JiKeDataUtils$j extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest c;

    JiKeDataUtils$j(com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.utils.JiKeDataUtils$j(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.JiKeDataUtils$j) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v1_5;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.b) {
            case 0:
                kotlin.ResultKt.throwOnFailure(p5);
                this.b = 1;
                p5 = com.yunke.helper.utils.JiKeDataUtils.a(com.yunke.helper.utils.JiKeDataUtils.a, this);
                if (p5 != v0_0) {
                    if (((Boolean) p5).booleanValue()) {
                        String v1_3 = this.c.l();
                        this.b = 2;
                        p5 = com.yunke.helper.utils.JiKeDataUtils.a.i(v1_3, this);
                        if (p5 != v0_0) {
                            v1_5 = ((String) p5);
                            if ((((String) p5) != null) && (((String) p5).length() != 0)) {
                                Object v5_6 = com.yunke.helper.utils.JiKeDataUtils.a;
                                java.util.List v2_3 = v5_6.h(this.c.m());
                                this.a = ((String) p5);
                                this.b = 4;
                                p5 = com.yunke.helper.utils.JiKeDataUtils.b(v5_6, v2_3, this);
                                if (p5 != v0_0) {
                                    if (((Boolean) p5).booleanValue()) {
                                        int v3_1 = this.c;
                                        this.a = 0;
                                        this.b = 6;
                                        if (com.yunke.helper.utils.JiKeDataUtils.c(com.yunke.helper.utils.JiKeDataUtils.a, v3_1, v1_5, this) != v0_0) {
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                            return v0_0;
                                        }
                                    } else {
                                        this.a = 0;
                                        this.b = 5;
                                        if (com.yunke.helper.utils.JiKeDataUtils.d(com.yunke.helper.utils.JiKeDataUtils.a, "资源下载异常", this) != v0_0) {
                                        } else {
                                            return v0_0;
                                        }
                                    }
                                } else {
                                    return v0_0;
                                }
                            } else {
                                this.b = 3;
                                if (com.yunke.helper.utils.JiKeDataUtils.d(com.yunke.helper.utils.JiKeDataUtils.a, "手机号获取异常，请联系管理员", this) != v0_0) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                    return v0_0;
                                }
                            }
                        } else {
                            return v0_0;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return v0_0;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(p5);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(p5);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(p5);
                return kotlin.Unit.INSTANCE;
            case 4:
                v1_5 = ((String) this.a);
                kotlin.ResultKt.throwOnFailure(p5);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(p5);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(p5);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }
}
