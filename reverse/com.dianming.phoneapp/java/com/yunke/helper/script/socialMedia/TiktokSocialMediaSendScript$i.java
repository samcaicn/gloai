package com.yunke.helper.script.socialMedia;
final class TiktokSocialMediaSendScript$i extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    int b;
    final synthetic com.yunke.repository.db.table.AppInstanceModel c;

    TiktokSocialMediaSendScript$i(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$i(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$i) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        long v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_2 = this.b;
        if (v1_2 == 0) {
            kotlin.Unit v7_3;
            kotlin.ResultKt.throwOnFailure(p7);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动抖音中，请稍等...");
            kotlin.Unit v7_2 = this.c;
            if (v7_2 == null) {
                v7_3 = 0;
            } else {
                v7_3 = v7_2.getIndex();
            }
            v1_1 = v7_3;
            com.yunke.helper.utils.AppUtils.a.C();
            this.a = v1_1;
            this.b = 1;
            if (com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.c(com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a, 1000, this) != v0_0) {
                this.b = 2;
                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("抖音", v1_1, this) != v0_0) {
                    this.b = 3;
                    if (com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.c(com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a, 3000, this) == v0_0) {
                        return v0_0;
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                v1_1 = this.a;
                kotlin.ResultKt.throwOnFailure(p7);
            } else {
                if (v1_2 == 2) {
                    kotlin.ResultKt.throwOnFailure(p7);
                } else {
                    if (v1_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p7);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
