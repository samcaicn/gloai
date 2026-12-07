package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$onFoundUnknownPage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.view.accessibility.AccessibilityEvent $event;
    int label;
    final synthetic com.yunke.rpa.business.scripts.douyin.b this$0;

    public DYErrorHandler$onFoundUnknownPage$1(android.view.accessibility.AccessibilityEvent p1, com.yunke.rpa.business.scripts.douyin.b p2, kotlin.coroutines.c p3)
    {
        this.$event = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundUnknownPage$1(this.$event, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundUnknownPage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Throwable v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p9);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(1000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v8_1 = new IllegalStateException;
                v8_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_1;
            } else {
                kotlin.e.b(p9);
            }
        }
        int v9_2 = this.$event;
        kotlin.l v8_2 = this.this$0;
        try {
            int v9_4;
            Throwable v0_2 = v9_2.getText().toString();
            int v9_3 = v9_2.getClassName();
        } catch (Throwable v0_3) {
            timber.log.Timber.a.s(v0_3);
            return kotlin.l.a;
        }
        if (v9_3 == 0) {
            v9_4 = 0;
        } else {
            v9_4 = v9_3.toString();
        }
        v8_2.getClass();
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$uploadUnknownPage$1(v0_2, v9_4, 0), 3, 0);
        return kotlin.l.a;
    }
}
