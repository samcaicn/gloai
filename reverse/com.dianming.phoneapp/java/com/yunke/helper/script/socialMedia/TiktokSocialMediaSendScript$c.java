package com.yunke.helper.script.socialMedia;
final class TiktokSocialMediaSendScript$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;

    TiktokSocialMediaSendScript$c(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$c(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p11);
            com.yunke.helper.script.util.TikTokStartUtil.d(com.yunke.helper.script.util.TikTokStartUtil.a, 0, 1, 0);
            if (this.b != null) {
                this.a = 3;
                if (com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.c(com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a, 1000, this) != v0_0) {
                    long v1_4 = this.b.getIndex();
                    this.a = 4;
                    if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("抖音", v1_4, this) != v0_0) {
                        this.a = 5;
                        if (com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.c(com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a, 2000, this) == v0_0) {
                            return v0_0;
                        }
                        return kotlin.Unit.INSTANCE;
                    }
                    kotlin.ResultKt.throwOnFailure(p11);
                }
            } else {
                this.a = 1;
                if (com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.c(com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a, 1000, this) != v0_0) {
                    this.a = 2;
                    if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("抖音", 0, this) != v0_0) {
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p11);
            } else {
                if (v1_1 != 2) {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(p11);
                    } else {
                        if (v1_1 != 4) {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(p11);
                            }
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
