package com.yunke.home.ui.digitalperson;
final class DigitalPersonFragment$triggerCarouselMerge$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.HBScriptInfo $s;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonFragment this$0;

    public DigitalPersonFragment$triggerCarouselMerge$2$1(com.yunke.home.ui.digitalperson.DigitalPersonFragment p1, com.yunke.home.model.response.HBScriptInfo p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$s = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.digitalperson.DigitalPersonFragment$triggerCarouselMerge$2$1(this.this$0, this.$s, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonFragment$triggerCarouselMerge$2$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            this.this$0.c();
            com.yunke.home.ui.digitalperson.DigitalPersonFragment.p0(this.this$0, this.$s);
            return kotlin.l.a;
        }
    }
}
