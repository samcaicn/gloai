package com.yunke.rpa.business.scripts.xhs;
final class XHSListener$onAccessibilityEvent$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.view.accessibility.AccessibilityEvent $event;
    int label;

    public XHSListener$onAccessibilityEvent$3(android.view.accessibility.AccessibilityEvent p1, kotlin.coroutines.c p2)
    {
        this.$event = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.xhs.XHSListener$onAccessibilityEvent$3(this.$event, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.xhs.XHSListener$onAccessibilityEvent$3) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p4);
            String v4_3 = this.$event.getSource();
            this.label = 1;
            if (com.yunke.rpa.business.scripts.xhs.f.j(v4_3) == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
                kotlin.l v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
            }
        }
        return kotlin.l.a;
    }
}
