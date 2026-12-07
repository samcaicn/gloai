package com.yunke.helper.script.wework.weworkGroup;
public final class WeworkAddGroupTwoScript {
    public static final com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript a;
    private static java.util.List b;
    private static java.util.List c;
    private static String d;
    private static String e;
    private static int f;
    public static final int g;

    static WeworkAddGroupTwoScript()
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.a = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript();
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.b = new java.util.ArrayList();
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.c = new java.util.ArrayList();
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.d = "上限";
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.e = "失败,下一轮";
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.f = 1;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.g = 8;
        return;
    }

    private WeworkAddGroupTwoScript()
    {
        return;
    }

    public static synthetic Object A(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.z(p1, p2, p3);
    }

    public static final synthetic Object a(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, java.util.List p2, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p3, kotlin.coroutines.Continuation p4)
    {
        return p0.k(p1, p2, p3, p4);
    }

    public static final synthetic Object c(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript p0, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p1, kotlin.coroutines.Continuation p2)
    {
        return p0.t(p1, p2);
    }

    public static final synthetic Object d(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript p0, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.u(p1, p2, p3);
    }

    private final Object f(String p10, kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$b)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$b(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$b) p11);
            StringBuilder v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$b) p11).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$b) p11).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$b v4 = v0_3;
        String v11_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v4.a = p10;
            v4.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                v4.a = p10;
                v4.d = 2;
                if (com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v4, 3, 0) != v0_1) {
                    v4.a = p10;
                    v4.d = 3;
                    v11_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.m0(p10, v4);
                    if (v11_1 == v0_1) {
                        return v0_1;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 == 2) {
                    p10 = ((String) v4.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        p10 = ((String) v4.a);
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        String v11_6 = ((String) v11_1);
        if (v11_6 == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            String v0_5 = com.yunke.helper.script.Script.a.n();
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("---当前群聊搜索失败--");
            v1_5.append(p10);
            v1_5.append("-");
            v1_5.append(v11_6);
            com.yunke.util.j.c(v0_5, v1_5.toString());
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public static synthetic Object j(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, int p2, java.util.List p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.i(p1, p2, p3, p4);
    }

    private final Object k(com.yunke.common.net.entity.GroupSettingEntity p34, java.util.List p35, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p36, kotlin.coroutines.Continuation p37)
    {
        int v2_1;
        if (!(p37 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$f)) {
            v2_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$f(this, p37);
        } else {
            v2_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$f) p37);
            int v3_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$f) p37).l;
            if ((v3_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$f) p37).l = (v3_3 - -2147483648);
            }
        }
        Object v1_23;
        int v19_1;
        String v6_6;
        com.yunke.common.net.request.TaskCompleteBody v7_10;
        java.util.Collection v8_13;
        com.yunke.common.net.request.TaskCompleteBody v7_17;
        int v15_12;
        com.yunke.common.net.request.TaskCompleteBody v7_15;
        int v12_25;
        com.yunke.common.net.request.TaskCompleteBody v7_1;
        int v12_24;
        Object v1_2;
        com.yunke.common.net.request.TaskCompleteBody v7_6;
        String v6_29;
        String v6_20;
        int v3_2;
        String v6_2;
        int v4_0;
        int v12_8;
        int v4_1;
        int v14_9;
        int v15_7;
        int v2_4;
        int v12_1;
        int v4_9;
        String v6_28;
        Object v1_73;
        long v13_21;
        String v6_1;
        com.yunke.common.net.request.TaskCompleteBody v7_12;
        String v9_4;
        String v5_3;
        java.util.Collection v8_10;
        int v15_13;
        int v12_10;
        java.util.Collection v8_0;
        int v18_3;
        int v4_5;
        String v9_2;
        com.yunke.common.net.request.TaskCompleteBody v7_4;
        int v4_17;
        int v15_0;
        int v2_7;
        String v6_4;
        String v5_1;
        int v35_0;
        java.util.Collection v8_2;
        int v11_10;
        Object v1_1 = v2_1.j;
        int v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.l) {
            case 0:
                v35_0 = 0;
                kotlin.ResultKt.throwOnFailure(v1_1);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("好友选择完毕，准备新建群聊");
                v2_1.a = this;
                v1_2 = p34;
                v2_1.b = p34;
                v4_5 = p36;
                v2_1.c = p36;
                v2_1.l = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                    v7_12 = this;
                    String v6_16 = com.yunke.helper.script.Script.a.n();
                    int v12_13 = v1_2.getParentIdStr();
                    int v15_9 = new StringBuilder();
                    v15_9.append("--parentIdStr=");
                    v15_9.append(v12_13);
                    com.yunke.util.j.c(v6_16, v15_9.toString());
                    v2_1.a = v7_12;
                    v2_1.b = v1_2;
                    v2_1.c = v4_5;
                    v2_1.l = 2;
                    String v6_17 = v7_12.h(v2_1);
                    if (v6_17 != v3_1) {
                        v6_4 = v1_2;
                        v1_1 = v6_17;
                        int v18_1 = v7_12;
                        if (((Boolean) v1_1).booleanValue()) {
                            v7_10 = v18_1;
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("成功进入群聊界面，请勿操作屏幕");
                            v2_1.a = v7_10;
                            v2_1.b = v6_4;
                            v2_1.c = v4_5;
                            v2_1.l = 4;
                            v1_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.K("群聊", 1, v2_1);
                            if (v1_1 != v3_1) {
                                int v18_2 = v7_10;
                                Object v1_10 = ((String) v1_1);
                                if (v1_10 == null) {
                                    v7_4 = v18_2;
                                    Object v1_12 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                    int v12_18 = v6_4.getNickname();
                                    long v13_4 = new StringBuilder();
                                    v13_4.append("准备设置群聊名称：");
                                    v13_4.append(v12_18);
                                    v1_12.f(v13_4.toString());
                                    Object v1_13 = v6_4.getNickname();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_13, "firstGroup.nickname");
                                    if (v1_13.length() <= 0) {
                                        v15_0 = v4_5;
                                        v4_1 = 0;
                                        v12_8 = 0;
                                        if (android.text.TextUtils.isEmpty(v6_4.getAnnouncement())) {
                                            v1_23 = v12_8;
                                            v12_1 = v7_4;
                                            v2_1.a = v12_1;
                                            v2_1.b = v6_4;
                                            v2_1.c = v15_0;
                                            v2_1.d = 0;
                                            v2_1.g = v1_23;
                                            v2_1.h = v4_1;
                                            v2_1.l = 14;
                                            com.yunke.common.net.request.TaskCompleteBody v7_19 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.U("群管理", v2_1);
                                            if (v7_19 != v3_1) {
                                                v8_0 = v6_4;
                                                v6_29 = v1_23;
                                                v1_1 = v7_19;
                                                int v19_0 = v12_1;
                                                Object v1_45 = ((String) v1_1);
                                                if (v1_45 == null) {
                                                    v12_24 = v19_0;
                                                    Object v1_47 = new kotlin.jvm.internal.Ref$IntRef();
                                                    v7_17 = new kotlin.jvm.internal.Ref$IntRef();
                                                    if (v8_0.getForbidRename() < 0) {
                                                        v13_21 = 0;
                                                        v5_3 = v4_1;
                                                        v4_17 = 0;
                                                        v9_4 = v15_0;
                                                        v15_12 = v12_24;
                                                        v12_25 = v8_0;
                                                        v8_13 = v1_47;
                                                        if (v12_25.getForbidAddContact() < 0) {
                                                            Object v1_60 = v12_25.getMembers();
                                                            if ((v1_60 != null) && (!v1_60.isEmpty())) {
                                                                Object v1_62 = v12_25.getMembers();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_62, "firstGroup.members");
                                                                String v10_17 = new java.util.ArrayList();
                                                                Object v1_63 = v1_62.iterator();
                                                                while (v1_63.hasNext()) {
                                                                    long v13_27 = v1_63.next();
                                                                    if (((com.yunke.common.net.entity.GroupFriendsEntity) v13_27).getAction() == 3) {
                                                                        v10_17.add(v13_27);
                                                                    }
                                                                }
                                                                if (!v10_17.isEmpty()) {
                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置管理员");
                                                                    v2_1.a = v15_12;
                                                                    v2_1.b = v12_25;
                                                                    v2_1.c = v9_4;
                                                                    v2_1.d = v8_13;
                                                                    v2_1.e = v7_17;
                                                                    v2_1.f = v10_17;
                                                                    v2_1.g = v6_29;
                                                                    v2_1.h = v5_3;
                                                                    v2_1.l = 18;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                                        v4_9 = v5_3;
                                                                        v5_1 = v6_29;
                                                                        v6_28 = v10_17;
                                                                        String v6_30 = kotlin.collections.CollectionsKt.toMutableList(v6_28);
                                                                        v2_1.a = v15_12;
                                                                        v2_1.b = v12_25;
                                                                        v2_1.c = v9_4;
                                                                        v2_1.d = v8_13;
                                                                        v2_1.e = v7_17;
                                                                        v2_1.f = 0;
                                                                        v2_1.g = v5_1;
                                                                        v2_1.h = v4_9;
                                                                        v2_1.l = 19;
                                                                        v1_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupSettingsScript.a.g(v6_30, v2_1);
                                                                        if (v1_1 != v3_1) {
                                                                            v6_20 = v7_17;
                                                                            v7_15 = v8_13;
                                                                            v8_10 = v9_4;
                                                                            v9_2 = v12_25;
                                                                            Object v1_70 = ((kotlin.Pair) v1_1);
                                                                            if (v1_70.getFirst() != null) {
                                                                                int v11_12 = com.yunke.helper.script.Script.a.n();
                                                                                Object v1_74 = v1_70.getFirst();
                                                                                int v12_30 = new StringBuilder();
                                                                                v12_30.append("---群管理员设置失败---");
                                                                                v12_30.append(v1_74);
                                                                                com.yunke.util.j.c(v11_12, v12_30.toString());
                                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群管理员设置失败");
                                                                                v19_1 = v4_9;
                                                                                v14_9 = v5_1;
                                                                                v1_73 = v7_15;
                                                                                v12_25 = v9_2;
                                                                                v11_10 = v15_12;
                                                                                v18_3 = 2;
                                                                            } else {
                                                                                int v11_4 = ((java.util.Collection) v1_70.getSecond());
                                                                                if ((v11_4 != 0) && (!v11_4.isEmpty())) {
                                                                                    int v11_7 = ((java.util.Collection) v1_70.getSecond());
                                                                                    if ((v11_7 != 0) && (!v11_7.isEmpty())) {
                                                                                        int v11_9 = v8_10.f();
                                                                                        Object v1_71 = v1_70.getSecond();
                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_71);
                                                                                        v11_9.addAll(((java.util.Collection) v1_71));
                                                                                    }
                                                                                    v19_1 = v4_9;
                                                                                    v14_9 = v5_1;
                                                                                    v1_73 = v7_15;
                                                                                    v12_25 = v9_2;
                                                                                    v11_10 = v15_12;
                                                                                    v18_3 = 1;
                                                                                }
                                                                            }
                                                                            v7_17 = v6_20;
                                                                            int v4_21 = com.yunke.helper.script.Script.a.n();
                                                                            String v5_9 = v8_10.f().size();
                                                                            String v6_31 = v12_25.getParentIdStr();
                                                                            String v9_10 = new StringBuilder();
                                                                            v9_10.append("---群管理，发送日志size=");
                                                                            v9_10.append(v5_9);
                                                                            v9_10.append("--firstGroup.parentIdStr=");
                                                                            v9_10.append(v6_31);
                                                                            com.yunke.util.j.c(v4_21, v9_10.toString());
                                                                            String v9_11 = v12_25;
                                                                            v8_10.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.o(v11_10, v9_11.getId(), 1, v14_9, 0, v1_73.element, v7_17.element, v18_3, v19_1, v9_11.getParentIdStr(), v9_11.getNickname(), 8, 0));
                                                                            v8_10.e().setGroupOperateLogs(v8_10.f());
                                                                            int v4_24 = v8_10.e();
                                                                            v2_1.a = v8_10;
                                                                            v2_1.b = 0;
                                                                            v2_1.c = 0;
                                                                            v2_1.d = 0;
                                                                            v2_1.e = 0;
                                                                            v2_1.g = v14_9;
                                                                            v2_1.l = 20;
                                                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.d0(v4_24, v2_1) != v3_1) {
                                                                                v2_4 = v8_10;
                                                                                v3_2 = v14_9;
                                                                                v2_4.f().clear();
                                                                                return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1), kotlin.coroutines.jvm.internal.Boxing.boxInt(v3_2));
                                                                            } else {
                                                                                return v3_1;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            v18_3 = v4_17;
                                                            v19_1 = v5_3;
                                                            v14_9 = v6_29;
                                                            v1_73 = v8_13;
                                                            v8_10 = v9_4;
                                                            v11_10 = v15_12;
                                                        } else {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置禁止互相添加为联系人");
                                                            if (v12_25.getForbidAddContact() == 1) {
                                                                v13_21 = 1;
                                                            }
                                                            v2_1.a = v15_12;
                                                            v2_1.b = v12_25;
                                                            v2_1.c = v9_4;
                                                            v2_1.d = v8_13;
                                                            v2_1.e = v7_17;
                                                            v2_1.g = v6_29;
                                                            v2_1.h = v5_3;
                                                            v2_1.i = v4_17;
                                                            v2_1.l = 17;
                                                            v1_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.J("禁止互相添加为联系人", v13_21, v2_1);
                                                            if (v1_1 != v3_1) {
                                                                String v10_13;
                                                                if (((String) v1_1) == null) {
                                                                    v10_13 = 0;
                                                                } else {
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---设置禁止互相添加为联系人失败---");
                                                                    v7_17.element = 2;
                                                                    v10_13 = kotlin.Unit.INSTANCE;
                                                                }
                                                                if (v10_13 != null) {
                                                                } else {
                                                                    v7_17.element = 1;
                                                                }
                                                            } else {
                                                                return v3_1;
                                                            }
                                                        }
                                                    } else {
                                                        String v9_7;
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置禁止改群名");
                                                        if (v8_0.getForbidRename() != 1) {
                                                            v9_7 = 0;
                                                        } else {
                                                            v9_7 = 1;
                                                        }
                                                        v2_1.a = v12_24;
                                                        v2_1.b = v8_0;
                                                        v2_1.c = v15_0;
                                                        v2_1.d = v1_47;
                                                        v2_1.e = v7_17;
                                                        v2_1.g = v6_29;
                                                        v2_1.h = v4_1;
                                                        v13_21 = 0;
                                                        v2_1.i = 0;
                                                        v2_1.l = 16;
                                                        String v5_7 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.J("禁止改群名", v9_7, v2_1);
                                                        if (v5_7 != v3_1) {
                                                            v9_4 = v15_0;
                                                            v15_13 = v8_0;
                                                            v8_13 = v1_47;
                                                            v1_1 = v5_7;
                                                            v5_3 = v4_1;
                                                            v4_17 = 0;
                                                            Object v1_49;
                                                            if (((String) v1_1) == null) {
                                                                v1_49 = 0;
                                                            } else {
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---设置改群名失败---");
                                                                v8_13.element = 2;
                                                                v1_49 = kotlin.Unit.INSTANCE;
                                                            }
                                                            if (v1_49 == null) {
                                                                v8_13.element = 1;
                                                            }
                                                            v15_12 = v12_24;
                                                            v12_25 = v15_13;
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    }
                                                } else {
                                                    int v4_26 = com.yunke.helper.script.Script.a.n();
                                                    com.yunke.common.net.request.TaskCompleteBody v7_24 = new StringBuilder();
                                                    v7_24.append("---进去群管理失败---");
                                                    v7_24.append(v1_45);
                                                    com.yunke.util.j.c(v4_26, v7_24.toString());
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入群聊信息界面失败，准备创建下一个群聊");
                                                    int v12_32 = v19_0;
                                                    v15_0.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.o(v19_0, v8_0.getId(), 1, 0, 0, 0, 0, 0, 0, v8_0.getParentIdStr(), v8_0.getNickname(), 252, 0));
                                                    v2_1.a = 0;
                                                    v2_1.b = 0;
                                                    v2_1.c = 0;
                                                    v2_1.g = v6_29;
                                                    v2_1.l = 15;
                                                    if (v12_32.t(v15_0, v2_1) != v3_1) {
                                                        v2_7 = v6_29;
                                                        return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxInt(v2_7));
                                                    } else {
                                                        return v3_1;
                                                    }
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置群公告");
                                            v2_1.a = v7_4;
                                            v2_1.b = v6_4;
                                            v2_1.c = v15_0;
                                            v2_1.g = v12_8;
                                            v2_1.l = 9;
                                            v1_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.U("群公告", v2_1);
                                            if (v1_1 != v3_1) {
                                                v8_2 = v6_4;
                                                v6_2 = v12_8;
                                                v12_1 = v7_4;
                                                v7_1 = v15_0;
                                                Object v1_27 = ((String) v1_1);
                                                if (v1_27 == null) {
                                                    int v4_12 = v8_2.getAnnouncement();
                                                    v2_1.a = v12_1;
                                                    v2_1.b = v8_2;
                                                    v2_1.c = v7_1;
                                                    v2_1.g = v6_2;
                                                    v2_1.l = 11;
                                                    v1_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.j(v4_12, v2_1);
                                                    if (v1_1 != v3_1) {
                                                        v4_0 = v6_2;
                                                        v6_1 = ((String) v1_1);
                                                        if (v6_1 == null) {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("群公告设置成功");
                                                            Object v1_33 = com.yunke.rpa.api.By.a.R0("查看全部群成员").w0(1);
                                                            v2_1.a = v12_1;
                                                            v2_1.b = v8_2;
                                                            v2_1.c = v7_1;
                                                            v2_1.d = v6_1;
                                                            v2_1.g = v4_0;
                                                            v2_1.l = 13;
                                                            if (v1_33.l0(5000, v2_1) != v3_1) {
                                                                v15_0 = v7_1;
                                                                Object v1_39;
                                                                if (v6_1 != null) {
                                                                    v1_39 = 2;
                                                                } else {
                                                                    v1_39 = 1;
                                                                }
                                                                v4_1 = v1_39;
                                                                v1_23 = v4_0;
                                                                v6_4 = v8_2;
                                                            } else {
                                                                return v3_1;
                                                            }
                                                        } else {
                                                            Object v1_36 = com.yunke.helper.script.Script.a.n();
                                                            long v13_16 = new StringBuilder();
                                                            v13_16.append("---群公告设置失败---");
                                                            v13_16.append(v6_1);
                                                            com.yunke.util.j.c(v1_36, v13_16.toString());
                                                            v2_1.a = v12_1;
                                                            v2_1.b = v8_2;
                                                            v2_1.c = v7_1;
                                                            v2_1.d = v6_1;
                                                            v2_1.g = v4_0;
                                                            v2_1.l = 12;
                                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.b(v2_1) != v3_1) {
                                                            } else {
                                                                return v3_1;
                                                            }
                                                        }
                                                    } else {
                                                        return v3_1;
                                                    }
                                                } else {
                                                    int v4_14 = com.yunke.helper.script.Script.a.n();
                                                    long v13_20 = new StringBuilder();
                                                    v13_20.append("---进去群管理失败---");
                                                    v13_20.append(v1_27);
                                                    com.yunke.util.j.c(v4_14, v13_20.toString());
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入群管理失败");
                                                    v2_1.a = v12_1;
                                                    v2_1.b = v8_2;
                                                    v2_1.c = v7_1;
                                                    v2_1.g = v6_2;
                                                    v2_1.h = 2;
                                                    v2_1.l = 10;
                                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.b(v2_1) != v3_1) {
                                                        v4_1 = 2;
                                                        v1_23 = v6_2;
                                                        v15_0 = v7_1;
                                                    } else {
                                                        return v3_1;
                                                    }
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    } else {
                                        long v13_5 = v6_4.getNickname();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_5, "firstGroup.nickname");
                                        v2_1.a = v7_4;
                                        v2_1.b = v6_4;
                                        v2_1.c = v4_5;
                                        v2_1.g = v35_0;
                                        v2_1.l = 6;
                                        v1_1 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.i("未设置群名", v13_5, v2_1);
                                        if (v1_1 != v3_1) {
                                            v12_10 = v6_4;
                                            v15_7 = v7_4;
                                            v7_6 = v4_5;
                                            v4_1 = 0;
                                            v6_6 = ((String) v1_1);
                                            if (v6_6 == null) {
                                                Object v1_20;
                                                int v15_11 = v7_6;
                                                v7_4 = v15_7;
                                                if (v6_6 != null) {
                                                    v1_20 = 2;
                                                } else {
                                                    v1_20 = 1;
                                                }
                                                String v6_23 = com.yunke.rpa.api.By.a.R0("群公告").w0(1);
                                                v2_1.a = v7_4;
                                                v2_1.b = v12_10;
                                                v2_1.c = v15_11;
                                                v2_1.d = 0;
                                                v2_1.g = v1_20;
                                                v2_1.h = v4_1;
                                                v2_1.l = 8;
                                                if (v6_23.l0(5000, v2_1) != v3_1) {
                                                    v6_4 = v12_10;
                                                    v15_0 = v15_11;
                                                    v12_8 = v1_20;
                                                } else {
                                                    return v3_1;
                                                }
                                            } else {
                                                Object v1_17 = com.yunke.helper.script.Script.a.n();
                                                long v13_7 = new StringBuilder();
                                                v13_7.append("---群名设置失败---");
                                                v13_7.append(v6_6);
                                                com.yunke.util.j.c(v1_17, v13_7.toString());
                                                v2_1.a = v15_7;
                                                v2_1.b = v12_10;
                                                v2_1.c = v7_6;
                                                v2_1.d = v6_6;
                                                v2_1.g = v4_1;
                                                v2_1.l = 7;
                                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupInformationChangeScript.a.b(v2_1) != v3_1) {
                                                } else {
                                                    return v3_1;
                                                }
                                            }
                                        } else {
                                            return v3_1;
                                        }
                                    }
                                } else {
                                    String v5_16 = com.yunke.helper.script.Script.a.n();
                                    com.yunke.common.net.request.TaskCompleteBody v7_26 = new StringBuilder();
                                    v7_26.append("---点击群聊顶部更多失败---");
                                    v7_26.append(v1_10);
                                    com.yunke.util.j.c(v5_16, v7_26.toString());
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入群聊信息界面失败，准备创建下一个群聊");
                                    com.yunke.common.net.request.TaskCompleteBody v7_27 = v18_2;
                                    v4_5.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.o(v18_2, v6_4.getId(), 1, 0, 0, 0, 0, 0, 0, v6_4.getParentIdStr(), v6_4.getNickname(), 252, 0));
                                    v2_1.a = 0;
                                    v2_1.b = 0;
                                    v2_1.c = 0;
                                    v2_1.l = 5;
                                    if (v7_27.t(v4_5, v2_1) != v3_1) {
                                        return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v35_0), kotlin.coroutines.jvm.internal.Boxing.boxInt(v35_0));
                                    } else {
                                        return v3_1;
                                    }
                                }
                            } else {
                                return v3_1;
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("新建群聊失败，没有自动进入新群聊");
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---没有自动进入群聊-");
                            com.yunke.common.net.request.TaskCompleteBody v7_28 = v18_1;
                            v4_5.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.o(v18_1, v6_4.getId(), 4, 0, 0, 0, 0, 0, 0, v6_4.getParentIdStr(), v6_4.getNickname(), 252, 0));
                            v2_1.a = 0;
                            v2_1.b = 0;
                            v2_1.c = 0;
                            v2_1.l = 3;
                            if (v7_28.t(v4_5, v2_1) != v3_1) {
                            } else {
                                return v3_1;
                            }
                        }
                    } else {
                        return v3_1;
                    }
                } else {
                    return v3_1;
                }
            case 1:
                v35_0 = 0;
                v4_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                String v6_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v7_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_2 = v6_12;
                break;
            case 2:
                v35_0 = 0;
                v4_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v6_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v7_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v35_0 = 0;
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v35_0 = 0;
                v4_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v6_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v7_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v35_0 = 0;
                kotlin.ResultKt.throwOnFailure(v1_1);
                return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v35_0), kotlin.coroutines.jvm.internal.Boxing.boxInt(v35_0));
            case 6:
                v4_1 = v2_1.g;
                String v6_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                com.yunke.common.net.request.TaskCompleteBody v7_8 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                int v12_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15_7 = v12_12;
                v12_10 = v7_8;
                v7_6 = v6_8;
                break;
            case 7:
                v4_1 = v2_1.g;
                v6_6 = ((String) v2_1.d);
                v7_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v12_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v15_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v4_1 = v2_1.h;
                v12_8 = v2_1.g;
                v15_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v6_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v7_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                int v4_2 = v2_1.g;
                java.util.Collection v8_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                int v12_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                int v15_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_2 = v4_2;
                v7_1 = v8_7;
                v8_2 = v12_7;
                v12_1 = v15_4;
                break;
            case 10:
                v4_1 = v2_1.h;
                v6_2 = v2_1.g;
                v7_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v8_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v4_0 = v2_1.g;
                java.util.Collection v8_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                int v12_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                int v15_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v7_1 = v8_4;
                v8_2 = v12_4;
                v12_1 = v15_2;
                break;
            case 12:
            case 13:
                v4_0 = v2_1.g;
                v6_1 = ((String) v2_1.d);
                v7_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v8_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 14:
                v4_1 = v2_1.h;
                v6_29 = v2_1.g;
                com.yunke.common.net.request.TaskCompleteBody v7_30 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v8_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15_0 = v7_30;
                break;
            case 15:
                v2_7 = v2_1.g;
                kotlin.ResultKt.throwOnFailure(v1_1);
                return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxInt(v2_7));
            case 16:
                v4_17 = v2_1.i;
                v5_3 = v2_1.h;
                v6_29 = v2_1.g;
                v7_17 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.e);
                v8_13 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.d);
                v9_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v15_13 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_24 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_21 = 0;
                break;
            case 17:
                v4_17 = v2_1.i;
                v5_3 = v2_1.h;
                v6_29 = v2_1.g;
                v7_17 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.e);
                v8_13 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.d);
                v9_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v12_25 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v15_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 18:
                v4_9 = v2_1.h;
                v5_1 = v2_1.g;
                v6_28 = ((java.util.List) v2_1.f);
                v7_17 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.e);
                v8_13 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.d);
                v9_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                String v10_9 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                int v12_27 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15_12 = v12_27;
                v12_25 = v10_9;
                break;
            case 19:
                v4_9 = v2_1.h;
                v5_1 = v2_1.g;
                v6_20 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.e);
                v7_15 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.d);
                v8_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v9_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                String v10_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15_12 = v10_6;
                break;
            case 20:
                v3_2 = v2_1.g;
                v2_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v2_4.f().clear();
                return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1), kotlin.coroutines.jvm.internal.Boxing.boxInt(v3_2));
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v35_0), kotlin.coroutines.jvm.internal.Boxing.boxInt(v35_0));
    }

    private final com.yunke.common.net.request.GroupOperateLogsBody n(int p5, int p6, int p7, int p8, int p9, int p10, int p11, int p12, String p13, String p14)
    {
        com.yunke.common.net.request.GroupOperateLogsBody v5_1 = new com.yunke.common.net.request.GroupOperateLogsBody();
        com.yunke.helper.script.Script v0 = com.yunke.helper.script.Script.a;
        StringBuilder v1_3 = v0.n();
        String v2_3 = new StringBuilder();
        v2_3.append("getGroupErrorBody==parentIdStr==");
        v2_3.append(p13);
        com.yunke.util.j.a(v1_3, v2_3.toString());
        if ((p14 == null) || (android.text.TextUtils.isEmpty(p14))) {
            p14 = "";
        }
        v5_1.setNickname(p14);
        if ((p13 != null) && (!android.text.TextUtils.isEmpty(p13))) {
            v5_1.setId(kotlin.text.StringsKt.toIntOrNull(p13));
            v5_1.setParentId(0);
            v5_1.setObjectId(0);
            String v13_3 = v0.n();
            String v14_2 = v5_1.getId();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("id==");
            v1_2.append(v14_2);
            com.yunke.util.j.a(v13_3, v1_2.toString());
        }
        v5_1.setOperateObjectType(1);
        v5_1.setCreateGroupStatus(p6);
        v5_1.setAddMemberStatus(p8);
        v5_1.setForbidRenameStatus(p9);
        v5_1.setForbidAddContactStatus(p10);
        v5_1.setUpdateGroupNameStatus(p7);
        v5_1.setSetAdminStatus(p11);
        v5_1.setUpdateAnnouncementStatus(p12);
        String v6_1 = v0.n();
        String v7_2 = com.yunke.util.GsonUtils.a.d(v5_1);
        StringBuilder v8_2 = new StringBuilder();
        v8_2.append("---getGroupErrorBody--");
        v8_2.append(v7_2);
        com.yunke.util.j.c(v6_1, v8_2.toString());
        return v5_1;
    }

    static synthetic com.yunke.common.net.request.GroupOperateLogsBody o(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, String p10, String p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p4 = 0;
        }
        if ((p12 & 8) != 0) {
            p5 = 0;
        }
        if ((p12 & 16) != 0) {
            p6 = 0;
        }
        if ((p12 & 32) != 0) {
            p7 = 0;
        }
        if ((p12 & 64) != 0) {
            p8 = 0;
        }
        if ((p12 & 128) != 0) {
            p9 = 0;
        }
        if ((p12 & 256) != 0) {
            p10 = "";
        }
        if ((p12 & 512) != 0) {
            p11 = "";
        }
        return p1.n(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    private final Object t(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$i v0_2;
        if (!(p6 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$i)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$i(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$i) p6);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$i) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$i) p6).d = (v1_2 - -2147483648);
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

    private final Object u(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p17, boolean p18, kotlin.coroutines.Continuation p19)
    {
        String v3_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v2_0 = p17;
        if (!(p19 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$j)) {
            v3_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$j(this, p19);
        } else {
            v3_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$j) p19);
            String v4_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$j) p19).g;
            if ((v4_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$j) p19).g = (v4_3 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v12;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v5_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_0;
        Object v0_8 = v3_1.e;
        String v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v5_2 = v3_1.g;
        if (v5_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_8);
            v5_1 = new kotlin.jvm.internal.Ref$ObjectRef();
            v5_1.element = "";
            p17.e().setGroupOperateLogs(p17.f());
            try {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---开始调用addTaskLog接口---");
                Object v0_23 = kotlinx.coroutines.Dispatchers.getIO();
                String v11_8 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$k(p17, 0);
                v3_1.a = this;
                v3_1.b = p17;
                v3_1.c = v5_1;
                v12 = p18;
            } catch (Object v0_4) {
                v12 = p18;
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v7_3 = com.yunke.helper.script.Script.a.n();
                Object v0_7 = v0_4.getMessage();
                String v8_2 = new StringBuilder();
                v8_2.append("---pushTaskLogAndBackToHome--异常---");
                v8_2.append(v0_7);
                com.yunke.util.j.c(v7_3, v8_2.toString());
                if (v12 == null) {
                    v3_1.a = v2_0;
                    v3_1.b = v5_1;
                    v3_1.c = 0;
                    v3_1.g = 3;
                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.r0(v3_1) != v4_1) {
                        String v3_2 = v2_0;
                        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v2_2 = v5_1;
                        v5_1 = v2_2;
                        v2_0 = v3_2;
                    } else {
                        return v4_1;
                    }
                }
            }
            v3_1.d = p18;
            v3_1.g = 1;
            v0_8 = kotlinx.coroutines.BuildersKt.withContext(v0_23, v11_8, v3_1);
            if (v0_8 != v4_1) {
                Object v0_1;
                Object v0_24 = ((com.yunke.common.net.entity.TaskLog) v0_8);
                String v8_6 = com.yunke.helper.script.Script.a;
                String v11_10 = v8_6.n();
                String v13_1 = com.yunke.util.GsonUtils.a.d(v0_24);
                String v14_1 = new StringBuilder();
                v14_1.append("---接口返回，TaskLog: ");
                v14_1.append(v13_1);
                v14_1.append("---");
                com.yunke.util.j.a(v11_10, v14_1.toString());
                if (v0_24 == null) {
                    v0_1 = 0;
                } else {
                    Object v0_25 = v0_24.getData();
                    String v11_11 = v8_6.n();
                    String v13_4 = new StringBuilder();
                    v13_4.append("---TaskLog.data: ");
                    v13_4.append(v0_25);
                    v13_4.append("---");
                    com.yunke.util.j.a(v11_11, v13_4.toString());
                    if (android.text.TextUtils.isEmpty(v0_25)) {
                        com.yunke.util.j.a(v8_6.n(), "---TaskLog.data为空---");
                    } else {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_25, "data");
                        v5_1.element = v0_25;
                    }
                    v0_1 = kotlin.Unit.INSTANCE;
                }
                if (v0_1 == null) {
                    com.yunke.util.j.c(v8_6.n(), "---接口返回TaskLog为null---");
                }
                com.yunke.util.j.a(v8_6.n(), "---接口处理完成，准备返回首页---");
                if (v12 == null) {
                    v3_1.a = v2_0;
                    v3_1.b = v5_1;
                    v3_1.c = 0;
                    v3_1.d = v12;
                    v3_1.g = 2;
                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.r0(v3_1) != v4_1) {
                        v7_0 = v2_0;
                        v2_0 = v7_0;
                    }
                }
            } else {
                return v4_1;
            }
        } else {
            if (v5_2 == 1) {
                com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v2_7 = v3_1.d;
                v5_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v3_1.c);
                String v8_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.b);
                try {
                    kotlin.ResultKt.throwOnFailure(v0_8);
                    v12 = v2_7;
                    v2_0 = v8_5;
                } catch (Object v0_4) {
                    v12 = v2_0;
                    v2_0 = v8_5;
                }
            } else {
                if (v5_2 == 2) {
                    com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v2_1 = v3_1.d;
                    v5_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v3_1.b);
                    v7_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_8);
                    } catch (Object v0_4) {
                        v12 = v2_1;
                        v2_0 = v7_0;
                    }
                } else {
                    if (v5_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v3_1.b);
                        v3_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v3_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_8);
                    }
                }
            }
        }
        v2_0.f().clear();
        Object v0_16 = com.yunke.helper.script.Script.a.n();
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v2_5 = v5_1.element;
        String v3_5 = new StringBuilder();
        v3_5.append("---pushResultAndBackToHomeSuccess完成，返回parentIdStr: ");
        v3_5.append(v2_5);
        v3_5.append("---");
        com.yunke.util.j.a(v0_16, v3_5.toString());
        return v5_1.element;
    }

    static synthetic Object v(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript p0, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.u(p1, p2, p3);
    }

    public final Object e(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$a)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$a(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$a) p10);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$a) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$a) p10).d = (v1_2 - -2147483648);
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

    public final Object g(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$c)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$c(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$c) p14);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$c) p14).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$c) p14).f = (v1_2 - -2147483648);
            }
        }
        boolean v9_2;
        int v8_2;
        Boolean v14_8;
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

    public final Object h(kotlin.coroutines.Continuation p15)
    {
        String v0_3;
        if (!(p15 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$d)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$d(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$d) p15);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$d) p15).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$d) p15).g = (v1_2 - -2147483648);
            }
        }
        boolean v10_1;
        java.util.Iterator v9_2;
        int v2_3;
        Object v15_7;
        int v8_1;
        java.util.Iterator v9_4;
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

    public final Object i(com.yunke.common.net.entity.GroupSettingEntity p35, int p36, java.util.List p37, kotlin.coroutines.Continuation p38)
    {
        String v3_4;
        if (!(p38 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$e)) {
            v3_4 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$e(this, p38);
        } else {
            v3_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$e) p38);
            String v4_26 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$e) p38).m;
            if ((v4_26 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$e) p38).m = (v4_26 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$e v11 = v3_4;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v9_22;
        long v1_15;
        String v4_3;
        String v8_0;
        long v1_16;
        String v4_4;
        String v3_0;
        String v8_1;
        Object v6_31;
        int v20_0;
        kotlin.Pair v14_6;
        String v4_6;
        String v10_18;
        String v13_7;
        String v10_0;
        Object v6_15;
        int v19_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v7_0;
        String v4_8;
        String v0_15;
        String v10_20;
        int v5_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v7_1;
        String v8_41;
        int v5_1;
        long v1_22;
        String v13_11;
        String v4_10;
        kotlin.Pair v14_10;
        Object v6_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v7_3;
        String v0_1;
        long v1_5;
        Object v6_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v9_13;
        long v1_6;
        int v5_4;
        String v8_10;
        String v2_14;
        int v5_5;
        kotlin.Pair v37_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v9_34;
        String v10_8;
        long v1_9;
        String v13_17;
        String v8_13;
        String v2_17;
        String v21_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v9_18;
        kotlin.Pair v14_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v9_0;
        Object v6_25;
        kotlin.Pair v14_17;
        Object v6_7;
        int v5_9;
        String v10_11;
        String v4_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v9_1;
        String v13_1;
        kotlin.Pair v14_1;
        String v4_2;
        int v15_1;
        String v13_2;
        String v2_2;
        Object v6_10;
        String v2_3 = v11.k;
        String v3_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v12_0 = "---内部拉人结果异常---";
        int v15_0 = "if (TextUtils.isEmpty(fi…se firstGroup.parentIdStr";
        switch (v11.m) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_17 = new java.util.ArrayList();
                String v4_11 = p35.getMembers();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_11, "firstGroup.members");
                Object v6_17 = new java.util.ArrayList();
                String v4_12 = v4_11.iterator();
                while (v4_12.hasNext()) {
                    String v8_6 = v4_12.next();
                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v9_7 = ((com.yunke.common.net.entity.GroupFriendsEntity) v8_6);
                    if ((v9_7.getType() == 2) || (v9_7.getType() == 3)) {
                        v6_17.add(v8_6);
                    }
                }
                if (v6_17.isEmpty()) {
                    v13_11 = 0;
                } else {
                    v13_11 = v6_17.size();
                }
                String v4_15 = p35.getMembers();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_15, "firstGroup.members");
                int v5_12 = new java.util.ArrayList();
                String v4_16 = v4_15.iterator();
                while (v4_16.hasNext()) {
                    String v8_5 = v4_16.next();
                    if (((com.yunke.common.net.entity.GroupFriendsEntity) v8_5).getType() == 1) {
                        v5_12.add(v8_5);
                    }
                }
                if (v5_12.isEmpty()) {
                    v4_3 = 0;
                } else {
                    v4_3 = v5_12.size();
                }
                if (p36 != 0) {
                    v14_6 = p37;
                    String v22 = v4_3;
                    v21_0 = "";
                    v10_8 = this;
                    v9_13 = p35;
                    v5_9 = p36;
                    String v35_2;
                    int v36_1;
                    long v1_24 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v6_0 = v21_0;
                    v1_24.element = v6_0;
                    v7_0 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v7_0.element = new java.util.ArrayList();
                    if ((v14_6 == null) || (v14_6.isEmpty())) {
                        v35_2 = v1_24;
                        v36_1 = v2_17;
                    } else {
                        ((java.util.List) v7_0.element).addAll(v14_6);
                        String v8_36 = com.yunke.helper.script.Script.a.n();
                        String v0_35 = com.yunke.util.GsonUtils.a.d(v14_6);
                        kotlin.Pair v14_13 = v9_13.getParentIdStr();
                        v35_2 = v1_24;
                        long v1_26 = new StringBuilder();
                        v36_1 = v2_17;
                        v1_26.append("本次执行的标签列表");
                        v1_26.append(v0_35);
                        v1_26.append("---parentIdStr==");
                        v1_26.append(v14_13);
                        com.yunke.util.j.a(v8_36, v1_26.toString());
                    }
                    String v0_41;
                    if (((java.util.Collection) v7_0.element).isEmpty()) {
                        v0_41 = 1;
                        if (v5_9 != v0_41) {
                            v15_1 = v0_41;
                            v20_0 = "---内部拉人结果异常---";
                        } else {
                            String v2_35;
                            long v1_31 = (((v9_13.getMaxMemberCount499Add() - v4_3) - v13_11) - com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.b.size());
                            if (v5_9 != v0_41) {
                                v2_35 = ((v4_3 + v13_11) + v0_41);
                            } else {
                                v2_35 = 0;
                            }
                            String v8_39 = (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.l() - v2_35);
                            String v2_37 = com.yunke.helper.script.Script.a.n();
                            kotlin.Pair v14_15 = new StringBuilder();
                            v14_15.append("本次还能拉取的人addNumber==");
                            v14_15.append(v1_31);
                            v14_15.append("---nowAddNumber==");
                            v14_15.append(v8_39);
                            com.yunke.util.j.a(v2_37, v14_15.toString());
                            if ((v1_31 <= 0) || (v8_39 <= null)) {
                                v20_0 = "---内部拉人结果异常---";
                                v15_1 = 1;
                            } else {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索标签好友");
                                v0_1 = v5_9;
                                v1_22 = v8_39;
                                v14_1 = v10_8;
                                v5_1 = v13_11;
                                v10_0 = v36_1;
                                v8_1 = v7_0;
                                v13_2 = v9_13;
                                v9_1 = v35_2;
                                if (((java.util.Collection) v8_1.element).isEmpty()) {
                                    v20_0 = v12_0;
                                    v15_1 = 1;
                                    v1_5 = v0_1;
                                    v7_0 = v8_1;
                                    v2_2 = v10_0;
                                    String v4_0;
                                    if (v1_5 != 0) {
                                        v4_0 = 0;
                                    } else {
                                        v4_0 = v15_1;
                                    }
                                    v11.a = v2_2;
                                    v11.b = v9_1;
                                    v11.c = v7_0;
                                    v11.d = 0;
                                    v11.e = 0;
                                    v11.f = 0;
                                    v11.g = v1_5;
                                    v11.m = 14;
                                    String v0_3 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.k("确定", v4_0, v11);
                                    if (v0_3 != v3_5) {
                                        v6_1 = v2_2;
                                        v4_1 = v7_0;
                                        v5_4 = v9_1;
                                        v2_3 = v0_3;
                                        if (((String) v2_3) == null) {
                                            v1_6 = v4_1;
                                            v4_2 = v5_4;
                                            v5_5 = v6_1;
                                            v11.a = v5_5;
                                            v11.b = v4_2;
                                            v11.c = v1_6;
                                            v11.m = 16;
                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.s0(v11) != v3_5) {
                                                v3_0 = v4_2;
                                                v4_4 = v5_5;
                                                String v0_8 = com.yunke.helper.script.Script.a.n();
                                                String v2_7 = v3_0.element;
                                                int v5_7 = new StringBuilder();
                                                v5_7.append("准备返回数据");
                                                v5_7.append(v2_7);
                                                com.yunke.util.j.a(v0_8, v5_7.toString());
                                                return new kotlin.Triple(v4_4, v3_0.element, v1_6.element);
                                            } else {
                                            }
                                        } else {
                                            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v9_2;
                                            if (v1_5 != 0) {
                                                v9_2 = 0;
                                            } else {
                                                v9_2 = v15_1;
                                            }
                                            v11.a = v6_1;
                                            v11.b = v5_4;
                                            v11.c = v4_1;
                                            v11.m = 15;
                                            v2_3 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.k("完成", v9_2, v11);
                                            if (v2_3 != v3_5) {
                                                v1_6 = v4_1;
                                                v4_2 = v5_4;
                                                v5_5 = v6_1;
                                                String v2_5 = ((String) v2_3);
                                                if (v2_5 == null) {
                                                } else {
                                                    String v0_12 = com.yunke.helper.script.Script.a.n();
                                                    String v3_3 = new StringBuilder();
                                                    v3_3.append(v20_0);
                                                    v3_3.append(v2_5);
                                                    com.yunke.util.j.c(v0_12, v3_3.toString());
                                                    return new kotlin.Triple(0, v4_2.element, v1_6.element);
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    v11.a = v14_1;
                                    v11.b = v13_2;
                                    v11.c = v10_0;
                                    v11.d = v9_1;
                                    v11.e = v8_1;
                                    v11.f = 0;
                                    v11.g = v0_1;
                                    v11.h = v5_1;
                                    v11.i = v4_3;
                                    v11.j = v1_22;
                                    v11.m = 7;
                                    v7_1 = v0_1;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v11) != v3_5) {
                                        v2_14 = v1_22;
                                        v11.a = v14_1;
                                        v11.b = v13_2;
                                        v11.c = v10_0;
                                        v11.d = v9_1;
                                        v11.e = v8_1;
                                        v11.g = v7_1;
                                        v11.h = v5_1;
                                        v11.i = v4_3;
                                        v11.j = v2_14;
                                        v11.m = 8;
                                        String v0_49 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.Y(v11);
                                        if (v0_49 != v3_5) {
                                            v1_9 = v2_14;
                                            v2_3 = v0_49;
                                            if (!((Boolean) v2_3).booleanValue()) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签3333");
                                                v11.a = v14_1;
                                                v11.b = v13_2;
                                                v11.c = v10_0;
                                                v11.d = v9_1;
                                                v11.e = v8_1;
                                                v11.g = v7_1;
                                                v11.h = v5_1;
                                                v11.i = v4_3;
                                                v11.j = v1_9;
                                                v11.m = 10;
                                                if (v14_1.e(v11) != v3_5) {
                                                    v11.a = v14_1;
                                                    v11.b = v13_2;
                                                    v11.c = v10_0;
                                                    v11.d = v9_1;
                                                    v11.e = v8_1;
                                                    v11.g = v7_1;
                                                    v11.h = v5_1;
                                                    v11.i = v4_3;
                                                    v11.j = v1_9;
                                                    v11.m = 11;
                                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.T(v11) != v3_5) {
                                                        Object v6_30;
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签1111");
                                                        String v0_66 = ((com.yunke.common.net.entity.GroupFriendsEntity) ((java.util.List) v8_1.element).get(0));
                                                        String v2_51 = v0_66.getNickname();
                                                        v37_1 = v6_0;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_51, "one.nickname");
                                                        String v22_2 = (v4_3 + v5_1);
                                                        int v23_1 = v13_2.getMaxMemberCount499Add();
                                                        if (!android.text.TextUtils.isEmpty(v13_2.getParentIdStr())) {
                                                            v6_30 = v13_2.getParentIdStr();
                                                        } else {
                                                            v6_30 = v37_1;
                                                        }
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_30, v15_0);
                                                        v11.a = v14_1;
                                                        v11.b = v13_2;
                                                        v11.c = v10_0;
                                                        v11.d = v9_1;
                                                        v11.e = v8_1;
                                                        v11.f = v0_66;
                                                        v11.g = v7_1;
                                                        v11.h = v5_1;
                                                        v11.i = v4_3;
                                                        v11.j = v1_9;
                                                        String v35_5 = v0_66;
                                                        v11.m = 12;
                                                        String v21_2 = v1_9;
                                                        String v26 = v10_0;
                                                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$e v30 = v11;
                                                        v2_3 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.o0(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, v2_51, v21_2, v22_2, v23_1, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.b, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.c, v26, v6_30, 0, 0, v30, 768, 0);
                                                        if (v2_3 != v3_5) {
                                                            v0_1 = v7_1;
                                                            v10_20 = v9_1;
                                                            v6_31 = v14_1;
                                                            v1_22 = v21_2;
                                                            v11 = v30;
                                                            v9_34 = v8_1;
                                                            v14_17 = v13_2;
                                                            v13_17 = v26;
                                                            v8_41 = v35_5;
                                                            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v7_22 = com.yunke.helper.script.Script.a;
                                                            String v35_6 = ((kotlin.Triple) v2_3);
                                                            String v2_53 = v7_22.n();
                                                            int v36_2 = v7_22;
                                                            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v7_23 = v35_6.getFirst();
                                                            v19_0 = v15_0;
                                                            int v15_3 = new StringBuilder();
                                                            v20_0 = v12_0;
                                                            v15_3.append("加好友返回");
                                                            v15_3.append(v7_23);
                                                            com.yunke.util.j.a(v2_53, v15_3.toString());
                                                            if (v35_6.getFirst() == null) {
                                                                if ((v35_6.getFirst() == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v35_6.getFirst(), com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.d))) {
                                                                    if ((v35_6.getFirst() == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v35_6.getFirst(), "到底了")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v35_6.getFirst(), "未找到标签")))) {
                                                                        int v15 = 1;
                                                                        if (!android.text.TextUtils.isEmpty(((CharSequence) v35_6.getFirst()))) {
                                                                            ((java.util.List) v9_34.element).remove(v8_41);
                                                                            String v2_70 = v36_2.n();
                                                                            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v7_29 = v35_6.getFirst();
                                                                            String v8_43 = new StringBuilder();
                                                                            v8_43.append("删除当前的");
                                                                            v8_43.append(v7_29);
                                                                            com.yunke.util.j.a(v2_70, v8_43.toString());
                                                                        }
                                                                        v8_1 = v9_34;
                                                                        v9_1 = v10_20;
                                                                        v10_0 = v13_17;
                                                                        v13_2 = v14_17;
                                                                        v15_0 = v19_0;
                                                                        v12_0 = v20_0;
                                                                        v14_1 = v6_31;
                                                                        v6_0 = v37_1;
                                                                    } else {
                                                                        ((java.util.List) v9_34.element).remove(v8_41);
                                                                        String v2_73 = v36_2.n();
                                                                        String v8_45 = v35_6.getFirst();
                                                                        int v12_5 = new StringBuilder();
                                                                        v12_5.append("到底了111--");
                                                                        v12_5.append(v8_45);
                                                                        com.yunke.util.j.a(v2_73, v12_5.toString());
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v35_6.getFirst(), "未找到标签")) {
                                                                            com.yunke.rpa.api.By.a.g(0, 1);
                                                                            v8_1 = v9_34;
                                                                            v9_1 = v10_20;
                                                                            v10_0 = v13_17;
                                                                            v13_2 = v14_17;
                                                                            v14_1 = v6_31;
                                                                            v6_0 = v37_1;
                                                                            v15_0 = v19_0;
                                                                            v12_0 = v20_0;
                                                                        } else {
                                                                            v11.a = v6_31;
                                                                            v11.b = v14_17;
                                                                            v11.c = v13_17;
                                                                            v11.d = v10_20;
                                                                            v11.e = v9_34;
                                                                            v11.f = 0;
                                                                            v11.g = v0_1;
                                                                            v11.h = v5_1;
                                                                            v11.i = v4_3;
                                                                            v11.j = v1_22;
                                                                            v11.m = 13;
                                                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.c0(v11) != v3_5) {
                                                                                v10_18 = v6_31;
                                                                                v6_25 = v10_20;
                                                                                v8_0 = v13_17;
                                                                                v13_1 = v5_1;
                                                                                v5_0 = v9_34;
                                                                                v9_0 = v14_17;
                                                                                v14_0 = v0_1;
                                                                                v0_1 = v14_0;
                                                                                v15 = 1;
                                                                                v14_1 = v10_18;
                                                                                v10_0 = v8_0;
                                                                                v8_1 = v5_0;
                                                                                v5_1 = v13_1;
                                                                                v13_2 = v9_0;
                                                                                v9_1 = v6_25;
                                                                            } else {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    v10_20.element = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.d;
                                                                    com.yunke.util.j.a(v36_2.n(), "到上限了");
                                                                }
                                                            } else {
                                                                com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v7_25 = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a;
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v35_6.getFirst(), v7_25.j())) {
                                                                } else {
                                                                    v10_20.element = v7_25.j();
                                                                    com.yunke.util.j.a(v36_2.n(), "到群上限了");
                                                                }
                                                            }
                                                            v1_5 = v0_1;
                                                            v7_0 = v9_34;
                                                            v9_1 = v10_20;
                                                            v2_2 = v13_17;
                                                            v15_1 = 1;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签2222");
                                                v11.a = v14_1;
                                                v11.b = v13_2;
                                                v11.c = v10_0;
                                                v11.d = v9_1;
                                                v11.e = v8_1;
                                                v11.g = v7_1;
                                                v11.h = v5_1;
                                                v11.i = v4_3;
                                                v11.j = v1_9;
                                                v11.m = 9;
                                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.T(v11) != v3_5) {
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
                        v0_41 = 1;
                        if ((v5_9 != 1) && ((v4_3 + v13_11) < 38)) {
                        }
                    }
                    v9_1 = v35_2;
                    v2_2 = v36_1;
                    v1_5 = v5_9;
                } else {
                    if (v6_17.isEmpty()) {
                        v14_6 = p37;
                        v21_0 = "";
                        v10_11 = p35;
                        v5_9 = p36;
                        v8_13 = v2_17;
                        v4_8 = v13_11;
                        v6_10 = v5_12;
                        v1_16 = v4_3;
                        v13_7 = this;
                        if (v6_10.isEmpty()) {
                            v9_13 = v10_11;
                            v10_8 = v13_7;
                            v13_11 = v4_8;
                            v4_3 = v1_16;
                            v2_17 = v8_13;
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索内部员工");
                            v11.a = v13_7;
                            v11.b = v10_11;
                            v11.c = v14_6;
                            v11.d = v8_13;
                            v11.e = v6_10;
                            v11.g = v5_9;
                            v11.h = v4_8;
                            v11.i = v1_16;
                            v11.m = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v11) != v3_5) {
                                v1_15 = v1_16;
                                String v10_16;
                                String v0_33 = v4_8;
                                String v2_24 = v5_9;
                                String v4_23 = v10_11;
                                int v5_16 = v13_7;
                                String v13_12 = v8_13;
                                Object v6_23 = kotlin.collections.CollectionsKt.toMutableList(v6_10);
                                if (!android.text.TextUtils.isEmpty(v4_23.getParentIdStr())) {
                                    v10_16 = v4_23.getParentIdStr();
                                } else {
                                    v10_16 = v21_0;
                                }
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_16, "if (TextUtils.isEmpty(fi…se firstGroup.parentIdStr");
                                v11.a = v5_16;
                                v11.b = v4_23;
                                v11.c = v14_6;
                                v11.d = v13_12;
                                v11.e = 0;
                                v11.g = v2_24;
                                v11.h = v0_33;
                                v11.i = v1_15;
                                v11.m = 5;
                                java.util.Iterator v16_7 = v4_23;
                                java.util.ArrayList v17 = v5_16;
                                com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v18_2 = v0_33;
                                String v4_25 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.i0("企业通讯录", v6_23, 1, 0, 1, v10_16, v11);
                                if (v4_25 != v3_5) {
                                    v5_9 = v2_24;
                                    v2_3 = v4_25;
                                    v6_7 = v13_12;
                                    v8_10 = v14_6;
                                    v9_13 = v16_7;
                                    v10_8 = v17;
                                    v4_6 = v18_2;
                                    String v2_25 = ((kotlin.Pair) v2_3);
                                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v7_9 = ((CharSequence) v2_25.getFirst());
                                    if ((v7_9 != null) && (v7_9.length() != 0)) {
                                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v7_15 = com.yunke.helper.script.Script.a.n();
                                        String v13_14 = ((String) v2_25.getFirst());
                                        if (v13_14 == null) {
                                            v13_14 = v21_0;
                                        }
                                        kotlin.Pair v14_12 = new StringBuilder();
                                        v14_12.append("---内部拉人结果异常---");
                                        v14_12.append(v13_14);
                                        com.yunke.util.j.c(v7_15, v14_12.toString());
                                    } else {
                                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v7_12 = ((java.util.Collection) v2_25.getSecond());
                                        if ((v7_12 == null) || (v7_12.isEmpty())) {
                                        }
                                    }
                                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v7_17 = ((java.util.Collection) v2_25.getSecond());
                                    if ((v7_17 != null) && (!v7_17.isEmpty())) {
                                        String v2_26 = v2_25.getSecond();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_26);
                                        v6_7.addAll(((java.util.Collection) v2_26));
                                    }
                                    v11.a = v10_8;
                                    v11.b = v9_13;
                                    v11.c = v8_10;
                                    v11.d = v6_7;
                                    v11.g = v5_9;
                                    v11.h = v4_6;
                                    v11.i = v1_15;
                                    v11.m = 6;
                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h(v11) != v3_5) {
                                        v13_11 = v4_6;
                                        v2_17 = v6_7;
                                        v14_6 = v8_10;
                                        v4_3 = v1_15;
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                        String v10_15;
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索外部联系人");
                        Object v6_18 = kotlin.collections.CollectionsKt.toMutableList(v6_17);
                        if (!android.text.TextUtils.isEmpty(p35.getParentIdStr())) {
                            v10_15 = p35.getParentIdStr();
                        } else {
                            v10_15 = "";
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_15, "if (TextUtils.isEmpty(fi…se firstGroup.parentIdStr");
                        v11.a = this;
                        v11.b = p35;
                        v14_10 = p37;
                        v11.c = p37;
                        v11.d = v2_17;
                        v11.e = v5_12;
                        v11.g = p36;
                        v11.h = v13_11;
                        v11.i = v4_3;
                        v11.m = 1;
                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v18_1 = v5_12;
                        String v22_1 = v4_3;
                        String v38_2 = v2_17;
                        v0_15 = "";
                        String v4_21 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.i0("我的客户", v6_18, 1, 1, 1, v10_15, v11);
                        if (v4_21 != v3_5) {
                            v9_22 = this;
                            v10_11 = p35;
                            v5_9 = p36;
                            v8_13 = v38_2;
                            v6_15 = v4_21;
                            v7_3 = v18_1;
                            v4_10 = v22_1;
                            String v35_1;
                            Object v6_19 = ((kotlin.Pair) v6_15);
                            java.util.Iterator v16_1 = ((CharSequence) v6_19.getFirst());
                            if ((v16_1 != null) && (v16_1.length() != 0)) {
                                long v1_20 = com.yunke.helper.script.Script.a.n();
                                String v2_19 = ((String) v6_19.getFirst());
                                if (v2_19 == null) {
                                    v2_19 = v0_15;
                                }
                                v35_1 = v6_19;
                                Object v6_21 = new StringBuilder();
                                v21_0 = v0_15;
                                v6_21.append("---搜索拉人结果异常---");
                                v6_21.append(v2_19);
                                com.yunke.util.j.c(v1_20, v6_21.toString());
                            } else {
                                java.util.Iterator v16_4 = ((java.util.Collection) v6_19.getSecond());
                                if ((v16_4 != null) && (!v16_4.isEmpty())) {
                                    v21_0 = v0_15;
                                    v35_1 = v6_19;
                                }
                            }
                            String v0_20 = ((java.util.Collection) v35_1.getSecond());
                            if ((v0_20 != null) && (!v0_20.isEmpty())) {
                                String v0_22 = v35_1.getSecond();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_22);
                                v8_13.addAll(((java.util.Collection) v0_22));
                            }
                            v11.a = v9_22;
                            v11.b = v10_11;
                            v11.c = v14_10;
                            v11.d = v8_13;
                            v11.e = v7_3;
                            v11.g = v5_9;
                            v11.h = v13_11;
                            v11.i = v4_10;
                            v11.m = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v11) != v3_5) {
                                v1_16 = v4_10;
                                v6_10 = v7_3;
                                v4_8 = v13_11;
                                v13_7 = v9_22;
                                v9_18 = v14_10;
                                v11.a = v13_7;
                                v11.b = v10_11;
                                v11.c = v9_18;
                                v11.d = v8_13;
                                v11.e = v6_10;
                                v11.g = v5_9;
                                v11.h = v4_8;
                                v11.i = v1_16;
                                v11.m = 3;
                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h(v11) != v3_5) {
                                    v14_6 = v9_18;
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    }
                }
            case 1:
                long v1_17 = v11.i;
                String v4_9 = v11.h;
                v5_9 = v11.g;
                Object v6_14 = ((java.util.List) v11.e);
                v8_13 = ((java.util.List) v11.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v9_21 = ((java.util.List) v11.c);
                v10_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                String v13_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v0_15 = "";
                v14_10 = v9_21;
                v9_22 = v13_10;
                v13_11 = v4_9;
                v7_3 = v6_14;
                v4_10 = v1_17;
                v6_15 = v2_3;
                break;
            case 2:
                v1_16 = v11.i;
                v4_8 = v11.h;
                v5_9 = v11.g;
                v6_10 = ((java.util.List) v11.e);
                v8_13 = ((java.util.List) v11.d);
                v9_18 = ((java.util.List) v11.c);
                v10_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                kotlin.Pair v14_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v21_0 = "";
                v13_7 = v14_9;
                break;
            case 3:
                v1_16 = v11.i;
                v4_8 = v11.h;
                v5_9 = v11.g;
                v6_10 = ((java.util.List) v11.e);
                v8_13 = ((java.util.List) v11.d);
                v9_18 = ((java.util.List) v11.c);
                v10_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v13_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v21_0 = "";
                break;
            case 4:
                v1_15 = v11.i;
                v4_8 = v11.h;
                v5_9 = v11.g;
                v6_10 = ((java.util.List) v11.e);
                v8_13 = ((java.util.List) v11.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v9_16 = ((java.util.List) v11.c);
                v10_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v13_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v21_0 = "";
                v14_6 = v9_16;
                break;
            case 5:
                v1_15 = v11.i;
                v4_6 = v11.h;
                v5_9 = v11.g;
                v6_7 = ((java.util.List) v11.d);
                v8_10 = ((java.util.List) v11.c);
                v9_13 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v10_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v21_0 = "";
                break;
            case 6:
                v1_15 = v11.i;
                v4_6 = v11.h;
                v5_9 = v11.g;
                v6_7 = ((java.util.List) v11.d);
                v8_10 = ((java.util.List) v11.c);
                v9_13 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v10_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v21_0 = "";
                break;
            case 7:
                long v1_14 = v11.j;
                v4_3 = v11.i;
                v5_1 = v11.h;
                Object v6_5 = v11.g;
                v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.e);
                v9_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.d);
                v10_0 = ((java.util.List) v11.c);
                v13_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v7_1 = v6_5;
                v6_0 = "";
                v2_14 = v1_14;
                break;
            case 8:
                v1_9 = v11.j;
                v4_3 = v11.i;
                v5_1 = v11.h;
                Object v6_4 = v11.g;
                v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.e);
                v9_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.d);
                v10_0 = ((java.util.List) v11.c);
                v13_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v7_1 = v6_4;
                v6_0 = "";
                break;
            case 9:
            case 11:
                v1_9 = v11.j;
                v4_3 = v11.i;
                v5_1 = v11.h;
                Object v6_3 = v11.g;
                v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.e);
                v9_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.d);
                v10_0 = ((java.util.List) v11.c);
                v13_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v7_1 = v6_3;
                v6_0 = "";
                break;
            case 10:
                v1_9 = v11.j;
                v4_3 = v11.i;
                v5_1 = v11.h;
                Object v6_33 = v11.g;
                v8_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.e);
                v9_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.d);
                v10_0 = ((java.util.List) v11.c);
                v13_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v7_1 = v6_33;
                v6_0 = "";
                break;
            case 12:
                v4_3 = v11.i;
                v5_1 = v11.h;
                Object v6_26 = v11.g;
                v8_41 = ((com.yunke.common.net.entity.GroupFriendsEntity) v11.f);
                v9_34 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.e);
                v10_20 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.d);
                v13_17 = ((java.util.List) v11.c);
                v14_17 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                String v35_4 = v11.j;
                long v1_36 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v0_1 = v6_26;
                v37_1 = "";
                v6_31 = v1_36;
                v1_22 = v35_4;
                break;
            case 13:
                v1_22 = v11.j;
                v4_3 = v11.i;
                v13_1 = v11.h;
                v14_0 = v11.g;
                v5_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.e);
                v6_25 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.d);
                v8_0 = ((java.util.List) v11.c);
                v9_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v10_18 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v37_1 = "";
                v20_0 = "---内部拉人结果异常---";
                v19_0 = "if (TextUtils.isEmpty(fi…se firstGroup.parentIdStr";
                break;
            case 14:
                v1_5 = v11.g;
                v4_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.c);
                v5_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.b);
                v6_1 = ((java.util.List) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v20_0 = "---内部拉人结果异常---";
                v15_1 = 1;
                break;
            case 15:
                v1_6 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.c);
                v4_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.b);
                v5_5 = ((java.util.List) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v20_0 = "---内部拉人结果异常---";
                break;
            case 16:
                v1_6 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.c);
                v3_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.b);
                v4_4 = ((java.util.List) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v0_8 = com.yunke.helper.script.Script.a.n();
                v2_7 = v3_0.element;
                v5_7 = new StringBuilder();
                v5_7.append("准备返回数据");
                v5_7.append(v2_7);
                com.yunke.util.j.a(v0_8, v5_7.toString());
                return new kotlin.Triple(v4_4, v3_0.element, v1_6.element);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_5;
    }

    public final Object l(com.yunke.common.net.entity.TaskEntity p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "失败，没找到主页");
        com.yunke.common.net.request.TaskCompleteBody v1_2 = new com.yunke.common.net.request.TaskCompleteBody();
        v1_2.setUserId(com.yunke.login.l0.C().userId);
        v1_2.setDoStatus(-1);
        v1_2.setTaskKey(p4.getTaskKey());
        kotlin.Unit v4_2 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.g(v1_2, p5);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final String m()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.e;
    }

    public final String p()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.d;
    }

    public final int q()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.f;
    }

    public final Object r(com.yunke.common.net.entity.GroupSettingEntity p35, int p36, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p37, kotlin.coroutines.Continuation p38)
    {
        boolean v3_1;
        int v1_0 = p35;
        if (!(p38 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$g)) {
            v3_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$g(this, p38);
        } else {
            v3_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$g) p38);
            int v4_37 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$g) p38).o;
            if ((v4_37 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$g) p38).o = (v4_37 - -2147483648);
            }
        }
        String v8_1 = v3_1;
        com.yunke.common.net.request.TaskCompleteBody v0_5;
        java.util.List v10_3;
        java.util.List v9_34;
        java.util.List v10_4;
        int v2_23;
        int v4_0;
        java.util.List v10_5;
        java.util.List v10_6;
        int v2_24;
        java.util.List v10_8;
        com.yunke.common.net.request.TaskCompleteBody v0_11;
        boolean v5_0;
        int v6_38;
        java.util.List v9_41;
        int v11_41;
        int v11_43;
        boolean v5_4;
        com.yunke.common.net.request.TaskCompleteBody v0_17;
        int v7_2;
        com.yunke.common.net.request.TaskCompleteBody v0_4;
        boolean v20_0;
        int v11_49;
        boolean v5_10;
        com.yunke.common.net.request.TaskCompleteBody v0_22;
        boolean v5_11;
        Object v13_36;
        boolean v20_2;
        boolean v5_12;
        com.yunke.common.net.request.TaskCompleteBody v0_25;
        int v21_0;
        int v1_4;
        int v7_9;
        int v7_10;
        boolean v5_15;
        boolean v16_1;
        int v7_11;
        boolean v5_16;
        int v7_12;
        boolean v5_17;
        java.util.List v10_26;
        java.util.ArrayList v12_1;
        com.yunke.common.net.request.TaskCompleteBody v0_30;
        java.util.List v9_0;
        java.util.List v10_29;
        int v14_0;
        java.util.ArrayList v12_5;
        int v1_12;
        int v18_1;
        int v14_2;
        java.util.ArrayList v12_6;
        int v1_14;
        int v14_3;
        int v14_4;
        int v1_16;
        int v14_5;
        boolean v5_28;
        int v1_18;
        com.yunke.common.net.request.TaskCompleteBody v0_40;
        int v14_8;
        java.util.ArrayList v12_13;
        String v8_0;
        int v4_9;
        int v1_23;
        boolean v5_33;
        int v11_0;
        java.util.List v9_3;
        Object v19_0;
        java.util.List v9_4;
        int v1_26;
        int v4_12;
        int v6_0;
        java.util.List v9_5;
        int v11_3;
        java.util.List v9_6;
        int v6_2;
        com.yunke.common.net.request.TaskCompleteBody v0_50;
        int v1_29;
        int v6_3;
        boolean v3_2;
        int v11_6;
        int v6_4;
        com.yunke.common.net.request.TaskCompleteBody v0_52;
        int v6_5;
        java.util.List v9_9;
        int v11_7;
        com.yunke.common.net.request.TaskCompleteBody v0_53;
        Object v19_3;
        int v6_7;
        int v1_34;
        int v1_108;
        boolean v3_9;
        int v11_14;
        int v1_112;
        int v11_15;
        Object v13_2;
        boolean v3_13;
        int v2_6;
        int v11_17;
        int v2_7;
        boolean v3_15;
        int v4_28;
        int v14_31;
        int v14_35;
        int v2_12;
        int v4_33;
        int v6_30;
        int v2_15;
        int v2_16;
        int v2_17;
        int v4_39;
        java.util.List v10_0;
        int v6_27;
        java.util.List v9_31;
        Object v15_2;
        int v2_8 = v8_1.m;
        boolean v3_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v15_16 = "我知道了";
        p36 = "groupName";
        switch (v8_1.o) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_8);
                int v2_26 = new java.util.ArrayList();
                v4_39 = new java.util.ArrayList();
                v6_38 = new java.util.ArrayList();
                if (!com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.b.isEmpty()) {
                    v6_38.addAll(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.b);
                }
                java.util.List v9_45 = p35.getMembers();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_45, "firstGroup.members");
                java.util.List v10_39 = new java.util.ArrayList();
                java.util.List v9_46 = v9_45.iterator();
                while (v9_46.hasNext()) {
                    int v11_18 = v9_46.next();
                    if (((com.yunke.common.net.entity.GroupFriendsEntity) v11_18).getType() == 4) {
                        v10_39.add(v11_18);
                    }
                }
                v8_1.a = this;
                v8_1.b = p35;
                v9_41 = p37;
                v8_1.c = p37;
                v8_1.d = v2_26;
                v8_1.e = v4_39;
                v8_1.f = v6_38;
                v8_1.o = 1;
                java.util.List v10_40 = this.i(p35, 0, v10_39, v8_1);
                if (v10_40 != v3_5) {
                    v10_29 = v2_26;
                    v2_8 = v10_40;
                    v11_49 = this;
                    int v2_27 = ((kotlin.Triple) v2_8);
                    Object v13_42 = ((java.util.List) v2_27.component1());
                    int v14_41 = ((String) v2_27.component2());
                    int v2_29 = ((java.util.List) v2_27.component3());
                    if ((v13_42 != null) && (!v13_42.isEmpty())) {
                        v9_41.f().addAll(v13_42);
                        int v4_43 = com.yunke.helper.script.Script.a.n();
                        com.yunke.common.net.request.TaskCompleteBody v0_76 = com.yunke.util.GsonUtils.a.d(v2_29);
                        v19_3 = "找到了知道了";
                        java.util.ArrayList v12_17 = new StringBuilder();
                        v20_2 = "我知道了";
                        v12_17.append("第一次返回标签列表");
                        v12_17.append(v0_76);
                        com.yunke.util.j.a(v4_43, v12_17.toString());
                        v8_1.a = v11_49;
                        v8_1.b = v1_0;
                        v8_1.c = v9_41;
                        v8_1.d = v10_29;
                        v8_1.e = v6_38;
                        v8_1.f = v13_42;
                        v8_1.g = v14_41;
                        v8_1.h = v2_29;
                        v8_1.o = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v8_1) != v3_5) {
                            v1_112 = v2_29;
                            v4_33 = v14_41;
                            v14_35 = v11_49;
                            v11_43 = v9_41;
                            v9_34 = v6_38;
                            v6_30 = v13_42;
                            v13_36 = v1_0;
                            if (!v13_36.isBdCreate()) {
                                v8_1.a = v14_35;
                                v8_1.b = v13_36;
                                v8_1.c = v11_43;
                                v8_1.d = v10_29;
                                v8_1.e = v9_34;
                                v8_1.f = v6_30;
                                v8_1.g = v4_33;
                                v8_1.h = v1_112;
                                v8_1.o = 5;
                                v2_24 = v1_112;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v8_1) != v3_5) {
                                    v15_16 = v20_2;
                                    java.util.ArrayList v12_28 = com.yunke.rpa.api.By.a.q("TextView").n0(v15_16);
                                    v8_1.a = v14_35;
                                    v8_1.b = v13_36;
                                    v8_1.c = v11_43;
                                    v8_1.d = v10_29;
                                    v8_1.e = v9_34;
                                    v8_1.f = v6_30;
                                    v8_1.g = v4_33;
                                    v8_1.h = v2_24;
                                    v8_1.o = 6;
                                    java.util.ArrayList v12_29 = v12_28.l0(1500, v8_1);
                                    if (v12_29 != v3_5) {
                                        v1_108 = v2_24;
                                        v2_8 = v12_29;
                                        int v11_55 = v6_30;
                                        v6_0 = v14_35;
                                        v14_31 = v11_43;
                                        com.yunke.common.net.request.TaskCompleteBody v0_92 = v4_33;
                                        int v4_45 = v13_36;
                                        v12_1 = v9_34;
                                        Object v13_45 = v10_29;
                                        int v2_33 = ((com.yunke.rpa.uni.UiObject) v2_8);
                                        if (v2_33 == 0) {
                                            v0_53 = "TextView";
                                            v1_29 = "";
                                            v11_0 = v19_3;
                                            v10_26 = v13_45;
                                            v4_28 = v0_92;
                                            v5_0 = v11_55;
                                            v13_2 = v4_45;
                                            v2_23 = v1_108;
                                            v8_1.a = v6_0;
                                            v8_1.b = v13_2;
                                            v8_1.c = v14_31;
                                            v8_1.d = v10_26;
                                            v8_1.e = v12_1;
                                            v8_1.f = v5_0;
                                            v8_1.g = v4_28;
                                            v8_1.h = v2_23;
                                            v8_1.o = 9;
                                            v7_2 = v6_0.g(v8_1);
                                            if (v7_2 != v3_5) {
                                                v9_0 = v10_26;
                                                v10_0 = v14_31;
                                                v14_0 = v6_0;
                                                v6_2 = v5_0;
                                                if (((Boolean) v7_2).booleanValue()) {
                                                    v8_1.a = v14_0;
                                                    v8_1.b = v13_2;
                                                    v8_1.c = v10_0;
                                                    v8_1.d = v9_0;
                                                    v8_1.e = v12_1;
                                                    v8_1.f = v4_28;
                                                    v8_1.g = v2_23;
                                                    v8_1.h = 0;
                                                    v8_1.o = 10;
                                                    v5_4 = v14_0.k(v13_2, v6_2, v10_0, v8_1);
                                                    if (v5_4 != v3_5) {
                                                        v6_4 = v12_1;
                                                        int v2_5;
                                                        boolean v5_5 = ((kotlin.Pair) v5_4);
                                                        ((Boolean) v5_5.component1()).getClass();
                                                        boolean v5_8 = ((Number) v5_5.component2()).intValue();
                                                        v10_0.f().clear();
                                                        int v7_8 = com.yunke.helper.script.Script.a.n();
                                                        java.util.ArrayList v12_3 = v10_0.f().size();
                                                        int v35_1 = v2_23;
                                                        int v2_1 = new StringBuilder();
                                                        java.util.List v37_1 = v4_28;
                                                        v2_1.append("群名修改状态：");
                                                        v2_1.append(v5_8);
                                                        v2_1.append("-----session.logs===");
                                                        v2_1.append(v12_3);
                                                        com.yunke.util.j.a(v7_8, v2_1.toString());
                                                        if ((v5_8 != 1) || (android.text.TextUtils.isEmpty(v13_2.getNickname()))) {
                                                            v2_5 = "群聊";
                                                        } else {
                                                            v2_5 = v13_2.getNickname();
                                                        }
                                                        int v4_4 = android.text.TextUtils.isEmpty(v13_2.getJoinNotice());
                                                        boolean v5_9 = (v4_4 ^ 1);
                                                        if (v4_4 == 0) {
                                                            kotlin.collections.CollectionsKt.minus(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.b, v6_4);
                                                            v6_4.clear();
                                                            v6_4.addAll(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.b);
                                                        }
                                                        v7_9 = v5_9;
                                                        v12_5 = v10_0;
                                                        v19_0 = v11_0;
                                                        v11_3 = 1;
                                                        v5_10 = new java.util.ArrayList();
                                                        v10_3 = v9_0;
                                                        v4_9 = v2_5;
                                                        v9_3 = v8_1;
                                                        v2_6 = v35_1;
                                                        v8_0 = v6_4;
                                                        v6_5 = v37_1;
                                                        v5_10.clear();
                                                        v20_0 = v15_16;
                                                        v16_1 = v0_53;
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "进入循环，选择标签");
                                                        v5_10.addAll(v2_6);
                                                        v9_3.a = v14_0;
                                                        v9_3.b = v13_2;
                                                        v9_3.c = v12_5;
                                                        v9_3.d = v10_3;
                                                        v9_3.e = v8_0;
                                                        v9_3.f = v2_6;
                                                        v9_3.g = v4_9;
                                                        v9_3.h = v6_5;
                                                        v9_3.i = v5_10;
                                                        v9_3.j = 0;
                                                        v9_3.k = v7_9;
                                                        v9_3.l = v11_3;
                                                        v9_3.o = 11;
                                                        v0_4 = v4_9;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v9_3) != v3_5) {
                                                            v4_0 = v7_9;
                                                            v5_11 = v10_3;
                                                            v10_4 = v2_6;
                                                            v2_7 = v8_0;
                                                            v8_1 = v9_3;
                                                            v9_4 = v6_5;
                                                            v6_3 = v5_10;
                                                            if ((v4_0 != 0) && (v11_3 == 0)) {
                                                                v7_10 = p36;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, p36);
                                                                v8_1.a = v14_0;
                                                                v8_1.b = v13_2;
                                                                v8_1.c = v12_5;
                                                                v8_1.d = v5_11;
                                                                v8_1.e = v2_7;
                                                                v8_1.f = v10_4;
                                                                v8_1.g = v0_4;
                                                                v8_1.h = v9_4;
                                                                v8_1.i = v6_3;
                                                                v8_1.k = v4_0;
                                                                v8_1.o = 16;
                                                                int v11_5 = v14_0.f(v0_4, v8_1);
                                                                if (v11_5 != v3_5) {
                                                                    v11_6 = v2_7;
                                                                    v2_8 = v11_5;
                                                                    if (((Boolean) v2_8).booleanValue()) {
                                                                        v10_5 = v0_4;
                                                                        v0_5 = v11_6;
                                                                        v11_7 = v10_4;
                                                                        v18_1 = v1_29;
                                                                        v1_4 = v14_0;
                                                                        v15_2 = v16_1;
                                                                        v2_12 = v19_0;
                                                                        v14_3 = v5_11;
                                                                        v8_1.a = v1_4;
                                                                        v8_1.b = v13_2;
                                                                        v8_1.c = v12_5;
                                                                        v8_1.d = v14_3;
                                                                        v8_1.e = v0_5;
                                                                        v8_1.f = v11_7;
                                                                        v8_1.g = v10_5;
                                                                        v8_1.h = v9_4;
                                                                        v8_1.i = v6_3;
                                                                        v8_1.k = v4_0;
                                                                        v8_1.l = 0;
                                                                        v8_1.o = 17;
                                                                        v5_15 = v1_4;
                                                                        v19_0 = v2_12;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v8_1) != v3_5) {
                                                                            v0_22 = v14_3;
                                                                            v14_5 = v0_5;
                                                                            v2_15 = 0;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_5, v7_10);
                                                                            v8_1.a = v5_15;
                                                                            v8_1.b = v13_2;
                                                                            v8_1.c = v12_5;
                                                                            v8_1.d = v0_22;
                                                                            v8_1.e = v14_5;
                                                                            v8_1.f = v11_7;
                                                                            v8_1.g = v10_5;
                                                                            v8_1.h = v9_4;
                                                                            v8_1.i = v6_3;
                                                                            v8_1.k = v4_0;
                                                                            v8_1.l = v2_15;
                                                                            int v21_1 = v0_22;
                                                                            v8_1.o = 18;
                                                                            int v1_15 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.M(v10_5, 1, v8_1);
                                                                            if (v1_15 != v3_5) {
                                                                                v0_25 = v1_15;
                                                                                v1_16 = v5_15;
                                                                                v5_16 = v21_1;
                                                                                com.yunke.common.net.request.TaskCompleteBody v0_26 = ((kotlin.Pair) v0_25);
                                                                                com.yunke.common.net.request.TaskCompleteBody v0_28 = ((String) v0_26.component1());
                                                                                ((Number) v0_26.component2()).intValue();
                                                                                if (v0_28 == null) {
                                                                                    String v32_0 = v3_5;
                                                                                    p36 = v7_10;
                                                                                    v21_0 = v15_2;
                                                                                    v8_1.a = v1_16;
                                                                                    v8_1.b = v13_2;
                                                                                    v8_1.c = v12_5;
                                                                                    v8_1.d = v5_16;
                                                                                    v8_1.e = v14_5;
                                                                                    v8_1.f = v11_7;
                                                                                    v8_1.g = v10_5;
                                                                                    v8_1.h = v9_4;
                                                                                    v8_1.i = v6_3;
                                                                                    v8_1.k = v4_0;
                                                                                    v8_1.l = v2_15;
                                                                                    v8_1.o = 19;
                                                                                    v0_30 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.a.d("添加", v8_1);
                                                                                    v3_5 = v32_0;
                                                                                    if (v0_30 != v3_5) {
                                                                                        com.yunke.common.net.request.TaskCompleteBody v0_31 = ((String) v0_30);
                                                                                        if (v0_31 == null) {
                                                                                            v8_1.a = v1_16;
                                                                                            v8_1.b = v13_2;
                                                                                            v8_1.c = v12_5;
                                                                                            v8_1.d = v5_16;
                                                                                            v8_1.e = v14_5;
                                                                                            v8_1.f = v11_7;
                                                                                            v8_1.g = v10_5;
                                                                                            v8_1.h = v6_3;
                                                                                            v8_1.i = 0;
                                                                                            v8_1.k = v4_0;
                                                                                            v8_1.l = v2_15;
                                                                                            v8_1.o = 20;
                                                                                            v7_12 = v1_16.i(v13_2, 1, v6_3, v8_1);
                                                                                            if (v7_12 != v3_5) {
                                                                                                v9_6 = v5_16;
                                                                                                v5_17 = v4_0;
                                                                                                v4_12 = v2_15;
                                                                                                v2_16 = v1_16;
                                                                                                v1_18 = v12_5;
                                                                                                int v7_13 = ((kotlin.Triple) v7_12);
                                                                                                java.util.ArrayList v12_8 = ((java.util.List) v7_13.component1());
                                                                                                Object v15_5 = ((String) v7_13.component2());
                                                                                                int v7_15 = ((java.util.List) v7_13.component3());
                                                                                                if (v12_8 != null) {
                                                                                                    v1_18.f().addAll(v12_8);
                                                                                                }
                                                                                                com.yunke.common.net.request.TaskCompleteBody v0_37 = com.yunke.helper.script.Script.a.n();
                                                                                                java.util.ArrayList v12_10 = com.yunke.util.GsonUtils.a.d(v7_15);
                                                                                                String v32_1 = v3_5;
                                                                                                boolean v3_7 = new StringBuilder();
                                                                                                int v22_0 = v4_12;
                                                                                                v3_7.append("第二次返回标签列表");
                                                                                                v3_7.append(v12_10);
                                                                                                com.yunke.util.j.a(v0_37, v3_7.toString());
                                                                                                v6_3.clear();
                                                                                                v6_3.addAll(v7_15);
                                                                                                v8_1.a = v2_16;
                                                                                                v8_1.b = v13_2;
                                                                                                v8_1.c = v1_18;
                                                                                                v8_1.d = v9_6;
                                                                                                v8_1.e = v14_5;
                                                                                                v8_1.f = v11_7;
                                                                                                v8_1.g = v10_5;
                                                                                                v8_1.h = v15_5;
                                                                                                v8_1.i = v6_3;
                                                                                                v8_1.k = v5_17;
                                                                                                v3_9 = v22_0;
                                                                                                v8_1.l = v3_9;
                                                                                                v8_1.o = 21;
                                                                                                v7_11 = v32_1;
                                                                                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.s0(v8_1) != v7_11) {
                                                                                                    v4_0 = v5_17;
                                                                                                    v0_40 = v9_6;
                                                                                                    v9_4 = v15_5;
                                                                                                    v5_16 = v0_40;
                                                                                                    v12_5 = v1_18;
                                                                                                    v1_16 = v2_16;
                                                                                                    v2_15 = v3_9;
                                                                                                    v12_5.e().setGroupOperateLogs(v12_5.f());
                                                                                                    boolean v3_12 = v12_5.e();
                                                                                                    v8_1.a = v1_16;
                                                                                                    v8_1.b = v13_2;
                                                                                                    v8_1.c = v12_5;
                                                                                                    v8_1.d = v5_16;
                                                                                                    v8_1.e = v14_5;
                                                                                                    v8_1.f = v11_7;
                                                                                                    v8_1.g = v10_5;
                                                                                                    v8_1.h = v9_4;
                                                                                                    v8_1.i = v6_3;
                                                                                                    v8_1.k = v4_0;
                                                                                                    v8_1.l = v2_15;
                                                                                                    v8_1.o = 22;
                                                                                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.d0(v3_12, v8_1) != v7_11) {
                                                                                                        v10_6 = v9_4;
                                                                                                        v9_5 = v11_7;
                                                                                                        v11_15 = v10_5;
                                                                                                        v0_17 = v1_16;
                                                                                                        v1_14 = v12_5;
                                                                                                        v3_2 = v14_5;
                                                                                                        v14_2 = v5_16;
                                                                                                        v1_14.f().clear();
                                                                                                        boolean v5_19 = com.yunke.helper.script.Script.a;
                                                                                                        java.util.ArrayList v12_11 = v5_19.n();
                                                                                                        Object v15_12 = v1_14.f().size();
                                                                                                        int v35_7 = v5_19;
                                                                                                        boolean v5_21 = new StringBuilder();
                                                                                                        String v32_3 = v7_11;
                                                                                                        v5_21.append("session.logs==");
                                                                                                        v5_21.append(v15_12);
                                                                                                        com.yunke.util.j.a(v12_11, v5_21.toString());
                                                                                                        if (v4_0 != 0) {
                                                                                                            boolean v5_24 = kotlin.collections.CollectionsKt.minus(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.b, v3_2);
                                                                                                            java.util.ArrayList v12_12 = v35_7.n();
                                                                                                            int v7_20 = v13_2.getJoinNotice();
                                                                                                            int v35_9 = v5_24;
                                                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_20, "firstGroup.joinNotice");
                                                                                                            v8_1.a = v0_17;
                                                                                                            v8_1.b = v13_2;
                                                                                                            v8_1.c = v1_14;
                                                                                                            v8_1.d = v14_2;
                                                                                                            v8_1.e = v3_2;
                                                                                                            v8_1.f = v9_5;
                                                                                                            v8_1.g = v11_15;
                                                                                                            v8_1.h = v10_6;
                                                                                                            v8_1.i = v6_3;
                                                                                                            v8_1.j = v12_12;
                                                                                                            v8_1.k = v4_0;
                                                                                                            v8_1.l = v2_15;
                                                                                                            v8_1.o = 24;
                                                                                                            v5_28 = com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a.z(v7_20, v35_9, v8_1);
                                                                                                            v7_11 = v32_3;
                                                                                                            if (v5_28 != v7_11) {
                                                                                                                v2_17 = v1_14;
                                                                                                                v1_23 = v14_2;
                                                                                                                v14_8 = v3_2;
                                                                                                                v3_13 = v2_15;
                                                                                                                v12_13 = v6_3;
                                                                                                                v6_7 = v12_12;
                                                                                                                Object v15_15 = new StringBuilder();
                                                                                                                int v35_10 = v0_17;
                                                                                                                v15_15.append("群发助手=");
                                                                                                                v15_15.append(v5_28);
                                                                                                                com.yunke.util.j.a(v6_7, v15_15.toString());
                                                                                                                v14_8.clear();
                                                                                                                v14_8.addAll(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.b);
                                                                                                                v0_50 = v4_0;
                                                                                                                v6_5 = v10_6;
                                                                                                                v4_9 = v11_15;
                                                                                                                v5_10 = v12_13;
                                                                                                                v10_3 = v1_23;
                                                                                                                v12_5 = v2_17;
                                                                                                                v11_3 = v3_13;
                                                                                                                v2_6 = v9_5;
                                                                                                                v9_3 = v8_1;
                                                                                                                v8_0 = v14_8;
                                                                                                                v14_0 = v35_10;
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(v6_5, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.d)) {
                                                                                                                    v3_5 = v7_11;
                                                                                                                    v1_29 = v18_1;
                                                                                                                    v15_16 = v20_0;
                                                                                                                    v7_9 = v0_50;
                                                                                                                    v0_53 = v21_0;
                                                                                                                } else {
                                                                                                                    return new kotlin.Triple(v10_3, v6_5, v5_10);
                                                                                                                }
                                                                                                            } else {
                                                                                                            }
                                                                                                        } else {
                                                                                                            v8_1.a = v0_17;
                                                                                                            v8_1.b = v13_2;
                                                                                                            v8_1.c = v1_14;
                                                                                                            v8_1.d = v14_2;
                                                                                                            v8_1.e = v3_2;
                                                                                                            v8_1.f = v9_5;
                                                                                                            v8_1.g = v11_15;
                                                                                                            v8_1.h = v10_6;
                                                                                                            v8_1.i = v6_3;
                                                                                                            v8_1.k = v4_0;
                                                                                                            v8_1.l = v2_15;
                                                                                                            v8_1.o = 23;
                                                                                                            v7_11 = v32_3;
                                                                                                            if (v0_17.g(v8_1) != v7_11) {
                                                                                                                v1_26 = v0_17;
                                                                                                                v0_52 = v1_14;
                                                                                                                v11_17 = v9_5;
                                                                                                                v9_9 = v10_6;
                                                                                                                v10_8 = v11_15;
                                                                                                                v11_3 = v2_15;
                                                                                                                v2_6 = v11_17;
                                                                                                                v12_5 = v0_52;
                                                                                                                v0_50 = v4_0;
                                                                                                                v5_10 = v6_3;
                                                                                                                v6_5 = v9_9;
                                                                                                                v4_9 = v10_8;
                                                                                                                v10_3 = v14_2;
                                                                                                                v14_0 = v1_26;
                                                                                                                v9_3 = v8_1;
                                                                                                                v8_0 = v3_2;
                                                                                                            } else {
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                    }
                                                                                                } else {
                                                                                                }
                                                                                            } else {
                                                                                                v7_11 = v3_5;
                                                                                            }
                                                                                        } else {
                                                                                            int v7_17 = com.yunke.helper.script.Script.a.n();
                                                                                            Object v15_7 = new StringBuilder();
                                                                                            int v35_6 = v9_4;
                                                                                            v15_7.append("再次添加------群成员管理失败---");
                                                                                            v15_7.append(v0_31);
                                                                                            com.yunke.util.j.c(v7_17, v15_7.toString());
                                                                                            v9_4 = v35_6;
                                                                                            v7_11 = v3_5;
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    p36 = v7_10;
                                                                                    int v7_18 = com.yunke.helper.script.Script.a.n();
                                                                                    v21_0 = v15_2;
                                                                                    Object v15_9 = new StringBuilder();
                                                                                    String v32_2 = v3_5;
                                                                                    v15_9.append("再次添加---点击群聊顶部更多失败---");
                                                                                    v15_9.append(v0_28);
                                                                                    com.yunke.util.j.c(v7_18, v15_9.toString());
                                                                                    v7_11 = v32_2;
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        return new kotlin.Triple(v5_11, v1_29, v10_4);
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                v7_10 = p36;
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "第一批不走群发送");
                                                                v15_2 = v16_1;
                                                                v18_1 = v1_29;
                                                                int v11_12 = com.yunke.rpa.api.By.a.q(v15_2).n0(v20_0);
                                                                v8_1.a = v14_0;
                                                                v8_1.b = v13_2;
                                                                v8_1.c = v12_5;
                                                                v8_1.d = v5_11;
                                                                v8_1.e = v2_7;
                                                                v8_1.f = v10_4;
                                                                v8_1.g = v0_4;
                                                                v8_1.h = v9_4;
                                                                v8_1.i = v6_3;
                                                                v8_1.k = v4_0;
                                                                boolean v16_2 = v0_4;
                                                                v8_1.o = 12;
                                                                int v11_13 = v11_12.l0(1500, v8_1);
                                                                if (v11_13 != v3_5) {
                                                                    v11_14 = v2_7;
                                                                    v2_8 = v11_13;
                                                                    v0_11 = v12_5;
                                                                    v12_6 = v5_11;
                                                                    v5_12 = v16_2;
                                                                    int v24_1 = ((com.yunke.rpa.uni.UiObject) v2_8);
                                                                    if (v24_1 == 0) {
                                                                        v2_12 = v19_0;
                                                                        v1_4 = v14_0;
                                                                        v14_4 = v0_11;
                                                                        v8_1.a = v1_4;
                                                                        v8_1.b = v13_2;
                                                                        v8_1.c = v14_4;
                                                                        v8_1.d = v12_6;
                                                                        v8_1.e = v11_14;
                                                                        v8_1.f = v10_4;
                                                                        v8_1.g = v5_12;
                                                                        v8_1.h = v9_4;
                                                                        v8_1.i = v6_3;
                                                                        v8_1.k = v4_0;
                                                                        v8_1.o = 15;
                                                                        if (v1_4.g(v8_1) != v3_5) {
                                                                            v14_3 = v12_6;
                                                                            v12_5 = v14_4;
                                                                            v0_5 = v11_14;
                                                                            v11_7 = v10_4;
                                                                            v10_5 = v5_12;
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        v8_1.a = v14_0;
                                                                        v8_1.b = v13_2;
                                                                        v8_1.c = v0_11;
                                                                        v8_1.d = v12_6;
                                                                        v8_1.e = v11_14;
                                                                        v8_1.f = v10_4;
                                                                        v8_1.g = v5_12;
                                                                        v8_1.h = v9_4;
                                                                        v8_1.i = v6_3;
                                                                        v8_1.k = v4_0;
                                                                        v8_1.o = 13;
                                                                        String v28_0 = v8_1;
                                                                        if (com.yunke.rpa.uni.UiObject.C(v24_1, 0, 1, 0, v28_0, 4, 0) != v3_5) {
                                                                            v1_12 = v14_0;
                                                                            v8_1 = v28_0;
                                                                            v14_4 = v0_11;
                                                                            v8_1.a = v1_12;
                                                                            v8_1.b = v13_2;
                                                                            v8_1.c = v14_4;
                                                                            v8_1.d = v12_6;
                                                                            v8_1.e = v11_14;
                                                                            v8_1.f = v10_4;
                                                                            v8_1.g = v5_12;
                                                                            v8_1.h = v9_4;
                                                                            v8_1.i = v6_3;
                                                                            v8_1.k = v4_0;
                                                                            v8_1.o = 14;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v8_1) != v3_5) {
                                                                                v1_4 = v1_12;
                                                                                v2_12 = v19_0;
                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v2_12);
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
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "返回首页失败");
                                                    return new kotlin.Triple(v9_0, v1_29, v2_23);
                                                }
                                            } else {
                                            }
                                        } else {
                                            v8_1.a = v6_0;
                                            v8_1.b = v4_45;
                                            v8_1.c = v14_31;
                                            v8_1.d = v13_45;
                                            v8_1.e = v12_1;
                                            v8_1.f = v11_55;
                                            v8_1.g = v0_92;
                                            v8_1.h = v1_108;
                                            v8_1.o = 7;
                                            v1_29 = "";
                                            v0_53 = "TextView";
                                            v11_41 = 1000;
                                            if (com.yunke.rpa.uni.UiObject.C(v2_33, 0, 1, 0, v8_1, 4, 0) != v3_5) {
                                                v10_26 = v13_45;
                                                v4_28 = v0_92;
                                                v6_27 = v11_55;
                                                v9_31 = v12_1;
                                                v5_33 = v6_0;
                                                v13_2 = v4_45;
                                                v2_23 = v1_108;
                                                v8_1.a = v5_33;
                                                v8_1.b = v13_2;
                                                v8_1.c = v14_31;
                                                v8_1.d = v10_26;
                                                v8_1.e = v9_31;
                                                v8_1.f = v6_27;
                                                v8_1.g = v4_28;
                                                v8_1.h = v2_23;
                                                v8_1.o = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(v11_41, v8_1) != v3_5) {
                                                    v11_0 = v19_3;
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v11_0);
                                                    v6_0 = v5_33;
                                                    v5_0 = v6_27;
                                                    v12_1 = v9_31;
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
                                Object v15_20;
                                com.yunke.common.net.request.TaskCompleteBody v0_81 = v11_43.f();
                                int v2_31 = new com.yunke.common.net.request.GroupOperateLogsBody();
                                v2_31.setOperateObjectType(1);
                                if (!android.text.TextUtils.isEmpty(v13_36.getNickname())) {
                                    v15_20 = v13_36.getNickname();
                                } else {
                                    v15_20 = "";
                                }
                                v2_31.setNickname(v15_20);
                                v2_31.setAddMemberStatus(1);
                                v0_81.add(0, v2_31);
                                v8_1.a = v14_35;
                                v8_1.b = v13_36;
                                v8_1.c = v11_43;
                                v8_1.d = v10_29;
                                v8_1.e = v9_34;
                                v8_1.f = v6_30;
                                v8_1.g = v4_33;
                                v8_1.h = v1_112;
                                v8_1.o = 4;
                                v2_8 = v14_35.u(v11_43, 1, v8_1);
                                if (v2_8 != v3_5) {
                                    int v2_32 = ((String) v2_8);
                                    if (!android.text.TextUtils.isEmpty(v2_32)) {
                                        v13_36.setParentIdStr(v2_32);
                                        v13_36.setBdCreate(0);
                                        v11_43.f().clear();
                                        com.yunke.common.net.request.TaskCompleteBody v0_86 = com.yunke.helper.script.Script.a.n();
                                        Object v15_22 = v11_43.f().size();
                                        java.util.ArrayList v12_24 = new StringBuilder();
                                        int v18_15 = v1_112;
                                        v12_24.append("parentIdStr===");
                                        v12_24.append(v2_32);
                                        v12_24.append("---session.logs===");
                                        v12_24.append(v15_22);
                                        com.yunke.util.j.a(v0_86, v12_24.toString());
                                        v1_112 = v18_15;
                                    } else {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "网络获取失败");
                                        return new kotlin.Triple(v10_29, "", v1_112);
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        java.util.ArrayList v12_14 = v1_0;
                        v7_11 = v3_5;
                        com.yunke.common.net.request.TaskCompleteBody v0_65 = com.yunke.helper.script.Script.a.n();
                        int v1_31 = new StringBuilder();
                        v1_31.append("---新建群聊选择好友失败---");
                        v1_31.append(v14_41);
                        com.yunke.util.j.c(v0_65, v1_31.toString());
                        v9_41.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.o(v11_49, v12_14.getId(), 2, 3, 0, 0, 0, 0, 0, v12_14.getParentIdStr(), v12_14.getNickname(), 248, 0));
                        v8_1.a = v10_29;
                        v8_1.b = v4_39;
                        v8_1.c = 0;
                        v8_1.d = 0;
                        v8_1.e = 0;
                        v8_1.f = 0;
                        v8_1.o = 2;
                        if (v11_49.t(v9_41, v8_1) != v7_11) {
                            v1_34 = v4_39;
                            v3_15 = v10_29;
                            return new kotlin.Triple(v3_15, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.e, v1_34);
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                int v1_117 = ((java.util.List) v8_1.f);
                v4_39 = ((java.util.List) v8_1.e);
                int v6_37 = ((java.util.List) v8_1.d);
                v9_41 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                java.util.List v10_35 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v11_49 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v6_38 = v1_117;
                v1_0 = v10_35;
                v10_29 = v6_37;
                break;
            case 2:
                v1_34 = ((java.util.List) v8_1.b);
                v3_15 = ((java.util.List) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                return new kotlin.Triple(v3_15, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.e, v1_34);
            case 3:
                v1_112 = ((java.util.List) v8_1.h);
                v4_33 = ((String) v8_1.g);
                java.util.List v9_38 = ((java.util.List) v8_1.f);
                java.util.List v10_33 = ((java.util.List) v8_1.e);
                int v11_47 = ((java.util.List) v8_1.d);
                Object v13_40 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v14_39 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v6_34 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v14_35 = v6_34;
                v6_30 = v9_38;
                v9_34 = v10_33;
                v10_29 = v11_47;
                v11_43 = v13_40;
                v13_36 = v14_39;
                v19_3 = "找到了知道了";
                v20_2 = "我知道了";
                break;
            case 4:
                v1_112 = ((java.util.List) v8_1.h);
                v4_33 = ((String) v8_1.g);
                v6_30 = ((java.util.List) v8_1.f);
                v9_34 = ((java.util.List) v8_1.e);
                v10_29 = ((java.util.List) v8_1.d);
                v11_43 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                v13_36 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v14_35 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v19_3 = "找到了知道了";
                v20_2 = "我知道了";
                break;
            case 5:
                int v1_110 = ((java.util.List) v8_1.h);
                v4_33 = ((String) v8_1.g);
                v6_30 = ((java.util.List) v8_1.f);
                v9_34 = ((java.util.List) v8_1.e);
                v10_29 = ((java.util.List) v8_1.d);
                v11_43 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                v13_36 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v14_35 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v2_24 = v1_110;
                v19_3 = "找到了知道了";
                v20_2 = "我知道了";
                break;
            case 6:
                v1_108 = ((java.util.List) v8_1.h);
                v4_33 = ((String) v8_1.g);
                v6_30 = ((java.util.List) v8_1.f);
                v9_34 = ((java.util.List) v8_1.e);
                v10_29 = ((java.util.List) v8_1.d);
                v11_43 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                v13_36 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v14_35 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v19_3 = "找到了知道了";
                break;
            case 7:
                int v1_106 = ((java.util.List) v8_1.h);
                v4_28 = ((String) v8_1.g);
                v6_27 = ((java.util.List) v8_1.f);
                v9_31 = ((java.util.List) v8_1.e);
                v10_26 = ((java.util.List) v8_1.d);
                int v11_40 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                v13_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v14_33 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v2_23 = v1_106;
                v0_53 = "TextView";
                v1_29 = "";
                v19_3 = "找到了知道了";
                v5_33 = v14_33;
                v14_31 = v11_40;
                v11_41 = 1000;
                break;
            case 8:
                int v1_104 = ((java.util.List) v8_1.h);
                v4_28 = ((String) v8_1.g);
                v6_27 = ((java.util.List) v8_1.f);
                v9_31 = ((java.util.List) v8_1.e);
                v10_26 = ((java.util.List) v8_1.d);
                int v11_38 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                v13_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v14_30 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v2_23 = v1_104;
                v0_53 = "TextView";
                v1_29 = "";
                v19_3 = "找到了知道了";
                v5_33 = v14_30;
                v14_31 = v11_38;
                break;
            case 9:
                int v1_102 = ((java.util.List) v8_1.h);
                v4_28 = ((String) v8_1.g);
                v6_2 = ((java.util.List) v8_1.f);
                java.util.List v9_29 = ((java.util.List) v8_1.e);
                java.util.List v10_24 = ((java.util.List) v8_1.d);
                int v11_36 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                v13_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v14_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v2_23 = v1_102;
                v1_29 = "";
                v7_2 = v2_8;
                v12_1 = v9_29;
                v9_0 = v10_24;
                v10_0 = v11_36;
                v11_0 = "找到了知道了";
                v0_53 = "TextView";
                break;
            case 10:
                int v1_100 = ((java.util.List) v8_1.g);
                v4_28 = ((String) v8_1.f);
                v6_4 = ((java.util.List) v8_1.e);
                v9_0 = ((java.util.List) v8_1.d);
                v10_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v11_34 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                Object v13_31 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v0_53 = "TextView";
                v14_0 = v13_31;
                v5_4 = v2_8;
                v13_2 = v11_34;
                v11_0 = "找到了知道了";
                v2_23 = v1_100;
                v1_29 = "";
                break;
            case 11:
                v4_0 = v8_1.k;
                v6_3 = ((java.util.List) v8_1.i);
                v9_4 = ((String) v8_1.h);
                java.util.List v10_21 = ((String) v8_1.g);
                int v11_32 = ((java.util.List) v8_1.f);
                Object v13_29 = ((java.util.List) v8_1.e);
                int v14_27 = ((java.util.List) v8_1.d);
                int v18_13 = v8_1.l;
                int v35_21 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                java.util.List v37_8 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_96 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v16_1 = "TextView";
                v0_4 = v10_21;
                v10_4 = v11_32;
                v19_0 = "找到了知道了";
                v2_7 = v13_29;
                v5_11 = v14_27;
                v20_0 = "我知道了";
                v11_3 = v18_13;
                v12_5 = v35_21;
                v13_2 = v37_8;
                v14_0 = v1_96;
                v1_29 = "";
                break;
            case 12:
                int v4_26 = ((java.util.List) v8_1.i);
                int v6_22 = ((String) v8_1.h);
                java.util.List v9_25 = ((String) v8_1.g);
                v10_4 = ((java.util.List) v8_1.f);
                v11_14 = ((java.util.List) v8_1.e);
                Object v13_27 = ((java.util.List) v8_1.d);
                int v14_25 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v18_11 = v8_1.k;
                int v35_20 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_87 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v19_0 = "找到了知道了";
                v12_6 = v13_27;
                v0_11 = v14_25;
                v20_0 = "我知道了";
                v13_2 = v35_20;
                v14_0 = v1_87;
                v15_2 = "TextView";
                v5_12 = v9_25;
                v9_4 = v6_22;
                v6_3 = v4_26;
                v4_0 = v18_11;
                v18_1 = "";
                v7_10 = "groupName";
                break;
            case 13:
                int v4_24 = ((java.util.List) v8_1.i);
                int v6_20 = ((String) v8_1.h);
                java.util.List v9_23 = ((String) v8_1.g);
                v10_4 = ((java.util.List) v8_1.f);
                v11_14 = ((java.util.List) v8_1.e);
                Object v13_25 = ((java.util.List) v8_1.d);
                v14_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v18_10 = v8_1.k;
                int v35_19 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v19_0 = "找到了知道了";
                v12_6 = v13_25;
                v20_0 = "我知道了";
                v13_2 = v35_19;
                v15_2 = "TextView";
                v5_12 = v9_23;
                v9_4 = v6_20;
                v6_3 = v4_24;
                v4_0 = v18_10;
                v18_1 = "";
                v7_10 = "groupName";
                break;
            case 14:
                int v4_22 = ((java.util.List) v8_1.i);
                int v6_18 = ((String) v8_1.h);
                java.util.List v9_21 = ((String) v8_1.g);
                v10_4 = ((java.util.List) v8_1.f);
                v11_14 = ((java.util.List) v8_1.e);
                Object v13_23 = ((java.util.List) v8_1.d);
                v14_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v18_9 = v8_1.k;
                int v35_17 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v19_0 = "找到了知道了";
                v12_6 = v13_23;
                v20_0 = "我知道了";
                v13_2 = v35_17;
                v15_2 = "TextView";
                v5_12 = v9_21;
                v9_4 = v6_18;
                v6_3 = v4_22;
                v4_0 = v18_9;
                v18_1 = "";
                v7_10 = "groupName";
                break;
            case 15:
                int v4_20 = ((java.util.List) v8_1.i);
                int v6_16 = ((String) v8_1.h);
                java.util.List v9_18 = ((String) v8_1.g);
                v10_4 = ((java.util.List) v8_1.f);
                v11_14 = ((java.util.List) v8_1.e);
                Object v13_21 = ((java.util.List) v8_1.d);
                v14_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v18_8 = v8_1.k;
                int v35_16 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v2_12 = "找到了知道了";
                v12_6 = v13_21;
                v20_0 = "我知道了";
                v13_2 = v35_16;
                v15_2 = "TextView";
                v5_12 = v9_18;
                v9_4 = v6_16;
                v6_3 = v4_20;
                v4_0 = v18_8;
                v18_1 = "";
                v7_10 = "groupName";
                break;
            case 16:
                int v4_18 = ((java.util.List) v8_1.i);
                int v6_14 = ((String) v8_1.h);
                java.util.List v9_16 = ((String) v8_1.g);
                v10_4 = ((java.util.List) v8_1.f);
                v11_6 = ((java.util.List) v8_1.e);
                Object v13_19 = ((java.util.List) v8_1.d);
                int v14_19 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v18_7 = v8_1.k;
                int v35_15 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_66 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v16_1 = "TextView";
                v0_4 = v9_16;
                v19_0 = "找到了知道了";
                v5_11 = v13_19;
                v12_5 = v14_19;
                v20_0 = "我知道了";
                v13_2 = v35_15;
                v14_0 = v1_66;
                v9_4 = v6_14;
                v1_29 = "";
                v7_10 = "groupName";
                v6_3 = v4_18;
                v4_0 = v18_7;
                break;
            case 17:
                v4_0 = v8_1.k;
                v6_3 = ((java.util.List) v8_1.i);
                v9_4 = ((String) v8_1.h);
                v10_5 = ((String) v8_1.g);
                v11_7 = ((java.util.List) v8_1.f);
                Object v13_15 = ((java.util.List) v8_1.e);
                int v14_17 = ((java.util.List) v8_1.d);
                int v18_6 = v8_1.l;
                int v35_14 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                java.util.List v37_6 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_61 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v19_0 = "找到了知道了";
                v0_22 = v14_17;
                v20_0 = "我知道了";
                v2_15 = v18_6;
                v12_5 = v35_14;
                v15_2 = "TextView";
                v18_1 = "";
                v14_5 = v13_15;
                v7_10 = "groupName";
                v13_2 = v37_6;
                v5_15 = v1_61;
                break;
            case 18:
                v4_0 = v8_1.k;
                v6_3 = ((java.util.List) v8_1.i);
                v9_4 = ((String) v8_1.h);
                v10_5 = ((String) v8_1.g);
                v11_7 = ((java.util.List) v8_1.f);
                Object v13_13 = ((java.util.List) v8_1.e);
                int v14_15 = ((java.util.List) v8_1.d);
                int v18_5 = v8_1.l;
                int v35_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                java.util.List v37_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_16 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v0_25 = v2_8;
                v19_0 = "找到了知道了";
                v20_0 = "我知道了";
                v2_15 = v18_5;
                v12_5 = v35_13;
                v15_2 = "TextView";
                v18_1 = "";
                v5_16 = v14_15;
                v7_10 = "groupName";
                v14_5 = v13_13;
                v13_2 = v37_5;
                break;
            case 19:
                v4_0 = v8_1.k;
                v6_3 = ((java.util.List) v8_1.i);
                v9_4 = ((String) v8_1.h);
                v10_5 = ((String) v8_1.g);
                v11_7 = ((java.util.List) v8_1.f);
                Object v13_11 = ((java.util.List) v8_1.e);
                int v14_13 = ((java.util.List) v8_1.d);
                int v18_4 = v8_1.l;
                int v35_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                java.util.List v37_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_16 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v0_30 = v2_8;
                v21_0 = "TextView";
                v19_0 = "找到了知道了";
                v5_16 = v14_13;
                v20_0 = "我知道了";
                v2_15 = v18_4;
                v12_5 = v35_12;
                v18_1 = "";
                v14_5 = v13_11;
                v13_2 = v37_4;
                break;
            case 20:
                int v4_15 = v8_1.k;
                v6_3 = ((java.util.List) v8_1.h);
                java.util.List v9_11 = ((String) v8_1.g);
                java.util.List v10_10 = ((java.util.List) v8_1.f);
                int v11_20 = ((java.util.List) v8_1.e);
                Object v13_9 = ((java.util.List) v8_1.d);
                int v14_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v18_3 = v8_1.l;
                int v35_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_41 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v21_0 = "TextView";
                v19_0 = "找到了知道了";
                v20_0 = "我知道了";
                v5_17 = v4_15;
                v4_12 = v18_3;
                v18_1 = "";
                v7_12 = v2_8;
                v2_16 = v1_41;
                v1_18 = v14_11;
                v14_5 = v11_20;
                v11_7 = v10_10;
                v10_5 = v9_11;
                v9_6 = v13_9;
                v13_2 = v35_11;
                break;
            case 21:
                v4_0 = v8_1.k;
                v6_3 = ((java.util.List) v8_1.i);
                v9_4 = ((String) v8_1.h);
                v10_5 = ((String) v8_1.g);
                v11_7 = ((java.util.List) v8_1.f);
                Object v13_4 = ((java.util.List) v8_1.e);
                int v14_7 = ((java.util.List) v8_1.d);
                int v18_2 = v8_1.l;
                int v35_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                java.util.List v37_3 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_25 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v7_11 = v3_5;
                v3_9 = v18_2;
                v18_1 = "";
                v2_16 = v1_25;
                v21_0 = "TextView";
                v19_0 = "找到了知道了";
                v0_40 = v14_7;
                v20_0 = "我知道了";
                v1_18 = v35_8;
                v14_5 = v13_4;
                v13_2 = v37_3;
                break;
            case 22:
                v4_0 = v8_1.k;
                v6_3 = ((java.util.List) v8_1.i);
                java.util.List v9_2 = ((String) v8_1.h);
                java.util.List v10_2 = ((String) v8_1.g);
                int v11_2 = ((java.util.List) v8_1.f);
                Object v13_1 = ((java.util.List) v8_1.e);
                v14_2 = ((java.util.List) v8_1.d);
                int v18_0 = v8_1.l;
                int v35_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                java.util.List v37_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v10_6 = v9_2;
                v9_5 = v11_2;
                v11_15 = v10_2;
                v0_17 = v1_9;
                v21_0 = "TextView";
                v19_0 = "找到了知道了";
                v20_0 = "我知道了";
                v2_15 = v18_0;
                v1_14 = v35_3;
                v18_1 = "";
                v7_11 = v3_5;
                v3_2 = v13_1;
                v13_2 = v37_2;
                break;
            case 23:
                v4_0 = v8_1.k;
                v6_3 = ((java.util.List) v8_1.i);
                v9_9 = ((String) v8_1.h);
                v10_8 = ((String) v8_1.g);
                v11_17 = ((java.util.List) v8_1.f);
                Object v13_44 = ((java.util.List) v8_1.e);
                v14_2 = ((java.util.List) v8_1.d);
                int v18_14 = v8_1.l;
                int v35_22 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                java.util.List v37_9 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_26 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v0_52 = v35_22;
                v21_0 = "TextView";
                v19_0 = "找到了知道了";
                v20_0 = "我知道了";
                v2_15 = v18_14;
                v18_1 = "";
                v7_11 = v3_5;
                v3_2 = v13_44;
                v13_2 = v37_9;
                break;
            case 24:
                v4_0 = v8_1.k;
                v6_7 = ((String) v8_1.j);
                Object v13_17 = ((java.util.List) v8_1.i);
                v10_6 = ((String) v8_1.h);
                v11_15 = ((String) v8_1.g);
                v9_5 = ((java.util.List) v8_1.f);
                v14_8 = ((java.util.List) v8_1.e);
                int v35_18 = v8_1.l;
                java.util.List v37_7 = ((java.util.List) v8_1.d);
                int v18_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                Object v19_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_99 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_8);
                v19_0 = "找到了知道了";
                v12_13 = v13_17;
                v13_2 = v19_2;
                v0_17 = v1_99;
                v21_0 = "TextView";
                v20_0 = "我知道了";
                v1_23 = v37_7;
                v5_28 = v2_8;
                v2_17 = v18_12;
                v18_1 = "";
                v7_11 = v3_5;
                v3_13 = v35_18;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v7_11;
    }

    public final Object s(com.yunke.common.net.entity.TaskEntity p30, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p31, kotlin.coroutines.Continuation p32)
    {
        int v1_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v2_0;
        if (!(p32 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$h)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$h(this, p32);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$h) p32);
            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$h) p32).k;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$h) p32).k = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v8_0;
        int v0_3;
        int v4_1;
        com.yunke.common.net.entity.GroupSettingEntity v9_1;
        int v0_8;
        Object v13_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript v14_1;
        int v1_2;
        java.util.ArrayList v12_1;
        int v4_3;
        kotlin.collections.ArrayDeque v11_1;
        kotlin.jvm.internal.Ref$ObjectRef v10_1;
        int v0_7 = v1_1.i;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_3 = 0;
        int v7_0 = 1;
        switch (v1_1.k) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_7);
                int v4_0 = p30.getGroups();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "taskEntity.groups");
                v11_1 = new kotlin.collections.ArrayDeque(v4_0);
                v4_1 = v1_1;
                v14_1 = v2_0;
                v8_0 = 0;
                v0_3 = p30;
                v1_2 = p31;
                if (v11_1.isEmpty()) {
                    int v0_4 = v0_3.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "taskEntity.taskKey");
                    v4_1.a = 0;
                    v4_1.b = 0;
                    v4_1.c = 0;
                    v4_1.d = 0;
                    v4_1.e = 0;
                    v4_1.f = 0;
                    v4_1.k = 7;
                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.f0(v0_4, v4_1) != v3_0) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        return v3_0;
                    }
                } else {
                    v10_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v10_1.element = new java.util.ArrayList();
                    v9_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v11_1.removeFirst());
                    v9_1.setBdCreate(v7_0);
                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.b.clear();
                    if (v8_0 == 0) {
                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.f = v7_0;
                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.c.clear();
                    }
                    java.util.ArrayList v12_5 = com.yunke.helper.script.Script.a.n();
                    Object v13_3 = com.yunke.util.GsonUtils.a.d(v9_1);
                    int v15_1 = new StringBuilder();
                    v15_1.append("---firstGroup-3-");
                    v15_1.append(v13_3);
                    com.yunke.util.j.c(v12_5, v15_1.toString());
                    v4_1.a = v14_1;
                    v4_1.b = v0_3;
                    v4_1.c = v1_2;
                    v4_1.d = v11_1;
                    v4_1.e = v10_1;
                    v4_1.f = v9_1;
                    v4_1.g = v8_0;
                    v4_1.h = v5_3;
                    v4_1.k = v7_0;
                    int v6_3 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.m(v4_1);
                    if (v6_3 != v3_0) {
                        v13_1 = v0_3;
                        v12_1 = v1_2;
                        v1_1 = v4_1;
                        v4_3 = v5_3;
                        v0_7 = v6_3;
                        v0_8 = ((String) v0_7);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v0_8);
                        if (v0_8 == 0) {
                            int v16_0 = v14_1;
                            if (v0_8 == 0) {
                                v14_1 = v16_0;
                                int v0_12 = v9_1.getMembers();
                                if ((v0_12 != 0) && (!v0_12.isEmpty())) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "firstGroup");
                                    v1_1.a = v14_1;
                                    v1_1.b = v13_1;
                                    v1_1.c = v12_1;
                                    v1_1.d = v11_1;
                                    v1_1.e = v10_1;
                                    v1_1.f = v9_1;
                                    v1_1.g = v8_0;
                                    v1_1.h = v4_3;
                                    v1_1.k = 5;
                                    v0_7 = v14_1.r(v9_1, 500, v12_1, v1_1);
                                    if (v0_7 != v3_0) {
                                        int v5_6 = v1_1;
                                        v1_2 = v12_1;
                                        int v0_17 = ((kotlin.Triple) v0_7);
                                        v0_17.component1();
                                        int v6_12 = ((String) v0_17.component2());
                                        int v0_19 = ((java.util.List) v0_17.component3());
                                        if ((android.text.TextUtils.isEmpty(v6_12)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v6_12, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.e))) {
                                            ((java.util.List) v10_1.element).clear();
                                            if (!v0_19.isEmpty()) {
                                                ((java.util.List) v10_1.element).addAll(v0_19);
                                            }
                                            if (!android.text.TextUtils.isEmpty(v6_12)) {
                                                int v0_21 = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a;
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(v6_12, v0_21.j())) {
                                                    int v4_5 = com.yunke.helper.script.Script.a.n();
                                                    int v0_22 = v0_21.j();
                                                    int v6_15 = com.yunke.util.GsonUtils.a.d(v10_1.element);
                                                    java.util.ArrayList v12_17 = v9_1.getParentIdStr();
                                                    int v15_5 = new StringBuilder();
                                                    v15_5.append("MAX_ALL_STR==");
                                                    v15_5.append(v0_22);
                                                    v15_5.append("---");
                                                    v15_5.append(v6_15);
                                                    v15_5.append("---parentIdStr==");
                                                    v15_5.append(v12_17);
                                                    com.yunke.util.j.a(v4_5, v15_5.toString());
                                                    v12_1 = v1_2;
                                                    v1_1 = v5_6;
                                                    v4_3 = 1;
                                                    v1_1.a = v14_1;
                                                    v1_1.b = v13_1;
                                                    v1_1.c = v12_1;
                                                    v1_1.d = v11_1;
                                                    v1_1.e = v10_1;
                                                    v1_1.f = v9_1;
                                                    v1_1.g = v8_0;
                                                    v1_1.h = v4_3;
                                                    v1_1.k = 6;
                                                    if (v14_1.t(v12_1, v1_1) != v3_0) {
                                                        int v5_7 = v1_1;
                                                        v1_2 = v12_1;
                                                        int v0_28 = v13_1;
                                                        if ((((java.util.Collection) v10_1.element).isEmpty()) || (v4_3 == 0)) {
                                                            v0_3 = v0_28;
                                                            v4_1 = v5_7;
                                                            v5_3 = 0;
                                                            v7_0 = 1;
                                                        } else {
                                                            int v7_5;
                                                            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.c.addAll(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.b);
                                                            int v4_8 = new com.yunke.common.net.entity.GroupSettingEntity();
                                                            int v6_21 = "";
                                                            v4_8.setParentIdStr("");
                                                            v4_8.setBdCreate(1);
                                                            if (!android.text.TextUtils.isEmpty(v9_1.getBdNickname())) {
                                                                v7_5 = v9_1.getBdNickname();
                                                            } else {
                                                                v7_5 = v9_1.getNickname();
                                                            }
                                                            v4_8.setBdNickname(v7_5);
                                                            if (v7_5 != 0) {
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_5, "groupName ?: \"\"");
                                                            } else {
                                                                v7_5 = "";
                                                            }
                                                            java.util.ArrayList v12_19 = new StringBuilder();
                                                            v12_19.append(v7_5);
                                                            v12_19.append(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.f);
                                                            v4_8.setNickname(v12_19.toString());
                                                            int v7_8 = new java.util.ArrayList();
                                                            int v8_4 = v9_1.getMembers();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "firstGroup.members");
                                                            java.util.ArrayList v12_22 = new java.util.ArrayList();
                                                            int v8_5 = v8_4.iterator();
                                                            while (v8_5.hasNext()) {
                                                                Object v13_6 = v8_5.next();
                                                                int v30_3 = v0_28;
                                                                if (((com.yunke.common.net.entity.GroupFriendsEntity) v13_6).getType() == 1) {
                                                                    v12_22.add(v13_6);
                                                                }
                                                                v0_28 = v30_3;
                                                            }
                                                            int v30_2 = v0_28;
                                                            v7_8.addAll(v12_22);
                                                            v7_8.addAll(((java.util.Collection) v10_1.element));
                                                            v4_8.setMembers(v7_8);
                                                            v4_8.setJoinNotice(v9_1.getJoinNotice());
                                                            v4_8.setOperateType(v9_1.getOperateType());
                                                            v4_8.setType(v9_1.getType());
                                                            int v0_34 = v9_1.getCreateMode();
                                                            if (v0_34 == 0) {
                                                                v0_34 = "";
                                                            }
                                                            v4_8.setCreateMode(v0_34);
                                                            int v0_35 = v9_1.getAnnouncement();
                                                            if (v0_35 != 0) {
                                                                v6_21 = v0_35;
                                                            }
                                                            v4_8.setAnnouncement(v6_21);
                                                            v4_8.setCreateCount(v9_1.getCreateCount());
                                                            v4_8.setDisband(v9_1.getDisband());
                                                            v4_8.setForbidRename(v9_1.getForbidRename());
                                                            v4_8.setForbidAddContact(v9_1.getForbidAddContact());
                                                            v11_1.add(0, v4_8);
                                                            int v0_41 = com.yunke.helper.script.Script.a.n();
                                                            int v4_10 = com.yunke.util.GsonUtils.a.d(v11_1.get(0));
                                                            int v7_11 = new StringBuilder();
                                                            v7_11.append("创建下个群");
                                                            v7_11.append(v4_10);
                                                            com.yunke.util.j.c(v0_41, v7_11.toString());
                                                            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.f = (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.f + 1);
                                                            v0_3 = v30_2;
                                                            v4_1 = v5_7;
                                                            v5_3 = 0;
                                                            v7_0 = 1;
                                                            v8_0 = 1;
                                                        }
                                                    } else {
                                                        return v3_0;
                                                    }
                                                }
                                            }
                                            v12_1 = v1_2;
                                            v1_1 = v5_6;
                                        } else {
                                            v4_1 = v5_6;
                                            v0_3 = v13_1;
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                }
                            } else {
                                int v4_13 = com.yunke.helper.script.Script.a.n();
                                int v5_9 = new StringBuilder();
                                v5_9.append("---点击顶部新建群聊失败---");
                                v5_9.append(v0_8);
                                com.yunke.util.j.c(v4_13, v5_9.toString());
                                v14_1 = v16_0;
                                v12_1.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.o(v16_0, v9_1.getId(), 3, 0, 0, 0, 0, 0, 0, v9_1.getParentIdStr(), v9_1.getNickname(), 252, 0));
                                v1_1.a = v14_1;
                                v1_1.b = v13_1;
                                v1_1.c = v12_1;
                                v1_1.d = v11_1;
                                v1_1.e = 0;
                                v1_1.f = 0;
                                v1_1.g = v8_0;
                                v1_1.k = 4;
                                if (v14_1.t(v12_1, v1_1) != v3_0) {
                                    v4_1 = v1_1;
                                    v1_2 = v12_1;
                                } else {
                                    return v3_0;
                                }
                            }
                        } else {
                            v1_1.a = v14_1;
                            v1_1.b = v13_1;
                            v1_1.c = v12_1;
                            v1_1.d = v11_1;
                            v1_1.e = v10_1;
                            v1_1.f = v9_1;
                            v1_1.g = v8_0;
                            v1_1.h = v4_3;
                            v1_1.k = 2;
                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.r0(v1_1) != v3_0) {
                                v1_1.a = v14_1;
                                v1_1.b = v13_1;
                                v1_1.c = v12_1;
                                v1_1.d = v11_1;
                                v1_1.e = v10_1;
                                v1_1.f = v9_1;
                                v1_1.g = v8_0;
                                v1_1.h = v4_3;
                                v1_1.k = 3;
                                v0_7 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.m(v1_1);
                                if (v0_7 != v3_0) {
                                    v0_8 = ((String) v0_7);
                                    int v6_9 = com.yunke.helper.script.Script.a.n();
                                    int v15_3 = new StringBuilder();
                                    v15_3.append("clickMainAddDialogError==");
                                    v15_3.append(v0_8);
                                    com.yunke.util.j.a(v6_9, v15_3.toString());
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
                v4_3 = v1_1.h;
                v8_0 = v1_1.g;
                v9_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.f);
                v10_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.e);
                v11_1 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v13_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 2:
                v4_3 = v1_1.h;
                v8_0 = v1_1.g;
                v9_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.f);
                v10_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.e);
                v11_1 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v13_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 3:
                v4_3 = v1_1.h;
                v8_0 = v1_1.g;
                v9_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.f);
                v10_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.e);
                v11_1 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v13_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 4:
                int v4_15 = v1_1.g;
                int v8_8 = ((kotlin.collections.ArrayDeque) v1_1.d);
                com.yunke.common.net.entity.GroupSettingEntity v9_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                kotlin.jvm.internal.Ref$ObjectRef v10_6 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                kotlin.collections.ArrayDeque v11_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v0_3 = v10_6;
                v14_1 = v11_5;
                v11_1 = v8_8;
                v8_0 = v4_15;
                v4_1 = v1_1;
                v1_2 = v9_9;
                break;
            case 5:
                v4_3 = v1_1.h;
                v8_0 = v1_1.g;
                v9_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.f);
                v10_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.e);
                v11_1 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v13_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 6:
                v4_3 = v1_1.h;
                v8_0 = v1_1.g;
                v9_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_1.f);
                v10_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.e);
                v11_1 = ((kotlin.collections.ArrayDeque) v1_1.d);
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                v13_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_7);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v5_3 = 0;
    }

    public final void w(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.e = p2;
        return;
    }

    public final void x(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.d = p2;
        return;
    }

    public final void y(int p1)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.f = p1;
        return;
    }

    public final Object z(com.yunke.common.net.entity.TaskEntity p9, com.yunke.repository.db.table.AppInstanceModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$l v0_2;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$l)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$l(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$l) p11);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$l) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript$l) p11).e = (v1_2 - -2147483648);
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
                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.b.clear();
                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript.c.clear();
                    String v5_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "mContext");
                    String v11_9 = com.yunke.helper.utils.AppUtils.a.k(v5_1);
                    String v5_3 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v6_2 = new StringBuilder();
                    v6_2.append("已装版本：企业微信V");
                    v6_2.append(v11_9);
                    com.yunke.util.j.a(v5_3, v6_2.toString());
                    v0_2.a = 0;
                    v0_2.b = 0;
                    v0_2.e = 3;
                    if (v10_1.s(p9, v4_5, v0_2) == v1_1) {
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
                v10_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupTwoScript) v0_2.a);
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
