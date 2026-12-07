package com.yunke.helper.script.gongzhonghao;
final class a extends com.yunke.helper.newScript.core.BaseScript {
    private final String e;
    private final com.yunke.repository.db.table.AppInstanceModel f;
    private final String g;
    private com.yunke.common.net.entity.TaskEntity h;
    private String i;
    private String j;
    private String k;

    public a(String p2, com.yunke.repository.db.table.AppInstanceModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskConfig");
        this.e = p2;
        this.f = p3;
        this.g = "公众号社媒互动";
        this.i = "";
        this.j = "";
        this.k = "";
        return;
    }

    public synthetic a(String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static final synthetic Object O(com.yunke.helper.script.gongzhonghao.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Z(p1);
    }

    public static final synthetic Object P(com.yunke.helper.script.gongzhonghao.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.a0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.script.gongzhonghao.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.b0(p1);
    }

    public static final synthetic Object R(com.yunke.helper.script.gongzhonghao.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.c0(p1);
    }

    public static final synthetic Object S(com.yunke.helper.script.gongzhonghao.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.d0(p1);
    }

    public static final synthetic Object T(com.yunke.helper.script.gongzhonghao.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.e0(p1);
    }

    public static final synthetic Object U(com.yunke.helper.script.gongzhonghao.a p0, String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.f0(p1, p2, p3);
    }

    public static final synthetic Object V(com.yunke.helper.script.gongzhonghao.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j0(p1);
    }

    public static final synthetic Object W(com.yunke.helper.script.gongzhonghao.a p0, com.yunke.common.net.entity.TaskEntity p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.k0(p1, p2, p3);
    }

    public static final synthetic Object X(com.yunke.helper.script.gongzhonghao.a p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.l0(p1, p2);
    }

    public static final synthetic Object Y(com.yunke.helper.script.gongzhonghao.a p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.m0(p1, p2);
    }

    private final Object Z(kotlin.coroutines.Continuation p9)
    {
        String v0_4;
        if (!(p9 instanceof com.yunke.helper.script.gongzhonghao.a$h)) {
            v0_4 = new com.yunke.helper.script.gongzhonghao.a$h(this, p9);
        } else {
            v0_4 = ((com.yunke.helper.script.gongzhonghao.a$h) p9);
            StringBuilder v1_2 = ((com.yunke.helper.script.gongzhonghao.a$h) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.a$h) p9).c = (v1_2 - -2147483648);
            }
        }
        Object v9_6 = v0_4.a;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v2_0 = v0_4.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_6);
            Object v9_7 = this.h;
            if (v9_7 != null) {
                Object v9_9;
                Object v9_8 = v9_7.getWaterArmyConfig();
                if (v9_8 == null) {
                    v9_9 = 0;
                } else {
                    v9_9 = v9_8.getPostIndex();
                }
                Object v9_10;
                if (v9_9 != null) {
                    v9_10 = v9_9.intValue();
                } else {
                    v9_10 = 1;
                }
                com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v2_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                String v6_1 = new StringBuilder();
                v6_1.append("准备进入第");
                v6_1.append(v9_10);
                v6_1.append("篇文章");
                v2_2.f(v6_1.toString());
                Object v9_11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v9_10);
                v0_4.c = 1;
                v9_6 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.q(v9_11, v0_4);
                if (v9_6 != v1_1) {
                    Object v9_14 = ((String) v9_6);
                    if ((v9_14 == null) || (v9_14.length() <= 0)) {
                        v0_4.c = 2;
                        if (com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.p(2000, v0_4) != v1_1) {
                            Object v9_20 = com.yunke.helper.script.gongzhonghao.GZHNodes.a.b();
                            v0_4.c = 3;
                            v9_6 = v9_20.b(v0_4);
                            if (v9_6 == v1_1) {
                                return v1_1;
                            }
                        }
                    } else {
                        StringBuilder v1_4 = new StringBuilder();
                        v1_4.append(v9_14);
                        v1_4.append("，准备重试");
                        return new com.yunke.helper.newScript.core.StepResult$Retry(v1_4.toString());
                    }
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务未初始化");
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_6);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_6);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_6);
                    }
                }
            }
        }
        if (!((Boolean) v9_6).booleanValue()) {
            return new com.yunke.helper.newScript.core.StepResult$Retry("未进入文章详情页，准备重试");
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("已进入文章详情");
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object a0(kotlin.coroutines.Continuation p5)
    {
        String v0_4;
        if (!(p5 instanceof com.yunke.helper.script.gongzhonghao.a$i)) {
            v0_4 = new com.yunke.helper.script.gongzhonghao.a$i(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.script.gongzhonghao.a$i) p5);
            StringBuilder v1_3 = ((com.yunke.helper.script.gongzhonghao.a$i) p5).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.a$i) p5).d = (v1_3 - -2147483648);
            }
        }
        String v0_2;
        com.yunke.helper.newScript.core.StepResult$Success v5_1 = v0_4.b;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_4.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_4.a = this;
            v0_4.d = 1;
            v5_1 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.u(v0_4);
            if (v5_1 != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_2 = ((com.yunke.helper.script.gongzhonghao.a) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v5_6 = ((com.yunke.repository.model.TiktokSendActionModel) v5_1).getName();
        if (!android.text.TextUtils.isEmpty(v5_6)) {
            if (v5_6 == null) {
                v5_6 = "";
            }
            v0_2.j = v5_6;
            com.yunke.helper.newScript.core.StepResult$Success v5_8 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            String v0_6 = v0_2.j;
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("当前登录账号：");
            v1_5.append(v0_6);
            v5_8.f(v1_5.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("没找到个人信息");
        }
    }

    private final Object b0(kotlin.coroutines.Continuation p5)
    {
        if (com.yunke.helper.util.g.P()) {
            if (this.e.length() != 0) {
                com.yunke.helper.newScript.core.StepResult$Success v5_2 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(this.e, com.yunke.common.net.entity.TaskEntity));
                if (v5_2 != null) {
                    int v1_2 = com.yunke.helper.script.Script.a.n();
                    boolean v2_1 = new StringBuilder();
                    v2_1.append("实体---");
                    v2_1.append(v5_2);
                    com.yunke.util.j.a(v1_2, v2_1.toString());
                    int v1_3 = v5_2.getWaterArmyConfig();
                    if (v1_3 != 0) {
                        if (!android.text.TextUtils.isEmpty(v1_3.getSubjectContent())) {
                            if (v1_3.getSubjectType() != 2) {
                                this.h = v5_2;
                                com.yunke.helper.newScript.core.StepResult$Success v5_4 = v5_2.getTaskKey();
                                if (v5_4 == null) {
                                    v5_4 = "";
                                }
                                this.i = v5_4;
                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$Failed("暂不支持链接类型任务");
                            }
                        } else {
                            return new com.yunke.helper.newScript.core.StepResult$Failed("没有内容");
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("没有内容");
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("没有内容");
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务配置为空");
            }
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("当前系统不适配，请联系管理员");
        }
    }

    private final Object c0(kotlin.coroutines.Continuation p11)
    {
        String v0_7;
        if (!(p11 instanceof com.yunke.helper.script.gongzhonghao.a$j)) {
            v0_7 = new com.yunke.helper.script.gongzhonghao.a$j(this, p11);
        } else {
            v0_7 = ((com.yunke.helper.script.gongzhonghao.a$j) p11);
            StringBuilder v1_5 = ((com.yunke.helper.script.gongzhonghao.a$j) p11).g;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.a$j) p11).g = (v1_5 - -2147483648);
            }
        }
        String v2_1;
        com.yunke.helper.script.gongzhonghao.a v6_4;
        String v2_7;
        StringBuilder v1_1;
        boolean v5_5;
        String v0_3;
        com.yunke.helper.script.gongzhonghao.a v7_2;
        String v2_4;
        String v2_10;
        com.yunke.helper.script.gongzhonghao.a v6_2;
        com.yunke.helper.newScript.core.StepResult$Failed v11_5 = v0_7.e;
        StringBuilder v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_2 = v0_7.g;
        String v3_0 = 0;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v11_5);
            v2_4 = this.h;
            if (v2_4 != null) {
                v0_7.a = this;
                v0_7.b = v2_4;
                v0_7.g = 1;
                if (com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.p(4000, v0_7) != v1_2) {
                    v7_2 = this;
                    com.yunke.helper.newScript.core.StepResult$Failed v11_18 = v7_2.h0(v2_4);
                    v0_7.a = v7_2;
                    v0_7.b = v2_4;
                    v0_7.c = v11_18;
                    v0_7.g = 2;
                    com.yunke.helper.script.gongzhonghao.a v6_1 = v7_2.l0(v2_4, v0_7);
                    if (v6_1 != v1_2) {
                        v2_7 = v11_18;
                        v11_5 = v6_1;
                        v6_2 = v2_4;
                        com.yunke.helper.newScript.core.StepResult$Failed v11_20 = ((Boolean) v11_5).booleanValue();
                        v0_7.a = v7_2;
                        v0_7.b = v6_2;
                        v0_7.c = 0;
                        v0_7.d = v11_20;
                        v0_7.g = 3;
                        String v2_9 = v7_2.k0(v6_2, v2_7, v0_7);
                        if (v2_9 != v1_2) {
                            v2_10 = v11_20;
                            v11_5 = v2_9;
                            v5_5 = v6_2;
                            v6_4 = v7_2;
                            com.yunke.helper.newScript.core.StepResult$Failed v11_21 = ((String) v11_5);
                            v0_7.a = v6_4;
                            v0_7.b = v11_21;
                            v0_7.d = v2_10;
                            v0_7.g = 4;
                            if (v6_4.m0(v5_5, v0_7) != v1_2) {
                                v1_1 = v2_10;
                                v2_1 = v11_21;
                                v0_3 = v6_4;
                            } else {
                                return v1_2;
                            }
                        }
                    }
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务未初始化");
            }
        } else {
            if (v2_2 == 1) {
                v2_4 = ((com.yunke.common.net.entity.TaskEntity) v0_7.b);
                v7_2 = ((com.yunke.helper.script.gongzhonghao.a) v0_7.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
            } else {
                if (v2_2 == 2) {
                    v2_7 = ((String) v0_7.c);
                    v6_2 = ((com.yunke.common.net.entity.TaskEntity) v0_7.b);
                    v7_2 = ((com.yunke.helper.script.gongzhonghao.a) v0_7.a);
                    kotlin.ResultKt.throwOnFailure(v11_5);
                } else {
                    if (v2_2 == 3) {
                        v2_10 = v0_7.d;
                        v5_5 = ((com.yunke.common.net.entity.TaskEntity) v0_7.b);
                        v6_4 = ((com.yunke.helper.script.gongzhonghao.a) v0_7.a);
                        kotlin.ResultKt.throwOnFailure(v11_5);
                    } else {
                        if (v2_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v1_1 = v0_7.d;
                            v2_1 = ((String) v0_7.b);
                            v0_3 = ((com.yunke.helper.script.gongzhonghao.a) v0_7.a);
                            kotlin.ResultKt.throwOnFailure(v11_5);
                        }
                    }
                }
            }
        }
        boolean v5_0;
        com.yunke.helper.newScript.core.StepResult$Failed v11_4 = new StringBuilder();
        v11_4.append("点赞+在看：");
        String v4_1 = "成功";
        if (v1_1 == null) {
            v5_0 = "跳过";
        } else {
            v5_0 = "成功";
        }
        v11_4.append(v5_0);
        v11_4.append("；留言：");
        if (!android.text.TextUtils.isEmpty(v2_1)) {
            v4_1 = v2_1;
        }
        v11_4.append(v4_1);
        com.yunke.helper.newScript.core.StepResult$Failed v11_6 = v11_4.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_6, "StringBuilder().apply(builderAction).toString()");
        v0_3.k = v11_6;
        if ((v1_1 == null) && (!android.text.TextUtils.isEmpty(v2_1))) {
            if (!android.text.TextUtils.isEmpty(v2_1)) {
                v3_0 = v2_1;
            }
            if (v3_0 == null) {
                v3_0 = "互动失败";
            }
            return new com.yunke.helper.newScript.core.StepResult$Failed(v3_0);
        } else {
            com.yunke.helper.newScript.core.StepResult$Failed v11_12 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            String v0_4 = v0_3.k;
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("互动操作完成：");
            v1_4.append(v0_4);
            v11_12.f(v1_4.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object d0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.gongzhonghao.a$k)) {
            v0_2 = new com.yunke.helper.script.gongzhonghao.a$k(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.gongzhonghao.a$k) p7);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.a$k) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.a$k) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.repository.db.table.AppInstanceModel v2_3;
        com.yunke.helper.newScript.core.StepResult$Success v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.table.AppInstanceModel v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            this.g0();
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动微信中，请稍等...");
            com.yunke.repository.db.table.AppInstanceModel v2_2 = this.f;
            v0_2.a = this;
            v0_2.d = 1;
            if (com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.j(v2_2, v0_2) != v1_1) {
                v2_3 = this;
                v0_2.a = v2_3;
                v0_2.d = 2;
                if (com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.p(3000, v0_2) != v1_1) {
                    com.yunke.repository.db.table.AppInstanceModel v2_7 = v2_3.f;
                    v0_2.a = 0;
                    v0_2.d = 3;
                    v7_1 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.h(v2_7, v0_2);
                    if (v7_1 == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_3 = ((com.yunke.helper.script.gongzhonghao.a) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    v2_3 = ((com.yunke.helper.script.gongzhonghao.a) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                    }
                }
            }
        }
        if (((Boolean) v7_1).booleanValue()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到主界面");
        }
    }

    private final Object e0(kotlin.coroutines.Continuation p10)
    {
        String v0_5;
        if (!(p10 instanceof com.yunke.helper.script.gongzhonghao.a$l)) {
            v0_5 = new com.yunke.helper.script.gongzhonghao.a$l(this, p10);
        } else {
            v0_5 = ((com.yunke.helper.script.gongzhonghao.a$l) p10);
            StringBuilder v1_4 = ((com.yunke.helper.script.gongzhonghao.a$l) p10).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.a$l) p10).c = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v10_4 = v0_5.a;
        StringBuilder v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.table.AppInstanceModel v2_0 = v0_5.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_4);
            com.yunke.repository.db.table.AppInstanceModel v2_1 = this.f;
            v0_5.c = 1;
            v10_4 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.h(v2_1, v0_5);
            if (v10_4 != v1_3) {
                if (((Boolean) v10_4).booleanValue()) {
                    v0_5.c = 2;
                    if (com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.p(1000, v0_5) != v1_3) {
                        v0_5.c = 3;
                        v10_4 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.s(v0_5);
                        if (v10_4 != v1_3) {
                            com.yunke.helper.newScript.core.StepResult$Success v10_13 = ((String) v10_4);
                            if (v10_13 == null) {
                                v0_5.c = 4;
                                v10_4 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.v(v0_5);
                                if (v10_4 != v1_3) {
                                    com.yunke.helper.newScript.core.StepResult$Success v10_16 = ((String) v10_4);
                                    if (v10_16 == null) {
                                        v0_5.c = 5;
                                        v10_4 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.t(v0_5);
                                        if (v10_4 == v1_3) {
                                            return v1_3;
                                        }
                                    } else {
                                        StringBuilder v1_8 = new StringBuilder();
                                        v1_8.append(v10_16);
                                        v1_8.append("，准备重试");
                                        return new com.yunke.helper.newScript.core.StepResult$Retry(v1_8.toString());
                                    }
                                }
                            } else {
                                StringBuilder v1_6 = new StringBuilder();
                                v1_6.append(v10_13);
                                v1_6.append("，准备重试");
                                return new com.yunke.helper.newScript.core.StepResult$Retry(v1_6.toString());
                            }
                        }
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Retry("未回到首页，准备重试");
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_4);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v10_4);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v10_4);
                    } else {
                        if (v2_0 == 4) {
                            kotlin.ResultKt.throwOnFailure(v10_4);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v10_4);
                            }
                        }
                    }
                }
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v10_21 = ((String) v10_4);
        if (v10_21 == null) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("已进入公众号页面");
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append(v10_21);
            v1_2.append("，准备重试");
            return new com.yunke.helper.newScript.core.StepResult$Retry(v1_2.toString());
        }
    }

    private final Object f0(String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        android.app.Application v5_2;
        android.content.Intent v0_1 = new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p4);
        if (!android.text.TextUtils.isEmpty(p5)) {
            v5_2 = -1;
        } else {
            v5_2 = 3;
        }
        android.content.Intent v0_5;
        android.app.Application v5_3 = v0_1.doStatus(v5_2);
        if (this.k.length() <= 0) {
            v0_5 = 0;
        } else {
            v0_5 = this.k;
        }
        android.app.Application v5_5 = com.yunke.util.GsonUtils.a.d(v5_3.remark(v0_5));
        android.content.Intent v0_7 = new android.content.Intent();
        v0_7.putExtra("type", 2);
        v0_7.putExtra("body", v5_5);
        v0_7.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v0_7);
        com.yunke.helper.task.TaskId.clearNewTask(p4);
        return kotlin.Unit.INSTANCE;
    }

    private final void g0()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final String h0(com.yunke.common.net.entity.TaskEntity p4)
    {
        String v4_1 = p4.getWaterArmyConfig();
        if (v4_1 != null) {
            int v1_0 = v4_1.getIsComment();
            if ((v1_0 != 0) && (v1_0.intValue() == 1)) {
                return v4_1.getCommentContent();
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final String i0(com.yunke.helper.newScript.core.ScriptResult p2)
    {
        if (!(p2 instanceof com.yunke.helper.newScript.core.ScriptResult$Success)) {
            if (!(p2 instanceof com.yunke.helper.newScript.core.ScriptResult$Cancelled)) {
                if (!(p2 instanceof com.yunke.helper.newScript.core.ScriptResult$Failed)) {
                    throw new kotlin.NoWhenBranchMatchedException();
                } else {
                    return ((com.yunke.helper.newScript.core.ScriptResult$Failed) p2).g();
                }
            } else {
                return "任务被取消";
            }
        } else {
            return "";
        }
    }

    private final Object j0(kotlin.coroutines.Continuation p12)
    {
        String v0_8;
        if (!(p12 instanceof com.yunke.helper.script.gongzhonghao.a$o)) {
            v0_8 = new com.yunke.helper.script.gongzhonghao.a$o(this, p12);
        } else {
            v0_8 = ((com.yunke.helper.script.gongzhonghao.a$o) p12);
            StringBuilder v1_4 = ((com.yunke.helper.script.gongzhonghao.a$o) p12).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.a$o) p12).d = (v1_4 - -2147483648);
            }
        }
        String v0_2;
        String v2_1;
        com.yunke.helper.newScript.core.StepResult$Retry v12_4 = v0_8.b;
        StringBuilder v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_3 = v0_8.d;
        if (v2_3 == null) {
            kotlin.ResultKt.throwOnFailure(v12_4);
            com.yunke.helper.newScript.core.StepResult$Retry v12_14 = this.h;
            if (v12_14 != null) {
                com.yunke.helper.newScript.core.StepResult$Retry v12_16;
                com.yunke.helper.newScript.core.StepResult$Retry v12_15 = v12_14.getWaterArmyConfig();
                if (v12_15 == null) {
                    v12_16 = 0;
                } else {
                    v12_16 = v12_15.getSubjectContent();
                }
                if (v12_16 != null) {
                    String v2_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    String v8_1 = new StringBuilder();
                    v8_1.append("开始查找公众号：");
                    v8_1.append(v12_16);
                    v2_5.f(v8_1.toString());
                    v0_8.a = v12_16;
                    v0_8.d = 1;
                    String v2_7 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.e(v0_8);
                    if (v2_7 != v1_3) {
                        v2_1 = v12_16;
                        v12_4 = v2_7;
                        com.yunke.helper.newScript.core.StepResult$Retry v12_21 = ((String) v12_4);
                        if (v12_21 == null) {
                            v0_8.a = v2_1;
                            v0_8.d = 2;
                            v12_4 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.d(v2_1, v0_8);
                            if (v12_4 != v1_3) {
                                com.yunke.helper.newScript.core.StepResult$Retry v12_24 = ((String) v12_4);
                                if (v12_24 == null) {
                                    v0_8.a = v2_1;
                                    v0_8.d = 3;
                                    if (com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.p(2000, v0_8) != v1_3) {
                                        com.yunke.helper.newScript.core.StepResult$Retry v12_3 = com.yunke.helper.script.gongzhonghao.GZHNodes.a.d();
                                        v0_8.a = v2_1;
                                        v0_8.d = 4;
                                        v12_4 = v12_3.b(v0_8);
                                        if (v12_4 != v1_3) {
                                            v0_2 = v2_1;
                                        } else {
                                            return v1_3;
                                        }
                                    }
                                } else {
                                    StringBuilder v1_8 = new StringBuilder();
                                    v1_8.append(v12_24);
                                    v1_8.append("，准备重试");
                                    return new com.yunke.helper.newScript.core.StepResult$Retry(v1_8.toString());
                                }
                            }
                        } else {
                            StringBuilder v1_6 = new StringBuilder();
                            v1_6.append(v12_21);
                            v1_6.append("，准备重试");
                            return new com.yunke.helper.newScript.core.StepResult$Retry(v1_6.toString());
                        }
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("没有搜索内容");
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务未初始化");
            }
        } else {
            if (v2_3 == 1) {
                v2_1 = ((String) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
            } else {
                if (v2_3 == 2) {
                    v2_1 = ((String) v0_8.a);
                    kotlin.ResultKt.throwOnFailure(v12_4);
                } else {
                    if (v2_3 == 3) {
                        v2_1 = ((String) v0_8.a);
                        kotlin.ResultKt.throwOnFailure(v12_4);
                    } else {
                        if (v2_3 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_2 = ((String) v0_8.a);
                            kotlin.ResultKt.throwOnFailure(v12_4);
                        }
                    }
                }
            }
        }
        if (!((Boolean) v12_4).booleanValue()) {
            return new com.yunke.helper.newScript.core.StepResult$Retry("未进入公众号详情页，准备重试");
        } else {
            com.yunke.helper.newScript.core.StepResult$Retry v12_12 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("已进入公众号：");
            v1_2.append(v0_2);
            v12_12.f(v1_2.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object k0(com.yunke.common.net.entity.TaskEntity p6, String p7, kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.gongzhonghao.a$p)) {
            v0_2 = new com.yunke.helper.script.gongzhonghao.a$p(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.gongzhonghao.a$p) p8);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.a$p) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.a$p) p8).c = (v1_2 - -2147483648);
            }
        }
        Object v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v6_1 = p6.getWaterArmyConfig();
            if (v6_1 != null) {
                com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v6_2 = v6_1.getIsComment();
                if ((v6_2 != null) && (v6_2.intValue() == 1)) {
                    if (!android.text.TextUtils.isEmpty(p7)) {
                        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v6_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        Object v8_3 = new StringBuilder();
                        v8_3.append("准备留言：");
                        v8_3.append(p7);
                        v6_6.f(v8_3.toString());
                        v0_2.c = 1;
                        v8_1 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.n(p7, v0_2);
                        if (v8_1 != v1_1) {
                            Object v8_5 = ((String) v8_1);
                            if (v8_5 == null) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("留言完成");
                            } else {
                                com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v6_13 = com.yunke.helper.script.Script.a.n();
                                String v7_4 = new StringBuilder();
                                v7_4.append("留言失败：");
                                v7_4.append(v8_5);
                                com.yunke.util.j.a(v6_13, v7_4.toString());
                                return v8_5;
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        return "";
                    }
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        return "";
    }

    private final Object l0(com.yunke.common.net.entity.TaskEntity p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.script.gongzhonghao.a$q v0_2;
        if (!(p6 instanceof com.yunke.helper.script.gongzhonghao.a$q)) {
            v0_2 = new com.yunke.helper.script.gongzhonghao.a$q(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.gongzhonghao.a$q) p6);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.a$q) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.a$q) p6).c = (v1_2 - -2147483648);
            }
        }
        int v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            Object v5_1 = p5.getWaterArmyConfig();
            if (v5_1 != null) {
                Object v5_2 = v5_1.getIsLike();
                if ((v5_2 != null) && (v5_2.intValue() == 1)) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备点赞和在看");
                    v0_2.c = 1;
                    if (com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.b(0, v0_2) != v1_1) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("点赞和在看完成");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    } else {
                        return v1_1;
                    }
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("点赞和在看完成");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object m0(com.yunke.common.net.entity.TaskEntity p9, kotlin.coroutines.Continuation p10)
    {
        String v0_5;
        if (!(p10 instanceof com.yunke.helper.script.gongzhonghao.a$r)) {
            v0_5 = new com.yunke.helper.script.gongzhonghao.a$r(this, p10);
        } else {
            v0_5 = ((com.yunke.helper.script.gongzhonghao.a$r) p10);
            StringBuilder v1_3 = ((com.yunke.helper.script.gongzhonghao.a$r) p10).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.a$r) p10).c = (v1_3 - -2147483648);
            }
        }
        Object v10_3 = v0_5.a;
        StringBuilder v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v2_0 = v0_5.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_3);
            Object v10_4 = p9.getWaterArmyConfig();
            if (v10_4 != null) {
                Object v10_5 = v10_4.getIsCommentOther();
                if ((v10_5 != null) && (v10_5.intValue() == 1)) {
                    Object v10_8;
                    Object v10_7 = p9.getWaterArmyConfig();
                    com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v2_1 = 0;
                    if (v10_7 == null) {
                        v10_8 = 0;
                    } else {
                        v10_8 = v10_7.getCommentOtherKeywords();
                    }
                    int v5_1;
                    int v5_0 = p9.getWaterArmyConfig();
                    if (v5_0 == 0) {
                        v5_1 = 0;
                    } else {
                        v5_1 = v5_0.getCommentOtherContent();
                    }
                    String v9_6 = p9.getWaterArmyConfig();
                    if (v9_6 != null) {
                        v2_1 = v9_6.getFilterCount();
                    }
                    String v9_7;
                    if (v2_1 != null) {
                        v9_7 = v2_1.intValue();
                    } else {
                        v9_7 = 0;
                    }
                    if ((v5_1 != 0) && ((!kotlin.text.StringsKt.isBlank(v5_1)) && ((v10_8 != null) && ((!kotlin.text.StringsKt.isBlank(v10_8)) && (v9_7 > null))))) {
                        com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript v2_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        String v6_1 = new StringBuilder();
                        v6_1.append("准备留言：");
                        v6_1.append(v10_8);
                        v6_1.append("---");
                        v6_1.append(v5_1);
                        v6_1.append("---");
                        v6_1.append(v9_7);
                        v2_6.f(v6_1.toString());
                        v0_5.c = 1;
                        v10_3 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.o(v5_1, v10_8, v9_7, v0_5);
                        if (v10_3 != v1_2) {
                            Object v10_1 = ((String) v10_3);
                            if (v10_1 == null) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("评论列表筛选完成");
                                return "";
                            } else {
                                String v9_5 = com.yunke.helper.script.Script.a.n();
                                String v0_2 = new StringBuilder();
                                v0_2.append("其它评论失败：");
                                v0_2.append(v10_1);
                                com.yunke.util.j.a(v9_5, v0_2.toString());
                                return v10_1;
                            }
                        } else {
                            return v1_2;
                        }
                    } else {
                        String v0_8 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v1_5 = new StringBuilder();
                        v1_5.append("没内容：filterContent=");
                        v1_5.append(v10_8);
                        v1_5.append(", executeCount=");
                        v1_5.append(v9_7);
                        com.yunke.util.j.a(v0_8, v1_5.toString());
                    }
                }
            }
            return "";
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v10_3);
            }
        }
    }

    protected Object A(kotlin.coroutines.Continuation p5)
    {
        void v0_4;
        if (!(p5 instanceof com.yunke.helper.script.gongzhonghao.a$n)) {
            v0_4 = new com.yunke.helper.script.gongzhonghao.a$n(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.script.gongzhonghao.a$n) p5);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.a$n) p5).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.a$n) p5).d = (v1_2 - -2147483648);
            }
        }
        void v0_2;
        kotlin.Unit v5_1 = v0_4.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_4.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_4.a = this;
            v0_4.d = 1;
            if (super.A(v0_4) != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_2 = ((com.yunke.helper.script.gongzhonghao.a) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        v0_2.g0();
        return kotlin.Unit.INSTANCE;
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化任务数据", new com.yunke.helper.script.gongzhonghao.a$a(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("启动微信并进入首页", new com.yunke.helper.script.gongzhonghao.a$b(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("获取登录信息", new com.yunke.helper.script.gongzhonghao.a$c(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("进入发现页并搜索公众号", new com.yunke.helper.script.gongzhonghao.a$d(this, 0), 0, 3, 0, 0, 52, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("搜索目标公众号", new com.yunke.helper.script.gongzhonghao.a$e(this, 0), 0, 3, 0, 0, 52, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("进入目标文章", new com.yunke.helper.script.gongzhonghao.a$f(this, 0), 0, 3, 0, 0, 52, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v7_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic;
        v7_1("执行互动操作", new com.yunke.helper.script.gongzhonghao.a$g(this, 0), 0, 0, 0, 0, 60, 0);
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic[] {v1_1, v7_1}));
    }

    protected java.util.List t()
    {
        return com.yunke.helper.script.gongzhonghao.GZHNodes.a.a();
    }

    protected String v()
    {
        return this.g;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.gongzhonghao.a$m v0_2;
        if (!(p9 instanceof com.yunke.helper.script.gongzhonghao.a$m)) {
            v0_2 = new com.yunke.helper.script.gongzhonghao.a$m(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.gongzhonghao.a$m) p9);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.a$m) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.a$m) p9).e = (v1_2 - -2147483648);
            }
        }
        String v2_3;
        String v9_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            if (this.i.length() != 0) {
                String v2_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
                String v5_2 = com.yunke.login.l0.C().userId;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "getNotNullAPPUser().userId");
                com.yunke.helper.autoTask.TaskWindowsManager.a.m(v2_1, v5_2, this.i);
                String v9_5 = this.i;
                String v2_2 = this.i0(p8);
                v0_2.a = this;
                v0_2.b = p8;
                v0_2.e = 1;
                if (this.f0(v9_5, v2_2, v0_2) != v1_1) {
                    v2_3 = this;
                    if (!android.text.TextUtils.isEmpty(v2_3.i0(p8))) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        String v9_7 = v2_3.i;
                        v0_2.a = 0;
                        v0_2.b = 0;
                        v0_2.e = 2;
                        if (com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a.j(v9_7, "task_water_army_gongzhonghao", "", v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 == 1) {
                p8 = ((com.yunke.helper.newScript.core.ScriptResult) v0_2.b);
                v2_3 = ((com.yunke.helper.script.gongzhonghao.a) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
