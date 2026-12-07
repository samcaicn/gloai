package com.yunke.helper.ui.wxWindows;
public final class FloatWindowManager {
    public static final com.yunke.helper.ui.wxWindows.FloatWindowManager a = None;
    private static final String b = "com.tencent.wework.msg.controller.ExternalContactMessageListActivity";
    private static final String c = "com.tencent.wework.msg.controller.ExternalGroupMessageListActivity";
    private static final String d = "com.tencent.wework.msg.controller.DepartmentGropMessageListActivity";
    private static final String e = "com.tencent.wework.msg.controller.MessageListActivity";
    private static final String f = "com.xingin.im.ui.activity.ChatActivity";
    private static final String g = "com.xingin.im.ui.activity.GroupChatActivity";
    private static volatile com.yunke.common.net.entity.TaskEntity h = None;
    private static volatile long i = 0;
    private static final long j = 15000;
    public static final int k;

    static FloatWindowManager()
    {
        com.yunke.helper.ui.wxWindows.FloatWindowManager.a = new com.yunke.helper.ui.wxWindows.FloatWindowManager();
        com.yunke.helper.ui.wxWindows.FloatWindowManager.k = 8;
        return;
    }

    private FloatWindowManager()
    {
        return;
    }

    private final boolean A(com.yunke.common.net.entity.TaskEntity p8)
    {
        long v0_0 = com.yunke.util.LogUtils.a;
        boolean v1_4 = p8.getTaskKey();
        int v2_2 = new StringBuilder();
        v2_2.append("---showTaskWindowInternal---taskKey=");
        v2_2.append(v1_4);
        v0_0.c(v2_2.toString());
        int v2_0 = 1;
        if ((com.yunke.helper.ui.FloatWindowUtil.M()) && ((com.yunke.helper.ui.FloatWindowUtil.Q().U() == null) && ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) && (!com.yunke.helper.script.Script.a.o())))) {
            String v4_5;
            if (com.yhao.floatwindow.d.g("fl_window_latest_task") == null) {
                v4_5 = 1;
            } else {
                String v4_3 = com.yhao.floatwindow.d.g("fl_window_latest_task");
                if ((v4_3 == null) || (v4_3.h())) {
                    v4_5 = 0;
                }
            }
            String v5_2 = new StringBuilder();
            v5_2.append("---FloatWindow.get(FL_WINDOW_LATEST_TASK).isShowing--");
            v5_2.append(v4_5);
            v0_0.c(v5_2.toString());
            if (v4_5 != null) {
                if (!com.yunke.util.TaskAutoManager.a.k()) {
                    if (!android.text.TextUtils.isEmpty(p8.getTaskKey())) {
                        String v8_4 = p8.getTaskKey();
                        StringBuilder v3_3 = new StringBuilder();
                        v3_3.append("---showTaskWindowInternal--触发弹窗---taskKey=");
                        v3_3.append(v8_4);
                        v0_0.c(v3_3.toString());
                        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_latest_task", com.yunke.helper.UiApp.mContext);
                        com.yunke.common.utils.b0.r("key_window_show_time", System.currentTimeMillis());
                        return 1;
                    } else {
                        com.yunke.util.j.d("-----taskKey 为空，不去处理");
                        return 0;
                    }
                } else {
                    com.yunke.util.j.d("-----isAutoTaskRunning---，不去处理");
                    return 0;
                }
            } else {
                com.yunke.util.j.d("当前已经弹出：FL_WINDOW_LATEST_TASK");
                return 0;
            }
        } else {
            String v8_13;
            if (com.yunke.helper.ui.FloatWindowUtil.Q().U() == null) {
                v8_13 = 0;
            } else {
                v8_13 = 1;
            }
            if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
                v2_0 = 0;
            }
            boolean v1_0 = com.yunke.helper.script.Script.a.o();
            String v4_1 = new StringBuilder();
            v4_1.append("---showTaskWindowInternal---两个弹窗时间小于30秒、老脚本任务在执行、新脚本任务在执行都不弹窗----");
            v4_1.append(v8_13);
            v4_1.append("---");
            v4_1.append(v2_0);
            v4_1.append("----");
            v4_1.append(v1_0);
            v0_0.c(v4_1.toString());
            return 0;
        }
    }

    private final boolean C(com.yunke.common.net.entity.TaskEntity p7)
    {
        retrofit2.Call v0_0 = p7.getTaskKey();
        if ((v0_0 != null) && (v0_0.length() != 0)) {
            retrofit2.Call v0_6 = System.currentTimeMillis();
            if ((v0_6 - com.yunke.helper.ui.wxWindows.FloatWindowManager.i) >= 15000) {
                com.yunke.helper.ui.wxWindows.FloatWindowManager.i = v0_6;
                com.yunke.helper.ui.wxWindows.FloatWindowManager$verifyTaskWindowAndShow$1 v1_0 = p7.getTaskKey();
                String v2_2 = new StringBuilder();
                v2_2.append("---verifyTaskWindowAndShow---发起服务端校验---taskKey=");
                v2_2.append(v1_0);
                com.yunke.util.LogUtils.a.c(v2_2.toString());
                com.yunke.common.net.d.with().X0(new com.yunke.common.net.request.TaskKeyBody().taskKey(p7.getTaskKey())).enqueue(new com.yunke.helper.ui.wxWindows.FloatWindowManager$verifyTaskWindowAndShow$1(p7));
                return 1;
            } else {
                String v7_1 = p7.getTaskKey();
                retrofit2.Call v0_5 = (v0_6 - com.yunke.helper.ui.wxWindows.FloatWindowManager.i);
                String v4_4 = new StringBuilder();
                v4_4.append("---verifyTaskWindowAndShow---校验进行中，跳过本次---taskKey=");
                v4_4.append(v7_1);
                v4_4.append("---elapsed=");
                v4_4.append(v0_5);
                v4_4.append("ms");
                com.yunke.util.LogUtils.a.c(v4_4.toString());
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static final synthetic long a(com.yunke.helper.ui.wxWindows.FloatWindowManager p0, String p1)
    {
        return p0.r(p1);
    }

    public static final synthetic void b(com.yunke.helper.ui.wxWindows.FloatWindowManager p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.t(p1);
        return;
    }

    public static final synthetic void c(long p0)
    {
        com.yunke.helper.ui.wxWindows.FloatWindowManager.i = p0;
        return;
    }

    public static final synthetic boolean d(com.yunke.helper.ui.wxWindows.FloatWindowManager p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        return p0.A(p1);
    }

    private final Integer f()
    {
        Integer v0_0 = com.yunke.helper.action.WechatCurrentActivity.e();
        if (v0_0 != null) {
            if (!kotlin.text.StringsKt.contains$default(v0_0, "com.tencent.mm", 0, 2, 0)) {
                if (!kotlin.text.StringsKt.contains$default(v0_0, "com.tencent.wework", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.contains$default(v0_0, "com.ss.android.ugc.aweme", 0, 2, 0)) {
                        if (!kotlin.text.StringsKt.contains$default(v0_0, "com.xingin.xhs", 0, 2, 0)) {
                            return 0;
                        } else {
                            return Integer.valueOf(2);
                        }
                    } else {
                        return Integer.valueOf(1);
                    }
                } else {
                    return Integer.valueOf(3);
                }
            } else {
                return Integer.valueOf(0);
            }
        } else {
            return 0;
        }
    }

    private final boolean i()
    {
        boolean v0_1 = com.yhao.floatwindow.d.g("fl_window_latest_task");
        if ((!v0_1) || (v0_1.h() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean j()
    {
        int v0_0 = com.yunke.common.net.PrivateDomainAddress.a;
        int v2 = 0;
        if (!v0_0.p()) {
            if (v0_0.q()) {
                return com.yunke.common.utils.b0.b("toggle_auto_verify", 1);
            }
        } else {
            int v0_3 = com.yunke.common.utils.b0.h("key_windown_main_menu", "");
            if (!android.text.TextUtils.isEmpty(v0_3)) {
                int v1_7;
                Object v4_1 = new StringBuilder();
                v4_1.append("---getChattingWindowMenu--");
                v4_1.append(v0_3);
                com.yunke.util.LogUtils.a.c(v4_1.toString());
                int v0_5 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(v0_3, new com.yunke.helper.ui.wxWindows.FloatWindowManager$isOpenAddressAdd$type$1().getType()));
                if (v0_5 == 0) {
                    v1_7 = 0;
                } else {
                    v1_7 = new java.util.ArrayList();
                    int v0_6 = v0_5.iterator();
                    while (v0_6.hasNext()) {
                        Object v4_6 = v0_6.next();
                        boolean v5_2 = ((com.yunke.common.net.entity.WindowFunctionEntity) v4_6);
                        if ((v5_2.getValue() == 1) && (kotlin.jvm.internal.Intrinsics.areEqual(v5_2.getName(), "自动验证消息-新版"))) {
                            v1_7.add(v4_6);
                        }
                        return 0;
                    }
                }
                if ((v1_7 == 0) || (v1_7.isEmpty())) {
                    v2 = 1;
                }
                return (v2 ^ 1);
            }
        }
        return 0;
    }

    private final boolean o()
    {
        com.yunke.util.LogUtils v0_1 = new kotlin.text.Regex("[（(]\\d+[）)]");
        String v1_1 = com.yunke.rpa.api.By.a;
        int v5 = 1;
        String v2_2 = v1_1.X("com.tencent.wework:id/nro").m("android.widget.TextView").d0("com.tencent.wework").w0(1).P(-1);
        String v7 = "";
        if (v2_2 == null) {
            String v1_6 = com.yunke.rpa.uni.BySelector.G(v1_1.n(0, 0, com.blankj.utilcode.util.g1.d(), ((int) (((double) com.blankj.utilcode.util.g1.g()) * 4591870180066957722))).m("android.widget.TextView").d0("com.tencent.wework").w0(1), 0, 1, 0);
            if (v1_6 != null) {
                if (!v1_6.isEmpty()) {
                    String v1_7 = v1_6.iterator();
                    String v2_8 = "";
                    while (v1_7.hasNext()) {
                        String v3_3 = ((com.yunke.rpa.uni.UiObject) v1_7.next()).Q0();
                        if (v3_3 == null) {
                            v3_3 = "";
                        }
                        boolean v4_1 = v0_1.containsMatchIn(v3_3);
                        if ((v4_1) && (v2_8.length() == 0)) {
                            v2_8 = v3_3;
                        }
                        if (v4_1) {
                            v7 = v2_8;
                        }
                    }
                    v7 = v2_8;
                    v5 = 0;
                }
                String v1_9 = new StringBuilder();
                v1_9.append("---isWeworkGroupChattingByTitle--fallback--title=");
                v1_9.append(v7);
                v1_9.append("--isGroup=");
                v1_9.append(v5);
                com.yunke.util.LogUtils.a.c(v1_9.toString());
                return v5;
            } else {
                return 0;
            }
        } else {
            String v1_11 = v2_2.Q0();
            if (v1_11 != null) {
                v7 = v1_11;
            }
            com.yunke.util.LogUtils v0_3 = v0_1.containsMatchIn(v7);
            String v2_13 = new StringBuilder();
            v2_13.append("---isWeworkGroupChattingByTitle--byId--title=");
            v2_13.append(v7);
            v2_13.append("--isGroup=");
            v2_13.append(v0_3);
            com.yunke.util.LogUtils.a.c(v2_13.toString());
            return v0_3;
        }
    }

    private final long r(String p7)
    {
        long v0 = 0;
        try {
            if ((p7 != null) && (p7.length() != 0)) {
                if (!kotlin.text.StringsKt.contains$default(p7, "+", 0, 2, 0)) {
                    v0 = com.yunke.common.utils.e.E(p7);
                } else {
                    v0 = com.yunke.common.utils.e.C(p7);
                    return v0;
                }
            }
        } catch (Exception) {
        }
        return v0;
    }

    private final String s(int p3)
    {
        if (p3 == null) {
            return "1";
        } else {
            if (p3 == 1) {
                return "4";
            } else {
                if (p3 == 2) {
                    return "5";
                } else {
                    if (p3 == 3) {
                        return "2";
                    } else {
                        return "1";
                    }
                }
            }
        }
    }

    private final void t(com.yunke.common.net.entity.TaskEntity p1)
    {
        com.yunke.helper.ui.wxWindows.FloatWindowManager.h = p1;
        return;
    }

    private final boolean v()
    {
        boolean v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("---showGlobalTaskWindowUnified---");
        int v2_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
        int v3_13 = com.yunke.login.l0.C().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_13, "getNotNullAPPUser().userId");
        String v1_2 = com.yunke.helper.autoTask.TaskWindowsManager.a.h(v2_1, v3_13, kotlin.collections.CollectionsKt.listOf(new String[] {"1", "2", "4", "5"})));
        if ((v1_2 != null) && (!v1_2.isEmpty())) {
            boolean v0_1 = v1_2.iterator();
            int v3_5 = 0;
            while(true) {
                int v5_0 = 0;
                if (!v0_1.hasNext()) {
                    break;
                }
                String v4_12 = v0_1.next();
                int v7_3 = (v3_5 + 1);
                if (v3_5 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                int v10_0;
                String v4_13 = ((com.yunke.repository.db.table.TaskWindowsModel) v4_12);
                StringBuilder v6_5 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.util.GsonUtils.a.a(v4_13.getTaskEntityJson(), com.yunke.common.net.entity.TaskEntity));
                String v9_1 = v4_13.getTaskKey();
                String v4_14 = v4_13.getTaskTypeQ();
                if (v6_5 == null) {
                    v10_0 = 0;
                } else {
                    v10_0 = Integer.valueOf(v6_5.getIsPopup());
                }
                if (v6_5 != null) {
                    v5_0 = v6_5.getTaskType();
                }
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append("---showGlobalTaskWindowUnified---list[");
                v6_1.append(v3_5);
                v6_1.append("]---taskKey=");
                v6_1.append(v9_1);
                v6_1.append("---taskTypeQ=");
                v6_1.append(v4_14);
                v6_1.append("---isPopup=");
                v6_1.append(v10_0);
                v6_1.append("---taskType=");
                v6_1.append(v5_0);
                com.yunke.util.LogUtils.a.c(v6_1.toString());
                v3_5 = v7_3;
            }
            boolean v0_2 = v1_2.iterator();
            while (v0_2.hasNext()) {
                int v3_8 = v0_2.next();
                String v4_9 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.util.GsonUtils.a.a(((com.yunke.repository.db.table.TaskWindowsModel) v3_8).getTaskEntityJson(), com.yunke.common.net.entity.TaskEntity));
                if ((v4_9 != null) && (v4_9.getIsPopup() == 2)) {
                    v5_0 = v3_8;
                    break;
                }
            }
            int v5_2 = ((com.yunke.repository.db.table.TaskWindowsModel) v5_0);
            if (v5_2 != 0) {
                boolean v0_5 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.util.GsonUtils.a.a(v5_2.getTaskEntityJson(), com.yunke.common.net.entity.TaskEntity));
                if (v0_5) {
                    return this.C(v0_5);
                } else {
                    return 0;
                }
            } else {
                String v1_5 = v1_2.size();
                int v3_11 = new StringBuilder();
                v3_11.append("---showGlobalTaskWindowUnified---跨平台任务里没有 isPopup=2 的全局任务，跳过（共 ");
                v3_11.append(v1_5);
                v3_11.append(" 条，全为 isPopup=1 平台内任务）");
                com.yunke.util.LogUtils.a.c(v3_11.toString());
                return 0;
            }
        } else {
            v0_0.c("---showGlobalTaskWindowUnified---跨平台任务列表为空，跳过");
            return 0;
        }
    }

    public static synthetic void x(com.yunke.helper.ui.wxWindows.FloatWindowManager p0, int p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.w(p1, p2, p3);
        return;
    }

    private final boolean y(String p8)
    {
        com.yunke.util.LogUtils v1_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
        String v2_3 = com.yunke.login.l0.C().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getNotNullAPPUser().userId");
        String v0_1 = com.yunke.helper.autoTask.TaskWindowsManager.a.k(v1_0, v2_3, p8);
        if (v0_1 != null) {
            com.yunke.util.LogUtils v3_2 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.util.GsonUtils.a.a(v0_1.getTaskEntityJson(), com.yunke.common.net.entity.TaskEntity));
            if (v3_2 != null) {
                String v0_2 = v0_1.getTaskKey();
                int v4_1 = v3_2.getIsPopup();
                String v5_1 = v3_2.getTaskType();
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append("---showPlatformTaskWindow---taskTypeQ=");
                v6_1.append(p8);
                v6_1.append(" 命中---taskKey=");
                v6_1.append(v0_2);
                v6_1.append("---isPopup=");
                v6_1.append(v4_1);
                v6_1.append("---taskType=");
                v6_1.append(v5_1);
                com.yunke.util.LogUtils.a.c(v6_1.toString());
                return this.C(v3_2);
            } else {
                String v0_3 = v0_1.getTaskKey();
                int v4_3 = new StringBuilder();
                v4_3.append("---showPlatformTaskWindow---taskTypeQ=");
                v4_3.append(p8);
                v4_3.append(" taskKey=");
                v4_3.append(v0_3);
                v4_3.append(" JSON 反序列化失败");
                com.yunke.util.LogUtils.a.c(v4_3.toString());
                return 0;
            }
        } else {
            com.yunke.util.LogUtils v3_5 = new StringBuilder();
            v3_5.append("---showPlatformTaskWindow---taskTypeQ=");
            v3_5.append(p8);
            v3_5.append(" 平台内无任务");
            com.yunke.util.LogUtils.a.c(v3_5.toString());
            return 0;
        }
    }

    public final void B()
    {
        String v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("---showWindow--");
        if (com.yunke.common.utils.b0.b("fl_main_window", 1)) {
            String v1_16 = com.yunke.helper.script.Script.a;
            if ((!v1_16.o()) && ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) && (!com.yunke.util.TaskAutoManager.a.l()))) {
                if (!this.i()) {
                    String v1_10 = com.yunke.helper.action.WechatCurrentActivity.t();
                    if ((com.yunke.helper.task.TaskId.get().autoRun) || (com.yunke.helper.task.TaskId.get().mCurrentId >= 0)) {
                        String v4_3 = new StringBuilder();
                        v4_3.append("---showWindow--2222--homeApp");
                        v4_3.append(v1_10);
                        v4_3.append("---TaskId.get().autoRun");
                        v4_3.append(com.yunke.helper.task.TaskId.get().autoRun);
                        v4_3.append("---TaskId.get().mCurrentId");
                        v4_3.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                        v0_0.c(v4_3.toString());
                        this.h();
                        return;
                    } else {
                        String v4_5;
                        String v2_18 = this.f();
                        android.app.Application v3_9 = com.yunke.helper.action.WechatCurrentActivity.e();
                        if (v2_18 == null) {
                            v4_5 = "null(不在四平台/页面未识别)";
                        } else {
                            v4_5 = com.yunke.helper.ui.wxWindows.FloatWindowManager.a.s(v2_18.intValue());
                            if (v4_5 == null) {
                            }
                        }
                        if (v3_9 == null) {
                            v3_9 = "空";
                        }
                        String v5_3 = new StringBuilder();
                        v5_3.append("---showWindow---detectCurrentPlatform=");
                        v5_3.append(v4_5);
                        v5_3.append("---page=");
                        v5_3.append(v3_9);
                        v0_0.c(v5_3.toString());
                        if (v2_18 != null) {
                            android.app.Application v3_12 = this.s(v2_18.intValue());
                            String v4_8 = new StringBuilder();
                            v4_8.append("---showWindow---平台内弹窗---platform=");
                            v4_8.append(v2_18);
                            v4_8.append("---taskTypeQ=");
                            v4_8.append(v3_12);
                            v0_0.c(v4_8.toString());
                            String v4_10 = this.y(v3_12);
                            StringBuilder v6_2 = new StringBuilder();
                            v6_2.append("---showWindow---平台内弹窗结果---platform=");
                            v6_2.append(v2_18);
                            v6_2.append("---taskTypeQ=");
                            v6_2.append(v3_12);
                            v6_2.append("---verifyStarted=");
                            v6_2.append(v4_10);
                            v0_0.c(v6_2.toString());
                            if (v4_10 != null) {
                                return;
                            }
                        }
                        String v2_1;
                        if (v2_18 != null) {
                            v2_1 = "平台内无任务";
                        } else {
                            v2_1 = "页面未识别到四平台";
                        }
                        android.app.Application v3_3 = new StringBuilder();
                        v3_3.append("---showWindow---进入全局兜底---reason=");
                        v3_3.append(v2_1);
                        v0_0.c(v3_3.toString());
                        if (!this.v()) {
                            if (v1_10 != null) {
                                v0_0.c("---showWindow--1111");
                                com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_menu_home_move", com.yunke.helper.UiApp.mContext);
                                v0_0.c("---弹出FL_MENU_HOME_MOVE--");
                            }
                        } else {
                            v0_0.c("---弹出全局任务窗口--");
                            return;
                        }
                    }
                } else {
                    v0_0.c("---showWindow---已有任务弹窗显示中，跳过");
                    return;
                }
            } else {
                String v0_1 = v1_16.o();
                String v2_8 = com.yunke.util.TaskAutoManager.a.l();
                android.app.Application v3_6 = new StringBuilder();
                v3_6.append("---当前任务正在执行中，不弹窗---Script.starting");
                v3_6.append(v0_1);
                v3_6.append("--TaskId.get().mCurrentId");
                v3_6.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                v3_6.append("--- TaskAutoManager.isRunning())");
                v3_6.append(v2_8);
                com.yunke.util.j.c("FloatWindowManager", v3_6.toString());
                this.h();
                return;
            }
        }
        return;
    }

    public final com.yunke.common.net.entity.TaskEntity e()
    {
        com.yunke.helper.ui.wxWindows.FloatWindowManager.h = 0;
        return com.yunke.helper.ui.wxWindows.FloatWindowManager.h;
    }

    public final String g()
    {
        if (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.ui.chatting.ChattingUI")) {
            return "";
        } else {
            String v0_1 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getNodeInfoText(nodeRemark)");
            return v0_1;
        }
    }

    public final void h()
    {
        if ((com.yhao.floatwindow.d.g("fl_menu_home_move") != null) && (com.yhao.floatwindow.d.g("fl_menu_home_move").h())) {
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_menu_home_move");
        }
        return;
    }

    public final boolean k()
    {
        com.yunke.util.LogUtils v0_0 = com.yunke.rpa.api.By.a;
        if (v0_0.q("EditText").d0("com.ss.android.ugc.aweme").w0(1).P(-1) != null) {
            com.yunke.util.LogUtils v0_4 = kotlin.collections.CollectionsKt.listOf(new String[] {"文本", "更多面板", "表情"})).iterator();
            while (v0_4.hasNext()) {
                String v1_4 = v0_4.next();
                if (com.yunke.rpa.api.By.a.z(((String) v1_4)).d0("com.ss.android.ugc.aweme").w0(1).P(-1) != null) {
                }
                String v2_1;
                String v1_6 = ((String) v1_4);
                if (v1_6 != null) {
                    v2_1 = v1_6;
                } else {
                    v2_1 = "无";
                }
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("---ttt-result--hit=");
                v4_2.append(v2_1);
                v4_2.append("--");
                com.yunke.util.LogUtils.a.c(v4_2.toString());
                if (v1_6 == null) {
                    return 0;
                } else {
                    return 1;
                }
            }
            v1_4 = 0;
        } else {
            if (v0_0.x0("com.ss.android.ugc.aweme").v("语音").w0(1).P(-1) != null) {
                if (v0_0.x0("com.ss.android.ugc.aweme").n0("按住 说话").w0(1).P(-1) != null) {
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
    }

    public final boolean l()
    {
        try {
            String v2_0 = new kotlin.text.Regex(".*[(（]\\d+[)）]$");
            java.util.Iterator v3_0 = com.yunke.helper.accessibility.n.p();
        } catch (Exception) {
            return 0;
        }
        if (v3_0 != null) {
            if (!v3_0.isEmpty()) {
                java.util.Iterator v3_1 = v3_0.iterator();
                while (v3_1.hasNext()) {
                    com.yunke.util.LogUtils v4_3 = ((android.view.accessibility.AccessibilityNodeInfo) v3_1.next());
                    if (v4_3 != null) {
                        String v5_0 = v4_3.getText();
                        if (v5_0 != null) {
                            String v6_0 = v5_0.toString();
                            if (v6_0 != null) {
                                String v5_2 = new android.graphics.Rect();
                                v4_3.getBoundsInScreen(v5_2);
                                if ((v5_2.top <= (com.yunke.helper.UiApp.mContext.getResources().getDisplayMetrics().heightPixels / 4)) && (v2_0.matches(kotlin.text.StringsKt.replace$default(v6_0, "  ", "", 0, 4, 0)))) {
                                    StringBuilder v7_2 = new StringBuilder();
                                    v7_2.append("---isTikTokGroupChatting--命中群聊标题--text=");
                                    v7_2.append(v6_0);
                                    v7_2.append("--rect=");
                                    v7_2.append(v5_2);
                                    com.yunke.util.LogUtils.a.c(v7_2.toString());
                                    return 1;
                                }
                            } else {
                            }
                        }
                    }
                }
                return 0;
            } else {
            }
        }
        com.yunke.util.LogUtils.a.c("---isTikTokGroupChatting--numberNodes 为空");
        return 0;
    }

    public final boolean m()
    {
        boolean v0_0 = com.yunke.rpa.api.By.a;
        int v1_1 = v0_0.q("android.widget.EditText").d0("com.tencent.wework").w0(1).P(-1);
        if (v1_1 != 0) {
            String v8_0 = v1_1.getHintText();
            if (v8_0 == null) {
                v8_0 = "";
            }
            StringBuilder v9_1 = new StringBuilder();
            v9_1.append("----@EditText--hintText---");
            v9_1.append(v8_0);
            com.yunke.util.LogUtils.a.c(v9_1.toString());
            int v7_1 = v1_1.getHintText();
            if ((v7_1 != 0) && (v7_1.length() != 0)) {
                boolean v0_1 = v1_1.getHintText();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                return kotlin.text.StringsKt.contains$default(v0_1, "发消息", 0, 2, 0);
            } else {
                if (v0_0.R0("发送").m("Button").d0("com.tencent.wework").w0(1).P(-1) == null) {
                    return 0;
                } else {
                    return 1;
                }
            }
        } else {
            return 0;
        }
    }

    public final boolean n()
    {
        int v2_2;
        boolean v0_0 = com.yunke.helper.action.WechatCurrentActivity.d();
        if (v0_0) {
            v2_2 = v0_0;
        } else {
            v2_2 = "空";
        }
        int v3_2 = new StringBuilder();
        v3_2.append("---isWeworkGroupChatting--page=");
        v3_2.append(v2_2);
        com.yunke.util.LogUtils.a.c(v3_2.toString());
        if ((!v0_0) || (kotlin.text.StringsKt.contains$default(v0_0, "com.tencent.wework.msg.controller.ExternalGroupMessageListActivity", 0, 2, 0) != 1)) {
            if ((!v0_0) || (kotlin.text.StringsKt.contains$default(v0_0, "com.tencent.wework.msg.controller.DepartmentGropMessageListActivity", 0, 2, 0) != 1)) {
                if ((!v0_0) || (kotlin.text.StringsKt.contains$default(v0_0, "com.tencent.wework.msg.controller.MessageListActivity", 0, 2, 0) != 1)) {
                    return 0;
                } else {
                    return this.o();
                }
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public final boolean p()
    {
        int v1_2 = 1;
        String v0_1 = com.yunke.rpa.api.By.a.q("EditText").d0("com.xingin.xhs").w0(1).P(-1);
        if (v0_1 != null) {
            String v0_2 = v0_1.getHintText();
            if (v0_2 == null) {
                v0_2 = "";
            }
            com.yunke.util.LogUtils v3 = com.yunke.util.LogUtils.a;
            String v4_1 = new StringBuilder();
            v4_1.append("---edit--");
            v4_1.append(v0_2);
            v3.c(v4_1.toString());
            if ((v0_2.length() <= 0) || ((!kotlin.text.StringsKt.contains$default(v0_2, "友善发言.", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v0_2, "发消息…", 0, 2, 0)))) {
                v1_2 = 0;
            }
            String v0_6 = new StringBuilder();
            v0_6.append("---bool--");
            v0_6.append(v1_2);
            v3.c(v0_6.toString());
            return v1_2;
        } else {
            return 0;
        }
    }

    public final boolean q()
    {
        int v2_3;
        boolean v0_0 = com.yunke.helper.action.WechatCurrentActivity.d();
        if (v0_0) {
            v2_3 = v0_0;
        } else {
            v2_3 = "空";
        }
        int v3_2 = new StringBuilder();
        v3_2.append("---isXhsGroupChatting--page=");
        v3_2.append(v2_3);
        com.yunke.util.LogUtils.a.c(v3_2.toString());
        if ((!v0_0) || (kotlin.text.StringsKt.contains$default(v0_0, "com.xingin.im.ui.activity.GroupChatActivity", 0, 2, 0) != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void u()
    {
        if ((!com.yunke.helper.task.TaskId.get().autoRun) || (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
            if (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.ui.LauncherUI")) {
                android.content.Intent v1_0 = 2;
                android.app.Application v2_0 = "";
                if (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.ui.chatting.ChattingUI")) {
                    if ((!this.k()) || (this.l())) {
                        if ((!this.p()) || (this.q())) {
                            if (!this.m()) {
                                if (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.sns.ui.SnsUserUI")) {
                                    if (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI")) {
                                        if (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI")) {
                                            com.yunke.util.LogUtils.a.c("---其他界面--");
                                            com.yunke.helper.ui.wxWindows.FloatWindowManager.x(this, 0, "", 0, 4, 0);
                                            return;
                                        } else {
                                            com.yunke.util.LogUtils.a.c("---新的朋友验证--");
                                            if (!this.j()) {
                                                com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, "当前页面无可用悬浮窗功能");
                                                return;
                                            } else {
                                                android.app.Application v0_37 = com.yunke.helper.UiApp.mContext;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_37, "mContext");
                                                android.content.Intent v1_15 = com.yunke.login.l0.C().userId;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_15, "getNotNullAPPUser().userId");
                                                com.yunke.util.FunctionClickStatisticsHelper.n(v0_37, 6, "174", v1_15);
                                                android.content.Intent v1_17 = new android.content.Intent();
                                                v1_17.addFlags(805306368);
                                                v1_17.putExtra("type", 1);
                                                v1_17.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity);
                                                com.yunke.helper.UiApp.mContext.startActivity(v1_17);
                                                return;
                                            }
                                        }
                                    } else {
                                        com.yunke.util.LogUtils.a.c("---朋友圈/好友朋友圈--");
                                        if (!com.yunke.common.net.PrivateDomainAddress.a.b()) {
                                            this.z(1);
                                            return;
                                        } else {
                                            com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, "当前页面无可用悬浮窗功能");
                                            return;
                                        }
                                    }
                                } else {
                                    com.yunke.util.LogUtils.a.c("---朋友圈/好友朋友圈--");
                                    if (!com.yunke.common.net.PrivateDomainAddress.a.b()) {
                                        this.z(0);
                                        return;
                                    } else {
                                        com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, "当前页面无可用悬浮窗功能");
                                        return;
                                    }
                                }
                            } else {
                                if (!this.n()) {
                                    v1_0 = 1;
                                }
                                Class v3_1 = new StringBuilder();
                                v3_1.append("---企微聊天页--type=");
                                v3_1.append(v1_0);
                                com.yunke.util.LogUtils.a.c(v3_1.toString());
                                this.w(v1_0, "", 3);
                                return;
                            }
                        } else {
                            String v4_2 = new StringBuilder();
                            v4_2.append("---小红书聊天页--type=");
                            v4_2.append(1);
                            com.yunke.util.LogUtils.a.c(v4_2.toString());
                            this.w(1, "", 2);
                            return;
                        }
                    } else {
                        android.content.Intent v1_2 = new StringBuilder();
                        v1_2.append("---抖音聊天页--type=");
                        v1_2.append(1);
                        com.yunke.util.LogUtils.a.c(v1_2.toString());
                        this.w(1, "", 1);
                        return;
                    }
                } else {
                    int v9_0;
                    android.app.Application v0_14 = com.yunke.util.LogUtils.a;
                    v0_14.c("---聊天界面--");
                    if (!com.yunke.helper.ui.FloatWindowUtil.Q().c0()) {
                        v9_0 = 1;
                    } else {
                        v9_0 = 2;
                    }
                    android.content.Intent v1_5 = new StringBuilder();
                    v1_5.append("---showChatting--type");
                    v1_5.append(v9_0);
                    v0_14.c(v1_5.toString());
                    android.app.Application v0_15 = com.yunke.common.net.PrivateDomainAddress.a;
                    if (((v0_15.p()) || (v0_15.g())) && (v9_0 == 1)) {
                        android.app.Application v0_17 = this.g();
                        if (v0_17.length() > 0) {
                            v2_0 = v0_17;
                        }
                    }
                    com.yunke.helper.ui.wxWindows.FloatWindowManager.x(this, v9_0, v2_0, 0, 4, 0);
                    return;
                }
            } else {
                com.yunke.util.LogUtils.a.c("---微信首页--");
                com.yunke.helper.ui.wxWindows.FloatWindowManager.x(this, 0, "", 0, 4, 0);
                return;
            }
        } else {
            return;
        }
    }

    public final void w(int p5, String p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "remark");
        android.content.Intent v1_1 = new android.content.Intent(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity);
        v1_1.addFlags(268435456);
        v1_1.putExtra("type", p5);
        v1_1.putExtra("platform", p7);
        if (p5 == 1) {
            boolean v5_1 = com.yunke.common.net.PrivateDomainAddress.a;
            if ((v5_1.p()) || (v5_1.g())) {
                v1_1.putExtra("remark", p6);
            }
        }
        com.yunke.helper.UiApp.mContext.startActivity(v1_1);
        return;
    }

    public final void z(int p4)
    {
        com.yunke.helper.event.WindowMenuEvent v0_5 = com.yunke.common.utils.b0.b("key_sns_forwarding", 1);
        boolean vtmp2 = com.yunke.common.utils.b0.b("toggle_sns", 1);
        if (((p4 != null) || (v0_5 != null)) && ((p4 != 1) || ((vtmp2) || (v0_5 != null)))) {
            int v1_4;
            com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_menu", com.yunke.helper.UiApp.mContext);
            org.greenrobot.eventbus.EventBus v4_2 = org.greenrobot.eventbus.EventBus.getDefault();
            com.yunke.helper.event.WindowMenuEvent v0_3 = new com.yunke.helper.event.WindowMenuEvent();
            if (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI")) {
                v1_4 = 4;
            } else {
                v1_4 = 2;
            }
            v4_2.postSticky(v0_3.setType(v1_4));
            return;
        } else {
            com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, "当前页面无可用悬浮窗功能");
            return;
        }
    }
}
