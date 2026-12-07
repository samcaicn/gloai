package com.yunke.home.ui.remotescript.detail;
final class LiveScriptDetailViewModel$deleteScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomId;
    final synthetic int $scriptId;
    int label;
    final synthetic com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel this$0;

    public LiveScriptDetailViewModel$deleteScript$1(com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel p1, String p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$roomId = p2;
        this.$scriptId = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel$deleteScript$1(this.this$0, this.$roomId, this.$scriptId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel$deleteScript$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        Boolean v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p8);
                androidx.lifecycle.MutableLiveData v8_6 = kotlinx.coroutines.x0.b();
                Boolean v1_0 = new com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel$deleteScript$1$1(this.this$0, this.$roomId, this.$scriptId, 0);
                this.label = 1;
                if (kotlinx.coroutines.g.e(v8_6, v1_0, this) != v0_0) {
                    com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel.b(this.this$0).setValue(new p.a(d4.a.a(1)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v7_1 = new IllegalStateException;
                    v7_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_1;
                } else {
                    kotlin.e.b(p8);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v8_3) {
            com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel.b(this.this$0).setValue(new p.b(v8_3));
        }
        return kotlin.l.a;
    }
}
