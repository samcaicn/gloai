package com.yunke.home.ui.script;
final class RoomScriptListViewModel$loadPage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $page;
    int label;
    final synthetic com.yunke.home.ui.script.RoomScriptListViewModel this$0;

    public RoomScriptListViewModel$loadPage$1(int p1, com.yunke.home.ui.script.RoomScriptListViewModel p2, kotlin.coroutines.c p3)
    {
        this.$page = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.script.RoomScriptListViewModel$loadPage$1(this.$page, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.RoomScriptListViewModel$loadPage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        p.a v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.List v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p7);
                androidx.lifecycle.MutableLiveData v7_1 = ((this.$page - 1) * this.this$0.j());
                java.util.List v1_1 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.script.RoomScriptListViewModel$loadPage$1$list$1 v3_1 = new com.yunke.home.ui.script.RoomScriptListViewModel$loadPage$1$list$1(this.this$0, v7_1, 0);
                this.label = 1;
                p7 = kotlinx.coroutines.g.e(v1_1, v3_1, this);
                if (p7 != v0_0) {
                    if (this.$page == 1) {
                        com.yunke.home.ui.script.RoomScriptListViewModel.a(this.this$0).clear();
                    }
                    com.yunke.home.ui.script.RoomScriptListViewModel.a(this.this$0).addAll(((java.util.List) p7));
                    com.yunke.home.ui.script.RoomScriptListViewModel.d(this.this$0).setValue(new p.a(kotlin.collections.CollectionsKt___CollectionsKt.F0(com.yunke.home.ui.script.RoomScriptListViewModel.a(this.this$0))));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v7_4) {
            timber.log.Timber.a.s(v7_4);
            com.yunke.home.ui.script.RoomScriptListViewModel.d(this.this$0).setValue(new p.b(v7_4));
        }
        return kotlin.l.a;
    }
}
