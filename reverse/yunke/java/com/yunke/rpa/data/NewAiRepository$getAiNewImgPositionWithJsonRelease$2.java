package com.yunke.rpa.data;
final class NewAiRepository$getAiNewImgPositionWithJsonRelease$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel $model;
    int label;
    final synthetic com.yunke.rpa.data.g this$0;

    public NewAiRepository$getAiNewImgPositionWithJsonRelease$2(com.yunke.rpa.data.g p1, com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$model = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.data.NewAiRepository$getAiNewImgPositionWithJsonRelease$2(this.this$0, this.$model, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.NewAiRepository$getAiNewImgPositionWithJsonRelease$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p4);
            String v4_1 = ((com.yunke.rpa.data.f) this.this$0.a.getValue());
            com.yunke.rpa.business.scripts.aiimg.model.AiVisionRequestModel v1_0 = this.$model;
            this.label = 1;
            IllegalStateException v3_1 = v4_1.b(v1_0, this);
            if (v3_1 != v0) {
                return v3_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
                return p4;
            }
        }
    }
}
