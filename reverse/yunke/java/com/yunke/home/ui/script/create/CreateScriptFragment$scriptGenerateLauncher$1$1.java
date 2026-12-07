package com.yunke.home.ui.script.create;
final class CreateScriptFragment$scriptGenerateLauncher$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $content;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.script.create.CreateScriptFragment this$0;

    public CreateScriptFragment$scriptGenerateLauncher$1$1(com.yunke.home.ui.script.create.CreateScriptFragment p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$content = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.script.create.CreateScriptFragment$scriptGenerateLauncher$1$1(this.this$0, this.$content, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.create.CreateScriptFragment$scriptGenerateLauncher$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        androidx.fragment.app.FragmentActivity v0_3;
        androidx.fragment.app.FragmentActivity v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p10);
            if (com.yunke.home.ui.script.create.CreateScriptFragment.L(this.this$0)) {
                androidx.fragment.app.FragmentActivity v10_3 = this.this$0.requireActivity();
                androidx.fragment.app.FragmentActivity v0_2 = new android.content.Intent();
                v0_2.putExtra("script_content", this.$content);
                v0_2.putExtra("goods_id", -1);
                v10_3.setResult(-1, v0_2);
            } else {
                androidx.fragment.app.FragmentActivity v10_5 = com.yunke.home.ui.script.create.CreateScriptFragment.M(this.this$0);
                if (v10_5 != null) {
                    Object v1_2 = kotlinx.coroutines.x0.b();
                    com.yunke.home.ui.script.create.CreateScriptFragment$scriptGenerateLauncher$1$1$1 v6_1 = new com.yunke.home.ui.script.create.CreateScriptFragment$scriptGenerateLauncher$1$1$1(v10_5, this.$content, 0);
                    this.L$0 = v10_5;
                    this.label = 1;
                    if (kotlinx.coroutines.g.e(v1_2, v6_1, this) != v0_0) {
                        v0_3 = v10_5;
                        androidx.fragment.app.FragmentActivity v10_8 = this.this$0.requireActivity();
                        Object v1_5 = new android.content.Intent();
                        v1_5.putExtra("script_content", this.$content);
                        v1_5.putExtra("goods_id", v0_3.getId());
                        v10_8.setResult(-1, v1_5);
                    } else {
                        return v0_0;
                    }
                } else {
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v9_2 = new IllegalStateException;
                v9_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_2;
            } else {
                v0_3 = ((com.yunke.home.model.response.GoodsBean) this.L$0);
                kotlin.e.b(p10);
            }
        }
        this.this$0.requireActivity().finish();
        return kotlin.l.a;
    }
}
