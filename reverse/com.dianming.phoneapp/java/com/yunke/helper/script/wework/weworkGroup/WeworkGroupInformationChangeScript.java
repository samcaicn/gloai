package com.yunke.helper.script.wework.weworkGroup;
public final class WeworkGroupInformationChangeScript {
    public static final com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript a;
    public static final int b;

    static WeworkGroupInformationChangeScript()
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript();
        return;
    }

    private WeworkGroupInformationChangeScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript p0, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f(p1, p2);
    }

    private final com.yunke.common.net.request.GroupOperateLogsBody d(int p2, int p3, int p4, int p5, int p6, int p7, int p8)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v0_1 = new com.yunke.common.net.request.GroupOperateLogsBody();
        v0_1.setOperateObjectType(p3);
        v0_1.setObjectId(Integer.valueOf(p2));
        v0_1.setCreateGroupStatus(p4);
        v0_1.setUpdateAnnouncementStatus(p5);
        v0_1.setTransferOwnerStatus(p6);
        v0_1.setUpdateGroupNameStatus(p7);
        v0_1.setForbidRenameStatus(p8);
        String v2_2 = com.yunke.helper.script.Script.a.n();
        String v3_2 = com.yunke.util.GsonUtils.a.d(v0_1);
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append("---getGroupErrorBody--");
        v4_2.append(v3_2);
        com.yunke.util.j.c(v2_2, v4_2.toString());
        return v0_1;
    }

    static synthetic com.yunke.common.net.request.GroupOperateLogsBody e(com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript p7, int p8, int p9, int p10, int p11, int p12, int p13, int p14, int p15, Object p16)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v0_1;
        if ((p15 & 2) == 0) {
            v0_1 = p9;
        } else {
            v0_1 = 1;
        }
        int v1_1;
        if ((p15 & 4) == 0) {
            v1_1 = p10;
        } else {
            v1_1 = 0;
        }
        int v3_0;
        if ((p15 & 8) == 0) {
            v3_0 = p11;
        } else {
            v3_0 = 0;
        }
        int v4_1;
        if ((p15 & 16) == 0) {
            v4_1 = p12;
        } else {
            v4_1 = 0;
        }
        int v5_1;
        if ((p15 & 32) == 0) {
            v5_1 = p13;
        } else {
            v5_1 = 0;
        }
        if ((p15 & 64) == 0) {
            p16 = p14;
        } else {
            p16 = 0;
        }
        return p7.d(p8, v0_1, v1_1, v3_0, v4_1, v5_1, p16);
    }

    private final Object f(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$c v0_2;
        if (!(p6 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$c)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$c(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$c) p6);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$c) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$c) p6).d = (v1_2 - -2147483648);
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

    public static synthetic Object l(com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.k(p1, p2, p3);
    }

    public final Object b(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$a)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$a(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$a) p11);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$a) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$a) p11).e = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v2_2;
        kotlin.Unit v2_1;
        Object v11_2;
        Object v6_0;
        Object v11_1 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v2_0 = v0_3.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v11_2 = 0;
            v2_1 = 2;
            if (v11_2 >= v2_1) {
                return kotlin.Unit.INSTANCE;
            } else {
                Object v6_4 = com.yunke.rpa.api.By.a.q("TextView").n0("查看全部群成员").w0(1);
                v0_3.a = v2_1;
                v0_3.b = v11_2;
                v0_3.e = 1;
                Object v6_5 = v6_4.l0(2000, v0_3);
                if (v6_5 != v1_1) {
                    v2_2 = v11_2;
                    v11_1 = v6_5;
                    v6_0 = v2_1;
                    if (v11_1 != null) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---成功找到--查看全部群成员");
                        return kotlin.Unit.INSTANCE;
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---backToGroupInfo---back");
                        com.yunke.rpa.api.By.a.g(0, 1);
                        v0_3.a = v6_0;
                        v0_3.b = v2_2;
                        v0_3.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v0_3) == v1_1) {
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = v0_3.b;
                v6_0 = v0_3.a;
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_2 = v0_3.b;
                    v6_0 = v0_3.a;
                    kotlin.ResultKt.throwOnFailure(v11_1);
                    v11_2 = (v2_2 + 1);
                    v2_1 = v6_0;
                }
            }
        }
        return v1_1;
    }

    public final Object c(String p13, kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$b)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$b(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$b) p14);
            com.yunke.rpa.uni.UiObject v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$b) p14).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$b) p14).d = (v1_3 - -2147483648);
            }
        }
        StringBuilder v14_7;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$b v5 = v0_3;
        StringBuilder v14_1 = v5.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v5.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            v5.a = p13;
            v5.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_1) {
                StringBuilder v14_6 = com.yunke.rpa.api.By.a.q("TextView").n0(p13).w0(1);
                v5.a = p13;
                v5.d = 2;
                v14_1 = v14_6.l0(2000, v5);
                if (v14_1 != v0_1) {
                    com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.rpa.uni.UiObject) v14_1);
                    if (v1_5 == null) {
                        v14_7 = 0;
                        if (v14_7 != null) {
                            v5.a = 0;
                            v5.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v5) == v0_1) {
                                return v0_1;
                            }
                        } else {
                            StringBuilder v14_10 = new StringBuilder();
                            v14_10.append("找不到");
                            v14_10.append(p13);
                            v14_10.append("按钮");
                            return v14_10.toString();
                        }
                    } else {
                        v5.a = p13;
                        v5.d = 3;
                        if (com.yunke.rpa.uni.UiObject.C(v1_5, 0, 1, 0, v5, 4, 0) != v0_1) {
                            v14_7 = kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p13 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v1_1 == 2) {
                    p13 = ((String) v5.a);
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v1_1 == 3) {
                        p13 = ((String) v5.a);
                        kotlin.ResultKt.throwOnFailure(v14_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v14_1);
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object g(com.yunke.common.net.entity.TaskEntity p33, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p34, kotlin.coroutines.Continuation p35)
    {
        String v2_0;
        String v1_1;
        if (!(p35 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$d)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$d(this, p35);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$d) p35);
            String v2_22 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$d) p35).o;
            if ((v2_22 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$d) p35).o = (v2_22 - -2147483648);
                v2_0 = this;
            }
        }
        Object v0_6;
        String v7_22;
        Object v0_81;
        String v7_25;
        Object v0_83;
        Object v5_18;
        int v27_1;
        Object v0_13;
        Object v0_86;
        com.yunke.common.net.request.GroupOperateLogsBody v15_0;
        String v2_1;
        com.yunke.common.net.request.GroupOperateLogsBody v15_1;
        int v28_1;
        Object v0_16;
        int v11_5;
        int v13_0;
        String v2_5;
        Object v0_91;
        boolean v8_2;
        int v13_2;
        Object v0_21;
        String v2_7;
        int v3_2;
        boolean v8_6;
        com.yunke.common.net.request.GroupOperateLogsBody v15_9;
        Object v0_27;
        com.yunke.common.net.request.GroupOperateLogsBody v15_12;
        Object v0_28;
        int v13_12;
        String v2_16;
        Object v9_1;
        String v2_17;
        Object v9_2;
        String v2_18;
        Object v9_3;
        int v13_15;
        com.yunke.common.net.request.GroupOperateLogsBody v15_18;
        Object v9_4;
        String v2_21;
        Object v0_107;
        int v12_0;
        int v12_1;
        int v13_21;
        Object v0_39;
        Object v0_112;
        int v6_2;
        int v6_3;
        int v13_24;
        long v17_0;
        int v6_4;
        int v19_0;
        int v6_5;
        int v6_6;
        int v4_0;
        Object v9_16;
        Object v0_118;
        int v12_10;
        int v6_9;
        long v17_6;
        Object v9_19;
        int v4_1;
        int v6_11;
        int v4_2;
        String v20_0;
        int v4_3;
        int v6_13;
        String v20_1;
        String v1_2;
        int v4_6;
        Object v9_25;
        int v21_1;
        String v1_5;
        int v4_8;
        String v1_6;
        String v14_0;
        Object v9_29;
        String v7_1;
        String v7_2;
        String v14_2;
        String v7_3;
        int v12_24;
        String v7_4;
        String v10_1;
        Object v0_64;
        int v12_29;
        Object v0_67;
        String v14_10;
        Object v5_3;
        int v18_0;
        Object v5_4;
        Object v0_71;
        String v14_13;
        String v7_14;
        int v12_35;
        Object v0_74;
        Object v0_75;
        boolean v25_1;
        Object v0_3;
        String v14_19;
        String v7_19;
        Object v0_54 = v1_1.m;
        int v3_8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v5_17 = "群管理";
        boolean v8_1 = "群公告";
        String v10_0 = "---进去群管理失败---";
        int v11_13 = "firstGroup.nickname";
        switch (v1_1.o) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_54);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---searchGroupsAndGroupSetting---");
                int v4_14 = p33.getGroups();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_14, "taskEntity.groups");
                v4_3 = new kotlin.collections.ArrayDeque(v4_14);
                v6_6 = v1_1;
                v9_4 = v2_0;
                v0_39 = p33;
                v1_2 = p34;
                if (v4_3.isEmpty()) {
                    v11_5 = v3_8;
                    Object v0_96 = v0_39.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_96, "taskEntity.taskKey");
                    v6_6.a = 0;
                    v6_6.b = 0;
                    v6_6.c = 0;
                    v6_6.d = 0;
                    v6_6.o = 22;
                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.f0(v0_96, v6_6) != v11_5) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                    }
                } else {
                    v7_25 = ((com.yunke.common.net.entity.GroupSettingEntity) v4_3.removeFirst());
                    int v12_40 = com.yunke.helper.script.Script.a.n();
                    int v13_28 = com.yunke.util.GsonUtils.a.d(v7_25);
                    String v14_24 = new StringBuilder();
                    v14_24.append("---firstGroup--");
                    v14_24.append(v13_28);
                    com.yunke.util.j.c(v12_40, v14_24.toString());
                    int v12_41 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a;
                    int v13_31 = v12_41.I(v7_25.getOperateType());
                    String v14_26 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    com.yunke.common.net.request.GroupOperateLogsBody v15_24 = new StringBuilder();
                    v15_24.append("准备执行{");
                    v15_24.append(v13_31);
                    v15_24.append("}，请勿操作屏幕");
                    v14_26.f(v15_24.toString());
                    String v2_28 = v7_25.getNickname();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_28, v11_13);
                    v6_6.a = v9_4;
                    v6_6.b = v0_39;
                    v6_6.c = v1_2;
                    v6_6.d = v4_3;
                    v6_6.e = v7_25;
                    v6_6.o = 1;
                    String v2_29 = v12_41.m0(v2_28, v6_6);
                    if (v2_29 != v3_8) {
                        v2_21 = v0_39;
                        v0_91 = v2_29;
                        v6_13 = v1_2;
                        v1_1 = v6_6;
                        long v17_23 = v9_4;
                        Object v0_101 = ((String) v0_91);
                        if (v0_101 == null) {
                            v9_29 = v17_23;
                            int v12_42 = v7_25.getNickname();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_42, v11_13);
                            v1_1.a = v9_29;
                            v1_1.b = v2_21;
                            v1_1.c = v6_13;
                            v1_1.d = v4_3;
                            v1_1.e = v7_25;
                            v1_1.o = 3;
                            v0_86 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.K(v12_42, 1, v1_1);
                            if (v0_86 != v3_8) {
                                long v17_24 = v9_29;
                                Object v0_105 = ((String) v0_86);
                                if (v0_105 == null) {
                                    Object v9_33 = v17_24;
                                    v0_107 = new kotlin.jvm.internal.Ref$IntRef();
                                    if (v7_25.getOperateType() == 2) {
                                        int v12_44 = v7_25.getNickname();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_44, v11_13);
                                        if (v12_44.length() > 0) {
                                            int v12_46 = v7_25.getNewNickname();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_46, "firstGroup.newNickname");
                                            if (v12_46.length() > 0) {
                                                int v12_48 = v7_25.getNickname();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_48, v11_13);
                                                String v14_27 = v7_25.getNewNickname();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_27, "firstGroup.newNickname");
                                                v1_1.a = v9_33;
                                                v1_1.b = v2_21;
                                                v1_1.c = v6_13;
                                                v1_1.d = v4_3;
                                                v1_1.e = v7_25;
                                                v1_1.f = v0_107;
                                                v1_1.i = 0;
                                                v1_1.j = 0;
                                                v1_1.k = 0;
                                                v1_1.o = 5;
                                                int v12_49 = v9_33.i(v12_48, v14_27, v1_1);
                                                if (v12_49 != v3_8) {
                                                    v14_19 = v6_13;
                                                    v15_12 = v9_33;
                                                    v6_11 = 0;
                                                    v9_25 = v0_107;
                                                    v13_24 = v2_21;
                                                    v0_83 = v12_49;
                                                    v2_18 = v1_1;
                                                    v12_35 = v7_25;
                                                    v1_6 = 0;
                                                    v7_22 = v4_3;
                                                    v4_8 = 0;
                                                    v0_112 = ((String) v0_83);
                                                    if (v0_112 == null) {
                                                        v19_0 = v5_17;
                                                        v17_6 = v10_0;
                                                        v18_0 = v11_13;
                                                        String v2_30 = v1_6;
                                                        v1_1 = v2_18;
                                                        Object v0_113;
                                                        if (v0_112 != null) {
                                                            v0_113 = 2;
                                                        } else {
                                                            v0_113 = 1;
                                                        }
                                                        Object v5_25 = com.yunke.rpa.api.By.a.R0(v8_1).w0(1);
                                                        v1_1.a = v15_12;
                                                        v1_1.b = v13_24;
                                                        v1_1.c = v14_19;
                                                        v1_1.d = v7_22;
                                                        v1_1.e = v12_35;
                                                        v1_1.f = v9_25;
                                                        v1_1.g = 0;
                                                        v1_1.i = v0_113;
                                                        v1_1.j = v6_11;
                                                        v1_1.k = v4_8;
                                                        v1_1.l = v2_30;
                                                        v1_1.o = 7;
                                                        if (v5_25.l0(5000, v1_1) != v3_8) {
                                                            v6_9 = v0_113;
                                                            v0_75 = v2_30;
                                                            v2_17 = v4_8;
                                                            v4_6 = v6_11;
                                                            v12_29 = v7_22;
                                                            v7_14 = v9_25;
                                                            v9_19 = v12_35;
                                                            v14_13 = v13_24;
                                                            v13_15 = v14_19;
                                                            if (v9_19.getForbidRename() < 0) {
                                                                v20_1 = v8_1;
                                                                v2_5 = v0_75;
                                                                v0_107 = v7_14;
                                                                v7_3 = v6_9;
                                                                v6_4 = v4_6;
                                                                v4_1 = v2_17;
                                                                if (v9_19.getOperateType() == 1) {
                                                                    Object v5_38 = v9_19.getAnnouncement();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_38, "firstGroup.announcement");
                                                                    if (v5_38.length() > 0) {
                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将修改群公告，请勿操作屏幕");
                                                                        v1_1.a = v15_12;
                                                                        v1_1.b = v14_13;
                                                                        v1_1.c = v13_15;
                                                                        v1_1.d = v12_29;
                                                                        v1_1.e = v9_19;
                                                                        v1_1.f = v0_107;
                                                                        v1_1.i = v7_3;
                                                                        v1_1.j = v6_4;
                                                                        v1_1.k = v4_1;
                                                                        v1_1.l = v2_5;
                                                                        v1_1.o = 13;
                                                                        if (kotlinx.coroutines.DelayKt.delay(800, v1_1) != v3_8) {
                                                                            v9_2 = v0_107;
                                                                            v0_64 = v15_12;
                                                                            v15_1 = v14_13;
                                                                            v14_0 = v13_15;
                                                                            v13_0 = v12_29;
                                                                            v12_0 = v9_19;
                                                                            v1_1.a = v0_64;
                                                                            v1_1.b = v15_1;
                                                                            v1_1.c = v14_0;
                                                                            v1_1.d = v13_0;
                                                                            v1_1.e = v12_0;
                                                                            v1_1.f = v9_2;
                                                                            v1_1.i = v7_3;
                                                                            v1_1.j = v6_4;
                                                                            v1_1.k = v4_1;
                                                                            v1_1.l = v2_5;
                                                                            v1_1.o = 14;
                                                                            v8_1 = v20_1;
                                                                            Object v5_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.U(v8_1, v1_1);
                                                                            if (v5_1 != v3_8) {
                                                                                v20_0 = v0_64;
                                                                                v0_3 = v5_1;
                                                                                Object v0_4 = ((String) v0_3);
                                                                                if (v0_4 == null) {
                                                                                    v10_0 = v17_6;
                                                                                    Object v5_2 = v20_0;
                                                                                    Object v0_5 = v12_0.getAnnouncement();
                                                                                    v1_1.a = v5_2;
                                                                                    v1_1.b = v15_1;
                                                                                    v1_1.c = v14_0;
                                                                                    v1_1.d = v13_0;
                                                                                    v1_1.e = v12_0;
                                                                                    v1_1.f = v9_2;
                                                                                    v1_1.i = v7_3;
                                                                                    v1_1.j = v4_1;
                                                                                    v1_1.k = v2_5;
                                                                                    v1_1.o = 15;
                                                                                    v0_6 = v5_2.j(v0_5, v1_1);
                                                                                    if (v0_6 != v3_8) {
                                                                                        v15_0 = v5_2;
                                                                                        v5_3 = v15_1;
                                                                                        v6_2 = v7_3;
                                                                                        v7_1 = ((String) v0_6);
                                                                                        if (v7_1 == null) {
                                                                                            v20_1 = v8_1;
                                                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群公告设置成功");
                                                                                            Object v0_11 = com.yunke.rpa.api.By.a.R0("查看全部群成员").w0(1);
                                                                                            v1_1.a = v15_0;
                                                                                            v1_1.b = v5_3;
                                                                                            v1_1.c = v14_0;
                                                                                            v1_1.d = v13_0;
                                                                                            v1_1.e = v12_0;
                                                                                            v1_1.f = v9_2;
                                                                                            v1_1.g = v7_1;
                                                                                            v1_1.i = v6_2;
                                                                                            v1_1.j = v4_1;
                                                                                            v1_1.k = v2_5;
                                                                                            v1_1.o = 17;
                                                                                            v8_6 = v12_0;
                                                                                            if (v0_11.l0(5000, v1_1) != v3_8) {
                                                                                                v0_13 = v15_0;
                                                                                                v15_1 = v5_3;
                                                                                                Object v5_5;
                                                                                                if (v7_1 != null) {
                                                                                                    v5_5 = 2;
                                                                                                } else {
                                                                                                    v5_5 = 1;
                                                                                                }
                                                                                                v7_3 = v6_2;
                                                                                                v6_4 = v5_5;
                                                                                                if (v8_6.getOperateType() == 3) {
                                                                                                    Object v5_10 = v8_6.getMembers();
                                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_10, "firstGroup.members");
                                                                                                    if (!v5_10.isEmpty()) {
                                                                                                        v1_1.a = v0_13;
                                                                                                        v1_1.b = v15_1;
                                                                                                        v1_1.c = v14_0;
                                                                                                        v1_1.d = v13_0;
                                                                                                        v1_1.e = v8_6;
                                                                                                        v1_1.f = v9_2;
                                                                                                        v1_1.g = 0;
                                                                                                        v1_1.i = v7_3;
                                                                                                        v1_1.j = v6_4;
                                                                                                        v1_1.k = v4_1;
                                                                                                        v1_1.l = v2_5;
                                                                                                        v1_1.o = 18;
                                                                                                        v12_1 = v19_0;
                                                                                                        Object v5_13 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.U(v12_1, v1_1);
                                                                                                        if (v5_13 != v3_8) {
                                                                                                            v21_1 = v0_13;
                                                                                                            v0_21 = v5_13;
                                                                                                            Object v0_22 = ((String) v0_21);
                                                                                                            if (v0_22 == null) {
                                                                                                                v5_4 = v21_1;
                                                                                                                Object v0_24 = v8_6.getMembers();
                                                                                                                if ((v0_24 != null) && (!v0_24.isEmpty())) {
                                                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_24, "members");
                                                                                                                    if (v0_24.isEmpty()) {
                                                                                                                        v11_5 = v3_8;
                                                                                                                        v17_0 = v10_0;
                                                                                                                    } else {
                                                                                                                        Object v0_26 = ((com.yunke.common.net.entity.GroupFriendsEntity) kotlin.collections.CollectionsKt.first(v0_24));
                                                                                                                        int v11_8 = v0_26.getNickname();
                                                                                                                        v17_0 = v10_0;
                                                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_8, "adminInfo.nickname");
                                                                                                                        if (v11_8.length() <= 0) {
                                                                                                                            v11_5 = v3_8;
                                                                                                                        } else {
                                                                                                                            int v11_10 = v0_26.getNickname();
                                                                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_10, "adminInfo.nickname");
                                                                                                                            v1_1.a = v5_4;
                                                                                                                            v1_1.b = v15_1;
                                                                                                                            v1_1.c = v14_0;
                                                                                                                            v1_1.d = v13_0;
                                                                                                                            v1_1.e = v8_6;
                                                                                                                            v1_1.f = v9_2;
                                                                                                                            v1_1.g = v0_26;
                                                                                                                            v1_1.i = v7_3;
                                                                                                                            v1_1.j = v6_4;
                                                                                                                            v1_1.k = v4_1;
                                                                                                                            v1_1.l = v2_5;
                                                                                                                            v1_1.o = 19;
                                                                                                                            String v10_4 = v5_4.h(v11_10, v1_1);
                                                                                                                            if (v10_4 != v3_8) {
                                                                                                                                v9_1 = v0_26;
                                                                                                                                v0_16 = v10_4;
                                                                                                                                v10_1 = v8_6;
                                                                                                                                v8_2 = v9_2;
                                                                                                                                v4_0 = v2_5;
                                                                                                                                v2_1 = v7_3;
                                                                                                                                v7_2 = v6_4;
                                                                                                                                v6_3 = v4_1;
                                                                                                                                v0_27 = ((String) v0_16);
                                                                                                                                if (v0_27 == null) {
                                                                                                                                    v11_5 = v3_8;
                                                                                                                                    v19_0 = v12_1;
                                                                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("转让群主成功");
                                                                                                                                    v3_2 = v4_0;
                                                                                                                                    v4_2 = v6_3;
                                                                                                                                    v6_5 = v7_2;
                                                                                                                                    v7_4 = v2_1;
                                                                                                                                    v2_7 = v9_1;
                                                                                                                                    v9_2 = v8_2;
                                                                                                                                    v8_6 = v10_1;
                                                                                                                                    Object v0_29;
                                                                                                                                    if (v0_27 != null) {
                                                                                                                                        v0_29 = 2;
                                                                                                                                    } else {
                                                                                                                                        v0_29 = 1;
                                                                                                                                    }
                                                                                                                                    v9_2.element = v0_29;
                                                                                                                                    Object v0_30 = v14_0.f();
                                                                                                                                    String v10_6 = new com.yunke.common.net.request.GroupOperateLogsBody();
                                                                                                                                    v10_6.setOperateObjectType(2);
                                                                                                                                    v10_6.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(v2_7.getId()));
                                                                                                                                    v10_6.setSetOwnerStatus(v9_2.element);
                                                                                                                                    v0_30.add(v10_6);
                                                                                                                                    v28_1 = v4_2;
                                                                                                                                    v21_1 = v5_4;
                                                                                                                                    v25_1 = v6_5;
                                                                                                                                    v27_1 = v7_4;
                                                                                                                                    v4_3 = v13_0;
                                                                                                                                    v13_2 = v3_2;
                                                                                                                                    Object v5_16;
                                                                                                                                    if (v13_2 != 0) {
                                                                                                                                        v5_16 = v21_1;
                                                                                                                                    } else {
                                                                                                                                        v5_16 = v21_1;
                                                                                                                                        v14_0.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.e(v21_1, v8_6.getId(), 1, 0, v25_1, v9_2.element, v27_1, v28_1, 4, 0));
                                                                                                                                    }
                                                                                                                                    v1_1.a = v5_16;
                                                                                                                                    v1_1.b = v15_1;
                                                                                                                                    v1_1.c = v14_0;
                                                                                                                                    v1_1.d = v4_3;
                                                                                                                                    v1_1.e = 0;
                                                                                                                                    v1_1.f = 0;
                                                                                                                                    v1_1.g = 0;
                                                                                                                                    v1_1.h = 0;
                                                                                                                                    v1_1.o = 21;
                                                                                                                                    if (v5_16.f(v14_0, v1_1) != v11_5) {
                                                                                                                                        v6_6 = v1_1;
                                                                                                                                        v9_4 = v5_16;
                                                                                                                                        v1_2 = v14_0;
                                                                                                                                        v0_39 = v15_1;
                                                                                                                                        v3_8 = v11_5;
                                                                                                                                        v10_0 = v17_0;
                                                                                                                                        v11_13 = v18_0;
                                                                                                                                        v5_17 = v19_0;
                                                                                                                                        v8_1 = v20_1;
                                                                                                                                    } else {
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    int v11_12 = com.yunke.helper.script.Script.a.n();
                                                                                                                                    v19_0 = v12_1;
                                                                                                                                    int v12_9 = new StringBuilder();
                                                                                                                                    int v21_2 = v3_8;
                                                                                                                                    v12_9.append("---群主转移设置失败---");
                                                                                                                                    v12_9.append(v0_27);
                                                                                                                                    com.yunke.util.j.c(v11_12, v12_9.toString());
                                                                                                                                    v1_1.a = v5_4;
                                                                                                                                    v1_1.b = v15_1;
                                                                                                                                    v1_1.c = v14_0;
                                                                                                                                    v1_1.d = v13_0;
                                                                                                                                    v1_1.e = v10_1;
                                                                                                                                    v1_1.f = v8_2;
                                                                                                                                    v1_1.g = v9_1;
                                                                                                                                    v1_1.h = v0_27;
                                                                                                                                    v1_1.i = v2_1;
                                                                                                                                    v1_1.j = v7_2;
                                                                                                                                    v1_1.k = v6_3;
                                                                                                                                    v1_1.l = v4_0;
                                                                                                                                    v1_1.o = 20;
                                                                                                                                    v11_5 = v21_2;
                                                                                                                                    if (v5_4.b(v1_1) != v11_5) {
                                                                                                                                        v12_10 = v2_1;
                                                                                                                                        v2_7 = v9_1;
                                                                                                                                        v9_3 = v0_27;
                                                                                                                                        v0_28 = v14_0;
                                                                                                                                        v14_2 = v8_2;
                                                                                                                                        v14_0 = v0_28;
                                                                                                                                        v0_27 = v9_3;
                                                                                                                                        v9_2 = v14_2;
                                                                                                                                        v3_2 = v4_0;
                                                                                                                                        v4_2 = v6_3;
                                                                                                                                        v6_5 = v7_2;
                                                                                                                                        v7_4 = v12_10;
                                                                                                                                    } else {
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                v11_5 = v3_8;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                v19_0 = v12_1;
                                                                                                                v28_1 = v4_1;
                                                                                                                v21_1 = v5_4;
                                                                                                                v25_1 = v6_4;
                                                                                                                v27_1 = v7_3;
                                                                                                                v4_3 = v13_0;
                                                                                                                v13_2 = v2_5;
                                                                                                            } else {
                                                                                                                String v2_12 = com.yunke.helper.script.Script.a.n();
                                                                                                                Object v5_15 = new StringBuilder();
                                                                                                                v5_15.append(v10_0);
                                                                                                                v5_15.append(v0_22);
                                                                                                                com.yunke.util.j.c(v2_12, v5_15.toString());
                                                                                                                boolean vtmp69 = v14_0.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.e(v21_1, v8_6.getId(), 0, 0, 0, 3, 0, 0, 110, 0));
                                                                                                                v11_5 = v3_8;
                                                                                                                v28_1 = v4_1;
                                                                                                                v25_1 = v6_4;
                                                                                                                v27_1 = v7_3;
                                                                                                                v17_0 = v10_0;
                                                                                                                v19_0 = v12_1;
                                                                                                                v4_3 = v13_0;
                                                                                                                v13_2 = 1;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                v11_5 = v3_8;
                                                                                                v17_0 = v10_0;
                                                                                                v21_1 = v0_13;
                                                                                                v28_1 = v4_1;
                                                                                            }
                                                                                        } else {
                                                                                            Object v0_15 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                                            int v11_3 = new StringBuilder();
                                                                                            v20_1 = v8_1;
                                                                                            v11_3.append("---群公告设置失败---");
                                                                                            v11_3.append(v7_1);
                                                                                            v0_15.f(v11_3.toString());
                                                                                            v1_1.a = v15_0;
                                                                                            v1_1.b = v5_3;
                                                                                            v1_1.c = v14_0;
                                                                                            v1_1.d = v13_0;
                                                                                            v1_1.e = v12_0;
                                                                                            v1_1.f = v9_2;
                                                                                            v1_1.g = v7_1;
                                                                                            v1_1.i = v6_2;
                                                                                            v1_1.j = v4_1;
                                                                                            v1_1.k = v2_5;
                                                                                            v1_1.o = 16;
                                                                                            if (v15_0.b(v1_1) != v3_8) {
                                                                                                v0_13 = v15_0;
                                                                                                v15_1 = v5_3;
                                                                                                v8_6 = v12_0;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    String v2_3 = com.yunke.helper.script.Script.a.n();
                                                                                    Object v5_7 = new StringBuilder();
                                                                                    v10_0 = v17_6;
                                                                                    v5_7.append(v10_0);
                                                                                    v5_7.append(v0_4);
                                                                                    com.yunke.util.j.c(v2_3, v5_7.toString());
                                                                                    Object v5_8 = v20_0;
                                                                                    v14_0.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.e(v20_0, v12_0.getId(), 0, 0, 3, 0, 0, 0, 118, 0));
                                                                                    v0_13 = v5_8;
                                                                                    v20_1 = v8_1;
                                                                                    v8_6 = v12_0;
                                                                                    v2_5 = 1;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                v10_0 = v17_6;
                                                                v8_6 = v9_19;
                                                                v9_2 = v0_107;
                                                                v0_13 = v15_12;
                                                                v15_1 = v14_13;
                                                                v14_0 = v13_15;
                                                                v13_0 = v12_29;
                                                            } else {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群名称设置成功，准备去修改禁止修改群名");
                                                                v1_1.a = v15_12;
                                                                v1_1.b = v14_13;
                                                                v1_1.c = v13_15;
                                                                v1_1.d = v12_29;
                                                                v1_1.e = v9_19;
                                                                v1_1.f = v7_14;
                                                                v1_1.i = v6_9;
                                                                v1_1.j = v4_6;
                                                                v1_1.k = v0_75;
                                                                v1_1.o = 8;
                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_8) {
                                                                    v1_1.a = v15_12;
                                                                    v1_1.b = v14_13;
                                                                    v1_1.c = v13_15;
                                                                    v1_1.d = v12_29;
                                                                    v1_1.e = v9_19;
                                                                    v1_1.f = v7_14;
                                                                    v1_1.i = v6_9;
                                                                    v1_1.j = v4_6;
                                                                    v1_1.k = v0_75;
                                                                    v1_1.o = 9;
                                                                    v5_17 = v19_0;
                                                                    String v2_36 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.U(v5_17, v1_1);
                                                                    if (v2_36 != v3_8) {
                                                                        v1_5 = v0_75;
                                                                        v0_74 = v2_36;
                                                                        v2_16 = v1_1;
                                                                        Object v0_115 = ((String) v0_74);
                                                                        if (v0_115 == null) {
                                                                            String v10_15;
                                                                            v19_0 = v5_17;
                                                                            v5_18 = v17_6;
                                                                            if (v9_19.getForbidRename() != 1) {
                                                                                v10_15 = 0;
                                                                            } else {
                                                                                v10_15 = 1;
                                                                            }
                                                                            v2_16.a = v15_12;
                                                                            v2_16.b = v14_13;
                                                                            v2_16.c = v13_15;
                                                                            v2_16.d = v12_29;
                                                                            v2_16.e = v9_19;
                                                                            v2_16.f = v7_14;
                                                                            v2_16.i = v6_9;
                                                                            v2_16.j = v4_6;
                                                                            v2_16.k = v1_5;
                                                                            v2_16.o = 10;
                                                                            v0_71 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.J("禁止改群名", v10_15, v2_16);
                                                                            if (v0_71 != v3_8) {
                                                                                String v33_2;
                                                                                Object v0_117 = ((String) v0_71);
                                                                                if (v0_117 == null) {
                                                                                    v33_2 = v1_5;
                                                                                } else {
                                                                                    String v10_17 = com.yunke.helper.script.Script.a.n();
                                                                                    int v11_19 = new StringBuilder();
                                                                                    v33_2 = v1_5;
                                                                                    v11_19.append("--禁止改群名失败--");
                                                                                    v11_19.append(v0_117);
                                                                                    com.yunke.util.j.c(v10_17, v11_19.toString());
                                                                                }
                                                                                if (v0_117 != null) {
                                                                                    v0_118 = 2;
                                                                                } else {
                                                                                    v0_118 = 1;
                                                                                }
                                                                                v1_1 = v2_16;
                                                                                v2_5 = v33_2;
                                                                                int v11_23;
                                                                                String v10_21 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                                if (v0_118 != 1) {
                                                                                    v11_23 = "失败";
                                                                                } else {
                                                                                    v11_23 = "成功";
                                                                                }
                                                                                v17_6 = v5_18;
                                                                                Object v5_31 = new StringBuilder();
                                                                                v20_1 = v8_1;
                                                                                v5_31.append("禁止改群名设置");
                                                                                v5_31.append(v11_23);
                                                                                v10_21.f(v5_31.toString());
                                                                                v1_1.a = v15_12;
                                                                                v1_1.b = v14_13;
                                                                                v1_1.c = v13_15;
                                                                                v1_1.d = v12_29;
                                                                                v1_1.e = v9_19;
                                                                                v1_1.f = v7_14;
                                                                                v1_1.i = v6_9;
                                                                                v1_1.j = v4_6;
                                                                                v1_1.k = v0_118;
                                                                                v1_1.l = v2_5;
                                                                                v1_1.o = 11;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_8) {
                                                                                    v4_1 = v0_118;
                                                                                    v0_67 = v15_12;
                                                                                    v15_9 = v14_13;
                                                                                    v14_10 = v13_15;
                                                                                    v13_12 = v12_29;
                                                                                    v12_24 = v9_19;
                                                                                    v9_16 = v7_14;
                                                                                    v7_3 = v6_9;
                                                                                    v6_4 = v4_6;
                                                                                    v1_1.a = v0_67;
                                                                                    v1_1.b = v15_9;
                                                                                    v1_1.c = v14_10;
                                                                                    v1_1.d = v13_12;
                                                                                    v1_1.e = v12_24;
                                                                                    v1_1.f = v9_16;
                                                                                    v1_1.i = v7_3;
                                                                                    v1_1.j = v6_4;
                                                                                    v1_1.k = v4_1;
                                                                                    v1_1.l = v2_5;
                                                                                    v1_1.o = 12;
                                                                                    if (v0_67.b(v1_1) != v3_8) {
                                                                                        v15_12 = v0_67;
                                                                                        v0_107 = v9_16;
                                                                                        v9_19 = v12_24;
                                                                                        v12_29 = v13_12;
                                                                                        v13_15 = v14_10;
                                                                                        v14_13 = v15_9;
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            String v10_19 = com.yunke.helper.script.Script.a.n();
                                                                            int v11_21 = new StringBuilder();
                                                                            v19_0 = v5_17;
                                                                            v5_18 = v17_6;
                                                                            v11_21.append(v5_18);
                                                                            v11_21.append(v0_115);
                                                                            com.yunke.util.j.c(v10_19, v11_21.toString());
                                                                            v2_5 = v1_5;
                                                                            v1_1 = v2_16;
                                                                            v0_118 = 2;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        v18_0 = v11_13;
                                                        int v11_14 = com.yunke.helper.script.Script.a.n();
                                                        v17_6 = v10_0;
                                                        String v10_8 = new StringBuilder();
                                                        v19_0 = v5_17;
                                                        v10_8.append("---群名失败---");
                                                        v10_8.append(v0_112);
                                                        com.yunke.util.j.c(v11_14, v10_8.toString());
                                                        v2_18.a = v15_12;
                                                        v2_18.b = v13_24;
                                                        v2_18.c = v14_19;
                                                        v2_18.d = v7_22;
                                                        v2_18.e = v12_35;
                                                        v2_18.f = v9_25;
                                                        v2_18.g = v0_112;
                                                        v2_18.i = v6_11;
                                                        v2_18.j = v4_8;
                                                        v2_18.k = v1_6;
                                                        v2_18.o = 6;
                                                        if (v15_12.b(v2_18) != v3_8) {
                                                            v7_19 = v0_112;
                                                            v0_81 = v15_12;
                                                            v15_18 = v13_24;
                                                            v13_21 = v7_22;
                                                            v15_12 = v0_81;
                                                            v0_112 = v7_19;
                                                            v7_22 = v13_21;
                                                            v13_24 = v15_18;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    v19_0 = v5_17;
                                    v20_1 = v8_1;
                                    v17_6 = v10_0;
                                    v18_0 = v11_13;
                                    v14_13 = v2_21;
                                    v12_29 = v4_3;
                                    v13_15 = v6_13;
                                    v15_12 = v9_33;
                                    v2_5 = 0;
                                    v4_1 = 0;
                                    v6_4 = 0;
                                    v9_19 = v7_25;
                                    v7_3 = 0;
                                } else {
                                    Object v9_6 = com.yunke.helper.script.Script.a.n();
                                    int v12_13 = new StringBuilder();
                                    v12_13.append("---点击群聊顶部更多失败---");
                                    v12_13.append(v0_105);
                                    com.yunke.util.j.c(v9_6, v12_13.toString());
                                    v9_4 = v17_24;
                                    v6_13.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.e(v17_24, v7_25.getId(), 0, 3, 0, 0, 0, 0, 122, 0));
                                    v1_1.a = v9_4;
                                    v1_1.b = v2_21;
                                    v1_1.c = v6_13;
                                    v1_1.d = v4_3;
                                    v1_1.e = 0;
                                    v1_1.o = 4;
                                    if (v9_4.f(v6_13, v1_1) != v3_8) {
                                        v6_6 = v1_1;
                                        v1_2 = v6_13;
                                        v0_39 = v2_21;
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            Object v9_8 = com.yunke.helper.script.Script.a.n();
                            int v12_15 = new StringBuilder();
                            v12_15.append("---当前群聊搜索失败---");
                            v12_15.append(v0_101);
                            com.yunke.util.j.c(v9_8, v12_15.toString());
                            v9_4 = v17_23;
                            v6_13.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.e(v17_23, v7_25.getId(), 0, 2, 0, 0, 0, 0, 122, 0));
                            v1_1.a = v9_4;
                            v1_1.b = v2_21;
                            v1_1.c = v6_13;
                            v1_1.d = v4_3;
                            v1_1.e = 0;
                            v1_1.o = 2;
                            if (v9_4.f(v6_13, v1_1) != v3_8) {
                            } else {
                            }
                        }
                    } else {
                    }
                }
            case 1:
                long v17_18 = v0_54;
                Object v0_90 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v4_3 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v6_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                String v7_29 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v9_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_18);
                v2_21 = v7_29;
                v7_25 = v0_90;
                v0_91 = v17_18;
                break;
            case 2:
            case 4:
                Object v0_88 = ((kotlin.collections.ArrayDeque) v1_1.d);
                int v4_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                int v6_15 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                String v7_27 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_54);
                v4_3 = v0_88;
                v0_39 = v6_15;
                v6_6 = v1_1;
                v1_2 = v4_11;
                v9_4 = v7_27;
                break;
            case 3:
                long v17_16 = v0_54;
                Object v0_85 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v4_3 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v6_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                String v7_24 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v9_29 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_16);
                v2_21 = v7_24;
                v7_25 = v0_85;
                v0_86 = v17_16;
                break;
            case 5:
                long v17_15 = v0_54;
                Object v0_82 = v1_1.k;
                v4_8 = v1_1.j;
                v6_11 = v1_1.i;
                String v7_21 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                Object v9_27 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                int v12_37 = ((kotlin.collections.ArrayDeque) v1_1.d);
                int v13_23 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                String v14_21 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_15);
                v9_25 = v7_21;
                v7_22 = v12_37;
                v12_35 = v9_27;
                v14_19 = v13_23;
                v13_24 = v14_21;
                v2_18 = v1_1;
                v1_6 = v0_82;
                v0_83 = v17_15;
                break;
            case 6:
                v4_8 = v1_1.j;
                v6_11 = v1_1.i;
                v7_19 = ((String) v1_1.g);
                v9_25 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                v12_35 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v13_21 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v14_19 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v15_18 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v18_11 = v1_1.k;
                v0_81 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_54);
                v2_18 = v1_1;
                v19_0 = "群管理";
                v17_6 = "---进去群管理失败---";
                v1_6 = v18_11;
                v18_0 = "firstGroup.nickname";
                break;
            case 7:
                int v4_7 = v1_1.k;
                int v6_10 = v1_1.j;
                String v7_17 = v1_1.i;
                Object v9_23 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                int v12_33 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                int v13_19 = ((kotlin.collections.ArrayDeque) v1_1.d);
                String v14_17 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                com.yunke.common.net.request.GroupOperateLogsBody v15_16 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v18_10 = v1_1.l;
                Object v0_78 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_54);
                v2_17 = v4_7;
                v19_0 = "群管理";
                v4_6 = v6_10;
                v6_9 = v7_17;
                v7_14 = v9_23;
                v17_6 = "---进去群管理失败---";
                v9_19 = v12_33;
                v12_29 = v13_19;
                v13_15 = v14_17;
                v14_13 = v15_16;
                v15_12 = v0_78;
                v0_75 = v18_10;
                v18_0 = "firstGroup.nickname";
                break;
            case 8:
                v0_75 = v1_1.k;
                v4_6 = v1_1.j;
                v6_9 = v1_1.i;
                v7_14 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                v9_19 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v12_29 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v13_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v14_13 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_54);
                v19_0 = "群管理";
                v17_6 = "---进去群管理失败---";
                v18_0 = "firstGroup.nickname";
                break;
            case 9:
                long v17_11 = v0_54;
                Object v0_73 = v1_1.k;
                v4_6 = v1_1.j;
                v6_9 = v1_1.i;
                v7_14 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                v9_19 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v12_29 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v13_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v14_13 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_11);
                v2_16 = v1_1;
                v18_0 = "firstGroup.nickname";
                v1_5 = v0_73;
                v0_74 = v17_11;
                v17_6 = "---进去群管理失败---";
                break;
            case 10:
                long v17_10 = v0_54;
                Object v0_70 = v1_1.k;
                v4_6 = v1_1.j;
                v6_9 = v1_1.i;
                v7_14 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                v9_19 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v12_29 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v13_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v14_13 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_10);
                v2_16 = v1_1;
                v19_0 = "群管理";
                v5_18 = "---进去群管理失败---";
                v18_0 = "firstGroup.nickname";
                v1_5 = v0_70;
                v0_71 = v17_10;
                break;
            case 11:
                v4_1 = v1_1.k;
                v6_4 = v1_1.j;
                v7_3 = v1_1.i;
                v9_16 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                v12_24 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v13_12 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v14_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v15_9 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v18_9 = v1_1.l;
                v0_67 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_54);
                v19_0 = "群管理";
                v20_1 = "群公告";
                v17_6 = "---进去群管理失败---";
                v2_5 = v18_9;
                v18_0 = "firstGroup.nickname";
                break;
            case 12:
                v4_1 = v1_1.k;
                v6_4 = v1_1.j;
                v7_3 = v1_1.i;
                v9_16 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                v12_24 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v13_12 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v14_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v15_9 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v18_8 = v1_1.l;
                v0_67 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_54);
                v19_0 = "群管理";
                v20_1 = "群公告";
                v17_6 = "---进去群管理失败---";
                v2_5 = v18_8;
                v18_0 = "firstGroup.nickname";
                break;
            case 13:
                v4_1 = v1_1.k;
                v6_4 = v1_1.j;
                v7_3 = v1_1.i;
                v9_2 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                v12_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v13_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v14_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v15_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v18_7 = v1_1.l;
                v0_64 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_54);
                v19_0 = "群管理";
                v20_1 = "群公告";
                v17_6 = "---进去群管理失败---";
                v2_5 = v18_7;
                v18_0 = "firstGroup.nickname";
                break;
            case 14:
                long v17_5 = v0_54;
                v4_1 = v1_1.k;
                v6_4 = v1_1.j;
                v7_3 = v1_1.i;
                v9_2 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                v12_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v13_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v14_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v15_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v18_6 = v1_1.l;
                Object v0_61 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_5);
                v20_0 = v0_61;
                v19_0 = "群管理";
                v0_3 = v17_5;
                v2_5 = v18_6;
                v17_6 = "---进去群管理失败---";
                v18_0 = "firstGroup.nickname";
                break;
            case 15:
                long v17_4 = v0_54;
                Object v0_58 = v1_1.k;
                v4_1 = v1_1.j;
                v6_2 = v1_1.i;
                String v7_10 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                Object v9_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                int v12_20 = ((kotlin.collections.ArrayDeque) v1_1.d);
                int v13_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                String v14_6 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_4);
                v2_5 = v0_58;
                v19_0 = "群管理";
                v18_0 = "firstGroup.nickname";
                v5_3 = v14_6;
                v0_6 = v17_4;
                v14_0 = v13_8;
                v13_0 = v12_20;
                v12_0 = v9_12;
                v9_2 = v7_10;
                break;
            case 16:
                v4_1 = v1_1.j;
                v6_2 = v1_1.i;
                v7_1 = ((String) v1_1.g);
                v9_2 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                v12_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v13_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v14_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v15_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v18_5 = v1_1.k;
                v0_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_54);
                v19_0 = "群管理";
                v20_1 = "群公告";
                v2_5 = v18_5;
                v18_0 = "firstGroup.nickname";
                break;
            case 17:
                v4_1 = v1_1.j;
                v6_2 = v1_1.i;
                v7_1 = ((String) v1_1.g);
                v9_2 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                int v12_17 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v13_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v14_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v15_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v18_4 = v1_1.k;
                v0_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_54);
                v19_0 = "群管理";
                v20_1 = "群公告";
                v8_6 = v12_17;
                v2_5 = v18_4;
                v18_0 = "firstGroup.nickname";
                break;
            case 18:
                long v17_1 = v0_54;
                v4_1 = v1_1.k;
                v6_4 = v1_1.j;
                v7_3 = v1_1.i;
                v9_2 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                int v12_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v13_0 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v14_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v15_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v18_1 = v1_1.l;
                Object v0_34 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_1);
                v21_1 = v0_34;
                v20_1 = "群公告";
                v8_6 = v12_7;
                v0_21 = v17_1;
                v2_5 = v18_1;
                v12_1 = "群管理";
                v18_0 = "firstGroup.nickname";
                break;
            case 19:
                long v17_26 = v0_54;
                int v4_16 = v1_1.k;
                int v6_18 = v1_1.j;
                String v7_32 = v1_1.i;
                v9_1 = ((com.yunke.common.net.entity.GroupFriendsEntity) v1_1.g);
                int v12_51 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                int v13_39 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                String v14_29 = ((kotlin.collections.ArrayDeque) v1_1.d);
                com.yunke.common.net.request.GroupOperateLogsBody v15_27 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                int v18_13 = v1_1.l;
                String v33_3 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                Object v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v17_26);
                v2_1 = v7_32;
                v20_1 = "群公告";
                v8_2 = v12_51;
                v12_1 = "群管理";
                v7_2 = v6_18;
                v5_4 = v0_2;
                v6_3 = v4_16;
                v0_16 = v17_26;
                v4_0 = v18_13;
                v17_0 = "---进去群管理失败---";
                v18_0 = "firstGroup.nickname";
                v10_1 = v13_39;
                v13_0 = v14_29;
                v14_0 = v15_27;
                v15_1 = v33_3;
                break;
            case 20:
                v4_0 = v1_1.l;
                v6_3 = v1_1.k;
                v7_2 = v1_1.j;
                v12_10 = v1_1.i;
                v9_3 = ((String) v1_1.h);
                int v13_26 = ((com.yunke.common.net.entity.GroupFriendsEntity) v1_1.g);
                v14_2 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.f);
                com.yunke.common.net.request.GroupOperateLogsBody v15_21 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                String v33_1 = ((kotlin.collections.ArrayDeque) v1_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v34_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                int v18_12 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                Object v0_111 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_54);
                v19_0 = "群管理";
                v20_1 = "群公告";
                v17_0 = "---进去群管理失败---";
                v2_7 = v13_26;
                v10_1 = v15_21;
                v15_1 = v18_12;
                v13_0 = v33_1;
                v5_4 = v0_111;
                v18_0 = "firstGroup.nickname";
                v0_28 = v34_1;
                v11_5 = v3_8;
                break;
            case 21:
                v4_3 = ((kotlin.collections.ArrayDeque) v1_1.d);
                int v6_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                String v7_12 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v12_27 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_54);
                v6_6 = v1_1;
                v1_2 = v6_8;
                v19_0 = "群管理";
                v0_39 = v7_12;
                v20_1 = "群公告";
                v17_0 = "---进去群管理失败---";
                v18_0 = "firstGroup.nickname";
                v9_4 = v12_27;
                v11_5 = v3_8;
                break;
            case 22:
                kotlin.ResultKt.throwOnFailure(v0_54);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v11_5;
    }

    public final Object h(String p18, kotlin.coroutines.Continuation p19)
    {
        Object v2_1;
        String v0_0 = p18;
        if (!(p19 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$e)) {
            v2_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$e(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$e) p19);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript v3_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$e) p19).e;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$e) p19).e = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$e v8_0 = v2_1;
        int v5_0;
        String v0_8;
        Object v4_8;
        int v5_12;
        String v10_2;
        String v0_2;
        Object v1_1;
        Object v1_2 = v8_0.c;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v8_0.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                Object v1_14 = com.yunke.helper.script.Script.a.n();
                Object v4_19 = new StringBuilder();
                v4_19.append("----settingGroupAdmin---");
                v4_19.append(p18);
                v4_19.append("---");
                com.yunke.util.j.c(v1_14, v4_19.toString());
                Object v1_18 = com.yunke.rpa.api.By.a.q("TextView").n0("转让群主").w0(1);
                v8_0.a = p18;
                v8_0.e = 1;
                v1_2 = v1_18.l0(3000, v8_0);
                if (v1_2 != v2_2) {
                    Object v4_24 = ((com.yunke.rpa.uni.UiObject) v1_2);
                    if (v4_24 == null) {
                        v1_1 = 1;
                        v5_0 = 0;
                        if (v5_0 != 0) {
                            v8_0.a = v0_0;
                            v8_0.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v8_0) != v2_2) {
                                Object v4_7 = com.yunke.rpa.api.By.a.q("TextView").n0("选择新群主").w0(v1_1);
                                v8_0.a = v0_0;
                                v8_0.e = 4;
                                v4_8 = v4_7.l0(3000, v8_0);
                                if (v4_8 != v2_2) {
                                    Object v4_9 = ((com.yunke.rpa.uni.UiObject) v4_8);
                                    if (v4_9 == null) {
                                        return "找不到群主搜索界面";
                                    } else {
                                        int v5_4 = com.yunke.helper.script.Script.a.n();
                                        String v6_1 = v4_9.getViewIdResourceName();
                                        int v7_2 = new StringBuilder();
                                        v7_2.append("---选择新群主--");
                                        v7_2.append(v6_1);
                                        com.yunke.util.j.c(v5_4, v7_2.toString());
                                        v8_0.a = v0_0;
                                        v8_0.b = v4_9;
                                        v8_0.e = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v8_0) != v2_2) {
                                            v10_2 = v0_0;
                                            v0_2 = v4_9;
                                            Object v4_10 = com.blankj.utilcode.util.g1.i();
                                            String v0_3 = v0_2.l();
                                            int v5_8 = com.yunke.helper.script.Script.a.n();
                                            String v6_4 = (v0_3.bottom + v0_3.height());
                                            int v7_5 = new StringBuilder();
                                            v7_5.append("---bounds.bottom+(bounds.height()/2)--");
                                            v7_5.append(v6_4);
                                            com.yunke.util.j.c(v5_8, v7_5.toString());
                                            Object v4_11 = com.yunke.rpa.api.By.a.q("TextView").h(v0_3.right, 0, v4_10, (v0_3.bottom + v0_3.height())).w0(v1_1);
                                            v8_0.a = v10_2;
                                            v8_0.b = 0;
                                            v8_0.e = 6;
                                            int v7_8 = v8_0;
                                            v1_2 = com.yunke.rpa.uni.BySelector.m0(v4_11, 0, v7_8, 1, 0);
                                            v8_0 = v7_8;
                                            if (v1_2 != v2_2) {
                                                v0_8 = v10_2;
                                                Object v4_14 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                if (v4_14 == null) {
                                                    v5_12 = 0;
                                                    if (v5_12 != 0) {
                                                        v8_0.a = v0_8;
                                                        v8_0.e = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v8_0) != v2_2) {
                                                            int v5_14 = v0_8;
                                                            v8_0.a = 0;
                                                            v8_0.e = 9;
                                                            com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$e v9_6 = v8_0;
                                                            v1_2 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.y(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, v5_14, "", 0, 0, v9_6, 8, 0);
                                                            v8_0 = v9_6;
                                                            if (v1_2 != v2_2) {
                                                                Object v1_9 = ((String) v1_2);
                                                                if (v1_9 == null) {
                                                                    v8_0.e = 10;
                                                                    String v0_11 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.c("确定", v8_0);
                                                                    if (v0_11 != v2_2) {
                                                                        return v0_11;
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    return v1_9;
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        return "找不到群主搜索按钮";
                                                    }
                                                } else {
                                                    v8_0.a = v0_8;
                                                    v8_0.e = 7;
                                                    if (com.yunke.rpa.uni.UiObject.C(v4_14, 0, 1, 0, v8_0, 4, 0) != v2_2) {
                                                        v5_12 = kotlin.Unit.INSTANCE;
                                                    } else {
                                                    }
                                                }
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
                            return "找不到转让群主";
                        }
                    } else {
                        v8_0.a = v0_0;
                        v8_0.e = 2;
                        v1_1 = 1;
                        if (com.yunke.rpa.uni.UiObject.C(v4_24, 0, 1, 0, v8_0, 4, 0) != v2_2) {
                            v5_0 = kotlin.Unit.INSTANCE;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v0_0 = ((String) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 2:
                v0_0 = ((String) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                break;
            case 3:
                v0_0 = ((String) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                break;
            case 4:
                v0_0 = ((String) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_8 = v1_2;
                v1_1 = 1;
                break;
            case 5:
                v0_2 = ((com.yunke.rpa.uni.UiObject) v8_0.b);
                Object v4_17 = ((String) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v10_2 = v4_17;
                v1_1 = 1;
                break;
            case 6:
                v0_8 = ((String) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 7:
                v0_8 = ((String) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 8:
                v0_8 = ((String) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return v1_2;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object i(String p11, String p12, kotlin.coroutines.Continuation p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$f)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$f(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$f) p13);
            long v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$f) p13).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$f) p13).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$f v5 = v0_3;
        String v11_9;
        Object v12_7;
        com.yunke.rpa.uni.UiObject v13_1 = v5.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                com.yunke.rpa.uni.UiObject v13_4 = com.yunke.helper.script.Script.a.n();
                long v1_5 = new StringBuilder();
                v1_5.append("----settingGroupName---");
                v1_5.append(p11);
                v1_5.append("---");
                v1_5.append(p12);
                com.yunke.util.j.c(v13_4, v1_5.toString());
                String v11_14 = com.yunke.rpa.api.By.a.q("TextView").n0(p11).w0(1);
                v5.a = p12;
                v5.d = 1;
                v13_1 = v11_14.l0(5000, v5);
                if (v13_1 != v0_1) {
                    long v1_10 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    if (v1_10 == 0) {
                        v11_9 = p12;
                        v12_7 = 0;
                        if (v12_7 != null) {
                            v5.a = v11_9;
                            v5.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_1) {
                                Object v12_13 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                                v5.a = v11_9;
                                v5.d = 4;
                                v13_1 = v12_13.l0(4000, v5);
                                if (v13_1 != v0_1) {
                                    com.yunke.rpa.uni.UiObject v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                    if (v13_2 == null) {
                                        return "找不到修改群聊输入框";
                                    } else {
                                        v5.a = 0;
                                        v5.d = 5;
                                        if (v13_2.O0(v11_9, 0, 1, v5) != v0_1) {
                                            v5.d = 6;
                                            String v11_4 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.c("确定", v5);
                                            if (v11_4 != v0_1) {
                                                return v11_4;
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
                            return "未找到群聊名称";
                        }
                    } else {
                        v5.a = p12;
                        v5.d = 2;
                        if (com.yunke.rpa.uni.UiObject.C(v1_10, 0, 1, 0, v5, 4, 0) != v0_1) {
                            v11_9 = p12;
                            v12_7 = kotlin.Unit.INSTANCE;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                p12 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 2:
                v11_9 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                v11_9 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                v11_9 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_1);
                return v13_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object j(String p19, kotlin.coroutines.Continuation p20)
    {
        Object v2_1;
        String v0_0 = p19;
        if (!(p20 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$g)) {
            v2_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$g(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$g) p20);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript v3_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$g) p20).d;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$g) p20).d = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$g v8 = v2_1;
        int v14;
        int v12;
        Object v1_15;
        Object v1_6;
        Object v1_5 = v8.b;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v8.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                if ((!android.text.TextUtils.isEmpty(p19)) && (p19 != null)) {
                    Object v1_23 = com.yunke.helper.script.Script.a.n();
                    int v4_12 = new StringBuilder();
                    v4_12.append("---settingGroupRemark---");
                    v4_12.append(p19);
                    com.yunke.util.j.c(v1_23, v4_12.toString());
                    v8.a = p19;
                    v8.d = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v8) != v2_2) {
                        Object v1_27 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                        v8.a = v0_0;
                        v8.d = 2;
                        v1_5 = v1_27.l0(4000, v8);
                        if (v1_5 != v2_2) {
                            v1_15 = ((com.yunke.rpa.uni.UiObject) v1_5);
                            if (v1_15 != null) {
                                v12 = 1000;
                                v14 = 1;
                                int v4_8 = com.yunke.helper.ui.windows.Windows.a;
                                v4_8.d0(0);
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---settingGroupRemark---222");
                                if (v1_15 == null) {
                                    v4_8.d0(v14);
                                    return "找不到群公告输入框";
                                } else {
                                    v8.a = 0;
                                    v8.d = 7;
                                    if (v1_15.O0(v0_0, 0, v14, v8) != v2_2) {
                                        v8.d = 8;
                                        if (kotlinx.coroutines.DelayKt.delay(v12, v8) != v2_2) {
                                            v8.d = 9;
                                            v1_5 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.c("发布", v8);
                                            if (v1_5 != v2_2) {
                                                Object v1_17 = ((String) v1_5);
                                                if (v1_17 == null) {
                                                    v8.d = 10;
                                                    v1_5 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.c("发布", v8);
                                                    if (v1_5 != v2_2) {
                                                        Object v1_19 = ((String) v1_5);
                                                        com.yunke.helper.ui.windows.Windows.a.d0(v14);
                                                        return v1_19;
                                                    } else {
                                                    }
                                                } else {
                                                    com.yunke.helper.ui.windows.Windows.a.d0(v14);
                                                    return v1_17;
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                }
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---settingGroupRemark---111");
                                Object v1_4 = com.yunke.rpa.api.By.a.q("TextView").n0("编辑").w0(1);
                                v8.a = v0_0;
                                v8.d = 3;
                                v1_5 = v1_4.l0(1000, v8);
                                if (v1_5 != v2_2) {
                                    int v4_5 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                    if (v4_5 == 0) {
                                        v12 = 1000;
                                        v14 = 1;
                                        v1_6 = 0;
                                        if (v1_6 != null) {
                                            v8.a = v0_0;
                                            v8.d = 5;
                                            if (kotlinx.coroutines.DelayKt.delay(v12, v8) != v2_2) {
                                                Object v1_14 = com.yunke.rpa.api.By.a.q("EditText").w0(v14);
                                                v8.a = v0_0;
                                                v8.d = 6;
                                                v1_5 = v1_14.l0(4000, v8);
                                                if (v1_5 != v2_2) {
                                                    v1_15 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return "找不到设置群公告编辑入口";
                                        }
                                    } else {
                                        v8.a = v0_0;
                                        v8.d = 4;
                                        v14 = 1;
                                        v12 = 1000;
                                        if (com.yunke.rpa.uni.UiObject.C(v4_5, 0, 1, 0, v8, 4, 0) != v2_2) {
                                            v1_6 = kotlin.Unit.INSTANCE;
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
                    return "没公共内容";
                }
            case 1:
                v0_0 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 2:
                v0_0 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 3:
                v0_0 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 4:
                v0_0 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v12 = 1000;
                v14 = 1;
                break;
            case 5:
                v0_0 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v12 = 1000;
                v14 = 1;
                break;
            case 6:
                v0_0 = ((String) v8.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v12 = 1000;
                v14 = 1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v12 = 1000;
                v14 = 1;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v14 = 1;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v14 = 1;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v14 = 1;
                v1_19 = ((String) v1_5);
                com.yunke.helper.ui.windows.Windows.a.d0(v14);
                return v1_19;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object k(com.yunke.common.net.entity.TaskEntity p9, com.yunke.repository.db.table.AppInstanceModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$h v0_2;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$h)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$h(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$h) p11);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$h) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript$h) p11).e = (v1_2 - -2147483648);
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
                    String v5_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "mContext");
                    String v11_7 = com.yunke.helper.utils.AppUtils.a.k(v5_1);
                    String v5_3 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v6_2 = new StringBuilder();
                    v6_2.append("已装版本：企业微信V");
                    v6_2.append(v11_7);
                    com.yunke.util.j.a(v5_3, v6_2.toString());
                    v0_2.a = 0;
                    v0_2.b = 0;
                    v0_2.e = 3;
                    if (v10_1.g(p9, v4_5, v0_2) == v1_1) {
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
                v10_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript) v0_2.a);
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
