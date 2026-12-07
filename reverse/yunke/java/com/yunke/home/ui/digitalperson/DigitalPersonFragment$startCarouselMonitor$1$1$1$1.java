package com.yunke.home.ui.digitalperson;
final class DigitalPersonFragment$startCarouselMonitor$1$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $isCompleted;
    final synthetic com.yunke.home.model.response.HBScriptInfo $scriptInfo;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonFragment this$0;

    public DigitalPersonFragment$startCarouselMonitor$1$1$1$1(com.yunke.home.ui.digitalperson.DigitalPersonFragment p1, com.yunke.home.model.response.HBScriptInfo p2, boolean p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$scriptInfo = p2;
        this.$isCompleted = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonFragment$startCarouselMonitor$1$1$1$1(this.this$0, this.$scriptInfo, this.$isCompleted, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonFragment$startCarouselMonitor$1$1$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            com.yunke.home.ui.digitalperson.DigitalPersonFragment v2_1 = com.yunke.home.ui.digitalperson.DigitalPersonFragment.m0(this.this$0);
            if (v2_1 != null) {
                v2_1.R(this.$scriptInfo);
            }
            if (this.$isCompleted) {
                com.yunke.home.ui.digitalperson.DigitalPersonFragment.o0(this.this$0, 0);
                this.this$0.c();
            }
            return kotlin.l.a;
        }
    }
}
