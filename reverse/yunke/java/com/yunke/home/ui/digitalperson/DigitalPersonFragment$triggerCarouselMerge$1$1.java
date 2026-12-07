package com.yunke.home.ui.digitalperson;
final class DigitalPersonFragment$triggerCarouselMerge$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $hasRefreshedOnStart;
    final synthetic boolean $isCompleted;
    final synthetic com.yunke.home.model.response.HBScriptInfo $updatedScriptInfo;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonFragment this$0;

    public DigitalPersonFragment$triggerCarouselMerge$1$1(com.yunke.home.ui.digitalperson.DigitalPersonFragment p1, com.yunke.home.model.response.HBScriptInfo p2, boolean p3, kotlin.jvm.internal.Ref$BooleanRef p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$updatedScriptInfo = p2;
        this.$isCompleted = p3;
        this.$hasRefreshedOnStart = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonFragment$triggerCarouselMerge$1$1(this.this$0, this.$updatedScriptInfo, this.$isCompleted, this.$hasRefreshedOnStart, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonFragment$triggerCarouselMerge$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            com.yunke.home.ui.digitalperson.DigitalPersonFragment v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            kotlin.jvm.internal.Ref$BooleanRef v2_1 = com.yunke.home.ui.digitalperson.DigitalPersonFragment.m0(this.this$0);
            if (v2_1 != null) {
                v2_1.R(this.$updatedScriptInfo);
            }
            if (!this.$isCompleted) {
                kotlin.jvm.internal.Ref$BooleanRef v2_3 = this.$hasRefreshedOnStart;
                if (!v2_3.element) {
                    v2_3.element = 1;
                    this.this$0.c();
                }
            } else {
                com.yunke.home.ui.digitalperson.DigitalPersonFragment.o0(this.this$0, 0);
                this.this$0.c();
            }
            return kotlin.l.a;
        }
    }
}
