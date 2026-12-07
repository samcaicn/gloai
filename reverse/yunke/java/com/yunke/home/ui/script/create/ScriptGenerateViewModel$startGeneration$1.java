package com.yunke.home.ui.script.create;
final class ScriptGenerateViewModel$startGeneration$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $model;
    final synthetic String $prompt;
    int label;
    final synthetic com.yunke.home.ui.script.create.ScriptGenerateViewModel this$0;

    public ScriptGenerateViewModel$startGeneration$1(String p1, com.yunke.home.ui.script.create.ScriptGenerateViewModel p2, String p3, kotlin.coroutines.c p4)
    {
        this.$prompt = p1;
        this.this$0 = p2;
        this.$model = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.script.create.ScriptGenerateViewModel$startGeneration$1(this.$prompt, this.this$0, this.$model, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.create.ScriptGenerateViewModel$startGeneration$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.yunke.home.model.response.BusinessChatChoice v11;
        Throwable v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p13);
            try {
                java.util.List v9 = kotlin.collections.n.e(new com.yunke.home.model.request.BusinessChatMessage(this.$prompt, "user"));
                com.yunke.home.data.NewAiRepository v6 = com.yunke.home.ui.script.create.ScriptGenerateViewModel.a(this.this$0);
                String v7 = this.$model;
                this.label = 1;
                v11 = this;
            } catch (Throwable v0_2) {
                v11 = this;
                Boolean v13_5 = v0_2;
                Object[] v1_1 = new Object[0];
                timber.log.Timber.a.t(v13_5, "script generate failed", v1_1);
                kotlin.l v12_9 = com.yunke.home.ui.script.create.ScriptGenerateViewModel.b(v11.this$0);
                Boolean v13_9 = v13_5.getMessage();
                if (v13_9 == null) {
                    v13_9 = "生成失败";
                }
                v12_9.setValue(v13_9);
            } catch (Throwable v0_1) {
                v11 = this;
                Boolean v13_4 = v0_1;
                com.yunke.home.ui.script.create.ScriptGenerateViewModel.d(v11.this$0).setValue(d4.a.a(0));
                com.yunke.home.ui.script.create.ScriptGenerateViewModel.e(v11.this$0, 0);
                throw v13_4;
            }
            p13 = v6.c(v7, 0, v9, 0, this);
            if (p13 != v0_0) {
                kotlin.l v12_6;
                kotlin.l v12_4 = ((com.yunke.home.model.response.BusinessChatChoice) kotlin.collections.CollectionsKt___CollectionsKt.d0(((com.yunke.home.model.response.BusinessChatResponse) p13).getChoices()));
                if (v12_4 == null) {
                    v12_6 = "";
                } else {
                    kotlin.l v12_5 = v12_4.getMessage();
                    if (v12_5 == null) {
                    } else {
                        v12_6 = v12_5.getContent();
                        if (v12_6 == null) {
                        }
                    }
                }
                com.yunke.home.ui.script.create.ScriptGenerateViewModel.c(v11.this$0).setValue(v12_6);
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v12_1 = new IllegalStateException;
                v12_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v12_1;
            } else {
                try {
                    kotlin.e.b(p13);
                    v11 = this;
                } catch (Throwable v0_4) {
                    v13_5 = v0_4;
                    v11 = this;
                } catch (Throwable v0_3) {
                    v13_4 = v0_3;
                    v11 = this;
                }
            }
        }
        com.yunke.home.ui.script.create.ScriptGenerateViewModel.d(v11.this$0).setValue(d4.a.a(0));
        com.yunke.home.ui.script.create.ScriptGenerateViewModel.e(v11.this$0, 0);
        return kotlin.l.a;
    }
}
