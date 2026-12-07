package com.yunke.helper.script.dazhongdianping;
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
        this.g = "大众点评社媒互动";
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

    public static final synthetic Object O(com.yunke.helper.script.dazhongdianping.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.b0(p1);
    }

    public static final synthetic Object P(com.yunke.helper.script.dazhongdianping.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.c0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.script.dazhongdianping.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.d0(p1);
    }

    public static final synthetic Object R(com.yunke.helper.script.dazhongdianping.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.e0(p1);
    }

    public static final synthetic Object S(com.yunke.helper.script.dazhongdianping.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.f0(p1);
    }

    public static final synthetic Object T(com.yunke.helper.script.dazhongdianping.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.g0(p1);
    }

    public static final synthetic Object U(com.yunke.helper.script.dazhongdianping.a p0, String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.h0(p1, p2, p3);
    }

    public static final synthetic Object V(com.yunke.helper.script.dazhongdianping.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.k0(p1);
    }

    public static final synthetic Object W(com.yunke.helper.script.dazhongdianping.a p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.l0(p1, p2);
    }

    public static final synthetic Object X(com.yunke.helper.script.dazhongdianping.a p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.m0(p1, p2);
    }

    public static final synthetic Object Y(com.yunke.helper.script.dazhongdianping.a p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.n0(p1, p2);
    }

    public static final synthetic Object Z(com.yunke.helper.script.dazhongdianping.a p0, kotlin.coroutines.Continuation p1)
    {
        return p0.o0(p1);
    }

    public static final synthetic Object a0(com.yunke.helper.script.dazhongdianping.a p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.p0(p1, p2);
    }

    private final Object b0(kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.newScript.core.StepResult$Retry v0_2;
        if (!(p6 instanceof com.yunke.helper.script.dazhongdianping.a$i)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.a$i(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.a$i) p6);
            StringBuilder v1_2 = ((com.yunke.helper.script.dazhongdianping.a$i) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$i) p6).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v6_1 = v0_2.a;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入搜索页...");
            v0_2.c = 1;
            v6_1 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.k(v0_2);
            if (v6_1 != v1_1) {
                com.yunke.helper.newScript.core.StepResult$Success v6_5 = ((String) v6_1);
                if (v6_5 == null) {
                    v0_2.c = 2;
                    if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.N(2000, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    StringBuilder v1_4 = new StringBuilder();
                    v1_4.append(v6_5);
                    v1_4.append("，准备重试");
                    return new com.yunke.helper.newScript.core.StepResult$Retry(v1_4.toString());
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v6_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v6_1);
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object c0(kotlin.coroutines.Continuation p17)
    {
        String v2_1;
        if (!(p17 instanceof com.yunke.helper.script.dazhongdianping.a$j)) {
            v2_1 = new com.yunke.helper.script.dazhongdianping.a$j(this, p17);
        } else {
            v2_1 = ((com.yunke.helper.script.dazhongdianping.a$j) p17);
            int v3_22 = ((com.yunke.helper.script.dazhongdianping.a$j) p17).h;
            if ((v3_22 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$j) p17).h = (v3_22 - -2147483648);
            }
        }
        int v3_0;
        com.yunke.helper.script.dazhongdianping.a v4_5;
        String v5_2;
        int v13_2;
        com.yunke.helper.script.dazhongdianping.a v4_0;
        int v14_2;
        String v7_1;
        String v6_0;
        int v15_1;
        String v7_0;
        String v5_1;
        com.yunke.helper.script.dazhongdianping.a$j v8 = v2_1;
        Object v1_4 = v8.f;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_2 = v8.h;
        if (v3_2 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_4);
            Object v1_27 = this.h;
            if (v1_27 != null) {
                int v3_13 = v1_27.getWaterArmyConfig();
                if (v3_13 != 0) {
                    int v3_14 = v3_13.getIsCommentOther();
                    if ((v3_14 != 0) && (v3_14.intValue() == 1)) {
                        int v3_16 = v1_27.getWaterArmyConfig();
                        if (v3_16 == 0) {
                            v15_1 = 0;
                        } else {
                            v15_1 = v3_16.getCommentOtherKeywords();
                        }
                        int v3_18 = v1_27.getWaterArmyConfig();
                        if (v3_18 == 0) {
                            v14_2 = 0;
                        } else {
                            v14_2 = v3_18.getLikeQuestionKeywords();
                        }
                        int v3_20 = v1_27.getWaterArmyConfig();
                        if (v3_20 == 0) {
                            v13_2 = 0;
                        } else {
                            v13_2 = v3_20.getCommentOtherContent();
                        }
                        Object v1_29;
                        Object v1_28 = v1_27.getWaterArmyConfig();
                        if (v1_28 == null) {
                            v1_29 = 0;
                        } else {
                            v1_29 = v1_28.getFilterCount();
                        }
                        if (v1_29 != null) {
                            v3_0 = v1_29.intValue();
                        } else {
                            v3_0 = 0;
                        }
                        v8.a = this;
                        v8.b = v15_1;
                        v8.c = v14_2;
                        v8.d = v13_2;
                        v8.e = v3_0;
                        v8.h = 1;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v8) != v2_2) {
                            v4_5 = this;
                            Object v1_3 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("写评价").w0(1);
                            v8.a = v4_5;
                            v8.b = v15_1;
                            v8.c = v14_2;
                            v8.d = v13_2;
                            v8.e = v3_0;
                            v8.h = 2;
                            v1_4 = v1_3.l0(2000, v8);
                            if (v1_4 != v2_2) {
                                v5_1 = v13_2;
                                if (((com.yunke.rpa.uni.UiObject) v1_4) != null) {
                                    v7_0 = v5_1;
                                    v5_2 = v14_2;
                                    v4_0 = v15_1;
                                    String v6_2 = v3_0;
                                    if ((((v7_0 != null) && (!kotlin.text.StringsKt.isBlank(v7_0))) || ((v5_2 != null) && (!kotlin.text.StringsKt.isBlank(v5_2)))) && ((((v4_0 != null) && (!kotlin.text.StringsKt.isBlank(v4_0))) || ((v5_2 != null) && (!kotlin.text.StringsKt.isBlank(v5_2)))) && (v6_2 > null))) {
                                        Object v1_16 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                        int v3_4 = new StringBuilder();
                                        v3_4.append("开始问答筛选：评论关键词=");
                                        v3_4.append(v4_0);
                                        v3_4.append(", 点赞关键词=");
                                        v3_4.append(v5_2);
                                        v3_4.append(", 筛选数量=");
                                        v3_4.append(v6_2);
                                        v1_16.f(v3_4.toString());
                                        v8.a = 0;
                                        v8.b = 0;
                                        v8.c = 0;
                                        v8.d = 0;
                                        v8.h = 4;
                                        v1_4 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.h(v4_0, v5_2, v6_2, v7_0, v8);
                                        if (v1_4 == v2_2) {
                                            return v2_2;
                                        }
                                    } else {
                                        Object v1_19 = com.yunke.helper.script.Script.a.n();
                                        String v2_5 = new StringBuilder();
                                        v2_5.append("跳过问答筛选：filterContent=");
                                        v2_5.append(v4_0);
                                        v2_5.append(", likeContent=");
                                        v2_5.append(v5_2);
                                        v2_5.append(", executeCount=");
                                        v2_5.append(v6_2);
                                        com.yunke.util.j.a(v1_19, v2_5.toString());
                                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                                    }
                                } else {
                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    v8.a = v15_1;
                                    v8.b = v14_2;
                                    v8.c = v5_1;
                                    v8.d = 0;
                                    v8.e = v3_0;
                                    v8.h = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v8) != v2_2) {
                                        v6_0 = v14_2;
                                        v7_1 = v15_1;
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回一下222");
                                        v4_0 = v7_1;
                                        v7_0 = v5_1;
                                        v5_2 = v6_0;
                                    }
                                }
                            }
                            Object v1_23 = ((String) v1_4);
                            if ((v1_23 == null) || (v1_23.length() <= 0)) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("问答筛选完成");
                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                            } else {
                                String v2_11 = com.yunke.helper.script.Script.a.n();
                                int v3_11 = new StringBuilder();
                                v3_11.append("问答筛选失败：");
                                v3_11.append(v1_23);
                                com.yunke.util.j.a(v2_11, v3_11.toString());
                                return new com.yunke.helper.newScript.core.StepResult$Failed(v1_23);
                            }
                        }
                    }
                }
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务未初始化");
            }
        } else {
            if (v3_2 == 1) {
                v3_0 = v8.e;
                v13_2 = ((String) v8.d);
                v14_2 = ((String) v8.c);
                v15_1 = ((String) v8.b);
                v4_5 = ((com.yunke.helper.script.dazhongdianping.a) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
            } else {
                if (v3_2 == 2) {
                    v3_0 = v8.e;
                    String v11_1 = ((String) v8.d);
                    int v13_1 = ((String) v8.c);
                    int v14_1 = ((String) v8.b);
                    kotlin.ResultKt.throwOnFailure(v1_4);
                    v5_1 = v11_1;
                    v15_1 = v14_1;
                    v14_2 = v13_1;
                } else {
                    if (v3_2 == 3) {
                        v3_0 = v8.e;
                        v5_1 = ((String) v8.c);
                        v6_0 = ((String) v8.b);
                        v7_1 = ((String) v8.a);
                        kotlin.ResultKt.throwOnFailure(v1_4);
                    } else {
                        if (v3_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v1_4);
                        }
                    }
                }
            }
        }
    }

    private final Object d0(kotlin.coroutines.Continuation p5)
    {
        String v0_4;
        if (!(p5 instanceof com.yunke.helper.script.dazhongdianping.a$k)) {
            v0_4 = new com.yunke.helper.script.dazhongdianping.a$k(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.script.dazhongdianping.a$k) p5);
            StringBuilder v1_3 = ((com.yunke.helper.script.dazhongdianping.a$k) p5).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$k) p5).d = (v1_3 - -2147483648);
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
            v5_1 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.p(v0_4);
            if (v5_1 != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_2 = ((com.yunke.helper.script.dazhongdianping.a) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v5_5 = ((String) v5_1);
        if (!android.text.TextUtils.isEmpty(v5_5)) {
            v0_2.j = v5_5;
            com.yunke.helper.newScript.core.StepResult$Success v5_7 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            String v0_6 = v0_2.j;
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("当前登录账号：");
            v1_5.append(v0_6);
            v5_7.f(v1_5.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("没找到个人信息");
        }
    }

    private final Object e0(kotlin.coroutines.Continuation p6)
    {
        if (this.e.length() != 0) {
            com.yunke.helper.newScript.core.StepResult$Success v6_1 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(this.e, com.yunke.common.net.entity.TaskEntity));
            if (v6_1 != null) {
                int v1_1 = com.yunke.helper.script.Script.a.n();
                boolean v2_0 = this.e;
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("实体---");
                v3_1.append(v2_0);
                com.yunke.util.j.a(v1_1, v3_1.toString());
                int v1_2 = v6_1.getWaterArmyConfig();
                if (v1_2 != 0) {
                    if (!android.text.TextUtils.isEmpty(v1_2.getSubjectContent())) {
                        if (v1_2.getSubjectType() != 2) {
                            this.h = v6_1;
                            com.yunke.helper.newScript.core.StepResult$Success v6_3 = v6_1.getTaskKey();
                            if (v6_3 == null) {
                                v6_3 = "";
                            }
                            this.i = v6_3;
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
    }

    private final Object f0(kotlin.coroutines.Continuation p19)
    {
        boolean v2_1;
        if (!(p19 instanceof com.yunke.helper.script.dazhongdianping.a$l)) {
            v2_1 = new com.yunke.helper.script.dazhongdianping.a$l(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.dazhongdianping.a$l) p19);
            Object v3_14 = ((com.yunke.helper.script.dazhongdianping.a$l) p19).h;
            if ((v3_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$l) p19).h = (v3_14 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.a$l v6 = v2_1;
        Object v10_2;
        com.yunke.helper.newScript.core.StepResult$Failed v1_9;
        boolean v5_1;
        Object v7_1;
        Object v3_11;
        boolean v2_4;
        Object v7_4;
        Object v13_2;
        com.yunke.helper.newScript.core.StepResult$Failed v4_34;
        com.yunke.helper.newScript.core.StepResult$Failed v4_17;
        boolean v5_7;
        long v8_1;
        Object v7_7;
        com.yunke.helper.newScript.core.StepResult$Failed v4_19;
        Object v7_8;
        Object v3_0;
        long v8_23;
        com.yunke.helper.newScript.core.StepResult$Failed v4_22;
        Object v3_3;
        Object v3_5;
        com.yunke.helper.newScript.core.StepResult$Failed v1_3 = v6.f;
        boolean v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v15 = 0;
        switch (v6.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v6.a = this;
                v6.h = 1;
                if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.N(3000, v6) != v2_2) {
                    v7_7 = this;
                    com.yunke.helper.newScript.core.StepResult$Failed v1_4 = v7_7.h;
                    if (v1_4 != null) {
                        v6.a = v7_7;
                        v6.b = v1_4;
                        v6.h = 2;
                        Object v3_8 = v7_7.p0(v1_4, v6);
                        if (v3_8 != v2_2) {
                            v3_5 = v1_4;
                            v1_3 = v3_8;
                            com.yunke.helper.newScript.core.StepResult$Failed v1_5 = ((String) v1_3);
                            v6.a = v7_7;
                            v6.b = v3_5;
                            v6.c = v1_5;
                            v6.h = 3;
                            long v8_7 = v7_7.m0(v3_5, v6);
                            if (v8_7 != v2_2) {
                                v10_2 = v7_7;
                                v7_4 = v3_5;
                                v3_3 = v1_5;
                                v1_3 = v8_7;
                                com.yunke.helper.newScript.core.StepResult$Failed v1_7 = ((Boolean) v1_3).booleanValue();
                                v6.a = v10_2;
                                v6.b = v7_4;
                                v6.c = v3_3;
                                v6.e = v1_7;
                                v6.h = 4;
                                long v8_9 = v10_2.l0(v7_4, v6);
                                if (v8_9 != v2_2) {
                                    v3_0 = v1_7;
                                    v1_3 = v8_9;
                                    v8_1 = v3_3;
                                    com.yunke.helper.newScript.core.StepResult$Failed v1_8 = ((String) v1_3);
                                    v6.a = v10_2;
                                    v6.b = v7_4;
                                    v6.c = v8_1;
                                    v6.d = v1_8;
                                    v6.e = v3_0;
                                    v6.h = 5;
                                    Object v13_4 = v10_2.n0(v7_4, v6);
                                    if (v13_4 != v2_2) {
                                        v7_1 = v1_8;
                                        v1_3 = v13_4;
                                        v13_2 = v7_4;
                                        com.yunke.helper.newScript.core.StepResult$Failed v4_1;
                                        v1_9 = ((String) v1_3);
                                        StringBuilder v14_1 = new StringBuilder();
                                        v14_1.append("收藏：");
                                        if (v3_0 == null) {
                                            v4_1 = "失败";
                                        } else {
                                            v4_1 = "成功";
                                        }
                                        com.yunke.helper.newScript.core.StepResult$Failed v4_4;
                                        v14_1.append(v4_1);
                                        v14_1.append("；打卡：");
                                        if (!android.text.TextUtils.isEmpty(v7_1)) {
                                            v4_4 = v7_1;
                                        } else {
                                            v4_4 = "成功";
                                        }
                                        com.yunke.helper.newScript.core.StepResult$Failed v4_7;
                                        v14_1.append(v4_4);
                                        v14_1.append("；写评价：");
                                        if (!android.text.TextUtils.isEmpty(v1_9)) {
                                            v4_7 = v1_9;
                                        } else {
                                            v4_7 = "成功";
                                        }
                                        v14_1.append(v4_7);
                                        v14_1.append("；分享：");
                                        if (android.text.TextUtils.isEmpty(v8_1)) {
                                            v8_1 = "成功";
                                        }
                                        v14_1.append(v8_1);
                                        com.yunke.helper.newScript.core.StepResult$Failed v4_10 = v14_1.toString();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "StringBuilder().apply(builderAction).toString()");
                                        v10_2.k = v4_10;
                                        com.yunke.helper.newScript.core.StepResult$Failed v4_11 = v13_2.getWaterArmyConfig();
                                        if (v4_11 == null) {
                                            if (!android.text.TextUtils.isEmpty(v1_9)) {
                                            } else {
                                                com.yunke.helper.newScript.core.StepResult$Failed v4_27 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发布第").w0(1);
                                                v6.a = v7_1;
                                                v6.b = v1_9;
                                                v6.c = 0;
                                                v6.d = 0;
                                                v6.e = v3_0;
                                                v6.h = 12;
                                                com.yunke.helper.newScript.core.StepResult$Failed v4_28 = v4_27.l0(2000, v6);
                                                if (v4_28 != v2_2) {
                                                    v5_7 = v1_9;
                                                    v1_3 = v4_28;
                                                    com.yunke.helper.newScript.core.StepResult$Failed v1_28 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                    com.yunke.helper.newScript.core.StepResult$Failed v4_32 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("条评价").w0(1);
                                                    v6.a = v7_1;
                                                    v6.b = v5_7;
                                                    v6.c = v1_28;
                                                    v6.e = v3_0;
                                                    v6.h = 13;
                                                    com.yunke.helper.newScript.core.StepResult$Failed v4_33 = v4_32.l0(2000, v6);
                                                    if (v4_33 != v2_2) {
                                                        v4_34 = v1_28;
                                                        v1_3 = v4_33;
                                                        com.yunke.helper.newScript.core.StepResult$Failed v1_29 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                        long v8_22 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("查看评价详情").w0(1);
                                                        v6.a = v7_1;
                                                        v6.b = v5_7;
                                                        v6.c = v4_34;
                                                        v6.d = v1_29;
                                                        v6.e = v3_0;
                                                        v6.h = 14;
                                                        long v8_24 = v8_22.l0(2000, v6);
                                                        if (v8_24 != v2_2) {
                                                            v4_22 = v1_29;
                                                            v1_3 = v8_24;
                                                            v8_23 = v4_34;
                                                            if ((v8_23 == 0) || ((v4_22 == null) || (((com.yunke.rpa.uni.UiObject) v1_3) == null))) {
                                                                v1_9 = v5_7;
                                                            } else {
                                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                v6.a = v7_1;
                                                                v6.b = v5_7;
                                                                v6.c = 0;
                                                                v6.d = 0;
                                                                v6.e = v3_0;
                                                                v6.h = 15;
                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                    v2_4 = v3_0;
                                                                    v3_11 = v5_7;
                                                                    v4_19 = v7_1;
                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发布评价后停留在评价详情页，返回商户详情页");
                                                                    v1_9 = v3_11;
                                                                    v7_1 = v4_19;
                                                                    v3_0 = v2_4;
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            com.yunke.helper.newScript.core.StepResult$Failed v4_12 = v4_11.getIsComment();
                                            if ((v4_12 == null) || (v4_12.intValue() != 1)) {
                                            } else {
                                                v6.a = v10_2;
                                                v6.b = v7_1;
                                                v6.c = v1_9;
                                                v6.d = 0;
                                                v6.e = v3_0;
                                                v6.h = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v2_2) {
                                                    v4_17 = v1_9;
                                                    v5_1 = v7_1;
                                                    v7_8 = v10_2;
                                                    com.yunke.helper.newScript.core.StepResult$Failed v1_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("写评价").w0(1);
                                                    v6.a = v7_8;
                                                    v6.b = v5_1;
                                                    v6.c = v4_17;
                                                    v6.e = v3_0;
                                                    v6.h = 7;
                                                    v1_3 = v1_13.l0(2000, v6);
                                                    if (v1_3 != v2_2) {
                                                        if (((com.yunke.rpa.uni.UiObject) v1_3) != null) {
                                                            v1_9 = v4_17;
                                                            v7_1 = v5_1;
                                                        } else {
                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                            v6.a = v5_1;
                                                            v6.b = v4_17;
                                                            v6.c = 0;
                                                            v6.e = v3_0;
                                                            v6.h = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                com.yunke.helper.newScript.core.StepResult$Failed v1_21 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("退出评价").w0(1);
                                                                v6.a = v5_1;
                                                                v6.b = v4_17;
                                                                v6.e = v3_0;
                                                                v6.h = 9;
                                                                v1_3 = v1_21.l0(2000, v6);
                                                                if (v1_3 != v2_2) {
                                                                    long v9_3 = v3_0;
                                                                    Object v10_4 = v4_17;
                                                                    Object v13_5 = v5_1;
                                                                    Object v3_13 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                                    if (v3_13 != null) {
                                                                        v6.a = v13_5;
                                                                        v6.b = v10_4;
                                                                        v6.e = v9_3;
                                                                        v6.h = 10;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_13, 0, 0, v6, 2, 0) == v2_2) {
                                                                            return v2_2;
                                                                        }
                                                                    }
                                                                    v3_0 = v9_3;
                                                                    v4_17 = v10_4;
                                                                    v5_1 = v13_5;
                                                                    v6.a = v5_1;
                                                                    v6.b = v4_17;
                                                                    v6.e = v3_0;
                                                                    v6.h = 11;
                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回一下111");
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("任务未初始化");
                    }
                } else {
                    return v2_2;
                }
            case 1:
                Object v3_7 = ((com.yunke.helper.script.dazhongdianping.a) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v7_7 = v3_7;
                break;
            case 2:
                v3_5 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v7_7 = ((com.yunke.helper.script.dazhongdianping.a) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v3_3 = ((String) v6.c);
                v7_4 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                long v8_5 = ((com.yunke.helper.script.dazhongdianping.a) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v10_2 = v8_5;
                break;
            case 4:
                v3_0 = v6.e;
                Object v7_3 = ((String) v6.c);
                long v8_3 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v10_2 = ((com.yunke.helper.script.dazhongdianping.a) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v8_1 = v7_3;
                v7_4 = v8_3;
                break;
            case 5:
                v3_0 = v6.e;
                v7_1 = ((String) v6.d);
                v8_1 = ((String) v6.c);
                Object v10_1 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                Object v13_1 = ((com.yunke.helper.script.dazhongdianping.a) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_2 = v10_1;
                v10_2 = v13_1;
                break;
            case 6:
                v3_0 = v6.e;
                v4_17 = ((String) v6.c);
                v5_1 = ((String) v6.b);
                v7_8 = ((com.yunke.helper.script.dazhongdianping.a) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 7:
                v3_0 = v6.e;
                v4_17 = ((String) v6.c);
                v5_1 = ((String) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 8:
                v3_0 = v6.e;
                v4_17 = ((String) v6.b);
                v5_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 9:
                v3_0 = v6.e;
                v4_17 = ((String) v6.b);
                v5_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 10:
                v3_0 = v6.e;
                v4_17 = ((String) v6.b);
                v5_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 11:
                v3_0 = v6.e;
                v4_17 = ((String) v6.b);
                v5_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 12:
                v3_0 = v6.e;
                com.yunke.helper.newScript.core.StepResult$Failed v4_38 = ((String) v6.b);
                boolean v5_11 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v7_1 = v5_11;
                v5_7 = v4_38;
                break;
            case 13:
                v3_0 = v6.e;
                v4_34 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v5_7 = ((String) v6.b);
                v7_1 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 14:
                v3_0 = v6.e;
                v4_22 = ((com.yunke.rpa.uni.UiObject) v6.d);
                boolean v5_4 = ((com.yunke.rpa.uni.UiObject) v6.c);
                Object v7_20 = ((String) v6.b);
                long v8_16 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v8_23 = v5_4;
                v5_7 = v7_20;
                v7_1 = v8_16;
                break;
            case 15:
                v2_4 = v6.e;
                v3_11 = ((String) v6.b);
                v4_19 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if ((v3_0 == null) && ((!android.text.TextUtils.isEmpty(v7_1)) && (!android.text.TextUtils.isEmpty(v1_9)))) {
            if (!android.text.TextUtils.isEmpty(v1_9)) {
                v15 = v1_9;
            }
            if (v15) {
                v7_1 = v15;
            }
            return new com.yunke.helper.newScript.core.StepResult$Failed(v7_1);
        } else {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object g0(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.dazhongdianping.a$m)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.a$m(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.a$m) p9);
            Object v1_2 = ((com.yunke.helper.script.dazhongdianping.a$m) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$m) p9).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            this.i0();
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动大众点评中，请稍等...");
            int v2_2 = this.f;
            v0_2.c = 1;
            if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.C(v2_2, v0_2) != v1_1) {
                v0_2.c = 2;
                if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.N(5000, v0_2) != v1_1) {
                    v0_2.c = 3;
                    v9_1 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.z(com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a, 0, v0_2, 1, 0);
                    if (v9_1 == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        if (((Boolean) v9_1).booleanValue()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到主界面");
        }
    }

    private final Object h0(String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        android.app.Application v5_2;
        android.content.Intent v0_1 = new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p4);
        if (!android.text.TextUtils.isEmpty(p5)) {
            v5_2 = -1;
        } else {
            v5_2 = 3;
        }
        android.app.Application v5_4 = com.yunke.util.GsonUtils.a.d(v0_1.doStatus(v5_2));
        android.content.Intent v0_4 = new android.content.Intent();
        v0_4.putExtra("type", 2);
        v0_4.putExtra("body", v5_4);
        v0_4.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v0_4);
        com.yunke.helper.task.TaskId.clearNewTask(p4);
        return kotlin.Unit.INSTANCE;
    }

    private final void i0()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final String j0(com.yunke.helper.newScript.core.ScriptResult p2)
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

    private final Object k0(kotlin.coroutines.Continuation p11)
    {
        String v0_4;
        if (!(p11 instanceof com.yunke.helper.script.dazhongdianping.a$p)) {
            v0_4 = new com.yunke.helper.script.dazhongdianping.a$p(this, p11);
        } else {
            v0_4 = ((com.yunke.helper.script.dazhongdianping.a$p) p11);
            StringBuilder v1_2 = ((com.yunke.helper.script.dazhongdianping.a$p) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$p) p11).d = (v1_2 - -2147483648);
            }
        }
        long v2_1;
        Object v11_5 = v0_4.b;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_4.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_5);
            Object v11_6 = this.h;
            if (v11_6 != null) {
                Object v11_7 = v11_6.getWaterArmyConfig();
                if (v11_7 == null) {
                    v2_1 = 0;
                } else {
                    v2_1 = v11_7.getSubjectContent();
                }
                if (v2_1 != 0) {
                    Object v11_10 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    String v8_1 = new StringBuilder();
                    v8_1.append("开始查找商户：");
                    v8_1.append(v2_1);
                    v11_10.f(v8_1.toString());
                    v0_4.a = v2_1;
                    v0_4.d = 1;
                    v11_5 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.t(v2_1, v0_4);
                    if (v11_5 != v1_1) {
                        Object v11_16 = ((String) v11_5);
                        if (v11_16 == null) {
                            v0_4.a = 0;
                            v0_4.d = 2;
                            v11_5 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.o(v2_1, v0_4);
                            if (v11_5 != v1_1) {
                                Object v11_19 = ((String) v11_5);
                                if (v11_19 == null) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入了详情页");
                                    v0_4.d = 3;
                                    if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.N(4000, v0_4) == v1_1) {
                                        return v1_1;
                                    }
                                } else {
                                    StringBuilder v1_6 = new StringBuilder();
                                    v1_6.append(v11_19);
                                    v1_6.append("，准备重试");
                                    return new com.yunke.helper.newScript.core.StepResult$Retry(v1_6.toString());
                                }
                            }
                        } else {
                            StringBuilder v1_4 = new StringBuilder();
                            v1_4.append(v11_16);
                            v1_4.append("，准备重试");
                            return new com.yunke.helper.newScript.core.StepResult$Retry(v1_4.toString());
                        }
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("没有内容");
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务未初始化");
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((String) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v11_5);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_5);
                    }
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object l0(com.yunke.common.net.entity.TaskEntity p6, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.dazhongdianping.a$q)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.a$q(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.a$q) p7);
            String v1_2 = ((com.yunke.helper.script.dazhongdianping.a$q) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$q) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v6_1 = p6.getWaterArmyConfig();
            if (v6_1 != null) {
                com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v6_2 = v6_1.getIsClockIn();
                if ((v6_2 != null) && (v6_2.intValue() == 1)) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备打卡商户");
                    v0_2.c = 1;
                    v7_1 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.m(v0_2);
                    if (v7_1 != v1_1) {
                        Object v7_4 = ((String) v7_1);
                        if (v7_4 == null) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("打卡商户完成");
                        } else {
                            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v6_12 = com.yunke.helper.script.Script.a.n();
                            String v0_4 = new StringBuilder();
                            v0_4.append("打卡失败：");
                            v0_4.append(v7_4);
                            com.yunke.util.j.a(v6_12, v0_4.toString());
                            return v7_4;
                        }
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        return "";
    }

    private final Object m0(com.yunke.common.net.entity.TaskEntity p6, kotlin.coroutines.Continuation p7)
    {
        StringBuilder v0_2;
        if (!(p7 instanceof com.yunke.helper.script.dazhongdianping.a$r)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.a$r(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.a$r) p7);
            String v1_2 = ((com.yunke.helper.script.dazhongdianping.a$r) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$r) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v6_1 = p6.getWaterArmyConfig();
            if (v6_1 != null) {
                com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v6_2 = v6_1.getIsCollect();
                if ((v6_2 != null) && (v6_2.intValue() == 1)) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备收藏商户");
                    v0_2.c = 1;
                    v7_1 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.l(v0_2);
                    if (v7_1 != v1_1) {
                        Object v7_3 = ((String) v7_1);
                        if (v7_3 == null) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("收藏商户完成");
                            v0_2.c = 2;
                            if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.N(3000, v0_2) == v1_1) {
                                return v1_1;
                            }
                        } else {
                            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v6_13 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v0_4 = new StringBuilder();
                            v0_4.append("收藏失败：");
                            v0_4.append(v7_3);
                            com.yunke.util.j.a(v6_13, v0_4.toString());
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object n0(com.yunke.common.net.entity.TaskEntity p6, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.dazhongdianping.a$s)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.a$s(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.a$s) p7);
            String v1_2 = ((com.yunke.helper.script.dazhongdianping.a$s) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$s) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Object v7_2 = p6.getWaterArmyConfig();
            if (v7_2 != null) {
                Object v7_3 = v7_2.getIsComment();
                if ((v7_3 != null) && (v7_3.intValue() == 1)) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备写评价");
                    v0_2.c = 1;
                    v7_1 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.J(p6, v0_2);
                    if (v7_1 != v1_1) {
                        Object v7_9 = ((String) v7_1);
                        if (v7_9 == null) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("写评价流程完成");
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils v6_6 = com.yunke.helper.script.Script.a.n();
                            String v0_4 = new StringBuilder();
                            v0_4.append("写评价失败：");
                            v0_4.append(v7_9);
                            com.yunke.util.j.a(v6_6, v0_4.toString());
                            return v7_9;
                        }
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        return "";
    }

    private final Object o0(kotlin.coroutines.Continuation p12)
    {
        String v0_9;
        if (!(p12 instanceof com.yunke.helper.script.dazhongdianping.a$t)) {
            v0_9 = new com.yunke.helper.script.dazhongdianping.a$t(this, p12);
        } else {
            v0_9 = ((com.yunke.helper.script.dazhongdianping.a$t) p12);
            String v1_5 = ((com.yunke.helper.script.dazhongdianping.a$t) p12).e;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$t) p12).e = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v2_12;
        Object v12_4 = v0_9.c;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.core.StepResult$Success v2_1 = v0_9.e;
        if (v2_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_4);
            Object v12_11 = this.h;
            if (v12_11 != null) {
                com.yunke.helper.newScript.core.StepResult$Success v2_2 = v12_11.getWaterArmyConfig();
                if (v2_2 != null) {
                    com.yunke.helper.newScript.core.StepResult$Success v2_3 = v2_2.getIsQuestion();
                    if ((v2_3 != null) && (v2_3.intValue() == 1)) {
                        Object v12_13;
                        Object v12_12 = v12_11.getWaterArmyConfig();
                        if (v12_12 == null) {
                            v12_13 = 0;
                        } else {
                            v12_13 = v12_12.getQuestionContent();
                        }
                        if ((v12_13 != null) && (!kotlin.text.StringsKt.isBlank(v12_13))) {
                            com.yunke.helper.newScript.core.StepResult$Success v2_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("写评价").w0(1);
                            v0_9.a = this;
                            v0_9.b = v12_13;
                            v0_9.e = 1;
                            com.yunke.helper.newScript.core.StepResult$Success v2_11 = v2_10.l0(2000, v0_9);
                            if (v2_11 != v1_3) {
                                v2_12 = v12_13;
                                v12_4 = v2_11;
                                if (((com.yunke.rpa.uni.UiObject) v12_4) != null) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("开始提问");
                                    v0_9.a = 0;
                                    v0_9.b = 0;
                                    v0_9.e = 3;
                                    v12_4 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.L(v2_12, v0_9);
                                    if (v12_4 == v1_3) {
                                        return v1_3;
                                    }
                                } else {
                                    com.yunke.rpa.api.By.a.f();
                                    v0_9.a = v2_12;
                                    v0_9.b = 0;
                                    v0_9.e = 2;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_9) != v1_3) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "在返回下");
                                    }
                                }
                                Object v12_7 = ((String) v12_4);
                                if ((v12_7 == null) || (v12_7.length() <= 0)) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("问答筛选完成");
                                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                                } else {
                                    String v0_5 = com.yunke.helper.script.Script.a.n();
                                    String v1_2 = new StringBuilder();
                                    v1_2.append("问答筛选失败：");
                                    v1_2.append(v12_7);
                                    com.yunke.util.j.a(v0_5, v1_2.toString());
                                    return new com.yunke.helper.newScript.core.StepResult$Failed(v12_7);
                                }
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "跳过问答筛选");
                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                        }
                    }
                }
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务未初始化");
            }
        } else {
            if (v2_1 == 1) {
                v2_12 = ((String) v0_9.b);
                kotlin.ResultKt.throwOnFailure(v12_4);
            } else {
                if (v2_1 == 2) {
                    v2_12 = ((String) v0_9.a);
                    kotlin.ResultKt.throwOnFailure(v12_4);
                } else {
                    if (v2_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v12_4);
                    }
                }
            }
        }
    }

    private final Object p0(com.yunke.common.net.entity.TaskEntity p6, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.dazhongdianping.a$u)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.a$u(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.a$u) p7);
            String v1_2 = ((com.yunke.helper.script.dazhongdianping.a$u) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$u) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v6_1 = p6.getWaterArmyConfig();
            if (v6_1 != null) {
                com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v6_2 = v6_1.getIsForward();
                if ((v6_2 != null) && (v6_2.intValue() == 1)) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备分享");
                    v0_2.c = 1;
                    v7_1 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.M(v0_2);
                    if (v7_1 != v1_1) {
                        Object v7_4 = ((String) v7_1);
                        if (v7_4 == null) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("分享流程完成");
                        } else {
                            com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript v6_12 = com.yunke.helper.script.Script.a.n();
                            String v0_4 = new StringBuilder();
                            v0_4.append("分享：");
                            v0_4.append(v7_4);
                            com.yunke.util.j.a(v6_12, v0_4.toString());
                            return v7_4;
                        }
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        return "";
    }

    protected Object A(kotlin.coroutines.Continuation p5)
    {
        void v0_4;
        if (!(p5 instanceof com.yunke.helper.script.dazhongdianping.a$o)) {
            v0_4 = new com.yunke.helper.script.dazhongdianping.a$o(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.script.dazhongdianping.a$o) p5);
            Object v1_2 = ((com.yunke.helper.script.dazhongdianping.a$o) p5).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$o) p5).d = (v1_2 - -2147483648);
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
                v0_2 = ((com.yunke.helper.script.dazhongdianping.a) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.i();
        v0_2.i0();
        return kotlin.Unit.INSTANCE;
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化任务数据", new com.yunke.helper.script.dazhongdianping.a$a(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("启动大众点评并进入首页", new com.yunke.helper.script.dazhongdianping.a$b(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("获取登录信息", new com.yunke.helper.script.dazhongdianping.a$c(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("进入搜索页", new com.yunke.helper.script.dazhongdianping.a$d(this, 0), 0, 3, 0, 0, 52, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("搜索目标商户", new com.yunke.helper.script.dazhongdianping.a$e(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("执行互动操作", new com.yunke.helper.script.dazhongdianping.a$f(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("执行提问", new com.yunke.helper.script.dazhongdianping.a$g(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v8_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic;
        v8_1("执行问答筛选", new com.yunke.helper.script.dazhongdianping.a$h(this, 0), 0, 0, 0, 0, 60, 0);
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic[] {v1_1, v8_1}));
    }

    protected java.util.List t()
    {
        return com.yunke.helper.script.dazhongdianping.DZDPNodes.a.a();
    }

    protected String v()
    {
        return this.g;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.dazhongdianping.a$n v0_2;
        if (!(p9 instanceof com.yunke.helper.script.dazhongdianping.a$n)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.a$n(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.a$n) p9);
            Object v1_2 = ((com.yunke.helper.script.dazhongdianping.a$n) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.a$n) p9).e = (v1_2 - -2147483648);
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
                String v2_2 = this.j0(p8);
                v0_2.a = this;
                v0_2.b = p8;
                v0_2.e = 1;
                if (this.h0(v9_5, v2_2, v0_2) != v1_1) {
                    v2_3 = this;
                    if (!android.text.TextUtils.isEmpty(v2_3.j0(p8))) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        String v9_7 = v2_3.i;
                        v0_2.a = 0;
                        v0_2.b = 0;
                        v0_2.e = 2;
                        if (com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a.j(v9_7, "task_water_army_dazhong", "", v0_2) == v1_1) {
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
                v2_3 = ((com.yunke.helper.script.dazhongdianping.a) v0_2.a);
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
