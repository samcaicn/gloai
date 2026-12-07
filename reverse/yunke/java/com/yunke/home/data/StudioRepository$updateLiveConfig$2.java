package com.yunke.home.data;
final class StudioRepository$updateLiveConfig$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.studio.model.StudioLiveConfig $config;
    int label;
    final synthetic com.yunke.home.data.StudioRepository this$0;

    public StudioRepository$updateLiveConfig$2(com.yunke.home.data.StudioRepository p1, com.yunke.api.studio.model.StudioLiveConfig p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$config = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.StudioRepository$updateLiveConfig$2(this.this$0, this.$config, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.StudioRepository$updateLiveConfig$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p8);
            String v8_8 = this.this$0;
            com.yunke.home.data.StudioRepository v1_0 = this.$config;
            this.label = 1;
            if (com.yunke.home.data.StudioRepository.e(v8_8, v1_0, this) != v0) {
                String v8_3 = new com.yunke.home.data.StudioRepository$updateLiveConfig$2$1(this.this$0, this.$config, 0);
                this.label = 2;
                if (com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v8_3, this, 1, 0) != v0) {
                    String v8_6 = new com.yunke.home.data.StudioRepository$updateLiveConfig$2$2(this.this$0, this.$config, 0);
                    this.label = 3;
                    if (com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v8_6, this, 1, 0) == v0) {
                        return v0;
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p8);
            } else {
                if (v1_2 == 2) {
                    kotlin.e.b(p8);
                } else {
                    if (v1_2 != 3) {
                        kotlin.Result v7_2 = new IllegalStateException;
                        v7_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v7_2;
                    } else {
                        kotlin.e.b(p8);
                    }
                }
            }
        }
        return kotlin.Result.box-impl(kotlin.Result.constructor-impl(kotlin.l.a));
    }
}
