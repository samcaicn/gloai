package com.yunke.helper.script.wework.weworkGroup;
public final class WeworkAddGroupScript {
    public static final com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript a;
    private static java.util.List b;
    private static String c;
    private static int d;
    private static int e;
    private static String f;
    private static String g;
    public static final int h;

    static WeworkAddGroupScript()
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript();
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.b = new java.util.ArrayList();
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.c = "上限";
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.d = 499;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.e = 40;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.f = "群上限";
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.g = "失败,下一轮";
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.h = 8;
        return;
    }

    private WeworkAddGroupScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript p0, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p1, kotlin.coroutines.Continuation p2)
    {
        return p0.p(p1, p2);
    }

    public static synthetic Object f(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, int p2, java.util.List p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.e(p1, p2, p3, p4);
    }

    private final com.yunke.common.net.request.GroupOperateLogsBody h(int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v0_1 = new com.yunke.common.net.request.GroupOperateLogsBody();
        v0_1.setOperateObjectType(1);
        v0_1.setObjectId(Integer.valueOf(p3));
        v0_1.setCreateGroupStatus(p4);
        v0_1.setAddMemberStatus(p6);
        v0_1.setForbidRenameStatus(p7);
        v0_1.setForbidAddContactStatus(p8);
        v0_1.setUpdateGroupNameStatus(p5);
        v0_1.setSetAdminStatus(p9);
        v0_1.setUpdateAnnouncementStatus(p10);
        String v3_2 = com.yunke.helper.script.Script.a.n();
        String v4_2 = com.yunke.util.GsonUtils.a.d(v0_1);
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append("---getGroupErrorBody--");
        v5_2.append(v4_2);
        com.yunke.util.j.c(v3_2, v5_2.toString());
        return v0_1;
    }

    static synthetic com.yunke.common.net.request.GroupOperateLogsBody i(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10, Object p11)
    {
        if ((p10 & 4) != 0) {
            p4 = 0;
        }
        if ((p10 & 8) != 0) {
            p5 = 0;
        }
        if ((p10 & 16) != 0) {
            p6 = 0;
        }
        if ((p10 & 32) != 0) {
            p7 = 0;
        }
        if ((p10 & 64) != 0) {
            p8 = 0;
        }
        if ((p10 & 128) != 0) {
            p9 = 0;
        }
        return p1.h(p2, p3, p4, p5, p6, p7, p8, p9);
    }

    private final Object p(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$g v0_2;
        if (!(p6 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$g)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$g(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$g) p6);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$g) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$g) p6).d = (v1_2 - -2147483648);
            }
        }
        String v6_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.request.TaskCompleteBody v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            p5.e().setGroupOperateLogs(p5.f());
            com.yunke.common.net.request.TaskCompleteBody v2_2 = p5.e();
            v0_2.a = p5;
            v0_2.d = 1;
            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.e0(v2_2, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        p5.f().clear();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic Object w(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.v(p1, p2, p3);
    }

    public final Object b(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$a)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$a(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$a) p10);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$a) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$a) p10).d = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        kotlin.Unit v10_1 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v2_1 = 0;
            kotlin.Unit v10_7 = com.yunke.rpa.api.By.a.R0("我的客户").w0(1);
            v0_3.a = v2_1;
            v0_3.d = 1;
            v10_1 = v10_7.l0(1000, v0_3);
            if (v10_1 != v1_1) {
                if (((com.yunke.rpa.uni.UiObject) v10_1) == null) {
                    v2_1++;
                    com.yunke.rpa.api.By.a.g(0, 1);
                    v0_3.a = v2_1;
                    v0_3.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) == v1_1) {
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到我的客户");
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_3.a;
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_1 = v0_3.a;
                    kotlin.ResultKt.throwOnFailure(v10_1);
                    if (v2_1 < 6) {
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object c(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$b)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$b(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$b) p14);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$b) p14).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$b) p14).f = (v1_2 - -2147483648);
            }
        }
        Boolean v14_8;
        boolean v9_2;
        int v8_2;
        int v8_4;
        int v2_2;
        Boolean v14_5 = v0_3.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.f;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v14_5);
            v14_8 = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"加入了外部群", "外部群", "填写群名称", "加入了群聊"}));
            v2_2 = 0;
            v8_2 = v14_8;
            v0_3.a = v8_2;
            v0_3.b = 0;
            v0_3.c = v2_2;
            v0_3.f = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_1) {
                v8_4 = v8_2.iterator();
                v14_8 = v8_2;
                if (!v8_4.hasNext()) {
                    com.yunke.rpa.api.By.a.g(0, 1);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回一次");
                    v2_2++;
                    if (v2_2 < 10) {
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    boolean v9_9 = com.yunke.rpa.api.By.a.S0(((String) v8_4.next())).m("TextView");
                    v0_3.a = v14_8;
                    v0_3.b = v8_4;
                    v0_3.c = v2_2;
                    v0_3.f = 2;
                    boolean v9_10 = v9_9.l0(500, v0_3);
                    if (v9_10 != v1_1) {
                        v9_2 = v14_8;
                        v14_5 = v9_10;
                        if (v14_5 == null) {
                            v14_8 = v9_2;
                        } else {
                            v0_3.a = 0;
                            v0_3.b = 0;
                            v0_3.f = 3;
                            if (kotlinx.coroutines.DelayKt.delay(3000, v0_3) == v1_1) {
                                return v1_1;
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = v0_3.c;
                v8_2 = ((java.util.List) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_5);
            } else {
                if (v2_0 == 2) {
                    v2_2 = v0_3.c;
                    v8_4 = ((java.util.Iterator) v0_3.b);
                    v9_2 = ((java.util.List) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v14_5);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v14_5);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object d(kotlin.coroutines.Continuation p15)
    {
        String v0_3;
        if (!(p15 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$c)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$c(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$c) p15);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$c) p15).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$c) p15).g = (v1_2 - -2147483648);
            }
        }
        int v8_1;
        java.util.Iterator v9_2;
        boolean v10_1;
        Object v15_7;
        java.util.Iterator v9_4;
        int v2_3;
        Object v15_4 = v0_3.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.g;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v15_4);
            v15_7 = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"加入了外部群", "外部群", "填写群名称", "加入了群聊"}));
            v8_1 = 10;
            v2_3 = 0;
            v9_2 = v15_7;
            if (v2_3 >= v8_1) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                v0_3.a = v9_2;
                v0_3.b = 0;
                v0_3.c = v8_1;
                v0_3.d = v2_3;
                v0_3.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_1) {
                    v9_4 = v9_2.iterator();
                    v15_7 = v9_2;
                    if (!v9_4.hasNext()) {
                        v2_3++;
                    } else {
                        boolean v10_7 = com.yunke.rpa.api.By.a.S0(((String) v9_4.next())).m("TextView");
                        v0_3.a = v15_7;
                        v0_3.b = v9_4;
                        v0_3.c = v8_1;
                        v0_3.d = v2_3;
                        v0_3.g = 2;
                        boolean v10_8 = v10_7.l0(500, v0_3);
                        if (v10_8 != v1_1) {
                            v10_1 = v15_7;
                            v15_4 = v10_8;
                            if (v15_4 == null) {
                                v15_7 = v10_1;
                            } else {
                                v0_3.a = 0;
                                v0_3.b = 0;
                                v0_3.g = 3;
                                if (kotlinx.coroutines.DelayKt.delay(3000, v0_3) == v1_1) {
                                    return v1_1;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_3 = v0_3.d;
                v8_1 = v0_3.c;
                v9_2 = ((java.util.List) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
            } else {
                if (v2_0 == 2) {
                    v2_3 = v0_3.d;
                    v8_1 = v0_3.c;
                    v9_4 = ((java.util.Iterator) v0_3.b);
                    v10_1 = ((java.util.List) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_4);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v15_4);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object e(com.yunke.common.net.entity.GroupSettingEntity p34, int p35, java.util.List p36, kotlin.coroutines.Continuation p37)
    {
        kotlin.jvm.internal.Ref$ObjectRef v3_4;
        Object v1_0 = p35;
        if (!(p37 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$d)) {
            v3_4 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$d(this, p37);
        } else {
            v3_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$d) p37);
            String v4_27 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$d) p37).o;
            if ((v4_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$d) p37).o = (v4_27 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$d v9 = v3_4;
        Object v1_10;
        int v0_10;
        String v5_1;
        java.util.List v8_32;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v6_1;
        String v5_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v6_4;
        String v7_1;
        Object v1_8;
        String v13_10;
        String v13_6;
        java.util.List v8_24;
        String v11_9;
        String v5_10;
        String v11_0;
        String v5_32;
        int v0_68;
        Object v1_1;
        String v11_2;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v12_10;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_14;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v6_7;
        String v4_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v12_8;
        String v11_14;
        Object v1_15;
        String v14_0;
        java.util.List v8_15;
        String v7_31;
        int v16;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v12_1;
        int v17;
        java.util.List v8_3;
        String v11_21;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v6_33;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v12_19;
        String v5_8;
        java.util.List v8_12;
        Object v1_11;
        String v7_15;
        String v4_5;
        String v5_28;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v12_20;
        Object v1_18;
        String v7_10;
        String v13_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_17;
        kotlin.jvm.internal.Ref$ObjectRef v3_0;
        int v0_1;
        String v14_10;
        com.yunke.common.net.entity.GroupSettingEntity v10_3;
        String v4_3;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_15;
        String v7_22;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_12;
        String v4_2;
        com.yunke.common.net.entity.GroupSettingEntity v32;
        String v13_5;
        String v4_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_0 = v9.m;
        kotlin.jvm.internal.Ref$ObjectRef v3_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.entity.GroupSettingEntity v10_0 = "---内部拉人结果异常---";
        switch (v9.o) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_0);
                v2_17 = new java.util.ArrayList();
                String v4_8 = p34.getMembers();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "firstGroup.members");
                com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v6_12 = new java.util.ArrayList();
                String v4_9 = v4_8.iterator();
                while (v4_9.hasNext()) {
                    String v7_5 = v4_9.next();
                    java.util.List v8_6 = ((com.yunke.common.net.entity.GroupFriendsEntity) v7_5);
                    if ((v8_6.getType() == 2) || (v8_6.getType() == 3)) {
                        v6_12.add(v7_5);
                    }
                }
                String v11_17;
                if (v6_12.isEmpty()) {
                    v11_17 = 0;
                } else {
                    v11_17 = v6_12.size();
                }
                String v4_13 = p34.getMembers();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_13, "firstGroup.members");
                com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v12_14 = new java.util.ArrayList();
                String v4_14 = v4_13.iterator();
                while (v4_14.hasNext()) {
                    String v5_7 = v4_14.next();
                    if (((com.yunke.common.net.entity.GroupFriendsEntity) v5_7).getType() == 1) {
                        v12_14.add(v5_7);
                    }
                }
                if (v12_14.isEmpty()) {
                    v13_6 = 0;
                } else {
                    v13_6 = v12_14.size();
                }
                if (p35 != null) {
                    v17 = 3;
                    v12_10 = this;
                    v7_10 = p36;
                    v4_5 = v11_17;
                    v11_14 = p34;
                    v0_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v0_1.element = "";
                    v5_28 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v5_28.element = new java.util.ArrayList();
                    if ((v7_10 != null) && (!v7_10.isEmpty())) {
                        ((java.util.List) v5_28.element).addAll(v7_10);
                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v6_21 = com.yunke.helper.script.Script.a.n();
                        String v7_23 = com.yunke.util.GsonUtils.a.d(v7_10);
                        java.util.List v8_27 = new StringBuilder();
                        v8_27.append("本次执行的标签列表");
                        v8_27.append(v7_23);
                        com.yunke.util.j.a(v6_21, v8_27.toString());
                    }
                    if (((((java.util.Collection) v5_28.element).isEmpty()) || ((v1_0 == 1) || ((v13_6 + v4_5) >= 38))) && (v1_0 != 1)) {
                        v16 = 1;
                        v32 = "---内部拉人结果异常---";
                        v4_1 = 0;
                        String v7_37;
                        if (v1_0 != null) {
                            v7_37 = v4_1;
                        } else {
                            v7_37 = v16;
                        }
                        v9.a = v2_17;
                        v9.b = v0_1;
                        v9.c = v5_28;
                        v9.d = 0;
                        v9.e = 0;
                        v9.f = 0;
                        v9.g = 0;
                        v9.h = 0;
                        v9.i = v1_0;
                        v9.o = 14;
                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v6_0 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.k("确定", v7_37, v9);
                        if (v6_0 != v3_5) {
                            v11_0 = v2_17;
                            v2_0 = v6_0;
                            if (((String) v2_0) == null) {
                                v1_1 = v5_28;
                                v4_0 = v11_0;
                                v9.a = v4_0;
                                v9.b = v0_1;
                                v9.c = v1_1;
                                v9.o = 16;
                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.s0(v9) != v3_5) {
                                    v3_0 = v0_1;
                                    int v0_3 = com.yunke.helper.script.Script.a.n();
                                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_6 = v3_0.element;
                                    String v5_4 = new StringBuilder();
                                    v5_4.append("准备返回数据");
                                    v5_4.append(v2_6);
                                    com.yunke.util.j.a(v0_3, v5_4.toString());
                                    return new kotlin.Triple(v4_0, v3_0.element, v1_1.element);
                                } else {
                                }
                            } else {
                                if (v1_0 == null) {
                                    v4_1 = v16;
                                }
                                v9.a = v11_0;
                                v9.b = v0_1;
                                v9.c = v5_28;
                                v9.o = 15;
                                v2_0 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.k("完成", v4_1, v9);
                                if (v2_0 != v3_5) {
                                    v4_2 = v0_1;
                                    v1_1 = v5_28;
                                    v5_1 = v11_0;
                                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_3 = ((String) v2_0);
                                    if (v2_3 == null) {
                                        v0_1 = v4_2;
                                        v4_0 = v5_1;
                                    } else {
                                        int v0_7 = com.yunke.helper.script.Script.a.n();
                                        kotlin.jvm.internal.Ref$ObjectRef v3_2 = new StringBuilder();
                                        v3_2.append(v32);
                                        v3_2.append(v2_3);
                                        com.yunke.util.j.c(v0_7, v3_2.toString());
                                        return new kotlin.Triple(0, v4_2.element, v1_1.element);
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        String v7_28;
                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v6_29 = (((v11_14.getMaxMemberCount499Add() - v13_6) - v4_5) - com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.b.size());
                        if (v1_0 != 1) {
                            v7_28 = (v13_6 + v4_5);
                        } else {
                            v7_28 = 0;
                        }
                        java.util.List v8_30 = (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.e - v7_28);
                        if ((v6_29 <= null) || (v8_30 <= null)) {
                            v32 = "---内部拉人结果异常---";
                            v4_1 = 0;
                            v16 = 1;
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索标签好友");
                            v6_1 = v1_0;
                            v7_1 = v5_28;
                            v1_15 = v8_30;
                            v8_3 = v0_1;
                            v5_0 = v4_5;
                            v4_3 = v13_6;
                            v13_1 = v12_10;
                            v12_1 = v11_14;
                            v11_2 = v2_17;
                            if (((java.util.Collection) v7_1.element).isEmpty()) {
                                v32 = v10_0;
                                v16 = 1;
                                v1_0 = v6_1;
                                v5_28 = v7_1;
                                v0_1 = v8_3;
                                v2_17 = v11_2;
                            } else {
                                v9.a = v13_1;
                                v9.b = v12_1;
                                v9.c = v11_2;
                                v9.d = v8_3;
                                v9.e = v7_1;
                                v9.f = 0;
                                v9.g = 0;
                                v9.h = 0;
                                v9.i = v6_1;
                                v9.j = v5_0;
                                v9.k = v4_3;
                                v9.l = v1_15;
                                v9.o = 7;
                                v2_12 = v1_15;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v9) != v3_5) {
                                    v9.a = v13_1;
                                    v9.b = v12_1;
                                    v9.c = v11_2;
                                    v9.d = v8_3;
                                    v9.e = v7_1;
                                    v9.i = v6_1;
                                    v9.j = v5_0;
                                    v9.k = v4_3;
                                    v9.l = v2_12;
                                    v9.o = 8;
                                    int v0_51 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.Y(v9);
                                    if (v0_51 != v3_5) {
                                        v1_8 = v2_12;
                                        v2_0 = v0_51;
                                        if (!((Boolean) v2_0).booleanValue()) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签3333");
                                            v9.a = v13_1;
                                            v9.b = v12_1;
                                            v9.c = v11_2;
                                            v9.d = v8_3;
                                            v9.e = v7_1;
                                            v9.i = v6_1;
                                            v9.j = v5_0;
                                            v9.k = v4_3;
                                            v9.l = v1_8;
                                            v9.o = 10;
                                            if (v13_1.b(v9) != v3_5) {
                                                v9.a = v13_1;
                                                v9.b = v12_1;
                                                v9.c = v11_2;
                                                v9.d = v8_3;
                                                v9.e = v7_1;
                                                v9.i = v6_1;
                                                v9.j = v5_0;
                                                v9.k = v4_3;
                                                v9.l = v1_8;
                                                v9.o = 11;
                                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.T(v9) != v3_5) {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签1111");
                                                    v0_68 = ((com.yunke.common.net.entity.GroupFriendsEntity) ((java.util.List) v7_1.element).get(0));
                                                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_32 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                    String v14_9 = v0_68.getNickname();
                                                    v32 = v10_0;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_9, "one.nickname");
                                                    int v21 = (v4_3 + v5_0);
                                                    int v22 = v12_1.getMaxMemberCount499Add();
                                                    v9.a = v13_1;
                                                    v9.b = v12_1;
                                                    v9.c = v11_2;
                                                    v9.d = v8_3;
                                                    v9.e = v7_1;
                                                    v9.f = v0_68;
                                                    v9.g = v2_32;
                                                    v9.h = v2_32;
                                                    v9.i = v6_1;
                                                    v9.j = v5_0;
                                                    v9.k = v4_3;
                                                    v9.l = v1_8;
                                                    v9.o = 12;
                                                    CharSequence v20 = v1_8;
                                                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$d v29 = v9;
                                                    kotlin.jvm.internal.Ref$ObjectRef v25 = v11_2;
                                                    Object v1_17 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.o0(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, v14_9, v20, v21, v22, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.b, 0, v25, 0, 0, 0, v29, 928, 0);
                                                    if (v1_17 != v3_5) {
                                                        v10_3 = v12_1;
                                                        v14_10 = v13_1;
                                                        v11_2 = v25;
                                                        v9 = v29;
                                                        v12_20 = v7_1;
                                                        v13_10 = v8_3;
                                                        v7_31 = v2_32;
                                                        v8_32 = v7_31;
                                                        v2_0 = v1_17;
                                                        v1_18 = v20;
                                                        kotlin.jvm.internal.Ref$ObjectRef v3_18;
                                                        v7_31.element = v2_0;
                                                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_33 = com.yunke.helper.script.Script.a;
                                                        String v7_32 = v2_33.n();
                                                        String v34_2 = v2_33;
                                                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_36 = ((kotlin.Triple) v8_32.element).getFirst();
                                                        kotlin.jvm.internal.Ref$ObjectRef v18_1 = v3_5;
                                                        kotlin.jvm.internal.Ref$ObjectRef v3_10 = new StringBuilder();
                                                        Object v19_1 = v1_18;
                                                        v3_10.append("加好友返回");
                                                        v3_10.append(v2_36);
                                                        com.yunke.util.j.a(v7_32, v3_10.toString());
                                                        Object v1_22 = new com.yunke.common.net.request.GroupOperateLogsBody();
                                                        v1_22.setOperateObjectType(2);
                                                        v1_22.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_68.getId()));
                                                        if (!((Boolean) ((kotlin.Triple) v8_32.element).getSecond()).booleanValue()) {
                                                            v3_18 = v17;
                                                        } else {
                                                            v3_18 = 1;
                                                        }
                                                        v1_22.setAddMemberStatus(v3_18);
                                                        v11_2.add(v1_22);
                                                        if ((((kotlin.Triple) v8_32.element).getFirst() == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v8_32.element).getFirst(), com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.f))) {
                                                            if ((((kotlin.Triple) v8_32.element).getFirst() == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v8_32.element).getFirst(), com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.c))) {
                                                                if ((((kotlin.Triple) v8_32.element).getFirst() == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v8_32.element).getFirst(), "到底了")) && (!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v8_32.element).getFirst(), "未找到标签")))) {
                                                                    v3_5 = v18_1;
                                                                    v1_15 = v19_1;
                                                                    if (!android.text.TextUtils.isEmpty(((CharSequence) ((kotlin.Triple) v8_32.element).getFirst()))) {
                                                                        ((java.util.List) v12_20.element).remove(v0_68);
                                                                        int v0_69 = v34_2.n();
                                                                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_47 = ((kotlin.Triple) v8_32.element).getFirst();
                                                                        java.util.List v8_34 = new StringBuilder();
                                                                        v8_34.append("删除当前的");
                                                                        v8_34.append(v2_47);
                                                                        com.yunke.util.j.a(v0_69, v8_34.toString());
                                                                    }
                                                                    v7_1 = v12_20;
                                                                    v8_3 = v13_10;
                                                                    v13_1 = v14_10;
                                                                    v12_1 = v10_3;
                                                                    v10_0 = v32;
                                                                } else {
                                                                    ((java.util.List) v12_20.element).remove(v0_68);
                                                                    int v0_70 = v34_2.n();
                                                                    Object v1_56 = ((kotlin.Triple) v8_32.element).getFirst();
                                                                    String v7_35 = new StringBuilder();
                                                                    v7_35.append("到底了111--");
                                                                    v7_35.append(v1_56);
                                                                    com.yunke.util.j.a(v0_70, v7_35.toString());
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v8_32.element).getFirst(), "未找到标签")) {
                                                                        v3_5 = v18_1;
                                                                        v1_15 = v19_1;
                                                                        com.yunke.rpa.api.By.a.g(0, 1);
                                                                        v8_3 = v13_10;
                                                                        v13_1 = v14_10;
                                                                        v7_1 = v12_20;
                                                                    } else {
                                                                        v9.a = v14_10;
                                                                        v9.b = v10_3;
                                                                        v9.c = v11_2;
                                                                        v9.d = v13_10;
                                                                        v9.e = v12_20;
                                                                        v9.f = 0;
                                                                        v9.g = 0;
                                                                        v9.h = 0;
                                                                        v9.i = v6_1;
                                                                        v9.j = v5_0;
                                                                        v9.k = v4_3;
                                                                        v1_15 = v19_1;
                                                                        v9.l = v1_15;
                                                                        v9.o = 13;
                                                                        v3_5 = v18_1;
                                                                        if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.c0(v9) != v3_5) {
                                                                            v8_24 = v5_0;
                                                                            v5_32 = v6_1;
                                                                            v6_33 = v10_3;
                                                                            v7_22 = v12_20;
                                                                            v12_19 = v11_2;
                                                                            v11_21 = v13_10;
                                                                            v13_1 = v14_10;
                                                                            v10_3 = v6_33;
                                                                            v6_1 = v5_32;
                                                                            v5_0 = v8_24;
                                                                            v8_3 = v11_21;
                                                                            v11_2 = v12_19;
                                                                            v12_20 = v7_22;
                                                                        } else {
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                v13_10.element = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.c;
                                                                com.yunke.util.j.a(v34_2.n(), "到上限了");
                                                            }
                                                        } else {
                                                            v13_10.element = "";
                                                            com.yunke.util.j.a(v34_2.n(), "到群上限了");
                                                        }
                                                        v1_0 = v6_1;
                                                        v2_17 = v11_2;
                                                        v5_28 = v12_20;
                                                        v0_1 = v13_10;
                                                        v3_5 = v18_1;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签2222");
                                            v9.a = v13_1;
                                            v9.b = v12_1;
                                            v9.c = v11_2;
                                            v9.d = v8_3;
                                            v9.e = v7_1;
                                            v9.i = v6_1;
                                            v9.j = v5_0;
                                            v9.k = v4_3;
                                            v9.l = v1_8;
                                            v9.o = 9;
                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.T(v9) != v3_5) {
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            }
                        }
                    }
                } else {
                    if (v6_12.isEmpty()) {
                        v17 = 3;
                        v8_15 = p36;
                        v7_15 = v2_17;
                        v4_5 = v11_17;
                        v6_7 = v12_14;
                        v11_14 = p34;
                        v12_10 = this;
                        if (v6_7.isEmpty()) {
                            v2_17 = v7_15;
                            v7_10 = v8_15;
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索内部员工");
                            v9.a = v12_10;
                            v9.b = v11_14;
                            v9.c = v8_15;
                            v9.d = v7_15;
                            v9.e = v6_7;
                            v9.i = v1_0;
                            v9.j = v4_5;
                            v9.k = v13_6;
                            v9.o = 4;
                            v2_14 = v1_0;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v9) != v3_5) {
                                v1_10 = v13_6;
                                v0_10 = v4_5;
                                v14_0 = v12_10;
                                v12_8 = v7_15;
                                v13_5 = v11_14;
                                String v11_19 = v8_15;
                                com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v6_14 = kotlin.collections.CollectionsKt.toMutableList(v6_7);
                                v9.a = v14_0;
                                v9.b = v13_5;
                                v9.c = v11_19;
                                v9.d = v12_8;
                                v9.e = 0;
                                v9.i = v2_14;
                                v9.j = v0_10;
                                v9.k = v1_10;
                                v9.o = 5;
                                String v4_26 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h0("企业通讯录", v6_14, 1, 0, v9);
                                if (v4_26 != v3_5) {
                                    v5_8 = v2_14;
                                    v2_0 = v4_26;
                                    v7_10 = v11_19;
                                    v6_4 = v12_8;
                                    v8_12 = v13_5;
                                    v11_9 = v14_0;
                                    v4_5 = v0_10;
                                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_22 = ((kotlin.Pair) v2_0);
                                    int v0_29 = ((CharSequence) v2_22.getFirst());
                                    if ((v0_29 != 0) && (v0_29.length() != 0)) {
                                        int v0_35 = com.yunke.helper.script.Script.a.n();
                                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v12_16 = ((String) v2_22.getFirst());
                                        if (v12_16 == null) {
                                            v12_16 = "";
                                        }
                                        String v13_8 = new StringBuilder();
                                        v13_8.append("---内部拉人结果异常---");
                                        v13_8.append(v12_16);
                                        com.yunke.util.j.c(v0_35, v13_8.toString());
                                    } else {
                                        int v0_32 = ((java.util.Collection) v2_22.getSecond());
                                        if ((v0_32 == 0) || (v0_32.isEmpty())) {
                                        }
                                    }
                                    int v0_37 = ((java.util.Collection) v2_22.getSecond());
                                    if ((v0_37 != 0) && (!v0_37.isEmpty())) {
                                        int v0_39 = v2_22.getSecond();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_39);
                                        v6_4.addAll(((java.util.Collection) v0_39));
                                    }
                                    v9.a = v11_9;
                                    v9.b = v8_12;
                                    v9.c = v7_10;
                                    v9.d = v6_4;
                                    v9.i = v5_8;
                                    v9.j = v4_5;
                                    v9.k = v1_10;
                                    v9.o = 6;
                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h(v9) != v3_5) {
                                        v13_6 = v1_10;
                                        v1_0 = v5_8;
                                        v2_17 = v6_4;
                                        v12_10 = v11_9;
                                        v11_14 = v8_12;
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索外部联系人");
                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v6_13 = kotlin.collections.CollectionsKt.toMutableList(v6_12);
                        v9.a = this;
                        v9.b = p34;
                        v9.c = p36;
                        v9.d = v2_17;
                        v9.e = v12_14;
                        v9.i = p35;
                        v9.j = v11_17;
                        v9.k = v13_6;
                        v9.o = 1;
                        String v4_22 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h0("我的客户", v6_13, 1, 1, v9);
                        if (v4_22 != v3_5) {
                            v8_15 = p36;
                            v7_15 = v2_17;
                            v2_0 = v4_22;
                            v4_5 = v11_17;
                            v6_7 = v12_14;
                            v11_14 = p34;
                            v12_10 = this;
                            String v34_1;
                            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v2_18 = ((kotlin.Pair) v2_0);
                            String v5_19 = ((CharSequence) v2_18.getFirst());
                            if ((v5_19 != null) && (v5_19.length() != 0)) {
                                String v5_25 = com.yunke.helper.script.Script.a.n();
                                String v14_5 = ((String) v2_18.getFirst());
                                if (v14_5 == null) {
                                    v14_5 = "";
                                }
                                int v0_12 = new StringBuilder();
                                v34_1 = v2_18;
                                v0_12.append("---搜索拉人结果异常---");
                                v0_12.append(v14_5);
                                com.yunke.util.j.c(v5_25, v0_12.toString());
                            } else {
                                String v5_22 = ((java.util.Collection) v2_18.getSecond());
                                if ((v5_22 != null) && (!v5_22.isEmpty())) {
                                    v34_1 = v2_18;
                                }
                            }
                            int v0_15 = ((java.util.Collection) v34_1.getSecond());
                            if ((v0_15 != 0) && (!v0_15.isEmpty())) {
                                int v0_17 = v34_1.getSecond();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_17);
                                v7_15.addAll(((java.util.Collection) v0_17));
                            }
                            v9.a = v12_10;
                            v9.b = v11_14;
                            v9.c = v8_15;
                            v9.d = v7_15;
                            v9.e = v6_7;
                            v9.i = v1_0;
                            v9.j = v4_5;
                            v9.k = v13_6;
                            v9.o = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v9) != v3_5) {
                                v5_10 = v1_0;
                                v1_11 = v13_6;
                                v9.a = v12_10;
                                v9.b = v11_14;
                                v9.c = v8_15;
                                v9.d = v7_15;
                                v9.e = v6_7;
                                v9.i = v5_10;
                                v9.j = v4_5;
                                v9.k = v1_11;
                                v2_15 = 3;
                                v9.o = 3;
                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h(v9) != v3_5) {
                                    v13_6 = v1_11;
                                    v17 = v2_15;
                                    v1_0 = v5_10;
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    }
                }
            case 1:
                Object v1_13 = v9.k;
                v4_5 = v9.j;
                String v5_11 = v9.i;
                v6_7 = ((java.util.List) v9.e);
                v7_15 = ((java.util.List) v9.d);
                v8_15 = ((java.util.List) v9.c);
                v11_14 = ((com.yunke.common.net.entity.GroupSettingEntity) v9.b);
                v12_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v13_6 = v1_13;
                v1_0 = v5_11;
                break;
            case 2:
                v1_11 = v9.k;
                v4_5 = v9.j;
                v5_10 = v9.i;
                v6_7 = ((java.util.List) v9.e);
                v7_15 = ((java.util.List) v9.d);
                v8_15 = ((java.util.List) v9.c);
                v11_14 = ((com.yunke.common.net.entity.GroupSettingEntity) v9.b);
                v12_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 3:
                v1_11 = v9.k;
                v4_5 = v9.j;
                v5_10 = v9.i;
                v6_7 = ((java.util.List) v9.e);
                v7_15 = ((java.util.List) v9.d);
                v8_15 = ((java.util.List) v9.c);
                v11_14 = ((com.yunke.common.net.entity.GroupSettingEntity) v9.b);
                v12_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v2_15 = 3;
                break;
            case 4:
                v1_10 = v9.k;
                String v4_7 = v9.j;
                String v5_9 = v9.i;
                v6_7 = ((java.util.List) v9.e);
                String v7_13 = ((java.util.List) v9.d);
                v8_15 = ((java.util.List) v9.c);
                String v11_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v9.b);
                com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v12_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v2_14 = v5_9;
                v17 = 3;
                v0_10 = v4_7;
                v13_5 = v11_12;
                v14_0 = v12_7;
                v12_8 = v7_13;
                break;
            case 5:
                v1_10 = v9.k;
                v4_5 = v9.j;
                v5_8 = v9.i;
                v6_4 = ((java.util.List) v9.d);
                v7_10 = ((java.util.List) v9.c);
                v8_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v9.b);
                v11_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v17 = 3;
                break;
            case 6:
                v1_10 = v9.k;
                v4_5 = v9.j;
                v5_8 = v9.i;
                v6_4 = ((java.util.List) v9.d);
                v7_10 = ((java.util.List) v9.c);
                v8_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v9.b);
                v11_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v17 = 3;
                break;
            case 7:
                Object v1_9 = v9.l;
                v4_3 = v9.k;
                v5_0 = v9.j;
                v6_1 = v9.i;
                v7_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.e);
                v8_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.d);
                v11_2 = ((java.util.List) v9.c);
                v12_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v9.b);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v2_12 = v1_9;
                v17 = 3;
                break;
            case 8:
                v1_8 = v9.l;
                v4_3 = v9.k;
                v5_0 = v9.j;
                v6_1 = v9.i;
                v7_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.e);
                v8_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.d);
                v11_2 = ((java.util.List) v9.c);
                v12_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v9.b);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v17 = 3;
                break;
            case 9:
            case 11:
                v1_8 = v9.l;
                v4_3 = v9.k;
                v5_0 = v9.j;
                v6_1 = v9.i;
                v7_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.e);
                v8_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.d);
                v11_2 = ((java.util.List) v9.c);
                v12_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v9.b);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v17 = 3;
                break;
            case 10:
                v1_8 = v9.l;
                v4_3 = v9.k;
                v5_0 = v9.j;
                v6_1 = v9.i;
                v7_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.e);
                v8_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.d);
                v11_2 = ((java.util.List) v9.c);
                v12_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v9.b);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v17 = 3;
                break;
            case 12:
                v4_3 = v9.k;
                v5_0 = v9.j;
                v6_1 = v9.i;
                v7_31 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.h);
                v8_32 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.g);
                String v11_23 = ((com.yunke.common.net.entity.GroupFriendsEntity) v9.f);
                v12_20 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.e);
                v13_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.d);
                String v14_12 = ((java.util.List) v9.c);
                String v34_3 = v9.l;
                com.yunke.common.net.entity.GroupSettingEntity v35_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v9.b);
                Object v1_51 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v32 = "---内部拉人结果异常---";
                v0_68 = v11_23;
                v11_2 = v14_12;
                v17 = 3;
                v10_3 = v35_1;
                v14_10 = v1_51;
                v1_18 = v34_3;
                break;
            case 13:
                v1_15 = v9.l;
                v4_3 = v9.k;
                v8_24 = v9.j;
                v5_32 = v9.i;
                v7_22 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.e);
                v11_21 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.d);
                v12_19 = ((java.util.List) v9.c);
                v6_33 = ((com.yunke.common.net.entity.GroupSettingEntity) v9.b);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v32 = "---内部拉人结果异常---";
                v17 = 3;
                break;
            case 14:
                v1_0 = v9.i;
                String v4_24 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.c);
                java.util.List v8_22 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.b);
                v11_0 = ((java.util.List) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v5_28 = v4_24;
                v0_1 = v8_22;
                v32 = "---内部拉人结果异常---";
                v4_1 = 0;
                v16 = 1;
                break;
            case 15:
                v1_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.c);
                v4_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.b);
                v5_1 = ((java.util.List) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v32 = "---内部拉人结果异常---";
                break;
            case 16:
                v1_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.c);
                v3_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v9.b);
                v4_0 = ((java.util.List) v9.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v0_3 = com.yunke.helper.script.Script.a.n();
                v2_6 = v3_0.element;
                v5_4 = new StringBuilder();
                v5_4.append("准备返回数据");
                v5_4.append(v2_6);
                com.yunke.util.j.a(v0_3, v5_4.toString());
                return new kotlin.Triple(v4_0, v3_0.element, v1_1.element);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_5;
    }

    public final String g()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.g;
    }

    public final String j()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.f;
    }

    public final int k()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.d;
    }

    public final int l()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.e;
    }

    public final String m()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.c;
    }

    public final Object n(com.yunke.common.net.entity.GroupSettingEntity p25, int p26, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p27, kotlin.coroutines.Continuation p28)
    {
        Object v3_1;
        if (!(p28 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$e)) {
            v3_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$e(this, p28);
        } else {
            v3_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$e) p28);
            String v4_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$e) p28).k;
            if ((v4_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$e) p28).k = (v4_3 - -2147483648);
            }
        }
        Object v13_2;
        String v10_2;
        long v12_9;
        int v15_8;
        Object v1_13;
        Object v11_17;
        Object v13_4;
        long v12_11;
        Object v11_0;
        int v14_15;
        boolean v5_9;
        String v10_6;
        Object v11_2;
        Object v3_3;
        Object v13_8;
        String v10_9;
        long v12_16;
        int v15_15;
        int v14_2;
        boolean v5_13;
        Object v1_2;
        Object v11_6;
        Object v13_11;
        String v10_11;
        long v12_0;
        int v14_4;
        long v12_2;
        Object v11_9;
        int v15_2;
        int v14_8;
        Object v11_11;
        Object v6_0;
        boolean v5_1;
        int v15_4;
        Object v1_8;
        Object v13_17;
        long v16_1;
        long v12_6;
        String v10_0;
        Object v1_10;
        int v14_11;
        Object v2_0 = v3_1.i;
        String v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v7_0 = 1000;
        switch (v3_1.k) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_0);
                Object v2_3 = new java.util.ArrayList();
                boolean v5_11 = new java.util.ArrayList();
                String v10_12 = p25.getMembers();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_12, "firstGroup.members");
                Object v11_14 = new java.util.ArrayList();
                String v10_13 = v10_12.iterator();
                while (v10_13.hasNext()) {
                    long v12_21 = v10_13.next();
                    if (((com.yunke.common.net.entity.GroupFriendsEntity) v12_21).getType() == 4) {
                        v11_14.add(v12_21);
                    }
                }
                v3_1.a = this;
                v3_1.b = p25;
                v10_11 = p27;
                v3_1.c = p27;
                v3_1.d = v2_3;
                v3_1.e = v5_11;
                v3_1.k = 1;
                Object v11_15 = this.e(p25, 0, v11_14, v3_1);
                if (v11_15 != v4_1) {
                    v11_11 = p25;
                    v1_10 = v5_11;
                    v5_9 = v2_3;
                    v2_0 = v11_15;
                    v12_11 = this;
                    Object v2_4 = ((kotlin.Triple) v2_0);
                    Object v13_13 = ((java.util.List) v2_4.component1());
                    int v14_13 = ((String) v2_4.component2());
                    Object v2_6 = ((java.util.List) v2_4.component3());
                    if ((v13_13 != null) && (!v13_13.isEmpty())) {
                        v10_11.f().addAll(v13_13);
                        Object v13_15 = com.yunke.helper.script.Script.a.n();
                        int v15_13 = com.yunke.util.GsonUtils.a.d(v2_6);
                        Object v9_2 = new StringBuilder();
                        v9_2.append("第一次返回标签列表");
                        v9_2.append(v15_13);
                        com.yunke.util.j.a(v13_15, v9_2.toString());
                        v3_1.a = v12_11;
                        v3_1.b = v11_11;
                        v3_1.c = v10_11;
                        v3_1.d = v5_9;
                        v3_1.e = v1_10;
                        v3_1.f = v14_13;
                        v3_1.g = v2_6;
                        v3_1.k = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                            v13_11 = v11_11;
                            v11_9 = v5_9;
                            v5_1 = v14_13;
                            v14_11 = v12_11;
                            v12_9 = v10_11;
                            v10_9 = v1_10;
                            v1_8 = v2_6;
                            Object v2_8 = new java.util.ArrayList();
                            v2_8.addAll(v1_8);
                            v3_1.a = v14_11;
                            v3_1.b = v13_11;
                            v3_1.c = v12_9;
                            v3_1.d = v11_9;
                            v3_1.e = v10_9;
                            v3_1.f = v1_8;
                            v3_1.g = v5_1;
                            v3_1.h = v2_8;
                            v3_1.k = 4;
                            if (kotlinx.coroutines.DelayKt.delay(v7_0, v3_1) != v4_1) {
                                v15_8 = v14_11;
                                v14_8 = v13_11;
                                v13_8 = v12_9;
                                v12_6 = v11_9;
                                v11_6 = v10_9;
                                v10_6 = v1_8;
                                v1_2 = v2_8;
                                Object v2_11 = com.yunke.rpa.api.By.a.q("TextView").n0("我知道了");
                                v3_1.a = v15_8;
                                v3_1.b = v14_8;
                                v3_1.c = v13_8;
                                v3_1.d = v12_6;
                                v3_1.e = v11_6;
                                v3_1.f = v10_6;
                                v3_1.g = v5_1;
                                v3_1.h = v1_2;
                                v3_1.k = 5;
                                v2_0 = v2_11.l0(1500, v3_1);
                                if (v2_0 != v4_1) {
                                    Object v6_8 = v11_6;
                                    long v7_1 = v12_6;
                                    Object v9_7 = v13_8;
                                    Object v11_18 = v15_8;
                                    Object v13_18 = v3_1;
                                    Object v3_5 = v10_6;
                                    String v10_14 = v14_8;
                                    Object v2_12 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                    if (v2_12 == null) {
                                        v16_1 = 1000;
                                        v10_2 = v3_5;
                                        v11_2 = v6_8;
                                        v12_2 = v7_1;
                                        v3_1 = v13_18;
                                        v14_4 = v10_14;
                                        v15_4 = v11_18;
                                        v13_4 = v9_7;
                                        v3_1.a = v15_4;
                                        v3_1.b = v14_4;
                                        v3_1.c = v13_4;
                                        v3_1.d = v12_2;
                                        v3_1.e = v11_2;
                                        v3_1.f = v10_2;
                                        v3_1.g = v5_1;
                                        v3_1.h = v1_2;
                                        v3_1.k = 8;
                                        if (v15_4.c(v3_1) != v4_1) {
                                            v3_1.a = v15_4;
                                            v3_1.b = v14_4;
                                            v3_1.c = v13_4;
                                            v3_1.d = v12_2;
                                            v3_1.e = v11_2;
                                            v3_1.f = v10_2;
                                            v3_1.g = v5_1;
                                            v3_1.h = v1_2;
                                            v3_1.k = 9;
                                            v2_0 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.M("群聊", 1, v3_1);
                                            if (v2_0 != v4_1) {
                                                v11_0 = v10_2;
                                                v10_0 = v15_4;
                                                v15_2 = v14_4;
                                                v14_2 = v13_4;
                                                v13_2 = v12_2;
                                                v12_0 = v11_2;
                                                Object v2_22 = ((kotlin.Pair) v2_0);
                                                Object v6_12 = ((String) v2_22.component1());
                                                ((Number) v2_22.component2()).intValue();
                                                if (v6_12 == null) {
                                                    v3_1.a = v10_0;
                                                    v3_1.b = v15_2;
                                                    v3_1.c = v14_2;
                                                    v3_1.d = v13_2;
                                                    v3_1.e = v12_0;
                                                    v3_1.f = v11_0;
                                                    v3_1.g = v5_1;
                                                    v3_1.h = v1_2;
                                                    v3_1.k = 10;
                                                    v2_0 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.a.d("添加", v3_1);
                                                    if (v2_0 != v4_1) {
                                                        Object v2_26 = ((String) v2_0);
                                                        if (v2_26 == null) {
                                                            v3_1.a = v10_0;
                                                            v3_1.b = v15_2;
                                                            v3_1.c = v14_2;
                                                            v3_1.d = v13_2;
                                                            v3_1.e = v12_0;
                                                            v3_1.f = v11_0;
                                                            v3_1.g = v1_2;
                                                            v3_1.h = 0;
                                                            v3_1.k = 11;
                                                            v2_0 = v10_0.e(v15_2, 1, v1_2, v3_1);
                                                            if (v2_0 != v4_1) {
                                                                v5_13 = v11_0;
                                                                v11_17 = v12_0;
                                                                v12_16 = v13_2;
                                                                v13_17 = v14_2;
                                                                v14_15 = v15_2;
                                                                v15_15 = v10_0;
                                                                Object v2_29 = ((kotlin.Triple) v2_0);
                                                                Object v6_16 = ((java.util.List) v2_29.component1());
                                                                Object v9_12 = ((String) v2_29.component2());
                                                                Object v2_31 = ((java.util.List) v2_29.component3());
                                                                if (v6_16 != null) {
                                                                    v13_17.f().addAll(v6_16);
                                                                }
                                                                Object v6_18 = com.yunke.helper.script.Script.a.n();
                                                                String v10_18 = com.yunke.util.GsonUtils.a.d(v2_31);
                                                                long v7_5 = new StringBuilder();
                                                                v7_5.append("第二次返回标签列表");
                                                                v7_5.append(v10_18);
                                                                com.yunke.util.j.a(v6_18, v7_5.toString());
                                                                v1_2.clear();
                                                                v1_2.addAll(v2_31);
                                                                v3_1.a = v15_15;
                                                                v3_1.b = v14_15;
                                                                v3_1.c = v13_17;
                                                                v3_1.d = v12_16;
                                                                v3_1.e = v11_17;
                                                                v3_1.f = v5_13;
                                                                v3_1.g = v9_12;
                                                                v3_1.k = 12;
                                                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.s0(v3_1) != v4_1) {
                                                                    v1_13 = v9_12;
                                                                    v3_1.a = v15_15;
                                                                    v3_1.b = v14_15;
                                                                    v3_1.c = v13_17;
                                                                    v3_1.d = v12_16;
                                                                    v3_1.e = v11_17;
                                                                    v3_1.f = v5_13;
                                                                    v3_1.g = v1_13;
                                                                    v3_1.h = 0;
                                                                    v3_1.k = 13;
                                                                    if (v15_15.c(v3_1) != v4_1) {
                                                                    } else {
                                                                        return v4_1;
                                                                    }
                                                                } else {
                                                                    return v4_1;
                                                                }
                                                            } else {
                                                                return v4_1;
                                                            }
                                                        } else {
                                                            Object v1_19 = com.yunke.helper.script.Script.a.n();
                                                            Object v6_20 = new StringBuilder();
                                                            v6_20.append("再次添加------群成员管理失败---");
                                                            v6_20.append(v2_26);
                                                            com.yunke.util.j.c(v1_19, v6_20.toString());
                                                            v1_13 = v5_1;
                                                            v5_13 = v11_0;
                                                            v11_17 = v12_0;
                                                            v12_16 = v13_2;
                                                            v13_17 = v14_2;
                                                            v14_15 = v15_2;
                                                            v15_15 = v10_0;
                                                        }
                                                    } else {
                                                        return v4_1;
                                                    }
                                                } else {
                                                    Object v1_21 = com.yunke.helper.script.Script.a.n();
                                                    Object v2_35 = new StringBuilder();
                                                    v2_35.append("再次添加---点击群聊顶部更多失败---");
                                                    v2_35.append(v6_12);
                                                    com.yunke.util.j.c(v1_21, v2_35.toString());
                                                }
                                            } else {
                                                return v4_1;
                                            }
                                        } else {
                                            return v4_1;
                                        }
                                    } else {
                                        v13_18.a = v11_18;
                                        v13_18.b = v10_14;
                                        v13_18.c = v9_7;
                                        v13_18.d = v7_1;
                                        v13_18.e = v6_8;
                                        v13_18.f = v3_5;
                                        v13_18.g = v5_1;
                                        v13_18.h = v1_2;
                                        v13_18.k = 6;
                                        if (com.yunke.rpa.uni.UiObject.C(v2_12, 0, 1, 0, v13_18, 4, 0) != v4_1) {
                                            v10_2 = v3_5;
                                            v11_2 = v6_8;
                                            v12_2 = v7_1;
                                            v3_1 = v13_18;
                                            v14_4 = v10_14;
                                            v15_4 = v11_18;
                                            v13_4 = v9_7;
                                            v3_1.a = v15_4;
                                            v3_1.b = v14_4;
                                            v3_1.c = v13_4;
                                            v3_1.d = v12_2;
                                            v3_1.e = v11_2;
                                            v3_1.f = v10_2;
                                            v3_1.g = v5_1;
                                            v3_1.h = v1_2;
                                            v3_1.k = 7;
                                            v6_0 = 1000;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了知道了");
                                                v16_1 = v6_0;
                                            } else {
                                                return v4_1;
                                            }
                                        } else {
                                            return v4_1;
                                        }
                                    }
                                } else {
                                    return v4_1;
                                }
                            } else {
                                return v4_1;
                            }
                        } else {
                            return v4_1;
                        }
                    } else {
                        Object v2_43 = com.yunke.helper.script.Script.a.n();
                        Object v6_22 = new StringBuilder();
                        v6_22.append("---新建群聊选择好友失败---");
                        v6_22.append(v14_13);
                        com.yunke.util.j.c(v2_43, v6_22.toString());
                        v10_11.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.i(v12_11, v11_11.getId(), 2, 3, 0, 0, 0, 0, 0, 248, 0));
                        v3_1.a = v5_9;
                        v3_1.b = v1_10;
                        v3_1.c = 0;
                        v3_1.d = 0;
                        v3_1.e = 0;
                        v3_1.k = 2;
                        if (v12_11.p(v10_11, v3_1) != v4_1) {
                            v3_3 = v5_9;
                            return new kotlin.Triple(v3_3, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.g, v1_10);
                        } else {
                            return v4_1;
                        }
                    }
                } else {
                    return v4_1;
                }
            case 1:
                v1_10 = ((java.util.List) v3_1.e);
                v5_9 = ((java.util.List) v3_1.d);
                v10_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.c);
                v11_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v3_1.b);
                v12_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 2:
                v1_10 = ((java.util.List) v3_1.b);
                v3_3 = ((java.util.List) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                return new kotlin.Triple(v3_3, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.g, v1_10);
            case 3:
                v1_8 = ((java.util.List) v3_1.g);
                v5_1 = ((String) v3_1.f);
                v10_9 = ((java.util.List) v3_1.e);
                v11_9 = ((java.util.List) v3_1.d);
                v12_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.c);
                v13_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v3_1.b);
                v14_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 4:
                v1_2 = ((java.util.List) v3_1.h);
                v5_1 = ((String) v3_1.g);
                v10_6 = ((java.util.List) v3_1.f);
                v11_6 = ((java.util.List) v3_1.e);
                v12_6 = ((java.util.List) v3_1.d);
                v13_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.c);
                v14_8 = ((com.yunke.common.net.entity.GroupSettingEntity) v3_1.b);
                v15_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 5:
                v1_2 = ((java.util.List) v3_1.h);
                v5_1 = ((String) v3_1.g);
                v10_6 = ((java.util.List) v3_1.f);
                v11_6 = ((java.util.List) v3_1.e);
                v12_6 = ((java.util.List) v3_1.d);
                v13_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.c);
                v14_8 = ((com.yunke.common.net.entity.GroupSettingEntity) v3_1.b);
                v15_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 6:
                v1_2 = ((java.util.List) v3_1.h);
                v5_1 = ((String) v3_1.g);
                v10_2 = ((java.util.List) v3_1.f);
                v11_2 = ((java.util.List) v3_1.e);
                v12_2 = ((java.util.List) v3_1.d);
                v13_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.c);
                v14_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v3_1.b);
                v15_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 7:
                v1_2 = ((java.util.List) v3_1.h);
                v5_1 = ((String) v3_1.g);
                v10_2 = ((java.util.List) v3_1.f);
                v11_2 = ((java.util.List) v3_1.e);
                v12_2 = ((java.util.List) v3_1.d);
                v13_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.c);
                v14_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v3_1.b);
                v15_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v6_0 = 1000;
                break;
            case 8:
                v1_2 = ((java.util.List) v3_1.h);
                v5_1 = ((String) v3_1.g);
                v10_2 = ((java.util.List) v3_1.f);
                v11_2 = ((java.util.List) v3_1.e);
                v12_2 = ((java.util.List) v3_1.d);
                v13_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.c);
                v14_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v3_1.b);
                v15_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v16_1 = 1000;
                break;
            case 9:
                v1_2 = ((java.util.List) v3_1.h);
                v5_1 = ((String) v3_1.g);
                String v10_22 = ((java.util.List) v3_1.f);
                Object v11_24 = ((java.util.List) v3_1.e);
                long v12_24 = ((java.util.List) v3_1.d);
                Object v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.c);
                int v14_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v3_1.b);
                int v15_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v11_0 = v10_22;
                v10_0 = v15_1;
                v15_2 = v14_1;
                v14_2 = v13_1;
                v13_2 = v12_24;
                v12_0 = v11_24;
                v16_1 = 1000;
                break;
            case 10:
                v1_2 = ((java.util.List) v3_1.h);
                v5_1 = ((String) v3_1.g);
                v11_0 = ((java.util.List) v3_1.f);
                v12_0 = ((java.util.List) v3_1.e);
                v13_2 = ((java.util.List) v3_1.d);
                v14_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.c);
                v15_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v3_1.b);
                v10_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v16_1 = 1000;
                break;
            case 11:
                v1_2 = ((java.util.List) v3_1.g);
                v5_13 = ((java.util.List) v3_1.f);
                v11_17 = ((java.util.List) v3_1.e);
                v12_16 = ((java.util.List) v3_1.d);
                v13_17 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.c);
                v14_15 = ((com.yunke.common.net.entity.GroupSettingEntity) v3_1.b);
                v15_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v16_1 = 1000;
                break;
            case 12:
                v1_13 = ((String) v3_1.g);
                v5_13 = ((java.util.List) v3_1.f);
                v11_17 = ((java.util.List) v3_1.e);
                v12_16 = ((java.util.List) v3_1.d);
                v13_17 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.c);
                v14_15 = ((com.yunke.common.net.entity.GroupSettingEntity) v3_1.b);
                v15_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v16_1 = 1000;
                break;
            case 13:
                v1_13 = ((String) v3_1.g);
                v5_13 = ((java.util.List) v3_1.f);
                v11_17 = ((java.util.List) v3_1.e);
                v12_16 = ((java.util.List) v3_1.d);
                v13_17 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.c);
                v14_15 = ((com.yunke.common.net.entity.GroupSettingEntity) v3_1.b);
                v15_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v16_1 = 1000;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v5_1 = v1_13;
        v1_8 = v5_13;
        v10_9 = v11_17;
        v11_9 = v12_16;
        v12_9 = v13_17;
        v13_11 = v14_15;
        v14_11 = v15_15;
        if (kotlin.jvm.internal.Intrinsics.areEqual(v5_1, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.c)) {
            v7_0 = v16_1;
        } else {
            return new kotlin.Triple(v11_9, v5_1, v10_9);
        }
    }

    public final Object o(com.yunke.common.net.entity.TaskEntity p32, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p33, kotlin.coroutines.Continuation p34)
    {
        Object v1_1;
        int v2_0;
        if (!(p34 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$f)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$f(this, p34);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$f) p34);
            int v2_20 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$f) p34).n;
            if ((v2_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$f) p34).n = (v2_20 - -2147483648);
                v2_0 = this;
            }
        }
        java.util.ArrayList v7_0;
        int v12_6;
        int v0_45;
        java.util.ArrayList v7_2;
        Object v4_40;
        java.util.ArrayList v7_4;
        Object v26_0;
        int v12_12;
        java.util.List v10_23;
        java.util.ArrayList v7_9;
        java.util.List v10_26;
        String v14_1;
        Object v27_0;
        int v0_128;
        String v14_2;
        java.util.ArrayList v7_16;
        java.util.List v10_32;
        int v0_62;
        int v0_63;
        java.util.ArrayList v7_21;
        int v0_65;
        int v0_66;
        Object v11_1;
        int v0_68;
        java.util.ArrayList v7_25;
        int v0_69;
        int v2_6;
        int v0_71;
        java.util.ArrayList v7_27;
        int v0_1;
        Object v11_6;
        java.util.ArrayList v7_29;
        Object v13_1;
        int v0_2;
        int v0_74;
        Object v13_2;
        Object v11_10;
        int v0_77;
        java.util.ArrayList v7_34;
        int v0_79;
        Object v6_0;
        java.util.ArrayList v7_36;
        Object v6_1;
        int v2_17;
        int v0_82;
        Object v1_2;
        Object v4_3;
        Object v6_4;
        java.util.ArrayList v7_40;
        Object v4_4;
        int v0_12;
        Object v11_17;
        Object v1_3;
        Object v4_6;
        int v18_0;
        Object v1_6;
        int v0_87;
        Object v6_8;
        int v0_89;
        Object v1_9;
        Object v11_23;
        java.util.List v15_1;
        Object v4_10;
        java.util.List v15_2;
        Object v1_11;
        int v0_92;
        Object v1_12;
        Object v11_26;
        Object v4_14;
        Object v6_15;
        Object v4_18;
        int v0_98;
        java.util.List v10_0;
        java.util.List v22_0;
        int v17_0;
        com.yunke.common.net.entity.GroupFriendsEntity v19_0;
        java.util.List v10_1;
        Object v4_21;
        java.util.List v10_2;
        java.util.List v10_4;
        int v17_3;
        Object v4_24;
        int v0_32;
        java.util.List v10_5;
        Object v6_27;
        java.util.List v10_7;
        Object v11_40;
        Object v4_28;
        Object v4_31;
        Object v6_32;
        int v17_12;
        int v12_1;
        int v12_2;
        int v17_14;
        int v0_13 = v1_1.l;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.ArrayList v5_21 = "---进去群管理失败---";
        String v8_10 = "群公告";
        switch (v1_1.n) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_13);
                Object v4_43 = p32.getGroups();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_43, "taskEntity.groups");
                v6_4 = new kotlin.collections.ArrayDeque(v4_43);
                v4_10 = v1_1;
                v10_5 = v2_0;
                v0_32 = p32;
                v1_3 = p33;
                if (v6_4.isEmpty()) {
                    int v0_95 = v0_32.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_95, "taskEntity.taskKey");
                    v4_10.a = 0;
                    v4_10.b = 0;
                    v4_10.c = 0;
                    v4_10.d = 0;
                    v4_10.e = 0;
                    v4_10.n = 26;
                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.f0(v0_95, v4_10) != v3_0) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        return v3_0;
                    }
                } else {
                    v7_40 = ((com.yunke.common.net.entity.GroupSettingEntity) v6_4.removeFirst());
                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.b.clear();
                    Object v11_30 = com.yunke.helper.script.Script.a.n();
                    int v12_17 = com.yunke.util.GsonUtils.a.d(v7_40);
                    Object v13_7 = new StringBuilder();
                    v13_7.append("---firstGroup--");
                    v13_7.append(v12_17);
                    com.yunke.util.j.c(v11_30, v13_7.toString());
                    v4_10.a = v10_5;
                    v4_10.b = v0_32;
                    v4_10.c = v1_3;
                    v4_10.d = v6_4;
                    v4_10.e = v7_40;
                    v4_10.n = 1;
                    Object v11_32 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.m(v4_10);
                    if (v11_32 != v3_0) {
                        v10_4 = v0_32;
                        v0_92 = v11_32;
                        v11_26 = v10_5;
                        v6_0 = v1_3;
                        v1_1 = v4_10;
                        v4_6 = v6_4;
                        v0_98 = ((String) v0_92);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v0_98);
                        if (v0_98 == 0) {
                            int v17_23 = v11_26;
                            if (v0_98 == 0) {
                                v11_6 = v17_23;
                                int v0_101 = v7_40.getMembers();
                                if ((v0_101 != 0) && (!v0_101.isEmpty())) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_40, "firstGroup");
                                    v1_1.a = v11_6;
                                    v1_1.b = v10_4;
                                    v1_1.c = v6_0;
                                    v1_1.d = v4_6;
                                    v1_1.e = v7_40;
                                    v1_1.n = 5;
                                    v0_82 = v11_6.n(v7_40, 500, v6_0, v1_1);
                                    if (v0_82 != v3_0) {
                                        v6_27 = v1_1;
                                        v1_3 = v6_0;
                                        v10_26 = v4_6;
                                        v4_31 = v7_40;
                                        v7_29 = v10_4;
                                        int v0_106 = ((kotlin.Triple) v0_82);
                                        int v12_28 = ((java.util.List) v0_106.component1());
                                        Object v13_13 = ((String) v0_106.component2());
                                        v0_106.component3();
                                        if ((android.text.TextUtils.isEmpty(v13_13)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v13_13, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.g))) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("好友选择完毕，准备新建群聊");
                                            v6_27.a = v11_6;
                                            v6_27.b = v7_29;
                                            v6_27.c = v1_3;
                                            v6_27.d = v10_26;
                                            v6_27.e = v4_31;
                                            v6_27.f = v12_28;
                                            v6_27.n = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6_27) != v3_0) {
                                                v7_27 = v1_3;
                                                v1_1 = v6_27;
                                                v6_4 = v10_26;
                                                v10_23 = v7_29;
                                                v0_79 = v12_28;
                                                v1_1.a = v11_6;
                                                v1_1.b = v10_23;
                                                v1_1.c = v7_27;
                                                v1_1.d = v6_4;
                                                v1_1.e = v4_31;
                                                v1_1.f = v0_79;
                                                v1_1.n = 7;
                                                int v12_30 = v11_6.d(v1_1);
                                                if (v12_30 != v3_0) {
                                                    v17_14 = v11_6;
                                                    v11_23 = v10_23;
                                                    v10_7 = v7_27;
                                                    v7_25 = v1_1;
                                                    v1_11 = v0_79;
                                                    v0_77 = v12_30;
                                                    if (((Boolean) v0_77).booleanValue()) {
                                                        int v12_31 = v17_14;
                                                        if (v1_11 != null) {
                                                            v10_7.f().addAll(v1_11);
                                                        }
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("成功进入群聊界面，请勿操作屏幕");
                                                        v7_25.a = v12_31;
                                                        v7_25.b = v11_23;
                                                        v7_25.c = v10_7;
                                                        v7_25.d = v6_4;
                                                        v7_25.e = v4_31;
                                                        v7_25.f = 0;
                                                        v7_25.n = 9;
                                                        v0_74 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.K("群聊", 1, v7_25);
                                                        if (v0_74 != v3_0) {
                                                            v1_1 = v7_25;
                                                            v7_21 = v11_23;
                                                            v17_12 = v12_31;
                                                            int v0_122 = ((String) v0_74);
                                                            if (v0_122 == 0) {
                                                                v12_12 = v17_12;
                                                                int v0_124 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                Object v11_37 = v4_31.getNickname();
                                                                Object v13_18 = new StringBuilder();
                                                                v13_18.append("准备设置群聊名称：");
                                                                v13_18.append(v11_37);
                                                                v0_124.f(v13_18.toString());
                                                                int v0_125 = v4_31.getNickname();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_125, "firstGroup.nickname");
                                                                if (v0_125.length() <= 0) {
                                                                    v0_66 = 0;
                                                                    v11_40 = 0;
                                                                    Object v13_30 = v4_31.getAnnouncement();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_30, "firstGroup.announcement");
                                                                    if (v13_30.length() <= 0) {
                                                                        v1_1.a = v12_12;
                                                                        v1_1.b = v7_21;
                                                                        v1_1.c = v10_7;
                                                                        v1_1.d = v6_4;
                                                                        v1_1.e = v4_31;
                                                                        v1_1.f = 0;
                                                                        v1_1.i = v11_40;
                                                                        v1_1.j = v0_66;
                                                                        v1_1.n = 19;
                                                                        Object v13_51 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.U("群管理", v1_1);
                                                                        if (v13_51 != v3_0) {
                                                                            v14_1 = v7_21;
                                                                            v17_3 = v12_12;
                                                                            v12_1 = v6_4;
                                                                            v6_1 = v11_40;
                                                                            v11_1 = v4_31;
                                                                            v4_4 = v0_66;
                                                                            v0_62 = v13_51;
                                                                            v13_1 = v10_7;
                                                                            int v0_144 = ((String) v0_62);
                                                                            if (v0_144 == 0) {
                                                                                v15_1 = v17_3;
                                                                                v10_2 = new kotlin.jvm.internal.Ref$IntRef();
                                                                                v7_2 = new kotlin.jvm.internal.Ref$IntRef();
                                                                                if (v11_1.getForbidRename() < 0) {
                                                                                    v17_0 = v5_21;
                                                                                    v0_1 = 0;
                                                                                    if (v11_1.getForbidAddContact() < 0) {
                                                                                        v18_0 = v8_10;
                                                                                        String v8 = 1;
                                                                                        int v32_1;
                                                                                        int v2_7 = v11_1.getMembers();
                                                                                        if ((v2_7 != 0) && (!v2_7.isEmpty())) {
                                                                                            int v2_9 = v11_1.getMembers();
                                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "firstGroup.members");
                                                                                            java.util.ArrayList v5_8 = new java.util.ArrayList();
                                                                                            int v2_10 = v2_9.iterator();
                                                                                            while (v2_10.hasNext()) {
                                                                                                String v8_9 = v2_10.next();
                                                                                                int v32_2 = v0_1;
                                                                                                java.util.ArrayList v33_2 = v2_10;
                                                                                                if (((com.yunke.common.net.entity.GroupFriendsEntity) v8_9).getAction() == 3) {
                                                                                                    v5_8.add(v8_9);
                                                                                                }
                                                                                                v0_1 = v32_2;
                                                                                                v2_10 = v33_2;
                                                                                            }
                                                                                            v32_1 = v0_1;
                                                                                            if (!v5_8.isEmpty()) {
                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置管理员");
                                                                                                v1_1.a = v15_1;
                                                                                                v1_1.b = v14_1;
                                                                                                v1_1.c = v13_1;
                                                                                                v1_1.d = v12_1;
                                                                                                v1_1.e = v11_1;
                                                                                                v1_1.f = v10_2;
                                                                                                v1_1.g = v7_2;
                                                                                                v1_1.h = v5_8;
                                                                                                v1_1.i = v6_1;
                                                                                                v1_1.j = v4_4;
                                                                                                v1_1.n = 23;
                                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                                                    v14_2 = v12_1;
                                                                                                    v12_2 = v14_1;
                                                                                                    v4_3 = v4_4;
                                                                                                    v0_12 = v10_2;
                                                                                                    v10_0 = v7_2;
                                                                                                    v7_0 = v5_8;
                                                                                                    java.util.ArrayList v7_1 = kotlin.collections.CollectionsKt.toMutableList(v7_0);
                                                                                                    v1_1.a = v15_1;
                                                                                                    v1_1.b = v12_2;
                                                                                                    v1_1.c = v13_1;
                                                                                                    v1_1.d = v14_2;
                                                                                                    v1_1.e = v11_1;
                                                                                                    v1_1.f = v0_12;
                                                                                                    v1_1.g = v10_0;
                                                                                                    v1_1.h = 0;
                                                                                                    v1_1.i = v6_1;
                                                                                                    v1_1.j = v4_3;
                                                                                                    v1_1.n = 24;
                                                                                                    java.util.ArrayList v5_10 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript.a.g(v7_1, v1_1);
                                                                                                    if (v5_10 != v3_0) {
                                                                                                        v7_2 = v10_0;
                                                                                                        v10_1 = v13_1;
                                                                                                        v13_2 = v15_1;
                                                                                                        v15_2 = v0_12;
                                                                                                        v0_13 = v5_10;
                                                                                                        int v0_14 = ((kotlin.Pair) v0_13);
                                                                                                        if (v0_14.getFirst() == null) {
                                                                                                            java.util.ArrayList v5_13 = ((java.util.Collection) v0_14.getSecond());
                                                                                                            if ((v5_13 != null) && (!v5_13.isEmpty())) {
                                                                                                                java.util.ArrayList v5_16 = ((java.util.Collection) v0_14.getSecond());
                                                                                                                if ((v5_16 != null) && (!v5_16.isEmpty())) {
                                                                                                                    java.util.ArrayList v5_18 = v10_1.f();
                                                                                                                    int v0_16 = v0_14.getSecond();
                                                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_16);
                                                                                                                    v5_18.addAll(((java.util.Collection) v0_16));
                                                                                                                }
                                                                                                                v27_0 = v4_3;
                                                                                                                v22_0 = v6_1;
                                                                                                                v6_0 = v10_1;
                                                                                                                v19_0 = v13_2;
                                                                                                                v10_2 = v15_2;
                                                                                                                v26_0 = 1;
                                                                                                                v6_0.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.i(v19_0, v11_1.getId(), 1, v22_0, 0, v10_2.element, v7_2.element, v26_0, v27_0, 8, 0));
                                                                                                                v10_4 = v12_2;
                                                                                                                v4_6 = v14_2;
                                                                                                                v7_4 = v19_0;
                                                                                                                v1_1.a = v7_4;
                                                                                                                v1_1.b = v10_4;
                                                                                                                v1_1.c = v6_0;
                                                                                                                v1_1.d = v4_6;
                                                                                                                v1_1.e = 0;
                                                                                                                v1_1.f = 0;
                                                                                                                v1_1.g = 0;
                                                                                                                v1_1.n = 25;
                                                                                                                if (v7_4.p(v6_0, v1_1) != v3_0) {
                                                                                                                    v4_10 = v1_1;
                                                                                                                    v1_3 = v6_0;
                                                                                                                    v6_4 = v4_6;
                                                                                                                    v0_32 = v10_4;
                                                                                                                    v10_5 = v7_4;
                                                                                                                    v5_21 = v17_0;
                                                                                                                    v8_10 = v18_0;
                                                                                                                } else {
                                                                                                                    return v3_0;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        java.util.ArrayList v5_20 = com.yunke.helper.script.Script.a.n();
                                                                                                        int v0_18 = v0_14.getFirst();
                                                                                                        String v8_8 = new StringBuilder();
                                                                                                        v8_8.append("---群管理员设置失败---");
                                                                                                        v8_8.append(v0_18);
                                                                                                        com.yunke.util.j.c(v5_20, v8_8.toString());
                                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群管理员设置失败");
                                                                                                        v27_0 = v4_3;
                                                                                                        v22_0 = v6_1;
                                                                                                        v6_0 = v10_1;
                                                                                                        v19_0 = v13_2;
                                                                                                        v10_2 = v15_2;
                                                                                                        v26_0 = 2;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            v32_1 = v0_1;
                                                                                        }
                                                                                        v14_2 = v12_1;
                                                                                        v12_2 = v14_1;
                                                                                        v26_0 = v32_1;
                                                                                        v27_0 = v4_4;
                                                                                        v22_0 = v6_1;
                                                                                        v6_0 = v13_1;
                                                                                        v19_0 = v15_1;
                                                                                    } else {
                                                                                        java.util.ArrayList v5_3;
                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置禁止互相添加为联系人");
                                                                                        v18_0 = v8_10;
                                                                                        if (v11_1.getForbidAddContact() != 1) {
                                                                                            v5_3 = 0;
                                                                                        } else {
                                                                                            v5_3 = 1;
                                                                                        }
                                                                                        v1_1.a = v15_1;
                                                                                        v1_1.b = v14_1;
                                                                                        v1_1.c = v13_1;
                                                                                        v1_1.d = v12_1;
                                                                                        v1_1.e = v11_1;
                                                                                        v1_1.f = v10_2;
                                                                                        v1_1.g = v7_2;
                                                                                        v1_1.i = v6_1;
                                                                                        v1_1.j = v4_4;
                                                                                        v1_1.k = v0_1;
                                                                                        v1_1.n = 22;
                                                                                        int v2_5 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.J("禁止互相添加为联系人", v5_3, v1_1);
                                                                                        if (v2_5 != v3_0) {
                                                                                            v1_2 = v0_1;
                                                                                            v0_2 = v2_5;
                                                                                            v2_6 = v1_1;
                                                                                            int v0_4;
                                                                                            if (((String) v0_2) == null) {
                                                                                                v0_4 = 0;
                                                                                            } else {
                                                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---设置禁止互相添加为联系人失败---");
                                                                                                v7_2.element = 2;
                                                                                                v0_4 = kotlin.Unit.INSTANCE;
                                                                                            }
                                                                                            if (v0_4 == 0) {
                                                                                                v7_2.element = 1;
                                                                                            }
                                                                                            v0_1 = v1_2;
                                                                                            v1_1 = v2_6;
                                                                                        } else {
                                                                                            return v3_0;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    int v2_25;
                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置禁止改群名");
                                                                                    v17_0 = v5_21;
                                                                                    if (v11_1.getForbidRename() != 1) {
                                                                                        v2_25 = 0;
                                                                                    } else {
                                                                                        v2_25 = 1;
                                                                                    }
                                                                                    v1_1.a = v15_1;
                                                                                    v1_1.b = v14_1;
                                                                                    v1_1.c = v13_1;
                                                                                    v1_1.d = v12_1;
                                                                                    v1_1.e = v11_1;
                                                                                    v1_1.f = v10_2;
                                                                                    v1_1.g = v7_2;
                                                                                    v1_1.i = v6_1;
                                                                                    v1_1.j = v4_4;
                                                                                    v1_1.k = 0;
                                                                                    v1_1.n = 21;
                                                                                    v0_45 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.J("禁止改群名", v2_25, v1_1);
                                                                                    if (v0_45 != v3_0) {
                                                                                        v2_17 = v1_1;
                                                                                        v1_6 = 0;
                                                                                        int v0_150;
                                                                                        if (((String) v0_45) == null) {
                                                                                            v0_150 = 0;
                                                                                        } else {
                                                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---设置改群名失败---");
                                                                                            v10_2.element = 2;
                                                                                            v0_150 = kotlin.Unit.INSTANCE;
                                                                                        }
                                                                                        if (v0_150 == 0) {
                                                                                            v10_2.element = 1;
                                                                                        }
                                                                                        v0_1 = v1_6;
                                                                                        v1_1 = v2_17;
                                                                                    } else {
                                                                                        return v3_0;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                Object v4_8 = com.yunke.helper.script.Script.a.n();
                                                                                Object v6_3 = new StringBuilder();
                                                                                v6_3.append(v5_21);
                                                                                v6_3.append(v0_144);
                                                                                com.yunke.util.j.c(v4_8, v6_3.toString());
                                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入群聊信息界面失败，准备创建下一个群聊");
                                                                                java.util.List v15_3 = v17_3;
                                                                                v13_1.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.i(v17_3, v11_1.getId(), 1, 0, 0, 0, 0, 0, 0, 252, 0));
                                                                                v1_1.a = v15_3;
                                                                                v1_1.b = v14_1;
                                                                                v1_1.c = v13_1;
                                                                                v1_1.d = v12_1;
                                                                                v1_1.e = 0;
                                                                                v1_1.n = 20;
                                                                                if (v15_3.p(v13_1, v1_1) != v3_0) {
                                                                                    v4_10 = v1_1;
                                                                                    v6_4 = v12_1;
                                                                                    v1_3 = v13_1;
                                                                                    v0_32 = v14_1;
                                                                                    v10_5 = v15_3;
                                                                                } else {
                                                                                    return v3_0;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v3_0;
                                                                        }
                                                                    } else {
                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置群公告");
                                                                        v1_1.a = v12_12;
                                                                        v1_1.b = v7_21;
                                                                        v1_1.c = v10_7;
                                                                        v1_1.d = v6_4;
                                                                        v1_1.e = v4_31;
                                                                        v1_1.i = v11_40;
                                                                        v1_1.n = 14;
                                                                        v0_68 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.U(v8_10, v1_1);
                                                                        if (v0_68 != v3_0) {
                                                                            v6_8 = v4_31;
                                                                            v4_18 = v11_40;
                                                                            v11_10 = v7_21;
                                                                            v7_9 = v6_4;
                                                                            int v0_135 = ((String) v0_68);
                                                                            if (v0_135 == 0) {
                                                                                Object v13_34 = v6_8.getAnnouncement();
                                                                                v1_1.a = v12_12;
                                                                                v1_1.b = v11_10;
                                                                                v1_1.c = v10_7;
                                                                                v1_1.d = v7_9;
                                                                                v1_1.e = v6_8;
                                                                                v1_1.i = v4_18;
                                                                                v1_1.n = 16;
                                                                                v0_65 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.j(v13_34, v1_1);
                                                                                if (v0_65 != v3_0) {
                                                                                    int v0_137 = ((String) v0_65);
                                                                                    if (v0_137 == 0) {
                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群公告设置成功");
                                                                                        Object v13_39 = com.yunke.rpa.api.By.a.R0("查看全部群成员").w0(1);
                                                                                        v1_1.a = v12_12;
                                                                                        v1_1.b = v11_10;
                                                                                        v1_1.c = v10_7;
                                                                                        v1_1.d = v7_9;
                                                                                        v1_1.e = v6_8;
                                                                                        v1_1.f = v0_137;
                                                                                        v1_1.i = v4_18;
                                                                                        v1_1.n = 18;
                                                                                        if (v13_39.l0(5000, v1_1) != v3_0) {
                                                                                            v4_14 = v0_137;
                                                                                            v0_63 = v4_18;
                                                                                            Object v4_45;
                                                                                            if (v4_14 != null) {
                                                                                                v4_45 = 2;
                                                                                            } else {
                                                                                                v4_45 = 1;
                                                                                            }
                                                                                            v11_40 = v0_63;
                                                                                            v0_66 = v4_45;
                                                                                            v4_31 = v6_8;
                                                                                            v6_4 = v7_9;
                                                                                            v7_21 = v11_10;
                                                                                        } else {
                                                                                            return v3_0;
                                                                                        }
                                                                                    } else {
                                                                                        Object v13_42 = com.yunke.helper.script.Script.a.n();
                                                                                        String v14_27 = new StringBuilder();
                                                                                        v14_27.append("---群公告设置失败---");
                                                                                        v14_27.append(v0_137);
                                                                                        com.yunke.util.j.c(v13_42, v14_27.toString());
                                                                                        v1_1.a = v12_12;
                                                                                        v1_1.b = v11_10;
                                                                                        v1_1.c = v10_7;
                                                                                        v1_1.d = v7_9;
                                                                                        v1_1.e = v6_8;
                                                                                        v1_1.f = v0_137;
                                                                                        v1_1.i = v4_18;
                                                                                        v1_1.n = 17;
                                                                                        if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.b(v1_1) != v3_0) {
                                                                                            v4_14 = v0_137;
                                                                                            v0_63 = v4_18;
                                                                                        } else {
                                                                                            return v3_0;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    return v3_0;
                                                                                }
                                                                            } else {
                                                                                Object v13_46 = com.yunke.helper.script.Script.a.n();
                                                                                String v14_31 = new StringBuilder();
                                                                                v14_31.append(v5_21);
                                                                                v14_31.append(v0_135);
                                                                                com.yunke.util.j.c(v13_46, v14_31.toString());
                                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入群管理失败");
                                                                                v1_1.a = v12_12;
                                                                                v1_1.b = v11_10;
                                                                                v1_1.c = v10_7;
                                                                                v1_1.d = v7_9;
                                                                                v1_1.e = v6_8;
                                                                                v1_1.i = v4_18;
                                                                                v1_1.j = 2;
                                                                                v1_1.n = 15;
                                                                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.b(v1_1) != v3_0) {
                                                                                    v0_66 = 2;
                                                                                    v11_40 = v4_18;
                                                                                    v4_31 = v6_8;
                                                                                    v6_4 = v7_9;
                                                                                    v7_21 = v11_10;
                                                                                } else {
                                                                                    return v3_0;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v3_0;
                                                                        }
                                                                    }
                                                                } else {
                                                                    Object v13_19 = v4_31.getNickname();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_19, "firstGroup.nickname");
                                                                    v1_1.a = v12_12;
                                                                    v1_1.b = v7_21;
                                                                    v1_1.c = v10_7;
                                                                    v1_1.d = v6_4;
                                                                    v1_1.e = v4_31;
                                                                    v1_1.i = 0;
                                                                    v1_1.n = 11;
                                                                    v0_71 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.i("未设置群名", v13_19, v1_1);
                                                                    if (v0_71 != v3_0) {
                                                                        v11_17 = v7_21;
                                                                        v7_16 = v6_4;
                                                                        v6_15 = v4_31;
                                                                        v4_28 = v1_1;
                                                                        v1_9 = 0;
                                                                        v0_128 = ((String) v0_71);
                                                                        if (v0_128 == 0) {
                                                                            int v0_129;
                                                                            if (v0_128 != 0) {
                                                                                v0_129 = 2;
                                                                            } else {
                                                                                v0_129 = 1;
                                                                            }
                                                                            Object v13_28 = com.yunke.rpa.api.By.a.R0(v8_10).w0(1);
                                                                            v4_28.a = v12_12;
                                                                            v4_28.b = v11_17;
                                                                            v4_28.c = v10_7;
                                                                            v4_28.d = v7_16;
                                                                            v4_28.e = v6_15;
                                                                            v4_28.f = 0;
                                                                            v4_28.i = v0_129;
                                                                            v4_28.j = v1_9;
                                                                            v4_28.n = 13;
                                                                            if (v13_28.l0(5000, v4_28) != v3_0) {
                                                                                v4_21 = v0_129;
                                                                                v0_66 = v1_9;
                                                                                v1_1 = v4_28;
                                                                                v11_40 = v4_21;
                                                                                v4_31 = v6_15;
                                                                                v6_4 = v7_16;
                                                                                v7_21 = v11_17;
                                                                            } else {
                                                                                return v3_0;
                                                                            }
                                                                        } else {
                                                                            Object v13_23 = com.yunke.helper.script.Script.a.n();
                                                                            String v14_11 = new StringBuilder();
                                                                            v14_11.append("---群名设置失败---");
                                                                            v14_11.append(v0_128);
                                                                            com.yunke.util.j.c(v13_23, v14_11.toString());
                                                                            v4_28.a = v12_12;
                                                                            v4_28.b = v11_17;
                                                                            v4_28.c = v10_7;
                                                                            v4_28.d = v7_16;
                                                                            v4_28.e = v6_15;
                                                                            v4_28.f = v0_128;
                                                                            v4_28.i = v1_9;
                                                                            v4_28.n = 12;
                                                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.b(v4_28) != v3_0) {
                                                                                v4_24 = v0_128;
                                                                                v0_69 = v1_9;
                                                                                v1_1 = v4_28;
                                                                                v1_9 = v0_69;
                                                                                v0_128 = v4_24;
                                                                                v4_28 = v1_1;
                                                                            } else {
                                                                                return v3_0;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v3_0;
                                                                    }
                                                                }
                                                            } else {
                                                                Object v11_3 = com.yunke.helper.script.Script.a.n();
                                                                int v12_5 = new StringBuilder();
                                                                v12_5.append("---点击群聊顶部更多失败---");
                                                                v12_5.append(v0_122);
                                                                com.yunke.util.j.c(v11_3, v12_5.toString());
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入群聊信息界面失败，准备创建下一个群聊");
                                                                v12_6 = v17_12;
                                                                v10_7.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.i(v17_12, v4_31.getId(), 1, 0, 0, 0, 0, 0, 0, 252, 0));
                                                                v1_1.a = v12_6;
                                                                v1_1.b = v7_21;
                                                                v1_1.c = v10_7;
                                                                v1_1.d = v6_4;
                                                                v1_1.e = 0;
                                                                v1_1.n = 10;
                                                                if (v12_6.p(v10_7, v1_1) != v3_0) {
                                                                    v4_10 = v1_1;
                                                                    v0_32 = v7_21;
                                                                    v1_3 = v10_7;
                                                                    v10_5 = v12_6;
                                                                } else {
                                                                    return v3_0;
                                                                }
                                                            }
                                                        } else {
                                                            return v3_0;
                                                        }
                                                    } else {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("新建群聊失败，没有自动进入新群聊");
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---没有自动进入群聊---");
                                                        v12_6 = v17_14;
                                                        v10_7.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.i(v17_14, v4_31.getId(), 4, 0, 0, 0, 0, 0, 0, 252, 0));
                                                        v7_25.a = v12_6;
                                                        v7_25.b = v11_23;
                                                        v7_25.c = v10_7;
                                                        v7_25.d = v6_4;
                                                        v7_25.e = 0;
                                                        v7_25.f = 0;
                                                        v7_25.n = 8;
                                                        if (v12_6.p(v10_7, v7_25) != v3_0) {
                                                            v4_10 = v7_25;
                                                            v1_3 = v10_7;
                                                            v0_32 = v11_23;
                                                        } else {
                                                            return v3_0;
                                                        }
                                                    }
                                                } else {
                                                    return v3_0;
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            v4_10 = v6_27;
                                            v0_32 = v7_29;
                                            v6_4 = v10_26;
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    v17_0 = v5_21;
                                    v18_0 = v8_10;
                                    v7_4 = v11_6;
                                }
                            } else {
                                Object v11_5 = com.yunke.helper.script.Script.a.n();
                                int v12_8 = new StringBuilder();
                                v12_8.append("---点击顶部新建群聊失败---");
                                v12_8.append(v0_98);
                                com.yunke.util.j.c(v11_5, v12_8.toString());
                                v11_6 = v17_23;
                                v6_0.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.i(v17_23, v7_40.getId(), 3, 0, 0, 0, 0, 0, 0, 252, 0));
                                v1_1.a = v11_6;
                                v1_1.b = v10_4;
                                v1_1.c = v6_0;
                                v1_1.d = v4_6;
                                v1_1.e = 0;
                                v1_1.n = 4;
                                if (v11_6.p(v6_0, v1_1) != v3_0) {
                                    v4_10 = v1_1;
                                    v1_3 = v6_0;
                                    v6_4 = v4_6;
                                    v0_32 = v10_4;
                                } else {
                                    return v3_0;
                                }
                            }
                        } else {
                            v1_1.a = v11_26;
                            v1_1.b = v10_4;
                            v1_1.c = v6_0;
                            v1_1.d = v4_6;
                            v1_1.e = v7_40;
                            v1_1.n = 2;
                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.r0(v1_1) != v3_0) {
                                v0_89 = v7_40;
                                v7_36 = v10_4;
                                v10_32 = v11_26;
                                v1_1.a = v10_32;
                                v1_1.b = v7_36;
                                v1_1.c = v6_0;
                                v1_1.d = v4_6;
                                v1_1.e = v0_89;
                                v1_1.n = 3;
                                Object v11_34 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.m(v1_1);
                                if (v11_34 != v3_0) {
                                    v1_12 = v0_89;
                                    v0_87 = v11_34;
                                    v11_26 = v10_32;
                                    v10_4 = v7_36;
                                    v7_34 = v6_0;
                                    v6_32 = v4_6;
                                    v4_40 = v1_1;
                                    v0_98 = ((String) v0_87);
                                    int v12_26 = com.yunke.helper.script.Script.a.n();
                                    Object v13_9 = new StringBuilder();
                                    v13_9.append("clickMainAddDialogError==");
                                    v13_9.append(v0_98);
                                    com.yunke.util.j.a(v12_26, v13_9.toString());
                                    v7_40 = v1_12;
                                    v1_1 = v4_40;
                                    v4_6 = v6_32;
                                    v6_0 = v7_34;
                                } else {
                                    return v3_0;
                                }
                            } else {
                                return v3_0;
                            }
                        }
                    } else {
                        return v3_0;
                    }
                }
            case 1:
                int v17_20 = v0_13;
                int v0_91 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v4_6 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v6_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                java.util.ArrayList v7_38 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                java.util.List v10_34 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_20);
                v11_26 = v10_34;
                v10_4 = v7_38;
                v7_40 = v0_91;
                v0_92 = v17_20;
                break;
            case 2:
                v0_89 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v4_6 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v6_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v7_36 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v10_32 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 3:
                int v17_18 = v0_13;
                int v0_86 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                Object v4_39 = ((kotlin.collections.ArrayDeque) v1_1.d);
                Object v6_31 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                java.util.ArrayList v7_33 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                java.util.List v10_30 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_18);
                v11_26 = v10_30;
                v10_4 = v7_33;
                v7_34 = v6_31;
                v6_32 = v4_39;
                v4_40 = v1_1;
                v1_12 = v0_86;
                v0_87 = v17_18;
                break;
            case 4:
            case 8:
            case 10:
            case 20:
                int v0_84 = ((kotlin.collections.ArrayDeque) v1_1.d);
                Object v4_37 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                Object v6_29 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                java.util.ArrayList v7_31 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_13);
                v6_4 = v0_84;
                v0_32 = v6_29;
                v4_10 = v1_1;
                v1_3 = v4_37;
                v10_5 = v7_31;
                break;
            case 5:
                int v17_16 = v0_13;
                int v0_81 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                Object v4_35 = ((kotlin.collections.ArrayDeque) v1_1.d);
                Object v6_26 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v7_29 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                java.util.List v10_25 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_16);
                v6_27 = v1_1;
                v1_3 = v6_26;
                v11_6 = v10_25;
                v10_26 = v4_35;
                v4_31 = v0_81;
                v0_82 = v17_16;
                break;
            case 6:
                v0_79 = ((java.util.List) v1_1.f);
                v4_31 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v6_4 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v7_27 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v10_23 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v11_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 7:
                int v17_13 = v0_13;
                int v0_76 = ((java.util.List) v1_1.f);
                v4_31 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v6_4 = ((kotlin.collections.ArrayDeque) v1_1.d);
                java.util.ArrayList v7_24 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                java.util.List v10_21 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                Object v11_22 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_13);
                v1_11 = v0_76;
                v0_77 = v17_13;
                v17_14 = v11_22;
                v11_23 = v10_21;
                v10_7 = v7_24;
                v7_25 = v1_1;
                break;
            case 9:
                int v17_11 = v0_13;
                int v0_73 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                Object v4_30 = ((kotlin.collections.ArrayDeque) v1_1.d);
                Object v6_21 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v7_21 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                java.util.List v10_19 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_11);
                v4_31 = v0_73;
                v0_74 = v17_11;
                v17_12 = v10_19;
                v10_7 = v6_21;
                v6_4 = v4_30;
                break;
            case 11:
                int v17_10 = v0_13;
                int v0_70 = v1_1.i;
                Object v4_27 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                Object v6_18 = ((kotlin.collections.ArrayDeque) v1_1.d);
                java.util.ArrayList v7_19 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                java.util.List v10_17 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                Object v11_20 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_10);
                v12_12 = v11_20;
                v11_17 = v10_17;
                v10_7 = v7_19;
                v7_16 = v6_18;
                v6_15 = v4_27;
                v4_28 = v1_1;
                v1_9 = v0_70;
                v0_71 = v17_10;
                break;
            case 12:
                v0_69 = v1_1.i;
                v4_24 = ((String) v1_1.f);
                v6_15 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v7_16 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v10_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v11_17 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v12_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 13:
                v0_66 = v1_1.j;
                v4_21 = v1_1.i;
                v6_15 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v7_16 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v10_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v11_17 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v12_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 14:
                int v17_7 = v0_13;
                int v0_67 = v1_1.i;
                Object v4_20 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                Object v6_13 = ((kotlin.collections.ArrayDeque) v1_1.d);
                java.util.ArrayList v7_14 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                java.util.List v10_13 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                Object v11_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_7);
                v12_12 = v11_15;
                v11_10 = v10_13;
                v10_7 = v7_14;
                v7_9 = v6_13;
                v6_8 = v4_20;
                v4_18 = v0_67;
                v0_68 = v17_7;
                break;
            case 15:
                v0_66 = v1_1.j;
                v4_18 = v1_1.i;
                v6_8 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v7_9 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v10_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v11_10 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v12_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 16:
                int v17_5 = v0_13;
                int v0_64 = v1_1.i;
                Object v4_16 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                Object v6_10 = ((kotlin.collections.ArrayDeque) v1_1.d);
                java.util.ArrayList v7_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                java.util.List v10_10 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                Object v11_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_5);
                v12_12 = v11_12;
                v11_10 = v10_10;
                v10_7 = v7_11;
                v7_9 = v6_10;
                v6_8 = v4_16;
                v4_18 = v0_64;
                v0_65 = v17_5;
                break;
            case 17:
            case 18:
                v0_63 = v1_1.i;
                v4_14 = ((String) v1_1.f);
                v6_8 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v7_9 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v10_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v11_10 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v12_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_13);
                break;
            case 19:
                int v17_2 = v0_13;
                int v0_49 = v1_1.j;
                Object v4_12 = v1_1.i;
                Object v6_6 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                java.util.ArrayList v7_7 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v10_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                Object v11_8 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v12_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_2);
                v14_1 = v11_8;
                v11_1 = v6_6;
                v6_1 = v4_12;
                v4_4 = v0_49;
                v0_62 = v17_2;
                v17_3 = v12_10;
                v12_1 = v7_7;
                break;
            case 21:
                int v17_1 = v0_13;
                int v0_15 = v1_1.k;
                v4_4 = v1_1.j;
                v6_1 = v1_1.i;
                v7_2 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.g);
                v10_2 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                v11_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v12_1 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v14_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_1);
                v2_17 = v1_1;
                v1_6 = v0_15;
                v0_45 = v17_1;
                v17_0 = "---进去群管理失败---";
                break;
            case 22:
                int v17_25 = v0_13;
                int v0_142 = v1_1.k;
                v4_4 = v1_1.j;
                v6_1 = v1_1.i;
                v7_2 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.g);
                v10_2 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                v11_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v12_1 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v14_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_25);
                v2_6 = v1_1;
                v18_0 = "群公告";
                v1_2 = v0_142;
                v0_2 = v17_25;
                v17_0 = "---进去群管理失败---";
                break;
            case 23:
                v4_3 = v1_1.j;
                v6_1 = v1_1.i;
                v7_0 = ((java.util.List) v1_1.h);
                v10_0 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.g);
                Object v11_36 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                int v12_33 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                Object v13_21 = ((kotlin.collections.ArrayDeque) v1_1.d);
                String v14_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                java.util.List v15_10 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v0_131 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_13);
                v15_1 = v0_131;
                v0_12 = v11_36;
                v11_1 = v12_33;
                v12_2 = v15_10;
                v14_2 = v13_21;
                v13_1 = v14_13;
                v17_0 = "---进去群管理失败---";
                v18_0 = "群公告";
                break;
            case 24:
                v4_3 = v1_1.j;
                v6_1 = v1_1.i;
                v7_2 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.g);
                v15_2 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                v11_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v14_2 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v10_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v12_2 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v13_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_13);
                v17_0 = "---进去群管理失败---";
                v18_0 = "群公告";
                break;
            case 25:
                Object v4_25 = ((kotlin.collections.ArrayDeque) v1_1.d);
                java.util.List v15_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                Object v6_22 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v7_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_13);
                v17_0 = "---进去群管理失败---";
                v0_32 = v6_22;
                v18_0 = "群公告";
                v6_4 = v4_25;
                v4_10 = v1_1;
                v1_3 = v15_6;
                break;
            case 26:
                kotlin.ResultKt.throwOnFailure(v0_13);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v10_5 = v11_6;
    }

    public final void q(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.g = p2;
        return;
    }

    public final void r(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.f = p2;
        return;
    }

    public final void s(int p1)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.d = p1;
        return;
    }

    public final void t(int p1)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.e = p1;
        return;
    }

    public final void u(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.c = p2;
        return;
    }

    public final Object v(com.yunke.common.net.entity.TaskEntity p9, com.yunke.repository.db.table.AppInstanceModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$h v0_2;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$h)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$h(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$h) p11);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$h) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript$h) p11).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v10_1;
        String v11_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v0_2.a = this;
            v0_2.b = p9;
            v0_2.e = 1;
            v11_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.i(p10, v0_2);
            if (v11_1 != v1_1) {
                v10_1 = this;
                String v11_3 = ((String) v11_1);
                if (v11_3 == null) {
                    String v11_5 = new com.yunke.common.net.request.TaskCompleteBody();
                    v11_5.setTaskKey(p9.getTaskKey());
                    v11_5.setDoStatus(2);
                    v11_5.setUserId(com.yunke.login.l0.C().userId);
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v4_5 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession(v11_5, 0, 2, 0);
                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.b.clear();
                    String v5_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "mContext");
                    String v11_8 = com.yunke.helper.utils.AppUtils.a.k(v5_1);
                    String v5_3 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v6_2 = new StringBuilder();
                    v6_2.append("已装版本：企业微信V");
                    v6_2.append(v11_8);
                    com.yunke.util.j.a(v5_3, v6_2.toString());
                    v0_2.a = 0;
                    v0_2.b = 0;
                    v0_2.e = 3;
                    if (v10_1.o(p9, v4_5, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    v0_2.a = v11_3;
                    v0_2.b = 0;
                    v0_2.e = 2;
                    if (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.a.l(p9, v0_2) != v1_1) {
                        return v11_3;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p9 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v10_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    String v9_5 = ((String) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                    return v9_5;
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        return "";
    }
}
