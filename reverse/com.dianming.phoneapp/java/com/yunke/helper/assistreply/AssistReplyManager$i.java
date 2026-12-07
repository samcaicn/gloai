package com.yunke.helper.assistreply;
final class AssistReplyManager$i extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic boolean c;
    final synthetic String d;
    final synthetic String e;

    AssistReplyManager$i(boolean p1, String p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.assistreply.AssistReplyManager$i v0_1 = new com.yunke.helper.assistreply.AssistReplyManager$i(this.c, this.d, this.e, p6);
        v0_1.b = p5;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$i) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        Object v13_26;
        StringBuilder v1_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v0_11 = this.a;
        com.yunke.helper.script.wechat.WechatChattingSendMessageScript v4_3 = 1;
        try {
            if (!v0_11) {
                kotlin.ResultKt.throwOnFailure(p13);
                Object v13_40 = ((kotlinx.coroutines.CoroutineScope) this.b);
                boolean v0_3 = com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a();
                this.b = v13_40;
                this.a = 1;
                p13 = v0_3.W(this);
                if (p13 != v1_0) {
                    v13_26 = kotlin.Result.constructor-impl(((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) p13));
                    if (kotlin.Result.isFailure-impl(v13_26)) {
                        v13_26 = 0;
                    }
                    boolean v0_15;
                    Object v13_28 = ((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) v13_26);
                    if (v13_28 == null) {
                        v0_15 = 0;
                    } else {
                        v0_15 = v13_28.i();
                    }
                    if (v0_15) {
                        Object v13_29 = com.yunke.helper.assistreply.AssistReplyManager.i();
                        if (v13_29 != null) {
                            boolean v0_16 = this.e;
                            try {
                                Object v13_30 = v13_29.getSystemService("clipboard");
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v13_30, "null cannot be cast to non-null type android.content.ClipboardManager");
                                ((android.content.ClipboardManager) v13_30).setPrimaryClip(android.content.ClipData.newPlainText("assist_reply", v0_16));
                                Object v13_33 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            } catch (boolean v0_18) {
                                v13_33 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_18));
                            }
                            Object v13_36 = kotlin.Result.exceptionOrNull-impl(v13_33);
                            if (v13_36 != null) {
                                boolean v0_21 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(v13_36.getClass()).getSimpleName();
                                Object v13_38 = v13_36.getMessage();
                                com.yunke.helper.script.wechat.WechatChattingSendMessageScript v4_8 = new StringBuilder();
                                v4_8.append("AssistReply [GESTURE] 复制失败: ");
                                v4_8.append(v0_21);
                                v4_8.append(": ");
                                v4_8.append(v13_38);
                                com.yunke.util.j.d(v4_8.toString());
                            }
                            Object v13_2;
                            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistReplyManager.k(), 0, 0, new com.yunke.helper.assistreply.AssistReplyManager$i$a(com.yunke.helper.assistreply.model.PanelForm.b, 0), 3, 0);
                            if (!this.c) {
                                v13_2 = "填入";
                            } else {
                                v13_2 = "发送";
                            }
                            boolean v0_0 = this.d;
                            com.yunke.helper.script.wechat.WechatChattingSendMessageScript v4_1 = this.e.length();
                            StringBuilder v6_1 = new StringBuilder();
                            v6_1.append("AssistReply [GESTURE] ");
                            v6_1.append(v13_2);
                            v6_1.append(" id=");
                            v6_1.append(v0_0);
                            v6_1.append(" len=");
                            v6_1.append(v4_1);
                            com.yunke.util.j.d(v6_1.toString());
                            Object v13_6 = this.e;
                            boolean v0_2 = this.c;
                            this.b = 0;
                            this.a = 2;
                            if (com.yunke.helper.script.wechat.WechatChattingSendMessageScript.a.a(v13_6, v0_2, this) != v1_0) {
                                Object v13_18 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            } else {
                                return v1_0;
                            }
                        } else {
                            com.yunke.util.j.d("AssistReply [GESTURE] failed: context 未 attach");
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        if (v13_28 == null) {
                            v4_3 = 0;
                        }
                        Object v13_11 = new StringBuilder();
                        v13_11.append("AssistReply [GESTURE] skipped: 非聊天页（probe=");
                        v13_11.append(v4_3);
                        v13_11.append("）");
                        com.yunke.util.j.d(v13_11.toString());
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return v1_0;
                }
            } else {
                if (v0_11 == 1) {
                    kotlin.ResultKt.throwOnFailure(p13);
                } else {
                    if (v0_11 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p13);
                    }
                }
            }
        } catch (boolean v0_13) {
            v13_26 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_13));
        } catch (boolean v0_7) {
            v13_18 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
        }
        Object v13_20 = kotlin.Result.exceptionOrNull-impl(v13_18);
        if (v13_20 != null) {
            boolean v0_10 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(v13_20.getClass()).getSimpleName();
            Object v13_21 = v13_20.getMessage();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("AssistReply [GESTURE] 脚本异常: ");
            v1_2.append(v0_10);
            v1_2.append(": ");
            v1_2.append(v13_21);
            com.yunke.util.j.d(v1_2.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
