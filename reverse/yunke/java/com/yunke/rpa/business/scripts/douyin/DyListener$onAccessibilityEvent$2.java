package com.yunke.rpa.business.scripts.douyin;
final class DyListener$onAccessibilityEvent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.view.accessibility.AccessibilityEvent $event;
    int label;

    public DyListener$onAccessibilityEvent$2(android.view.accessibility.AccessibilityEvent p1, kotlin.coroutines.c p2)
    {
        this.$event = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.douyin.DyListener$onAccessibilityEvent$2(this.$event, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DyListener$onAccessibilityEvent$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            kotlin.l v1_1 = this.$event.getSource();
            if (v1_1 != null) {
                com.yunke.rpa.business.scripts.douyin.m.d(v1_1);
                return kotlin.l.a;
            } else {
                return kotlin.l.a;
            }
        }
    }
}
