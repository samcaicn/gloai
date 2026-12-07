package com.yunke.home.ui.script;
final class ScriptComposeViewModel$loadMoreScripts$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.GoodsBean $goods;
    int label;
    final synthetic com.yunke.home.ui.script.ScriptComposeViewModel this$0;

    public ScriptComposeViewModel$loadMoreScripts$1(com.yunke.home.ui.script.ScriptComposeViewModel p1, com.yunke.home.model.response.GoodsBean p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$goods = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.script.ScriptComposeViewModel$loadMoreScripts$1(this.this$0, this.$goods, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel$loadMoreScripts$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        int v2 = 1;
        if (v1_1 == 0) {
            kotlin.e.b(p14);
            com.yunke.home.ui.script.ScriptComposeViewModel.j(this.this$0).setValue(d4.a.a(1));
            int v7 = com.yunke.home.ui.script.ScriptComposeViewModel.b(this.this$0).size();
            com.yunke.api.home.model.ScriptEntity v4_0 = com.yunke.home.ui.script.ScriptComposeViewModel.f(this.this$0);
            Boolean v14_4 = kotlinx.coroutines.x0.b();
            int v3_1 = new com.yunke.home.ui.script.ScriptComposeViewModel$loadMoreScripts$1$1(v4_0, this.this$0, this.$goods, v7, 0);
            this.label = 1;
            p14 = kotlinx.coroutines.g.e(v14_4, v3_1, this);
            if (p14 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v13_1 = new IllegalStateException;
                v13_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v13_1;
            } else {
                kotlin.e.b(p14);
            }
        }
        androidx.lifecycle.MutableLiveData v0_2 = ((java.util.List) ((kotlin.Pair) p14).component1());
        Boolean v14_9 = ((Number) ((kotlin.Pair) p14).component2()).intValue();
        int v1_3 = com.yunke.home.ui.script.ScriptComposeViewModel.b(this.this$0);
        int v3_3 = new java.util.ArrayList(kotlin.collections.p.t(v0_2, 10));
        androidx.lifecycle.MutableLiveData v0_3 = v0_2.iterator();
        while (v0_3.hasNext()) {
            com.yunke.api.home.model.ScriptEntity v4_5 = ((com.yunke.api.home.model.ScriptEntity) v0_3.next());
            v3_3.add(new com.yunke.home.model.ScriptItem(v4_5.getId(), v4_5.getGoodsId(), v4_5.getRoomScriptId(), v4_5.getContent()));
        }
        v1_3.addAll(v3_3);
        com.yunke.home.ui.script.ScriptComposeViewModel.h(this.this$0).setValue(kotlin.collections.CollectionsKt___CollectionsKt.F0(com.yunke.home.ui.script.ScriptComposeViewModel.b(this.this$0)));
        androidx.lifecycle.MutableLiveData v0_7 = com.yunke.home.ui.script.ScriptComposeViewModel.i(this.this$0);
        if (com.yunke.home.ui.script.ScriptComposeViewModel.b(this.this$0).size() >= v14_9) {
            v2 = 0;
        }
        v0_7.setValue(d4.a.a(v2));
        com.yunke.home.ui.script.ScriptComposeViewModel.j(this.this$0).setValue(d4.a.a(0));
        return kotlin.l.a;
    }
}
