package com.yunke.home.ui.digitalperson;
final class DigitalPersonFragment$startCarouselMonitor$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $hasRefreshedOnStart;
    final synthetic com.yunke.home.ui.digitalperson.CarouselProgress $progress;
    final synthetic com.yunke.home.model.response.HBScriptInfo $scriptInfo;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonFragment this$0;

    public DigitalPersonFragment$startCarouselMonitor$1$1(com.yunke.home.ui.digitalperson.CarouselProgress p1, com.yunke.home.ui.digitalperson.DigitalPersonFragment p2, com.yunke.home.model.response.HBScriptInfo p3, kotlin.jvm.internal.Ref$BooleanRef p4, kotlin.coroutines.c p5)
    {
        this.$progress = p1;
        this.this$0 = p2;
        this.$scriptInfo = p3;
        this.$hasRefreshedOnStart = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonFragment$startCarouselMonitor$1$1(this.$progress, this.this$0, this.$scriptInfo, this.$hasRefreshedOnStart, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonFragment$startCarouselMonitor$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            com.yunke.home.ui.digitalperson.DigitalPersonFragment v7_2 = new IllegalStateException;
            v7_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v7_2;
        } else {
            kotlin.e.b(p8);
            com.yunke.home.ui.digitalperson.DigitalPersonFragment v8_3 = com.yunke.home.ui.digitalperson.DigitalPersonFragment$startCarouselMonitor$1$1$a.a[this.$progress.a().ordinal()];
            if ((v8_3 == 1) || (v8_3 == 2)) {
                com.yunke.home.ui.digitalperson.DigitalPersonFragment v8_5 = com.yunke.home.ui.digitalperson.DigitalPersonFragment.m0(this.this$0);
                if (v8_5 != null) {
                    v8_5.R(this.$scriptInfo);
                }
            } else {
                if (v8_3 == 3) {
                    this.this$0.U().p();
                    com.yunke.home.ui.digitalperson.DigitalPersonFragment v8_9 = com.yunke.home.ui.digitalperson.DigitalPersonFragment.m0(this.this$0);
                    if (v8_9 != null) {
                        v8_9.R(this.$scriptInfo);
                    }
                    com.yunke.home.ui.digitalperson.DigitalPersonFragment v8_10 = this.$hasRefreshedOnStart;
                    if (!v8_10.element) {
                        v8_10.element = 1;
                        this.this$0.c();
                    }
                    com.yunke.home.model.response.HBScriptInfo v1_4 = this.$scriptInfo;
                    com.yunke.home.ui.digitalperson.DigitalPersonViewModel.M(this.this$0.U(), v1_4, 0, new com.yunke.home.ui.digitalperson.DigitalPersonFragment$startCarouselMonitor$1$1$1(this.this$0, v1_4), 2, 0);
                }
            }
            return kotlin.l.a;
        }
    }
}
