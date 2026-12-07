package com.yunke.home.ui.remotescript;
final class CreateLiveScriptViewModel$generateScript$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic retrofit2.Call $call;
    int label;
    final synthetic com.yunke.home.ui.remotescript.CreateLiveScriptViewModel this$0;

    public CreateLiveScriptViewModel$generateScript$1$1(retrofit2.Call p1, com.yunke.home.ui.remotescript.CreateLiveScriptViewModel p2, kotlin.coroutines.c p3)
    {
        this.$call = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generateScript$1$1(this.$call, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generateScript$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generateScript$1$1$a v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p6);
            kotlinx.coroutines.flow.c v6_13 = this.$call.execute();
            if (v6_13.isSuccessful()) {
                kotlinx.coroutines.flow.c v6_2 = ((okhttp3.ResponseBody) v6_13.body());
                if (v6_2 != null) {
                    kotlinx.coroutines.flow.c v6_4 = kotlinx.coroutines.flow.e.f(com.yunke.home.data.ScriptStreamParser.a.b(v6_2), new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generateScript$1$1$1(this.this$0, 0));
                    com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generateScript$1$1$a v1_6 = new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generateScript$1$1$a(this.this$0);
                    this.label = 1;
                    if (v6_4.collect(v1_6, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.h(this.this$0).postValue("响应为空");
                    com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.j(this.this$0).postValue(d4.a.a(0));
                    return kotlin.l.a;
                }
            } else {
                String v0_3 = com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.h(this.this$0);
                kotlinx.coroutines.flow.c v6_8 = v6_13.code();
                com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$generateScript$1$1$a v1_8 = new StringBuilder();
                v1_8.append("请求失败：HTTP ");
                v1_8.append(v6_8);
                v0_3.postValue(v1_8.toString());
                com.yunke.home.ui.remotescript.CreateLiveScriptViewModel.j(this.this$0).postValue(d4.a.a(0));
                return kotlin.l.a;
            }
        } else {
            if (v1_2 != 1) {
                Object v5_8 = new IllegalStateException;
                v5_8("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_8;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}
