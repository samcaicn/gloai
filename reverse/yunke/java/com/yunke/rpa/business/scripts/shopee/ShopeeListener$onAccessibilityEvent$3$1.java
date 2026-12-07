package com.yunke.rpa.business.scripts.shopee;
final class ShopeeListener$onAccessibilityEvent$3$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.view.accessibility.AccessibilityEvent $event;
    int label;

    public ShopeeListener$onAccessibilityEvent$3$1(android.view.accessibility.AccessibilityEvent p1, kotlin.coroutines.c p2)
    {
        this.$event = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.shopee.ShopeeListener$onAccessibilityEvent$3$1(this.$event, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.shopee.ShopeeListener$onAccessibilityEvent$3$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            IllegalStateException v1_1 = this.$event.getSource();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            com.yunke.rpa.business.scripts.shopee.f.c(v1_1);
            return kotlin.l.a;
        }
    }
}
