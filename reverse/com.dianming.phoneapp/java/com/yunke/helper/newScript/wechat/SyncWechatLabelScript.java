package com.yunke.helper.newScript.wechat;
public final class SyncWechatLabelScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int j = 8;
    private final com.yunke.common.net.entity.TaskEntity e;
    private final String f;
    private final String g;
    private final String h;
    private com.yunke.common.net.entity.SyncLableEntity i;

    static SyncWechatLabelScript()
    {
        return;
    }

    public SyncWechatLabelScript(com.yunke.common.net.entity.TaskEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskEntity");
        this.e = p3;
        this.f = "标签同步任务";
        String v0_1 = com.yunke.login.l0.C().userId;
        String v1 = "";
        if (v0_1 == null) {
            v0_1 = "";
        }
        this.g = v0_1;
        String v3_1 = p3.getTaskKey();
        if (v3_1 != null) {
            v1 = v3_1;
        }
        this.h = v1;
        return;
    }

    public static final synthetic Object O(com.yunke.helper.newScript.wechat.SyncWechatLabelScript p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.W(p1, p2);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.SyncWechatLabelScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.X(p1);
    }

    public static final synthetic com.yunke.common.net.entity.SyncLableEntity Q(com.yunke.helper.newScript.wechat.SyncWechatLabelScript p0)
    {
        return p0.i;
    }

    public static final synthetic Object R(com.yunke.helper.newScript.wechat.SyncWechatLabelScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Y(p1);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.wechat.SyncWechatLabelScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Z(p1);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.wechat.SyncWechatLabelScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.a0(p1);
    }

    public static final synthetic void U(com.yunke.helper.newScript.wechat.SyncWechatLabelScript p0, String p1)
    {
        p0.x(p1);
        return;
    }

    public static final synthetic Object V(com.yunke.helper.newScript.wechat.SyncWechatLabelScript p0, com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.b0(p1, p2);
    }

    private final Object W(java.util.List p8, kotlin.coroutines.Continuation p9)
    {
        String v0_4;
        if (!(p9 instanceof com.yunke.helper.newScript.wechat.SyncWechatLabelScript$a)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$a(this, p9);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$a) p9);
            com.yunke.rpa.uni.UiObject v1_3 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$a) p9).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$a) p9).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncWechatLabelScript$a v4 = v0_4;
        Object v8_5;
        int v9_4 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v9_4);
                int v9_6 = new StringBuilder();
                v9_6.append("准备设置标签： ");
                v9_6.append(p8);
                this.x(v9_6.toString());
                v4.a = this;
                v4.d = 1;
                v9_4 = com.yunke.helper.script.util.WechatScriptUtil.a.d(p8, v4);
                if (v9_4 != v0_2) {
                    v8_5 = this;
                    if (((String) v9_4) == null) {
                        v8_5.x("标签设置成功，准备保存");
                        v4.a = 0;
                        v4.d = 3;
                        if (com.yunke.helper.script.util.WechatScriptUtil.a.A0(v4) != v0_2) {
                            Object v8_11 = com.yunke.rpa.api.By.a.q("Button").n0("完成").C(1);
                            v4.d = 4;
                            v9_4 = v8_11.l0(2000, v4);
                            if (v9_4 != v0_2) {
                                com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.rpa.uni.UiObject) v9_4);
                                if (v1_7 == null) {
                                    v4.d = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                                    } else {
                                        return v0_2;
                                    }
                                } else {
                                    v4.d = 5;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 3, 0) != v0_2) {
                                    } else {
                                        return v0_2;
                                    }
                                }
                            } else {
                                return v0_2;
                            }
                        } else {
                            return v0_2;
                        }
                    } else {
                        v8_5.x("----标签新增失败---");
                        v4.a = 0;
                        v4.d = 2;
                        if (com.yunke.helper.script.util.WechatScriptUtil.a.z(v4) != v0_2) {
                        } else {
                            return v0_2;
                        }
                    }
                } else {
                    return v0_2;
                }
            case 1:
                v8_5 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_4);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v9_4);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v9_4);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v9_4);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v9_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v9_4);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.WechatNodes.a.c(), "设置好友标签失败");
    }

    private final Object X(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.newScript.wechat.SyncWechatLabelScript$b)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$b(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$b) p8);
            com.yunke.helper.script.util.WechatScriptUtil v1_3 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$b) p8).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$b) p8).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncWechatLabelScript$b v4 = v0_3;
        com.yunke.helper.newScript.core.StepResult$Success v8_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WechatScriptUtil v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v4.c = 1;
            if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v4, 2, 0) == v0_1) {
                return v0_1;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object Y(kotlin.coroutines.Continuation p5)
    {
        String v0_4;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.SyncWechatLabelScript$j)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$j(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$j) p5);
            StringBuilder v1_3 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$j) p5).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$j) p5).d = (v1_3 - -2147483648);
            }
        }
        String v0_2;
        com.yunke.helper.newScript.core.StepResult$Failed v5_1 = v0_4.b;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_4.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_4.a = this;
            v0_4.d = 1;
            v5_1 = com.yunke.helper.script.util.WechatScriptUtil.a.L(v0_4);
            if (v5_1 != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_2 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Failed v5_7 = ((String) ((kotlin.Pair) v5_1).getFirst());
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("当前登录信息: wxId=");
        v1_4.append(v5_7);
        v0_2.x(v1_4.toString());
        if (v5_7.length() != 0) {
            StringBuilder v1_8 = v0_2.e.getSalesCustomerInfo();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "taskEntity.salesCustomerInfo");
            StringBuilder v1_9 = v1_8.iterator();
            while (v1_9.hasNext()) {
                String v2_5 = v1_9.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.SyncLableEntity) v2_5).wxid, v5_7)) {
                }
                String v2_6 = ((com.yunke.common.net.entity.SyncLableEntity) v2_5);
                if (v2_6 == null) {
                    com.yunke.helper.newScript.core.StepResult$Failed v5_10 = com.blankj.utilcode.util.k0.v(v0_2.e.getSalesCustomerInfo());
                    StringBuilder v1_11 = new StringBuilder();
                    v1_11.append("没有找到当前登录的数据: ");
                    v1_11.append(v5_10);
                    v0_2.x(v1_11.toString());
                    return new com.yunke.helper.newScript.core.StepResult$Failed("没有当前微信号下同步数据");
                } else {
                    v0_2.i = v2_6;
                    v0_2.x("查找成功，准备执行下一步");
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                }
            }
            v2_5 = 0;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("获取登录信息失败");
        }
    }

    private final Object Z(kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.newScript.core.StepResult$FailedSkip v0_2;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.SyncWechatLabelScript$k)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$k(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$k) p11);
            String v1_2 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$k) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$k) p11).d = (v1_2 - -2147483648);
            }
        }
        boolean v2_1;
        Object v11_1 = v0_2.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_2.d;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v0_2.d = 1;
            v11_1 = com.yunke.helper.script.util.WechatScriptUtil.a.Q(v0_2);
            if (v11_1 != v1_1) {
                v2_1 = ((Boolean) v11_1).booleanValue();
                v0_2.a = v2_1;
                v0_2.d = 2;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                    if (v2_1) {
                        v0_2.d = 3;
                        v11_1 = com.yunke.helper.script.util.WechatScriptUtil.a.t(v0_2);
                        if (v11_1 != v1_1) {
                            Object v11_8 = ((String) v11_1);
                            if (v11_8 == null) {
                                v0_2.d = 4;
                                v11_1 = com.yunke.helper.script.util.WechatScriptUtil.a.C0(v0_2);
                                if (v11_1 != v1_1) {
                                    Object v11_10 = ((String) v11_1);
                                    if (v11_10 == null) {
                                        v0_2.d = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                                            return v1_1;
                                        }
                                    } else {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(v11_10);
                                        return new com.yunke.helper.newScript.core.StepResult$FailedSkip(v11_10);
                                    }
                                }
                            } else {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(v11_8);
                                return new com.yunke.helper.newScript.core.StepResult$FailedSkip(v11_8);
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.WechatNodes.a.c(), "进入发消息详情页失败");
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    } else {
                        if (v2_0 == 4) {
                            kotlin.ResultKt.throwOnFailure(v11_1);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v11_1);
                            }
                        }
                    }
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object a0(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.newScript.wechat.SyncWechatLabelScript$l)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$l(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$l) p8);
            com.yunke.helper.script.util.WechatScriptUtil v1_5 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$l) p8).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$l) p8).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncWechatLabelScript$l v4 = v0_3;
        com.yunke.helper.newScript.core.StepResult$Success v8_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WechatScriptUtil v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.helper.newScript.core.StepResult$Success v8_2 = kotlinx.coroutines.Dispatchers.getMain();
            com.yunke.helper.script.util.WechatScriptUtil v1_3 = new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$m(0);
            v4.c = 1;
            if (kotlinx.coroutines.BuildersKt.withContext(v8_2, v1_3, v4) != v0_1) {
                v4.c = 2;
                if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v4, 2, 0) == v0_1) {
                    return v0_1;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object b0(com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.newScript.wechat.SyncWechatLabelScript$n)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$n(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$n) p20);
            long v3_6 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$n) p20).e;
            if ((v3_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$n) p20).e = (v3_6 - -2147483648);
            }
        }
        Object v4_2;
        com.yunke.helper.newScript.wechat.SyncWechatLabelScript v5_2;
        long v3_4;
        Object v1_3;
        com.yunke.helper.newScript.wechat.SyncWechatLabelScript$n v14 = v2_1;
        Object v1_1 = v14.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v3_1 = v14.e;
        if (v3_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            Object v1_2 = p19.getCustomerWechatAlias();
            if (v1_2 == null) {
                v1_2 = "";
            }
            v14.a = this;
            v14.b = p19;
            v14.e = 1;
            v1_3 = 2;
            long v3_3 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v1_2, "", "", "", 0, 0, 0, 0, 0, 0, v14, 1008, 0);
            if (v3_3 != v2_2) {
                v5_2 = this;
                v4_2 = v3_3;
                v3_4 = p19;
                if (((Boolean) v4_2).booleanValue()) {
                    v14.a = 0;
                    v14.b = 0;
                    v14.e = v1_3;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v14) == v2_2) {
                        return v2_2;
                    }
                } else {
                    Object v1_5 = v3_4.getCustomerWechatAlias();
                    String v2_6 = new StringBuilder();
                    v2_6.append("搜索好友失败: ");
                    v2_6.append(v1_5);
                    v5_2.x(v2_6.toString());
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("搜索好友失败---");
                    return new com.yunke.helper.newScript.core.StepResult$FailedSkip("搜索好友失败");
                }
            }
        } else {
            if (v3_1 == 1) {
                v3_4 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) v14.b);
                v5_2 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript) v14.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_2 = v1_1;
                v1_3 = 2;
            } else {
                if (v3_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v1_1);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    protected Object A(kotlin.coroutines.Continuation p2)
    {
        kotlin.Unit v2_1 = super.A(p2);
        if (v2_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v2_1;
        }
    }

    public final void c0(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "key");
        com.yunke.helper.newScript.wechat.SyncWechatLabelScript$updateTaskStatus$1 v0_5 = com.yunke.helper.script.Script.a.n();
        int v1_7 = new StringBuilder();
        v1_7.append("updateTaskStatus---key:");
        v1_7.append(p4);
        com.yunke.util.j.c(v0_5, v1_7.toString());
        com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.login.l0.C().userId).taskKey(p4).num(1).doStatus(3)).enqueue(new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$updateTaskStatus$1());
        return;
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new kotlin.jvm.internal.Ref$BooleanRef();
        int v2_0 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化数据", new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$c(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v12_1 = new com.yunke.helper.newScript.core.ScriptStep$Action("获取当前登录信息", com.yunke.helper.newScript.nodes.WechatNodes.a.e(), new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$d(this, 0), 0, 0, 0, 0, 120, 0);
        com.yunke.helper.newScript.core.ScriptStep$Loop v13_2 = new com.yunke.helper.newScript.core.ScriptStep$Loop("搜索打标签", new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$e(v1_1, this, 0), com.yunke.helper.newScript.wechat.SyncWechatLabelScript$f.a, new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$g(this, 0), com.yunke.helper.newScript.core.LoopErrorStrategy.a, new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$h(this, 0), 0, 3, 0, 0, 832, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v14_3 = new com.yunke.helper.newScript.core.ScriptStep$Logic("返回首页", new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$i(this, 0), 0, 0, 0, 0, 60, 0);
        java.util.List v1_7 = new com.yunke.helper.newScript.core.ScriptStep[4];
        v1_7[0] = v2_0;
        v1_7[1] = v12_1;
        v1_7[2] = v13_2;
        v1_7[3] = v14_3;
        return kotlin.collections.CollectionsKt.listOf(v1_7);
    }

    protected java.util.List t()
    {
        java.util.List v0_0 = com.yunke.helper.newScript.nodes.WechatNodes.a;
        int v1_2 = v0_0.e();
        com.yunke.helper.newScript.core.PageNode v2 = v0_0.c();
        java.util.List v0_2 = v0_0.f();
        com.yunke.helper.newScript.core.PageNode[] v3_1 = new com.yunke.helper.newScript.core.PageNode[3];
        v3_1[0] = v1_2;
        v3_1[1] = v2;
        v3_1[2] = v0_2;
        return kotlin.collections.CollectionsKt.listOf(v3_1);
    }

    protected String v()
    {
        return this.f;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p1, kotlin.coroutines.Continuation p2)
    {
        this.c0(this.h);
        return kotlin.Unit.INSTANCE;
    }
}
