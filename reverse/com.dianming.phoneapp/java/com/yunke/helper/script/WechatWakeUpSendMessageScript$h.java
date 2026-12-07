package com.yunke.helper.script;
final class WechatWakeUpSendMessageScript$h extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic boolean b;
    final synthetic java.util.List c;
    final synthetic com.yunke.common.net.entity.TaskEntity d;

    WechatWakeUpSendMessageScript$h(boolean p1, java.util.List p2, com.yunke.common.net.entity.TaskEntity p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.script.WechatWakeUpSendMessageScript$h(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.WechatWakeUpSendMessageScript$h) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        com.yunke.helper.script.WechatWakeUpSendMessageScript$h v6;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.a) {
            case 0:
                kotlin.ResultKt.throwOnFailure(p10);
                if (this.b) {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--WechatWakeUpSendMessageScript--444");
                    this.a = 3;
                    v6 = this;
                    p10 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, this, 2, 0);
                    if (p10 != v0_0) {
                        if (((Boolean) p10).booleanValue()) {
                            Object v10_38 = com.yunke.helper.script.Script.a;
                            if (v10_38.v()) {
                                com.yunke.util.j.c(v10_38.n(), "--WechatWakeUpSendMessageScript--555");
                                v6.a = 5;
                                p10 = com.yunke.helper.script.util.WechatScriptUtil.a.L(this);
                                if (p10 != v0_0) {
                                    com.yunke.helper.script.WechatWakeUpSendMessageScript v1_19 = com.yunke.helper.script.Script.a;
                                    com.yunke.common.net.entity.TaskEntity v3_11 = v1_19.n();
                                    int v4_11 = ((kotlin.Pair) p10).getFirst();
                                    int v5_6 = ((kotlin.Pair) p10).getSecond();
                                    Object v7_3 = new StringBuilder();
                                    v7_3.append("当前登录信息:  ");
                                    v7_3.append(v4_11);
                                    v7_3.append("---");
                                    v7_3.append(v5_6);
                                    com.yunke.util.j.c(v3_11, v7_3.toString());
                                    if (((CharSequence) ((kotlin.Pair) p10).getFirst()).length() != 0) {
                                        if (v1_19.v()) {
                                            com.yunke.helper.script.WechatWakeUpSendMessageScript v1_1 = v6.c;
                                            com.yunke.common.net.entity.TaskEntity v3_4 = new java.util.ArrayList();
                                            com.yunke.helper.script.WechatWakeUpSendMessageScript v1_2 = v1_1.iterator();
                                            while (v1_2.hasNext()) {
                                                int v4_9 = v1_2.next();
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.WakeupInfoEntity) v4_9).getUserWxAlias(), ((kotlin.Pair) p10).getFirst())) {
                                                    v3_4.add(v4_9);
                                                }
                                            }
                                            if (!v3_4.isEmpty()) {
                                                Object v10_1;
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----当前匹配正常，准备去执行---");
                                                com.yunke.helper.script.WechatWakeUpSendMessageScript v1_6 = com.yunke.helper.script.WechatWakeUpSendMessageScript.a;
                                                if (!android.text.TextUtils.isEmpty(((CharSequence) ((kotlin.Pair) p10).getSecond()))) {
                                                    v10_1 = ((kotlin.Pair) p10).getSecond();
                                                } else {
                                                    v10_1 = ((kotlin.Pair) p10).getFirst();
                                                }
                                                com.yunke.helper.script.WechatWakeUpSendMessageScript.c(((String) v10_1));
                                                if (!v6.d.isAiMaterial()) {
                                                    Object v10_7 = ((com.yunke.common.net.entity.WakeupInfoEntity) v3_4.get(0)).getUserWxAlias();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_7, "filteredWakeupInfo[0].userWxAlias");
                                                    com.yunke.common.net.entity.TaskEntity v3_5 = v6.d;
                                                    v6.a = 10;
                                                    if (v1_6.f(v10_7, v3_5, this) != v0_0) {
                                                        return "";
                                                    } else {
                                                    }
                                                } else {
                                                    Object v10_11 = ((com.yunke.common.net.entity.WakeupInfoEntity) v3_4.get(0)).getUserWxAlias();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_11, "filteredWakeupInfo[0].userWxAlias");
                                                    com.yunke.common.net.entity.TaskEntity v3_6 = v6.d;
                                                    v6.a = 8;
                                                    p10 = v1_6.e(v10_11, v3_6, this);
                                                    if (p10 != v0_0) {
                                                        if (((String) p10) == null) {
                                                            return "";
                                                        } else {
                                                            com.yunke.helper.script.WechatWakeUpSendMessageScript v1_7 = v6.b;
                                                            v6.a = 9;
                                                            Object v10_13 = com.yunke.helper.script.WechatWakeUpSendMessageScript.a.g(((String) p10), v1_7, this);
                                                            if (v10_13 != v0_0) {
                                                                return v10_13;
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                                Object v10_14;
                                                if (((CharSequence) ((kotlin.Pair) p10).getSecond()).length() != 0) {
                                                    v10_14 = ((kotlin.Pair) p10).getSecond();
                                                } else {
                                                    v10_14 = ((kotlin.Pair) p10).getFirst();
                                                }
                                                Object v10_15 = ((String) v10_14);
                                                boolean v2_5 = new StringBuilder();
                                                v2_5.append("*");
                                                v2_5.append(v10_15);
                                                v2_5.append("*内暂无可被唤醒客户，请根据任务详情中的提示，选择对应微信执行任务");
                                                Object v10_17 = v2_5.toString();
                                                boolean v2_6 = v6.b;
                                                v6.a = 7;
                                                Object v10_18 = com.yunke.helper.script.WechatWakeUpSendMessageScript.a.g(v10_17, v2_6, this);
                                                if (v10_18 != v0_0) {
                                                    return v10_18;
                                                } else {
                                                }
                                            }
                                        } else {
                                            return "";
                                        }
                                    } else {
                                        com.yunke.helper.script.WechatWakeUpSendMessageScript v1_10 = v6.b;
                                        v6.a = 6;
                                        Object v10_20 = com.yunke.helper.script.WechatWakeUpSendMessageScript.a.g("获取登录信息失败", v1_10, this);
                                        if (v10_20 != v0_0) {
                                            return v10_20;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                return "";
                            }
                        } else {
                            com.yunke.helper.script.WechatWakeUpSendMessageScript v1_13 = v6.b;
                            v6.a = 4;
                            Object v10_32 = com.yunke.helper.script.WechatWakeUpSendMessageScript.a.g("未能返回微信首页", v1_13, this);
                            if (v10_32 != v0_0) {
                                return v10_32;
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--WechatWakeUpSendMessageScript--222");
                    this.a = 1;
                    p10 = com.yunke.helper.script.WechatWakeUpSendMessageScript.a.d(this);
                    if (p10 != v0_0) {
                        if (((Boolean) p10).booleanValue()) {
                            v6 = this;
                        } else {
                            com.yunke.helper.script.WechatWakeUpSendMessageScript v1_11 = this.b;
                            this.a = 2;
                            Object v10_22 = com.yunke.helper.script.WechatWakeUpSendMessageScript.a.g("未能进入微信首页", v1_11, this);
                            if (v10_22 != v0_0) {
                                return v10_22;
                            } else {
                            }
                        }
                    } else {
                    }
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(p10);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(p10);
                return p10;
            case 3:
                kotlin.ResultKt.throwOnFailure(p10);
                v6 = this;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(p10);
                return p10;
            case 5:
                kotlin.ResultKt.throwOnFailure(p10);
                v6 = this;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(p10);
                return p10;
            case 7:
                kotlin.ResultKt.throwOnFailure(p10);
                return p10;
            case 8:
                kotlin.ResultKt.throwOnFailure(p10);
                v6 = this;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(p10);
                return p10;
            case 10:
                kotlin.ResultKt.throwOnFailure(p10);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_0;
    }
}
