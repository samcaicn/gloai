package com.yunke.helper.script.wework.weworkGroup;
public final class WeworkAddGroupThreeScript {
    public static final com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript a;
    private static java.util.List b;
    private static java.util.List c;
    private static String d;
    private static String e;
    private static String f;
    private static String g;
    private static int h;
    public static final int i;

    static WeworkAddGroupThreeScript()
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.a = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript();
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.b = new java.util.ArrayList();
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.c = new java.util.ArrayList();
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.d = "上限";
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.e = "失败,下一轮";
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.f = "到底了";
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.g = "未找到标签";
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.h = 1;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.i = 8;
        return;
    }

    private WeworkAddGroupThreeScript()
    {
        return;
    }

    public static synthetic Object D(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.C(p1, p2, p3);
    }

    public static final synthetic Object a(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, java.util.List p2, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p3, kotlin.coroutines.Continuation p4)
    {
        return p0.j(p1, p2, p3, p4);
    }

    public static final synthetic Object b(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript p0, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p1, kotlin.coroutines.Continuation p2)
    {
        return p0.u(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript p0, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.v(p1, p2, p3);
    }

    public static synthetic Object i(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript p0, com.yunke.common.net.entity.GroupSettingEntity p1, int p2, java.util.List p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.h(p1, p2, p3, p4);
    }

    private final Object j(com.yunke.common.net.entity.GroupSettingEntity p34, java.util.List p35, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p36, kotlin.coroutines.Continuation p37)
    {
        int v2_1;
        if (!(p37 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$f)) {
            v2_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$f(this, p37);
        } else {
            v2_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$f) p37);
            int v3_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$f) p37).l;
            if ((v3_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$f) p37).l = (v3_3 - -2147483648);
            }
        }
        int v12_1;
        long v13_21;
        int v2_7;
        Object v1_23;
        int v14_9;
        com.yunke.common.net.request.TaskCompleteBody v7_12;
        java.util.Collection v8_0;
        String v6_28;
        String v6_29;
        int v4_5;
        java.util.Collection v8_2;
        com.yunke.common.net.request.TaskCompleteBody v7_15;
        int v3_2;
        String v9_2;
        int v12_24;
        int v15_0;
        com.yunke.common.net.request.TaskCompleteBody v7_17;
        int v12_25;
        String v9_4;
        int v18_3;
        int v4_9;
        com.yunke.common.net.request.TaskCompleteBody v7_1;
        int v12_8;
        String v5_1;
        int v19_1;
        int v12_10;
        int v35_0;
        com.yunke.common.net.request.TaskCompleteBody v7_4;
        String v5_3;
        String v6_1;
        java.util.Collection v8_10;
        com.yunke.common.net.request.TaskCompleteBody v7_6;
        String v6_20;
        int v15_7;
        String v6_2;
        int v11_10;
        String v6_4;
        Object v1_73;
        java.util.Collection v8_13;
        int v2_4;
        int v4_17;
        com.yunke.common.net.request.TaskCompleteBody v7_10;
        int v4_0;
        String v6_6;
        Object v1_2;
        int v15_12;
        int v4_1;
        int v15_13;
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
                    String v6_17 = v7_12.g(v2_1);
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
                                                                            v8_10.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.p(v11_10, v9_11.getId(), 1, v14_9, 0, v1_73.element, v7_17.element, v18_3, v19_1, v9_11.getParentIdStr(), v9_11.getNickname(), 8, 0));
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
                                                    v15_0.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.p(v19_0, v8_0.getId(), 1, 0, 0, 0, 0, 0, 0, v8_0.getParentIdStr(), v8_0.getNickname(), 252, 0));
                                                    v2_1.a = 0;
                                                    v2_1.b = 0;
                                                    v2_1.c = 0;
                                                    v2_1.g = v6_29;
                                                    v2_1.l = 15;
                                                    if (v12_32.u(v15_0, v2_1) != v3_1) {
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
                                    v4_5.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.p(v18_2, v6_4.getId(), 1, 0, 0, 0, 0, 0, 0, v6_4.getParentIdStr(), v6_4.getNickname(), 252, 0));
                                    v2_1.a = 0;
                                    v2_1.b = 0;
                                    v2_1.c = 0;
                                    v2_1.l = 5;
                                    if (v7_27.u(v4_5, v2_1) != v3_1) {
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
                            v4_5.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.p(v18_1, v6_4.getId(), 4, 0, 0, 0, 0, 0, 0, v6_4.getParentIdStr(), v6_4.getNickname(), 252, 0));
                            v2_1.a = 0;
                            v2_1.b = 0;
                            v2_1.c = 0;
                            v2_1.l = 3;
                            if (v7_28.u(v4_5, v2_1) != v3_1) {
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
                v7_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_2 = v6_12;
                break;
            case 2:
                v35_0 = 0;
                v4_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v6_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v7_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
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
                v7_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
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
                int v12_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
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
                v15_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v4_1 = v2_1.h;
                v12_8 = v2_1.g;
                v15_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v6_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v7_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                int v4_2 = v2_1.g;
                java.util.Collection v8_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                int v12_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                int v15_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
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
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v4_0 = v2_1.g;
                java.util.Collection v8_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                int v12_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                int v15_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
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
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 14:
                v4_1 = v2_1.h;
                v6_29 = v2_1.g;
                com.yunke.common.net.request.TaskCompleteBody v7_30 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v2_1.c);
                v8_0 = ((com.yunke.common.net.entity.GroupSettingEntity) v2_1.b);
                v12_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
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
                v12_24 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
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
                v15_12 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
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
                int v12_27 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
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
                String v10_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v2_1.a);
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

    private final com.yunke.common.net.request.GroupOperateLogsBody o(int p5, int p6, int p7, int p8, int p9, int p10, int p11, int p12, String p13, String p14)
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

    static synthetic com.yunke.common.net.request.GroupOperateLogsBody p(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, String p10, String p11, int p12, Object p13)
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
        return p1.o(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    private final Object u(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$i v0_2;
        if (!(p6 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$i)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$i(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$i) p6);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$i) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$i) p6).d = (v1_2 - -2147483648);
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

    private final Object v(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p17, boolean p18, kotlin.coroutines.Continuation p19)
    {
        String v3_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession v2_0 = p17;
        if (!(p19 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$j)) {
            v3_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$j(this, p19);
        } else {
            v3_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$j) p19);
            String v4_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$j) p19).g;
            if ((v4_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$j) p19).g = (v4_3 - -2147483648);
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
                String v11_8 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$k(p17, 0);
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

    static synthetic Object w(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript p0, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.v(p1, p2, p3);
    }

    public final void A(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.d = p2;
        return;
    }

    public final void B(int p1)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.h = p1;
        return;
    }

    public final Object C(com.yunke.common.net.entity.TaskEntity p9, com.yunke.repository.db.table.AppInstanceModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$l v0_2;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$l)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$l(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$l) p11);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$l) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$l) p11).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v10_1;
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
                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.b.clear();
                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.c.clear();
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
                    if (v10_1.t(p9, v4_5, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    v0_2.a = v11_3;
                    v0_2.b = 0;
                    v0_2.e = 2;
                    if (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.a.k(p9, v0_2) != v1_1) {
                        return v11_3;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p9 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v10_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v0_2.a);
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

    public final Object d(kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$a)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$a(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$a) p18);
            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$a) p18).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$a) p18).d = (v2_2 - -2147483648);
            }
        }
        int v4_1;
        kotlin.Unit v0_5 = v1_1.b;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_1.d;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_5);
            v4_1 = 0;
            kotlin.Unit v0_14 = com.yunke.rpa.api.By.a.R0("我的客户").w0(1);
            v1_1.a = v4_1;
            v1_1.d = 1;
            v0_5 = v0_14.l0(1000, v1_1);
            if (v0_5 != v3_0) {
                if (((com.yunke.rpa.uni.UiObject) v0_5) == null) {
                    v4_1++;
                    com.yunke.rpa.api.By.a.g(0, 1);
                    v1_1.a = v4_1;
                    v1_1.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                        String v14 = v1_1;
                        com.yunke.rpa.uni.BySelector v11_3 = com.yunke.rpa.api.By.a.q("TextView").r0("标签筛选").w0(1);
                        v14.a = v4_1;
                        v14.d = 3;
                        v0_5 = com.yunke.rpa.uni.BySelector.m0(v11_3, 0, v14, 1, 0);
                        if (v0_5 != v3_0) {
                            v1_1 = v14;
                            kotlin.Unit v0_9;
                            kotlin.Unit v0_8 = ((com.yunke.rpa.uni.UiObject) v0_5);
                            com.yunke.rpa.uni.BySelector v11_1 = com.yunke.helper.script.Script.a.n();
                            if (v0_8 == null) {
                                v0_9 = 0;
                            } else {
                                v0_9 = v0_8.getText();
                            }
                            StringBuilder v12_1 = new StringBuilder();
                            v12_1.append("返回了一次");
                            v12_1.append(v4_1);
                            v12_1.append("---bq=");
                            v12_1.append(v0_9);
                            com.yunke.util.j.a(v11_1, v12_1.toString());
                            if (v4_1 < 6) {
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到我的客户");
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_5);
            } else {
                if (v4_0 == 2) {
                    v4_1 = v1_1.a;
                    kotlin.ResultKt.throwOnFailure(v0_5);
                } else {
                    if (v4_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v4_1 = v1_1.a;
                        kotlin.ResultKt.throwOnFailure(v0_5);
                    }
                }
            }
        }
        return v3_0;
    }

    public final Object e(String p10, kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$b)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$b(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$b) p11);
            StringBuilder v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$b) p11).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$b) p11).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$b v4 = v0_3;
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

    public final Object f(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$c)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$c(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$c) p14);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$c) p14).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$c) p14).f = (v1_2 - -2147483648);
            }
        }
        int v8_4;
        int v2_2;
        Boolean v14_8;
        boolean v9_2;
        int v8_2;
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

    public final Object g(kotlin.coroutines.Continuation p15)
    {
        String v0_3;
        if (!(p15 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$d)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$d(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$d) p15);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$d) p15).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$d) p15).g = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v9_2;
        int v2_3;
        boolean v10_1;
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

    public final Object h(com.yunke.common.net.entity.GroupSettingEntity p32, int p33, java.util.List p34, kotlin.coroutines.Continuation p35)
    {
        int v3_4;
        if (!(p35 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$e)) {
            v3_4 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$e(this, p35);
        } else {
            v3_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$e) p35);
            String v4_26 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$e) p35).l;
            if ((v4_26 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$e) p35).l = (v4_26 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$e v11 = v3_4;
        Object v7_10;
        String v14_8;
        Object v20_0;
        String v0_46;
        String v14_9;
        int v13_9;
        Object v20_1;
        String v4_6;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v9_12;
        int v1_13;
        Object v6_15;
        String v8_1;
        int v13_11;
        String v4_8;
        String v10_18;
        Object v5_18;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v9_32;
        Object v7_15;
        String v4_10;
        String v0_14;
        int v22_0;
        Object v6_0;
        String v8_4;
        Object v5_2;
        Object v18_1;
        int v12_0;
        Object v6_1;
        Object v5_3;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v9_17;
        int v22_2;
        String v10_4;
        int v1_19;
        int v12_2;
        String v2_13;
        String v14_0;
        Object v5_6;
        Object v7_2;
        int v1_3;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v9_21;
        int v1_4;
        int v13_1;
        String v2_16;
        String v10_8;
        String v19_0;
        Object v5_8;
        Object v6_25;
        int v3_0;
        Object v6_7;
        String v4_1;
        String v14_4;
        String v4_2;
        int v1_7;
        String v10_11;
        String v2_1;
        Object v7_7;
        String v4_3;
        int v13_5;
        Object v6_10;
        Object v7_26;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v9_8;
        String v4_4;
        String v2_2 = v11.j;
        int v3_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v12_1 = "---内部拉人结果异常---";
        StringBuilder v15_0 = "if (TextUtils.isEmpty(fi…se firstGroup.parentIdStr";
        switch (v11.l) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_2);
                v2_16 = new java.util.ArrayList();
                String v4_11 = p32.getMembers();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_11, "firstGroup.members");
                Object v6_17 = new java.util.ArrayList();
                String v4_12 = v4_11.iterator();
                while (v4_12.hasNext()) {
                    Object v7_3 = v4_12.next();
                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v9_5 = ((com.yunke.common.net.entity.GroupFriendsEntity) v7_3);
                    if ((v9_5.getType() == 2) || (v9_5.getType() == 3)) {
                        v6_17.add(v7_3);
                    }
                }
                if (v6_17.isEmpty()) {
                    v13_9 = 0;
                } else {
                    v13_9 = v6_17.size();
                }
                String v4_15 = p32.getMembers();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_15, "firstGroup.members");
                Object v5_11 = new java.util.ArrayList();
                String v4_16 = v4_15.iterator();
                while (v4_16.hasNext()) {
                    Object v7_1 = v4_16.next();
                    if (((com.yunke.common.net.entity.GroupFriendsEntity) v7_1).getType() == 1) {
                        v5_11.add(v7_1);
                    }
                }
                if (v5_11.isEmpty()) {
                    v4_4 = 0;
                } else {
                    v4_4 = v5_11.size();
                }
                if (p33 != null) {
                    v14_4 = p34;
                    String v21 = v4_4;
                    v22_0 = "";
                    v10_8 = this;
                    v9_12 = p32;
                    v5_8 = p33;
                    String v32_2;
                    Object v33_1;
                    int v1_21 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v6_1 = v22_0;
                    v1_21.element = v6_1;
                    v7_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v7_2.element = new java.util.ArrayList();
                    if ((v14_4 == null) || (v14_4.isEmpty())) {
                        v32_2 = v1_21;
                        v33_1 = v2_16;
                    } else {
                        ((java.util.List) v7_2.element).addAll(v14_4);
                        String v8_30 = com.yunke.helper.script.Script.a.n();
                        String v0_34 = com.yunke.util.GsonUtils.a.d(v14_4);
                        String v14_12 = v9_12.getParentIdStr();
                        v32_2 = v1_21;
                        int v1_23 = new StringBuilder();
                        v33_1 = v2_16;
                        v1_23.append("本次执行的标签列表");
                        v1_23.append(v0_34);
                        v1_23.append("---parentIdStr==");
                        v1_23.append(v14_12);
                        com.yunke.util.j.a(v8_30, v1_23.toString());
                    }
                    String v0_40;
                    if (((java.util.Collection) v7_2.element).isEmpty()) {
                        v0_40 = 1;
                        if (v5_8 != v0_40) {
                            v20_0 = "---内部拉人结果异常---";
                            v12_0 = v0_40;
                        } else {
                            String v2_32;
                            int v1_28 = (((v9_12.getMaxMemberCount499Add() - v4_4) - v13_9) - com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.b.size());
                            if (v5_8 != v0_40) {
                                v2_32 = ((v4_4 + v13_9) + v0_40);
                            } else {
                                v2_32 = 0;
                            }
                            String v8_33 = (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a.l() - v2_32);
                            String v2_34 = com.yunke.helper.script.Script.a.n();
                            String v14_14 = new StringBuilder();
                            v18_1 = v0_40;
                            v14_14.append("本次还能拉取的人addNumber==");
                            v14_14.append(v1_28);
                            v14_14.append("---nowAddNumber==");
                            v14_14.append(v8_33);
                            com.yunke.util.j.a(v2_34, v14_14.toString());
                            if ((v1_28 <= 0) || (v8_33 <= null)) {
                                v20_0 = "---内部拉人结果异常---";
                                v12_0 = v18_1;
                            } else {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索标签好友");
                                v0_46 = v5_8;
                                v1_19 = v8_33;
                                v14_0 = v10_8;
                                v5_6 = v13_9;
                                v10_4 = v33_1;
                                v13_1 = v9_12;
                                v9_8 = v32_2;
                                if (((java.util.Collection) v7_2.element).isEmpty()) {
                                    v20_0 = v12_1;
                                    v12_0 = v18_1;
                                    v1_3 = v0_46;
                                    v2_1 = v10_4;
                                    String v4_0;
                                    if (v1_3 != 0) {
                                        v4_0 = 0;
                                    } else {
                                        v4_0 = v12_0;
                                    }
                                    v11.a = v2_1;
                                    v11.b = v9_8;
                                    v11.c = v7_2;
                                    v11.d = 0;
                                    v11.e = 0;
                                    v11.f = v1_3;
                                    v11.l = 14;
                                    String v0_2 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.k("确定", v4_0, v11);
                                    if (v0_2 != v3_5) {
                                        v6_0 = v2_1;
                                        v4_1 = v7_2;
                                        v5_2 = v9_8;
                                        v2_2 = v0_2;
                                        if (((String) v2_2) == null) {
                                            v1_4 = v4_1;
                                            v4_2 = v5_2;
                                            v5_3 = v6_0;
                                            v11.a = v5_3;
                                            v11.b = v4_2;
                                            v11.c = v1_4;
                                            v11.l = 16;
                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.s0(v11) != v3_5) {
                                                v3_0 = v4_2;
                                                v4_3 = v5_3;
                                                String v0_7 = com.yunke.helper.script.Script.a.n();
                                                String v2_6 = v3_0.element;
                                                Object v5_5 = new StringBuilder();
                                                v5_5.append("准备返回数据");
                                                v5_5.append(v2_6);
                                                com.yunke.util.j.a(v0_7, v5_5.toString());
                                                return new kotlin.Triple(v4_3, v3_0.element, v1_4.element);
                                            } else {
                                            }
                                        } else {
                                            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v9_0;
                                            if (v1_3 != 0) {
                                                v9_0 = 0;
                                            } else {
                                                v9_0 = v12_0;
                                            }
                                            v11.a = v6_0;
                                            v11.b = v5_2;
                                            v11.c = v4_1;
                                            v11.l = 15;
                                            v2_2 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.k("完成", v9_0, v11);
                                            if (v2_2 != v3_5) {
                                                v1_4 = v4_1;
                                                v4_2 = v5_2;
                                                v5_3 = v6_0;
                                                String v2_4 = ((String) v2_2);
                                                if (v2_4 == null) {
                                                } else {
                                                    String v0_11 = com.yunke.helper.script.Script.a.n();
                                                    int v3_2 = new StringBuilder();
                                                    v3_2.append(v20_0);
                                                    v3_2.append(v2_4);
                                                    com.yunke.util.j.c(v0_11, v3_2.toString());
                                                    return new kotlin.Triple(0, v4_2.element, v1_4.element);
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    v11.a = v14_0;
                                    v11.b = v13_1;
                                    v11.c = v10_4;
                                    v11.d = v9_8;
                                    v11.e = v7_2;
                                    v11.f = v0_46;
                                    v11.g = v5_6;
                                    v11.h = v4_4;
                                    v11.i = v1_19;
                                    v11.l = 7;
                                    v8_1 = v0_46;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v11) != v3_5) {
                                        v2_13 = v1_19;
                                        v11.a = v14_0;
                                        v11.b = v13_1;
                                        v11.c = v10_4;
                                        v11.d = v9_8;
                                        v11.e = v7_2;
                                        v11.f = v8_1;
                                        v11.g = v5_6;
                                        v11.h = v4_4;
                                        v11.i = v2_13;
                                        v11.l = 8;
                                        String v0_49 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.Y(v11);
                                        if (v0_49 != v3_5) {
                                            v1_7 = v2_13;
                                            v2_2 = v0_49;
                                            if (!((Boolean) v2_2).booleanValue()) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签3333");
                                                v11.a = v14_0;
                                                v11.b = v13_1;
                                                v11.c = v10_4;
                                                v11.d = v9_8;
                                                v11.e = v7_2;
                                                v11.f = v8_1;
                                                v11.g = v5_6;
                                                v11.h = v4_4;
                                                v11.i = v1_7;
                                                v11.l = 10;
                                                if (v14_0.d(v11) != v3_5) {
                                                    v11.a = v14_0;
                                                    v11.b = v13_1;
                                                    v11.c = v10_4;
                                                    v11.d = v9_8;
                                                    v11.e = v7_2;
                                                    v11.f = v8_1;
                                                    v11.g = v5_6;
                                                    v11.h = v4_4;
                                                    v11.i = v1_7;
                                                    v11.l = 11;
                                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.T(v11) != v3_5) {
                                                        String v2_50;
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签1111");
                                                        String v0_67 = ((com.yunke.common.net.entity.GroupFriendsEntity) ((java.util.List) v7_2.element).get(0)).getNickname();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_67, "one.nickname");
                                                        int v22_3 = (v4_4 + v5_6);
                                                        int v23_1 = v13_1.getMaxMemberCount499Add();
                                                        if (!android.text.TextUtils.isEmpty(v13_1.getParentIdStr())) {
                                                            v2_50 = v13_1.getParentIdStr();
                                                        } else {
                                                            v2_50 = v6_1;
                                                        }
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_50, v15_0);
                                                        Boolean v28 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_1);
                                                        Object v20_2 = v0_67;
                                                        java.util.List v29_1 = ((java.util.List) v7_2.element);
                                                        v11.a = v14_0;
                                                        v11.b = v13_1;
                                                        v11.c = v10_4;
                                                        v11.d = v9_8;
                                                        v11.e = v7_2;
                                                        v11.f = v8_1;
                                                        v11.g = v5_6;
                                                        v11.h = v4_4;
                                                        v11.i = v1_7;
                                                        v11.l = 12;
                                                        String v21_2 = v1_7;
                                                        String v26 = v10_4;
                                                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$e v30 = v11;
                                                        v2_2 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.n0(v20_2, v21_2, v22_3, v23_1, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.b, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.c, v26, v2_50, v28, v29_1, v30);
                                                        if (v2_2 != v3_5) {
                                                            v0_46 = v8_1;
                                                            v1_19 = v21_2;
                                                            v10_4 = v26;
                                                            v11 = v30;
                                                            String v8_35 = com.yunke.helper.script.Script.a;
                                                            String v32_4 = ((kotlin.Triple) v2_2);
                                                            String v2_52 = v8_35.n();
                                                            v22_2 = v6_1;
                                                            Object v6_27 = v32_4.getFirst();
                                                            Object v33_2 = v8_35;
                                                            String v8_37 = new StringBuilder();
                                                            v19_0 = v15_0;
                                                            v8_37.append("加好友返回");
                                                            v8_37.append(v6_27);
                                                            com.yunke.util.j.a(v2_52, v8_37.toString());
                                                            if (v32_4.getFirst() == null) {
                                                                if ((v32_4.getFirst() == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v32_4.getFirst(), com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.d))) {
                                                                    if ((v32_4.getFirst() == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v32_4.getFirst(), "到底了")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v32_4.getFirst(), "未找到标签")))) {
                                                                        v20_1 = v12_1;
                                                                        v12_2 = v18_1;
                                                                        if (android.text.TextUtils.isEmpty(((CharSequence) v32_4.getFirst()))) {
                                                                            v18_1 = v12_2;
                                                                            v15_0 = v19_0;
                                                                            v12_1 = v20_1;
                                                                            v6_1 = v22_2;
                                                                        } else {
                                                                            String v2_67 = v33_2.n();
                                                                            String v8_39 = v32_4.getFirst();
                                                                            StringBuilder v15_3 = new StringBuilder();
                                                                            v15_3.append("不为空当前的");
                                                                            v15_3.append(v8_39);
                                                                            com.yunke.util.j.a(v2_67, v15_3.toString());
                                                                        }
                                                                    } else {
                                                                        ((java.util.List) v7_2.element).clear();
                                                                        String v2_70 = v33_2.n();
                                                                        String v8_40 = v32_4.getFirst();
                                                                        StringBuilder v15_5 = new StringBuilder();
                                                                        v20_1 = v12_1;
                                                                        v15_5.append("到底了111--");
                                                                        v15_5.append(v8_40);
                                                                        com.yunke.util.j.a(v2_70, v15_5.toString());
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v32_4.getFirst(), "未找到标签")) {
                                                                            v12_2 = v18_1;
                                                                            com.yunke.rpa.api.By.a.g(0, v12_2);
                                                                            v9_8.element = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.f;
                                                                        } else {
                                                                            v11.a = v14_0;
                                                                            v11.b = v13_1;
                                                                            v11.c = v10_4;
                                                                            v11.d = v9_8;
                                                                            v11.e = v7_2;
                                                                            v11.f = v0_46;
                                                                            v11.g = v5_6;
                                                                            v11.h = v4_4;
                                                                            v11.i = v1_19;
                                                                            v11.l = 13;
                                                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.c0(v11) != v3_5) {
                                                                                v6_25 = v9_8;
                                                                                v9_32 = v13_1;
                                                                                v13_11 = v5_6;
                                                                                v5_18 = v7_2;
                                                                                v7_26 = v10_4;
                                                                                v10_18 = v14_0;
                                                                                v14_9 = v0_46;
                                                                                v6_25.element = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.g;
                                                                                v0_46 = v14_9;
                                                                                v12_2 = v18_1;
                                                                                v14_0 = v10_18;
                                                                                v10_4 = v7_26;
                                                                                v7_2 = v5_18;
                                                                                v5_6 = v13_11;
                                                                                v13_1 = v9_32;
                                                                                v9_8 = v6_25;
                                                                            } else {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    v9_8.element = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.d;
                                                                    com.yunke.util.j.a(v33_2.n(), "到上限了");
                                                                }
                                                            } else {
                                                                Object v6_29 = com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupScript.a;
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v32_4.getFirst(), v6_29.j())) {
                                                                } else {
                                                                    v9_8.element = v6_29.j();
                                                                    com.yunke.util.j.a(v33_2.n(), "到群上限了");
                                                                }
                                                            }
                                                            v1_3 = v0_46;
                                                            v2_1 = v10_4;
                                                            v20_0 = v12_1;
                                                            v12_0 = v18_1;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签2222");
                                                v11.a = v14_0;
                                                v11.b = v13_1;
                                                v11.c = v10_4;
                                                v11.d = v9_8;
                                                v11.e = v7_2;
                                                v11.f = v8_1;
                                                v11.g = v5_6;
                                                v11.h = v4_4;
                                                v11.i = v1_7;
                                                v11.l = 9;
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
                        v0_40 = 1;
                        if ((v5_8 != 1) && ((v4_4 + v13_9) < 38)) {
                        }
                    }
                    v9_8 = v32_2;
                    v2_1 = v33_1;
                    v1_3 = v5_8;
                } else {
                    if (v6_17.isEmpty()) {
                        v14_4 = p34;
                        v22_0 = "";
                        v10_11 = p32;
                        v5_8 = p33;
                        v7_10 = v2_16;
                        v4_8 = v13_9;
                        v6_10 = v5_11;
                        v1_13 = v4_4;
                        v13_5 = this;
                        if (v6_10.isEmpty()) {
                            v2_16 = v7_10;
                            v9_12 = v10_11;
                            v10_8 = v13_5;
                            v13_9 = v4_8;
                            v4_4 = v1_13;
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索内部员工");
                            v11.a = v13_5;
                            v11.b = v10_11;
                            v11.c = v14_4;
                            v11.d = v7_10;
                            v11.e = v6_10;
                            v11.f = v5_8;
                            v11.g = v4_8;
                            v11.h = v1_13;
                            v11.l = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v11) != v3_5) {
                                String v10_16;
                                String v0_32 = v4_8;
                                String v2_21 = v5_8;
                                String v4_23 = v10_11;
                                Object v5_15 = v13_5;
                                int v13_10 = v7_10;
                                Object v6_23 = kotlin.collections.CollectionsKt.toMutableList(v6_10);
                                if (!android.text.TextUtils.isEmpty(v4_23.getParentIdStr())) {
                                    v10_16 = v4_23.getParentIdStr();
                                } else {
                                    v10_16 = v22_0;
                                }
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_16, "if (TextUtils.isEmpty(fi…se firstGroup.parentIdStr");
                                v11.a = v5_15;
                                v11.b = v4_23;
                                v11.c = v14_4;
                                v11.d = v13_10;
                                v11.e = 0;
                                v11.f = v2_21;
                                v11.g = v0_32;
                                v11.h = v1_13;
                                v11.l = 5;
                                java.util.Iterator v16_7 = v4_23;
                                java.util.ArrayList v17 = v5_15;
                                Object v18_6 = v0_32;
                                String v4_25 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.i0("企业通讯录", v6_23, 1, 0, 1, v10_16, v11);
                                if (v4_25 != v3_5) {
                                    v5_8 = v2_21;
                                    v2_2 = v4_25;
                                    v6_7 = v13_10;
                                    v7_7 = v14_4;
                                    v9_12 = v16_7;
                                    v10_8 = v17;
                                    v4_6 = v18_6;
                                    String v2_22 = ((kotlin.Pair) v2_2);
                                    String v8_13 = ((CharSequence) v2_22.getFirst());
                                    if ((v8_13 != null) && (v8_13.length() != 0)) {
                                        String v8_19 = com.yunke.helper.script.Script.a.n();
                                        int v13_13 = ((String) v2_22.getFirst());
                                        if (v13_13 == 0) {
                                            v13_13 = v22_0;
                                        }
                                        String v14_11 = new StringBuilder();
                                        v14_11.append("---内部拉人结果异常---");
                                        v14_11.append(v13_13);
                                        com.yunke.util.j.c(v8_19, v14_11.toString());
                                    } else {
                                        String v8_16 = ((java.util.Collection) v2_22.getSecond());
                                        if ((v8_16 == null) || (v8_16.isEmpty())) {
                                        }
                                    }
                                    String v8_21 = ((java.util.Collection) v2_22.getSecond());
                                    if ((v8_21 != null) && (!v8_21.isEmpty())) {
                                        String v2_23 = v2_22.getSecond();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_23);
                                        v6_7.addAll(((java.util.Collection) v2_23));
                                    }
                                    v11.a = v10_8;
                                    v11.b = v9_12;
                                    v11.c = v7_7;
                                    v11.d = v6_7;
                                    v11.f = v5_8;
                                    v11.g = v4_6;
                                    v11.h = v1_13;
                                    v11.l = 6;
                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h(v11) != v3_5) {
                                        v13_9 = v4_6;
                                        v2_16 = v6_7;
                                        v14_4 = v7_7;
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
                        if (!android.text.TextUtils.isEmpty(p32.getParentIdStr())) {
                            v10_15 = p32.getParentIdStr();
                        } else {
                            v10_15 = "";
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_15, "if (TextUtils.isEmpty(fi…se firstGroup.parentIdStr");
                        v11.a = this;
                        v11.b = p32;
                        v14_8 = p34;
                        v11.c = p34;
                        v11.d = v2_16;
                        v11.e = v5_11;
                        v11.f = p33;
                        v11.g = v13_9;
                        v11.h = v4_4;
                        v11.l = 1;
                        Object v18_5 = v5_11;
                        String v21_1 = v4_4;
                        String v35_2 = v2_16;
                        v0_14 = "";
                        String v4_21 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.i0("我的客户", v6_18, 1, 1, 1, v10_15, v11);
                        if (v4_21 != v3_5) {
                            v9_21 = this;
                            v10_11 = p32;
                            v5_8 = p33;
                            v8_4 = v35_2;
                            v6_15 = v4_21;
                            v7_15 = v18_5;
                            v4_10 = v21_1;
                            String v32_1;
                            Object v6_19 = ((kotlin.Pair) v6_15);
                            java.util.Iterator v16_1 = ((CharSequence) v6_19.getFirst());
                            if ((v16_1 != null) && (v16_1.length() != 0)) {
                                int v1_17 = com.yunke.helper.script.Script.a.n();
                                String v2_18 = ((String) v6_19.getFirst());
                                if (v2_18 == null) {
                                    v2_18 = v0_14;
                                }
                                v32_1 = v6_19;
                                Object v6_21 = new StringBuilder();
                                v22_0 = v0_14;
                                v6_21.append("---搜索拉人结果异常---");
                                v6_21.append(v2_18);
                                com.yunke.util.j.c(v1_17, v6_21.toString());
                            } else {
                                java.util.Iterator v16_4 = ((java.util.Collection) v6_19.getSecond());
                                if ((v16_4 != null) && (!v16_4.isEmpty())) {
                                    v22_0 = v0_14;
                                    v32_1 = v6_19;
                                }
                            }
                            String v0_19 = ((java.util.Collection) v32_1.getSecond());
                            if ((v0_19 != null) && (!v0_19.isEmpty())) {
                                String v0_21 = v32_1.getSecond();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_21);
                                v8_4.addAll(((java.util.Collection) v0_21));
                            }
                            v11.a = v9_21;
                            v11.b = v10_11;
                            v11.c = v14_8;
                            v11.d = v8_4;
                            v11.e = v7_15;
                            v11.f = v5_8;
                            v11.g = v13_9;
                            v11.h = v4_10;
                            v11.l = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v11) != v3_5) {
                                v1_13 = v4_10;
                                v6_10 = v7_15;
                                v7_10 = v8_4;
                                v4_8 = v13_9;
                                v13_5 = v9_21;
                                v9_17 = v14_8;
                                v11.a = v13_5;
                                v11.b = v10_11;
                                v11.c = v9_17;
                                v11.d = v7_10;
                                v11.e = v6_10;
                                v11.f = v5_8;
                                v11.g = v4_8;
                                v11.h = v1_13;
                                v11.l = 3;
                                if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.h(v11) != v3_5) {
                                    v14_4 = v9_17;
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    }
                }
            case 1:
                int v1_14 = v11.h;
                String v4_9 = v11.g;
                v5_8 = v11.f;
                Object v6_14 = ((java.util.List) v11.e);
                Object v7_14 = ((java.util.List) v11.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v9_20 = ((java.util.List) v11.c);
                v10_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                int v13_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v0_14 = "";
                v14_8 = v9_20;
                v9_21 = v13_8;
                v13_9 = v4_9;
                v8_4 = v7_14;
                v4_10 = v1_14;
                v7_15 = v6_14;
                v6_15 = v2_2;
                break;
            case 2:
                v1_13 = v11.h;
                v4_8 = v11.g;
                v5_8 = v11.f;
                v6_10 = ((java.util.List) v11.e);
                v7_10 = ((java.util.List) v11.d);
                v9_17 = ((java.util.List) v11.c);
                v10_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                String v14_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v22_0 = "";
                v13_5 = v14_7;
                break;
            case 3:
                v1_13 = v11.h;
                v4_8 = v11.g;
                v5_8 = v11.f;
                v6_10 = ((java.util.List) v11.e);
                v7_10 = ((java.util.List) v11.d);
                v9_17 = ((java.util.List) v11.c);
                v10_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v13_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v22_0 = "";
                break;
            case 4:
                v1_13 = v11.h;
                v4_8 = v11.g;
                v5_8 = v11.f;
                v6_10 = ((java.util.List) v11.e);
                v7_10 = ((java.util.List) v11.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v9_15 = ((java.util.List) v11.c);
                v10_11 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v13_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v22_0 = "";
                v14_4 = v9_15;
                break;
            case 5:
                v1_13 = v11.h;
                v4_6 = v11.g;
                v5_8 = v11.f;
                v6_7 = ((java.util.List) v11.d);
                v7_7 = ((java.util.List) v11.c);
                v9_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v10_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v22_0 = "";
                break;
            case 6:
                v1_13 = v11.h;
                v4_6 = v11.g;
                v5_8 = v11.f;
                v6_7 = ((java.util.List) v11.d);
                v7_7 = ((java.util.List) v11.c);
                v9_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v10_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v22_0 = "";
                break;
            case 7:
                int v1_12 = v11.i;
                v4_4 = v11.h;
                v5_6 = v11.g;
                Object v6_5 = v11.f;
                v7_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.e);
                v9_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.d);
                v10_4 = ((java.util.List) v11.c);
                v13_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v14_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v8_1 = v6_5;
                v6_1 = "";
                v2_13 = v1_12;
                v18_1 = 1;
                break;
            case 8:
                v1_7 = v11.i;
                v4_4 = v11.h;
                v5_6 = v11.g;
                Object v6_4 = v11.f;
                v7_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.e);
                v9_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.d);
                v10_4 = ((java.util.List) v11.c);
                v13_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v14_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v8_1 = v6_4;
                v6_1 = "";
                v18_1 = 1;
                break;
            case 9:
            case 11:
                v1_7 = v11.i;
                v4_4 = v11.h;
                v5_6 = v11.g;
                Object v6_3 = v11.f;
                v7_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.e);
                v9_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.d);
                v10_4 = ((java.util.List) v11.c);
                v13_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v14_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v8_1 = v6_3;
                v6_1 = "";
                v18_1 = 1;
                break;
            case 10:
                v1_7 = v11.i;
                v4_4 = v11.h;
                v5_6 = v11.g;
                Object v6_33 = v11.f;
                v7_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.e);
                v9_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.d);
                v10_4 = ((java.util.List) v11.c);
                v13_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v14_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v8_1 = v6_33;
                v6_1 = "";
                v18_1 = 1;
                break;
            case 12:
                v1_19 = v11.i;
                v4_4 = v11.h;
                v5_6 = v11.g;
                Object v6_26 = v11.f;
                v7_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.e);
                v9_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.d);
                v10_4 = ((java.util.List) v11.c);
                v13_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v14_0 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v0_46 = v6_26;
                v6_1 = "";
                v18_1 = 1;
                break;
            case 13:
                v1_19 = v11.i;
                v4_4 = v11.h;
                v13_11 = v11.g;
                v14_9 = v11.f;
                v5_18 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.e);
                v6_25 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.d);
                v7_26 = ((java.util.List) v11.c);
                v9_32 = ((com.yunke.common.net.entity.GroupSettingEntity) v11.b);
                v10_18 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v22_2 = "";
                v20_1 = "---内部拉人结果异常---";
                v19_0 = "if (TextUtils.isEmpty(fi…se firstGroup.parentIdStr";
                v18_1 = 1;
                break;
            case 14:
                v1_3 = v11.f;
                v4_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.c);
                v5_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.b);
                v6_0 = ((java.util.List) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v20_0 = "---内部拉人结果异常---";
                v12_0 = 1;
                break;
            case 15:
                v1_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.c);
                v4_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.b);
                v5_3 = ((java.util.List) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v20_0 = "---内部拉人结果异常---";
                break;
            case 16:
                v1_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.c);
                v3_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v11.b);
                v4_3 = ((java.util.List) v11.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v0_7 = com.yunke.helper.script.Script.a.n();
                v2_6 = v3_0.element;
                v5_5 = new StringBuilder();
                v5_5.append("准备返回数据");
                v5_5.append(v2_6);
                com.yunke.util.j.a(v0_7, v5_5.toString());
                return new kotlin.Triple(v4_3, v3_0.element, v1_4.element);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_5;
    }

    public final Object k(com.yunke.common.net.entity.TaskEntity p4, kotlin.coroutines.Continuation p5)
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

    public final String l()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.f;
    }

    public final String m()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.g;
    }

    public final String n()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.e;
    }

    public final String q()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.d;
    }

    public final int r()
    {
        return com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.h;
    }

    public final Object s(com.yunke.common.net.entity.GroupSettingEntity p34, int p35, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p36, kotlin.coroutines.Continuation p37)
    {
        int v3_2;
        int v1_0 = p34;
        if (!(p37 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$g)) {
            v3_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$g(this, p37);
        } else {
            v3_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$g) p37);
            java.util.ArrayList v4_30 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$g) p37).p;
            if ((v4_30 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$g) p37).p = (v4_30 - -2147483648);
            }
        }
        String v8_1 = v3_2;
        java.util.List v6_18;
        java.util.List v6_19;
        java.util.List v6_22;
        int v19_0;
        java.util.List v6_23;
        Object v2_16;
        int v14_2;
        kotlin.Triple v7_44;
        int v12_16;
        int v14_5;
        int v16_0;
        int v14_6;
        int v11_0;
        Object v2_21;
        int v3_26;
        int v14_7;
        int v11_1;
        int v1_129;
        int v11_2;
        int v12_20;
        int v0_1;
        Object v2_23;
        kotlin.Triple v7_51;
        int v3_30;
        int v1_134;
        int v0_6;
        java.util.ArrayList v4_29;
        int v0_7;
        Object v17_4;
        int v0_8;
        Object v17_5;
        String v8_0;
        Object v2_30;
        String v8_2;
        java.util.ArrayList v4_35;
        String v8_3;
        int v0_13;
        java.util.List v6_43;
        String v8_6;
        java.util.ArrayList v4_0;
        int v1_1;
        String v20_0;
        int v1_2;
        int v5_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_1;
        String v20_3;
        Object v10_0;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_2;
        int v1_5;
        int v5_2;
        int v5_3;
        java.util.List v6_51;
        int v0_23;
        int v18_3;
        int v5_4;
        int v0_24;
        int v1_8;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_5;
        Object v10_3;
        String v20_7;
        int v14_33;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_7;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_8;
        Object v9_11;
        int v0_28;
        int v1_12;
        kotlin.Triple v7_3;
        int v0_29;
        Object v9_12;
        Object v10_8;
        kotlin.Triple v21_4;
        int v0_30;
        Object v10_9;
        kotlin.Triple v7_5;
        Object v10_10;
        int v14_39;
        Object v10_11;
        int v1_16;
        Object v10_12;
        int v1_17;
        int v5_15;
        int v1_18;
        int v5_16;
        kotlin.Triple v7_10;
        int v1_19;
        int v5_17;
        int v0_37;
        int v1_21;
        int v5_18;
        int v5_19;
        Object v10_17;
        kotlin.Triple v7_13;
        int v5_20;
        kotlin.Triple v7_14;
        int v11_40;
        int v15_0;
        int v5_21;
        kotlin.Triple v7_15;
        int v15_1;
        kotlin.Triple v7_16;
        int v1_26;
        kotlin.Triple v7_17;
        java.util.List v6_1;
        int v11_46;
        kotlin.Triple v7_20;
        java.util.List v6_2;
        int v3_0;
        java.util.List v6_3;
        int v15_7;
        java.util.List v6_5;
        int v19_10;
        kotlin.Triple v7_24;
        java.util.List v6_7;
        int v1_34;
        int v3_6;
        int v12_0;
        java.util.ArrayList v4_3;
        Object v2_2;
        java.util.ArrayList v4_4;
        int v12_2;
        java.util.ArrayList v4_5;
        int v12_4;
        Object v2_5;
        Object v2_6;
        java.util.ArrayList v4_8;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_39;
        java.util.List v6_17;
        Object v10_39;
        java.util.ArrayList v4_10;
        Object v2_10 = v8_1.n;
        int v3_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v12_9 = "找到了知道了";
        int v15_2 = "我知道了";
        p35 = "groupName";
        switch (v8_1.p) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_10);
                Object v2_32 = new java.util.ArrayList();
                v4_35 = new java.util.ArrayList();
                v6_51 = new java.util.ArrayList();
                if (!com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.b.isEmpty()) {
                    v6_51.addAll(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.b);
                }
                kotlin.Triple v7_55 = p34.getMembers();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_55, "firstGroup.members");
                Object v10_49 = new java.util.ArrayList();
                kotlin.Triple v7_56 = v7_55.iterator();
                while (v7_56.hasNext()) {
                    int v11_7 = v7_56.next();
                    if (((com.yunke.common.net.entity.GroupFriendsEntity) v11_7).getType() == 4) {
                        v10_49.add(v11_7);
                    }
                }
                v8_1.a = this;
                v8_1.b = p34;
                v7_51 = p36;
                v8_1.c = p36;
                v8_1.d = v2_32;
                v8_1.e = v4_35;
                v8_1.f = v6_51;
                v8_1.p = 1;
                Object v10_50 = this.h(p34, 0, v10_49, v8_1);
                if (v10_50 != v3_5) {
                    v10_39 = v2_32;
                    v2_10 = v10_50;
                    v11_46 = this;
                    Object v2_33 = ((kotlin.Triple) v2_10);
                    com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_46 = ((java.util.List) v2_33.component1());
                    int v14_46 = ((String) v2_33.component2());
                    Object v2_35 = ((java.util.List) v2_33.component3());
                    if ((v13_46 != null) && ((!v13_46.isEmpty()) && ((android.text.TextUtils.isEmpty(v14_46)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v14_46, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.g))))) {
                        v7_51.f().addAll(v13_46);
                        int v0_72 = com.yunke.helper.script.Script.a.n();
                        java.util.ArrayList v4_38 = com.yunke.util.GsonUtils.a.d(v2_35);
                        v19_10 = "找到了知道了";
                        int v12_25 = new StringBuilder();
                        v20_7 = "我知道了";
                        v12_25.append("第一次返回标签列表");
                        v12_25.append(v4_38);
                        com.yunke.util.j.a(v0_72, v12_25.toString());
                        v8_1.a = v11_46;
                        v8_1.b = v1_0;
                        v8_1.c = v7_51;
                        v8_1.d = v10_39;
                        v8_1.e = v6_51;
                        v8_1.f = v13_46;
                        v8_1.g = v14_46;
                        v8_1.h = v2_35;
                        v8_1.p = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v8_1) != v3_5) {
                            v1_134 = v2_35;
                            v4_29 = v14_46;
                            v14_39 = v11_46;
                            v11_40 = v7_51;
                            v7_44 = v6_51;
                            v6_43 = v13_46;
                            v13_39 = v1_0;
                            if (!v13_39.isBdCreate()) {
                                v8_1.a = v14_39;
                                v8_1.b = v13_39;
                                v8_1.c = v11_40;
                                v8_1.d = v10_39;
                                v8_1.e = v7_44;
                                v8_1.f = v6_43;
                                v8_1.g = v4_29;
                                v8_1.h = v1_134;
                                v8_1.p = 5;
                                v2_30 = v1_134;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v8_1) != v3_5) {
                                    v15_2 = v20_7;
                                    int v12_36 = com.yunke.rpa.api.By.a.q("TextView").n0(v15_2);
                                    v8_1.a = v14_39;
                                    v8_1.b = v13_39;
                                    v8_1.c = v11_40;
                                    v8_1.d = v10_39;
                                    v8_1.e = v7_44;
                                    v8_1.f = v6_43;
                                    v8_1.g = v4_29;
                                    v8_1.h = v2_30;
                                    v8_1.p = 6;
                                    int v12_37 = v12_36.l0(1500, v8_1);
                                    if (v12_37 != v3_5) {
                                        v1_129 = v2_30;
                                        v2_10 = v12_37;
                                        int v11_53 = v6_43;
                                        v6_2 = v14_39;
                                        v14_33 = v11_40;
                                        int v0_87 = v4_29;
                                        java.util.ArrayList v4_41 = v13_39;
                                        v12_0 = v7_44;
                                        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_0 = v10_39;
                                        Object v2_0 = ((com.yunke.rpa.uni.UiObject) v2_10);
                                        if (v2_0 == null) {
                                            v0_1 = "TextView";
                                            v1_1 = "";
                                            v11_0 = v19_10;
                                            v10_0 = v13_0;
                                            v4_0 = v0_87;
                                            v5_0 = v11_53;
                                            v13_1 = v4_41;
                                            v2_2 = v1_129;
                                            v8_1.a = v6_2;
                                            v8_1.b = v13_1;
                                            v8_1.c = v14_33;
                                            v8_1.d = v10_0;
                                            v8_1.e = v12_0;
                                            v8_1.f = v5_0;
                                            v8_1.g = v4_0;
                                            v8_1.h = v2_2;
                                            v8_1.p = 9;
                                            v7_5 = v6_2.f(v8_1);
                                            if (v7_5 != v3_5) {
                                                v6_3 = v5_0;
                                                v5_4 = v6_2;
                                                if (((Boolean) v7_5).booleanValue()) {
                                                    v8_1.a = v5_4;
                                                    v8_1.b = v13_1;
                                                    v8_1.c = v14_33;
                                                    v8_1.d = v10_0;
                                                    v8_1.e = v12_0;
                                                    v8_1.f = v4_0;
                                                    v8_1.g = v2_2;
                                                    v8_1.h = 0;
                                                    v8_1.p = 10;
                                                    v6_5 = v5_4.j(v13_1, v6_3, v14_33, v8_1);
                                                    if (v6_5 != v3_5) {
                                                        v7_10 = v10_0;
                                                        v10_3 = v14_33;
                                                        java.util.List v6_6 = ((kotlin.Pair) v6_5);
                                                        ((Boolean) v6_6.component1()).getClass();
                                                        java.util.List v6_10 = ((Number) v6_6.component2()).intValue();
                                                        v10_3.f().clear();
                                                        Object v9_9 = com.yunke.helper.script.Script.a.n();
                                                        int v14_1 = v10_3.f().size();
                                                        java.util.List v34_1 = v5_4;
                                                        int v5_6 = new StringBuilder();
                                                        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_1 = v10_3;
                                                        v5_6.append("群名修改状态：");
                                                        v5_6.append(v6_10);
                                                        v5_6.append("-----session.logs===");
                                                        v5_6.append(v14_1);
                                                        com.yunke.util.j.a(v9_9, v5_6.toString());
                                                        if ((android.text.TextUtils.isEmpty(v4_0)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.f))) {
                                                            if ((v6_10 != 1) || (android.text.TextUtils.isEmpty(v13_1.getNickname()))) {
                                                                int v5_14 = "群聊";
                                                            } else {
                                                                v5_14 = v13_1.getNickname();
                                                            }
                                                            java.util.List v6_12 = android.text.TextUtils.isEmpty(v13_1.getJoinNotice());
                                                            Object v9_10 = (v6_12 ^ 1);
                                                            if (v6_12 == null) {
                                                                kotlin.collections.CollectionsKt.minus(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.b, v12_0);
                                                                v12_0.clear();
                                                                v12_0.addAll(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.b);
                                                            }
                                                            v10_8 = v8_1;
                                                            v19_0 = v11_0;
                                                            v14_2 = v12_0;
                                                            v11_2 = v13_1;
                                                            v20_0 = v15_2;
                                                            v15_1 = 1;
                                                            v13_2 = v36_1;
                                                            v8_0 = new java.util.ArrayList();
                                                            v12_2 = v9_10;
                                                            v6_17 = v34_1;
                                                            v9_11 = v7_10;
                                                            v7_13 = v5_14;
                                                            v5_15 = v4_0;
                                                            v8_0.clear();
                                                            v18_3 = v0_1;
                                                            v16_0 = v1_1;
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "进入循环，选择标签");
                                                            v8_0.addAll(v2_2);
                                                            v10_8.a = v6_17;
                                                            v10_8.b = v11_2;
                                                            v10_8.c = v13_2;
                                                            v10_8.d = v9_11;
                                                            v10_8.e = v14_2;
                                                            v10_8.f = v4_0;
                                                            v10_8.g = v2_2;
                                                            v10_8.h = v7_13;
                                                            v10_8.i = v5_15;
                                                            v10_8.j = v8_0;
                                                            v10_8.k = 0;
                                                            v10_8.l = v12_2;
                                                            v10_8.m = v15_1;
                                                            v10_8.p = 11;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v10_8) != v3_5) {
                                                                v0_6 = v4_0;
                                                                v4_4 = v8_0;
                                                                v8_1 = v10_8;
                                                                v1_5 = v12_2;
                                                                v10_9 = v2_2;
                                                                if ((v1_5 != 0) && (v15_1 == 0)) {
                                                                    v2_5 = p35;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_13, p35);
                                                                    v8_1.a = v6_17;
                                                                    v8_1.b = v11_2;
                                                                    v8_1.c = v13_2;
                                                                    v8_1.d = v9_11;
                                                                    v8_1.e = v14_2;
                                                                    v8_1.f = v0_6;
                                                                    v8_1.g = v10_9;
                                                                    v8_1.h = v7_13;
                                                                    v8_1.i = v5_15;
                                                                    v8_1.j = v4_4;
                                                                    v8_1.l = v1_5;
                                                                    v8_1.p = 16;
                                                                    v12_4 = v6_17.e(v7_13, v8_1);
                                                                    if (v12_4 != v3_5) {
                                                                        v5_16 = v0_6;
                                                                        v0_7 = v1_5;
                                                                        v1_8 = v6_17;
                                                                        v6_18 = v5_15;
                                                                        if (((Boolean) v12_4).booleanValue()) {
                                                                            v4_5 = v0_7;
                                                                            v0_8 = v10_9;
                                                                            v10_10 = v7_13;
                                                                            v7_14 = v6_18;
                                                                            v6_7 = v4_4;
                                                                            v14_5 = v5_16;
                                                                            v5_17 = v14_2;
                                                                            v12_9 = v19_0;
                                                                            v15_2 = v20_0;
                                                                            v8_1.a = v1_8;
                                                                            v8_1.b = v11_2;
                                                                            v8_1.c = v13_2;
                                                                            v8_1.d = v9_11;
                                                                            v8_1.e = v5_17;
                                                                            v8_1.f = v14_5;
                                                                            v8_1.g = v0_8;
                                                                            v8_1.h = v10_10;
                                                                            v8_1.i = v7_14;
                                                                            v8_1.j = v6_7;
                                                                            v8_1.l = v4_5;
                                                                            Object v17_6 = v0_8;
                                                                            v8_1.m = 0;
                                                                            v8_1.p = 17;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v8_1) != v3_5) {
                                                                                v1_17 = v14_5;
                                                                                v0_23 = v17_6;
                                                                                v4_10 = v1_8;
                                                                                v14_6 = v10_10;
                                                                                v19_0 = v12_9;
                                                                                v12_20 = v5_17;
                                                                                v10_12 = v8_1;
                                                                                v5_19 = v4_5;
                                                                                v8_3 = 0;
                                                                                v20_0 = v15_2;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_6, v2_5);
                                                                                v10_12.a = v4_10;
                                                                                v10_12.b = v11_2;
                                                                                v10_12.c = v13_2;
                                                                                v10_12.d = v9_11;
                                                                                v10_12.e = v12_20;
                                                                                v10_12.f = v1_17;
                                                                                v10_12.g = v0_23;
                                                                                v10_12.h = v14_6;
                                                                                v10_12.i = v7_14;
                                                                                v10_12.j = v6_7;
                                                                                v10_12.l = v5_19;
                                                                                v10_12.m = v8_3;
                                                                                Object v17_7 = v0_23;
                                                                                v10_12.p = 18;
                                                                                v15_7 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.M(v14_6, 1, v10_12);
                                                                                if (v15_7 != v3_5) {
                                                                                    v5_20 = v1_17;
                                                                                    v1_18 = v4_10;
                                                                                    v4_3 = v5_19;
                                                                                    v0_28 = v17_7;
                                                                                    int v15_8 = ((kotlin.Pair) v15_7);
                                                                                    p35 = v2_5;
                                                                                    Object v2_8 = ((String) v15_8.component1());
                                                                                    ((Number) v15_8.component2()).intValue();
                                                                                    if (v2_8 == null) {
                                                                                        Object v17_9 = v3_5;
                                                                                        v10_12.a = v1_18;
                                                                                        v10_12.b = v11_2;
                                                                                        v10_12.c = v13_2;
                                                                                        v10_12.d = v9_11;
                                                                                        v10_12.e = v12_20;
                                                                                        v10_12.f = v5_20;
                                                                                        v10_12.g = v0_28;
                                                                                        v10_12.h = v14_6;
                                                                                        v10_12.i = v7_14;
                                                                                        v10_12.j = v6_7;
                                                                                        v10_12.l = v4_3;
                                                                                        v10_12.m = v8_3;
                                                                                        v10_12.p = 19;
                                                                                        v2_10 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupMemberManagementScript.a.d("添加", v10_12);
                                                                                        v3_5 = v17_9;
                                                                                        if (v2_10 != v3_5) {
                                                                                            Object v2_11 = ((String) v2_10);
                                                                                            if (v2_11 == null) {
                                                                                                Object v17_10 = v3_5;
                                                                                                v10_12.a = v1_18;
                                                                                                v10_12.b = v11_2;
                                                                                                v10_12.c = v13_2;
                                                                                                v10_12.d = v9_11;
                                                                                                v10_12.e = v12_20;
                                                                                                v10_12.f = v5_20;
                                                                                                v10_12.g = v0_28;
                                                                                                v10_12.h = v14_6;
                                                                                                v10_12.i = v6_7;
                                                                                                v10_12.j = 0;
                                                                                                v10_12.l = v4_3;
                                                                                                v10_12.m = v8_3;
                                                                                                v10_12.p = 20;
                                                                                                v3_6 = v1_18.h(v11_2, 1, v6_7, v10_12);
                                                                                                v15_0 = v17_10;
                                                                                                if (v3_6 != v15_0) {
                                                                                                    v5_21 = v0_28;
                                                                                                    v0_29 = v1_18;
                                                                                                    v1_21 = v13_2;
                                                                                                    v13_5 = v5_20;
                                                                                                    v7_20 = v14_6;
                                                                                                    v14_7 = v9_11;
                                                                                                    int v3_7 = ((kotlin.Triple) v3_6);
                                                                                                    Object v9_15 = ((java.util.List) v3_7.component1());
                                                                                                    Object v2_15 = ((String) v3_7.component2());
                                                                                                    int v3_9 = ((java.util.List) v3_7.component3());
                                                                                                    Object v17_12 = v15_0;
                                                                                                    if (v9_15 != null) {
                                                                                                        v1_21.f().addAll(v9_15);
                                                                                                    }
                                                                                                    Object v9_17 = com.yunke.helper.script.Script.a.n();
                                                                                                    int v15_13 = com.yunke.util.GsonUtils.a.d(v3_9);
                                                                                                    kotlin.Triple v21_1 = v8_3;
                                                                                                    String v8_5 = new StringBuilder();
                                                                                                    int v24_2 = v4_3;
                                                                                                    v8_5.append("第二次返回标签列表");
                                                                                                    v8_5.append(v15_13);
                                                                                                    com.yunke.util.j.a(v9_17, v8_5.toString());
                                                                                                    v6_7.clear();
                                                                                                    v6_7.addAll(v3_9);
                                                                                                    v10_12.a = v0_29;
                                                                                                    v10_12.b = v11_2;
                                                                                                    v10_12.c = v1_21;
                                                                                                    v10_12.d = v14_7;
                                                                                                    v10_12.e = v12_20;
                                                                                                    v10_12.f = v13_5;
                                                                                                    v10_12.g = v5_21;
                                                                                                    v10_12.h = v7_20;
                                                                                                    v10_12.i = v2_15;
                                                                                                    v10_12.j = v6_7;
                                                                                                    v4_3 = v24_2;
                                                                                                    v10_12.l = v4_3;
                                                                                                    v8_6 = v21_1;
                                                                                                    v10_12.m = v8_6;
                                                                                                    v10_12.p = 21;
                                                                                                    v15_0 = v17_12;
                                                                                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.s0(v10_12) != v15_0) {
                                                                                                        v1_18 = v0_29;
                                                                                                        v0_30 = v1_21;
                                                                                                        v7_14 = v2_15;
                                                                                                        v2_16 = v7_20;
                                                                                                        if ((android.text.TextUtils.isEmpty(v13_5)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v13_5, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.g))) {
                                                                                                            v13_2 = v0_30;
                                                                                                            v0_28 = v5_21;
                                                                                                            v5_20 = v13_5;
                                                                                                            v9_11 = v14_7;
                                                                                                            v14_6 = v2_16;
                                                                                                            v2_6 = v8_6;
                                                                                                            v8_1 = v10_12;
                                                                                                            v13_2.e().setGroupOperateLogs(v13_2.f());
                                                                                                            Object v10_16 = v13_2.e();
                                                                                                            v8_1.a = v1_18;
                                                                                                            v8_1.b = v11_2;
                                                                                                            v8_1.c = v13_2;
                                                                                                            v8_1.d = v9_11;
                                                                                                            v8_1.e = v12_20;
                                                                                                            v8_1.f = v5_20;
                                                                                                            v8_1.g = v0_28;
                                                                                                            v8_1.h = v14_6;
                                                                                                            v8_1.i = v7_14;
                                                                                                            v8_1.j = v6_7;
                                                                                                            v8_1.l = v4_3;
                                                                                                            v8_1.m = v2_6;
                                                                                                            Object v17_15 = v0_28;
                                                                                                            v8_1.p = 22;
                                                                                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.d0(v10_16, v8_1) != v15_0) {
                                                                                                                v0_24 = v1_18;
                                                                                                                v10_11 = v7_14;
                                                                                                                v1_19 = v13_2;
                                                                                                                v7_17 = v17_15;
                                                                                                                v13_7 = v6_7;
                                                                                                                v1_19.f().clear();
                                                                                                                int v3_21 = com.yunke.helper.script.Script.a;
                                                                                                                java.util.List v6_21 = v3_21.n();
                                                                                                                java.util.List v34_5 = v3_21;
                                                                                                                int v3_22 = v1_19.f().size();
                                                                                                                Object v17_17 = v15_0;
                                                                                                                int v15_19 = new StringBuilder();
                                                                                                                kotlin.Triple v21_3 = v2_6;
                                                                                                                v15_19.append("session.logs==");
                                                                                                                v15_19.append(v3_22);
                                                                                                                com.yunke.util.j.a(v6_21, v15_19.toString());
                                                                                                                if (v4_3 != null) {
                                                                                                                    v2_21 = v21_3;
                                                                                                                    int v3_24 = kotlin.collections.CollectionsKt.minus(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.b, v12_20);
                                                                                                                    v6_22 = v34_5.n();
                                                                                                                    java.util.List v34_7 = v3_24;
                                                                                                                    int v3_25 = v11_2.getJoinNotice();
                                                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_25, "firstGroup.joinNotice");
                                                                                                                    v8_1.a = v0_24;
                                                                                                                    v8_1.b = v11_2;
                                                                                                                    v8_1.c = v1_19;
                                                                                                                    v8_1.d = v9_11;
                                                                                                                    v8_1.e = v12_20;
                                                                                                                    v8_1.f = v5_20;
                                                                                                                    v8_1.g = v7_17;
                                                                                                                    v8_1.h = v14_6;
                                                                                                                    v8_1.i = v10_11;
                                                                                                                    v8_1.j = v13_7;
                                                                                                                    v8_1.k = v6_22;
                                                                                                                    v8_1.l = v4_3;
                                                                                                                    v8_1.m = v2_21;
                                                                                                                    v8_1.p = 24;
                                                                                                                    v21_4 = v0_24;
                                                                                                                    int v0_36 = com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a.z(v3_25, v34_7, v8_1);
                                                                                                                    v15_0 = v17_17;
                                                                                                                    if (v0_36 != v15_0) {
                                                                                                                        v3_26 = v0_36;
                                                                                                                        v0_37 = v1_19;
                                                                                                                        v1_26 = v12_20;
                                                                                                                        int v12_22 = new StringBuilder();
                                                                                                                        java.util.List v34_8 = v0_37;
                                                                                                                        v12_22.append("群发助手=");
                                                                                                                        v12_22.append(v3_26);
                                                                                                                        com.yunke.util.j.a(v6_22, v12_22.toString());
                                                                                                                        v1_26.clear();
                                                                                                                        v1_26.addAll(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.b);
                                                                                                                        v3_0 = v2_21;
                                                                                                                        v12_2 = v4_3;
                                                                                                                        v4_0 = v5_20;
                                                                                                                        v2_2 = v7_17;
                                                                                                                        v5_15 = v10_11;
                                                                                                                        v7_13 = v14_6;
                                                                                                                        v6_17 = v21_4;
                                                                                                                        v14_2 = v1_26;
                                                                                                                        v10_8 = v8_1;
                                                                                                                        v8_0 = v13_7;
                                                                                                                        v13_2 = v34_8;
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v5_15, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.d)) {
                                                                                                                            v15_1 = v3_0;
                                                                                                                            v3_5 = v15_0;
                                                                                                                            v1_1 = v16_0;
                                                                                                                            v0_1 = v18_3;
                                                                                                                        } else {
                                                                                                                            return new kotlin.Triple(v9_11, v5_15, v8_0);
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    v8_1.a = v0_24;
                                                                                                                    v8_1.b = v11_2;
                                                                                                                    v8_1.c = v1_19;
                                                                                                                    v8_1.d = v9_11;
                                                                                                                    v8_1.e = v12_20;
                                                                                                                    v8_1.f = v5_20;
                                                                                                                    v8_1.g = v7_17;
                                                                                                                    v8_1.h = v14_6;
                                                                                                                    v8_1.i = v10_11;
                                                                                                                    v8_1.j = v13_7;
                                                                                                                    v8_1.l = v4_3;
                                                                                                                    Object v2_22 = v21_3;
                                                                                                                    v8_1.m = v2_22;
                                                                                                                    v8_1.p = 23;
                                                                                                                    v15_0 = v17_17;
                                                                                                                    if (v0_24.f(v8_1) != v15_0) {
                                                                                                                        v3_0 = v2_22;
                                                                                                                        v6_23 = v13_7;
                                                                                                                        v2_23 = v1_19;
                                                                                                                        v13_8 = v5_20;
                                                                                                                        v5_3 = v7_17;
                                                                                                                        v1_2 = v9_11;
                                                                                                                        v7_24 = v10_11;
                                                                                                                        v10_17 = v14_6;
                                                                                                                        v14_2 = v12_20;
                                                                                                                        v9_11 = v1_2;
                                                                                                                        v12_2 = v4_3;
                                                                                                                        v4_0 = v13_8;
                                                                                                                        v13_2 = v2_23;
                                                                                                                        v2_2 = v5_3;
                                                                                                                        v5_15 = v7_24;
                                                                                                                        v7_13 = v10_17;
                                                                                                                        v10_8 = v8_1;
                                                                                                                        v8_0 = v6_23;
                                                                                                                        v6_17 = v0_24;
                                                                                                                    } else {
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                            }
                                                                                                        } else {
                                                                                                            return new kotlin.Triple(v14_7, v7_14, v6_7);
                                                                                                        }
                                                                                                    } else {
                                                                                                    }
                                                                                                } else {
                                                                                                }
                                                                                            } else {
                                                                                                int v15_15 = com.yunke.helper.script.Script.a.n();
                                                                                                java.util.List v34_4 = v7_14;
                                                                                                kotlin.Triple v7_23 = new StringBuilder();
                                                                                                Object v17_13 = v3_5;
                                                                                                v7_23.append("再次添加------群成员管理失败---");
                                                                                                v7_23.append(v2_11);
                                                                                                com.yunke.util.j.c(v15_15, v7_23.toString());
                                                                                                v7_14 = v34_4;
                                                                                                v2_6 = v8_3;
                                                                                                v8_1 = v10_12;
                                                                                                v15_0 = v17_13;
                                                                                            }
                                                                                        } else {
                                                                                            v15_0 = v3_5;
                                                                                        }
                                                                                    } else {
                                                                                        int v15_17 = com.yunke.helper.script.Script.a.n();
                                                                                        Object v17_14 = v3_5;
                                                                                        int v3_17 = new StringBuilder();
                                                                                        kotlin.Triple v21_2 = v8_3;
                                                                                        v3_17.append("再次添加---点击群聊顶部更多失败---");
                                                                                        v3_17.append(v2_8);
                                                                                        com.yunke.util.j.c(v15_17, v3_17.toString());
                                                                                        v8_1 = v10_12;
                                                                                        v15_0 = v17_14;
                                                                                        v2_6 = v21_2;
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            return new kotlin.Triple(v9_11, v16_0, v10_9);
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    v2_5 = p35;
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "第一批不走群发送");
                                                                    v15_2 = v20_0;
                                                                    int v12_15 = com.yunke.rpa.api.By.a.q(v18_3).n0(v15_2);
                                                                    v8_1.a = v6_17;
                                                                    v8_1.b = v11_2;
                                                                    v8_1.c = v13_2;
                                                                    v8_1.d = v9_11;
                                                                    v8_1.e = v14_2;
                                                                    v8_1.f = v0_6;
                                                                    v8_1.g = v10_9;
                                                                    v8_1.h = v7_13;
                                                                    v8_1.i = v5_15;
                                                                    v8_1.j = v4_4;
                                                                    v8_1.l = v1_5;
                                                                    Object v17_3 = v0_6;
                                                                    v8_1.p = 12;
                                                                    java.util.List v34_3 = v1_5;
                                                                    v12_16 = v12_15.l0(1500, v8_1);
                                                                    if (v12_16 != v3_5) {
                                                                        v1_12 = v9_11;
                                                                        v0_13 = v14_2;
                                                                        v14_5 = v17_3;
                                                                        v9_12 = v8_1;
                                                                        v8_2 = v7_13;
                                                                        v7_15 = v5_15;
                                                                        v5_18 = v4_4;
                                                                        v4_5 = v34_3;
                                                                        int v24_1 = ((com.yunke.rpa.uni.UiObject) v12_16);
                                                                        if (v24_1 == 0) {
                                                                            v12_9 = v19_0;
                                                                            v9_11 = v1_12;
                                                                            v1_8 = v6_17;
                                                                            v6_19 = v7_15;
                                                                            v7_16 = v8_2;
                                                                            v8_1 = v9_12;
                                                                            v8_1.a = v1_8;
                                                                            v8_1.b = v11_2;
                                                                            v8_1.c = v13_2;
                                                                            v8_1.d = v9_11;
                                                                            v8_1.e = v0_13;
                                                                            v8_1.f = v14_5;
                                                                            v8_1.g = v10_9;
                                                                            v8_1.h = v7_16;
                                                                            v8_1.i = v6_19;
                                                                            v8_1.j = v5_18;
                                                                            v8_1.l = v4_5;
                                                                            v17_5 = v0_13;
                                                                            v8_1.p = 15;
                                                                            if (v1_8.f(v8_1) != v3_5) {
                                                                                v0_8 = v10_9;
                                                                                v10_10 = v7_16;
                                                                                v7_14 = v6_19;
                                                                                v6_7 = v5_18;
                                                                                v5_17 = v17_5;
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            v9_12.a = v6_17;
                                                                            v9_12.b = v11_2;
                                                                            v9_12.c = v13_2;
                                                                            v9_12.d = v1_12;
                                                                            v9_12.e = v0_13;
                                                                            v9_12.f = v14_5;
                                                                            v9_12.g = v10_9;
                                                                            v9_12.h = v8_2;
                                                                            v9_12.i = v7_15;
                                                                            v9_12.j = v5_18;
                                                                            v9_12.l = v4_5;
                                                                            v9_12.p = 13;
                                                                            String v28_1 = v9_12;
                                                                            if (com.yunke.rpa.uni.UiObject.C(v24_1, 0, 1, 0, v28_1, 4, 0) != v3_5) {
                                                                                v9_11 = v1_12;
                                                                                v1_16 = v6_17;
                                                                                v6_19 = v7_15;
                                                                                v7_16 = v8_2;
                                                                                v8_1 = v28_1;
                                                                                v8_1.a = v1_16;
                                                                                v8_1.b = v11_2;
                                                                                v8_1.c = v13_2;
                                                                                v8_1.d = v9_11;
                                                                                v8_1.e = v0_13;
                                                                                v8_1.f = v14_5;
                                                                                v8_1.g = v10_9;
                                                                                v8_1.h = v7_16;
                                                                                v8_1.i = v6_19;
                                                                                v8_1.j = v5_18;
                                                                                v8_1.l = v4_5;
                                                                                v8_1.p = 14;
                                                                                v17_4 = v0_13;
                                                                                v20_3 = v4_5;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v8_1) != v3_5) {
                                                                                    v4_8 = v5_18;
                                                                                    v1_8 = v1_16;
                                                                                    v12_9 = v19_0;
                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v12_9);
                                                                                    v5_18 = v4_8;
                                                                                    v0_13 = v17_4;
                                                                                    v4_5 = v20_3;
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
                                                            return new kotlin.Triple(v7_10, v1_1, v2_2);
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "返回首页失败");
                                                    return new kotlin.Triple(v10_0, v1_1, v2_2);
                                                }
                                            } else {
                                            }
                                        } else {
                                            v8_1.a = v6_2;
                                            v8_1.b = v4_41;
                                            v8_1.c = v14_33;
                                            v8_1.d = v13_0;
                                            v8_1.e = v12_0;
                                            v8_1.f = v11_53;
                                            v8_1.g = v0_87;
                                            v8_1.h = v1_129;
                                            v8_1.p = 7;
                                            v0_1 = "TextView";
                                            v1_1 = "";
                                            v11_1 = 1000;
                                            if (com.yunke.rpa.uni.UiObject.C(v2_0, 0, 1, 0, v8_1, 4, 0) != v3_5) {
                                                v10_0 = v13_0;
                                                v4_0 = v0_87;
                                                v6_1 = v11_53;
                                                v7_3 = v12_0;
                                                v5_2 = v6_2;
                                                v13_1 = v4_41;
                                                v2_2 = v1_129;
                                                v8_1.a = v5_2;
                                                v8_1.b = v13_1;
                                                v8_1.c = v14_33;
                                                v8_1.d = v10_0;
                                                v8_1.e = v7_3;
                                                v8_1.f = v6_1;
                                                v8_1.g = v4_0;
                                                v8_1.h = v2_2;
                                                v8_1.p = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(v11_1, v8_1) != v3_5) {
                                                    v11_0 = v19_10;
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v11_0);
                                                    v6_2 = v5_2;
                                                    v5_0 = v6_1;
                                                    v12_0 = v7_3;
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
                                int v15_27;
                                int v0_76 = v11_40.f();
                                Object v2_37 = new com.yunke.common.net.request.GroupOperateLogsBody();
                                v2_37.setOperateObjectType(1);
                                if (!android.text.TextUtils.isEmpty(v13_39.getNickname())) {
                                    v15_27 = v13_39.getNickname();
                                } else {
                                    v15_27 = "";
                                }
                                v2_37.setNickname(v15_27);
                                v2_37.setAddMemberStatus(1);
                                v0_76.add(0, v2_37);
                                v8_1.a = v14_39;
                                v8_1.b = v13_39;
                                v8_1.c = v11_40;
                                v8_1.d = v10_39;
                                v8_1.e = v7_44;
                                v8_1.f = v6_43;
                                v8_1.g = v4_29;
                                v8_1.h = v1_134;
                                v8_1.p = 4;
                                v2_10 = v14_39.v(v11_40, 1, v8_1);
                                if (v2_10 != v3_5) {
                                    Object v2_38 = ((String) v2_10);
                                    if (!android.text.TextUtils.isEmpty(v2_38)) {
                                        v13_39.setParentIdStr(v2_38);
                                        v13_39.setBdCreate(0);
                                        v11_40.f().clear();
                                        int v0_81 = com.yunke.helper.script.Script.a.n();
                                        int v15_29 = v11_40.f().size();
                                        int v12_32 = new StringBuilder();
                                        int v18_18 = v1_134;
                                        v12_32.append("parentIdStr===");
                                        v12_32.append(v2_38);
                                        v12_32.append("---session.logs===");
                                        v12_32.append(v15_29);
                                        com.yunke.util.j.a(v0_81, v12_32.toString());
                                        v1_134 = v18_18;
                                    } else {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "网络获取失败");
                                        return new kotlin.Triple(v10_39, "", v1_134);
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        int v12_23 = v1_0;
                        v15_0 = v3_5;
                        int v0_57 = com.yunke.helper.script.Script.a.n();
                        int v1_31 = new StringBuilder();
                        v1_31.append("---新建群聊选择好友失败---");
                        v1_31.append(v14_46);
                        com.yunke.util.j.c(v0_57, v1_31.toString());
                        v7_51.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.p(v11_46, v12_23.getId(), 2, 3, 0, 0, 0, 0, 0, v12_23.getParentIdStr(), v12_23.getNickname(), 248, 0));
                        v8_1.a = v10_39;
                        v8_1.b = v4_35;
                        v8_1.c = 0;
                        v8_1.d = 0;
                        v8_1.e = 0;
                        v8_1.f = 0;
                        v8_1.p = 2;
                        if (v11_46.u(v7_51, v8_1) != v15_0) {
                            v1_34 = v4_35;
                            v3_30 = v10_39;
                            return new kotlin.Triple(v3_30, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.e, v1_34);
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                int v1_138 = ((java.util.List) v8_1.f);
                v4_35 = ((java.util.List) v8_1.e);
                java.util.List v6_50 = ((java.util.List) v8_1.d);
                v7_51 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                Object v10_46 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v11_46 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v6_51 = v1_138;
                v1_0 = v10_46;
                v10_39 = v6_50;
                break;
            case 2:
                v1_34 = ((java.util.List) v8_1.b);
                v3_30 = ((java.util.List) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                return new kotlin.Triple(v3_30, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.e, v1_34);
            case 3:
                v1_134 = ((java.util.List) v8_1.h);
                v4_29 = ((String) v8_1.g);
                kotlin.Triple v7_48 = ((java.util.List) v8_1.f);
                Object v10_43 = ((java.util.List) v8_1.e);
                int v11_44 = ((java.util.List) v8_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_43 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v14_43 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                java.util.List v6_48 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v14_39 = v6_48;
                v6_43 = v7_48;
                v7_44 = v10_43;
                v10_39 = v11_44;
                v11_40 = v13_43;
                v13_39 = v14_43;
                v19_10 = "找到了知道了";
                v20_7 = "我知道了";
                break;
            case 4:
                v1_134 = ((java.util.List) v8_1.h);
                v4_29 = ((String) v8_1.g);
                v6_43 = ((java.util.List) v8_1.f);
                v7_44 = ((java.util.List) v8_1.e);
                v10_39 = ((java.util.List) v8_1.d);
                v11_40 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                v13_39 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v14_39 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v19_10 = "找到了知道了";
                v20_7 = "我知道了";
                break;
            case 5:
                int v1_131 = ((java.util.List) v8_1.h);
                v4_29 = ((String) v8_1.g);
                v6_43 = ((java.util.List) v8_1.f);
                v7_44 = ((java.util.List) v8_1.e);
                v10_39 = ((java.util.List) v8_1.d);
                v11_40 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                v13_39 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v14_39 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v2_30 = v1_131;
                v19_10 = "找到了知道了";
                v20_7 = "我知道了";
                break;
            case 6:
                v1_129 = ((java.util.List) v8_1.h);
                v4_29 = ((String) v8_1.g);
                v6_43 = ((java.util.List) v8_1.f);
                v7_44 = ((java.util.List) v8_1.e);
                v10_39 = ((java.util.List) v8_1.d);
                v11_40 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                v13_39 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v14_39 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v19_10 = "找到了知道了";
                break;
            case 7:
                int v1_127 = ((java.util.List) v8_1.h);
                v4_0 = ((String) v8_1.g);
                v6_1 = ((java.util.List) v8_1.f);
                v7_3 = ((java.util.List) v8_1.e);
                v10_0 = ((java.util.List) v8_1.d);
                int v11_38 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                v13_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v14_37 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v2_2 = v1_127;
                v0_1 = "TextView";
                v1_1 = "";
                v19_10 = "找到了知道了";
                v5_2 = v14_37;
                v14_33 = v11_38;
                v11_1 = 1000;
                break;
            case 8:
                int v1_125 = ((java.util.List) v8_1.h);
                v4_0 = ((String) v8_1.g);
                v6_1 = ((java.util.List) v8_1.f);
                v7_3 = ((java.util.List) v8_1.e);
                v10_0 = ((java.util.List) v8_1.d);
                int v11_36 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                v13_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v14_35 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v2_2 = v1_125;
                v0_1 = "TextView";
                v1_1 = "";
                v19_10 = "找到了知道了";
                v5_2 = v14_35;
                v14_33 = v11_36;
                break;
            case 9:
                int v1_123 = ((java.util.List) v8_1.h);
                v4_0 = ((String) v8_1.g);
                v6_3 = ((java.util.List) v8_1.f);
                kotlin.Triple v7_40 = ((java.util.List) v8_1.e);
                v10_0 = ((java.util.List) v8_1.d);
                int v11_34 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                v13_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v14_32 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v0_1 = "TextView";
                v5_4 = v14_32;
                v14_33 = v11_34;
                v11_0 = "找到了知道了";
                v12_0 = v7_40;
                v7_5 = v2_10;
                v2_2 = v1_123;
                v1_1 = "";
                break;
            case 10:
                int v1_121 = ((java.util.List) v8_1.g);
                v4_0 = ((String) v8_1.f);
                java.util.List v6_38 = ((java.util.List) v8_1.e);
                v7_10 = ((java.util.List) v8_1.d);
                v10_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v11_32 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_34 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v0_1 = "TextView";
                v5_4 = v13_34;
                v13_1 = v11_32;
                v11_0 = "找到了知道了";
                v12_0 = v6_38;
                v6_5 = v2_10;
                v2_2 = v1_121;
                v1_1 = "";
                break;
            case 11:
                java.util.ArrayList v4_23 = v8_1.l;
                java.util.List v6_36 = ((java.util.List) v8_1.j);
                kotlin.Triple v7_37 = ((String) v8_1.i);
                Object v10_33 = ((String) v8_1.h);
                int v11_30 = ((java.util.List) v8_1.g);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_32 = ((String) v8_1.f);
                v14_2 = ((java.util.List) v8_1.e);
                int v18_16 = v8_1.m;
                java.util.List v34_19 = ((java.util.List) v8_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v19_9 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_119 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v6_17 = v1_119;
                v1_5 = v4_23;
                v4_4 = v6_36;
                v16_0 = "";
                v0_6 = v13_32;
                v20_0 = "我知道了";
                v15_1 = v18_16;
                v9_11 = v34_19;
                v13_2 = v36_15;
                v18_3 = "TextView";
                v5_15 = v7_37;
                v7_13 = v10_33;
                v10_9 = v11_30;
                v11_2 = v19_9;
                v19_0 = "找到了知道了";
                break;
            case 12:
                java.util.ArrayList v4_22 = ((java.util.List) v8_1.j);
                java.util.List v6_34 = ((String) v8_1.i);
                kotlin.Triple v7_35 = ((String) v8_1.h);
                v10_9 = ((java.util.List) v8_1.g);
                int v11_28 = ((String) v8_1.f);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_30 = ((java.util.List) v8_1.e);
                int v14_29 = ((java.util.List) v8_1.d);
                int v18_15 = v8_1.l;
                java.util.List v34_18 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_14 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_108 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v5_18 = v4_22;
                v4_5 = v18_15;
                v18_3 = "TextView";
                v16_0 = "";
                v19_0 = "找到了知道了";
                v0_13 = v13_30;
                v13_2 = v34_18;
                v12_16 = v2_10;
                v9_12 = v8_1;
                v2_5 = "groupName";
                v8_2 = v7_35;
                v7_15 = v6_34;
                v6_17 = v1_108;
                v1_12 = v14_29;
                v14_5 = v11_28;
                v11_2 = v36_14;
                break;
            case 13:
                java.util.ArrayList v4_20 = ((java.util.List) v8_1.j);
                v6_19 = ((String) v8_1.i);
                v7_16 = ((String) v8_1.h);
                v10_9 = ((java.util.List) v8_1.g);
                int v11_26 = ((String) v8_1.f);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_28 = ((java.util.List) v8_1.e);
                int v14_27 = ((java.util.List) v8_1.d);
                int v18_14 = v8_1.l;
                java.util.List v34_17 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_13 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_16 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v5_18 = v4_20;
                v4_5 = v18_14;
                v18_3 = "TextView";
                v2_5 = "groupName";
                v16_0 = "";
                v19_0 = "找到了知道了";
                v0_13 = v13_28;
                v9_11 = v14_27;
                v13_2 = v34_17;
                v14_5 = v11_26;
                v11_2 = v36_13;
                break;
            case 14:
                v4_8 = ((java.util.List) v8_1.j);
                v6_19 = ((String) v8_1.i);
                v7_16 = ((String) v8_1.h);
                v10_9 = ((java.util.List) v8_1.g);
                int v11_24 = ((String) v8_1.f);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_26 = ((java.util.List) v8_1.e);
                int v14_25 = ((java.util.List) v8_1.d);
                int v18_12 = v8_1.l;
                java.util.List v34_16 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v2_5 = "groupName";
                v16_0 = "";
                v19_0 = "找到了知道了";
                v17_4 = v13_26;
                v9_11 = v14_25;
                v20_3 = v18_12;
                v13_2 = v34_16;
                v18_3 = "TextView";
                v14_5 = v11_24;
                v11_2 = v36_12;
                break;
            case 15:
                java.util.ArrayList v4_17 = ((java.util.List) v8_1.j);
                v6_19 = ((String) v8_1.i);
                v7_16 = ((String) v8_1.h);
                v10_9 = ((java.util.List) v8_1.g);
                int v11_22 = ((String) v8_1.f);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_24 = ((java.util.List) v8_1.e);
                int v14_23 = ((java.util.List) v8_1.d);
                int v18_11 = v8_1.l;
                java.util.List v34_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v5_18 = v4_17;
                v4_5 = v18_11;
                v18_3 = "TextView";
                v2_5 = "groupName";
                v16_0 = "";
                v17_5 = v13_24;
                v9_11 = v14_23;
                v13_2 = v34_15;
                v14_5 = v11_22;
                v11_2 = v36_10;
                break;
            case 16:
                v4_4 = ((java.util.List) v8_1.j);
                v6_18 = ((String) v8_1.i);
                v7_13 = ((String) v8_1.h);
                v10_9 = ((java.util.List) v8_1.g);
                int v11_20 = ((String) v8_1.f);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_22 = ((java.util.List) v8_1.e);
                int v14_19 = ((java.util.List) v8_1.d);
                int v18_10 = v8_1.l;
                java.util.List v34_13 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_9 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v16_0 = "";
                v19_0 = "找到了知道了";
                v9_11 = v14_19;
                v20_0 = "我知道了";
                v0_7 = v18_10;
                v12_4 = v2_10;
                v18_3 = "TextView";
                v5_16 = v11_20;
                v14_2 = v13_22;
                v13_2 = v34_13;
                v2_5 = "groupName";
                v11_2 = v36_9;
                break;
            case 17:
                java.util.ArrayList v4_14 = v8_1.l;
                v6_7 = ((java.util.List) v8_1.j);
                v7_14 = ((String) v8_1.i);
                Object v10_25 = ((String) v8_1.h);
                int v11_16 = ((java.util.List) v8_1.g);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_20 = ((String) v8_1.f);
                int v14_17 = ((java.util.List) v8_1.e);
                int v18_9 = v8_1.m;
                java.util.List v34_12 = ((java.util.List) v8_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v19_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_69 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v2_5 = "groupName";
                v16_0 = "";
                v0_23 = v11_16;
                v11_2 = v19_7;
                v9_11 = v34_12;
                v19_0 = "找到了知道了";
                v12_20 = v14_17;
                v14_6 = v10_25;
                v10_12 = v8_1;
                v8_3 = v18_9;
                v18_3 = "TextView";
                v5_19 = v4_14;
                v4_10 = v1_69;
                v1_17 = v13_20;
                v13_2 = v36_8;
                break;
            case 18:
                v4_3 = v8_1.l;
                v6_7 = ((java.util.List) v8_1.j);
                v7_14 = ((String) v8_1.i);
                Object v10_23 = ((String) v8_1.h);
                int v11_14 = ((java.util.List) v8_1.g);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_17 = ((String) v8_1.f);
                int v14_15 = ((java.util.List) v8_1.e);
                int v18_8 = v8_1.m;
                java.util.List v34_11 = ((java.util.List) v8_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v19_6 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_18 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v16_0 = "";
                v0_28 = v11_14;
                v20_0 = "我知道了";
                v11_2 = v19_6;
                v9_11 = v34_11;
                v15_7 = v2_10;
                v19_0 = "找到了知道了";
                v12_20 = v14_15;
                v2_5 = "groupName";
                v14_6 = v10_23;
                v10_12 = v8_1;
                v8_3 = v18_8;
                v18_3 = "TextView";
                v5_20 = v13_17;
                v13_2 = v36_7;
                break;
            case 19:
                v4_3 = v8_1.l;
                v6_7 = ((java.util.List) v8_1.j);
                v7_14 = ((String) v8_1.i);
                Object v10_21 = ((String) v8_1.h);
                int v11_12 = ((java.util.List) v8_1.g);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_15 = ((String) v8_1.f);
                int v14_13 = ((java.util.List) v8_1.e);
                int v18_7 = v8_1.m;
                java.util.List v34_10 = ((java.util.List) v8_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v19_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_18 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v16_0 = "";
                v0_28 = v11_12;
                v20_0 = "我知道了";
                v11_2 = v19_5;
                v9_11 = v34_10;
                v19_0 = "找到了知道了";
                v12_20 = v14_13;
                v14_6 = v10_21;
                v10_12 = v8_1;
                v8_3 = v18_7;
                v18_3 = "TextView";
                v5_20 = v13_15;
                v13_2 = v36_6;
                break;
            case 20:
                v4_3 = v8_1.l;
                v6_7 = ((java.util.List) v8_1.i);
                v7_20 = ((String) v8_1.h);
                Object v10_19 = ((java.util.List) v8_1.g);
                int v11_10 = ((String) v8_1.f);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_13 = ((java.util.List) v8_1.e);
                v14_7 = ((java.util.List) v8_1.d);
                int v18_6 = v8_1.m;
                java.util.List v34_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_43 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v18_3 = "TextView";
                v5_21 = v10_19;
                v10_12 = v8_1;
                v8_3 = v18_6;
                v0_29 = v1_43;
                v16_0 = "";
                v19_0 = "找到了知道了";
                v12_20 = v13_13;
                v20_0 = "我知道了";
                v1_21 = v34_9;
                v15_0 = v3_5;
                v13_5 = v11_10;
                v11_2 = v36_5;
                v3_6 = v2_10;
                break;
            case 21:
                v4_3 = v8_1.l;
                v6_7 = ((java.util.List) v8_1.j);
                v7_14 = ((String) v8_1.i);
                Object v10_14 = ((String) v8_1.h);
                int v11_6 = ((java.util.List) v8_1.g);
                v13_5 = ((String) v8_1.f);
                int v14_9 = ((java.util.List) v8_1.e);
                int v18_5 = v8_1.m;
                java.util.List v34_6 = ((java.util.List) v8_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v19_3 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                v1_18 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v0_30 = v36_4;
                v16_0 = "";
                v2_16 = v10_14;
                v20_0 = "我知道了";
                v15_0 = v3_5;
                v10_12 = v8_1;
                v8_6 = v18_5;
                v18_3 = "TextView";
                v5_21 = v11_6;
                v11_2 = v19_3;
                v19_0 = "找到了知道了";
                v12_20 = v14_9;
                v14_7 = v34_6;
                break;
            case 22:
                v4_3 = v8_1.l;
                v6_7 = ((java.util.List) v8_1.j);
                kotlin.Triple v7_12 = ((String) v8_1.i);
                Object v10_7 = ((String) v8_1.h);
                int v11_4 = ((java.util.List) v8_1.g);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v13_4 = ((String) v8_1.f);
                int v14_4 = ((java.util.List) v8_1.e);
                int v18_4 = v8_1.m;
                java.util.List v34_2 = ((java.util.List) v8_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v19_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_15 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v10_11 = v7_12;
                v7_17 = v11_4;
                v11_2 = v19_1;
                v19_0 = "找到了知道了";
                v12_20 = v14_4;
                v14_6 = v10_7;
                v0_24 = v1_15;
                v16_0 = "";
                v20_0 = "我知道了";
                v2_6 = v18_4;
                v9_11 = v34_2;
                v1_19 = v36_2;
                v15_0 = v3_5;
                v18_3 = "TextView";
                v5_20 = v13_4;
                break;
            case 23:
                v4_3 = v8_1.l;
                v6_23 = ((java.util.List) v8_1.j);
                v7_24 = ((String) v8_1.i);
                v10_17 = ((String) v8_1.h);
                int v11_48 = ((java.util.List) v8_1.g);
                v13_8 = ((String) v8_1.f);
                v14_2 = ((java.util.List) v8_1.e);
                int v18_17 = v8_1.m;
                java.util.List v34_20 = ((java.util.List) v8_1.d);
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_16 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                int v19_14 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_149 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v2_23 = v36_16;
                v0_24 = v1_149;
                v16_0 = "";
                v20_0 = "我知道了";
                v1_2 = v34_20;
                v15_0 = v3_5;
                v3_0 = v18_17;
                v18_3 = "TextView";
                v5_3 = v11_48;
                v11_2 = v19_14;
                v19_0 = "找到了知道了";
                break;
            case 24:
                v4_3 = v8_1.l;
                v6_22 = ((String) v8_1.k);
                v13_7 = ((java.util.List) v8_1.j);
                v10_11 = ((String) v8_1.i);
                int v11_18 = ((String) v8_1.h);
                v7_17 = ((java.util.List) v8_1.g);
                int v14_21 = ((String) v8_1.f);
                java.util.List v34_14 = v8_1.m;
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v36_11 = ((java.util.List) v8_1.e);
                int v18_13 = ((java.util.List) v8_1.d);
                int v19_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v8_1.c);
                String v20_6 = ((com.yunke.common.net.entity.GroupSettingEntity) v8_1.b);
                int v1_111 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v8_1.a);
                kotlin.ResultKt.throwOnFailure(v2_10);
                v21_4 = v1_111;
                v16_0 = "";
                v9_11 = v18_13;
                v0_37 = v19_8;
                v1_26 = v36_11;
                v18_3 = "TextView";
                v19_0 = "找到了知道了";
                v5_20 = v14_21;
                v14_6 = v11_18;
                v11_2 = v20_6;
                v20_0 = "我知道了";
                v15_0 = v3_5;
                v3_26 = v2_10;
                v2_21 = v34_14;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v15_0;
    }

    public final Object t(com.yunke.common.net.entity.TaskEntity p30, com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession p31, kotlin.coroutines.Continuation p32)
    {
        int v1_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v2_0;
        if (!(p32 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$h)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$h(this, p32);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$h) p32);
            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$h) p32).k;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript$h) p32).k = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Object v13_1;
        java.util.ArrayList v12_1;
        int v1_2;
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript v14_1;
        kotlin.collections.ArrayDeque v11_1;
        kotlin.jvm.internal.Ref$ObjectRef v10_1;
        int v4_3;
        int v8_0;
        com.yunke.common.net.entity.GroupSettingEntity v9_1;
        int v0_3;
        int v4_1;
        int v0_8;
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
                    com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.b.clear();
                    if (v8_0 == 0) {
                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.h = v7_0;
                        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.c.clear();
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
                                    v0_7 = v14_1.s(v9_1, 500, v12_1, v1_1);
                                    if (v0_7 != v3_0) {
                                        int v5_6 = v1_1;
                                        v1_2 = v12_1;
                                        int v0_17 = ((kotlin.Triple) v0_7);
                                        v0_17.component1();
                                        int v6_12 = ((String) v0_17.component2());
                                        int v0_19 = ((java.util.List) v0_17.component3());
                                        if ((android.text.TextUtils.isEmpty(v6_12)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v6_12, com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.e))) {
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
                                                    if (v14_1.u(v12_1, v1_1) != v3_0) {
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
                                                            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.c.addAll(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.b);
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
                                                            v12_19.append(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.h);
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
                                                            com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.h = (com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.h + 1);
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
                                v12_1.f().add(com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.p(v16_0, v9_1.getId(), 3, 0, 0, 0, 0, 0, 0, v9_1.getParentIdStr(), v9_1.getNickname(), 252, 0));
                                v1_1.a = v14_1;
                                v1_1.b = v13_1;
                                v1_1.c = v12_1;
                                v1_1.d = v11_1;
                                v1_1.e = 0;
                                v1_1.f = 0;
                                v1_1.g = v8_0;
                                v1_1.k = 4;
                                if (v14_1.u(v12_1, v1_1) != v3_0) {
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
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v1_1.a);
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
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v1_1.a);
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
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 4:
                int v4_15 = v1_1.g;
                int v8_8 = ((kotlin.collections.ArrayDeque) v1_1.d);
                com.yunke.common.net.entity.GroupSettingEntity v9_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil$GroupSettingSession) v1_1.c);
                kotlin.jvm.internal.Ref$ObjectRef v10_6 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                kotlin.collections.ArrayDeque v11_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v1_1.a);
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
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v1_1.a);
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
                v14_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript) v1_1.a);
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

    public final void x(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.f = p2;
        return;
    }

    public final void y(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.g = p2;
        return;
    }

    public final void z(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.wework.weworkGroup.WeworkAddGroupThreeScript.e = p2;
        return;
    }
}
