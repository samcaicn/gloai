package com.yunke.home.ui.remotescript;
final class LiveScriptListViewModel$loadScriptList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomId;
    int label;
    final synthetic com.yunke.home.ui.remotescript.LiveScriptListViewModel this$0;

    public LiveScriptListViewModel$loadScriptList$1(com.yunke.home.ui.remotescript.LiveScriptListViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$roomId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.remotescript.LiveScriptListViewModel$loadScriptList$1(this.this$0, this.$roomId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.LiveScriptListViewModel$loadScriptList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        p.a v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p7);
                androidx.lifecycle.MutableLiveData v7_6 = kotlinx.coroutines.x0.b();
                p.a v1_0 = new com.yunke.home.ui.remotescript.LiveScriptListViewModel$loadScriptList$1$list$1(this.this$0, this.$roomId, 0);
                this.label = 1;
                p7 = kotlinx.coroutines.g.e(v7_6, v1_0, this);
                if (p7 != v0_0) {
                    if (((java.util.List) p7) != null) {
                        if (!((java.util.List) p7).isEmpty()) {
                            com.yunke.home.ui.remotescript.LiveScriptListViewModel.c(this.this$0).setValue(new p.a(((java.util.List) p7)));
                        } else {
                        }
                    }
                    com.yunke.home.ui.remotescript.LiveScriptListViewModel.c(this.this$0).setValue(new p.c());
                    return kotlin.l.a;
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v7_3) {
            com.yunke.home.ui.remotescript.LiveScriptListViewModel.c(this.this$0).setValue(new p.b(v7_3));
        }
        return kotlin.l.a;
    }
}
