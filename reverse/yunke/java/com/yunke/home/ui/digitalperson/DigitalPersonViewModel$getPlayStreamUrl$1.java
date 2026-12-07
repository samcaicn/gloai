package com.yunke.home.ui.digitalperson;
final class DigitalPersonViewModel$getPlayStreamUrl$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $roomId;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonViewModel this$0;

    public DigitalPersonViewModel$getPlayStreamUrl$1(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$roomId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$getPlayStreamUrl$1(this.this$0, this.$roomId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonViewModel$getPlayStreamUrl$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                com.android.lib.base.data.Resource v4_7 = com.yunke.home.ui.digitalperson.DigitalPersonViewModel.c(this.this$0);
                com.android.lib.base.data.Resource$Companion v1_2 = this.$roomId;
                this.label = 1;
                p4 = v4_7.f(v1_2, this);
                if (p4 != v0_0) {
                    com.yunke.home.ui.digitalperson.DigitalPersonViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((com.yunke.home.model.response.DigitalStreamInfoData) p4)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v3_1 = new IllegalStateException;
                    v3_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v3_1;
                } else {
                    kotlin.e.b(p4);
                }
            }
        } catch (com.android.lib.base.data.Resource v4_2) {
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v4_2));
        }
        return kotlin.l.a;
    }
}
