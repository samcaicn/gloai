package com.yunke.helper.script.wework.weworkGroup;
public final class WeworkGroupSettingsScript {
    public static final com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript a;
    public static final int b;

    static WeworkGroupSettingsScript()
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript.a = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript();
        return;
    }

    private WeworkGroupSettingsScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript p0, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p1, kotlin.coroutines.Continuation p2)
    {
        return p0.e(p1, p2);
    }

    private final com.yunke.common.net.request.GroupOperateLogsBody c(int p3, int p4, int p5, int p6, int p7, int p8)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v0_1 = new com.yunke.common.net.request.GroupOperateLogsBody();
        v0_1.setOperateObjectType(1);
        v0_1.setObjectId(Integer.valueOf(p3));
        v0_1.setCreateGroupStatus(p4);
        v0_1.setDisbandGroupStatus(p5);
        v0_1.setForbidRenameStatus(p6);
        v0_1.setForbidAddContactStatus(p7);
        if (p8 > 0) {
            v0_1.setSetAdminStatus(p8);
        }
        String v3_2 = com.yunke.helper.script.Script.a.n();
        String v4_2 = com.yunke.util.GsonUtils.a.d(v0_1);
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append("---getGroupErrorBody--");
        v5_2.append(v4_2);
        com.yunke.util.j.c(v3_2, v5_2.toString());
        return v0_1;
    }

    static synthetic com.yunke.common.net.request.GroupOperateLogsBody d(com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, Object p9)
    {
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        return p1.c(p2, p3, p4, p5, p6, p7);
    }

    private final Object e(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$b v0_2;
        if (!(p6 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$b)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$b(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$b) p6);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$b) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$b) p6).d = (v1_2 - -2147483648);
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

    public static synthetic Object i(com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.h(p1, p2, p3);
    }

    public final Object b(kotlin.coroutines.Continuation p17)
    {
        String v1_1;
        if (!(p17 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$a)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$a(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$a) p17);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$a) p17).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$a) p17).c = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$a v7 = v1_1;
        Object v0_14;
        Object v3_4;
        Object v0_7;
        Object v0_6 = v7.a;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_6);
                Object v0_11 = com.yunke.rpa.api.By.a.q("TextView").n0("解散群聊").w0(1);
                v7.c = 1;
                v0_6 = v0_11.l0(3000, v7);
                if (v0_6 != v1_3) {
                    Object v3_3 = ((com.yunke.rpa.uni.UiObject) v0_6);
                    if (v3_3 == null) {
                        v0_7 = 1;
                        v3_4 = 0;
                        if (v3_4 != null) {
                            v7.c = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v1_3) {
                                Object v0_13 = com.yunke.rpa.api.By.a.q("TextView").n0("解散").w0(v0_7);
                                v7.c = 4;
                                v0_6 = v0_13.l0(3000, v7);
                                if (v0_6 != v1_3) {
                                    Object v3_14 = ((com.yunke.rpa.uni.UiObject) v0_6);
                                    if (v3_14 == null) {
                                        v0_14 = 0;
                                        if (v0_14 != null) {
                                            v7.c = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v1_3) {
                                                return 0;
                                            } else {
                                            }
                                        } else {
                                            return "未找到解散弹窗";
                                        }
                                    } else {
                                        v7.c = 5;
                                        if (com.yunke.rpa.uni.UiObject.C(v3_14, 0, 1, 0, v7, 4, 0) != v1_3) {
                                            v0_14 = kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            return "未找到解散群聊";
                        }
                    } else {
                        v7.c = 2;
                        v0_7 = 1;
                        if (com.yunke.rpa.uni.UiObject.C(v3_3, 0, 1, 0, v7, 4, 0) != v1_3) {
                            v3_4 = kotlin.Unit.INSTANCE;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_6);
                v0_7 = 1;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_6);
                v0_7 = 1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_6);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_3;
    }

    public final Object f(com.yunke.common.net.entity.TaskEntity p28, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p29, kotlin.coroutines.Continuation p30)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v2_0;
        kotlin.Pair v1_1;
        if (!(p30 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$c)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$c(this, p30);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$c) p30);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$c) p30).i;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$c) p30).i = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v13_14;
        Object v4_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v14_11;
        Object v4_18;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v13_15;
        kotlin.Pair v12_1;
        int v11_9;
        boolean v5_27;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v13_0;
        Object v4_5;
        kotlin.Pair v12_4;
        int v11_6;
        Object v4_7;
        int v11_1;
        kotlin.Pair v12_6;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v13_4;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v14_1;
        kotlin.Pair v1_2;
        int v15_2;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v13_6;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v14_5;
        Object v4_14;
        Object v0_18;
        int v16_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v14_7;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v14_8;
        int v11_4;
        Object v0_3;
        Object v0_1 = v1_1.g;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v8_0 = 2;
        switch (v1_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                Object v4_9 = p28.getGroups();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_9, "taskEntity.groups");
                v4_7 = new kotlin.collections.ArrayDeque(v4_9);
                v11_9 = v1_1;
                v14_8 = v2_0;
                v0_3 = p28;
                v1_2 = p29;
                if (v4_7.isEmpty()) {
                    Object v0_6 = v0_3.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "taskEntity.taskKey");
                    v11_9.a = 0;
                    v11_9.b = 0;
                    v11_9.c = 0;
                    v11_9.d = 0;
                    v11_9.i = 14;
                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.f0(v0_6, v11_9) != v3_0) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                    }
                } else {
                    kotlin.Pair v12_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v4_7.removeFirst());
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v13_11 = com.yunke.helper.script.Script.a.n();
                    int v15_1 = com.yunke.util.GsonUtils.a.d(v12_12);
                    int v7_1 = new StringBuilder();
                    v7_1.append("---firstGroup--");
                    v7_1.append(v15_1);
                    com.yunke.util.j.c(v13_11, v7_1.toString());
                    int v7_2 = v12_12.getNickname();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "firstGroup.nickname");
                    v11_9.a = v14_8;
                    v11_9.b = v0_3;
                    v11_9.c = v1_2;
                    v11_9.d = v4_7;
                    v11_9.e = v12_12;
                    v11_9.i = 1;
                    boolean v5_3 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.m0(v7_2, v11_9);
                    if (v5_3 != v3_0) {
                        v12_6 = v1_2;
                        v1_1 = v11_9;
                        v11_6 = v4_7;
                        v4_5 = v12_12;
                        v13_6 = v0_3;
                        v0_1 = v5_3;
                        int v16_1 = v14_8;
                        Object v0_9 = ((String) v0_1);
                        if (v0_9 == null) {
                            v14_7 = v16_1;
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("成功进入群聊界面，请勿操作屏幕");
                            boolean v5_5 = v4_5.getNickname();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "firstGroup.nickname");
                            v1_1.a = v14_7;
                            v1_1.b = v13_6;
                            v1_1.c = v12_6;
                            v1_1.d = v11_6;
                            v1_1.e = v4_5;
                            v1_1.i = 3;
                            v0_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.K(v5_5, 1, v1_1);
                            if (v0_1 != v3_0) {
                                boolean v5_6 = v4_5;
                                v4_7 = v11_6;
                                int v16_2 = v14_7;
                                Object v0_13 = ((String) v0_1);
                                if (v0_13 == null) {
                                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v14_10 = v16_2;
                                    v1_1.a = v14_10;
                                    v1_1.b = v13_6;
                                    v1_1.c = v12_6;
                                    v1_1.d = v4_7;
                                    v1_1.e = v5_6;
                                    v1_1.i = 5;
                                    v0_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.U("群管理", v1_1);
                                    if (v0_1 != v3_0) {
                                        v11_4 = v5_6;
                                        v16_0 = v14_10;
                                        v14_5 = v13_6;
                                        v13_4 = v12_6;
                                        v12_4 = v4_7;
                                        Object v0_15 = ((String) v0_1);
                                        if (v0_15 == null) {
                                            v15_2 = v16_0;
                                            if (v11_4.getDisband() != 1) {
                                                if (v11_4.getForbidRename() < 0) {
                                                    v0_18 = 0;
                                                    v4_14 = 0;
                                                    if (v11_4.getForbidAddContact() < 0) {
                                                        Object v4_19 = v11_4;
                                                        Object v0_29 = v12_4;
                                                        v12_1 = v13_4;
                                                        v13_15 = v14_5;
                                                        boolean v17_0 = v15_2;
                                                        v14_11 = v17_0;
                                                        v12_1.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript.d(v17_0, v4_19.getId(), 1, 0, v4_14, v0_18, 0, 36, 0));
                                                        boolean v5_18 = v4_19.getMembers();
                                                        if ((v5_18) && (!v5_18.isEmpty())) {
                                                            boolean v5_20 = v4_19.getMembers();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_20, "firstGroup.members");
                                                            int v7_16 = new java.util.ArrayList();
                                                            boolean v5_21 = v5_20.iterator();
                                                            while (v5_21.hasNext()) {
                                                                String v8_6 = v5_21.next();
                                                                if (((com.yunke.common.net.entity.GroupFriendsEntity) v8_6).getAction() == 3) {
                                                                    v7_16.add(v8_6);
                                                                }
                                                            }
                                                            if (!v7_16.isEmpty()) {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置管理员");
                                                                boolean v5_25 = kotlin.collections.CollectionsKt.toMutableList(v7_16);
                                                                v1_1.a = v14_11;
                                                                v1_1.b = v13_15;
                                                                v1_1.c = v12_1;
                                                                v1_1.d = v0_29;
                                                                v1_1.e = v4_19;
                                                                v1_1.i = 11;
                                                                boolean v5_26 = v14_11.g(v5_25, v1_1);
                                                                if (v5_26 != v3_0) {
                                                                    v4_7 = v0_29;
                                                                    v0_1 = v5_26;
                                                                    v5_27 = v4_19;
                                                                    boolean v17_2 = v14_11;
                                                                    Object v0_30 = ((kotlin.Pair) v0_1);
                                                                    if (v0_30.getFirst() == null) {
                                                                        int v7_20 = ((java.util.Collection) v0_30.getSecond());
                                                                        if ((v7_20 != 0) && (!v7_20.isEmpty())) {
                                                                            boolean v5_29 = ((java.util.Collection) v0_30.getSecond());
                                                                            if ((v5_29) && (!v5_29.isEmpty())) {
                                                                                boolean v5_31 = v12_1.f();
                                                                                Object v0_31 = v0_30.getSecond();
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_31);
                                                                                v5_31.addAll(((java.util.Collection) v0_31));
                                                                            }
                                                                            v0_3 = v13_15;
                                                                            v13_14 = v17_2;
                                                                            v1_1.a = v13_14;
                                                                            v1_1.b = v0_3;
                                                                            v1_1.c = v12_1;
                                                                            v1_1.d = v4_7;
                                                                            v1_1.e = 0;
                                                                            v1_1.i = 13;
                                                                            if (v13_14.e(v12_1, v1_1) != v3_0) {
                                                                                v11_9 = v1_1;
                                                                                v1_2 = v12_1;
                                                                                v14_8 = v13_14;
                                                                                v8_0 = 2;
                                                                            } else {
                                                                            }
                                                                        }
                                                                    }
                                                                    int v7_23 = com.yunke.helper.script.Script.a.n();
                                                                    Object v0_33 = v0_30.getFirst();
                                                                    String v8_5 = new StringBuilder();
                                                                    v8_5.append("---群管理员设置失败---");
                                                                    v8_5.append(v0_33);
                                                                    com.yunke.util.j.c(v7_23, v8_5.toString());
                                                                    v14_8 = v17_2;
                                                                    v12_1.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript.d(v17_2, v5_27.getId(), 0, 0, 0, 0, 3, 28, 0));
                                                                    v1_1.a = v14_8;
                                                                    v1_1.b = v13_15;
                                                                    v1_1.c = v12_1;
                                                                    v1_1.d = v4_7;
                                                                    v1_1.e = 0;
                                                                    v1_1.i = 12;
                                                                    if (v14_8.e(v12_1, v1_1) != v3_0) {
                                                                        v11_9 = v1_1;
                                                                        v1_2 = v12_1;
                                                                        v0_3 = v13_15;
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            }
                                                        }
                                                        v4_7 = v0_29;
                                                        v0_3 = v13_15;
                                                        v13_14 = v14_11;
                                                    } else {
                                                        boolean v5_14;
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置禁止互相添加为联系人");
                                                        if (v11_4.getForbidAddContact() != 1) {
                                                            v5_14 = 0;
                                                        } else {
                                                            v5_14 = 1;
                                                        }
                                                        v1_1.a = v15_2;
                                                        v1_1.b = v14_5;
                                                        v1_1.c = v13_4;
                                                        v1_1.d = v12_4;
                                                        v1_1.e = v11_4;
                                                        v1_1.f = v4_14;
                                                        v1_1.i = 10;
                                                        v0_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.J("禁止互相添加为联系人", v5_14, v1_1);
                                                        if (v0_1 != v3_0) {
                                                            Object v0_28 = ((String) v0_1);
                                                            if (v0_28 != null) {
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---设置禁止互相添加为联系人失败---");
                                                            }
                                                            if (v0_28 != null) {
                                                                v0_18 = 2;
                                                            } else {
                                                                v0_18 = 1;
                                                            }
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                    Object v4_17;
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置禁止改群名");
                                                    if (v11_4.getForbidRename() != 1) {
                                                        v4_17 = 0;
                                                    } else {
                                                        v4_17 = 1;
                                                    }
                                                    v1_1.a = v15_2;
                                                    v1_1.b = v14_5;
                                                    v1_1.c = v13_4;
                                                    v1_1.d = v12_4;
                                                    v1_1.e = v11_4;
                                                    v1_1.f = 0;
                                                    v1_1.i = 9;
                                                    v0_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.J("禁止改群名", v4_17, v1_1);
                                                    if (v0_1 != v3_0) {
                                                        v4_18 = 0;
                                                        Object v0_22 = ((String) v0_1);
                                                        if (v0_22 != null) {
                                                            int v7_9 = com.yunke.helper.script.Script.a.n();
                                                            boolean v5_9 = new StringBuilder();
                                                            v5_9.append("--禁止改群名失败--");
                                                            v5_9.append(v0_22);
                                                            com.yunke.util.j.c(v7_9, v5_9.toString());
                                                        }
                                                        Object v0_23;
                                                        if (v0_22 != null) {
                                                            v0_23 = 2;
                                                        } else {
                                                            v0_23 = 1;
                                                        }
                                                        v4_14 = v0_23;
                                                        v0_18 = v4_18;
                                                    } else {
                                                    }
                                                }
                                            } else {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备解散群聊");
                                                v1_1.a = v15_2;
                                                v1_1.b = v14_5;
                                                v1_1.c = v13_4;
                                                v1_1.d = v12_4;
                                                v1_1.e = v11_4;
                                                v1_1.i = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                    v4_1 = v11_4;
                                                    v11_1 = v12_4;
                                                    v12_1 = v13_4;
                                                    v13_0 = v14_5;
                                                    v14_1 = v15_2;
                                                    v1_1.a = v14_1;
                                                    v1_1.b = v13_0;
                                                    v1_1.c = v12_1;
                                                    v1_1.d = v11_1;
                                                    v1_1.e = v4_1;
                                                    v1_1.i = 8;
                                                    v0_1 = v14_1.b(v1_1);
                                                    if (v0_1 != v3_0) {
                                                        int v16_3 = v14_1;
                                                        Object v0_44 = ((String) v0_1);
                                                        if (v0_44 != null) {
                                                            boolean v5_34 = com.yunke.helper.script.Script.a.n();
                                                            int v7_25 = new StringBuilder();
                                                            v7_25.append("---解散群聊失败---");
                                                            v7_25.append(v0_44);
                                                            com.yunke.util.j.c(v5_34, v7_25.toString());
                                                        }
                                                        int v19_2;
                                                        boolean v5_35 = v12_1.f();
                                                        boolean v17_3 = v4_1.getId();
                                                        if (v0_44 != null) {
                                                            v19_2 = v8_0;
                                                        } else {
                                                            v19_2 = 1;
                                                        }
                                                        v5_35.add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript.d(v16_3, v17_3, 1, v19_2, 0, 0, 0, 56, 0));
                                                        v4_7 = v11_1;
                                                        v0_3 = v13_0;
                                                        v13_14 = v16_3;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                            Object v4_26 = com.yunke.helper.script.Script.a.n();
                                            boolean v5_39 = new StringBuilder();
                                            v5_39.append("---进去群管理失败---");
                                            v5_39.append(v0_15);
                                            com.yunke.util.j.c(v4_26, v5_39.toString());
                                            int v15_4 = v16_0;
                                            v13_4.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript.d(v16_0, v11_4.getId(), 3, 0, 0, 0, 0, 60, 0));
                                            v1_1.a = v15_4;
                                            v1_1.b = v14_5;
                                            v1_1.c = v13_4;
                                            v1_1.d = v12_4;
                                            v1_1.e = 0;
                                            v1_1.i = 6;
                                            if (v15_4.e(v13_4, v1_1) != v3_0) {
                                                v11_9 = v1_1;
                                                v4_7 = v12_4;
                                                v1_2 = v13_4;
                                                v0_3 = v14_5;
                                                v14_8 = v15_4;
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    int v7_29 = com.yunke.helper.script.Script.a.n();
                                    int v11_23 = new StringBuilder();
                                    v11_23.append("---点击群聊顶部更多失败---");
                                    v11_23.append(v0_13);
                                    com.yunke.util.j.c(v7_29, v11_23.toString());
                                    v14_8 = v16_2;
                                    v12_6.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript.d(v16_2, v5_6.getId(), 3, 0, 0, 0, 0, 60, 0));
                                    v1_1.a = v14_8;
                                    v1_1.b = v13_6;
                                    v1_1.c = v12_6;
                                    v1_1.d = v4_7;
                                    v1_1.e = 0;
                                    v1_1.i = 4;
                                    if (v14_8.e(v12_6, v1_1) != v3_0) {
                                        v11_9 = v1_1;
                                        v1_2 = v12_6;
                                        v0_3 = v13_6;
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            boolean v5_42 = com.yunke.helper.script.Script.a.n();
                            int v7_31 = new StringBuilder();
                            v7_31.append("---当前群聊搜索失败---");
                            v7_31.append(v0_9);
                            com.yunke.util.j.c(v5_42, v7_31.toString());
                            v14_8 = v16_1;
                            v12_6.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript.d(v16_1, v4_5.getId(), 2, 0, 0, 0, 0, 60, 0));
                            v1_1.a = v14_8;
                            v1_1.b = v13_6;
                            v1_1.c = v12_6;
                            v1_1.d = v11_6;
                            v1_1.e = 0;
                            v1_1.i = v8_0;
                            if (v14_8.e(v12_6, v1_1) != v3_0) {
                                v4_7 = v11_6;
                                v0_3 = v13_6;
                                v11_9 = v1_1;
                                v1_2 = v12_6;
                            } else {
                            }
                        }
                    } else {
                    }
                }
            case 1:
                v4_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v11_6 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v12_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v13_6 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
            case 4:
            case 6:
                v4_7 = ((kotlin.collections.ArrayDeque) v1_1.d);
                int v11_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                kotlin.Pair v12_8 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v13_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v11_9 = v1_1;
                v1_2 = v11_8;
                v0_3 = v12_8;
                v14_8 = v13_8;
                break;
            case 3:
                v4_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v11_6 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v12_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v13_6 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                Object v4_3 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                int v11_3 = ((kotlin.collections.ArrayDeque) v1_1.d);
                kotlin.Pair v12_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v13_3 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v14_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16_0 = v14_4;
                v14_5 = v13_3;
                v13_4 = v12_3;
                v12_4 = v11_3;
                v11_4 = v4_3;
                break;
            case 7:
                v4_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v11_1 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v13_0 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                v4_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v11_1 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v13_0 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 9:
                v4_18 = v1_1.f;
                v11_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v12_4 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v13_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v14_5 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 10:
                v4_14 = v1_1.f;
                v11_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                v12_4 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v13_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v14_5 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 11:
                Object v4_24 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.e);
                int v11_21 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v13_15 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v5_27 = v4_24;
                v4_7 = v11_21;
                break;
            case 12:
                v4_7 = ((kotlin.collections.ArrayDeque) v1_1.d);
                int v11_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                kotlin.Pair v12_16 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v13_17 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v11_9 = v1_1;
                v1_2 = v11_15;
                v0_3 = v12_16;
                v14_8 = v13_17;
                break;
            case 13:
                v4_7 = ((kotlin.collections.ArrayDeque) v1_1.d);
                int v11_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                kotlin.Pair v12_14 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v13_14 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v11_9 = v1_1;
                v1_2 = v11_13;
                v0_3 = v12_14;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object g(java.util.List p22, kotlin.coroutines.Continuation p23)
    {
        String v1_1;
        if (!(p23 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$d)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$d(this, p23);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$d) p23);
            com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$d) p23).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$d) p23).f = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$d v7 = v1_1;
        int v8_11;
        int v8_2;
        long v11_0;
        int v15_0;
        Object v0_22;
        long v3_4;
        int v10;
        long v3_16;
        String v1_3;
        int v4_15;
        long v3_22;
        long v3_14;
        long v3_15;
        long v3_1;
        com.yunke.common.net.request.GroupOperateLogsBody v23_1;
        int v5_6;
        Object v0_4 = v7.d;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8_1 = 0;
        switch (v7.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                Object v0_3 = com.yunke.rpa.api.By.a.q("TextView").n0("群管理员").w0(1);
                v3_1 = p22;
                v7.a = p22;
                v7.f = 1;
                v0_4 = v0_3.l0(3000, v7);
                if (v0_4 != v1_2) {
                    Object v0_5 = v3_1;
                    long v3_3 = ((com.yunke.rpa.uni.UiObject) v0_4);
                    if (v3_3 == 0) {
                        v10 = 0;
                        v23_1 = 2;
                        v15_0 = 1;
                        v3_4 = v0_5;
                        if (v8_1 != 0) {
                            v7.a = v3_4;
                            v7.f = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v1_2) {
                                Object v0_9 = com.yunke.rpa.api.By.a.q("GridView").w0(v15_0);
                                v7.a = v3_4;
                                v7.f = 4;
                                v0_4 = v0_9.l0(3000, v7);
                                if (v0_4 != v1_2) {
                                    v11_0 = v3_4;
                                    Object v0_10 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                    if (v0_10 == null) {
                                        v8_2 = v10;
                                        v3_15 = v11_0;
                                        if (v8_2 != 0) {
                                            v7.a = v3_15;
                                            v7.f = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v1_2) {
                                                v7.a = v3_15;
                                                v7.f = 8;
                                                v0_4 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.K("添加群管理员", v15_0, v7);
                                                if (v0_4 != v1_2) {
                                                    if (((String) v0_4) == null) {
                                                        v7.a = v3_15;
                                                        v7.f = 9;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                            v0_22 = new java.util.ArrayList();
                                                            v3_16 = v3_15.iterator();
                                                            if (!v3_16.hasNext()) {
                                                                v7.a = v0_22;
                                                                v7.b = v10;
                                                                v7.f = 12;
                                                                long v3_18 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.l(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, "确定", 0, v7, 2, 0);
                                                                if (v3_18 != v1_2) {
                                                                    v1_3 = v0_22;
                                                                    v0_4 = v3_18;
                                                                    Object v0_23 = ((String) v0_4);
                                                                    if (v0_23 == null) {
                                                                        return new kotlin.Pair(v10, v1_3);
                                                                    } else {
                                                                        String v1_5 = com.yunke.helper.script.Script.a.n();
                                                                        long v3_20 = new StringBuilder();
                                                                        v3_20.append("---设置管理员结果异常---");
                                                                        v3_20.append(v0_23);
                                                                        com.yunke.util.j.c(v1_5, v3_20.toString());
                                                                        return new kotlin.Pair(v0_23, v10);
                                                                    }
                                                                } else {
                                                                    return v1_2;
                                                                }
                                                            } else {
                                                                int v4_14 = ((com.yunke.common.net.entity.GroupFriendsEntity) v3_16.next());
                                                                int v6_5 = v4_14.getNickname();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "entity.nickname");
                                                                v7.a = v0_22;
                                                                v7.b = v3_16;
                                                                v7.c = v4_14;
                                                                v7.f = 10;
                                                                int v5_5 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.g0(v6_5, v7);
                                                                if (v5_5 != v1_2) {
                                                                    v5_6 = v0_22;
                                                                    v0_4 = v5_5;
                                                                    v4_15 = v3_16;
                                                                    v3_22 = v4_14;
                                                                    Object v0_26 = ((String) v0_4);
                                                                    if (v0_26 != null) {
                                                                        int v6_7 = com.yunke.helper.script.Script.a.n();
                                                                        int v8_9 = new StringBuilder();
                                                                        v8_9.append("----当前设置管理员搜索失败---");
                                                                        v8_9.append(v0_26);
                                                                        com.yunke.util.j.c(v6_7, v8_9.toString());
                                                                    }
                                                                    Object v0_27;
                                                                    int v6_9 = new com.yunke.common.net.request.GroupOperateLogsBody();
                                                                    v8_11 = v23_1;
                                                                    v6_9.setOperateObjectType(v8_11);
                                                                    v6_9.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(v3_22.getId()));
                                                                    if (v0_26 != null) {
                                                                        v0_27 = v8_11;
                                                                    } else {
                                                                        v0_27 = v15_0;
                                                                    }
                                                                    v6_9.setSetAdminStatus(v0_27);
                                                                    v5_6.add(v6_9);
                                                                    v7.a = v5_6;
                                                                    v7.b = v4_15;
                                                                    v7.c = v10;
                                                                    v7.f = 11;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                                        v3_16 = v4_15;
                                                                        v0_22 = v5_6;
                                                                    } else {
                                                                        return v1_2;
                                                                    }
                                                                } else {
                                                                    return v1_2;
                                                                }
                                                            }
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    } else {
                                                        return new kotlin.Pair("找不到添加管理员搜索", v10);
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            } else {
                                                return v1_2;
                                            }
                                        } else {
                                            return new kotlin.Pair("找不到添加管理员按钮", v10);
                                        }
                                    } else {
                                        if (v0_10.getChildCount() <= 0) {
                                            v8_2 = kotlin.Unit.INSTANCE;
                                        } else {
                                            if (v0_10.getChildCount() < 3) {
                                                long v3_9 = v0_10.o(0);
                                                if (v3_9 == 0) {
                                                } else {
                                                    v7.a = v11_0;
                                                    v7.f = 6;
                                                    if (com.yunke.rpa.uni.UiObject.C(v3_9, 0, 1, 0, v7, 4, 0) == v1_2) {
                                                        return v1_2;
                                                    }
                                                }
                                            } else {
                                                long v3_12 = v0_10.o((v0_10.getChildCount() - 2));
                                                if (v3_12 == 0) {
                                                } else {
                                                    v7.a = v11_0;
                                                    v7.f = 5;
                                                    if (com.yunke.rpa.uni.UiObject.C(v3_12, 0, 1, 0, v7, 4, 0) == v1_2) {
                                                        return v1_2;
                                                    }
                                                }
                                            }
                                            v3_14 = v11_0;
                                            v11_0 = v3_14;
                                        }
                                    }
                                } else {
                                    return v1_2;
                                }
                            } else {
                                return v1_2;
                            }
                        } else {
                            return new kotlin.Pair("找不到群管理员", v10);
                        }
                    } else {
                        v7.a = v0_5;
                        v7.f = 2;
                        v23_1 = 2;
                        v10 = 0;
                        v15_0 = 1;
                        if (com.yunke.rpa.uni.UiObject.C(v3_3, 0, 1, 0, v7, 4, 0) != v1_2) {
                            v3_4 = v0_5;
                            v8_1 = kotlin.Unit.INSTANCE;
                        } else {
                            return v1_2;
                        }
                    }
                } else {
                    return v1_2;
                }
            case 1:
                v3_1 = ((java.util.List) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 2:
                v3_4 = ((java.util.List) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v10 = 0;
                v23_1 = 2;
                v15_0 = 1;
                break;
            case 3:
                v3_4 = ((java.util.List) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v10 = 0;
                v23_1 = 2;
                v15_0 = 1;
                break;
            case 4:
                v3_4 = ((java.util.List) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v10 = 0;
                v23_1 = 2;
                v15_0 = 1;
                break;
            case 5:
            case 6:
                v3_14 = ((java.util.List) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v10 = 0;
                v23_1 = 2;
                v15_0 = 1;
                break;
            case 7:
                v3_15 = ((java.util.List) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v10 = 0;
                v23_1 = 2;
                v15_0 = 1;
                break;
            case 8:
                v3_15 = ((java.util.List) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v10 = 0;
                v23_1 = 2;
                v15_0 = 1;
                break;
            case 9:
                v3_15 = ((java.util.List) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v10 = 0;
                v23_1 = 2;
                v15_0 = 1;
                break;
            case 10:
                v3_22 = ((com.yunke.common.net.entity.GroupFriendsEntity) v7.c);
                v4_15 = ((java.util.Iterator) v7.b);
                v5_6 = ((java.util.List) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v10 = 0;
                v23_1 = 2;
                v15_0 = 1;
                break;
            case 11:
                v3_16 = ((java.util.Iterator) v7.b);
                int v4_17 = ((java.util.List) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_22 = v4_17;
                v10 = 0;
                v8_11 = 2;
                v15_0 = 1;
                break;
            case 12:
                v1_3 = ((java.util.List) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v10 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v23_1 = v8_11;
    }

    public final Object h(com.yunke.common.net.entity.TaskEntity p9, com.yunke.repository.db.table.AppInstanceModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$e v0_2;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$e)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$e(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$e) p11);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$e) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript$e) p11).e = (v1_2 - -2147483648);
            }
        }
        String v10_1;
        String v11_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v2_0 = v0_2.e;
        if (v2_0 == null) {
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
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v2_5 = new com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession(v11_5, 0, 2, 0);
                    String v5_0 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "mContext");
                    String v11_7 = com.yunke.helper.utils.AppUtils.a.k(v5_0);
                    String v5_2 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v6_2 = new StringBuilder();
                    v6_2.append("已装版本：企业微信V");
                    v6_2.append(v11_7);
                    com.yunke.util.j.a(v5_2, v6_2.toString());
                    v0_2.a = 0;
                    v0_2.b = 0;
                    v0_2.e = 2;
                    if (v10_1.f(p9, v2_5, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return v11_3;
                }
            }
        } else {
            if (v2_0 == 1) {
                p9 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v10_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        return "";
    }
}
