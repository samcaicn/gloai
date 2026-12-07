package com.yunke.home.ui.script;
final class ScriptComposeViewModel$updateScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $goodsId;
    final synthetic String $newContent;
    final synthetic long $scriptId;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$updateScript$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, long p2, String p4, long p5, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$goodsId = p2;
        this.$newContent = p4;
        this.$scriptId = p5;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$updateScript$1(this.this$0, this.$goodsId, this.$newContent, this.$scriptId, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$updateScript$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        com.yunke.home.model.ScriptItem v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p14);
            androidx.lifecycle.MutableLiveData v14_11 = kotlinx.coroutines.x0.b();
            com.yunke.home.model.ScriptItem v3_0 = new com.yunke.home.ui.script.ScriptComposeViewModel$updateScript$1$1(this.this$0, this.$scriptId, this.$newContent, 0);
            this.label = 1;
            if (kotlinx.coroutines.g.e(v14_11, v3_0, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                java.util.List v13_1 = new IllegalStateException;
                v13_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v13_1;
            } else {
                kotlin.e.b(p14);
            }
        }
        androidx.lifecycle.MutableLiveData v14_4 = this.this$0.v();
        if ((v14_4 != null) && (v14_4.getId() == this.$goodsId)) {
            com.yunke.home.model.ScriptItem v0_2 = this.$scriptId;
            androidx.lifecycle.MutableLiveData v14_8 = com.yunke.home.ui.script.ScriptComposeViewModel.b(this.this$0).iterator();
            int v2_2 = 0;
            while (v14_8.hasNext()) {
                if (((com.yunke.home.model.ScriptItem) v14_8.next()).getId() != v0_2) {
                    v2_2++;
                }
                if (v2_2 >= 0) {
                    com.yunke.home.ui.script.ScriptComposeViewModel.b(this.this$0).set(v2_2, com.yunke.home.model.ScriptItem.copy$default(((com.yunke.home.model.ScriptItem) com.yunke.home.ui.script.ScriptComposeViewModel.b(this.this$0).get(v2_2)), 0, 0, 0, this.$newContent, 7, 0));
                    com.yunke.home.ui.script.ScriptComposeViewModel.h(this.this$0).setValue(kotlin.collections.CollectionsKt___CollectionsKt.F0(com.yunke.home.ui.script.ScriptComposeViewModel.b(this.this$0)));
                }
            }
            v2_2 = -1;
        }
        return kotlin.l.a;
    }
}
