package com.yunke.helper.script.wework.weworkGroup;
public final class WeworkGroupMemberManagementScript {
    public static final com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript a;
    private static boolean b;
    private static java.util.List c;
    public static final int d;

    static WeworkGroupMemberManagementScript()
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.a = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript();
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.b = 1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c = new java.util.ArrayList();
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.d = 8;
        return;
    }

    private WeworkGroupMemberManagementScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript p0, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p1, kotlin.coroutines.Continuation p2)
    {
        return p0.i(p1, p2);
    }

    private final com.yunke.common.net.request.GroupOperateLogsBody b(int p3, int p4, int p5, int p6)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v0_1 = new com.yunke.common.net.request.GroupOperateLogsBody();
        v0_1.setOperateObjectType(1);
        v0_1.setObjectId(Integer.valueOf(p3));
        v0_1.setCreateGroupStatus(p4);
        v0_1.setAddMemberStatus(p5);
        v0_1.setRemoveMemberStatus(p6);
        String v3_2 = com.yunke.helper.script.Script.a.n();
        String v4_2 = com.yunke.util.GsonUtils.a.d(v0_1);
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append("---getGroupErrorBody--");
        v5_2.append(v4_2);
        com.yunke.util.j.c(v3_2, v5_2.toString());
        return v0_1;
    }

    static synthetic com.yunke.common.net.request.GroupOperateLogsBody c(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript p1, int p2, int p3, int p4, int p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        return p1.b(p2, p3, p4, p5);
    }

    public static synthetic Object f(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript p6, com.yunke.common.net.entity.GroupSettingEntity p7, int p8, int p9, java.util.List p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p9 = 0;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.e(p7, p8, p9, p10, p11);
    }

    private final Object i(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$d v0_2;
        if (!(p6 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$d)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$d(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$d) p6);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$d) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$d) p6).d = (v1_2 - -2147483648);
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

    public static synthetic Object n(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.m(p1, p2, p3);
    }

    public final Object d(String p19, kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        if (!(p20 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$a)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$a(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$a) p20);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$a) p20).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$a) p20).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$a v7 = v1_1;
        Object v12_0;
        Object v0_1;
        Object v3_5;
        Object v0_15;
        int v4_0;
        Object v3_2;
        int v4_6;
        Object v0_4;
        Object v0_3 = v7.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_3);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--goToGroupManagement--");
                v0_15 = p19;
                v7.a = p19;
                v7.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v1_2) {
                    Object v3_22 = com.yunke.rpa.api.By.a.q("TextView").n0("查看全部群成员").w0(1);
                    v7.a = v0_15;
                    v7.d = 2;
                    Object v3_23 = v3_22.l0(3000, v7);
                    if (v3_23 != v1_2) {
                        v3_2 = v0_15;
                        v0_3 = v3_23;
                        Object v0_18 = ((com.yunke.rpa.uni.UiObject) v0_3);
                        if (v0_18 == null) {
                            v0_1 = 1;
                            v4_0 = 0;
                            if (v4_0 != 0) {
                                v7.a = v3_2;
                                v7.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--goToGroupManagement--111");
                                    v7.a = v3_2;
                                    v7.d = 5;
                                    v4_6 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.K("群成员", v0_1, v7);
                                    if (v4_6 != v1_2) {
                                        int v4_7 = ((String) v4_6);
                                        if (v4_7 == 0) {
                                            v7.a = v3_2;
                                            v7.d = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                Object v0_2 = com.yunke.rpa.api.By.a.q("TextView").r0(v3_2).w0(v0_1);
                                                v7.a = v3_2;
                                                v7.d = 7;
                                                v0_3 = v0_2.l0(2000, v7);
                                                if (v0_3 != v1_2) {
                                                    v12_0 = v3_2;
                                                    Object v3_4 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                                    if (v3_4 == null) {
                                                        v0_4 = 0;
                                                        if (v0_4 != null) {
                                                            v7.a = 0;
                                                            v7.d = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v1_2) {
                                                                return 0;
                                                            } else {
                                                            }
                                                        } else {
                                                            Object v0_10 = new StringBuilder();
                                                            v0_10.append("未找到");
                                                            v0_10.append(v12_0);
                                                            v0_10.append("成员");
                                                            return v0_10.toString();
                                                        }
                                                    } else {
                                                        v7.a = v12_0;
                                                        v7.d = 8;
                                                        if (com.yunke.rpa.uni.UiObject.C(v3_4, 0, 1, 0, v7, 4, 0) != v1_2) {
                                                            v3_5 = v12_0;
                                                            v0_4 = kotlin.Unit.INSTANCE;
                                                            v12_0 = v3_5;
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return v4_7;
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                return "未找到查看全部群成员";
                            }
                        } else {
                            v7.a = v3_2;
                            v7.d = 3;
                            v0_1 = 1;
                            if (com.yunke.rpa.uni.UiObject.C(v0_18, 0, 1, 0, v7, 4, 0) != v1_2) {
                                v4_0 = kotlin.Unit.INSTANCE;
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                Object v3_15 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_15 = v3_15;
                break;
            case 2:
                v3_2 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 3:
                v3_2 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_1 = 1;
                break;
            case 4:
                v3_2 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_1 = 1;
                break;
            case 5:
                v3_2 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v4_6 = v0_3;
                v0_1 = 1;
                break;
            case 6:
                v3_2 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_1 = 1;
                break;
            case 7:
                v3_2 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 8:
                v3_5 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_3);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    public final Object e(com.yunke.common.net.entity.GroupSettingEntity p35, int p36, int p37, java.util.List p38, kotlin.coroutines.Continuation p39)
    {
        java.util.List v3_7;
        int v0_0 = p37;
        int v1_0 = p38;
        if (!(p39 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$b)) {
            v3_7 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$b(this, p39);
        } else {
            v3_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$b) p39);
            int v4_23 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$b) p39).o;
            if ((v4_23 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$b) p39).o = (v4_23 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$b v10 = v3_7;
        int v4_5;
        java.util.List v3_11;
        java.util.Collection v5_3;
        int v19;
        int v1_9;
        java.util.Collection v5_22;
        int v14_1;
        int v1_3;
        int v7_4;
        int v0_8;
        Object v6_17;
        int v4_4;
        int v4_22;
        Object v8_6;
        int v13_15;
        int v14_5;
        Object v8_31;
        Object v6_0;
        int v2_13;
        int v12_9;
        int v9_13;
        int v1_13;
        int v0_7;
        int v7_29;
        int v13_24;
        Object v8_11;
        int v2_7;
        int v0_10;
        Object v8_8;
        java.util.Collection v15_8;
        int v0_15;
        int v9_10;
        Object v6_1;
        int v13_26;
        int v0_12;
        Object v6_4;
        java.util.Collection v5_2;
        int v2_8;
        int v7_7;
        int v9_7;
        int v1_6;
        int v0_3;
        int v14_6;
        java.util.Collection v5_4;
        int v1_7;
        java.util.List v3_1;
        int v1_11;
        int v7_2;
        int v13_19;
        int v9_3;
        Object v6_2;
        int v14_9;
        java.util.Collection v15_3;
        int v14_11;
        int v9_19;
        int v2_9 = v10.m;
        java.util.List v3_8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v12_0 = "---内部拉人结果异常---";
        switch (v10.o) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_9);
                int v2_12 = new java.util.ArrayList();
                java.util.Collection v5_7 = com.yunke.helper.script.Script.a.n();
                Object v6_6 = com.yunke.util.GsonUtils.a.d(p38);
                int v7_11 = new StringBuilder();
                v7_11.append("back===");
                v7_11.append(p37);
                v7_11.append("---labList");
                v7_11.append(v6_6);
                com.yunke.util.j.a(v5_7, v7_11.toString());
                if (p37 != null) {
                    v4_5 = v2_12;
                    v9_13 = 0;
                    v13_19 = 0;
                    v14_6 = 0;
                    v2_13 = p38;
                    v1_9 = p37;
                    v0_10 = p35;
                    v5_22 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v5_22.element = "";
                    v6_17 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v6_17.element = new java.util.ArrayList();
                    if ((v2_13 != 0) && (!v2_13.isEmpty())) {
                        ((java.util.List) v6_17.element).addAll(v2_13);
                        int v7_25 = com.yunke.helper.script.Script.a.n();
                        int v2_33 = com.yunke.util.GsonUtils.a.d(v2_13);
                        Object v8_29 = new StringBuilder();
                        v8_29.append("本次执行的标签列表");
                        v8_29.append(v2_33);
                        com.yunke.util.j.a(v7_25, v8_29.toString());
                    }
                    if (((!((java.util.Collection) v6_17.element).isEmpty()) && ((v1_9 != 1) && ((v9_13 + v14_6) < 38))) || (v1_9 == 1)) {
                        int v0_16 = v0_10.getMaxMemberCount500();
                        int v2_40 = ((40 - v9_13) - v14_6);
                        if (((((v0_16 - v13_19) - v9_13) - v14_6) > 0) && (v2_40 > 0)) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索标签好友");
                            v9_3 = v6_17;
                            v6_0 = v9_13;
                            v1_13 = v2_40;
                            v8_6 = v13_19;
                            v7_2 = v14_6;
                            v14_1 = v4_5;
                            v13_15 = v5_22;
                            v5_2 = v0_16;
                            v0_15 = 0;
                            if (((java.util.Collection) v9_3.element).isEmpty()) {
                                v2_7 = v3_8;
                                v19 = v12_0;
                                v6_17 = v9_3;
                                v5_22 = v13_15;
                                v4_5 = v14_1;
                                v10.a = v4_5;
                                v10.b = v5_22;
                                v10.c = v6_17;
                                v10.d = 0;
                                v10.e = 0;
                                v10.f = 0;
                                v10.o = 13;
                                int v0_93 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.l(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, "确定", 0, v10, 2, 0);
                                if (v0_93 != v2_7) {
                                    v3_11 = v0_93;
                                    v1_11 = v5_22;
                                    v0_12 = v6_17;
                                    java.util.List v3_37 = ((String) v3_11);
                                    if (v3_37 == null) {
                                        v10.a = v4_5;
                                        v10.b = v1_11;
                                        v10.c = v0_12;
                                        v10.o = 14;
                                        if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.s0(v10) != v2_7) {
                                            v3_1 = v4_5;
                                            return new kotlin.Triple(v3_1, v1_11.element, v0_12.element);
                                        } else {
                                        }
                                    } else {
                                        int v2_3 = com.yunke.helper.script.Script.a.n();
                                        int v4_1 = new StringBuilder();
                                        v4_1.append(v19);
                                        v4_1.append(v3_37);
                                        com.yunke.util.j.c(v2_3, v4_1.toString());
                                        return new kotlin.Triple(0, v1_11.element, v0_12.element);
                                    }
                                } else {
                                }
                            } else {
                                v10.a = v14_1;
                                v10.b = v13_15;
                                v10.c = v9_3;
                                v10.d = 0;
                                v10.e = 0;
                                v10.f = 0;
                                v10.g = v8_6;
                                v10.h = v7_2;
                                v10.i = v6_0;
                                v10.j = v5_2;
                                v10.k = v1_13;
                                v10.l = v0_15;
                                v10.o = 6;
                                v4_4 = v0_15;
                                v2_8 = v1_13;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v10) != v3_8) {
                                    v10.a = v14_1;
                                    v10.b = v13_15;
                                    v10.c = v9_3;
                                    v10.g = v8_6;
                                    v10.h = v7_2;
                                    v10.i = v6_0;
                                    v10.j = v5_2;
                                    v10.k = v2_8;
                                    v10.l = v4_4;
                                    v10.o = 7;
                                    int v0_19 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.Y(v10);
                                    if (v0_19 != v3_8) {
                                        v1_3 = v2_8;
                                        v2_9 = v0_19;
                                        v0_3 = v4_4;
                                        if (!((Boolean) v2_9).booleanValue()) {
                                            v10.a = v14_1;
                                            v10.b = v13_15;
                                            v10.c = v9_3;
                                            v10.g = v8_6;
                                            v10.h = v7_2;
                                            v10.i = v6_0;
                                            v10.j = v5_2;
                                            v10.k = v1_3;
                                            v10.l = v0_3;
                                            v10.o = 9;
                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.b(v10) != v3_8) {
                                                v10.a = v14_1;
                                                v10.b = v13_15;
                                                v10.c = v9_3;
                                                v10.g = v8_6;
                                                v10.h = v7_2;
                                                v10.i = v6_0;
                                                v10.j = v5_2;
                                                v10.k = v1_3;
                                                v10.l = v0_3;
                                                v10.o = 10;
                                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.T(v10) != v3_8) {
                                                    int v30;
                                                    v15_8 = ((com.yunke.common.net.entity.GroupFriendsEntity) ((java.util.List) v9_3.element).get(0));
                                                    int v2_58 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                    int v4_21 = v15_8.getNickname();
                                                    v19 = v12_0;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_21, "one.nickname");
                                                    int v23 = ((v8_6 + v6_0) + v7_2);
                                                    String v28 = String.valueOf(v15_8.getId());
                                                    Boolean v29 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.b);
                                                    if (!com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.b) {
                                                        v30 = 0;
                                                    } else {
                                                        v30 = ((java.util.List) v9_3.element);
                                                    }
                                                    v10.a = v14_1;
                                                    v10.b = v13_15;
                                                    v10.c = v9_3;
                                                    v10.d = v15_8;
                                                    v10.e = v2_58;
                                                    v10.f = v2_58;
                                                    v10.g = v8_6;
                                                    v10.h = v7_2;
                                                    v10.i = v6_0;
                                                    v10.j = v5_2;
                                                    v10.k = v1_3;
                                                    v10.l = v0_3;
                                                    v10.o = 11;
                                                    Object v22 = v1_3;
                                                    boolean v24 = v5_2;
                                                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$b v31 = v10;
                                                    java.util.ArrayList v27 = v14_1;
                                                    int v1_20 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.o0(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, v4_21, v22, v23, v24, com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c, 0, v27, v28, v29, v30, v31, 32, 0);
                                                    if (v1_20 != v3_8) {
                                                        v14_11 = v2_58;
                                                        v4_22 = v13_15;
                                                        v5_2 = v24;
                                                        v12_9 = v27;
                                                        v10 = v31;
                                                        v2_9 = v1_20;
                                                        v13_26 = v14_11;
                                                        v1_13 = v22;
                                                        v13_26.element = v2_9;
                                                        int v2_60 = com.yunke.helper.script.Script.a.n();
                                                        int v13_29 = ((kotlin.Triple) v14_11.element).getFirst();
                                                        kotlin.Unit v35_2 = v0_3;
                                                        int v0_22 = new StringBuilder();
                                                        int v20_1 = v3_8;
                                                        v0_22.append("加好友返回");
                                                        v0_22.append(v13_29);
                                                        com.yunke.util.j.a(v2_60, v0_22.toString());
                                                        if (!com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.b) {
                                                            java.util.List v3_21;
                                                            int v0_26 = new com.yunke.common.net.request.GroupOperateLogsBody();
                                                            v0_26.setOperateObjectType(2);
                                                            v0_26.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(v15_8.getId()));
                                                            if (!((Boolean) ((kotlin.Triple) v14_11.element).getSecond()).booleanValue()) {
                                                                v3_21 = 3;
                                                            } else {
                                                                v3_21 = 1;
                                                            }
                                                            v0_26.setAddMemberStatus(v3_21);
                                                            v12_9.add(v0_26);
                                                        } else {
                                                            int v0_29 = ((java.util.List) v9_3.element).size();
                                                            int v2_6 = 0;
                                                            while (v2_6 < v0_29) {
                                                                int v13_12;
                                                                java.util.List v3_5 = new com.yunke.common.net.request.GroupOperateLogsBody();
                                                                v3_5.setOperateObjectType(2);
                                                                v3_5.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(((com.yunke.common.net.entity.GroupFriendsEntity) ((java.util.List) v9_3.element).get(v2_6)).getId()));
                                                                if (!((Boolean) ((kotlin.Triple) v14_11.element).getSecond()).booleanValue()) {
                                                                    v13_12 = 3;
                                                                } else {
                                                                    v13_12 = 1;
                                                                }
                                                                v3_5.setAddMemberStatus(v13_12);
                                                                v12_9.add(v3_5);
                                                                v2_6++;
                                                            }
                                                        }
                                                        if ((((kotlin.Triple) v14_11.element).getFirst() == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v14_11.element).getFirst(), com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.j()))) {
                                                            if (((kotlin.Triple) v14_11.element).getFirst() != null) {
                                                                java.util.List v3_24 = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a;
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v14_11.element).getFirst(), v3_24.m())) {
                                                                    v4_22.element = v3_24.m();
                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到上限了");
                                                                    v5_22 = v4_22;
                                                                    v6_17 = v9_3;
                                                                    v4_5 = v12_9;
                                                                    v2_7 = v20_1;
                                                                }
                                                            }
                                                            if ((((kotlin.Triple) v14_11.element).getFirst() == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v14_11.element).getFirst(), "到底了")) && (!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v14_11.element).getFirst(), "未找到标签")))) {
                                                                int v2_62 = v20_1;
                                                                if (android.text.TextUtils.isEmpty(((CharSequence) ((kotlin.Triple) v14_11.element).getFirst()))) {
                                                                    v0_15 = v35_2;
                                                                    v3_8 = v2_62;
                                                                    v13_15 = v4_22;
                                                                    v14_1 = v12_9;
                                                                    v12_0 = v19;
                                                                } else {
                                                                    int v20_2;
                                                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.b) {
                                                                        v0_15 = (v35_2 + 1);
                                                                        java.util.List v3_27 = com.yunke.helper.script.Script.a;
                                                                        java.util.Collection v15_10 = v3_27.n();
                                                                        int v14_14 = ((kotlin.Triple) v14_11.element).getFirst();
                                                                        int v13_33 = new StringBuilder();
                                                                        v20_2 = v1_13;
                                                                        v13_33.append("取交集模式下搜索失败");
                                                                        v13_33.append(v0_15);
                                                                        v13_33.append("次:");
                                                                        v13_33.append(v14_14);
                                                                        com.yunke.util.j.a(v15_10, v13_33.toString());
                                                                        if (v0_15 >= 3) {
                                                                            java.util.List v3_28 = v3_27.n();
                                                                            int v13_35 = new StringBuilder();
                                                                            v13_35.append("连续失败");
                                                                            v13_35.append(v0_15);
                                                                            v13_35.append("次，清空标签列表跳出");
                                                                            com.yunke.util.j.a(v3_28, v13_35.toString());
                                                                            ((java.util.List) v9_3.element).clear();
                                                                        }
                                                                    } else {
                                                                        ((java.util.List) v9_3.element).remove(v15_8);
                                                                        int v0_68 = com.yunke.helper.script.Script.a.n();
                                                                        int v14_19 = ((kotlin.Triple) v14_11.element).getFirst();
                                                                        java.util.Collection v15_12 = new StringBuilder();
                                                                        v15_12.append("删除当前的");
                                                                        v15_12.append(v14_19);
                                                                        com.yunke.util.j.a(v0_68, v15_12.toString());
                                                                        v20_2 = v1_13;
                                                                        v0_15 = 0;
                                                                    }
                                                                    v3_8 = v2_62;
                                                                    v13_15 = v4_22;
                                                                    v14_1 = v12_9;
                                                                    v12_0 = v19;
                                                                    v1_13 = v20_2;
                                                                }
                                                            } else {
                                                                if (!com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.b) {
                                                                    ((java.util.List) v9_3.element).remove(v15_8);
                                                                } else {
                                                                    ((java.util.List) v9_3.element).clear();
                                                                }
                                                                int v0_75 = com.yunke.helper.script.Script.a.n();
                                                                int v13_39 = ((kotlin.Triple) v14_11.element).getFirst();
                                                                java.util.Collection v15_14 = new StringBuilder();
                                                                v15_14.append("到底了---");
                                                                v15_14.append(v13_39);
                                                                com.yunke.util.j.a(v0_75, v15_14.toString());
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v14_11.element).getFirst(), "未找到标签")) {
                                                                    v2_7 = v20_1;
                                                                    com.yunke.rpa.api.By.a.g(0, 1);
                                                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.b) {
                                                                        v4_22.element = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.a.l();
                                                                    }
                                                                    v14_1 = v12_9;
                                                                    v0_15 = 0;
                                                                    v3_8 = v2_7;
                                                                    v13_15 = v4_22;
                                                                } else {
                                                                    v10.a = v12_9;
                                                                    v10.b = v4_22;
                                                                    v10.c = v9_3;
                                                                    v10.d = 0;
                                                                    v10.e = 0;
                                                                    v10.f = 0;
                                                                    v10.g = v8_6;
                                                                    v10.h = v7_2;
                                                                    v10.i = v6_0;
                                                                    v10.j = v5_2;
                                                                    v10.k = v1_13;
                                                                    v10.l = 0;
                                                                    v10.o = 12;
                                                                    v2_7 = v20_1;
                                                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.c0(v10) != v2_7) {
                                                                        v14_9 = v6_0;
                                                                        v15_3 = v7_2;
                                                                        v13_24 = v8_6;
                                                                        v8_31 = v9_3;
                                                                        v7_29 = v12_9;
                                                                        v0_15 = 0;
                                                                        v9_19 = v4_22;
                                                                        if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.b) {
                                                                            v9_19.element = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.a.m();
                                                                        }
                                                                        v4_22 = v9_19;
                                                                        v6_0 = v14_9;
                                                                        v14_1 = v7_29;
                                                                        v9_3 = v8_31;
                                                                        v8_6 = v13_24;
                                                                        v7_2 = v15_3;
                                                                    } else {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            v4_22.element = "";
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到群上限了");
                                                        }
                                                    } else {
                                                        v2_7 = v3_8;
                                                    }
                                                }
                                            }
                                        } else {
                                            v10.a = v14_1;
                                            v10.b = v13_15;
                                            v10.c = v9_3;
                                            v10.g = v8_6;
                                            v10.h = v7_2;
                                            v10.i = v6_0;
                                            v10.j = v5_2;
                                            v10.k = v1_3;
                                            v10.l = v0_3;
                                            v10.o = 8;
                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.T(v10) != v3_8) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    v2_7 = v3_8;
                    v19 = "---内部拉人结果异常---";
                } else {
                    java.util.Collection v5_8 = p35.getMembers();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_8, "firstGroup.members");
                    Object v6_9 = new java.util.ArrayList();
                    java.util.Collection v5_9 = v5_8.iterator();
                    while (v5_9.hasNext()) {
                        int v7_1 = v5_9.next();
                        Object v8_4 = ((com.yunke.common.net.entity.GroupFriendsEntity) v7_1);
                        if ((v8_4.getType() == 2) || (v8_4.getType() == 3)) {
                            v6_9.add(v7_1);
                        }
                    }
                    if (v6_9.isEmpty()) {
                        v4_5 = v2_12;
                        v9_13 = 0;
                        v13_19 = 0;
                        v14_6 = 0;
                        v2_13 = p38;
                        v1_9 = p37;
                        v0_10 = p35;
                        java.util.Collection v5_13 = v0_10.getMembers();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_13, "firstGroup.members");
                        Object v6_13 = new java.util.ArrayList();
                        java.util.Collection v5_14 = v5_13.iterator();
                        while (v5_14.hasNext()) {
                            int v7_0 = v5_14.next();
                            if (((com.yunke.common.net.entity.GroupFriendsEntity) v7_0).getType() == 1) {
                                v6_13.add(v7_0);
                            }
                        }
                        if (v6_13.isEmpty()) {
                        } else {
                            java.util.Collection v5_17 = v6_13.size();
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索内部员工");
                            Object v6_14 = kotlin.collections.CollectionsKt.toMutableList(v6_13);
                            v10.a = v0_10;
                            v10.b = v2_13;
                            v10.c = v4_5;
                            v10.g = v1_9;
                            v10.h = v13_19;
                            v10.i = v14_6;
                            v10.j = v5_17;
                            v10.o = 4;
                            int v16_1 = v5_17;
                            java.util.Collection v5_20 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h0("企业通讯录", v6_14, 0, 0, v10);
                            if (v5_20 != v3_8) {
                                v9_7 = v0_10;
                                v6_1 = v1_9;
                                v8_8 = v2_13;
                                v7_4 = v4_5;
                                v2_9 = v5_20;
                                v5_3 = v13_19;
                                v1_6 = v14_6;
                                v0_7 = v16_1;
                                int v2_27 = ((kotlin.Pair) v2_9);
                                int v4_11 = ((String) v2_27.getFirst());
                                if (v4_11 != 0) {
                                    int v13_23 = com.yunke.helper.script.Script.a.n();
                                    int v14_8 = new StringBuilder();
                                    v14_8.append("---内部拉人结果异常---");
                                    v14_8.append(v4_11);
                                    com.yunke.util.j.c(v13_23, v14_8.toString());
                                }
                                int v4_14 = ((java.util.Collection) v2_27.getSecond());
                                if ((v4_14 != 0) && (!v4_14.isEmpty())) {
                                    int v2_28 = v2_27.getSecond();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_28);
                                    v7_4.addAll(((java.util.Collection) v2_28));
                                }
                                v10.a = v9_7;
                                v10.b = v8_8;
                                v10.c = v7_4;
                                v10.g = v6_1;
                                v10.h = v5_3;
                                v10.i = v1_6;
                                v10.j = v0_7;
                                v10.o = 5;
                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h(v10) != v3_8) {
                                    v9_13 = v0_7;
                                    v0_10 = v9_7;
                                    v14_6 = v1_6;
                                    v13_19 = v5_3;
                                    v1_9 = v6_1;
                                    v4_5 = v7_4;
                                    v2_13 = v8_8;
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                        v14_5 = v6_9.size();
                        int v7_13 = kotlin.collections.CollectionsKt.toMutableList(v6_9);
                        v10.a = p35;
                        v10.b = p38;
                        v10.c = v2_12;
                        v10.g = p37;
                        v10.h = 0;
                        v10.i = v14_5;
                        v10.j = 0;
                        v10.o = 1;
                        java.util.Collection v5_12 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h0("我的客户", v7_13, 0, 1, v10);
                        if (v5_12 != v3_8) {
                            v9_10 = p35;
                            v7_7 = v2_12;
                            v2_9 = v5_12;
                            v5_4 = 0;
                            v6_4 = 0;
                            kotlin.Unit v35_1;
                            int v2_14 = ((kotlin.Pair) v2_9);
                            Object v8_21 = ((String) v2_14.getFirst());
                            if (v8_21 == null) {
                                v35_1 = v2_14;
                            } else {
                                int v13_20 = com.yunke.helper.script.Script.a.n();
                                v35_1 = v2_14;
                                int v2_16 = new StringBuilder();
                                v2_16.append("---搜索拉人结果异常---");
                                v2_16.append(v8_21);
                                com.yunke.util.j.c(v13_20, v2_16.toString());
                            }
                            int v2_19 = ((java.util.Collection) v35_1.getSecond());
                            if ((v2_19 != 0) && (!v2_19.isEmpty())) {
                                int v2_21 = v35_1.getSecond();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_21);
                                v7_7.addAll(((java.util.Collection) v2_21));
                            }
                            v10.a = v9_10;
                            v10.b = v1_0;
                            v10.c = v7_7;
                            v10.g = v0_0;
                            v10.h = v5_4;
                            v10.i = v14_5;
                            v10.j = v6_4;
                            v10.o = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v10) != v3_8) {
                                v8_11 = v1_0;
                                v0_8 = v6_4;
                                v1_7 = v14_5;
                                v6_2 = v0_0;
                                v10.a = v9_10;
                                v10.b = v8_11;
                                v10.c = v7_7;
                                v10.g = v6_2;
                                v10.h = v5_4;
                                v10.i = v1_7;
                                v10.j = v0_8;
                                v10.o = 3;
                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h(v10) != v3_8) {
                                    v9_13 = v0_8;
                                    v0_10 = v9_10;
                                    v14_6 = v1_7;
                                    v13_19 = v5_4;
                                    v1_9 = v6_2;
                                    v4_5 = v7_7;
                                    v2_13 = v8_11;
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    }
                }
            case 1:
                int v0_9 = v10.j;
                int v1_8 = v10.i;
                v5_4 = v10.h;
                Object v6_3 = v10.g;
                v7_7 = ((java.util.List) v10.c);
                Object v8_14 = ((java.util.List) v10.b);
                v9_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                v6_4 = v0_9;
                v0_0 = v6_3;
                v14_5 = v1_8;
                v1_0 = v8_14;
                break;
            case 2:
                v0_8 = v10.j;
                v1_7 = v10.i;
                v5_4 = v10.h;
                v6_2 = v10.g;
                v7_7 = ((java.util.List) v10.c);
                v8_11 = ((java.util.List) v10.b);
                v9_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                break;
            case 3:
                v0_8 = v10.j;
                v1_7 = v10.i;
                v5_4 = v10.h;
                v6_2 = v10.g;
                v7_7 = ((java.util.List) v10.c);
                v8_11 = ((java.util.List) v10.b);
                v9_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                break;
            case 4:
                v0_7 = v10.j;
                v1_6 = v10.i;
                v5_3 = v10.h;
                v6_1 = v10.g;
                v7_4 = ((java.util.List) v10.c);
                v8_8 = ((java.util.List) v10.b);
                v9_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                break;
            case 5:
                v0_7 = v10.j;
                v1_6 = v10.i;
                v5_3 = v10.h;
                v6_1 = v10.g;
                v7_4 = ((java.util.List) v10.c);
                v8_8 = ((java.util.List) v10.b);
                v9_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                break;
            case 6:
                int v0_6 = v10.l;
                int v1_5 = v10.k;
                v5_2 = v10.j;
                v6_0 = v10.i;
                v7_2 = v10.h;
                v8_6 = v10.g;
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.c);
                v13_15 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.b);
                v14_1 = ((java.util.List) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                v4_4 = v0_6;
                v2_8 = v1_5;
                break;
            case 7:
                v0_3 = v10.l;
                v1_3 = v10.k;
                v5_2 = v10.j;
                v6_0 = v10.i;
                v7_2 = v10.h;
                v8_6 = v10.g;
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.c);
                v13_15 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.b);
                v14_1 = ((java.util.List) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                break;
            case 8:
            case 10:
                v0_3 = v10.l;
                v1_3 = v10.k;
                v5_2 = v10.j;
                v6_0 = v10.i;
                v7_2 = v10.h;
                v8_6 = v10.g;
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.c);
                v13_15 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.b);
                v14_1 = ((java.util.List) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                break;
            case 9:
                v0_3 = v10.l;
                v1_3 = v10.k;
                v5_2 = v10.j;
                v6_0 = v10.i;
                v7_2 = v10.h;
                v8_6 = v10.g;
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.c);
                v13_15 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.b);
                v14_1 = ((java.util.List) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                break;
            case 11:
                v1_13 = v10.k;
                v5_2 = v10.j;
                int v7_30 = v10.i;
                Object v8_32 = v10.h;
                int v9_20 = v10.g;
                v13_26 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.f);
                v14_11 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.e);
                v15_8 = ((com.yunke.common.net.entity.GroupFriendsEntity) v10.d);
                Object v6_19 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.c);
                kotlin.Unit v35_3 = v10.l;
                kotlin.jvm.internal.Ref$ObjectRef v37_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.b);
                int v0_58 = ((java.util.List) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                v9_3 = v6_19;
                v6_0 = v7_30;
                v7_2 = v8_32;
                v8_6 = v9_20;
                v4_22 = v37_1;
                v19 = "---内部拉人结果异常---";
                v12_9 = v0_58;
                v0_3 = v35_3;
                break;
            case 12:
                v0_15 = v10.l;
                v1_13 = v10.k;
                v5_2 = v10.j;
                v14_9 = v10.i;
                v15_3 = v10.h;
                v13_24 = v10.g;
                v8_31 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.c);
                v9_19 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.b);
                v7_29 = ((java.util.List) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                v2_7 = v3_8;
                v19 = "---内部拉人结果异常---";
                break;
            case 13:
                v0_12 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.c);
                v1_11 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.b);
                java.util.Collection v5_18 = ((java.util.List) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                v3_11 = v2_9;
                v2_7 = v3_8;
                v4_5 = v5_18;
                v19 = "---内部拉人结果异常---";
                break;
            case 14:
                v0_12 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.c);
                v1_11 = ((kotlin.jvm.internal.Ref$ObjectRef) v10.b);
                v3_1 = ((java.util.List) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_9);
                return new kotlin.Triple(v3_1, v1_11.element, v0_12.element);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_7;
    }

    public final Object g(com.yunke.common.net.entity.GroupSettingEntity p31, int p32, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p33, kotlin.coroutines.Continuation p34)
    {
        int v2_5;
        if (!(p34 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$c)) {
            v2_5 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$c(this, p34);
        } else {
            v2_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$c) p34);
            kotlin.Triple v3_37 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$c) p34).p;
            if ((v3_37 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$c) p34).p = (v3_37 - -2147483648);
            }
        }
        int v5_1 = v2_5;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_28;
        String v12_20;
        Object v10_3;
        int v9_9;
        Object v10_4;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_31;
        String v12_23;
        Object v15_10;
        int v4_1;
        int v2_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_17;
        int v9_14;
        Object v0_12;
        int v2_4;
        int v9_15;
        Object v13_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_37;
        Object v10_11;
        int v2_6;
        Object v13_1;
        int v9_16;
        Object v13_2;
        Object v0_15;
        int v9_17;
        Object v13_4;
        kotlin.Triple v3_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_26;
        Object v13_5;
        kotlin.Triple v3_1;
        Object v0_19;
        Object v15_20;
        int v4_14;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_45;
        int v4_15;
        kotlin.Triple v3_5;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_0;
        int v2_15;
        Object v13_11;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_1;
        kotlin.Triple v3_6;
        int v4_17;
        Object v0_25;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_49;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_3;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_4;
        Object v0_27;
        Object v0_28;
        int v2_21;
        Object v0_29;
        int v4_22;
        Object v0_30;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_53;
        String v11_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_9;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_56;
        String v11_1;
        int v4_26;
        String v11_2;
        kotlin.Triple v3_16;
        Object v13_21;
        int v2_27;
        int v4_28;
        String v11_4;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_13;
        int v2_30;
        kotlin.Triple v3_20;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_62;
        int v2_32;
        Object v0_40;
        int v4_0;
        int v2_33;
        String v11_10;
        Object v16_6;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_66;
        Object v16_7;
        String v14_2;
        Object v16_8;
        int v2_36;
        String v14_3;
        int v2_37;
        String v14_4;
        int v4_38;
        String v14_5;
        kotlin.Triple v3_30;
        String v14_7;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_72;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_74;
        Object v17_1;
        String v11_20;
        int v8_2;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_3;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_77;
        String v11_22;
        String v14_13;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v18_0;
        String v12_0;
        int v5_2;
        String v12_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_10;
        String v12_2;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_11;
        String v12_4;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_0;
        int v8_13;
        int v31_6;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_2;
        String v14_26;
        String v14_27;
        int v22_0;
        String v12_10;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_6;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_7;
        Object v15_1;
        int v31_14;
        Object v15_2;
        Object v15_3;
        Object v15_4;
        Object v10_0;
        Object v19_2;
        Object v10_1;
        Object v0_4;
        int v9_5;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_12;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_41 = v5_1.n;
        int v8_9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v9_13 = "firstGroup.joinNotice";
        switch (v5_1.p) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_41);
                String v11_24 = new java.util.ArrayList();
                v12_23 = new java.util.ArrayList();
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_78 = p31.getMembers();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_78, "firstGroup.members");
                v4_38 = new java.util.ArrayList();
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_79 = v1_78.iterator();
                while (v1_79.hasNext()) {
                    int v2_22 = v1_79.next();
                    if (((com.yunke.common.net.entity.GroupFriendsEntity) v2_22).getType() == 4) {
                        v4_38.add(v2_22);
                    }
                }
                Object v13_23 = new java.util.ArrayList();
                if (!com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c.isEmpty()) {
                    v13_23.addAll(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c);
                }
                v5_1.a = this;
                v5_1.b = p31;
                v14_27 = p33;
                v5_1.c = p33;
                v5_1.d = v11_24;
                v5_1.e = v12_23;
                v5_1.f = v4_38;
                v5_1.g = v13_23;
                v5_1.l = p32;
                v5_1.p = 1;
                v3_30 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.f(this, p31, p32, 0, v4_38, v5_1, 4, 0);
                if (v3_30 != v8_9) {
                    v0_30 = this;
                    v1_77 = p32;
                    v6_26 = v11_24;
                    v7_3 = v13_23;
                    v11_22 = p31;
                    Object v15_26;
                    kotlin.Triple v3_33 = ((kotlin.Triple) v3_30);
                    int v2_45 = ((java.util.List) v3_33.component1());
                    Object v13_25 = ((String) v3_33.component2());
                    kotlin.Triple v3_35 = ((java.util.List) v3_33.component3());
                    if ((!com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.b) || ((android.text.TextUtils.isEmpty(v13_25)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v13_25, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.a.m())))) {
                        v15_26 = 0;
                    } else {
                        v15_26 = 1;
                    }
                    if ((v2_45 != 0) && ((!v2_45.isEmpty()) && (v15_26 == null))) {
                        int v4_46;
                        v14_27.f().addAll(v2_45);
                        int v2_47 = com.yunke.helper.script.Script.a.n();
                        Object v15_29 = com.yunke.util.GsonUtils.a.d(v3_35);
                        Object v10_21 = new StringBuilder();
                        int v31_17 = v4_38;
                        v10_21.append("第一次返回标签列表");
                        v10_21.append(v15_29);
                        com.yunke.util.j.a(v2_47, v10_21.toString());
                        int v2_48 = v11_22.getNickname();
                        if ((!android.text.TextUtils.isEmpty(v11_22.getJoinNotice())) && ((v31_17 != 0) && (!v31_17.isEmpty()))) {
                            v4_46 = 1;
                        } else {
                            v4_46 = 0;
                        }
                        if (v4_46 == 0) {
                            v2_37 = v1_77;
                            v1_74 = v4_46;
                            v4_17 = v3_35;
                            v3_6 = v2_48;
                            v11_4 = v6_26;
                            v6_7 = v13_25;
                            v13_5 = v11_22;
                            v10_3 = v12_23;
                            v12_4 = v14_27;
                            v14_7 = v0_30;
                            v5_1.a = v14_7;
                            v5_1.b = v13_5;
                            v5_1.c = v12_4;
                            v5_1.d = v11_4;
                            v5_1.e = v10_3;
                            v5_1.f = v7_3;
                            v5_1.g = v6_7;
                            v5_1.h = v4_17;
                            v5_1.i = v3_6;
                            v5_1.l = v2_37;
                            v5_1.m = v1_74;
                            v5_1.p = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v5_1) != v8_9) {
                                v1_31 = v1_74;
                                v2_15 = v2_37;
                                v0_19 = v6_7;
                                Object v15_35 = new java.util.ArrayList();
                                v15_35.addAll(v4_17);
                                v5_1.a = v14_7;
                                v5_1.b = v13_5;
                                v5_1.c = v12_4;
                                v5_1.d = v11_4;
                                v5_1.e = v10_3;
                                v5_1.f = v7_3;
                                v5_1.g = v6_7;
                                v5_1.h = v4_17;
                                v5_1.i = v3_6;
                                v5_1.j = v0_19;
                                v5_1.k = v15_35;
                                v5_1.l = v2_15;
                                v5_1.m = v1_31;
                                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v18_21 = v0_19;
                                v5_1.p = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v5_1) != v8_9) {
                                    v0_29 = v12_4;
                                    v1_72 = v1_31;
                                    v2_36 = v2_15;
                                    v12_10 = v10_3;
                                    v10_11 = v6_7;
                                    v6_17 = v3_6;
                                    v3_20 = v15_35;
                                    v15_10 = v13_5;
                                    v13_11 = v11_4;
                                    v11_10 = v7_3;
                                    v7_13 = v4_17;
                                    v4_28 = v18_21;
                                    if (v1_72 != null) {
                                        int v31_18 = v1_72;
                                        v18_0 = v9_13;
                                        v9_16 = v2_36;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_17, "groupName");
                                        v5_1.a = v14_7;
                                        v5_1.b = v15_10;
                                        v5_1.c = v0_29;
                                        v5_1.d = v13_11;
                                        v5_1.e = v12_10;
                                        v5_1.f = v11_10;
                                        v5_1.g = v10_11;
                                        v5_1.h = v7_13;
                                        v5_1.i = v6_17;
                                        v5_1.j = v4_28;
                                        v5_1.k = v3_20;
                                        v5_1.l = v9_16;
                                        v2_32 = v31_18;
                                        v5_1.m = v2_32;
                                        v16_6 = v0_29;
                                        v5_1.p = 10;
                                        v1_53 = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.a.e(v6_17, v5_1);
                                        if (v1_53 != v8_9) {
                                            if (((Boolean) v1_53).booleanValue()) {
                                                v0_40 = v2_32;
                                                v2_33 = v9_16;
                                                v1_56 = v14_7;
                                                v14_13 = v16_6;
                                                int v25_9 = v8_9;
                                                int v8_19 = v15_10.getNickname();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_19, "firstGroup.nickname");
                                                v5_1.a = v1_56;
                                                v5_1.b = v15_10;
                                                v5_1.c = v14_13;
                                                v5_1.d = v13_11;
                                                v5_1.e = v12_10;
                                                v5_1.f = v11_10;
                                                v5_1.g = v10_11;
                                                v5_1.h = v7_13;
                                                v5_1.i = v6_17;
                                                v5_1.j = v4_28;
                                                v5_1.k = v3_20;
                                                v5_1.l = v2_33;
                                                v5_1.m = v0_40;
                                                v5_1.p = 11;
                                                Object v16_9 = v0_40;
                                                Object v0_49 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.M(v8_19, 1, v5_1);
                                                v8_9 = v25_9;
                                                if (v0_49 != v8_9) {
                                                    v1_49 = v0_49;
                                                    v0_27 = v1_56;
                                                    v9_15 = v7_13;
                                                    v7_1 = v6_17;
                                                    v6_2 = v5_1;
                                                    v5_2 = v4_28;
                                                    v4_26 = v3_20;
                                                    v3_1 = v2_33;
                                                    v2_30 = v16_9;
                                                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_93 = ((kotlin.Pair) v1_49);
                                                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_95 = ((String) v1_93.component1());
                                                    ((Number) v1_93.component2()).intValue();
                                                    if (v1_95 == null) {
                                                        Object v16_13 = v2_30;
                                                        v6_2.a = v0_27;
                                                        v6_2.b = v15_10;
                                                        v6_2.c = v14_13;
                                                        v6_2.d = v13_11;
                                                        v6_2.e = v12_10;
                                                        v6_2.f = v11_10;
                                                        v6_2.g = v10_11;
                                                        v6_2.h = v9_15;
                                                        v6_2.i = v7_1;
                                                        v6_2.j = v5_2;
                                                        v6_2.k = v4_26;
                                                        v6_2.l = v3_1;
                                                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_96 = v16_13;
                                                        v6_2.m = v1_96;
                                                        v6_2.p = 12;
                                                        int v2_55 = v0_27.d("添加", v6_2);
                                                        if (v2_55 != v8_9) {
                                                            v2_27 = v0_27;
                                                            v0_25 = v1_96;
                                                            v1_45 = v2_55;
                                                            v4_22 = v3_1;
                                                            v3_16 = v15_10;
                                                            v15_4 = v14_13;
                                                            v14_3 = v13_11;
                                                            v13_1 = v12_10;
                                                            v12_1 = v11_10;
                                                            v11_1 = v10_11;
                                                            v10_1 = v9_15;
                                                            v9_14 = v7_1;
                                                            v7_9 = v6_2;
                                                            v6_12 = v4_26;
                                                            com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_97 = ((String) v1_45);
                                                            if (v1_97 == null) {
                                                                v7_9.a = v2_27;
                                                                v7_9.b = v3_16;
                                                                v7_9.c = v15_4;
                                                                v7_9.d = v14_3;
                                                                v7_9.e = v13_1;
                                                                v7_9.f = v12_1;
                                                                v7_9.g = v11_1;
                                                                v7_9.h = v10_1;
                                                                v7_9.i = v9_14;
                                                                v7_9.j = v6_12;
                                                                v7_9.k = 0;
                                                                v7_9.l = v4_22;
                                                                v7_9.m = v0_25;
                                                                v7_9.p = 13;
                                                                v1_3 = v2_27.e(v3_16, v4_22, 1, v6_12, v7_9);
                                                                if (v1_3 != v8_9) {
                                                                    v5_1 = v7_9;
                                                                    v7_0 = v10_1;
                                                                    v10_0 = v11_1;
                                                                    v11_0 = v12_1;
                                                                    v12_0 = v13_1;
                                                                    v13_0 = v14_3;
                                                                    v14_2 = v15_4;
                                                                    v15_1 = v2_27;
                                                                    v2_1 = v4_22;
                                                                    v4_0 = v3_16;
                                                                    v3_0 = v6_12;
                                                                    v6_0 = v9_14;
                                                                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_4 = ((kotlin.Triple) v1_3);
                                                                    int v9_1 = ((java.util.List) v1_4.component1());
                                                                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_6 = ((String) v1_4.component2());
                                                                    int v25_0 = v8_9;
                                                                    int v8_1 = ((java.util.List) v1_4.component3());
                                                                    Object v16_2 = v0_25;
                                                                    if (v9_1 != 0) {
                                                                        v14_2.f().addAll(v9_1);
                                                                    }
                                                                    Object v0_3 = com.yunke.helper.script.Script.a.n();
                                                                    int v9_3 = com.yunke.util.GsonUtils.a.d(v8_1);
                                                                    Object v17_0 = v2_1;
                                                                    int v2_3 = new StringBuilder();
                                                                    int v31_2 = v1_6;
                                                                    v2_3.append("第二次返回标签列表");
                                                                    v2_3.append(v9_3);
                                                                    com.yunke.util.j.a(v0_3, v2_3.toString());
                                                                    v3_0.clear();
                                                                    v3_0.addAll(v8_1);
                                                                    v5_1.a = v15_1;
                                                                    v5_1.b = v4_0;
                                                                    v5_1.c = v14_2;
                                                                    v5_1.d = v13_0;
                                                                    v5_1.e = v12_0;
                                                                    v5_1.f = v11_0;
                                                                    v5_1.g = v10_0;
                                                                    v5_1.h = v7_0;
                                                                    v5_1.i = v6_0;
                                                                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_9 = v31_2;
                                                                    v5_1.j = v1_9;
                                                                    v5_1.k = v3_0;
                                                                    v2_4 = v17_0;
                                                                    v5_1.l = v2_4;
                                                                    v8_2 = v16_2;
                                                                    v5_1.m = v8_2;
                                                                    v5_1.p = 14;
                                                                    v9_5 = v25_0;
                                                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.s0(v5_1) != v9_5) {
                                                                        v4_1 = v1_9;
                                                                        v1_10 = v15_1;
                                                                        v15_3 = v4_0;
                                                                        if ((!com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.b) || ((android.text.TextUtils.isEmpty(v10_0)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v10_0, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.a.m())))) {
                                                                            v22_0 = v1_10;
                                                                            v3_1 = v2_4;
                                                                            v2_6 = v8_2;
                                                                            v0_12 = v15_3;
                                                                            v15_4 = v14_2;
                                                                            v14_3 = v13_0;
                                                                            v13_1 = v12_0;
                                                                            v12_1 = v11_0;
                                                                            v11_1 = v10_0;
                                                                            v10_1 = v7_0;
                                                                            v7_1 = v6_0;
                                                                            v6_2 = v5_1;
                                                                            v5_2 = v4_1;
                                                                            if ((!v15_4.f().isEmpty()) && (((com.yunke.common.net.request.GroupOperateLogsBody) v15_4.f().get(0)).getOperateObjectType() == 1)) {
                                                                                int v25_3 = v9_5;
                                                                                int v9_6 = v22_0;
                                                                            } else {
                                                                                v25_3 = v9_5;
                                                                                v9_6 = v22_0;
                                                                                v15_4.f().add(0, com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c(v22_0, v0_12.getId(), 1, 0, 0, 12, 0));
                                                                            }
                                                                            v15_4.e().setGroupOperateLogs(v15_4.f());
                                                                            int v8_8 = v15_4.e();
                                                                            v6_2.a = v9_6;
                                                                            v6_2.b = v0_12;
                                                                            v6_2.c = v15_4;
                                                                            v6_2.d = v14_3;
                                                                            v6_2.e = v13_1;
                                                                            v6_2.f = v12_1;
                                                                            v6_2.g = v11_1;
                                                                            v6_2.h = v10_1;
                                                                            v6_2.i = v7_1;
                                                                            v6_2.j = v5_2;
                                                                            v6_2.k = 0;
                                                                            v6_2.l = v3_1;
                                                                            v6_2.m = v2_6;
                                                                            v6_2.p = 15;
                                                                            v8_9 = v25_3;
                                                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.d0(v8_8, v6_2) != v8_9) {
                                                                                v6_1 = v5_2;
                                                                                v5_1 = v6_2;
                                                                                v13_2 = v11_1;
                                                                                v11_2 = v13_1;
                                                                                v1_11 = v0_12;
                                                                                v0_4 = v12_1;
                                                                                v12_2 = v14_3;
                                                                                v14_4 = v15_4;
                                                                                v15_2 = v9_6;
                                                                                v14_4.f().clear();
                                                                                int v4_11 = com.yunke.helper.script.Script.a;
                                                                                int v9_7 = v4_11.n();
                                                                                int v31_4 = v4_11;
                                                                                int v4_12 = v14_4.f().size();
                                                                                int v25_5 = v8_9;
                                                                                int v8_11 = new StringBuilder();
                                                                                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v32_1 = v2_6;
                                                                                v8_11.append("session.logs==");
                                                                                v8_11.append(v4_12);
                                                                                com.yunke.util.j.a(v9_7, v8_11.toString());
                                                                                if (v32_1 != null) {
                                                                                    int v4_13 = v32_1;
                                                                                    int v2_11 = kotlin.collections.CollectionsKt.minus(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c, v0_4);
                                                                                    int v9_8 = v31_4.n();
                                                                                    int v31_5 = v2_11;
                                                                                    int v2_12 = v1_11.getJoinNotice();
                                                                                    v8_13 = v18_0;
                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, v8_13);
                                                                                    v5_1.a = v15_2;
                                                                                    v5_1.b = v1_11;
                                                                                    v5_1.c = v14_4;
                                                                                    v5_1.d = v12_2;
                                                                                    v5_1.e = v11_2;
                                                                                    v5_1.f = v0_4;
                                                                                    v5_1.g = v13_2;
                                                                                    v5_1.h = v10_1;
                                                                                    v5_1.i = v7_1;
                                                                                    v5_1.j = v6_1;
                                                                                    v5_1.k = v9_8;
                                                                                    v5_1.l = v3_1;
                                                                                    v5_1.m = v4_13;
                                                                                    Object v16_5 = v0_4;
                                                                                    v5_1.p = 17;
                                                                                    v17_1 = v1_11;
                                                                                    v1_28 = com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a.z(v2_12, v31_5, v5_1);
                                                                                    v0_15 = v25_5;
                                                                                    if (v1_28 != v0_15) {
                                                                                        v31_6 = v4_13;
                                                                                        v4_14 = v9_8;
                                                                                        v9_9 = v16_5;
                                                                                        int v2_14 = new StringBuilder();
                                                                                        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v32_3 = v3_1;
                                                                                        v2_14.append("群发助手=");
                                                                                        v2_14.append(v1_28);
                                                                                        com.yunke.util.j.a(v4_14, v2_14.toString());
                                                                                        v9_9.clear();
                                                                                        v9_9.addAll(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c);
                                                                                        v1_31 = v31_6;
                                                                                        v2_15 = v32_3;
                                                                                        v3_5 = v6_1;
                                                                                        v4_15 = v7_1;
                                                                                        v7_3 = v9_9;
                                                                                        v6_6 = v10_1;
                                                                                        v10_3 = v11_2;
                                                                                        v11_4 = v12_2;
                                                                                        v12_4 = v14_4;
                                                                                        v14_5 = v17_1;
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.m())) {
                                                                                            v9_13 = v8_13;
                                                                                            v8_9 = v0_15;
                                                                                            v0_19 = v3_5;
                                                                                            v3_6 = v4_15;
                                                                                            v4_17 = v6_6;
                                                                                            v6_7 = v13_2;
                                                                                            v13_5 = v14_5;
                                                                                            v14_7 = v15_2;
                                                                                        } else {
                                                                                            return new kotlin.Triple(v11_4, v3_5, v10_3);
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    v5_1.a = v15_2;
                                                                                    v5_1.b = v1_11;
                                                                                    v5_1.c = v14_4;
                                                                                    v5_1.d = v12_2;
                                                                                    v5_1.e = v11_2;
                                                                                    v5_1.f = v0_4;
                                                                                    v5_1.g = v13_2;
                                                                                    v5_1.h = v10_1;
                                                                                    v5_1.i = v7_1;
                                                                                    v5_1.j = v6_1;
                                                                                    v5_1.l = v3_1;
                                                                                    int v4_16 = v32_1;
                                                                                    v5_1.m = v4_16;
                                                                                    v5_1.p = 16;
                                                                                    v8_9 = v25_5;
                                                                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.c(v5_1) != v8_9) {
                                                                                        v14_5 = v1_11;
                                                                                        v1_31 = v4_16;
                                                                                        v4_15 = v7_1;
                                                                                        v7_4 = v13_2;
                                                                                        v13_4 = v14_4;
                                                                                        v2_15 = v3_1;
                                                                                        v3_5 = v6_1;
                                                                                        v6_6 = v10_1;
                                                                                        v10_4 = v0_4;
                                                                                        v13_2 = v7_4;
                                                                                        v7_3 = v10_4;
                                                                                        v10_3 = v11_2;
                                                                                        v11_4 = v12_2;
                                                                                        v12_4 = v13_4;
                                                                                        v0_15 = v8_9;
                                                                                        v8_13 = v18_0;
                                                                                    } else {
                                                                                        v0_15 = v8_9;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            return new kotlin.Triple(v13_0, v4_1, v3_0);
                                                                        }
                                                                    } else {
                                                                        v0_15 = v9_5;
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_4 = com.yunke.helper.script.Script.a.n();
                                                                int v31_3 = v5_2;
                                                                int v5_4 = new StringBuilder();
                                                                int v25_1 = v8_9;
                                                                v5_4.append("再次添加------群成员管理失败---");
                                                                v5_4.append(v1_97);
                                                                com.yunke.util.j.c(v6_4, v5_4.toString());
                                                                v5_2 = v31_3;
                                                                v22_0 = v2_27;
                                                                v6_2 = v7_9;
                                                                v7_1 = v9_14;
                                                                v9_5 = v25_1;
                                                                v2_6 = v0_25;
                                                                v0_12 = v3_16;
                                                                v3_1 = v4_22;
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        int v4_3 = com.yunke.helper.script.Script.a.n();
                                                        int v25_2 = v8_9;
                                                        int v8_5 = new StringBuilder();
                                                        Object v16_3 = v2_30;
                                                        v8_5.append("再次添加---点击群聊顶部更多失败---");
                                                        v8_5.append(v1_95);
                                                        com.yunke.util.j.c(v4_3, v8_5.toString());
                                                        v22_0 = v0_27;
                                                        v0_12 = v15_10;
                                                        v2_6 = v16_3;
                                                        v15_4 = v14_13;
                                                        v14_3 = v13_11;
                                                        v13_1 = v12_10;
                                                        v12_1 = v11_10;
                                                        v11_1 = v10_11;
                                                        v10_1 = v9_15;
                                                        v9_5 = v25_2;
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return new kotlin.Triple(v13_11, "", v7_13);
                                            }
                                        } else {
                                        }
                                    } else {
                                        v18_0 = v9_13;
                                        int v25_7 = v8_9;
                                        int v8_18 = com.yunke.rpa.api.By.a.q("TextView").n0("我知道了");
                                        v5_1.a = v14_7;
                                        v5_1.b = v15_10;
                                        v5_1.c = v0_29;
                                        v5_1.d = v13_11;
                                        v5_1.e = v12_10;
                                        v5_1.f = v11_10;
                                        v5_1.g = v10_11;
                                        v5_1.h = v7_13;
                                        v5_1.i = v6_17;
                                        v5_1.j = v4_28;
                                        v5_1.k = v3_20;
                                        v5_1.l = v2_36;
                                        v5_1.m = v1_72;
                                        v5_1.p = 6;
                                        v31_14 = v1_72;
                                        int v9_21 = v2_36;
                                        v1_66 = v8_18.l0(1500, v5_1);
                                        v8_9 = v25_7;
                                        if (v1_66 != v8_9) {
                                            v2_33 = v9_21;
                                            int v9_22 = v0_29;
                                            v0_28 = v31_14;
                                            Object v19_7 = ((com.yunke.rpa.uni.UiObject) v1_66);
                                            if (v19_7 == null) {
                                                v1_56 = v14_7;
                                                v14_13 = v9_22;
                                                v5_1.a = v1_56;
                                                v5_1.b = v15_10;
                                                v5_1.c = v14_13;
                                                v5_1.d = v13_11;
                                                v5_1.e = v12_10;
                                                v5_1.f = v11_10;
                                                v5_1.g = v10_11;
                                                v5_1.h = v7_13;
                                                v5_1.i = v6_17;
                                                v5_1.j = v4_28;
                                                v5_1.k = v3_20;
                                                v5_1.l = v2_33;
                                                v5_1.m = v0_28;
                                                v16_7 = v0_28;
                                                v5_1.p = 9;
                                                if (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.c(v5_1) != v8_9) {
                                                    v0_40 = v16_7;
                                                } else {
                                                }
                                            } else {
                                                v5_1.a = v14_7;
                                                v5_1.b = v15_10;
                                                v5_1.c = v9_22;
                                                v5_1.d = v13_11;
                                                v5_1.e = v12_10;
                                                v5_1.f = v11_10;
                                                v5_1.g = v10_11;
                                                v5_1.h = v7_13;
                                                v5_1.i = v6_17;
                                                v5_1.j = v4_28;
                                                v5_1.k = v3_20;
                                                v5_1.l = v2_33;
                                                v5_1.m = v0_28;
                                                v5_1.p = 7;
                                                int v23_2 = v5_1;
                                                if (com.yunke.rpa.uni.UiObject.C(v19_7, 0, 1, 0, v23_2, 4, 0) != v8_9) {
                                                    v1_62 = v14_7;
                                                    v5_1 = v23_2;
                                                    v14_13 = v9_22;
                                                    v5_1.a = v1_62;
                                                    v5_1.b = v15_10;
                                                    v5_1.c = v14_13;
                                                    v5_1.d = v13_11;
                                                    v5_1.e = v12_10;
                                                    v5_1.f = v11_10;
                                                    v5_1.g = v10_11;
                                                    v5_1.h = v7_13;
                                                    v5_1.i = v6_17;
                                                    v5_1.j = v4_28;
                                                    v5_1.k = v3_20;
                                                    v5_1.l = v2_33;
                                                    v5_1.m = v0_28;
                                                    v5_1.p = 8;
                                                    v16_8 = v0_28;
                                                    v9_17 = v1_62;
                                                    v19_2 = v2_33;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v5_1) != v8_9) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了知道了");
                                                        v1_56 = v9_17;
                                                        v0_28 = v16_8;
                                                        v2_33 = v19_2;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            Object v10_25 = kotlin.collections.CollectionsKt.minus(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c, v7_3);
                            int v25_6 = v8_9;
                            int v8_15 = v11_22.getJoinNotice();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_15, "firstGroup.joinNotice");
                            v5_1.a = v0_30;
                            v5_1.b = v11_22;
                            v5_1.c = v14_27;
                            v5_1.d = v6_26;
                            v5_1.e = v12_23;
                            v5_1.f = v7_3;
                            v5_1.g = v13_25;
                            v5_1.h = v3_35;
                            v5_1.i = v2_48;
                            v5_1.l = v1_77;
                            v5_1.m = v4_46;
                            Object v19_4 = v0_30;
                            v5_1.p = 3;
                            v8_9 = v25_6;
                            if (com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a.z(v8_15, v10_25, v5_1) != v8_9) {
                                v2_37 = v1_77;
                                v1_74 = v4_46;
                                v4_17 = v3_35;
                                v3_6 = v2_48;
                                v12_20 = v6_26;
                                v6_7 = v13_25;
                                v13_21 = v14_27;
                                v14_26 = v11_22;
                                v11_20 = v12_23;
                                v15_20 = v19_4;
                                v7_3.clear();
                                v7_3.addAll(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c);
                                v10_3 = v11_20;
                                v11_4 = v12_20;
                                v12_4 = v13_21;
                                v13_5 = v14_26;
                                v14_7 = v15_20;
                            } else {
                            }
                        }
                    } else {
                        v0_15 = v8_9;
                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v18_2 = v0_30;
                        kotlin.Triple v3_7 = v18_2;
                        v14_27.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c(v18_2, v11_22.getId(), 1, 3, 0, 8, 0));
                        v5_1.a = v6_26;
                        v5_1.b = v12_23;
                        v5_1.c = 0;
                        v5_1.d = 0;
                        v5_1.e = 0;
                        v5_1.f = 0;
                        v5_1.g = 0;
                        v5_1.p = 2;
                        if (v3_7.i(v14_27, v5_1) != v0_15) {
                            v2_21 = v6_26;
                            v1_37 = v12_23;
                            return new kotlin.Triple(v2_21, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.g(), v1_37);
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v18_16 = v1_41;
                v1_77 = v5_1.l;
                int v2_40 = ((java.util.List) v5_1.g);
                kotlin.Triple v3_29 = ((java.util.List) v5_1.f);
                int v4_37 = ((java.util.List) v5_1.e);
                v6_26 = ((java.util.List) v5_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_23 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                v11_22 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                String v12_22 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v18_16);
                v14_27 = v7_23;
                v0_30 = v12_22;
                v7_3 = v2_40;
                v12_23 = v4_37;
                v4_38 = v3_29;
                v3_30 = v18_16;
                break;
            case 2:
                v1_37 = ((java.util.List) v5_1.b);
                v2_21 = ((java.util.List) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v1_41);
                return new kotlin.Triple(v2_21, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.g(), v1_37);
            case 3:
                v1_74 = v5_1.m;
                v2_37 = v5_1.l;
                v3_6 = ((String) v5_1.i);
                v4_17 = ((java.util.List) v5_1.h);
                v6_7 = ((String) v5_1.g);
                v7_3 = ((java.util.List) v5_1.f);
                v11_20 = ((java.util.List) v5_1.e);
                v12_20 = ((java.util.List) v5_1.d);
                v13_21 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                v14_26 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                v15_20 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v1_41);
                break;
            case 4:
                v1_31 = v5_1.m;
                v2_15 = v5_1.l;
                v3_6 = ((String) v5_1.i);
                v4_17 = ((java.util.List) v5_1.h);
                v6_7 = ((String) v5_1.g);
                v7_3 = ((java.util.List) v5_1.f);
                v10_3 = ((java.util.List) v5_1.e);
                v11_4 = ((java.util.List) v5_1.d);
                v12_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                v13_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                v14_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v1_41);
                break;
            case 5:
                v2_36 = v5_1.l;
                v3_20 = ((java.util.List) v5_1.k);
                v4_28 = ((String) v5_1.j);
                v6_17 = ((String) v5_1.i);
                v7_13 = ((java.util.List) v5_1.h);
                v10_11 = ((String) v5_1.g);
                v11_10 = ((java.util.List) v5_1.f);
                v12_10 = ((java.util.List) v5_1.e);
                v13_11 = ((java.util.List) v5_1.d);
                String v14_23 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                v15_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                int v31_15 = v5_1.m;
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_71 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v1_41);
                v0_29 = v14_23;
                v14_7 = v1_71;
                v1_72 = v31_15;
                break;
            case 6:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v18_10 = v1_41;
                v2_33 = v5_1.l;
                v3_20 = ((java.util.List) v5_1.k);
                v4_28 = ((String) v5_1.j);
                v6_17 = ((String) v5_1.i);
                v7_13 = ((java.util.List) v5_1.h);
                v10_11 = ((String) v5_1.g);
                v11_10 = ((java.util.List) v5_1.f);
                v12_10 = ((java.util.List) v5_1.e);
                v13_11 = ((java.util.List) v5_1.d);
                String v14_21 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                v15_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                v31_14 = v5_1.m;
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_65 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v18_10);
                v0_29 = v14_21;
                v14_7 = v1_65;
                v1_66 = v18_10;
                v18_0 = "firstGroup.joinNotice";
                break;
            case 7:
                v2_33 = v5_1.l;
                v3_20 = ((java.util.List) v5_1.k);
                v4_28 = ((String) v5_1.j);
                v6_17 = ((String) v5_1.i);
                v7_13 = ((java.util.List) v5_1.h);
                v10_11 = ((String) v5_1.g);
                v11_10 = ((java.util.List) v5_1.f);
                v12_10 = ((java.util.List) v5_1.e);
                v13_11 = ((java.util.List) v5_1.d);
                v14_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                v15_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                int v31_13 = v5_1.m;
                v1_62 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v1_41);
                v0_28 = v31_13;
                v18_0 = "firstGroup.joinNotice";
                break;
            case 8:
                int v2_34 = v5_1.l;
                v3_20 = ((java.util.List) v5_1.k);
                v4_28 = ((String) v5_1.j);
                v6_17 = ((String) v5_1.i);
                v7_13 = ((java.util.List) v5_1.h);
                v10_11 = ((String) v5_1.g);
                v11_10 = ((java.util.List) v5_1.f);
                v12_10 = ((java.util.List) v5_1.e);
                v13_11 = ((java.util.List) v5_1.d);
                v14_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                v15_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                int v31_12 = v5_1.m;
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_59 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v1_41);
                v16_8 = v31_12;
                v19_2 = v2_34;
                v18_0 = "firstGroup.joinNotice";
                v9_17 = v1_59;
                break;
            case 9:
                v2_33 = v5_1.l;
                v3_20 = ((java.util.List) v5_1.k);
                v4_28 = ((String) v5_1.j);
                v6_17 = ((String) v5_1.i);
                v7_13 = ((java.util.List) v5_1.h);
                v10_11 = ((String) v5_1.g);
                v11_10 = ((java.util.List) v5_1.f);
                v12_10 = ((java.util.List) v5_1.e);
                v13_11 = ((java.util.List) v5_1.d);
                v14_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                v15_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                int v31_11 = v5_1.m;
                v1_56 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v1_41);
                v16_7 = v31_11;
                v18_0 = "firstGroup.joinNotice";
                break;
            case 10:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v18_6 = v1_41;
                int v2_31 = v5_1.l;
                v3_20 = ((java.util.List) v5_1.k);
                v4_28 = ((String) v5_1.j);
                v6_17 = ((String) v5_1.i);
                v7_13 = ((java.util.List) v5_1.h);
                v10_11 = ((String) v5_1.g);
                v11_10 = ((java.util.List) v5_1.f);
                v12_10 = ((java.util.List) v5_1.e);
                v13_11 = ((java.util.List) v5_1.d);
                String v14_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                v15_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                int v31_10 = v5_1.m;
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_52 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v18_6);
                v16_6 = v14_15;
                v14_7 = v1_52;
                v1_53 = v18_6;
                v18_0 = "firstGroup.joinNotice";
                v9_16 = v2_31;
                v2_32 = v31_10;
                break;
            case 11:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v18_5 = v1_41;
                int v2_29 = v5_1.l;
                kotlin.Triple v3_18 = ((java.util.List) v5_1.k);
                int v4_24 = ((String) v5_1.j);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_14 = ((String) v5_1.i);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_11 = ((java.util.List) v5_1.h);
                v10_11 = ((String) v5_1.g);
                v11_10 = ((java.util.List) v5_1.f);
                v12_10 = ((java.util.List) v5_1.e);
                v13_11 = ((java.util.List) v5_1.d);
                v14_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                v15_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                int v31_9 = v5_1.m;
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_48 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v18_5);
                v0_27 = v1_48;
                v1_49 = v18_5;
                v18_0 = "firstGroup.joinNotice";
                v9_15 = v7_11;
                v7_1 = v6_14;
                v6_2 = v5_1;
                v5_2 = v4_24;
                v4_26 = v3_18;
                v3_1 = v2_29;
                v2_30 = v31_9;
                break;
            case 12:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v18_4 = v1_41;
                int v2_25 = v5_1.l;
                kotlin.Triple v3_15 = ((java.util.List) v5_1.k);
                int v4_21 = ((String) v5_1.j);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_11 = ((String) v5_1.i);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_8 = ((java.util.List) v5_1.h);
                Object v10_8 = ((String) v5_1.g);
                String v11_8 = ((java.util.List) v5_1.f);
                String v12_8 = ((java.util.List) v5_1.e);
                Object v13_9 = ((java.util.List) v5_1.d);
                String v14_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                Object v15_8 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                int v31_8 = v5_1.m;
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_44 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v18_4);
                v2_27 = v1_44;
                v1_45 = v18_4;
                v18_0 = "firstGroup.joinNotice";
                v9_14 = v6_11;
                v6_12 = v3_15;
                v3_16 = v15_8;
                v15_4 = v14_11;
                v14_3 = v13_9;
                v13_1 = v12_8;
                v12_1 = v11_8;
                v11_1 = v10_8;
                v10_1 = v7_8;
                v7_9 = v5_1;
                v5_2 = v4_21;
                v4_22 = v2_25;
                v0_25 = v31_8;
                break;
            case 13:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v18_3 = v1_41;
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_40 = v5_1.m;
                v2_1 = v5_1.l;
                v3_0 = ((java.util.List) v5_1.j);
                int v4_19 = ((String) v5_1.i);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_9 = ((java.util.List) v5_1.h);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_6 = ((String) v5_1.g);
                Object v10_6 = ((java.util.List) v5_1.f);
                String v11_6 = ((java.util.List) v5_1.e);
                String v12_6 = ((java.util.List) v5_1.d);
                Object v13_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                String v14_9 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                v15_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v18_3);
                v6_0 = v4_19;
                v4_0 = v14_9;
                v14_2 = v13_7;
                v13_0 = v12_6;
                v12_0 = v11_6;
                v11_0 = v10_6;
                v10_0 = v7_6;
                v7_0 = v6_9;
                v0_25 = v1_40;
                v1_3 = v18_3;
                v18_0 = "firstGroup.joinNotice";
                break;
            case 14:
                v2_4 = v5_1.l;
                v3_0 = ((java.util.List) v5_1.k);
                v4_1 = ((String) v5_1.j);
                v6_0 = ((String) v5_1.i);
                v7_0 = ((java.util.List) v5_1.h);
                v10_0 = ((String) v5_1.g);
                v11_0 = ((java.util.List) v5_1.f);
                v12_0 = ((java.util.List) v5_1.e);
                v13_0 = ((java.util.List) v5_1.d);
                v14_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                v15_3 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                int v31_7 = v5_1.m;
                v1_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v1_41);
                v18_0 = "firstGroup.joinNotice";
                v9_5 = v8_9;
                v8_2 = v31_7;
                break;
            case 15:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_88 = v5_1.m;
                int v2_52 = v5_1.l;
                kotlin.Triple v3_39 = ((String) v5_1.j);
                int v4_49 = ((String) v5_1.i);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v6_30 = ((java.util.List) v5_1.h);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_27 = ((String) v5_1.g);
                Object v10_28 = ((java.util.List) v5_1.f);
                v11_2 = ((java.util.List) v5_1.e);
                v12_2 = ((java.util.List) v5_1.d);
                Object v13_28 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                String v14_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                v15_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v1_41);
                v18_0 = "firstGroup.joinNotice";
                v0_4 = v10_28;
                v10_1 = v6_30;
                v6_1 = v3_39;
                v3_1 = v2_52;
                v2_6 = v1_88;
                v1_11 = v14_1;
                v14_4 = v13_28;
                v13_2 = v7_27;
                v7_1 = v4_49;
                break;
            case 16:
                v1_31 = v5_1.m;
                v2_15 = v5_1.l;
                v3_5 = ((String) v5_1.j);
                v4_15 = ((String) v5_1.i);
                v6_6 = ((java.util.List) v5_1.h);
                v7_4 = ((String) v5_1.g);
                v10_4 = ((java.util.List) v5_1.f);
                v11_2 = ((java.util.List) v5_1.e);
                v12_2 = ((java.util.List) v5_1.d);
                v13_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                v14_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                v15_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v1_41);
                v18_0 = "firstGroup.joinNotice";
                break;
            case 17:
                int v2_28 = v5_1.m;
                v3_1 = v5_1.l;
                v4_14 = ((String) v5_1.k);
                v6_1 = ((String) v5_1.j);
                v7_1 = ((String) v5_1.i);
                v10_1 = ((java.util.List) v5_1.h);
                v13_2 = ((String) v5_1.g);
                Object v15_15 = ((java.util.List) v5_1.f);
                v11_2 = ((java.util.List) v5_1.e);
                v12_2 = ((java.util.List) v5_1.d);
                v14_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v18_12 = v1_41;
                int v31_16 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_1.b);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_75 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v18_12);
                v17_1 = v31_16;
                v31_6 = v2_28;
                v0_15 = v8_9;
                v8_13 = "firstGroup.joinNotice";
                v9_9 = v15_15;
                v15_2 = v1_75;
                v1_28 = v18_12;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_15;
    }

    public final boolean h()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.b;
    }

    public final Object j(com.yunke.common.net.entity.GroupSettingEntity p17, kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$e)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$e(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$e) p18);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$e) p18).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$e) p18).f = (v2_2 - -2147483648);
            }
        }
        Integer v4_9;
        Integer v4_5;
        Integer v10_2;
        String v1_2;
        Integer v4_2;
        String v11_1;
        String v13_3;
        Object v0_6 = v1_1.d;
        StringBuilder v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Integer v4_4 = v1_1.f;
        if (v4_4 == null) {
            kotlin.ResultKt.throwOnFailure(v0_6);
            v4_5 = p17;
            v1_1.a = p17;
            v1_1.f = 1;
            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.K("移出成员", 1, v1_1) != v3_2) {
                Object v0_11 = new java.util.ArrayList();
                v4_2 = v4_5.getMembers().iterator();
                v13_3 = v1_1;
                v1_2 = v0_11;
                if (!v4_2.hasNext()) {
                    v13_3.a = v1_2;
                    v13_3.b = 0;
                    v13_3.f = 4;
                    v0_6 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.l(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, "移出", 0, v13_3, 2, 0);
                    if (v0_6 == v3_2) {
                        return v3_2;
                    }
                } else {
                    Object v0_14 = ((com.yunke.common.net.entity.GroupFriendsEntity) v4_2.next());
                    String v11_3 = v0_14.getNickname();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_3, "entity.nickname");
                    v13_3.a = v1_2;
                    v13_3.b = v4_2;
                    v13_3.c = v0_14;
                    v13_3.f = 2;
                    Integer v10_7 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.g0(v11_3, v13_3);
                    if (v10_7 != v3_2) {
                        v4_9 = v0_14;
                        v0_6 = v10_7;
                        v10_2 = v4_2;
                        v11_1 = v1_2;
                        v1_1 = v13_3;
                        Object v0_15 = ((String) v0_6);
                        if (v0_15 != null) {
                            long v12_0 = com.yunke.helper.script.Script.a.n();
                            String v13_1 = new StringBuilder();
                            v13_1.append("----当前移出好友搜索失败---");
                            v13_1.append(v0_15);
                            com.yunke.util.j.c(v12_0, v13_1.toString());
                        }
                        Object v0_1;
                        long v12_2 = new com.yunke.common.net.request.GroupOperateLogsBody();
                        v12_2.setOperateObjectType(2);
                        v12_2.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(v4_9.getId()));
                        if (v0_15 != null) {
                            v0_1 = 2;
                        } else {
                            v0_1 = 1;
                        }
                        v12_2.setRemoveMemberStatus(v0_1);
                        v11_1.add(v12_2);
                        v1_1.a = v11_1;
                        v1_1.b = v10_2;
                        v1_1.c = 0;
                        v1_1.f = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_2) {
                            v13_3 = v1_1;
                            v4_2 = v10_2;
                            v1_2 = v11_1;
                        }
                    }
                }
            }
        } else {
            if (v4_4 == 1) {
                v4_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
            } else {
                if (v4_4 == 2) {
                    v4_9 = ((com.yunke.common.net.entity.GroupFriendsEntity) v1_1.c);
                    v10_2 = ((java.util.Iterator) v1_1.b);
                    v11_1 = ((java.util.List) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_6);
                } else {
                    if (v4_4 == 3) {
                        v4_2 = ((java.util.Iterator) v1_1.b);
                        Integer v10_4 = ((java.util.List) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_6);
                        v13_3 = v1_1;
                        v1_2 = v10_4;
                    } else {
                        if (v4_4 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v1_2 = ((java.util.List) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_6);
                        }
                    }
                }
            }
        }
        Object v0_5 = ((String) v0_6);
        if (v0_5 == null) {
            return v1_2;
        } else {
            String v1_6 = com.yunke.helper.script.Script.a.n();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("---移出好友结果异常---");
            v3_1.append(v0_5);
            com.yunke.util.j.c(v1_6, v3_1.toString());
            return 0;
        }
    }

    public final Object k(com.yunke.common.net.entity.TaskEntity p24, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p25, kotlin.coroutines.Continuation p26)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v2_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_1;
        if (!(p26 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$f)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$f(this, p26);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$f) p26);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$f) p26).j;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$f) p26).j = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v4_0;
        String v13_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v16_3;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v7_0;
        String v13_3;
        Object v0_2;
        String v13_4;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v9_0;
        int v12_2;
        String v11_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v9_3;
        String v11_3;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v1_2;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v4_10;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v7_8;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v14_4;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v10_14;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v14_5;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v9_8;
        String v11_8;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v9_10;
        String v11_10;
        Object v0_5 = v1_1.h;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v4_4 = p24.getGroups();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "taskEntity.groups");
                v4_0 = new kotlin.collections.ArrayDeque(v4_4);
                v9_3 = v1_1;
                v13_3 = v2_0;
                v0_2 = p24;
                v1_2 = p25;
                if (v4_0.isEmpty()) {
                    Object v0_6 = v0_2.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "taskEntity.taskKey");
                    v9_3.a = 0;
                    v9_3.b = 0;
                    v9_3.c = 0;
                    v9_3.d = 0;
                    v9_3.j = 10;
                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.f0(v0_6, v9_3) != v3_0) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                    }
                } else {
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v10_8 = ((com.yunke.common.net.entity.GroupSettingEntity) v4_0.removeFirst());
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c.clear();
                    String v11_6 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a;
                    v12_2 = v11_6.I(v10_8.getOperateType());
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v14_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    StringBuilder v15_1 = new StringBuilder();
                    v15_1.append("准备执行{");
                    v15_1.append(v12_2);
                    v15_1.append("}，请勿操作屏幕");
                    v14_1.f(v15_1.toString());
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v7_5 = com.yunke.helper.script.Script.a.n();
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v14_3 = com.yunke.util.GsonUtils.a.d(v10_8);
                    StringBuilder v15_3 = new StringBuilder();
                    v15_3.append("---firstGroup--");
                    v15_3.append(v14_3);
                    com.yunke.util.j.c(v7_5, v15_3.toString());
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v7_6 = v10_8.getNickname();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "firstGroup.nickname");
                    v9_3.a = v13_3;
                    v9_3.b = v0_2;
                    v9_3.c = v1_2;
                    v9_3.d = v4_0;
                    v9_3.e = v10_8;
                    v9_3.f = v12_2;
                    v9_3.j = 1;
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v7_7 = v11_6.m0(v7_6, v9_3);
                    if (v7_7 != v3_0) {
                        v7_0 = v0_2;
                        v0_5 = v7_7;
                        v11_1 = v1_2;
                        v1_1 = v9_3;
                        v9_0 = v10_8;
                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v16_0 = v13_3;
                        Object v0_9 = ((String) v0_5);
                        if (v0_9 == null) {
                            v13_1 = v16_0;
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("成功进入群聊界面，请勿操作屏幕");
                            String v8_3 = v9_0.getNickname();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "firstGroup.nickname");
                            v1_1.a = v13_1;
                            v1_1.b = v7_0;
                            v1_1.c = v11_1;
                            v1_1.d = v4_0;
                            v1_1.e = v9_0;
                            v1_1.f = v12_2;
                            v1_1.j = 3;
                            v0_5 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.M(v8_3, 1, v1_1);
                            if (v0_5 != v3_0) {
                                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v16_1 = v13_1;
                                Object v0_13 = ((kotlin.Pair) v0_5);
                                String v8_5 = ((String) v0_13.component1());
                                Object v0_16 = ((Number) v0_13.component2()).intValue();
                                if (v8_5 == null) {
                                    String v8_7;
                                    v14_4 = v16_1;
                                    if (v9_0.getOperateType() != 4) {
                                        v8_7 = "移出";
                                    } else {
                                        v8_7 = "添加";
                                    }
                                    v1_1.a = v14_4;
                                    v1_1.b = v7_0;
                                    v1_1.c = v11_1;
                                    v1_1.d = v4_0;
                                    v1_1.e = v9_0;
                                    v1_1.f = v12_2;
                                    v1_1.g = v0_16;
                                    v1_1.j = 5;
                                    String v8_8 = v14_4.d(v8_7, v1_1);
                                    if (v8_8 != v3_0) {
                                        v13_4 = v7_0;
                                        v10_14 = v11_1;
                                        v7_8 = v0_16;
                                        v11_8 = v4_0;
                                        v0_5 = v8_8;
                                        v4_10 = v9_0;
                                        v9_8 = v12_2;
                                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v16_2 = v14_4;
                                        Object v0_17 = ((String) v0_5);
                                        if (v0_17 == null) {
                                            v14_5 = v16_2;
                                            v10_14.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c(v16_2, v4_10.getId(), 1, 0, 0, 12, 0));
                                            Object v0_20 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                            String v8_11 = new StringBuilder();
                                            v8_11.append("准备搜索好友进行");
                                            v8_11.append(v9_8);
                                            v8_11.append("，请勿操作屏幕");
                                            v0_20.f(v8_11.toString());
                                            Object v0_22 = v4_10.getMembers();
                                            if ((v0_22 != null) && (!v0_22.isEmpty())) {
                                                if (v4_10.getOperateType() != 4) {
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "firstGroup");
                                                    v1_1.a = v14_5;
                                                    v1_1.b = v13_4;
                                                    v1_1.c = v10_14;
                                                    v1_1.d = v11_8;
                                                    v1_1.e = v4_10;
                                                    v1_1.f = 0;
                                                    v1_1.j = 8;
                                                    v0_5 = v14_5.j(v4_10, v1_1);
                                                    if (v0_5 != v3_0) {
                                                        v9_10 = v11_8;
                                                        v11_10 = v13_4;
                                                        v16_3 = v14_5;
                                                        Object v0_27 = ((java.util.List) v0_5);
                                                        if ((v0_27 != null) && (!v0_27.isEmpty())) {
                                                            v10_14.f().addAll(v0_27);
                                                        } else {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---踢人出群失败---");
                                                            v10_14.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c(v16_3, v4_10.getId(), 1, 0, 3, 4, 0));
                                                        }
                                                        v4_0 = v9_10;
                                                        v13_4 = v11_10;
                                                        v11_3 = v16_3;
                                                        v1_1.a = v11_3;
                                                        v1_1.b = v13_4;
                                                        v1_1.c = v10_14;
                                                        v1_1.d = v4_0;
                                                        v1_1.e = 0;
                                                        v1_1.f = 0;
                                                        v1_1.j = 9;
                                                        if (v11_3.i(v10_14, v1_1) != v3_0) {
                                                            v9_3 = v1_1;
                                                            v1_2 = v10_14;
                                                            v0_2 = v13_4;
                                                            v13_3 = v11_3;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "firstGroup");
                                                    v1_1.a = v14_5;
                                                    v1_1.b = v13_4;
                                                    v1_1.c = v10_14;
                                                    v1_1.d = v11_8;
                                                    v1_1.e = 0;
                                                    v1_1.f = 0;
                                                    v1_1.j = 7;
                                                    v0_5 = v14_5.g(v4_10, v7_8, v10_14, v1_1);
                                                    if (v0_5 != v3_0) {
                                                        v9_3 = v1_1;
                                                        v1_2 = v10_14;
                                                        v4_0 = v11_8;
                                                        Object v0_33 = ((kotlin.Triple) v0_5);
                                                        v0_33.component1();
                                                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v7_13 = ((String) v0_33.component2());
                                                        v0_33.component3();
                                                        if ((android.text.TextUtils.isEmpty(v7_13)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v7_13, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.g()))) {
                                                            v10_14 = v1_2;
                                                            v1_1 = v9_3;
                                                            v11_3 = v14_5;
                                                        } else {
                                                            v0_2 = v13_4;
                                                            v13_3 = v14_5;
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                                v4_0 = v11_8;
                                            }
                                        } else {
                                            com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v7_15 = com.yunke.helper.script.Script.a.n();
                                            String v8_15 = new StringBuilder();
                                            v8_15.append("---群成员管理失败---");
                                            v8_15.append(v0_17);
                                            com.yunke.util.j.c(v7_15, v8_15.toString());
                                            v14_5 = v16_2;
                                            v10_14.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c(v16_2, v4_10.getId(), 3, 0, 0, 12, 0));
                                            v1_1.a = v14_5;
                                            v1_1.b = v13_4;
                                            v1_1.c = v10_14;
                                            v1_1.d = v11_8;
                                            v1_1.e = 0;
                                            v1_1.f = 0;
                                            v1_1.j = 6;
                                            if (v14_5.i(v10_14, v1_1) != v3_0) {
                                                v9_3 = v1_1;
                                                v1_2 = v10_14;
                                                v4_0 = v11_8;
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    Object v0_48 = com.yunke.helper.script.Script.a.n();
                                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v10_17 = new StringBuilder();
                                    v10_17.append("---点击群聊顶部更多失败---");
                                    v10_17.append(v8_5);
                                    com.yunke.util.j.c(v0_48, v10_17.toString());
                                    v14_5 = v16_1;
                                    v11_1.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c(v16_1, v9_0.getId(), 3, 0, 0, 12, 0));
                                    v1_1.a = v14_5;
                                    v1_1.b = v7_0;
                                    v1_1.c = v11_1;
                                    v1_1.d = v4_0;
                                    v1_1.e = 0;
                                    v1_1.f = 0;
                                    v1_1.j = 4;
                                    if (v14_5.i(v11_1, v1_1) != v3_0) {
                                        v9_3 = v1_1;
                                        v0_2 = v7_0;
                                        v1_2 = v11_1;
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            String v8_20 = com.yunke.helper.script.Script.a.n();
                            com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v10_19 = new StringBuilder();
                            v10_19.append("---当前群聊搜索失败---");
                            v10_19.append(v0_9);
                            com.yunke.util.j.c(v8_20, v10_19.toString());
                            v13_3 = v16_0;
                            v11_1.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c(v16_0, v9_0.getId(), 2, 0, 0, 12, 0));
                            v1_1.a = v13_3;
                            v1_1.b = v7_0;
                            v1_1.c = v11_1;
                            v1_1.d = v4_0;
                            v1_1.e = 0;
                            v1_1.f = 0;
                            v1_1.j = 2;
                            if (v13_3.i(v11_1, v1_1) != v3_0) {
                                v9_3 = v1_1;
                                v0_2 = v7_0;
                                v1_2 = v11_1;
                            } else {
                            }
                        }
                    } else {
                    }
                }
            case 1:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v4_3 = ((String) v1_1.f);
                v9_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v10_5 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v11_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                int v12_4 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v13_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v7_0 = v12_4;
                v12_2 = v4_3;
                v4_0 = v10_5;
                break;
            case 2:
            case 6:
                v4_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v9_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v10_3 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v11_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v9_3 = v1_1;
                v1_2 = v9_2;
                v0_2 = v10_3;
                break;
            case 3:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v4_20 = ((String) v1_1.f);
                v9_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v10_1 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v11_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                int v12_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v7_0 = v12_1;
                v12_2 = v4_20;
                v4_0 = v10_1;
                break;
            case 4:
                v4_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v9_17 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v10_25 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                String v11_16 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v9_3 = v1_1;
                v1_2 = v9_17;
                v0_2 = v10_25;
                v13_3 = v11_16;
                break;
            case 5:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v4_16 = v1_1.g;
                v9_8 = ((String) v1_1.f);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v10_23 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v11_8 = ((kotlin.collections.ArrayDeque) v1_1.d);
                int v12_14 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v13_4 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v7_8 = v4_16;
                v4_10 = v10_23;
                v10_14 = v12_14;
                break;
            case 7:
                v4_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v9_14 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v10_21 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                String v11_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v9_3 = v1_1;
                v1_2 = v9_14;
                v13_4 = v10_21;
                v14_5 = v11_13;
                break;
            case 8:
                v4_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v9_10 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v10_14 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v11_10 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v12_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v16_3 = v12_9;
                break;
            case 9:
                v4_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v9_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript v10_13 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v11_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v9_3 = v1_1;
                v1_2 = v9_7;
                v0_2 = v10_13;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_5);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final void l(boolean p1)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.b = p1;
        return;
    }

    public final Object m(com.yunke.common.net.entity.TaskEntity p9, com.yunke.repository.db.table.AppInstanceModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$g v0_2;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$g)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$g(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$g) p11);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$g) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript$g) p11).e = (v1_2 - -2147483648);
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
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.c.clear();
                    String v11_6 = new com.yunke.common.net.request.TaskCompleteBody();
                    v11_6.setTaskKey(p9.getTaskKey());
                    v11_6.setDoStatus(2);
                    v11_6.setUserId(com.yunke.login.l0.C().userId);
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v4_5 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession(v11_6, 0, 2, 0);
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
                    if (v10_1.k(p9, v4_5, v0_2) == v1_1) {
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
                v10_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript) v0_2.a);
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
