package com.yunke.helper.assistreply;
final class AssistReplyManager$x extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;

    AssistReplyManager$x(String p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.assistreply.AssistReplyManager$x(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$x) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p11);
            com.yunke.helper.assistreply.session.AssistSession v2 = com.yunke.helper.assistreply.AssistReplyManager.l();
            if (v2 != null) {
                String v0_1 = this.b;
                kotlin.Unit v11_17 = ((Iterable) com.yunke.helper.assistreply.AssistReplyManager.a.Z().f().getValue()).iterator();
                while (v11_17.hasNext()) {
                    com.yunke.helper.assistreply.AssistReplyManager v1_2 = v11_17.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.assistreply.timeline.Suggestion) v1_2).t(), v0_1)) {
                    }
                    com.yunke.helper.assistreply.AssistReplyManager v1_3 = ((com.yunke.helper.assistreply.timeline.Suggestion) v1_2);
                    if (v1_3 != null) {
                        if (v1_3.x() != com.yunke.helper.assistreply.timeline.SuggestionStatus.b) {
                            kotlin.Unit v11_21;
                            if (v1_3.x() != com.yunke.helper.assistreply.timeline.SuggestionStatus.d) {
                                v11_21 = "regenerate";
                            } else {
                                v11_21 = "retry";
                            }
                            String v0_6 = v1_3.o().size();
                            com.yunke.helper.assistreply.context.AiContext v3_5 = new StringBuilder();
                            v3_5.append("AssistReply [GEN] refresh(");
                            v3_5.append(v11_21);
                            v3_5.append(") basis=");
                            v3_5.append(v0_6);
                            v3_5.append("条 原卡覆盖");
                            com.yunke.util.j.d(v3_5.toString());
                            com.yunke.helper.assistreply.aggregate.GenerationTrigger v4_2 = new com.yunke.helper.assistreply.aggregate.GenerationTrigger(com.yunke.helper.assistreply.aggregate.TriggerSource.d, v1_3.o(), v1_3.n(), v1_3.s());
                            String v0_8 = v2.k();
                            com.yunke.helper.assistreply.context.AiContext v3_7 = com.yunke.helper.assistreply.AssistReplyManager.g();
                            if (v3_7 != null) {
                                com.yunke.helper.assistreply.context.AiContext v3_8 = v3_7.e();
                                if (v3_8 != null) {
                                    com.yunke.helper.assistreply.context.AiContext v3_9 = com.yunke.helper.assistreply.context.ContextBuilder.a.a(v0_8, v3_8, v4_2);
                                    if (v3_9 != null) {
                                        if (com.yunke.helper.assistreply.AssistReplyManager.j()) {
                                            kotlin.Unit v11_30 = v1_3.o().size();
                                            String v0_10 = kotlin.text.StringsKt.take(v1_3.t(), 8);
                                            String v5_4 = new StringBuilder();
                                            v5_4.append("AssistReply [CTX] refresh basis=");
                                            v5_4.append(v11_30);
                                            v5_4.append("条（原卡 ");
                                            v5_4.append(v0_10);
                                            v5_4.append(" 覆盖）");
                                            com.yunke.util.j.d(v5_4.toString());
                                        }
                                        kotlin.Unit v11_5 = v1_3;
                                        com.yunke.helper.assistreply.AssistReplyManager.K0(com.yunke.helper.assistreply.AssistReplyManager.a, v2, v3_9, v4_2, v11_5.t(), v11_5.q(), 0, 32, 0);
                                        return kotlin.Unit.INSTANCE;
                                    } else {
                                        com.yunke.util.j.d("AssistReply [GEN] refresh 空上下文守卫，忽略");
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                            }
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
                v1_2 = 0;
            } else {
                return kotlin.Unit.INSTANCE;
            }
        }
    }
}
