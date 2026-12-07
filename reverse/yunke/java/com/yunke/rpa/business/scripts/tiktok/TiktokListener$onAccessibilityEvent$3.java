package com.yunke.rpa.business.scripts.tiktok;
final class TiktokListener$onAccessibilityEvent$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.view.accessibility.AccessibilityEvent $event;
    int label;

    public TiktokListener$onAccessibilityEvent$3(android.view.accessibility.AccessibilityEvent p1, kotlin.coroutines.c p2)
    {
        this.$event = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.tiktok.TiktokListener$onAccessibilityEvent$3(this.$event, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.tiktok.TiktokListener$onAccessibilityEvent$3) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            java.util.ArrayList v4_7 = new IllegalStateException;
            v4_7("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_7;
        } else {
            kotlin.e.b(p5);
            java.util.ArrayList v4_1 = this.$event.getSource();
            if (v4_1 != null) {
                timber.log.Timber$a v5_2 = new com.yunke.rpa.model.UiObject(v4_1, 0, 2, 0);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_2, "uiObject");
                try {
                    if ((!com.yunke.rpa.business.scripts.tiktok.b.c) && ((com.yunke.rpa.business.scripts.tiktok.b.b) && (v5_2.getChildCount() > 0))) {
                        java.util.ArrayList v4_6 = new java.util.ArrayList;
                        v4_6();
                        int v0_3 = (v5_2.getChildCount() - 1);
                        while ((-1 < v0_3) && (v4_6.size() < 10)) {
                            com.yunke.rpa.model.TikTokBarrageInfo v1_3 = v5_2.child(v0_3);
                            if (v1_3 != null) {
                                com.yunke.rpa.model.TikTokBarrageInfo v1_4 = com.yunke.rpa.business.scripts.tiktok.b.a(v1_3);
                                if (((!kotlin.jvm.internal.Intrinsics.areEqual(v1_4.getName(), "Go")) && (!android.text.TextUtils.isEmpty(v1_4.getName()))) || (!android.text.TextUtils.isEmpty(v1_4.getMsg()))) {
                                    v4_6.add(v1_4);
                                }
                            } else {
                            }
                            v0_3--;
                        }
                        com.yunke.rpa.business.scripts.tiktok.b.e(v4_6);
                    }
                } catch (java.util.ArrayList v4_8) {
                    timber.log.Timber.a.s(v4_8);
                }
            }
            return kotlin.l.a;
        }
    }
}
