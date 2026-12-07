package com.yunke.helper.script.wework.weworkGroup;
public final class WeworkGroupMemberManagementTwoScript {
    public static final com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript a;
    private static java.util.List b;
    public static final int c;

    static WeworkGroupMemberManagementTwoScript()
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.a = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript();
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.b = new java.util.ArrayList();
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.c = 8;
        return;
    }

    private WeworkGroupMemberManagementTwoScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript p0, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p1, kotlin.coroutines.Continuation p2)
    {
        return p0.h(p1, p2);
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

    static synthetic com.yunke.common.net.request.GroupOperateLogsBody c(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript p1, int p2, int p3, int p4, int p5, int p6, Object p7)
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

    public static synthetic Object f(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript p6, com.yunke.common.net.entity.GroupSettingEntity p7, int p8, int p9, java.util.List p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p9 = 0;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.e(p7, p8, p9, p10, p11);
    }

    private final Object h(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$d v0_2;
        if (!(p6 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$d)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$d(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$d) p6);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$d) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$d) p6).d = (v1_2 - -2147483648);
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

    public static synthetic Object l(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.k(p1, p2, p3);
    }

    public final Object d(String p19, kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        if (!(p20 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$a)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$a(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$a) p20);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$a) p20).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$a) p20).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$a v7 = v1_1;
        int v4_0;
        Object v0_1;
        Object v0_15;
        Object v3_2;
        int v4_6;
        Object v0_4;
        Object v12_0;
        Object v3_5;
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

    public final Object e(com.yunke.common.net.entity.GroupSettingEntity p34, int p35, int p36, java.util.List p37, kotlin.coroutines.Continuation p38)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v3_1;
        int v0_0 = p36;
        int v1_0 = p37;
        if (!(p38 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$b)) {
            v3_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$b(this, p38);
        } else {
            v3_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$b) p38);
            int v4_33 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$b) p38).m;
            if ((v4_33 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$b) p38).m = (v4_33 - -2147483648);
            }
        }
        int v10_0 = v3_1;
        int v1_1;
        long v9_7;
        long v15_0;
        long v9_1;
        StringBuilder v6_0;
        com.yunke.common.net.request.GroupOperateLogsBody v3_5;
        StringBuilder v14_13;
        int v1_7;
        String v2_4;
        int v0_7;
        int v5_11;
        int v4_0;
        int v4_32;
        int v0_3;
        StringBuilder v6_2;
        int v5_2;
        int v13_8;
        long v7_0;
        int v5_19;
        int v8_14;
        StringBuilder v14_4;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript v18;
        int v0_1;
        long v9_17;
        long v7_5;
        int v8_11;
        int v0_5;
        int v13_0;
        int v13_10;
        int v1_5;
        int v5_4;
        int v1_2;
        int v0_2;
        int v4_16;
        int v5_0;
        int v8_23;
        int v19_0;
        long v9_4;
        StringBuilder v14_1;
        int v8_1;
        int v8_7;
        long v15_3;
        StringBuilder v6_1;
        int v1_3;
        int v5_1;
        long v7_2;
        int v8_4;
        StringBuilder v14_0;
        String v2_0 = v10_0.k;
        com.yunke.common.net.request.GroupOperateLogsBody v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v11_0 = "";
        int v12_0 = "---内部拉人结果异常---";
        switch (v10_0.m) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_0);
                String v2_2 = new java.util.ArrayList();
                int v5_6 = com.yunke.helper.script.Script.a.n();
                StringBuilder v6_5 = com.yunke.util.GsonUtils.a.d(p37);
                long v7_9 = new StringBuilder();
                v7_9.append("back===");
                v7_9.append(p36);
                v7_9.append("---labList");
                v7_9.append(v6_5);
                com.yunke.util.j.a(v5_6, v7_9.toString());
                if (p36 != 0) {
                    v13_0 = v2_2;
                    v8_14 = 0;
                    v14_1 = 0;
                    v15_0 = 0;
                    v2_4 = p37;
                    v1_5 = p36;
                    v0_5 = p34;
                    v4_16 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v4_16.element = "";
                    v5_19 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v5_19.element = new java.util.ArrayList();
                    if ((v2_4 != null) && (!v2_4.isEmpty())) {
                        ((java.util.List) v5_19.element).addAll(v2_4);
                        StringBuilder v6_26 = com.yunke.helper.script.Script.a.n();
                        String v2_22 = com.yunke.util.GsonUtils.a.d(v2_4);
                        long v7_17 = new StringBuilder();
                        v7_17.append("本次执行的标签列表");
                        v7_17.append(v2_22);
                        com.yunke.util.j.a(v6_26, v7_17.toString());
                    }
                    String v2_27;
                    if (((java.util.Collection) v5_19.element).isEmpty()) {
                        v2_27 = 1;
                        if (v1_5 == v2_27) {
                            int v0_10 = v0_5.getMaxMemberCount500();
                            String v2_29 = ((40 - v8_14) - v15_0);
                            if (((((v0_10 - v14_1) - v8_14) - v15_0) > 0) && (v2_29 > null)) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索标签好友");
                                v8_1 = v5_19;
                                v5_0 = v8_14;
                                v1_1 = v0_10;
                                v0_1 = v2_29;
                                v9_1 = v4_16;
                                v7_0 = v14_1;
                                v6_0 = v15_0;
                                if (((java.util.Collection) v8_1.element).isEmpty()) {
                                    v18 = v12_0;
                                    v5_19 = v8_1;
                                    v4_16 = v9_1;
                                    long v9_19 = v10_0;
                                    v9_19.a = v13_0;
                                    v9_19.b = v4_16;
                                    v9_19.c = v5_19;
                                    v9_19.d = 0;
                                    v9_19.e = 0;
                                    v9_19.m = 13;
                                    v2_0 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.l(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, "确定", 0, v9_19, 2, 0);
                                    if (v2_0 != v3_2) {
                                        v1_7 = v4_16;
                                        v0_7 = v5_19;
                                        v10_0 = v9_19;
                                        String v2_89 = ((String) v2_0);
                                        if (v2_89 == null) {
                                            v10_0.a = v13_0;
                                            v10_0.b = v1_7;
                                            v10_0.c = v0_7;
                                            v10_0.m = 14;
                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.s0(v10_0) != v3_2) {
                                                v3_5 = v13_0;
                                                return new kotlin.Triple(v3_5, v1_7.element, v0_7.element);
                                            } else {
                                            }
                                        } else {
                                            com.yunke.common.net.request.GroupOperateLogsBody v3_8 = com.yunke.helper.script.Script.a.n();
                                            int v4_36 = new StringBuilder();
                                            v4_36.append(v18);
                                            v4_36.append(v2_89);
                                            com.yunke.util.j.c(v3_8, v4_36.toString());
                                            return new kotlin.Triple(0, v1_7.element, v0_7.element);
                                        }
                                    } else {
                                    }
                                } else {
                                    v10_0.a = v13_0;
                                    v10_0.b = v9_1;
                                    v10_0.c = v8_1;
                                    v10_0.d = 0;
                                    v10_0.e = 0;
                                    v10_0.f = v7_0;
                                    v10_0.g = v6_0;
                                    v10_0.h = v5_0;
                                    v10_0.i = v1_1;
                                    v10_0.j = v0_1;
                                    v10_0.m = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v10_0) != v3_2) {
                                        v10_0.a = v13_0;
                                        v10_0.b = v9_1;
                                        v10_0.c = v8_1;
                                        v10_0.f = v7_0;
                                        v10_0.g = v6_0;
                                        v10_0.h = v5_0;
                                        v10_0.i = v1_1;
                                        v10_0.j = v0_1;
                                        v10_0.m = 7;
                                        v4_0 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.Y(v10_0);
                                        if (v4_0 != v3_2) {
                                            if (!((Boolean) v4_0).booleanValue()) {
                                                v10_0.a = v13_0;
                                                v10_0.b = v9_1;
                                                v10_0.c = v8_1;
                                                v10_0.f = v7_0;
                                                v10_0.g = v6_0;
                                                v10_0.h = v5_0;
                                                v10_0.i = v1_1;
                                                v10_0.j = v0_1;
                                                v10_0.m = 9;
                                                if (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.b(v10_0) != v3_2) {
                                                    v10_0.a = v13_0;
                                                    v10_0.b = v9_1;
                                                    v10_0.c = v8_1;
                                                    v10_0.f = v7_0;
                                                    v10_0.g = v6_0;
                                                    v10_0.h = v5_0;
                                                    v10_0.i = v1_1;
                                                    v10_0.j = v0_1;
                                                    v10_0.m = 10;
                                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.T(v10_0) != v3_2) {
                                                        int v4_31 = ((com.yunke.common.net.entity.GroupFriendsEntity) ((java.util.List) v8_1.element).get(0));
                                                        long v15_5 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                        StringBuilder v14_11 = v4_31.getNickname();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_11, "one.nickname");
                                                        int v22 = ((v7_0 + v5_0) + v6_0);
                                                        String v27 = String.valueOf(v4_31.getId());
                                                        Boolean v28 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        java.util.List v29_1 = ((java.util.List) v8_1.element);
                                                        v10_0.a = v13_0;
                                                        v10_0.b = v9_1;
                                                        v10_0.c = v8_1;
                                                        v10_0.d = v15_5;
                                                        v10_0.e = v15_5;
                                                        v10_0.f = v7_0;
                                                        v10_0.g = v6_0;
                                                        v10_0.h = v5_0;
                                                        v10_0.i = v1_1;
                                                        v10_0.j = v0_1;
                                                        v10_0.m = 11;
                                                        kotlin.jvm.internal.Ref$ObjectRef v21 = v0_1;
                                                        String v23 = v1_1;
                                                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$b v30 = v10_0;
                                                        int v26 = v13_0;
                                                        v2_0 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.o0(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, v14_11, v21, v22, v23, com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.b, 0, v26, v27, v28, v29_1, v30, 32, 0);
                                                        if (v2_0 != v3_2) {
                                                            v13_10 = v15_5;
                                                            v14_13 = v13_10;
                                                            v0_1 = v21;
                                                            v1_1 = v23;
                                                            v4_32 = v26;
                                                            v10_0 = v30;
                                                            v13_10.element = v2_0;
                                                            String v2_41 = com.yunke.helper.script.Script.a.n();
                                                            int v13_13 = ((kotlin.Triple) v14_13.element).getFirst();
                                                            long v15_8 = new StringBuilder();
                                                            v18 = v12_0;
                                                            v15_8.append("加好友返回");
                                                            v15_8.append(v13_13);
                                                            com.yunke.util.j.a(v2_41, v15_8.toString());
                                                            String v2_44 = ((java.util.List) v8_1.element).size();
                                                            int v12_3 = 0;
                                                            while (v12_3 < v2_44) {
                                                                long v15_24;
                                                                int v13_20 = new com.yunke.common.net.request.GroupOperateLogsBody();
                                                                v13_20.setOperateObjectType(2);
                                                                v13_20.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(((com.yunke.common.net.entity.GroupFriendsEntity) ((java.util.List) v8_1.element).get(v12_3)).getId()));
                                                                if (!((Boolean) ((kotlin.Triple) v14_13.element).getSecond()).booleanValue()) {
                                                                    v15_24 = 3;
                                                                } else {
                                                                    v15_24 = 1;
                                                                }
                                                                v13_20.setAddMemberStatus(v15_24);
                                                                v4_32.add(v13_20);
                                                                v12_3++;
                                                            }
                                                            if ((((kotlin.Triple) v14_13.element).getFirst() == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v14_13.element).getFirst(), com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.j()))) {
                                                                if (((kotlin.Triple) v14_13.element).getFirst() != null) {
                                                                    int v12_6 = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a;
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v14_13.element).getFirst(), v12_6.m())) {
                                                                        v9_1.element = v12_6.m();
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到上限了");
                                                                        v13_0 = v4_32;
                                                                    }
                                                                }
                                                                if ((((kotlin.Triple) v14_13.element).getFirst() == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v14_13.element).getFirst(), "到底了")) && (!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v14_13.element).getFirst(), "未找到标签")))) {
                                                                    v19_0 = v11_0;
                                                                    int v12 = 1;
                                                                    android.text.TextUtils.isEmpty(((CharSequence) ((kotlin.Triple) v14_13.element).getFirst()));
                                                                } else {
                                                                    ((java.util.List) v8_1.element).clear();
                                                                    String v2_77 = com.yunke.helper.script.Script.a.n();
                                                                    int v13_17 = ((kotlin.Triple) v14_13.element).getFirst();
                                                                    long v15_11 = new StringBuilder();
                                                                    v19_0 = v11_0;
                                                                    v15_11.append("到底了---");
                                                                    v15_11.append(v13_17);
                                                                    com.yunke.util.j.a(v2_77, v15_11.toString());
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v14_13.element).getFirst(), "未找到标签")) {
                                                                        com.yunke.rpa.api.By.a.g(0, 1);
                                                                        v9_1.element = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.a.l();
                                                                    } else {
                                                                        v10_0.a = v4_32;
                                                                        v10_0.b = v9_1;
                                                                        v10_0.c = v8_1;
                                                                        v10_0.d = 0;
                                                                        v10_0.e = 0;
                                                                        v10_0.f = v7_0;
                                                                        v10_0.g = v6_0;
                                                                        v10_0.h = v5_0;
                                                                        v10_0.i = v1_1;
                                                                        v10_0.j = v0_1;
                                                                        v10_0.m = 12;
                                                                        if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.c0(v10_0) != v3_2) {
                                                                            v14_4 = v6_0;
                                                                            v15_3 = v7_0;
                                                                            v13_8 = v9_1;
                                                                            v9_17 = v8_1;
                                                                            v8_23 = v4_32;
                                                                            v13_8.element = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.a.m();
                                                                            v13_0 = v8_23;
                                                                            v8_1 = v9_17;
                                                                            v9_1 = v13_8;
                                                                            v6_0 = v14_4;
                                                                            v7_0 = v15_3;
                                                                            v12 = 1;
                                                                            v12_0 = v18;
                                                                            v11_0 = v19_0;
                                                                        } else {
                                                                        }
                                                                    }
                                                                }
                                                                v13_0 = v4_32;
                                                            } else {
                                                                v9_1.element = v11_0;
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到群上限了");
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                v10_0.a = v13_0;
                                                v10_0.b = v9_1;
                                                v10_0.c = v8_1;
                                                v10_0.f = v7_0;
                                                v10_0.g = v6_0;
                                                v10_0.h = v5_0;
                                                v10_0.i = v1_1;
                                                v10_0.j = v0_1;
                                                v10_0.m = 8;
                                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.T(v10_0) != v3_2) {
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
                        v2_27 = 1;
                        if ((v1_5 != 1) && ((v8_14 + v15_0) < 38)) {
                        }
                    }
                    v18 = "---内部拉人结果异常---";
                } else {
                    int v5_8 = p34.getMembers();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_8, "firstGroup.members");
                    StringBuilder v6_8 = new java.util.ArrayList();
                    int v5_9 = v5_8.iterator();
                    while (v5_9.hasNext()) {
                        long v7_22 = v5_9.next();
                        int v8_28 = ((com.yunke.common.net.entity.GroupFriendsEntity) v7_22);
                        if ((v8_28.getType() == 2) || (v8_28.getType() == 3)) {
                            v6_8.add(v7_22);
                        }
                    }
                    if (v6_8.isEmpty()) {
                        v13_0 = v2_2;
                        v5_11 = 0;
                        v8_14 = 0;
                        v14_1 = 0;
                        v2_4 = p37;
                        v1_5 = p36;
                        v0_5 = p34;
                        StringBuilder v6_14 = v0_5.getMembers();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_14, "firstGroup.members");
                        long v7_13 = new java.util.ArrayList();
                        StringBuilder v6_15 = v6_14.iterator();
                        while (v6_15.hasNext()) {
                            long v9_21 = v6_15.next();
                            if (((com.yunke.common.net.entity.GroupFriendsEntity) v9_21).getType() == 1) {
                                v7_13.add(v9_21);
                            }
                        }
                        if (v7_13.isEmpty()) {
                            v15_0 = v5_11;
                        } else {
                            int v4_7 = v7_13.size();
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索内部员工");
                            long v7_14 = kotlin.collections.CollectionsKt.toMutableList(v7_13);
                            v10_0.a = v0_5;
                            v10_0.b = v2_4;
                            v10_0.c = v13_0;
                            v10_0.f = v1_5;
                            v10_0.g = v14_1;
                            v10_0.h = v5_11;
                            v10_0.i = v4_7;
                            v10_0.m = 4;
                            long v15_2 = v5_11;
                            int v5_17 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h0("企业通讯录", v7_14, 0, 0, v10_0);
                            if (v5_17 != v3_2) {
                                v9_4 = v0_5;
                                v6_1 = v1_5;
                                v8_4 = v2_4;
                                v0_2 = v4_7;
                                v2_0 = v5_17;
                                v7_2 = v13_0;
                                v5_1 = v14_1;
                                v1_2 = v15_2;
                                String v2_17 = ((kotlin.Pair) v2_0);
                                int v4_9 = ((String) v2_17.getFirst());
                                if (v4_9 != 0) {
                                    int v13_6 = com.yunke.helper.script.Script.a.n();
                                    StringBuilder v14_3 = new StringBuilder();
                                    v14_3.append("---内部拉人结果异常---");
                                    v14_3.append(v4_9);
                                    com.yunke.util.j.c(v13_6, v14_3.toString());
                                }
                                int v4_12 = ((java.util.Collection) v2_17.getSecond());
                                if ((v4_12 != 0) && (!v4_12.isEmpty())) {
                                    String v2_18 = v2_17.getSecond();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_18);
                                    v7_2.addAll(((java.util.Collection) v2_18));
                                }
                                v10_0.a = v9_4;
                                v10_0.b = v8_4;
                                v10_0.c = v7_2;
                                v10_0.f = v6_1;
                                v10_0.g = v5_1;
                                v10_0.h = v1_2;
                                v10_0.i = v0_2;
                                v10_0.m = 5;
                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h(v10_0) != v3_2) {
                                    v15_0 = v1_2;
                                    v14_1 = v5_1;
                                    v1_5 = v6_1;
                                    v13_0 = v7_2;
                                    v2_4 = v8_4;
                                    v8_14 = v0_2;
                                    v0_5 = v9_4;
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                        v14_0 = v6_8.size();
                        long v7_11 = kotlin.collections.CollectionsKt.toMutableList(v6_8);
                        v10_0.a = p34;
                        v10_0.b = p37;
                        v10_0.c = v2_2;
                        v10_0.f = p36;
                        v10_0.g = 0;
                        v10_0.h = v14_0;
                        v10_0.i = 0;
                        v10_0.m = 1;
                        int v5_13 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h0("我的客户", v7_11, 0, 1, v10_0);
                        if (v5_13 != v3_2) {
                            v9_7 = p34;
                            v7_5 = v2_2;
                            v2_0 = v5_13;
                            v5_4 = 0;
                            v8_11 = 0;
                            kotlin.Unit v34_1;
                            String v2_5 = ((kotlin.Pair) v2_0);
                            StringBuilder v6_12 = ((String) v2_5.getFirst());
                            if (v6_12 == null) {
                                v34_1 = v2_5;
                            } else {
                                int v13_3 = com.yunke.helper.script.Script.a.n();
                                v34_1 = v2_5;
                                String v2_7 = new StringBuilder();
                                v2_7.append("---搜索拉人结果异常---");
                                v2_7.append(v6_12);
                                com.yunke.util.j.c(v13_3, v2_7.toString());
                            }
                            String v2_10 = ((java.util.Collection) v34_1.getSecond());
                            if ((v2_10 != null) && (!v2_10.isEmpty())) {
                                String v2_12 = v34_1.getSecond();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_12);
                                v7_5.addAll(((java.util.Collection) v2_12));
                            }
                            v10_0.a = v9_7;
                            v10_0.b = v1_0;
                            v10_0.c = v7_5;
                            v10_0.f = v0_0;
                            v10_0.g = v8_11;
                            v10_0.h = v14_0;
                            v10_0.i = v5_4;
                            v10_0.m = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v10_0) != v3_2) {
                                v6_2 = v0_0;
                                v0_3 = v5_4;
                                v5_2 = v8_11;
                                v1_3 = v14_0;
                                v8_7 = v1_0;
                                v10_0.a = v9_7;
                                v10_0.b = v8_7;
                                v10_0.c = v7_5;
                                v10_0.f = v6_2;
                                v10_0.g = v5_2;
                                v10_0.h = v1_3;
                                v10_0.i = v0_3;
                                v10_0.m = 3;
                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h(v10_0) != v3_2) {
                                    v14_1 = v5_2;
                                    v13_0 = v7_5;
                                    v2_4 = v8_7;
                                    v8_14 = v0_3;
                                    v5_11 = v1_3;
                                    v1_5 = v6_2;
                                    v0_5 = v9_7;
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    }
                }
            case 1:
                int v0_4 = v10_0.i;
                int v1_4 = v10_0.h;
                int v5_3 = v10_0.g;
                StringBuilder v6_3 = v10_0.f;
                v7_5 = ((java.util.List) v10_0.c);
                int v8_10 = ((java.util.List) v10_0.b);
                v9_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v14_0 = v1_4;
                v1_0 = v8_10;
                v8_11 = v5_3;
                v5_4 = v0_4;
                v0_0 = v6_3;
                break;
            case 2:
                v0_3 = v10_0.i;
                v1_3 = v10_0.h;
                v5_2 = v10_0.g;
                v6_2 = v10_0.f;
                v7_5 = ((java.util.List) v10_0.c);
                v8_7 = ((java.util.List) v10_0.b);
                v9_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 3:
                v0_3 = v10_0.i;
                v1_3 = v10_0.h;
                v5_2 = v10_0.g;
                v6_2 = v10_0.f;
                v7_5 = ((java.util.List) v10_0.c);
                v8_7 = ((java.util.List) v10_0.b);
                v9_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 4:
                v0_2 = v10_0.i;
                v1_2 = v10_0.h;
                v5_1 = v10_0.g;
                v6_1 = v10_0.f;
                v7_2 = ((java.util.List) v10_0.c);
                v8_4 = ((java.util.List) v10_0.b);
                v9_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 5:
                v0_2 = v10_0.i;
                v1_2 = v10_0.h;
                v5_1 = v10_0.g;
                v6_1 = v10_0.f;
                v7_2 = ((java.util.List) v10_0.c);
                v8_4 = ((java.util.List) v10_0.b);
                v9_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 6:
                v0_1 = v10_0.j;
                v1_1 = v10_0.i;
                v5_0 = v10_0.h;
                v6_0 = v10_0.g;
                v7_0 = v10_0.f;
                v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.c);
                v9_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.b);
                v13_0 = ((java.util.List) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                StringBuilder v14 = 1000;
                break;
            case 7:
                v0_1 = v10_0.j;
                v1_1 = v10_0.i;
                v5_0 = v10_0.h;
                v6_0 = v10_0.g;
                v7_0 = v10_0.f;
                v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.c);
                v9_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.b);
                v13_0 = ((java.util.List) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v4_0 = v2_0;
                break;
            case 8:
            case 10:
                v0_1 = v10_0.j;
                v1_1 = v10_0.i;
                v5_0 = v10_0.h;
                v6_0 = v10_0.g;
                v7_0 = v10_0.f;
                v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.c);
                v9_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.b);
                v13_0 = ((java.util.List) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 9:
                v0_1 = v10_0.j;
                v1_1 = v10_0.i;
                v5_0 = v10_0.h;
                v6_0 = v10_0.g;
                v7_0 = v10_0.f;
                v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.c);
                v9_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.b);
                v13_0 = ((java.util.List) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 11:
                v0_1 = v10_0.j;
                v1_1 = v10_0.i;
                v5_0 = v10_0.h;
                int v8_24 = v10_0.g;
                long v9_18 = v10_0.f;
                v13_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.e);
                v14_13 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.d);
                long v15_9 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.c);
                StringBuilder v6_30 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.b);
                long v7_20 = ((java.util.List) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v4_32 = v7_20;
                v7_0 = v9_18;
                v9_1 = v6_30;
                v6_0 = v8_24;
                v8_1 = v15_9;
                break;
            case 12:
                v0_1 = v10_0.j;
                v1_1 = v10_0.i;
                v5_0 = v10_0.h;
                v14_4 = v10_0.g;
                v15_3 = v10_0.f;
                v9_17 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.c);
                v13_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.b);
                v8_23 = ((java.util.List) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v19_0 = "";
                v18 = "---内部拉人结果异常---";
                break;
            case 13:
                v0_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.c);
                v1_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.b);
                int v5_16 = ((java.util.List) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v13_0 = v5_16;
                v18 = "---内部拉人结果异常---";
                break;
            case 14:
                v0_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.c);
                v1_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v10_0.b);
                v3_5 = ((java.util.List) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                return new kotlin.Triple(v3_5, v1_7.element, v0_7.element);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    public final Object g(com.yunke.common.net.entity.GroupSettingEntity p26, int p27, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p28, kotlin.coroutines.Continuation p29)
    {
        int v2_2;
        if (!(p29 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$c)) {
            v2_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$c(this, p29);
        } else {
            v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$c) p29);
            kotlin.Triple v3_27 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$c) p29).m;
            if ((v3_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$c) p29).m = (v3_27 - -2147483648);
            }
        }
        Object v5_0 = v2_2;
        java.util.List v14_10;
        Object v13_11;
        int v2_1;
        int v15_7;
        kotlin.Triple v7_8;
        int v11_9;
        int v6_12;
        Object v13_13;
        int v12_6;
        kotlin.Triple v7_10;
        kotlin.Triple v3_25;
        int v15_11;
        int v4_8;
        int v11_12;
        int v6_15;
        int v2_6;
        int v12_9;
        kotlin.Triple v7_13;
        kotlin.Triple v3_10;
        int v11_15;
        kotlin.Triple v3_11;
        Object v13_1;
        int v4_12;
        kotlin.Triple v7_15;
        java.util.List v14_1;
        int v6_1;
        kotlin.Triple v3_13;
        int v11_1;
        int v15_1;
        kotlin.Triple v7_1;
        int v4_17;
        Object v0_1;
        Object v13_7;
        java.util.List v14_7;
        kotlin.Triple v3_1;
        Object v0_2;
        kotlin.Triple v1_12;
        int v4_1;
        int v6_8;
        Object v0_3;
        int v12_1;
        int v11_6;
        Object v13_10;
        kotlin.Triple v1_1 = v5_0.k;
        int v8_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v10_0 = 4;
        switch (v5_0.m) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_12 = new java.util.ArrayList();
                int v12_11 = new java.util.ArrayList();
                kotlin.Triple v1_2 = p26.getMembers();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "firstGroup.members");
                int v4_14 = new java.util.ArrayList();
                kotlin.Triple v1_3 = v1_2.iterator();
                while (v1_3.hasNext()) {
                    int v2_13 = v1_3.next();
                    if (((com.yunke.common.net.entity.GroupFriendsEntity) v2_13).getType() == 4) {
                        v4_14.add(v2_13);
                    }
                }
                v5_0.a = this;
                v5_0.b = p26;
                v13_11 = p28;
                v5_0.c = p28;
                v5_0.d = v11_12;
                v5_0.e = v12_11;
                v5_0.j = p27;
                v5_0.m = 1;
                kotlin.Triple v3_17 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.f(this, p26, p27, 0, v4_14, v5_0, 4, 0);
                if (v3_17 != v8_0) {
                    v0_2 = this;
                    v7_10 = p26;
                    v2_1 = p27;
                    v1_1 = v3_17;
                    v6_8 = v12_11;
                    kotlin.Triple v1_5 = ((kotlin.Triple) v1_1);
                    kotlin.Triple v3_19 = ((java.util.List) v1_5.component1());
                    v4_8 = ((String) v1_5.component2());
                    kotlin.Triple v1_7 = ((java.util.List) v1_5.component3());
                    if ((v3_19 != null) && ((!v3_19.isEmpty()) && ((android.text.TextUtils.isEmpty(v4_8)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v4_8, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.a.m()))))) {
                        v13_11.f().addAll(v3_19);
                        kotlin.Triple v3_21 = com.yunke.helper.script.Script.a.n();
                        int v12_19 = com.yunke.util.GsonUtils.a.d(v1_7);
                        java.util.List v14_12 = new StringBuilder();
                        v14_12.append("第一次返回标签列表");
                        v14_12.append(v12_19);
                        com.yunke.util.j.a(v3_21, v14_12.toString());
                        v5_0.a = v0_2;
                        v5_0.b = v7_10;
                        v5_0.c = v13_11;
                        v5_0.d = v11_12;
                        v5_0.e = v6_8;
                        v5_0.f = v4_8;
                        v5_0.g = v1_7;
                        v5_0.j = v2_1;
                        v5_0.m = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v5_0) != v8_0) {
                            v3_10 = v1_7;
                            v12_9 = v7_10;
                            v7_8 = v11_12;
                            v11_9 = v13_11;
                            v13_10 = v0_2;
                            v0_3 = v4_8;
                            kotlin.Triple v1_9 = new java.util.ArrayList();
                            v1_9.addAll(v3_10);
                            v5_0.a = v13_10;
                            v5_0.b = v12_9;
                            v5_0.c = v11_9;
                            v5_0.d = v7_8;
                            v5_0.e = v6_8;
                            v5_0.f = v4_8;
                            v5_0.g = v3_10;
                            v5_0.h = v0_3;
                            v5_0.i = v1_9;
                            v5_0.j = v2_1;
                            v5_0.m = v10_0;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v5_0) != v8_0) {
                                v14_7 = v12_9;
                                v15_7 = v13_10;
                                v12_6 = v7_8;
                                v13_7 = v11_9;
                                v7_1 = v4_8;
                                v11_6 = v6_8;
                                v4_1 = v0_3;
                                v6_1 = v3_10;
                                v3_1 = v1_9;
                                Object v0_6 = com.yunke.rpa.api.By.a.q("TextView").n0("我知道了");
                                v5_0.a = v15_7;
                                v5_0.b = v14_7;
                                v5_0.c = v13_7;
                                v5_0.d = v12_6;
                                v5_0.e = v11_6;
                                v5_0.f = v7_1;
                                v5_0.g = v6_1;
                                v5_0.h = v4_1;
                                v5_0.i = v3_1;
                                v5_0.j = v2_1;
                                v5_0.m = 5;
                                v0_1 = v0_6.l0(1500, v5_0);
                                if (v0_1 != v8_0) {
                                    int v9_2 = v12_6;
                                    int v10_2 = v13_7;
                                    int v12_21 = v15_7;
                                    Object v13_14 = v5_0;
                                    Object v5_1 = v11_6;
                                    int v11_16 = v14_7;
                                    Object v0_7 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                    if (v0_7 == null) {
                                        v12_1 = v9_2;
                                        v11_1 = v5_1;
                                        v5_0 = v13_14;
                                        v15_1 = v12_21;
                                        v13_1 = v10_2;
                                        v14_1 = v11_16;
                                        v5_0.a = v15_1;
                                        v5_0.b = v14_1;
                                        v5_0.c = v13_1;
                                        v5_0.d = v12_1;
                                        v5_0.e = v11_1;
                                        v5_0.f = v7_1;
                                        v5_0.g = v6_1;
                                        v5_0.h = v4_1;
                                        v5_0.i = v3_1;
                                        v5_0.j = v2_1;
                                        v5_0.m = 8;
                                        if (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.c(v5_0) != v8_0) {
                                            kotlin.Triple v1_16 = v14_1.getNickname();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "firstGroup.nickname");
                                            v5_0.a = v15_1;
                                            v5_0.b = v14_1;
                                            v5_0.c = v13_1;
                                            v5_0.d = v12_1;
                                            v5_0.e = v11_1;
                                            v5_0.f = v7_1;
                                            v5_0.g = v6_1;
                                            v5_0.h = v4_1;
                                            v5_0.i = v3_1;
                                            v5_0.j = v2_1;
                                            v5_0.m = 9;
                                            v1_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.M(v1_16, 1, v5_0);
                                            if (v1_1 != v8_0) {
                                                kotlin.Triple v1_17 = ((kotlin.Pair) v1_1);
                                                Object v0_18 = ((String) v1_17.component1());
                                                ((Number) v1_17.component2()).intValue();
                                                if (v0_18 == null) {
                                                    v5_0.a = v15_1;
                                                    v5_0.b = v14_1;
                                                    v5_0.c = v13_1;
                                                    v5_0.d = v12_1;
                                                    v5_0.e = v11_1;
                                                    v5_0.f = v7_1;
                                                    v5_0.g = v6_1;
                                                    v5_0.h = v4_1;
                                                    v5_0.i = v3_1;
                                                    v5_0.j = v2_1;
                                                    v5_0.m = 10;
                                                    v1_1 = v15_1.d("添加", v5_0);
                                                    if (v1_1 != v8_0) {
                                                        Object v0_21 = v4_1;
                                                        int v10_4 = v6_1;
                                                        int v4_18 = v2_1;
                                                        int v6_16 = v3_1;
                                                        kotlin.Triple v3_26 = v14_1;
                                                        int v2_11 = v15_1;
                                                        java.util.List v14_18 = v13_1;
                                                        Object v13_16 = v12_1;
                                                        int v12_24 = v11_1;
                                                        int v11_19 = v7_1;
                                                        kotlin.Triple v7_16 = v5_0;
                                                        kotlin.Triple v1_20 = ((String) v1_1);
                                                        if (v1_20 == null) {
                                                            v7_16.a = v2_11;
                                                            v7_16.b = v3_26;
                                                            v7_16.c = v14_18;
                                                            v7_16.d = v13_16;
                                                            v7_16.e = v12_24;
                                                            v7_16.f = v11_19;
                                                            v7_16.g = v10_4;
                                                            v7_16.h = v6_16;
                                                            v7_16.i = 0;
                                                            v7_16.j = v4_18;
                                                            v7_16.m = 11;
                                                            v1_1 = v2_11.e(v3_26, v4_18, 1, v6_16, v7_16);
                                                            if (v1_1 != v8_0) {
                                                                v15_1 = v2_11;
                                                                v2_1 = v4_18;
                                                                v5_0 = v7_16;
                                                                v7_15 = v11_19;
                                                                v11_1 = v12_24;
                                                                v12_1 = v13_16;
                                                                v13_1 = v14_18;
                                                                v14_1 = v3_26;
                                                                v3_25 = v6_16;
                                                                v6_15 = v10_4;
                                                                kotlin.Triple v1_21 = ((kotlin.Triple) v1_1);
                                                                Object v0_25 = ((java.util.List) v1_21.component1());
                                                                v4_17 = ((String) v1_21.component2());
                                                                kotlin.Triple v1_23 = ((java.util.List) v1_21.component3());
                                                                if (v0_25 != null) {
                                                                    v13_1.f().addAll(v0_25);
                                                                }
                                                                Object v0_27 = com.yunke.helper.script.Script.a.n();
                                                                int v10_7 = com.yunke.util.GsonUtils.a.d(v1_23);
                                                                int v9_10 = new StringBuilder();
                                                                Object v23 = v8_0;
                                                                v9_10.append("第二次返回标签列表");
                                                                v9_10.append(v10_7);
                                                                com.yunke.util.j.a(v0_27, v9_10.toString());
                                                                v3_25.clear();
                                                                v3_25.addAll(v1_23);
                                                                v5_0.a = v15_1;
                                                                v5_0.b = v14_1;
                                                                v5_0.c = v13_1;
                                                                v5_0.d = v12_1;
                                                                v5_0.e = v11_1;
                                                                v5_0.f = v7_15;
                                                                v5_0.g = v6_15;
                                                                v5_0.h = v4_17;
                                                                v5_0.i = v3_25;
                                                                v5_0.j = v2_1;
                                                                v5_0.m = 12;
                                                                v1_12 = v23;
                                                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.s0(v5_0) != v1_12) {
                                                                    if ((android.text.TextUtils.isEmpty(v7_15)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v7_15, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.a.m()))) {
                                                                        v3_11 = v4_17;
                                                                        v4_12 = v6_15;
                                                                        v6_12 = v7_15;
                                                                        v7_13 = v11_1;
                                                                        v11_15 = v15_1;
                                                                        v15_11 = v13_1;
                                                                        v13_13 = v14_1;
                                                                        v14_10 = v12_1;
                                                                        v5_0.a = v11_15;
                                                                        v5_0.b = v13_13;
                                                                        v5_0.c = v15_11;
                                                                        v5_0.d = v14_10;
                                                                        v5_0.e = v7_13;
                                                                        v5_0.f = v6_12;
                                                                        v5_0.g = v4_12;
                                                                        v5_0.h = v3_11;
                                                                        v5_0.i = 0;
                                                                        v5_0.j = v2_1;
                                                                        v5_0.m = 13;
                                                                        if (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.c(v5_0) != v1_12) {
                                                                            v0_3 = v3_11;
                                                                            v3_10 = v4_12;
                                                                            v4_8 = v6_12;
                                                                            v6_8 = v7_13;
                                                                            v12_9 = v13_13;
                                                                            v7_8 = v14_10;
                                                                            v13_10 = v11_15;
                                                                            v11_9 = v15_11;
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(v0_3, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.m())) {
                                                                                v8_0 = v1_12;
                                                                                v10_0 = 4;
                                                                            } else {
                                                                                return new kotlin.Triple(v7_8, v0_3, v6_8);
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        return new kotlin.Triple(v12_1, v4_17, v3_25);
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                v1_12 = v8_0;
                                                            }
                                                        } else {
                                                            Object v5_4 = com.yunke.helper.script.Script.a.n();
                                                            int v6_18 = new StringBuilder();
                                                            v6_18.append("再次添加------群成员管理失败---");
                                                            v6_18.append(v1_20);
                                                            com.yunke.util.j.c(v5_4, v6_18.toString());
                                                            v5_0 = v7_16;
                                                            v1_12 = v8_0;
                                                            v6_12 = v11_19;
                                                            v7_13 = v12_24;
                                                            v15_11 = v14_18;
                                                            v11_15 = v2_11;
                                                            v2_1 = v4_18;
                                                            v4_12 = v10_4;
                                                            v14_10 = v13_16;
                                                            v13_13 = v3_26;
                                                            v3_11 = v0_21;
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    kotlin.Triple v1_27 = com.yunke.helper.script.Script.a.n();
                                                    kotlin.Triple v3_30 = new StringBuilder();
                                                    v3_30.append("再次添加---点击群聊顶部更多失败---");
                                                    v3_30.append(v0_18);
                                                    com.yunke.util.j.c(v1_27, v3_30.toString());
                                                    v3_11 = v4_1;
                                                    v4_12 = v6_1;
                                                    v6_12 = v7_1;
                                                    v1_12 = v8_0;
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        v13_14.a = v12_21;
                                        v13_14.b = v11_16;
                                        v13_14.c = v10_2;
                                        v13_14.d = v9_2;
                                        v13_14.e = v5_1;
                                        v13_14.f = v7_1;
                                        v13_14.g = v6_1;
                                        v13_14.h = v4_1;
                                        v13_14.i = v3_1;
                                        v13_14.j = v2_1;
                                        v13_14.m = 6;
                                        if (com.yunke.rpa.uni.UiObject.C(v0_7, 0, 1, 0, v13_14, 4, 0) != v8_0) {
                                            v12_1 = v9_2;
                                            v11_1 = v5_1;
                                            v5_0 = v13_14;
                                            v15_1 = v12_21;
                                            v13_1 = v10_2;
                                            v14_1 = v11_16;
                                            v5_0.a = v15_1;
                                            v5_0.b = v14_1;
                                            v5_0.c = v13_1;
                                            v5_0.d = v12_1;
                                            v5_0.e = v11_1;
                                            v5_0.f = v7_1;
                                            v5_0.g = v6_1;
                                            v5_0.h = v4_1;
                                            v5_0.i = v3_1;
                                            v5_0.j = v2_1;
                                            v5_0.m = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v5_0) != v8_0) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了知道了");
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        v1_12 = v8_0;
                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v16 = v0_2;
                        kotlin.Triple v3_31 = v16;
                        v13_11.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.c(v16, v7_10.getId(), 1, 3, 0, 8, 0));
                        v5_0.a = v11_12;
                        v5_0.b = v6_8;
                        v5_0.c = 0;
                        v5_0.d = 0;
                        v5_0.e = 0;
                        v5_0.m = 2;
                        if (v3_31.h(v13_11, v5_0) != v1_12) {
                            v2_6 = v6_8;
                            v3_13 = v11_12;
                            return new kotlin.Triple(v3_13, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.g(), v2_6);
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v2_1 = v5_0.j;
                kotlin.Triple v3_15 = ((java.util.List) v5_0.e);
                int v4_11 = ((java.util.List) v5_0.d);
                int v6_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_0.c);
                v7_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_0.b);
                int v11_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_11 = v6_10;
                v0_2 = v11_11;
                v6_8 = v3_15;
                v11_12 = v4_11;
                break;
            case 2:
                v2_6 = ((java.util.List) v5_0.b);
                v3_13 = ((java.util.List) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                return new kotlin.Triple(v3_13, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.g(), v2_6);
            case 3:
                v2_1 = v5_0.j;
                v3_10 = ((java.util.List) v5_0.g);
                v4_8 = ((String) v5_0.f);
                v6_8 = ((java.util.List) v5_0.e);
                v7_8 = ((java.util.List) v5_0.d);
                v11_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_0.c);
                v12_9 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_0.b);
                v13_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v2_1 = v5_0.j;
                v3_1 = ((java.util.List) v5_0.i);
                v4_1 = ((String) v5_0.h);
                v6_1 = ((java.util.List) v5_0.g);
                v7_1 = ((String) v5_0.f);
                v11_6 = ((java.util.List) v5_0.e);
                v12_6 = ((java.util.List) v5_0.d);
                v13_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_0.c);
                v14_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_0.b);
                v15_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v2_1 = v5_0.j;
                v3_1 = ((java.util.List) v5_0.i);
                v4_1 = ((String) v5_0.h);
                v6_1 = ((java.util.List) v5_0.g);
                v7_1 = ((String) v5_0.f);
                v11_6 = ((java.util.List) v5_0.e);
                v12_6 = ((java.util.List) v5_0.d);
                v13_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_0.c);
                v14_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_0.b);
                v15_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v0_1 = v1_1;
                break;
            case 6:
                v2_1 = v5_0.j;
                v3_1 = ((java.util.List) v5_0.i);
                v4_1 = ((String) v5_0.h);
                v6_1 = ((java.util.List) v5_0.g);
                v7_1 = ((String) v5_0.f);
                v11_1 = ((java.util.List) v5_0.e);
                v12_1 = ((java.util.List) v5_0.d);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_0.c);
                v14_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_0.b);
                v15_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                v2_1 = v5_0.j;
                v3_1 = ((java.util.List) v5_0.i);
                v4_1 = ((String) v5_0.h);
                v6_1 = ((java.util.List) v5_0.g);
                v7_1 = ((String) v5_0.f);
                v11_1 = ((java.util.List) v5_0.e);
                v12_1 = ((java.util.List) v5_0.d);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_0.c);
                v14_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_0.b);
                v15_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v2_1 = v5_0.j;
                v3_1 = ((java.util.List) v5_0.i);
                v4_1 = ((String) v5_0.h);
                v6_1 = ((java.util.List) v5_0.g);
                v7_1 = ((String) v5_0.f);
                v11_1 = ((java.util.List) v5_0.e);
                v12_1 = ((java.util.List) v5_0.d);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_0.c);
                v14_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_0.b);
                v15_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                v2_1 = v5_0.j;
                v3_1 = ((java.util.List) v5_0.i);
                v4_1 = ((String) v5_0.h);
                v6_1 = ((java.util.List) v5_0.g);
                v7_1 = ((String) v5_0.f);
                v11_1 = ((java.util.List) v5_0.e);
                v12_1 = ((java.util.List) v5_0.d);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_0.c);
                v14_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_0.b);
                v15_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                v2_1 = v5_0.j;
                v3_1 = ((java.util.List) v5_0.i);
                v4_1 = ((String) v5_0.h);
                v6_1 = ((java.util.List) v5_0.g);
                v7_1 = ((String) v5_0.f);
                v11_1 = ((java.util.List) v5_0.e);
                v12_1 = ((java.util.List) v5_0.d);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_0.c);
                v14_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_0.b);
                v15_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v2_1 = v5_0.j;
                v3_25 = ((java.util.List) v5_0.h);
                int v4_21 = ((java.util.List) v5_0.g);
                int v6_20 = ((String) v5_0.f);
                kotlin.Triple v7_18 = ((java.util.List) v5_0.e);
                int v11_21 = ((java.util.List) v5_0.d);
                int v12_26 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_0.c);
                Object v13_18 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_0.b);
                java.util.List v14_21 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15_1 = v14_21;
                v14_1 = v13_18;
                v13_1 = v12_26;
                v12_1 = v11_21;
                v11_1 = v7_18;
                v7_15 = v6_20;
                v6_15 = v4_21;
                break;
            case 12:
                v2_1 = v5_0.j;
                v3_25 = ((java.util.List) v5_0.i);
                v4_17 = ((String) v5_0.h);
                v6_15 = ((java.util.List) v5_0.g);
                v7_15 = ((String) v5_0.f);
                v11_1 = ((java.util.List) v5_0.e);
                v12_1 = ((java.util.List) v5_0.d);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_0.c);
                v14_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_0.b);
                v15_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_12 = v8_0;
                break;
            case 13:
                v2_1 = v5_0.j;
                v3_11 = ((String) v5_0.h);
                v4_12 = ((java.util.List) v5_0.g);
                v6_12 = ((String) v5_0.f);
                v7_13 = ((java.util.List) v5_0.e);
                v14_10 = ((java.util.List) v5_0.d);
                v15_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v5_0.c);
                v13_13 = ((com.yunke.common.net.entity.GroupSettingEntity) v5_0.b);
                v11_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v5_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_12 = v8_0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_12;
    }

    public final Object i(com.yunke.common.net.entity.GroupSettingEntity p17, kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$e)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$e(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$e) p18);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$e) p18).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$e) p18).f = (v2_2 - -2147483648);
            }
        }
        Integer v4_2;
        String v11_1;
        String v13_3;
        Integer v10_2;
        Integer v4_9;
        String v1_2;
        Integer v4_5;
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

    public final Object j(com.yunke.common.net.entity.TaskEntity p24, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p25, kotlin.coroutines.Continuation p26)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v2_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v1_1;
        if (!(p26 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$f)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$f(this, p26);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$f) p26);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$f) p26).j;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$f) p26).j = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        String v11_3;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v9_3;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v1_2;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v4_10;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v10_14;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v7_8;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v14_4;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v14_5;
        String v11_8;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v9_8;
        String v11_10;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v9_10;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v4_0;
        String v13_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v16_3;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v7_0;
        String v13_3;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v9_0;
        Object v0_2;
        String v13_4;
        String v11_1;
        int v12_2;
        Object v0_5 = v1_1.h;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v4_4 = p24.getGroups();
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
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v10_8 = ((com.yunke.common.net.entity.GroupSettingEntity) v4_0.removeFirst());
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.b.clear();
                    String v11_6 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a;
                    v12_2 = v11_6.I(v10_8.getOperateType());
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v14_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    StringBuilder v15_1 = new StringBuilder();
                    v15_1.append("准备执行{");
                    v15_1.append(v12_2);
                    v15_1.append("}，请勿操作屏幕");
                    v14_1.f(v15_1.toString());
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v7_5 = com.yunke.helper.script.Script.a.n();
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v14_3 = com.yunke.util.GsonUtils.a.d(v10_8);
                    StringBuilder v15_3 = new StringBuilder();
                    v15_3.append("---firstGroup--");
                    v15_3.append(v14_3);
                    com.yunke.util.j.c(v7_5, v15_3.toString());
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v7_6 = v10_8.getNickname();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "firstGroup.nickname");
                    v9_3.a = v13_3;
                    v9_3.b = v0_2;
                    v9_3.c = v1_2;
                    v9_3.d = v4_0;
                    v9_3.e = v10_8;
                    v9_3.f = v12_2;
                    v9_3.j = 1;
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v7_7 = v11_6.m0(v7_6, v9_3);
                    if (v7_7 != v3_0) {
                        v7_0 = v0_2;
                        v0_5 = v7_7;
                        v11_1 = v1_2;
                        v1_1 = v9_3;
                        v9_0 = v10_8;
                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v16_0 = v13_3;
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
                                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v16_1 = v13_1;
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
                                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v16_2 = v14_4;
                                        Object v0_17 = ((String) v0_5);
                                        if (v0_17 == null) {
                                            v14_5 = v16_2;
                                            v10_14.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.c(v16_2, v4_10.getId(), 1, 0, 0, 12, 0));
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
                                                    v0_5 = v14_5.i(v4_10, v1_1);
                                                    if (v0_5 != v3_0) {
                                                        v9_10 = v11_8;
                                                        v11_10 = v13_4;
                                                        v16_3 = v14_5;
                                                        Object v0_27 = ((java.util.List) v0_5);
                                                        if ((v0_27 != null) && (!v0_27.isEmpty())) {
                                                            v10_14.f().addAll(v0_27);
                                                        } else {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---踢人出群失败---");
                                                            v10_14.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.c(v16_3, v4_10.getId(), 1, 0, 3, 4, 0));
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
                                                        if (v11_3.h(v10_14, v1_1) != v3_0) {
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
                                                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v7_13 = ((String) v0_33.component2());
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
                                            com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v7_15 = com.yunke.helper.script.Script.a.n();
                                            String v8_15 = new StringBuilder();
                                            v8_15.append("---群成员管理失败---");
                                            v8_15.append(v0_17);
                                            com.yunke.util.j.c(v7_15, v8_15.toString());
                                            v14_5 = v16_2;
                                            v10_14.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.c(v16_2, v4_10.getId(), 3, 0, 0, 12, 0));
                                            v1_1.a = v14_5;
                                            v1_1.b = v13_4;
                                            v1_1.c = v10_14;
                                            v1_1.d = v11_8;
                                            v1_1.e = 0;
                                            v1_1.f = 0;
                                            v1_1.j = 6;
                                            if (v14_5.h(v10_14, v1_1) != v3_0) {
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
                                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v10_17 = new StringBuilder();
                                    v10_17.append("---点击群聊顶部更多失败---");
                                    v10_17.append(v8_5);
                                    com.yunke.util.j.c(v0_48, v10_17.toString());
                                    v14_5 = v16_1;
                                    v11_1.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.c(v16_1, v9_0.getId(), 3, 0, 0, 12, 0));
                                    v1_1.a = v14_5;
                                    v1_1.b = v7_0;
                                    v1_1.c = v11_1;
                                    v1_1.d = v4_0;
                                    v1_1.e = 0;
                                    v1_1.f = 0;
                                    v1_1.j = 4;
                                    if (v14_5.h(v11_1, v1_1) != v3_0) {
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
                            com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v10_19 = new StringBuilder();
                            v10_19.append("---当前群聊搜索失败---");
                            v10_19.append(v0_9);
                            com.yunke.util.j.c(v8_20, v10_19.toString());
                            v13_3 = v16_0;
                            v11_1.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.c(v16_0, v9_0.getId(), 2, 0, 0, 12, 0));
                            v1_1.a = v13_3;
                            v1_1.b = v7_0;
                            v1_1.c = v11_1;
                            v1_1.d = v4_0;
                            v1_1.e = 0;
                            v1_1.f = 0;
                            v1_1.j = 2;
                            if (v13_3.h(v11_1, v1_1) != v3_0) {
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
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v4_3 = ((String) v1_1.f);
                v9_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v10_5 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v11_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                int v12_4 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v13_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v7_0 = v12_4;
                v12_2 = v4_3;
                v4_0 = v10_5;
                break;
            case 2:
            case 6:
                v4_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v9_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v10_3 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v11_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v9_3 = v1_1;
                v1_2 = v9_2;
                v0_2 = v10_3;
                break;
            case 3:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v4_20 = ((String) v1_1.f);
                v9_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v10_1 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v11_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                int v12_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v13_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v7_0 = v12_1;
                v12_2 = v4_20;
                v4_0 = v10_1;
                break;
            case 4:
                v4_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v9_17 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v10_25 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                String v11_16 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v9_3 = v1_1;
                v1_2 = v9_17;
                v0_2 = v10_25;
                v13_3 = v11_16;
                break;
            case 5:
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v4_16 = v1_1.g;
                v9_8 = ((String) v1_1.f);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v10_23 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v11_8 = ((kotlin.collections.ArrayDeque) v1_1.d);
                int v12_14 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v13_4 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v7_8 = v4_16;
                v4_10 = v10_23;
                v10_14 = v12_14;
                break;
            case 7:
                v4_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v9_14 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v10_21 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                String v11_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v1_1.a);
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
                int v12_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v16_3 = v12_9;
                break;
            case 9:
                v4_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v9_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript v10_13 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v11_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v1_1.a);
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

    public final Object k(com.yunke.common.net.entity.TaskEntity p9, com.yunke.repository.db.table.AppInstanceModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$g v0_2;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$g)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$g(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$g) p11);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$g) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript$g) p11).e = (v1_2 - -2147483648);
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
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript.b.clear();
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
                    if (v10_1.j(p9, v4_5, v0_2) == v1_1) {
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
                v10_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementTwoScript) v0_2.a);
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
