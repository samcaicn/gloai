package com.yunke.helper.script.bilibili;
public final class BiliBiliSocialMediaScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int l = 8;
    private final String e;
    private final com.yunke.repository.db.table.AppInstanceModel f;
    private final String g;
    private com.yunke.common.net.entity.TaskEntity h;
    private String i;
    private String j;
    private String k;

    static BiliBiliSocialMediaScript()
    {
        return;
    }

    public BiliBiliSocialMediaScript(String p2, com.yunke.repository.db.table.AppInstanceModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskConfig");
        this.e = p2;
        this.f = p3;
        this.g = "哔哩哔哩社媒互动任务";
        this.i = "";
        this.j = "";
        this.k = "";
        return;
    }

    public synthetic BiliBiliSocialMediaScript(String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    private final Object A0(String p1, kotlin.coroutines.Continuation p2)
    {
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object O(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.g0(p1);
    }

    public static final synthetic Object P(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.i0(p1);
    }

    public static final synthetic Object R(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j0(p1);
    }

    public static final synthetic Object S(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.k0(p1);
    }

    public static final synthetic Object T(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l0(p1);
    }

    public static final synthetic Object U(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.m0(p1);
    }

    public static final synthetic Object V(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.n0(p1, p2);
    }

    public static final synthetic Object W(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.o0(p1);
    }

    public static final synthetic Object X(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.p0(p1);
    }

    public static final synthetic Object Y(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.q0(p1, p2, p3);
    }

    public static final synthetic Object Z(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u0(p1);
    }

    public static final synthetic Object a0(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.v0(p1, p2);
    }

    public static final synthetic Object b0(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.w0(p1, p2);
    }

    public static final synthetic Object c0(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.x0(p1, p2);
    }

    public static final synthetic Object d0(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.y0(p1, p2);
    }

    public static final synthetic Object e0(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.z0(p1, p2);
    }

    public static final synthetic Object f0(com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.A0(p1, p2);
    }

    private final Object g0(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$j)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$j(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$j) p9);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$j) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$j) p9).c = (v1_2 - -2147483648);
            }
        }
        Object v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入投稿页...");
            Object v9_4 = this.h;
            if (v9_4 != null) {
                Object v9_5 = v9_4.getWaterArmyConfig();
                if ((v9_5 == null) || (v9_5.getSubjectType() != 2)) {
                    v0_2.c = 1;
                    if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.w(3000, v0_2) != v1_1) {
                        v0_2.c = 2;
                        v9_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.x(v0_2);
                        if (v9_1 != v1_1) {
                            if (v9_1 == null) {
                                v0_2.c = 3;
                                if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.w(1000, v0_2) == v1_1) {
                                    return v1_1;
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$Retry("未找到投稿作品页，准备重试");
                            }
                        }
                    }
                } else {
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务未初始化");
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
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object h0(kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$k)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$k(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$k) p6);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$k) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$k) p6).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入搜索页...");
            v0_2.c = 1;
            v6_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.a(v0_2);
            if (v6_1 != v1_1) {
                if (v6_1 == null) {
                    v0_2.c = 2;
                    if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.w(1000, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Retry("未进入搜索页，准备重试");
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

    private final Object i0(kotlin.coroutines.Continuation p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$l)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$l(this, p5);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$l) p5);
            StringBuilder v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$l) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$l) p5).c = (v1_2 - -2147483648);
            }
        }
        Boolean v5_1 = v0_2.a;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备关注UP主");
            v0_2.c = 1;
            v5_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.d(v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        Boolean v5_7 = ((String) v5_1);
        if (v5_7 == null) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("关注UP主完成");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            String v0_6 = com.yunke.helper.script.Script.a.n();
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("关注UP主失败或已关注：");
            v1_4.append(v5_7);
            com.yunke.util.j.a(v0_6, v1_4.toString());
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final Object j0(kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$m)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$m(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$m) p6);
            StringBuilder v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$m) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$m) p6).d = (v1_2 - -2147483648);
            }
        }
        String v0_3;
        String v2_1;
        com.yunke.helper.newScript.core.StepResult$Success v6_1 = v0_2.b;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            v0_2.a = this;
            v0_2.d = 1;
            v6_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.k(v0_2);
            if (v6_1 != v1_1) {
                v2_1 = this;
                if (!((Boolean) v6_1).booleanValue()) {
                    v0_2.a = v2_1;
                    v0_2.d = 2;
                    v6_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.f(v0_2);
                    if (v6_1 != v1_1) {
                        v0_3 = v2_1;
                    } else {
                        return v1_1;
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("当前账号未登录");
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v6_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_3 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v6_1);
                }
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v6_10 = ((String) v6_1);
        if (!android.text.TextUtils.isEmpty(v6_10)) {
            v0_3.j = v6_10;
            com.yunke.helper.newScript.core.StepResult$Success v6_12 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            String v0_7 = v0_3.j;
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("当前登录账号：");
            v1_5.append(v0_7);
            v6_12.f(v1_5.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("没找到个人信息");
        }
    }

    private final Object k0(kotlin.coroutines.Continuation p6)
    {
        if (this.e.length() != 0) {
            com.yunke.helper.newScript.core.StepResult$Success v6_1 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(this.e, com.yunke.common.net.entity.TaskEntity));
            if (v6_1 != null) {
                boolean v1_1 = com.yunke.helper.script.Script.a.n();
                String v2_0 = this.e;
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("实体---");
                v3_1.append(v2_0);
                com.yunke.util.j.a(v1_1, v3_1.toString());
                boolean v1_2 = v6_1.getWaterArmyConfig();
                if (v1_2) {
                    if (!android.text.TextUtils.isEmpty(v1_2.getSubjectContent())) {
                        this.h = v6_1;
                        com.yunke.helper.newScript.core.StepResult$Success v6_3 = v6_1.getTaskKey();
                        if (v6_3 == null) {
                            v6_3 = "";
                        }
                        this.i = v6_3;
                        return com.yunke.helper.newScript.core.StepResult$Success.b;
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

    private final Object l0(kotlin.coroutines.Continuation p15)
    {
        String v0_7;
        if (!(p15 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$n)) {
            v0_7 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$n(this, p15);
        } else {
            v0_7 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$n) p15);
            int v1_3 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$n) p15).l;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$n) p15).l = (v1_3 - -2147483648);
            }
        }
        Object v6_5;
        int v2_16;
        int v2_14;
        String v8_0;
        String v8_1;
        int v1_2;
        String v5_4;
        String v9_7;
        Object v6_2;
        String v5_3;
        String v8_3;
        com.yunke.helper.newScript.core.StepResult$Failed v7_5;
        int v2_0;
        Object v6_1;
        com.yunke.helper.newScript.core.StepResult$Failed v7_4;
        StringBuilder v10_1;
        int v2_1;
        Object v6_0;
        boolean v11_0;
        String v15_11;
        String v0_3;
        String v5_2;
        int v2_3;
        String v15_1 = v0_7.j;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_0 = 1;
        String v4 = "失败";
        switch (v0_7.l) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_1);
                v0_7.a = this;
                v0_7.l = 1;
                if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.w(3500, v0_7) != v1_1) {
                    v2_16 = this;
                    String v15_21 = v2_16.h;
                    if (v15_21 != null) {
                        v0_7.a = v2_16;
                        v0_7.b = v15_21;
                        v0_7.l = 2;
                        String v5_21 = v2_16.i0(v0_7);
                        if (v5_21 != v1_1) {
                            v6_5 = v2_16;
                            v2_14 = v15_21;
                            v15_1 = v5_21;
                            String v15_3 = ((Boolean) v15_1).booleanValue();
                            v0_7.a = v6_5;
                            v0_7.b = v2_14;
                            v0_7.e = v15_3;
                            v0_7.l = 3;
                            String v5_1 = v6_5.y0(v2_14, v0_7);
                            if (v5_1 != v1_1) {
                                v2_0 = v15_3;
                                v15_1 = v5_1;
                                v5_2 = v2_14;
                                String v15_5 = ((Boolean) v15_1).booleanValue();
                                v0_7.a = v6_5;
                                v0_7.b = v5_2;
                                v0_7.e = v2_0;
                                v0_7.f = v15_5;
                                v0_7.l = 4;
                                com.yunke.helper.newScript.core.StepResult$Failed v7_1 = v6_5.z0(v5_2, v0_7);
                                if (v7_1 != v1_1) {
                                    v8_0 = v6_5;
                                    v6_0 = v5_2;
                                    v5_3 = v15_5;
                                    v15_1 = v7_1;
                                    String v15_7 = ((Boolean) v15_1).booleanValue();
                                    v0_7.a = v8_0;
                                    v0_7.b = v6_0;
                                    v0_7.e = v2_0;
                                    v0_7.f = v5_3;
                                    v0_7.g = v15_7;
                                    v0_7.l = 5;
                                    com.yunke.helper.newScript.core.StepResult$Failed v7_3 = v8_0.v0(v6_0, v0_7);
                                    if (v7_3 != v1_1) {
                                        v2_1 = v15_7;
                                        v15_1 = v7_3;
                                        v7_4 = v6_0;
                                        v6_1 = v2_0;
                                        String v15_9 = ((Boolean) v15_1).booleanValue();
                                        v0_7.a = v8_0;
                                        v0_7.b = v7_4;
                                        v0_7.e = v6_1;
                                        v0_7.f = v5_3;
                                        v0_7.g = v2_1;
                                        v0_7.h = v15_9;
                                        v0_7.l = 6;
                                        String v9_1 = v8_0.x0(v7_4, v0_7);
                                        if (v9_1 != v1_1) {
                                            v11_0 = v8_0;
                                            v8_1 = v7_4;
                                            v7_5 = v6_1;
                                            v6_2 = v5_3;
                                            v5_4 = v2_1;
                                            v2_3 = v15_9;
                                            v15_1 = v9_1;
                                            v10_1 = ((String) v15_1);
                                            v15_11 = new kotlin.jvm.internal.Ref$ObjectRef();
                                            v15_11.element = "未执行";
                                            if ((!android.text.TextUtils.isEmpty(v10_1)) && (kotlin.jvm.internal.Intrinsics.areEqual(v10_1, "找到了转正弹窗"))) {
                                                String v12_0;
                                                String v8_5 = new StringBuilder();
                                                v8_5.append("关注：");
                                                if (v7_5 == null) {
                                                    v12_0 = "失败";
                                                } else {
                                                    v12_0 = "成功";
                                                }
                                                String v12_2;
                                                v8_5.append(v12_0);
                                                v8_5.append("；点赞：");
                                                if (v6_2 == null) {
                                                    v12_2 = "失败";
                                                } else {
                                                    v12_2 = "成功";
                                                }
                                                String v12_4;
                                                v8_5.append(v12_2);
                                                v8_5.append("；收藏：");
                                                if (v2_3 == 0) {
                                                    v12_4 = "失败";
                                                } else {
                                                    v12_4 = "成功";
                                                }
                                                String v5_5;
                                                v8_5.append(v12_4);
                                                v8_5.append("；分享：");
                                                if (v5_4 == null) {
                                                    v5_5 = "失败";
                                                } else {
                                                    v5_5 = "成功";
                                                }
                                                String v5_11;
                                                v8_5.append(v5_5);
                                                v8_5.append("；评论：");
                                                if (!android.text.TextUtils.isEmpty(((CharSequence) v15_11.element))) {
                                                    v5_11 = ((String) v15_11.element);
                                                } else {
                                                    v5_11 = "成功";
                                                }
                                                v8_5.append(v5_11);
                                                v8_5.append("；弹幕：");
                                                if (android.text.TextUtils.isEmpty(v10_1)) {
                                                    v10_1 = "成功";
                                                }
                                                v8_5.append(v10_1);
                                                String v5_14 = v8_5.toString();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_14, "StringBuilder().apply(builderAction).toString()");
                                                v11_0.k = v5_14;
                                                String v8_8 = com.yunke.helper.script.Script.a.n();
                                                String v9_10 = v11_0.k;
                                                StringBuilder v10_3 = new StringBuilder();
                                                v10_3.append("operationDetails==");
                                                v10_3.append(v9_10);
                                                com.yunke.util.j.a(v8_8, v10_3.toString());
                                                if ((v7_5 == null) && ((v6_2 == null) && ((v2_3 == 0) && (!android.text.TextUtils.isEmpty(((CharSequence) v15_11.element)))))) {
                                                    v3_0 = 0;
                                                }
                                                if ((v3_0 == 0) || (v11_0.i.length() <= 0)) {
                                                } else {
                                                    v0_7.a = v15_11;
                                                    v0_7.b = 0;
                                                    v0_7.c = 0;
                                                    v0_7.d = 0;
                                                    v0_7.i = v3_0;
                                                    v0_7.l = 8;
                                                    if (v11_0.A0(v5_14, v0_7) != v1_1) {
                                                        v0_3 = v15_11;
                                                        v1_2 = v3_0;
                                                        v15_11 = v0_3;
                                                        v3_0 = v1_2;
                                                    } else {
                                                        return v1_1;
                                                    }
                                                }
                                            } else {
                                                v0_7.a = v11_0;
                                                v0_7.b = v10_1;
                                                v0_7.c = v15_11;
                                                v0_7.d = v15_11;
                                                v0_7.e = v7_5;
                                                v0_7.f = v6_2;
                                                v0_7.g = v5_4;
                                                v0_7.h = v2_3;
                                                v0_7.l = 7;
                                                String v8_2 = v11_0.w0(v8_1, v0_7);
                                                if (v8_2 != v1_1) {
                                                    v9_7 = v15_11;
                                                    v15_1 = v8_2;
                                                    v8_3 = v9_7;
                                                    v8_3.element = v15_1;
                                                    v15_11 = v9_7;
                                                } else {
                                                    return v1_1;
                                                }
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                } else {
                                    return v1_1;
                                }
                            } else {
                                return v1_1;
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("任务未初始化");
                    }
                } else {
                    return v1_1;
                }
            case 1:
                v2_16 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript) v0_7.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 2:
                v2_14 = ((com.yunke.common.net.entity.TaskEntity) v0_7.b);
                String v5_18 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript) v0_7.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                v6_5 = v5_18;
                break;
            case 3:
                v2_0 = v0_7.e;
                v5_2 = ((com.yunke.common.net.entity.TaskEntity) v0_7.b);
                v6_5 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript) v0_7.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 4:
                int v2_12 = v0_7.f;
                String v5_15 = v0_7.e;
                v6_0 = ((com.yunke.common.net.entity.TaskEntity) v0_7.b);
                com.yunke.helper.newScript.core.StepResult$Failed v7_8 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript) v0_7.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                v5_3 = v2_12;
                v2_0 = v5_15;
                v8_0 = v7_8;
                break;
            case 5:
                v2_1 = v0_7.g;
                v5_3 = v0_7.f;
                v6_1 = v0_7.e;
                v7_4 = ((com.yunke.common.net.entity.TaskEntity) v0_7.b);
                v8_0 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript) v0_7.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 6:
                v2_3 = v0_7.h;
                v5_4 = v0_7.g;
                v6_2 = v0_7.f;
                v7_5 = v0_7.e;
                v8_1 = ((com.yunke.common.net.entity.TaskEntity) v0_7.b);
                String v9_14 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript) v0_7.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                v11_0 = v9_14;
                break;
            case 7:
                v2_3 = v0_7.h;
                v5_4 = v0_7.g;
                v6_2 = v0_7.f;
                v7_5 = v0_7.e;
                v8_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_7.d);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_7.c);
                v10_1 = ((String) v0_7.b);
                v11_0 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript) v0_7.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 8:
                v1_2 = v0_7.i;
                v0_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_7.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v3_0 == 0) {
            String v15_13 = ((String) v15_11.element);
            if (v15_13 != null) {
                v4 = v15_13;
            }
            return new com.yunke.helper.newScript.core.StepResult$Failed(v4);
        } else {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object m0(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$o)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$o(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$o) p9);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$o) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$o) p9).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            this.r0();
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动哔哩哔哩中，请稍等...");
            int v2_2 = this.f;
            v0_2.c = 1;
            if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.q(v2_2, v0_2) != v1_1) {
                v0_2.c = 2;
                if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.w(5000, v0_2) != v1_1) {
                    v0_2.c = 3;
                    v9_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.p(com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a, 0, v0_2, 1, 0);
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

    private final Object n0(com.yunke.common.net.entity.TaskEntity p11, kotlin.coroutines.Continuation p12)
    {
        java.util.Iterator v0_3;
        if (!(p12 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$r)) {
            v0_3 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$r(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$r) p12);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$r) p12).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$r) p12).g = (v1_2 - -2147483648);
            }
        }
        boolean v6_1;
        kotlin.jvm.internal.Ref$ObjectRef v2_8;
        kotlin.jvm.internal.Ref$ObjectRef v2_0;
        boolean v11_1;
        java.util.Iterator v0_1;
        Object v12_8;
        boolean v6_0;
        Object v12_1 = v0_3.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.jvm.internal.Ref$ObjectRef v2_1 = v0_3.g;
        if (v2_1 == null) {
            Object v12_4;
            kotlin.ResultKt.throwOnFailure(v12_1);
            Object v12_2 = this.s0(p11);
            if (v12_2 != null) {
                v12_4 = kotlin.collections.CollectionsKt.listOf(new Boolean[] {v12_2, kotlin.coroutines.jvm.internal.Boxing.boxBoolean((v12_2.booleanValue() ^ 1))}));
            } else {
                v12_4 = kotlin.collections.CollectionsKt.listOf(new Boolean[] {kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0)}));
            }
            v2_8 = new kotlin.jvm.internal.Ref$ObjectRef();
            v2_8.element = "没找到作品";
            v12_8 = kotlin.collections.CollectionsKt.distinct(v12_4).iterator();
            if (!v12_8.hasNext()) {
                return v2_8.element;
            } else {
                boolean v6_10 = ((Boolean) v12_8.next()).booleanValue();
                v0_3.a = p11;
                v0_3.b = v2_8;
                v0_3.c = v12_8;
                v0_3.d = v6_10;
                v0_3.g = 1;
                if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.C(v6_10, v0_3) != v1_1) {
                    v6_0 = p11;
                    v11_1 = v6_10;
                    int v8_1;
                    int v8_0 = v6_0.getWaterArmyConfig();
                    if (v8_0 == 0) {
                        v8_1 = 0;
                    } else {
                        v8_1 = v8_0.getPostIndex();
                    }
                    v0_3.a = v6_0;
                    v0_3.b = v2_8;
                    v0_3.c = v12_8;
                    v0_3.g = 2;
                    boolean v11_2 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.A(v11_1, v8_1, v0_3);
                    if (v11_2 != v1_1) {
                        v12_1 = v11_2;
                        p11 = v6_0;
                        v6_1 = v2_8;
                        v2_0 = v0_3;
                        v0_1 = v12_8;
                        Object v12_10 = ((String) v12_1);
                        if (v12_10 == null) {
                            return 0;
                        } else {
                            v6_1.element = v12_10;
                            v12_8 = v0_1;
                            v0_3 = v2_0;
                            v2_8 = v6_1;
                        }
                    }
                }
            }
        } else {
            if (v2_1 == 1) {
                v11_1 = v0_3.d;
                kotlin.jvm.internal.Ref$ObjectRef v2_11 = ((java.util.Iterator) v0_3.c);
                boolean v6_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_3.b);
                Object v7_3 = ((com.yunke.common.net.entity.TaskEntity) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                v12_8 = v2_11;
                v2_8 = v6_4;
                v6_0 = v7_3;
            } else {
                if (v2_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    boolean v11_6 = ((java.util.Iterator) v0_3.c);
                    kotlin.jvm.internal.Ref$ObjectRef v2_13 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_3.b);
                    boolean v6_6 = ((com.yunke.common.net.entity.TaskEntity) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                    v0_1 = v11_6;
                    p11 = v6_6;
                    v6_1 = v2_13;
                    v2_0 = v0_3;
                }
            }
        }
        return v1_1;
    }

    private final Object o0(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$s)) {
            v0_3 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$s(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$s) p8);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$s) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$s) p8).d = (v1_2 - -2147483648);
            }
        }
        int v2_6;
        int v8_11;
        int v8_4 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_4);
            int v8_5 = this.h;
            if (v8_5 != 0) {
                int v8_8;
                int v8_6 = v8_5.getWaterArmyConfig();
                if (v8_6 == 0) {
                    v8_8 = 0;
                } else {
                    int v8_7 = v8_6.getSubjectContent();
                    if (v8_7 == 0) {
                    } else {
                        v8_8 = kotlin.text.StringsKt.trim(v8_7).toString();
                    }
                }
                if (v8_8 == 0) {
                    v8_8 = "";
                }
                if (v8_8.length() != 0) {
                    int v2_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    long v5_1 = new StringBuilder();
                    v5_1.append("链接直达作品：");
                    v5_1.append(v8_8);
                    v2_3.f(v5_1.toString());
                    if (com.yunke.helper.utils.AppUtils.a.q(v8_8)) {
                        v8_11 = 0;
                        if (v8_11 >= 8) {
                            return new com.yunke.helper.newScript.core.StepResult$Retry("未进入作品详情页，准备重试");
                        } else {
                            v0_3.a = v8_11;
                            v0_3.d = 1;
                            if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.w(1500, v0_3) != v1_1) {
                                v2_6 = v8_11;
                                v0_3.a = v2_6;
                                v0_3.d = 2;
                                v8_4 = com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.access$isContentDetailPage(v0_3);
                                if (v8_4 == v1_1) {
                                }
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Retry("拉起B站失败（B站未安装或链接格式不支持），准备重试");
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("链接为空");
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务未初始化");
            }
        } else {
            if (v2_0 == 1) {
                v2_6 = v0_3.a;
                kotlin.ResultKt.throwOnFailure(v8_4);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_6 = v0_3.a;
                    kotlin.ResultKt.throwOnFailure(v8_4);
                    if (!((Boolean) v8_4).booleanValue()) {
                        v8_11 = (v2_6 + 1);
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("已进入作品详情页");
                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                    }
                }
            }
        }
        return v1_1;
    }

    private final Object p0(kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.newScript.core.StepResult$Retry v0_2;
        if (!(p6 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$t)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$t(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$t) p6);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$t) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$t) p6).c = (v1_2 - -2147483648);
            }
        }
        String v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            String v6_2 = this.h;
            if (v6_2 != null) {
                long v2_1 = v6_2.getWaterArmyConfig();
                if ((v2_1 == 0) || (v2_1.getSubjectType() != 2)) {
                    v0_2.c = 2;
                    v6_1 = this.n0(v6_2, v0_2);
                    if (v6_1 != v1_1) {
                        String v6_9 = ((String) v6_1);
                        if (!android.text.TextUtils.isEmpty(v6_9)) {
                            if (v6_9 == null) {
                                v6_9 = "没找到作品，准备重试";
                            }
                            return new com.yunke.helper.newScript.core.StepResult$Retry(v6_9);
                        } else {
                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                        }
                    }
                } else {
                    v0_2.c = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                    }
                }
                return v1_1;
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务未初始化");
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v6_1);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v6_1);
                }
            }
        }
    }

    private final Object q0(String p4, String p5, kotlin.coroutines.Continuation p6)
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

    private final void r0()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final Boolean s0(com.yunke.common.net.entity.TaskEntity p5)
    {
        String v0_1 = new StringBuilder();
        int v1_3 = p5.getTaskName();
        int v2_0 = "";
        if (v1_3 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "taskConfig.taskName ?: \"\"");
        } else {
            v1_3 = "";
        }
        v0_1.append(v1_3);
        int v1_0 = p5.getTitle();
        if (v1_0 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "taskConfig.title ?: \"\"");
        } else {
            v1_0 = "";
        }
        v0_1.append(v1_0);
        int v1_1 = p5.getRemark();
        if (v1_1 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "taskConfig.remark ?: \"\"");
        } else {
            v1_1 = "";
        }
        v0_1.append(v1_1);
        int v1_2 = p5.getCondition();
        if (v1_2 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "taskConfig.condition ?: \"\"");
        } else {
            v1_2 = "";
        }
        v0_1.append(v1_2);
        Boolean v5_1 = p5.getContent();
        if (v5_1 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "taskConfig.content ?: \"\"");
            v2_0 = v5_1;
        }
        v0_1.append(v2_0);
        Boolean v5_2 = v0_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "StringBuilder().apply(builderAction).toString()");
        if ((!kotlin.text.StringsKt.contains$default(v5_2, "图文", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v5_2, "图片", 0, 2, 0))) {
            if (!kotlin.text.StringsKt.contains$default(v5_2, "视频", 0, 2, 0)) {
                return 0;
            } else {
                return Boolean.TRUE;
            }
        } else {
            return Boolean.FALSE;
        }
    }

    private final String t0(com.yunke.helper.newScript.core.ScriptResult p2)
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

    private final Object u0(kotlin.coroutines.Continuation p14)
    {
        String v0_10;
        if (!(p14 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$u)) {
            v0_10 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$u(this, p14);
        } else {
            v0_10 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$u) p14);
            int v1_17 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$u) p14).e;
            if ((v1_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$u) p14).e = (v1_17 - -2147483648);
            }
        }
        com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$u v4 = v0_10;
        int v1_16;
        com.yunke.rpa.uni.UiObject v5_1;
        int v11;
        int v1_1;
        Object v14_7 = v4.c;
        String v0_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_7);
                Object v14_23 = this.h;
                if (v14_23 != null) {
                    int v1_19;
                    int v1_18 = v14_23.getWaterArmyConfig();
                    if (v1_18 == 0) {
                        v1_19 = 0;
                    } else {
                        v1_19 = v1_18.getSubjectContent();
                    }
                    if (v1_19 != 0) {
                        Object v14_26;
                        Object v14_24 = v14_23.getWaterArmyConfig();
                        if ((v14_24 == null) || (v14_24.getSubjectType() != 2)) {
                            v14_26 = 1;
                        } else {
                            v14_26 = 2;
                        }
                        v4.a = v1_19;
                        v4.b = v14_26;
                        v4.e = 1;
                        com.yunke.rpa.uni.UiObject v5_3 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.h(v1_19, v14_26, v4);
                        if (v5_3 != v0_3) {
                            v1_16 = v14_26;
                            v14_7 = v5_3;
                            v5_1 = v1_19;
                            Object v14_27 = ((String) v14_7);
                            if (v14_27 == null) {
                                if (v1_16 != 2) {
                                    Object v14_31 = com.yunke.rpa.api.By.a.X("tv.danmaku.bili:id/tab_title").n0("用户").w0(1);
                                    v4.a = v5_1;
                                    v4.e = 3;
                                    v14_7 = v14_31.l0(1000, v4);
                                    if (v14_7 != v0_3) {
                                        v11 = v5_1;
                                        int v1_25 = ((com.yunke.rpa.uni.UiObject) v14_7);
                                        if (v1_25 == 0) {
                                            Object v14_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                            int v1_3 = new StringBuilder();
                                            v1_3.append("开始查找用户：");
                                            v1_3.append(v11);
                                            v14_5.f(v1_3.toString());
                                            v4.a = 0;
                                            v4.e = 6;
                                            v14_7 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.c(v11, v4);
                                            if (v14_7 != v0_3) {
                                                Object v14_8 = ((String) v14_7);
                                                if (v14_8 == null) {
                                                    v4.e = 7;
                                                    if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.w(3000, v4) != v0_3) {
                                                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                    } else {
                                                        return v0_3;
                                                    }
                                                } else {
                                                    int v1_8 = new StringBuilder();
                                                    v1_8.append(v14_8);
                                                    v1_8.append("，准备重试");
                                                    return new com.yunke.helper.newScript.core.StepResult$Retry(v1_8.toString());
                                                }
                                            } else {
                                                return v0_3;
                                            }
                                        } else {
                                            v4.a = v11;
                                            v4.e = 4;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_25, 0, 0, v4, 2, 0) != v0_3) {
                                                v1_1 = v11;
                                                v4.a = v1_1;
                                                v4.e = 5;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_3) {
                                                    v11 = v1_1;
                                                } else {
                                                    return v0_3;
                                                }
                                            } else {
                                                return v0_3;
                                            }
                                        }
                                    } else {
                                        return v0_3;
                                    }
                                } else {
                                    v4.a = 0;
                                    v4.e = 2;
                                    if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.w(3000, v4) != v0_3) {
                                    } else {
                                        return v0_3;
                                    }
                                }
                            } else {
                                int v1_10 = new StringBuilder();
                                v1_10.append(v14_27);
                                v1_10.append("，准备重试");
                                return new com.yunke.helper.newScript.core.StepResult$Retry(v1_10.toString());
                            }
                        } else {
                            return v0_3;
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("没有内容");
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("任务未初始化");
                }
            case 1:
                v1_16 = v4.b;
                v5_1 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 3:
                int v1_15 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                v11 = v1_15;
                break;
            case 4:
                v1_1 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 5:
                v1_1 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v14_7);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object v0(com.yunke.common.net.entity.TaskEntity p5, kotlin.coroutines.Continuation p6)
    {
        StringBuilder v0_2;
        if (!(p6 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$v)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$v(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$v) p6);
            String v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$v) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$v) p6).c = (v1_2 - -2147483648);
            }
        }
        Object v6_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v5_1 = p5.getWaterArmyConfig();
            if (v5_1 != null) {
                com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v5_2 = v5_1.getIsCollect();
                if ((v5_2 != null) && (v5_2.intValue() == 1)) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备收藏作品");
                    v0_2.c = 1;
                    v6_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.b(v0_2);
                    if (v6_1 != v1_1) {
                        Object v6_4 = ((String) v6_1);
                        if (v6_4 == null) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("收藏作品完成");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        } else {
                            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v5_14 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v0_4 = new StringBuilder();
                            v0_4.append("收藏失败：");
                            v0_4.append(v6_4);
                            com.yunke.util.j.a(v5_14, v0_4.toString());
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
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
    }

    private final Object w0(com.yunke.common.net.entity.TaskEntity p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$w v0_2;
        if (!(p10 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$w)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$w(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$w) p10);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$w) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$w) p10).d = (v1_2 - -2147483648);
            }
        }
        Object v10_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Object v10_2 = p9.getWaterArmyConfig();
            if (v10_2 != null) {
                Object v10_3 = v10_2.getIsComment();
                if ((v10_3 != null) && (v10_3.intValue() == 1)) {
                    Object v10_6;
                    Object v10_5 = p9.getWaterArmyConfig();
                    if (v10_5 == null) {
                        v10_6 = 0;
                    } else {
                        v10_6 = v10_5.getCommentContent();
                    }
                    if (!android.text.TextUtils.isEmpty(v10_6)) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备评论作品");
                        v0_2.a = p9;
                        v0_2.d = 1;
                        v10_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.n(v0_2);
                        if (v10_1 != v1_1) {
                            Object v10_11 = ((String) v10_1);
                            if (v10_11 == null) {
                                String v9_4;
                                String v9_3 = p9.getWaterArmyConfig();
                                if (v9_3 == null) {
                                    v9_4 = 0;
                                } else {
                                    v9_4 = v9_3.getCommentContent();
                                }
                                if (v9_4 == null) {
                                    v9_4 = "";
                                }
                                v0_2.a = 0;
                                v0_2.d = 2;
                                v10_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.u(v9_4, v0_2);
                                if (v10_1 != v1_1) {
                                    Object v10_13 = ((String) v10_1);
                                    if (v10_13 == null) {
                                        v0_2.d = 3;
                                        v10_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.i(v0_2);
                                        if (v10_1 != v1_1) {
                                            Object v10_15 = ((String) v10_1);
                                            if (v10_15 == null) {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("评论作品完成");
                                            } else {
                                                return v10_15;
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    } else {
                                        return v10_13;
                                    }
                                }
                            } else {
                                return v10_11;
                            }
                        }
                    } else {
                        return "没有评论内容";
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p9 = ((com.yunke.common.net.entity.TaskEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    }
                }
            }
        }
        return "";
    }

    private final Object x0(com.yunke.common.net.entity.TaskEntity p8, kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$x)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$x(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$x) p9);
            String v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$x) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$x) p9).c = (v1_2 - -2147483648);
            }
        }
        Object v9_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Object v9_2 = p8.getWaterArmyConfig();
            if (v9_2 != null) {
                Object v9_3 = v9_2.getIsDanmu();
                if ((v9_3 != null) && (v9_3.intValue() == 1)) {
                    Object v9_6;
                    Object v9_5 = p8.getWaterArmyConfig();
                    String v2_1 = 0;
                    if (v9_5 == null) {
                        v9_6 = 0;
                    } else {
                        v9_6 = v9_5.getDanmuContent();
                    }
                    if (!android.text.TextUtils.isEmpty(v9_6)) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送弹幕");
                        com.yunke.common.net.entity.WaterArmyConfigEntity v8_1 = p8.getWaterArmyConfig();
                        if (v8_1 != null) {
                            v2_1 = v8_1.getDanmuContent();
                        }
                        if (v2_1 == null) {
                            v2_1 = "";
                        }
                        v0_2.c = 1;
                        v9_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.t(v2_1, v0_2);
                        if (v9_1 != v1_1) {
                            Object v9_11 = ((String) v9_1);
                            if (v9_11 == null) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("弹幕发送完成");
                                v0_2.c = 2;
                                if (kotlinx.coroutines.DelayKt.delay(3000, v0_2) == v1_1) {
                                    return v1_1;
                                }
                            } else {
                                com.yunke.common.net.entity.WaterArmyConfigEntity v8_8 = com.yunke.helper.script.Script.a.n();
                                String v0_4 = new StringBuilder();
                                v0_4.append("sendDMBase=");
                                v0_4.append(v9_11);
                                com.yunke.util.j.a(v8_8, v0_4.toString());
                                return v9_11;
                            }
                        }
                    } else {
                        return "没有弹幕内容";
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        return "";
    }

    private final Object y0(com.yunke.common.net.entity.TaskEntity p5, kotlin.coroutines.Continuation p6)
    {
        StringBuilder v0_2;
        if (!(p6 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$y)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$y(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$y) p6);
            String v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$y) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$y) p6).c = (v1_2 - -2147483648);
            }
        }
        Object v6_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v5_1 = p5.getWaterArmyConfig();
            if (v5_1 != null) {
                com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v5_2 = v5_1.getIsLike();
                if ((v5_2 != null) && (v5_2.intValue() == 1)) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备点赞作品");
                    v0_2.c = 1;
                    v6_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.l(v0_2);
                    if (v6_1 != v1_1) {
                        Object v6_4 = ((String) v6_1);
                        if (v6_4 == null) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("点赞作品完成");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        } else {
                            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v5_14 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v0_4 = new StringBuilder();
                            v0_4.append("点赞失败：");
                            v0_4.append(v6_4);
                            com.yunke.util.j.a(v5_14, v0_4.toString());
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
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
    }

    private final Object z0(com.yunke.common.net.entity.TaskEntity p5, kotlin.coroutines.Continuation p6)
    {
        StringBuilder v0_2;
        if (!(p6 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$z)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$z(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$z) p6);
            String v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$z) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$z) p6).c = (v1_2 - -2147483648);
            }
        }
        Object v6_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v5_1 = p5.getWaterArmyConfig();
            if (v5_1 != null) {
                com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v5_2 = v5_1.getIsForward();
                if ((v5_2 != null) && (v5_2.intValue() == 1)) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备分享作品");
                    v0_2.c = 1;
                    v6_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.v(v0_2);
                    if (v6_1 != v1_1) {
                        Object v6_4 = ((String) v6_1);
                        if (v6_4 == null) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("分享作品完成");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        } else {
                            com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript v5_14 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v0_4 = new StringBuilder();
                            v0_4.append("分享失败：");
                            v0_4.append(v6_4);
                            com.yunke.util.j.a(v5_14, v0_4.toString());
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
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
    }

    protected Object A(kotlin.coroutines.Continuation p5)
    {
        void v0_4;
        if (!(p5 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$q)) {
            v0_4 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$q(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$q) p5);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$q) p5).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$q) p5).d = (v1_2 - -2147483648);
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
                v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        v0_2.r0();
        return kotlin.Unit.INSTANCE;
    }

    protected java.util.List m()
    {
        java.util.List v0_13;
        java.util.List v0_19 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(this.e, com.yunke.common.net.entity.TaskEntity));
        java.util.List v2_0 = 0;
        if (v0_19 != null) {
            java.util.List v0_4 = v0_19.getWaterArmyConfig();
            if ((v0_4 != null) && (v0_4.getSubjectType() == 2)) {
                v2_0 = 1;
            }
        }
        v0_13 = kotlin.Result.constructor-impl(Boolean.valueOf(v2_0));
        if (kotlin.Result.isFailure-impl(v0_13)) {
            v0_13 = Boolean.FALSE;
        }
        java.util.List v0_6;
        java.util.List v0_17 = ((Boolean) v0_13).booleanValue();
        java.util.List v2_6 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic[] {new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化任务数据", new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$a(this, 0), 0, 0, 0, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("启动哔哩哔哩并进入首页", new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$b(this, 0), 0, 0, 0, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("获取登录信息", new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$c(this, 0), 0, 0, 0, 0, 60, 0)}));
        java.util.List v3_4 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic("执行互动操作", new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$d(this, 0), 0, 0, 0, 0, 60, 0));
        if (v0_17 == null) {
            v0_6 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic[] {new com.yunke.helper.newScript.core.ScriptStep$Logic("进入搜索页", new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$f(this, 0), 0, 3, 0, 0, 52, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("搜索目标账号", new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$g(this, 0), 0, 0, 0, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("进入投稿页", new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$h(this, 0), 0, 3, 0, 0, 52, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("打开目标作品", new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$i(this, 0), 0, 3, 0, 0, 52, 0)}));
        } else {
            v0_6 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic("链接直达作品", new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$e(this, 0), 0, 3, 0, 0, 52, 0));
        }
        return kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.plus(v2_6, v0_6), v3_4);
    }

    protected java.util.List t()
    {
        return com.yunke.helper.script.bilibili.BiliBiliNodes.a.a();
    }

    protected String v()
    {
        return this.g;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$p v0_2;
        if (!(p9 instanceof com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$p)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$p(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$p) p9);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$p) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript$p) p9).e = (v1_2 - -2147483648);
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
                String v2_2 = this.t0(p8);
                v0_2.a = this;
                v0_2.b = p8;
                v0_2.e = 1;
                if (this.q0(v9_5, v2_2, v0_2) != v1_1) {
                    v2_3 = this;
                    if (!android.text.TextUtils.isEmpty(v2_3.t0(p8))) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        String v9_7 = v2_3.i;
                        v0_2.a = 0;
                        v0_2.b = 0;
                        v0_2.e = 2;
                        if (com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a.j(v9_7, "task_water_army_bilibili", "", v0_2) == v1_1) {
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
                v2_3 = ((com.yunke.helper.script.bilibili.BiliBiliSocialMediaScript) v0_2.a);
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
