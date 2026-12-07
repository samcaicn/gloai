package com.yunke.helper.script;
public final class TiktokScriptSend {
    public static final com.yunke.helper.script.TiktokScriptSend a;
    private static String b;
    private static boolean c;
    private static String d;
    private static String e;
    private static String f;
    private static final java.util.List g;
    private static volatile boolean h;
    private static java.util.concurrent.Future i;
    private static java.util.concurrent.ScheduledExecutorService j;
    private static int k;
    public static final int l;

    static TiktokScriptSend()
    {
        com.yunke.helper.script.TiktokScriptSend.a = new com.yunke.helper.script.TiktokScriptSend();
        com.yunke.helper.script.TiktokScriptSend.b = "";
        com.yunke.helper.script.TiktokScriptSend.d = "";
        com.yunke.helper.script.TiktokScriptSend.e = "";
        com.yunke.helper.script.TiktokScriptSend.f = "";
        String v3 = "拒绝";
        String v5 = "暂不公开";
        String v7 = "以后再说";
        String v9 = "知道了";
        String v11 = "仅在使用该应用时允许";
        com.yunke.helper.script.TiktokScriptSend.g = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        com.yunke.helper.script.TiktokScriptSend.l = 8;
        return;
    }

    private TiktokScriptSend()
    {
        return;
    }

    private final void A(String p21, com.yunke.repository.db.table.AppInstanceModel p22, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p23)
    {
        if (p23 != null) {
            p23.a(0, "", 1);
        }
        android.app.Application v1_6 = com.yunke.helper.script.Script.a.n();
        android.content.Intent v3_0 = com.yunke.util.TaskAutoManager.a;
        com.yunke.util.GsonUtils v4_0 = v3_0.k();
        com.yunke.common.net.entity.PostAutoTaskLogModel v5_1 = new StringBuilder();
        v5_1.append("提交记录");
        v5_1.append(v4_0);
        v5_1.append(p21);
        com.yunke.util.j.c(v1_6, v5_1.toString());
        if ((!com.yunke.helper.script.TiktokScriptSend.c) && ((v3_0.k()) && (!android.text.TextUtils.isEmpty(p21)))) {
            android.content.Intent v3_2 = new android.content.Intent();
            v3_2.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v5_4 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v5_4.setType("publish_tiktok_work");
            v5_4.setDuration(0);
            v5_4.setTarget("");
            v5_4.setContent(p21);
            v5_4.setAssId("");
            if (p22 != null) {
                v5_4.setThirdUserId(p22.getAccount());
                v5_4.setThirdUserId(p22.getName());
            }
            v3_2.putExtra("body", com.yunke.util.GsonUtils.a.d(v5_4));
            v3_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v3_2);
            return;
        } else {
            return;
        }
    }

    static synthetic void B(com.yunke.helper.script.TiktokScriptSend p1, String p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        p1.A(p2, p3, p4);
        return;
    }

    private final String C(com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p2)
    {
        String v2_1 = p2.getPromotionType();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "3")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "2")) {
                return "门店";
            } else {
                return "商品";
            }
        } else {
            return "团购";
        }
    }

    private final void D(String p5, boolean p6, String p7, com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p8)
    {
        int v8_3;
        String v0_0 = this.i();
        if ((p6 != null) || (!kotlin.jvm.internal.Intrinsics.areEqual(p7, com.yunke.helper.script.TiktokScriptSend$a.b.b()))) {
            v8_3 = 0;
        } else {
            int v8_1;
            if (p8 == 0) {
                v8_1 = 0;
            } else {
                v8_1 = p8.getNoPermissionAction();
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_1, "2")) {
            } else {
                v8_3 = 1;
            }
        }
        if ((v0_0 == null) && ((p6 != null) || (v8_3 != 0))) {
            com.yunke.util.TaskCompleteFailRecord v6_1 = 3;
        } else {
            v6_1 = -1;
        }
        int v8_5 = new com.yunke.common.net.request.TaskCompleteBody();
        v8_5.setUserId(com.yunke.common.i.d().getUserId());
        v8_5.setTaskKey(p5);
        v8_5.setDoStatus(v6_1);
        if (p7.length() <= 0) {
            if (v6_1 != -1) {
                p7 = "";
            } else {
                if (v0_0 == null) {
                    p7 = com.yunke.helper.script.TiktokScriptSend.f;
                } else {
                    p7 = com.yunke.helper.script.TiktokScriptSend$a.h.b();
                }
            }
        }
        v8_5.setRemark(p7);
        try {
            com.yunke.util.TaskCompleteFailRecord v6_5 = com.yunke.common.net.d.with().O0(v8_5).execute();
            String v7_2 = com.yunke.helper.script.Script.a.n();
            com.yunke.util.TaskCompleteFailRecord v6_7 = com.yunke.util.GsonUtils.a.d(v6_5.body());
            String v0_3 = new StringBuilder();
            v0_3.append("上传数据---");
            v0_3.append(v6_7);
            com.yunke.util.j.c(v7_2, v0_3.toString());
            return;
        } catch (com.yunke.util.TaskCompleteFailRecord v6_9) {
            String v7_3 = com.yunke.helper.script.Script.a;
            String v0_4 = v7_3.n();
            com.yunke.util.TaskCompleteFailRecord v6_10 = v6_9.getMessage();
            StringBuilder v1_7 = new StringBuilder();
            v1_7.append("taskComplete同步上报异常: ");
            v1_7.append(v6_10);
            com.yunke.util.j.c(v0_4, v1_7.toString());
            if (v8_5.getDoStatus() == 3) {
                if (com.yunke.util.TaskAutoManager.a.k()) {
                    com.yunke.util.TaskCompleteFailRecord.INSTANCE.put(p5, v7_3.n(), com.yunke.helper.script.TiktokScriptSend.d);
                }
            }
            this.H(v8_5);
            return;
        }
    }

    static synthetic void E(com.yunke.helper.script.TiktokScriptSend p0, String p1, boolean p2, String p3, com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = "";
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.D(p1, p2, p3, p4);
        return;
    }

    private final void F()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_3 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_3);
        v2_1.append("任务");
        v0_1.j(v2_1.toString());
        return;
    }

    private final boolean G(String p7)
    {
        com.yunke.util.TaskCompleteFailRecord v0_1 = com.yunke.util.TaskCompleteFailRecord.INSTANCE.getAll();
        if (!v0_1.isEmpty()) {
            String v1_9 = com.yunke.helper.script.Script.a.n();
            String v2_0 = v0_1.size();
            String v3_1 = new StringBuilder();
            v3_1.append("存在上报失败待补交记录");
            v3_1.append(v2_0);
            v3_1.append("条");
            com.yunke.util.j.c(v1_9, v3_1.toString());
            com.yunke.util.TaskCompleteFailRecord v0_2 = v0_1.iterator();
            while (v0_2.hasNext()) {
                String v1_3 = ((com.yunke.util.TaskCompleteFailRecord$FailModel) v0_2.next());
                try {
                    String v2_4 = new com.yunke.common.net.request.TaskCompleteBody();
                    v2_4.setUserId(com.yunke.common.i.d().getUserId());
                    v2_4.setTaskKey(v1_3.getKey());
                    v2_4.setDoStatus(3);
                    com.yunke.common.net.d.with().O0(v2_4).enqueue(new com.yunke.helper.script.TiktokScriptSend$retryPendingComplete$1$1(v1_3));
                } catch (String v2_6) {
                    String v3_10 = com.yunke.helper.script.Script.a.n();
                    String v1_5 = v1_3.getKey();
                    String v2_7 = v2_6.getMessage();
                    StringBuilder v4_2 = new StringBuilder();
                    v4_2.append("补交taskComplete异常---");
                    v4_2.append(v1_5);
                    v4_2.append("---");
                    v4_2.append(v2_7);
                    com.yunke.util.j.c(v3_10, v4_2.toString());
                }
            }
            return com.yunke.util.TaskCompleteFailRecord.INSTANCE.contains(p7, com.yunke.helper.script.TiktokScriptSend.d);
        } else {
            return 0;
        }
    }

    private final void H(com.yunke.common.net.request.TaskCompleteBody p6)
    {
        String v0_3 = i3.c.b(com.yunke.helper.UiApp.mContext);
        StringBuilder v1_5 = i3.c.a(com.yunke.helper.UiApp.mContext);
        String v2_5 = com.yunke.helper.script.Script.a.n();
        Class v3_0 = new StringBuilder();
        v3_0.append("taskComplete上报失败时网络状态---connected=");
        v3_0.append(v0_3);
        v3_0.append(", netType=");
        v3_0.append(v1_5);
        com.yunke.util.j.c(v2_5, v3_0.toString());
        try {
            StringBuilder v1_1 = new android.content.Intent();
            v1_1.putExtra("type", 2);
            v1_1.putExtra("body", com.yunke.util.GsonUtils.a.d(p6));
            v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v1_1);
            String v6_1 = p6.getTaskKey();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "taskCompleteBody.taskKey");
            this.j(v6_1);
        } catch (String v6_2) {
            String v0_7 = com.yunke.helper.script.Script.a.n();
            String v6_3 = v6_2.getMessage();
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("taskComplete兜底重试异常: ");
            v1_4.append(v6_3);
            com.yunke.util.j.c(v0_7, v1_4.toString());
        }
        return;
    }

    private final void I()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.api.By.M0(v0, 0, 0, 2, 0);
        v0.P0(1500);
        return;
    }

    private final void J()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1000);
        String v1_5 = this.u("无需添加并发布");
        if (v1_5 != null) {
            com.yunke.rpa.uni.UiObject.s0(v1_5, 0, 0, 2, 0);
        }
        String v1_2 = this.u("发布作品");
        if (v1_2 != null) {
            com.yunke.rpa.uni.UiObject.s0(v1_2, 0, 0, 2, 0);
        }
        long v5_0 = this.u("发作品");
        if (v5_0 != 0) {
            com.yunke.rpa.uni.UiObject.s0(v5_0, 0, 0, 2, 0);
        }
        long v5_2 = this.u("未选中，无需添加自主声明");
        if (v5_2 != 0) {
            com.yunke.rpa.uni.UiObject.s0(v5_2, 0, 0, 2, 0);
            v0_0.P0(1500);
            com.yunke.rpa.uni.UiObject v0_2 = com.yunke.helper.script.TiktokScriptSend.a.u("发作品");
            if (v0_2 != null) {
                com.yunke.rpa.uni.UiObject.s0(v0_2, 0, 0, 2, 0);
            }
        }
        return;
    }

    private final void K()
    {
        com.yunke.helper.script.TiktokScriptSend.h = 0;
        if (com.yunke.helper.script.TiktokScriptSend.j == null) {
            com.yunke.helper.script.TiktokScriptSend.j = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.k();
        return;
    }

    public static synthetic boolean M(com.yunke.helper.script.TiktokScriptSend p8, String p9, int p10, String p11, com.yunke.repository.db.table.AppInstanceModel p12, Boolean p13, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p14, com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p15, int p16, Object p17)
    {
        if ((p16 & 4) != 0) {
            p11 = "";
        }
        com.yunke.repository.db.table.AppInstanceModel v4;
        if ((p16 & 8) == 0) {
            v4 = p12;
        } else {
            v4 = 0;
        }
        if ((p16 & 16) != 0) {
            p13 = Boolean.FALSE;
        }
        com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback v6;
        if ((p16 & 32) == 0) {
            v6 = p14;
        } else {
            v6 = 0;
        }
        com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity v7;
        com.yunke.helper.script.TiktokScriptSend v0_1;
        int v2;
        String v1;
        if ((p16 & 64) == 0) {
            v7 = p15;
            v0_1 = p8;
            v1 = p9;
            v2 = p10;
        } else {
            v7 = 0;
            v1 = p9;
            v2 = p10;
            v0_1 = p8;
        }
        return v0_1.L(v1, v2, p11, v4, p13, v6, v7);
    }

    private final boolean N(String p28, int p29, String p30, com.yunke.repository.db.table.AppInstanceModel p31, Boolean p32, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p33, com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p34)
    {
        String v1_0 = p29;
        if (p32 != 0) {
            com.yunke.helper.script.TiktokScriptSend.c = p32.booleanValue();
        }
        String v11_2;
        int v6_0 = "";
        if (p31 == null) {
            v11_2 = "";
        } else {
            String v11_0 = p31.getCategoryName();
            String v12_0 = p31.getIndex();
            String v13_1 = new StringBuilder();
            v13_1.append(v11_0);
            v13_1.append("-");
            v13_1.append(v12_0);
            v11_2 = v13_1.toString();
            if (v11_2 == null) {
            }
        }
        com.yunke.helper.script.TiktokScriptSend.d = v11_2;
        String v0_3 = this.F();
        String v11_3 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v11_3.n(), p28);
        String v11_4 = v11_3.n();
        String v12_5 = new StringBuilder();
        v12_5.append(p29);
        v12_5.append("----");
        v12_5.append(p30);
        com.yunke.util.j.a(v11_4, v12_5.toString());
        if (p28.length() != 0) {
            String v11_7 = com.blankj.utilcode.util.n0.w(p28, "remark");
            if (v11_7 == null) {
                v11_7 = "";
            }
            if ((p30 != 0) && (!android.text.TextUtils.isEmpty(p30))) {
                v11_7 = p30;
            }
            int v2_16 = com.blankj.utilcode.util.n0.w(p28, "title");
            if (v2_16 == 0) {
                v2_16 = "";
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual("null", v2_16)) {
                v2_16 = "";
            }
            String v13_5 = com.blankj.utilcode.util.n0.w(p28, "topic");
            if (v13_5 == null) {
                v13_5 = "";
            }
            String v14_1 = com.blankj.utilcode.util.n0.w(p28, "taskKey");
            if (v14_1 == null) {
                v14_1 = "";
            }
            com.yunke.helper.script.TiktokScriptSend.b = v14_1;
            int v15_15 = com.blankj.utilcode.util.n0.w(p28, "executeRemark");
            if (v15_15 == 0) {
                v15_15 = "";
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual("null", v15_15)) {
                v15_15 = "";
            }
            com.yunke.helper.script.TiktokScriptSend.f = v15_15;
            if ((!com.yunke.util.TaskAutoManager.a.k()) || (!v0_3.G(v14_1))) {
                String v12_14 = com.blankj.utilcode.util.n0.w(p28, "type");
                if (v12_14 == null) {
                    v12_14 = "";
                }
                int v15_0 = com.blankj.utilcode.util.n0.w(p28, "condition");
                if (v15_0 == 0) {
                    v15_0 = "";
                }
                try {
                    int v4_1 = com.blankj.utilcode.util.n0.w(v15_0, "location");
                } catch (Exception) {
                    v4_1 = "";
                    try {
                        String v5_1 = com.blankj.utilcode.util.n0.w(v15_0, "cover");
                    } catch (Exception) {
                        if (p29 <= 1) {
                            v1_0 = 1;
                        }
                        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
                            if (!v0_3.i()) {
                                if (p31 == null) {
                                    com.yunke.helper.utils.AppUtils.a.u();
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动抖音中...");
                                }
                                int v15_6 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_6, "mContext");
                                String v7_2 = com.yunke.helper.utils.AppUtils.a.i(v15_6);
                                int v15_8 = new StringBuilder();
                                v15_8.append("appVersion:");
                                v15_8.append(v7_2);
                                com.yunke.util.LogUtils.a.c(v15_8.toString());
                                com.yunke.repository.db.table.AppInstanceModel v8_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                                int v10_3 = v8_2.a();
                                int v15_10 = new StringBuilder();
                                String v29_1 = v8_2;
                                v15_10.append("已装版本：抖音V");
                                v15_10.append(v7_2);
                                v10_3.f(v15_10.toString());
                                String v7_4 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                                v7_4.h();
                                if (!v0_3.i()) {
                                    String v0_1 = v0_3.K();
                                    com.yunke.repository.db.table.AppInstanceModel v8_5 = com.yunke.rpa.api.By.a;
                                    v8_5.P0(5000);
                                    if (!v0_1.i()) {
                                        if (v7_4.p()) {
                                            if (!v0_1.i()) {
                                                v29_1.a().f("进入首页...");
                                                v0_1.t();
                                                if (!v0_1.i()) {
                                                    String v0_2 = v0_1.P();
                                                    String v5_6 = v8_5.x0("com.ss.android.ugc.aweme").m("ImageView").v("拍摄，按钮").P(2000);
                                                    if (v5_6 != null) {
                                                        String v5_7 = v5_6.u0();
                                                        if (v5_7 != null) {
                                                            com.yunke.rpa.uni.UiObject.u(v5_7, 0, 0, 2, 0);
                                                        }
                                                    }
                                                    String v5_8 = com.yunke.helper.script.Script.a;
                                                    com.yunke.util.j.a(v5_8.n(), "抖音---------点击拍摄");
                                                    v29_1.a().f("进入发布页...");
                                                    com.yunke.helper.script.Script v26 = v5_8;
                                                    com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback v9_5 = v6_0;
                                                    v8_5.P0(2500);
                                                    if (!v0_2.i()) {
                                                        if (!v0_2.y(v12_14)) {
                                                            int v30_1 = v4_1;
                                                        } else {
                                                            v30_1 = v4_1;
                                                            int v6_5 = v8_5.q("Button").n0("视频").P(2000);
                                                            if (v6_5 == 0) {
                                                                int v4_3 = com.yunke.helper.accessibility.n.C("android.widget.Button", "视频");
                                                                if (v4_3 == 0) {
                                                                    int v3_2 = 0;
                                                                } else {
                                                                    com.yunke.util.j.a(v26.n(), "二次查找视频节点");
                                                                    int v4_4 = v8_5.y(v4_3);
                                                                    if (v4_4 == 0) {
                                                                    } else {
                                                                        com.yunke.rpa.uni.UiObject.s0(v4_4, 0, 0, 2, 0);
                                                                        v3_2 = kotlin.Unit.INSTANCE;
                                                                    }
                                                                }
                                                                if (v3_2 == 0) {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                com.yunke.rpa.uni.UiObject.s0(v6_5, 0, 0, 2, 0);
                                                            }
                                                            v8_5.P0(2000);
                                                            com.yunke.util.j.a(v26.n(), "抖音---------点击视频");
                                                        }
                                                        if (!v0_2.i()) {
                                                            int v3_11 = v8_5.q("android.widget.TextView").n0("相册").w0(1).P(5000);
                                                            if (v3_11 == 0) {
                                                                int v3_12 = 0;
                                                            } else {
                                                                com.yunke.rpa.uni.UiObject.s0(v3_11, 0, 0, 2, 0);
                                                                v3_12 = kotlin.Unit.INSTANCE;
                                                            }
                                                            if (v3_12 != 0) {
                                                                int v3_13 = v8_5;
                                                            } else {
                                                                int v3_18 = v8_5.q("android.widget.FrameLayout").v("拍摄，按钮").w0(1).P(1000);
                                                                if (v3_18 == 0) {
                                                                    v3_13 = v8_5;
                                                                    int v4_12 = 0;
                                                                } else {
                                                                    com.yunke.rpa.api.By v19 = v8_5;
                                                                    com.yunke.rpa.api.By.t0(v19, (v3_18.l().right + ((v3_18.l().right - v3_18.l().left) / 2)), (v3_18.l().top + ((v3_18.l().bottom - v3_18.l().top) / 2)), 0, 0, 8, 0);
                                                                    v3_13 = v19;
                                                                    v4_12 = kotlin.Unit.INSTANCE;
                                                                }
                                                                if (v4_12 == 0) {
                                                                    return 0;
                                                                }
                                                            }
                                                            com.yunke.util.j.a(v26.n(), "抖音---------相册点击");
                                                            v3_13.P0(1500);
                                                            v29_1.a().f("进入选择页...");
                                                            if (!v0_2.o(v1_0)) {
                                                                return 0;
                                                            } else {
                                                                if (!v0_2.i()) {
                                                                    com.yunke.util.j.a(v26.n(), "抖音---------相册选择完成");
                                                                    v29_1.a().f("进入预览页...");
                                                                    v3_13.P0(2000);
                                                                    if (!v0_2.i()) {
                                                                        int v4_23 = v3_13.R0("下一步").P(60000);
                                                                        if (v4_23 == 0) {
                                                                            v0_2.w();
                                                                            v4_23 = v3_13.R0("下一步").P(5000);
                                                                            if (v4_23 == 0) {
                                                                                return 0;
                                                                            }
                                                                        }
                                                                        com.yunke.rpa.uni.UiObject.s0(v4_23, 0, 0, 2, 0);
                                                                        v29_1.a().f("进入发布页...");
                                                                        v3_13.P0(2000);
                                                                        String v1_8 = com.yunke.rpa.uni.BySelector.Q(v3_13.R0("下一步"), 0, 1, 0);
                                                                        if (v1_8 != null) {
                                                                            com.yunke.rpa.uni.UiObject.s0(v1_8, 0, 0, 2, 0);
                                                                        }
                                                                        if (!v0_2.i()) {
                                                                            if (v0_2.b(v11_7, v13_5, v2_16)) {
                                                                                if (!v0_2.i()) {
                                                                                    if (v0_2.e(v30_1)) {
                                                                                        if (!v0_2.i()) {
                                                                                            if (v0_2.n(v9_5)) {
                                                                                                if (!v0_2.i()) {
                                                                                                    if (p34 == 0) {
                                                                                                        String v5_24 = 0;
                                                                                                    } else {
                                                                                                        if (!v0_2.x(p34)) {
                                                                                                        } else {
                                                                                                            int v4_29 = v26.n();
                                                                                                            String v5_26 = com.yunke.util.GsonUtils.a.d(p34);
                                                                                                            int v6_14 = new StringBuilder();
                                                                                                            v6_14.append("promotionConfig=");
                                                                                                            v6_14.append(v5_26);
                                                                                                            com.yunke.util.j.a(v4_29, v6_14.toString());
                                                                                                            int v2_1 = v0_2.f(p34, v2_16);
                                                                                                            v3_13.P0(2000);
                                                                                                            if (v2_1.length() <= 0) {
                                                                                                                v5_24 = 0;
                                                                                                                if (v0_2.i()) {
                                                                                                                    return 0;
                                                                                                                }
                                                                                                            } else {
                                                                                                                v0_2.D(v14_1, 0, v2_1, p34);
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(v2_1, com.yunke.helper.script.TiktokScriptSend$a.b.b())) {
                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(p34.getNoPermissionAction(), "2")) {
                                                                                                                        return 1;
                                                                                                                    }
                                                                                                                }
                                                                                                                return 0;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    int v2_4 = v3_13.q("TextView").n0("发布").P(2000);
                                                                                                    if (v2_4 == 0) {
                                                                                                        v3_13.P0(1200);
                                                                                                        String v1_22 = com.yunke.rpa.uni.BySelector.G(v3_13.q("TextView").n0("发作品").w0(int v4_32), 0, 1, 0);
                                                                                                        if (v1_22 == null) {
                                                                                                            v1_22 = kotlin.collections.CollectionsKt.emptyList();
                                                                                                        }
                                                                                                        int v2_6 = new kotlin.jvm.functions.Function1[2];
                                                                                                        v2_6[0] = com.yunke.helper.script.TiktokScriptSend$d.a;
                                                                                                        v2_6[1] = com.yunke.helper.script.TiktokScriptSend$e.a;
                                                                                                        String v1_25 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.lastOrNull(kotlin.collections.CollectionsKt.sortedWith(v1_22, kotlin.comparisons.ComparisonsKt.compareBy(v2_6))));
                                                                                                        if (v1_25 == null) {
                                                                                                            com.yunke.helper.script.TiktokScriptSend.E(v0_2, v14_1, 0, "未找到发布按钮", 0, 8, 0);
                                                                                                            com.yunke.util.j.a(v26.n(), "抖音---------发布111");
                                                                                                            return 0;
                                                                                                        } else {
                                                                                                            com.yunke.rpa.uni.UiObject.s0(v1_25, 0, 0, 2, 0);
                                                                                                            v3_13.P0(2000);
                                                                                                            com.yunke.util.j.a(v26.n(), "抖音---------发布AutoTaskQueueService111");
                                                                                                            String v0_5 = v0_2.J();
                                                                                                            String v1_30 = v14_1;
                                                                                                            com.yunke.helper.script.TiktokScriptSend.E(v0_5, v1_30, 1, 0, 0, 12, 0);
                                                                                                            v0_5.A(p28, p31, p33);
                                                                                                            com.yunke.helper.task.TaskId.clearNewTask(v1_30);
                                                                                                            return 1;
                                                                                                        }
                                                                                                    } else {
                                                                                                        com.yunke.rpa.uni.UiObject.s0(v2_4, v5_24, v5_24, 2, 0);
                                                                                                        v3_13.P0(2000);
                                                                                                        com.yunke.util.j.a(v26.n(), "抖音---------发布");
                                                                                                        String v0_6 = v0_2.J();
                                                                                                        com.yunke.helper.script.TiktokScriptSend.E(v0_6, v14_1, 1, 0, 0, 12, 0);
                                                                                                        v0_6.A(p28, p31, p33);
                                                                                                        com.yunke.helper.task.TaskId.clearNewTask(v14_1);
                                                                                                        return 1;
                                                                                                    }
                                                                                                } else {
                                                                                                    return 0;
                                                                                                }
                                                                                            } else {
                                                                                                return 0;
                                                                                            }
                                                                                        } else {
                                                                                            return 0;
                                                                                        }
                                                                                    } else {
                                                                                        return 0;
                                                                                    }
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            v29_1.a().f("未找到主界面...");
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装抖音");
                            return 0;
                        }
                    }
                    if (v5_1 != null) {
                        v6_0 = v5_1;
                    } else {
                    }
                }
                if (v4_1 != 0) {
                } else {
                }
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("该任务已发布过，补交上报后跳过执行");
                return 1;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean O(com.yunke.helper.script.TiktokScriptSend p8, String p9, int p10, String p11, com.yunke.repository.db.table.AppInstanceModel p12, Boolean p13, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p14, com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p15, int p16, Object p17)
    {
        if ((p16 & 4) != 0) {
            p11 = "";
        }
        com.yunke.repository.db.table.AppInstanceModel v4;
        if ((p16 & 8) == 0) {
            v4 = p12;
        } else {
            v4 = 0;
        }
        if ((p16 & 16) != 0) {
            p13 = Boolean.FALSE;
        }
        com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback v6;
        if ((p16 & 32) == 0) {
            v6 = p14;
        } else {
            v6 = 0;
        }
        com.yunke.helper.script.TiktokScriptSend v0_1;
        String v1;
        com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity v7;
        int v2;
        if ((p16 & 64) == 0) {
            v7 = p15;
            v0_1 = p8;
            v1 = p9;
            v2 = p10;
        } else {
            v7 = 0;
            v1 = p9;
            v2 = p10;
            v0_1 = p8;
        }
        return v0_1.N(v1, v2, p11, v4, p13, v6, v7);
    }

    private final void P()
    {
        com.yunke.helper.script.TiktokScriptSend.h = 1;
        String v1_1 = com.yunke.helper.script.TiktokScriptSend.j;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        com.yunke.helper.script.TiktokScriptSend.j = 0;
        String v1_3 = com.yunke.helper.script.TiktokScriptSend.i;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------停止弹窗");
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.TiktokScriptSend.l();
        return;
    }

    private final boolean b(String p12, String p13, String p14)
    {
        com.yunke.rpa.api.By v0_3 = com.yunke.helper.script.Script.a.n();
        int v1_3 = new StringBuilder();
        v1_3.append("抖音---------");
        v1_3.append(p12);
        v1_3.append("---");
        v1_3.append(p13);
        com.yunke.util.j.a(v0_3, v1_3.toString());
        if ((!android.text.TextUtils.isEmpty(p12)) || (!android.text.TextUtils.isEmpty(p13))) {
            com.yunke.rpa.api.By v0_4 = com.yunke.rpa.api.By.a;
            StringBuilder v2_2 = v0_4.q("EditText").F(3000);
            if (v2_2 != null) {
                if (v2_2.size() != 1) {
                    if (!android.text.TextUtils.isEmpty(p14)) {
                        ((com.yunke.rpa.uni.UiObject) v2_2.get(0)).K0(p14, 0);
                        v0_4.P0(1000);
                    }
                    com.yunke.rpa.uni.UiObject v14_4 = ((com.yunke.rpa.uni.UiObject) v2_2.get((v2_2.size() - 1)));
                    if ((!android.text.TextUtils.isEmpty(p13)) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", p13))) {
                        if (p12 == null) {
                            p12 = "";
                        }
                        if (p13 == null) {
                            p13 = "";
                        }
                        StringBuilder v2_7 = new StringBuilder();
                        v2_7.append(p12);
                        v2_7.append(p13);
                        p12 = v2_7.toString();
                    } else {
                        if (p12 == null) {
                            p12 = "";
                        }
                    }
                    v0_4.P0(500);
                    if (v14_4 != null) {
                        v14_4.K0(p12, 0);
                        com.yunke.helper.script.TiktokScriptSend.e = p12;
                        v0_4.P0(1000);
                    } else {
                        return 0;
                    }
                } else {
                    com.yunke.rpa.uni.UiObject v14_6 = ((com.yunke.rpa.uni.UiObject) v2_2.get(0));
                    if ((!android.text.TextUtils.isEmpty(p13)) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", p13))) {
                        if (p12 == null) {
                            p12 = "";
                        }
                        if (p13 == null) {
                            p13 = "";
                        }
                        StringBuilder v2_12 = new StringBuilder();
                        v2_12.append(p12);
                        v2_12.append(p13);
                        p12 = v2_12.toString();
                    } else {
                        if (p12 == null) {
                            p12 = "";
                        }
                    }
                    v0_4.P0(500);
                    if (v14_6 != null) {
                        com.yunke.rpa.uni.UiObject.s0(v14_6, 0, 0, 2, 0);
                        v14_6.K0(p12, 0);
                        com.yunke.helper.script.TiktokScriptSend.e = p12;
                        v0_4.P0(1000);
                    } else {
                        return 0;
                    }
                }
            } else {
                return 0;
            }
        }
        return 1;
    }

    private final com.yunke.helper.script.TiktokScriptSend$a c(com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p12, String p13)
    {
        boolean v0_0 = com.yunke.rpa.api.By.a;
        String v2_0 = v0_0.q("android.widget.TextView").n0("添加标签").w0(1).P(3000);
        if (v2_0 != null) {
            com.yunke.rpa.uni.UiObject.s0(v2_0, 0, 0, 2, 0);
            String v2_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
            v2_1.a().f("团购推广：已点击[添加标签]");
            v0_0.P0(2000);
            if (!this.m()) {
                com.yunke.helper.utils.WindowConsoleLogUtils v1_4 = v0_0.q("android.widget.TextView").n0("团购").w0(1).P(3000);
                if (v1_4 != null) {
                    com.yunke.rpa.uni.UiObject.s0(v1_4, 0, 0, 2, 0);
                    v2_1.a().f("团购推广：已点击[团购]标签");
                    v0_0.P0(1000);
                    if (!this.m()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils v1_10 = v0_0.q("EditText").w0(1).P(10000);
                        if (v1_10 != null) {
                            String v3_1 = p12.getPromotionKeyword();
                            String v7_4 = "";
                            if (v3_1 == null) {
                                v3_1 = "";
                            }
                            v1_10.K0(v3_1, 0);
                            com.yunke.helper.utils.WindowConsoleLogUtils v1_11 = v2_1.a();
                            String v2_4 = p12.getPromotionKeyword();
                            if (v2_4 != null) {
                                v7_4 = v2_4;
                            }
                            String v2_6 = new StringBuilder();
                            v2_6.append("团购推广：搜索[");
                            v2_6.append(v7_4);
                            v2_6.append("]");
                            v1_11.f(v2_6.toString());
                            v0_0.P0(3000);
                            if (!this.m()) {
                                return this.p(p12, p13);
                            } else {
                                return com.yunke.helper.script.TiktokScriptSend$a.h;
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "团购推广中断：未找到搜索输入框");
                            return com.yunke.helper.script.TiktokScriptSend$a.f;
                        }
                    } else {
                        return com.yunke.helper.script.TiktokScriptSend$a.h;
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "团购推广中断：未找到[团购]标签");
                    v2_1.a().f("团购推广：账号无推广权限");
                    return com.yunke.helper.script.TiktokScriptSend$a.b;
                }
            } else {
                return com.yunke.helper.script.TiktokScriptSend$a.h;
            }
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "团购推广中断：发布页未找到[添加标签]入口");
            return com.yunke.helper.script.TiktokScriptSend$a.c;
        }
    }

    private final com.yunke.helper.script.TiktokScriptSend$a d(com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p41, String p42)
    {
        com.yunke.helper.script.TiktokScriptSend$a v1_0 = com.yunke.rpa.api.By.a;
        String v3_1 = v1_0.q("android.widget.TextView").n0("添加位置/门店推广").w0(1).P(3000);
        if (v3_1 != null) {
            com.yunke.rpa.uni.UiObject.s0(v3_1, 0, 0, 2, 0);
            String v3_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
            com.yunke.rpa.uni.UiObject v11_8 = v3_2.a();
            int v12_0 = this.C(p41);
            long v13_1 = new StringBuilder();
            v13_1.append(v12_0);
            v13_1.append("推广：已点击[添加位置/门店推广]");
            v11_8.f(v13_1.toString());
            v1_0.P0(2000);
            long v4_23 = v1_0.q("android.widget.TextView").n0("添加位置/门店推广").w0(1).P(1000);
            if (v4_23 != 0) {
                com.yunke.rpa.uni.UiObject.s0(v4_23, 0, 0, 2, 0);
                long v4_24 = v3_2.a();
                String v6_3 = this.C(p41);
                com.yunke.rpa.uni.UiObject v7_4 = new StringBuilder();
                v7_4.append(v6_3);
                v7_4.append("推广：已点击[添加位置/门店推广]");
                v4_24.f(v7_4.toString());
                v1_0.P0(2000);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "再次点击[添加位置/门店推广]入口");
            }
            if (!this.m()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p41.getPromotionType(), "2")) {
                    long v4_31 = this.q();
                    if (v4_31 == 0) {
                        v1_0.P0(5000);
                        int v2_36 = v1_0.q("android.widget.TextView").n0("添加").w0(1).F(10000);
                        if ((v2_36 == 0) || (v2_36.isEmpty())) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "商品推广：未见[添加]按钮，重新识别[商品推广]入口");
                            int v2_40 = this.q();
                            if (v2_40 != 0) {
                                return v2_40;
                            }
                        }
                    } else {
                        return v4_31;
                    }
                }
                long v4_2 = v1_0.q("EditText").w0(1).P(3000);
                if (v4_2 == 0) {
                    v1_0.P0(3000);
                    v4_2 = v1_0.q("EditText").w0(1).P(3000);
                }
                if (v4_2 != 0) {
                    com.yunke.rpa.uni.UiObject.s0(v4_2, 0, 0, 2, 0);
                    v1_0.P0(2000);
                    if (!this.m()) {
                        int v2_2 = v1_0.q("EditText").w0(1).P(3000);
                        if (v2_2 != 0) {
                            long v4_6 = p41.getPromotionKeyword();
                            com.yunke.rpa.uni.UiObject v7_1 = "";
                            if (v4_6 == 0) {
                                v4_6 = "";
                            }
                            v2_2.K0(v4_6, 0);
                            int v2_3 = v3_2.a();
                            long v4_7 = this.C(p41);
                            com.yunke.rpa.uni.UiObject v11_2 = p41.getPromotionKeyword();
                            if (v11_2 != null) {
                                v7_1 = v11_2;
                            }
                            com.yunke.rpa.uni.UiObject v11_4 = new StringBuilder();
                            v11_4.append(v4_7);
                            v11_4.append("推广：搜索[");
                            v11_4.append(v7_1);
                            v11_4.append("]");
                            v2_3.f(v11_4.toString());
                            v1_0.P0(5000);
                            if (!this.m()) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p41.getPromotionType(), "2")) {
                                    int v2_10 = v1_0.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(3000);
                                    if ((v2_10 != 0) && (v2_10.p() > 0)) {
                                        int v2_11 = v2_10.o(0);
                                        if (v2_11 != 0) {
                                            com.yunke.rpa.uni.UiObject.s0(v2_11, 0, 0, 2, 0);
                                        }
                                        v3_2.a().f("门店推广：已点击列表第一项");
                                        v1_0.P0(3000);
                                        if (!this.m()) {
                                            if (!com.yunke.helper.script.TiktokScriptSend.h(this, 3, 0, 2, 0)) {
                                                long v4_14 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "确认添加", 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2063326, 0);
                                                if ((v4_14 != 0) && (v4_14.length() != 0)) {
                                                    com.yunke.rpa.uni.UiObject v7_2;
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "其它推广中断：未找到[确认添加]入口，兜底点击右下角确认");
                                                    v3_2.a().f("未找到[确认添加]，兜底点击右下角确认");
                                                    com.yunke.helper.script.TiktokScriptSend$a v1_3 = v1_0.q("android.view.ViewGroup").w0(1).F(3000);
                                                    if (v1_3 == null) {
                                                        v7_2 = 0;
                                                    } else {
                                                        com.yunke.helper.script.TiktokScriptSend$a v1_4 = v1_3.iterator();
                                                        v7_2 = 0;
                                                        while (v1_4.hasNext()) {
                                                            com.yunke.rpa.uni.UiObject v11_12 = ((com.yunke.rpa.uni.UiObject) v1_4.next());
                                                            int v12_2 = v11_12.l();
                                                            int v15_1 = v12_2.right;
                                                            long v13_3 = v12_2.bottom;
                                                            if ((((double) (v15_1 - v12_2.left)) <= (((double) com.blankj.utilcode.util.g1.i()) * 4603579539098121011)) && ((((double) (v13_3 - v12_2.top)) <= (((double) com.blankj.utilcode.util.g1.g()) * 4599075939470750515)) && ((v7_2 == null) || ((v15_1 + v13_3) > (v7_2.l().right + v7_2.l().bottom))))) {
                                                                v7_2 = v11_12;
                                                            }
                                                            int v8 = 0;
                                                            long v13 = 2000;
                                                        }
                                                    }
                                                    if (v7_2 != null) {
                                                        com.yunke.rpa.uni.UiObject.s0(v7_2, 0, 0, 2, 0);
                                                        int v2_16 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                                                        v2_16.a().f("门店推广：已兜底点击右下角确认");
                                                        com.yunke.rpa.api.By.a.P0(2000);
                                                        if (!this.m()) {
                                                            if (!com.yunke.helper.script.TiktokScriptSend.h(this, 3, 0, 2, 0)) {
                                                                return com.yunke.helper.script.TiktokScriptSend$a.f;
                                                            } else {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击右下角确认后已回到发布页，门店推广流程完成");
                                                                v2_16.a().f("门店推广完成");
                                                                return 0;
                                                            }
                                                        } else {
                                                            return com.yunke.helper.script.TiktokScriptSend$a.h;
                                                        }
                                                    } else {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "其它推广中断：未找到右下角确认控件");
                                                        return com.yunke.helper.script.TiktokScriptSend$a.f;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击门店列表项后已回到发布页，门店推广已生效，跳过确认添加");
                                                v3_2.a().f("门店推广已生效");
                                                return 0;
                                            }
                                        } else {
                                            return com.yunke.helper.script.TiktokScriptSend$a.h;
                                        }
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "其它推广中断：未找到门店推广列表");
                                        return com.yunke.helper.script.TiktokScriptSend$a.f;
                                    }
                                } else {
                                    return this.p(p41, p42);
                                }
                            } else {
                                return com.yunke.helper.script.TiktokScriptSend$a.h;
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "其它推广中断：未找到搜索输入框");
                            return com.yunke.helper.script.TiktokScriptSend$a.f;
                        }
                    } else {
                        return com.yunke.helper.script.TiktokScriptSend$a.h;
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "其它推广中断：未找到搜索输入框");
                    return com.yunke.helper.script.TiktokScriptSend$a.f;
                }
            } else {
                return com.yunke.helper.script.TiktokScriptSend$a.h;
            }
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "其它推广中断：发布页未找到[添加位置/门店推广]入口");
            com.yunke.helper.script.TiktokScriptSend$a v1_35 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            int v2_30 = this.C(p41);
            String v3_15 = new StringBuilder();
            v3_15.append(v2_30);
            v3_15.append("推广：账号无推广权限");
            v1_35.f(v3_15.toString());
            return com.yunke.helper.script.TiktokScriptSend$a.c;
        }
    }

    private final boolean e(String p13)
    {
        if ((p13.length() > 0) && (kotlin.jvm.internal.Intrinsics.areEqual(p13, "1"))) {
            String v13_8 = com.yunke.rpa.api.By.a;
            String v0_4 = v13_8.q("Button").v("你在哪里").P(500);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------位置按钮");
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入位置选择页...");
            if (v0_4 != null) {
                com.yunke.rpa.uni.UiObject.u(v0_4, 0, 0, 2, 0);
            }
            String v0_8;
            v13_8.P0(6000);
            String v13_5 = v13_8.q("com.lynx.tasm.behavior.ui.LynxFlattenUI").F(2000);
            if (v13_5 == null) {
                v0_8 = 0;
            } else {
                v0_8 = v13_5.size();
            }
            int v6_1 = 0;
            int v7 = 0;
            while (v6_1 < v0_8) {
                int v10_0;
                if (v13_5 == null) {
                    v10_0 = 0;
                } else {
                    v10_0 = ((com.yunke.rpa.uni.UiObject) v13_5.get(v6_1));
                }
                int v11_0;
                if (v10_0 == 0) {
                    v11_0 = 0;
                } else {
                    v11_0 = v10_0.getText();
                }
                if (String.valueOf(v11_0).length() > 0) {
                    v7++;
                    if (v7 > 1) {
                        if (v10_0 != 0) {
                            com.yunke.rpa.uni.UiObject.s0(v10_0, 0, 0, 2, 0);
                        }
                        com.yunke.rpa.api.By.a.P0(1000);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------位置按钮111");
                        return 1;
                    }
                }
                v6_1++;
            }
            String v13_6 = com.yunke.rpa.api.By.a;
            String v0_11 = com.yunke.rpa.uni.BySelector.Q(v13_6.q("com.bytedance.ies.xelement.input.LynxInputView"), 0, 1, 0);
            if (v0_11 != null) {
                String v0_12 = v0_11.u0();
                if (v0_12 != null) {
                    String v0_13 = v0_12.o(8);
                    if (v0_13 != null) {
                        com.yunke.rpa.uni.UiObject.s0(v0_13, 0, 0, 2, 0);
                        String v2_8 = com.yunke.helper.script.Script.a.n();
                        String v0_14 = v0_13.getText();
                        StringBuilder v4_3 = new StringBuilder();
                        v4_3.append("抖音---------位置按钮");
                        v4_3.append(v0_14);
                        com.yunke.util.j.a(v2_8, v4_3.toString());
                        v13_6.P0(1000);
                        return 1;
                    } else {
                        return 0;
                    }
                }
            }
            return 0;
        }
        return 1;
    }

    private final String f(com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p7, String p8)
    {
        if (!this.m()) {
            String v8_1;
            String v0_4 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
            String v1_8 = v0_4.a();
            String v2_7 = this.C(p7);
            StringBuilder v3_5 = new StringBuilder();
            v3_5.append("开始添加");
            v3_5.append(v2_7);
            v3_5.append("推广...");
            v1_8.f(v3_5.toString());
            com.yunke.rpa.api.By.a.P0(3000);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p7.getPromotionType(), "3")) {
                v8_1 = this.d(p7, p8);
            } else {
                v8_1 = this.c(p7, p8);
            }
            if (!this.m()) {
                if (v8_1 != null) {
                    String v1_7 = com.yunke.helper.script.Script.a;
                    String v2_4 = v1_7.n();
                    StringBuilder v3_0 = v8_1.b();
                    StringBuilder v4_2 = new StringBuilder();
                    v4_2.append("推广失败，中断原因：");
                    v4_2.append(v3_0);
                    com.yunke.util.j.a(v2_4, v4_2.toString());
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p7.getNoPermissionAction(), "2")) {
                        com.yunke.util.j.a(v1_7.n(), "推广失败，noPermissionAction=1 忽略推广失败继续发布");
                        com.yunke.helper.utils.WindowConsoleLogUtils v7_11 = v0_4.a();
                        String v1_10 = v8_1.b();
                        StringBuilder v3_3 = new StringBuilder();
                        v3_3.append("推广失败：");
                        v3_3.append(v1_10);
                        v3_3.append("，忽略并继续发布");
                        v7_11.f(v3_3.toString());
                    } else {
                        com.yunke.util.j.a(v1_7.n(), "推广失败且 noPermissionAction=2，不发布视频");
                        com.yunke.helper.utils.WindowConsoleLogUtils v7_2 = v0_4.a();
                        String v0_1 = v8_1.b();
                        String v1_2 = new StringBuilder();
                        v1_2.append("推广失败：");
                        v1_2.append(v0_1);
                        v1_2.append("，不发布视频");
                        v7_2.f(v1_2.toString());
                        return v8_1.b();
                    }
                }
                if (v8_1 != com.yunke.helper.script.TiktokScriptSend$a.c) {
                    if (this.g(6, 1)) {
                        if (!this.m()) {
                            v0_4.a().f("推广流程结束，已回到发布页");
                            return "";
                        } else {
                            return com.yunke.helper.script.TiktokScriptSend$a.h.b();
                        }
                    } else {
                        v0_4.a().f("推广后未回到发布页");
                        return "推广后未回到发布页";
                    }
                } else {
                    v0_4.a().f("推广入口未找到，仍在发布页，继续发布");
                    return "";
                }
            } else {
                return com.yunke.helper.script.TiktokScriptSend$a.h.b();
            }
        } else {
            return com.yunke.helper.script.TiktokScriptSend$a.h.b();
        }
    }

    private final boolean g(int p12, boolean p13)
    {
        StringBuilder v0_0 = com.yunke.helper.script.TiktokScriptSend.e;
        if (v0_0.length() == 0) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发布文案为空，仅按添加自主声明判断是否回到发布页");
        }
        String v2_0 = 1;
        if (1 <= p12) {
            int v3 = 1;
            while(true) {
                com.yunke.rpa.api.By v4_1;
                if (v0_0.length() <= 0) {
                    v4_1 = 0;
                } else {
                    v4_1 = com.yunke.rpa.api.By.a.q("EditText").n0(v0_0).w0(1).P(1000);
                }
                if (v4_1 == null) {
                    v4_1 = com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("添加自主声明").w0(v2_0), 0, v2_0, 0);
                }
                if (v4_1 == null) {
                    v4_1 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("选择地点").w0(1).P(-1);
                }
                if (v4_1 == null) {
                    if (v3 < p12) {
                        com.yunke.rpa.api.By v4_15 = com.yunke.helper.script.Script.a.n();
                        int v8_5 = new StringBuilder();
                        v8_5.append("第");
                        v8_5.append(v3);
                        v8_5.append("次未找到发布页特征控件，1秒后重试");
                        com.yunke.util.j.a(v4_15, v8_5.toString());
                        if (p13 != null) {
                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                        }
                        com.yunke.rpa.api.By.a.P0(1000);
                    }
                    if (v3 == p12) {
                        break;
                    }
                    v3++;
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "已回到发布页");
                    return 1;
                }
            }
        }
        String v13_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("未回到发布页，重试");
        v0_2.append(p12);
        v0_2.append("次仍未找到发布页特征控件");
        com.yunke.util.j.a(v13_2, v0_2.toString());
        return 0;
    }

    static synthetic boolean h(com.yunke.helper.script.TiktokScriptSend p0, int p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 3;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.g(p1, p2);
    }

    private final boolean i()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.TiktokScriptSend.k;
            if (v2_1 == null) {
                com.yunke.helper.script.TiktokScriptSend.k = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
                com.yunke.helper.script.TiktokScriptSend.E(this, com.yunke.helper.script.TiktokScriptSend.b, 1, 0, 0, 12, 0);
            }
        }
        return v1;
    }

    private final void j(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.common.net.d.with().X0(new com.yunke.common.net.request.TaskKeyBody().taskKey(p3)).enqueue(new com.yunke.helper.script.TiktokScriptSend$checkOtherInterface$1());
            return;
        } else {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "任务详情诊断跳过---taskKey为空");
            return;
        }
    }

    private final void k()
    {
        int v0_1;
        int v0_0 = com.yunke.helper.script.TiktokScriptSend.j;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.script.g());
        }
        com.yunke.helper.script.TiktokScriptSend.i = v0_1;
        return;
    }

    private static final void l()
    {
        while ((!com.yunke.helper.script.TiktokScriptSend.h) && ((!com.yunke.helper.script.TiktokScriptSend.a.i()) && (!com.yunke.helper.script.TiktokScriptSend.h))) {
            java.util.Iterator v0_1 = com.yunke.helper.script.TiktokScriptSend.g.iterator();
            while (v0_1.hasNext()) {
                String v2_0 = com.yunke.helper.script.TiktokScriptSend.a;
                if ((!v2_0.i()) && (!com.yunke.helper.script.TiktokScriptSend.h)) {
                    try {
                        String v1_3 = v2_0.s(((String) v0_1.next()));
                    } catch (Exception) {
                        com.yunke.helper.script.TiktokScriptSend.a.P();
                    }
                    if (v1_3 != null) {
                        com.yunke.rpa.uni.UiObject.u(v1_3, 0, 0, 2, 0);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------关闭弹窗");
                        Thread.sleep(50);
                    }
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------弹窗循环");
                }
            }
        }
        return;
    }

    private final boolean m()
    {
        if (this.i()) {
            int v0_4 = com.yunke.helper.script.Script.a.n();
            String v1_2 = com.yunke.helper.script.TiktokScriptSend$a.h.b();
            StringBuilder v2_0 = new StringBuilder();
            v2_0.append("推广流程中断：");
            v2_0.append(v1_2);
            com.yunke.util.j.a(v0_4, v2_0.toString());
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean n(String p14)
    {
        if (p14.length() > 0) {
            boolean v14_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
            v14_6.a().f("进入封面选择页...");
            com.yunke.rpa.api.By v3 = com.yunke.rpa.api.By.a;
            String v2_15 = v3.q("TextView").n0("编辑封面").w0(1).P(2000);
            if (v2_15 == null) {
                v2_15 = v3.q("TextView").n0("选封面").w0(1).P(2000);
            }
            if (v2_15 != null) {
                com.yunke.rpa.uni.UiObject.s0(v2_15, 0, 0, 2, 0);
                v3.P0(1000);
                String v2_22 = v3.q("TextView").n0("相册").w0(1).P(1000);
                if (v2_22 == null) {
                    v2_22 = v3.q("TextView").v("相册").w0(1).P(1000);
                }
                if (v2_22 == null) {
                    int v9_4 = com.yunke.helper.accessibility.n.T("相册");
                    if (v9_4 != 0) {
                        v2_22 = v3.y(v9_4);
                    }
                }
                if (!this.i()) {
                    if (v2_22 == null) {
                        String v2_26 = com.yunke.helper.script.Script.a;
                        com.yunke.util.j.a(v2_26.n(), "抖音--------没有找到");
                        int v9_11 = v3.q("android.view.ViewGroup").V("com.ss.android.ugc.aweme:id/oq").w0(1).P(1000);
                        if (v9_11 != 0) {
                            com.yunke.rpa.uni.UiObject.s0(v9_11, 0, 0, 2, 0);
                            com.yunke.util.j.a(v2_26.n(), "抖音--------没有找到2");
                        } else {
                            v3.f();
                            v3.P0(2000);
                            com.yunke.util.j.a(v2_26.n(), "抖音--------没有找到相册按钮");
                            return 0;
                        }
                    } else {
                        com.yunke.rpa.uni.UiObject.s0(v2_22, 0, 0, 2, 0);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------相册1111}");
                    }
                    v3.P0(2000);
                    String v2_3 = v3.q("TextView").n0("所有照片").w0(1).P(1000);
                    if (v2_3 != null) {
                        int v9_1 = v2_3.u0();
                        if (v9_1 == 0) {
                            com.yunke.rpa.uni.UiObject.s0(v2_3, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.s0(v9_1, 0, 0, 2, 0);
                        }
                        com.yunke.rpa.api.By.Q0(v3, 0, 1, 0);
                        this.v();
                        v3.P0(1000);
                    }
                    if (!this.i()) {
                        String v2_9 = com.yunke.rpa.uni.BySelector.Q(v3.q("androidx.viewpager.widget.ViewPager").w0(1), 0, 1, 0);
                        if (v2_9 != null) {
                            String v2_10 = v2_9.N(v3.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                            if (v2_10 != null) {
                                String v2_11 = v2_10.o(0);
                                if (v2_11 != null) {
                                    com.yunke.rpa.uni.UiObject.s0(v2_11, 0, 0, 2, 0);
                                    v3.P0(2000);
                                    long v1_4 = com.yunke.rpa.uni.BySelector.Q(v3.q("TextView").n0("保存").w0(String v0_1), 0, 1, 0);
                                    if (v1_4 == 0) {
                                        com.yunke.rpa.api.By.t0(v3, (com.blankj.utilcode.util.g1.i() - 100), 150, 0, 0, 8, 0);
                                    } else {
                                        com.yunke.rpa.uni.UiObject.s0(v1_4, 0, 0, 2, 0);
                                    }
                                    v3.P0(3000);
                                    if (!this.i()) {
                                        return 1;
                                    }
                                } else {
                                    return 0;
                                }
                            }
                        }
                        return 0;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                v14_6.a().f("没找到封面按钮");
                return 0;
            }
        }
        return 1;
    }

    private final boolean o(int p18)
    {
        String v0_2 = com.yunke.helper.script.Script.a.n();
        String v1_6 = new StringBuilder();
        v1_6.append("抖音---------相册选择");
        int v3 = p18;
        v1_6.append(p18);
        com.yunke.util.j.a(v0_2, v1_6.toString());
        String v0_1 = com.yunke.rpa.api.By.a;
        v0_1.P0(3000);
        String v7_9 = 1;
        int v8_2 = 0;
        int v4_3 = com.yunke.rpa.uni.BySelector.Q(v0_1.q("TextView").n0("多选"), 0, 1, 0);
        if (v4_3 != 0) {
            com.yunke.rpa.uni.UiObject.s0(v4_3, 0, 0, 2, 0);
            v0_1.P0(1000);
        }
        if (!this.i()) {
            int v4_7 = v0_1.q("TextView").n0("所有照片").P(1000);
            if (v4_7 != 0) {
                int v15_4 = v4_7.u0();
                if (v15_4 == 0) {
                    com.yunke.rpa.uni.UiObject.s0(v4_7, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.s0(v15_4, 0, 0, 2, 0);
                }
                com.yunke.rpa.api.By.Q0(v0_1, 0, 1, 0);
                this.v();
                v0_1.P0(1000);
                v0_1.P0(2000);
            }
            int v4_10 = com.yunke.rpa.uni.BySelector.Q(v0_1.q("androidx.viewpager.widget.ViewPager"), 0, 1, 0);
            if (v4_10 != 0) {
                String v0_10 = v4_10.I(v0_1.q("androidx.recyclerview.widget.RecyclerView"));
                if (v0_10 != null) {
                    v0_10.size();
                    String v0_12 = ((com.yunke.rpa.uni.UiObject) v0_10.get(0));
                    int v4_11 = v0_12.p();
                    int v5_2 = 0;
                    while (v5_2 < v4_11) {
                        if (!this.i()) {
                            String v6_15;
                            String v6_14 = v0_12.o(v5_2);
                            if (v6_14 == null) {
                                v6_15 = v8_2;
                            } else {
                                v6_15 = v6_14.N(com.yunke.rpa.api.By.a.q("TextView").w("未选中").w0(v7_9));
                            }
                            int v9_10 = com.yunke.helper.script.Script.a;
                            int v10_15 = v9_10.n();
                            String v7_14 = new StringBuilder();
                            v7_14.append("抖音---------相册个数");
                            v7_14.append(v4_11);
                            com.yunke.util.j.a(v10_15, v7_14.toString());
                            if (v6_15 != null) {
                                int v10_0 = v6_15.u0();
                                if ((v10_0 == 0) || (!v10_0.y())) {
                                    com.yunke.rpa.uni.UiObject.s0(v6_15, 0, 0, 2, v8_2);
                                } else {
                                    com.yunke.rpa.uni.UiObject.u(v10_0, 0, 0, 2, v8_2);
                                }
                                com.yunke.rpa.api.By.a.P0(2000);
                                v3--;
                                com.yunke.util.j.a(v9_10.n(), "抖音---------相册选择item");
                            }
                            int v10_4;
                            int v10_3 = v0_12.o(v5_2);
                            if (v10_3 == 0) {
                                v10_4 = v8_2;
                            } else {
                                v10_4 = v10_3.N(com.yunke.rpa.api.By.a.q("TextView").w("未选中").w0(1));
                            }
                            if (v10_4 != 0) {
                                com.yunke.rpa.uni.UiObject.s0(v10_4, 0, 0, 2, v8_2);
                                com.yunke.rpa.api.By.a.P0(1000);
                                v3--;
                                com.yunke.util.j.a(v9_10.n(), "抖音---------相册选择item");
                            }
                            if ((v6_15 == null) && (v10_4 == 0)) {
                                String v7_2;
                                String v6_0 = v0_12.o(v5_2);
                                if (v6_0 == null) {
                                    v7_2 = v8_2;
                                } else {
                                    v7_2 = v6_0.l();
                                }
                                String v6_1;
                                if (v6_0 == null) {
                                    v6_1 = v8_2;
                                } else {
                                    v6_1 = v6_0.I(com.yunke.rpa.api.By.a.q("TextView").w0(1));
                                }
                                int v10_8;
                                int v9_0 = v9_10.n();
                                if (v6_1 == null) {
                                    v10_8 = v8_2;
                                } else {
                                    v10_8 = Integer.valueOf(v6_1.size());
                                }
                                Object v13_9 = new StringBuilder();
                                v13_9.append("相册选择框找不到，");
                                v13_9.append(v10_8);
                                com.yunke.util.j.a(v9_0, v13_9.toString());
                                if ((v7_2 != null) && ((v6_1 != null) && (!v6_1.isEmpty()))) {
                                    int v9_4 = ((v7_2.left + v7_2.right) / 2);
                                    int v10_14 = ((v7_2.top + v7_2.bottom) / 2);
                                    String v7_5 = new java.util.ArrayList();
                                    String v6_2 = v6_1.iterator();
                                    while (v6_2.hasNext()) {
                                        Object v13_11 = v6_2.next();
                                        long v14_6 = ((com.yunke.rpa.uni.UiObject) v13_11);
                                        if ((((v14_6.l().top + v14_6.l().bottom) / 2) < v10_14) && (((v14_6.l().left + v14_6.l().right) / 2) > v9_4)) {
                                            v7_5.add(v13_11);
                                        }
                                    }
                                    String v6_3 = new kotlin.jvm.functions.Function1[2];
                                    v6_3[0] = com.yunke.helper.script.TiktokScriptSend$b.a;
                                    v6_3[1] = com.yunke.helper.script.TiktokScriptSend$c.a;
                                    String v6_7 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(kotlin.collections.CollectionsKt.sortedWith(v7_5, kotlin.comparisons.ComparisonsKt.compareBy(v6_3))));
                                    if (v6_7 != null) {
                                        String v7_6 = v6_7.getText();
                                        if ((v7_6 == null) || (v7_6.length() == 0)) {
                                            com.yunke.rpa.uni.UiObject.s0(v6_7, 0, 0, 2, 0);
                                            com.yunke.rpa.api.By.a.P0(1000);
                                            v3--;
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------相册选择item(右上角空TextView)");
                                        }
                                    }
                                }
                            }
                            if (v3 > 0) {
                                String v6_12 = com.yunke.helper.script.Script.a.n();
                                int v8_10 = new StringBuilder();
                                v8_10.append("抖音---------相册选择");
                                v8_10.append(v5_2);
                                com.yunke.util.j.a(v6_12, v8_10.toString());
                                v5_2++;
                                v8_2 = 0;
                                v7_9 = 1;
                            } else {
                                String v0_6 = com.yunke.rpa.api.By.a.q("TextView").r0("下一步").P(5000);
                                if (v0_6 != null) {
                                    com.yunke.rpa.uni.UiObject.s0(v0_6, 0, 0, 2, 0);
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------相册选择成功");
                                    return 1;
                                } else {
                                    return 0;
                                }
                            }
                        } else {
                            return 0;
                        }
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final com.yunke.helper.script.TiktokScriptSend$a p(com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p35, String p36)
    {
        if ((android.text.TextUtils.isEmpty(p35.getPromotionTitle())) || (kotlin.jvm.internal.Intrinsics.areEqual("null", p35.getPromotionTitle()))) {
            com.yunke.helper.utils.WindowConsoleLogUtils v1_3 = p36;
        } else {
            v1_3 = p35.getPromotionTitle();
        }
        String v2_3 = com.yunke.rpa.api.By.a;
        v2_3.P0(6000);
        String v2_18 = v2_3.q("android.widget.TextView").n0("添加").w0(1).F(3000);
        com.yunke.rpa.api.By v7_6 = this.z(v2_18);
        int v8_2 = 1;
        while (((v7_6 != null) && ((!v7_6.y()) || (!v7_6.H()))) && (v8_2 < 3)) {
            String v2_12 = com.yunke.helper.script.Script.a.n();
            v8_2++;
            com.yunke.rpa.api.By v7_4 = new StringBuilder();
            v7_4.append("推广添加等待：[添加]按钮暂不可点击，等3秒后重新查找（第");
            v7_4.append(v8_2);
            v7_4.append("次）");
            com.yunke.util.j.a(v2_12, v7_4.toString());
            String v2_14 = com.yunke.rpa.api.By.a;
            v2_14.P0(3000);
            v2_18 = v2_14.q("android.widget.TextView").n0("添加").w0(1).F(3000);
            v7_6 = this.z(v2_18);
        }
        if ((v7_6 == null) || ((!v7_6.y()) || (!v7_6.H()))) {
            String v2_20;
            int v6_4 = com.yunke.helper.script.Script.a;
            int v8_3 = v6_4.n();
            com.yunke.helper.script.aiimg.ByAi v9_6 = p35.getPromotionKeyword();
            if (v2_18 == null) {
                v2_20 = 0;
            } else {
                v2_20 = v2_18.size();
            }
            com.yunke.rpa.uni.UiObject v10_10 = new StringBuilder();
            v10_10.append("推广添加中断：搜索[");
            v10_10.append(v9_6);
            v10_10.append("]无结果或不可添加，匹配添加按钮数=");
            v10_10.append(v2_20);
            com.yunke.util.j.a(v8_3, v10_10.toString());
            if (v7_6 != null) {
                return com.yunke.helper.script.TiktokScriptSend$a.d;
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到[添加]按钮，AI兜底查找");
                String v2_0 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "添加", 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1014750, 0);
                if ((v2_0 != null) && (v2_0.length() != 0)) {
                    com.yunke.helper.utils.WindowConsoleLogUtils v1_1 = v6_4.n();
                    StringBuilder v3_1 = new StringBuilder();
                    v3_1.append("推广添加中断：AI兜底未找到[添加]按钮，");
                    v3_1.append(v2_0);
                    com.yunke.util.j.a(v1_1, v3_1.toString());
                    return com.yunke.helper.script.TiktokScriptSend$a.d;
                }
            }
        }
        if (v7_6 != null) {
            com.yunke.rpa.uni.UiObject v10_0 = com.yunke.helper.ui.windows.Windows.a;
            v10_0.d0(0);
            com.yunke.rpa.api.By.a.P0(1000);
            com.yunke.rpa.uni.UiObject.s0(v7_6, 0, 0, 2, 0);
            v10_0.d0(1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("推广：已点击搜索结果[添加]");
        }
        com.yunke.rpa.api.By v7_2 = com.yunke.rpa.api.By.a;
        v7_2.P0(2000);
        if (!this.m()) {
            if (v7_2.q("android.widget.TextView").n0("填写推广标题").w0(1).P(10000) != null) {
                StringBuilder v3_9 = v7_2.q("EditText").w0(1).P(10000);
                if (v3_9 != null) {
                    com.yunke.helper.utils.WindowConsoleLogUtils$Companion v5_0 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                    v5_0.a().f("进入推广标题填写页...");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "promotionTitle");
                    v3_9.K0(v1_3, 0);
                    v7_2.P0(1000);
                    com.yunke.rpa.uni.UiObject v10_8 = this.r();
                    if (v10_8 == null) {
                        v3_9.K0(v1_3, 0);
                        v7_2.P0(1000);
                        v10_8 = this.r();
                    }
                    if (v10_8 != null) {
                        if (!this.m()) {
                            com.yunke.rpa.uni.UiObject.s0(v10_8, 0, 0, 2, 0);
                            v7_2.P0(1000);
                            String v2_5 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v3_14 = new StringBuilder();
                            v3_14.append("推广添加流程完成，推广标题=");
                            v3_14.append(v1_3);
                            com.yunke.util.j.a(v2_5, v3_14.toString());
                            v5_0.a().f("推广添加完成");
                            return 0;
                        } else {
                            return com.yunke.helper.script.TiktokScriptSend$a.h;
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "推广添加中断：[完成]按钮不可点击");
                        return com.yunke.helper.script.TiktokScriptSend$a.f;
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "推广添加中断：未找到推广标题输入框");
                    return com.yunke.helper.script.TiktokScriptSend$a.f;
                }
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "推广添加中断：未进入推广页（未找到[填写推广标题]）");
                return com.yunke.helper.script.TiktokScriptSend$a.f;
            }
        } else {
            return com.yunke.helper.script.TiktokScriptSend$a.h;
        }
    }

    private final com.yunke.helper.script.TiktokScriptSend$a q()
    {
        com.yunke.helper.ui.UiTestActivity$ClickStrategy v20 = com.yunke.helper.ui.UiTestActivity$ClickStrategy.g;
        String v1_0 = com.yunke.helper.script.aiimg.ByAi.INSTANCE;
        int v0_1 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(v1_0, "商品推广", 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, v20, 1, "douyin_goods", 0, 1145822, 0);
        if ((v0_1 != 0) && (v0_1.length() != 0)) {
            String v1_2 = com.yunke.helper.script.Script.a.n();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("其它推广中断：未找到[商品推广]入口，");
            v2_2.append(v0_1);
            com.yunke.util.j.a(v1_2, v2_2.toString());
            return com.yunke.helper.script.TiktokScriptSend$a.d;
        } else {
            com.yunke.rpa.api.By v8_0 = com.yunke.rpa.api.By.a;
            v8_0.P0(2000);
            int v0_4 = v1_0;
            com.yunke.helper.script.aiimg.ByAi.clickSavedAiPoint$default(v0_4, "商品推广", "douyin_goods", 0, 0, v20, 8, 0);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("商品推广：已点击[商品推广]");
            v0_4.clickEntryAbovePager("androidx.viewpager.widget.ViewPager", 1052266988, 48, 0);
            v8_0.P0(2000);
            if (!this.m()) {
                return 0;
            } else {
                return com.yunke.helper.script.TiktokScriptSend$a.h;
            }
        }
    }

    private final com.yunke.rpa.uni.UiObject r()
    {
        com.yunke.rpa.uni.UiObject v0_1 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("完成").w0(1).P(2000);
        if (v0_1 != null) {
            if ((!v0_1.y()) || (!v0_1.H())) {
                return 0;
            } else {
                return v0_1;
            }
        } else {
            return 0;
        }
    }

    private final com.yunke.rpa.uni.UiObject s(String p8)
    {
        try {
            com.yunke.rpa.api.By v3 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v4_0 = v3.q("Button").n0(p8).P(50);
        } catch (Exception) {
            return 0;
        }
        if (v4_0 != null) {
            return v4_0;
        } else {
            int v1_3 = v3.q("Button").v(p8).P(50);
            if (v1_3 == 0) {
                v1_3 = v3.q("TextView").n0(p8).P(50);
                if (v1_3 == 0) {
                    int v0_3 = v3.q("TextView").v(p8).P(50);
                    if (v0_3 != 0) {
                        return v0_3;
                    } else {
                        com.yunke.rpa.uni.UiObject v8_2 = v3.q("ImageView").v(p8).P(50);
                        if ((v8_2 == null) || ((v8_2.l().left <= 100) || (v8_2.l().top <= 100))) {
                            return 0;
                        } else {
                            return v8_2;
                        }
                    }
                }
            }
            return v1_3;
        }
    }

    private final com.yunke.repository.model.TiktokSendActionModel t()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.repository.model.TiktokSendActionModel v2_0 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
        String v1_6 = v0_1.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme").m("TextView").P(200);
        String v6_1 = 0;
        if (v1_6 != null) {
            com.yunke.rpa.uni.UiObject.s0(v1_6, 0, 0, 2, 0);
        }
        com.yunke.rpa.uni.UiObject v9_1;
        v0_1.P0(1000);
        String v1_10 = v0_1.q("TextView").r0("抖音号：").P(200);
        String v4_2 = "";
        if (v1_10 == null) {
            v9_1 = "";
        } else {
            String v1_11 = v1_10.getText();
            if (v1_11 == null) {
            } else {
                String v1_12 = v1_11.toString();
                if (v1_12 == null) {
                } else {
                    String v1_14 = kotlin.text.StringsKt.trim(v1_12).toString();
                    if (v1_14 != null) {
                        v9_1 = v1_14;
                    }
                }
            }
        }
        String v1_18 = ((String) kotlin.collections.CollectionsKt.lastOrNull(kotlin.text.StringsKt.split$default(v9_1, new String[] {"："}), 0, 0, 6, 0)));
        if (v1_18 != null) {
            String v1_19 = v1_18.toString();
            if (v1_19 != null) {
                v4_2 = v1_19;
            }
        }
        String v1_25;
        v2_0.setId(v4_2);
        String v1_23 = v0_1.q("ImageView").v("切换账号").P(500);
        if (v1_23 == null) {
            v1_25 = 0;
        } else {
            String v1_24 = v1_23.u0();
            if (v1_24 == null) {
            } else {
                v1_25 = v1_24.N(v0_1.q("TextView"));
            }
        }
        if (v1_25 != null) {
            v6_1 = v1_25.getText();
        }
        v2_0.setName(String.valueOf(v6_1));
        String v1_0 = com.yunke.helper.script.Script.a.n();
        String v3_0 = v2_0.getId();
        String v4_0 = v2_0.getName();
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append("抖音---------id");
        v5_2.append(v3_0);
        v5_2.append("-----name");
        v5_2.append(v4_0);
        com.yunke.util.j.a(v1_0, v5_2.toString());
        v0_1.P0(1000);
        return v2_0;
    }

    private final boolean v()
    {
        int v1_0 = 0;
        while (v1_0 < 5) {
            int v2_2 = com.yunke.rpa.api.By.a;
            String v4_5 = com.yunke.common.b.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "getSaveDownFile()");
            String v4_3 = v2_2.R0(v4_5).m("TextView").w0(1).P(500);
            if (v4_3 != null) {
                com.yunke.rpa.uni.UiObject.s0(v4_3, 0, 0, 2, 0);
                break;
            } else {
                v2_2.P0(500);
                this.I();
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动一次");
                v2_2.P0(1000);
                v1_0++;
            }
        }
        return 1;
    }

    private final boolean w()
    {
        int v1 = 0;
        do {
            int v2_4 = com.yunke.rpa.api.By.a;
            v2_4.P0(3000);
            if (v2_4.q("android.widget.TextView").n0("正在导入").w0(1).P(1000) != null) {
                int v2_5 = com.yunke.helper.script.Script.a.n();
                String v4_2 = new StringBuilder();
                v4_2.append("抖音-isLoading-index-------");
                v4_2.append(v1);
                com.yunke.util.j.a(v2_5, v4_2.toString());
                v1++;
            } else {
                return 0;
            }
        } while(v1 < 10);
        return 0;
    }

    private final boolean x(com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p2)
    {
        int v2_5;
        int v2_1 = p2.getPromotionType();
        if (v2_1 == 0) {
            v2_5 = 0;
        } else {
            v2_5 = kotlin.text.StringsKt.trim(v2_1).toString();
        }
        if ((v2_5 == 0) || ((v2_5.length() == 0) || ((kotlin.jvm.internal.Intrinsics.areEqual(v2_5, "null")) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_5, "0"))))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean y(String p1)
    {
        return 1;
    }

    private final com.yunke.rpa.uni.UiObject z(java.util.List p5)
    {
        com.yunke.rpa.uni.UiObject v0 = 0;
        if (p5 != null) {
            java.util.Iterator v5_1 = p5.iterator();
            while (v5_1.hasNext()) {
                com.yunke.rpa.uni.UiObject v1_0 = ((com.yunke.rpa.uni.UiObject) v5_1.next());
                if ((v0 == null) || (v1_0.l().top < v0.l().top)) {
                    v0 = v1_0;
                }
            }
            return v0;
        } else {
            return 0;
        }
    }

    public final boolean L(String p3, int p4, String p5, com.yunke.repository.db.table.AppInstanceModel p6, Boolean p7, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p8, com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p9)
    {
        int v9_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskConfig");
        com.yunke.helper.script.TiktokScriptSend.k = 0;
        boolean v4_1 = this.N(p3, p4, p5, p6, p7, p8, p9);
        com.yunke.common.net.entity.AppTaskHistoryModel v6_2 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v6_2.setType("171");
        v6_2.setCount(1);
        com.yunke.common.net.entity.AppTaskHistoryInfoModel v8_2 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v8_2.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDyPlatform());
        v8_2.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!com.yunke.helper.script.TiktokScriptSend.a.i()) {
            if (!v4_1) {
                v9_5 = 3;
            } else {
                v9_5 = 1;
            }
        } else {
            v9_5 = 2;
        }
        v8_2.setStatus(v9_5);
        int v9_7 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
        v9_7.setType(1);
        String v7_3 = com.blankj.utilcode.util.n0.w(p3, "remark");
        String v0_2 = "";
        if (v7_3 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "JsonUtils.getString(taskConfig, \"remark\") ?: \"\"");
        } else {
            v7_3 = "";
        }
        if ((p5 == null) || (android.text.TextUtils.isEmpty(p5))) {
            p5 = v7_3;
        }
        String v7_5 = com.blankj.utilcode.util.n0.w(p3, "title");
        if (v7_5 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_5, "JsonUtils.getString(taskConfig, \"title\") ?: \"\"");
        } else {
            v7_5 = "";
        }
        v9_7.setTitle(v7_5);
        StringBuilder v3_1 = com.blankj.utilcode.util.n0.w(p3, "topic");
        if (v3_1 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "JsonUtils.getString(taskConfig, \"topic\") ?: \"\"");
            v0_2 = v3_1;
        }
        if ((!android.text.TextUtils.isEmpty(v0_2)) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", v0_2))) {
            StringBuilder v3_6 = new StringBuilder();
            v3_6.append(p5);
            v3_6.append(v0_2);
            p5 = v3_6.toString();
        }
        v9_7.setContent(p5);
        v8_2.setContents(kotlin.collections.CollectionsKt.listOf(v9_7));
        v6_2.setInfo(v8_2);
        com.yunke.helper.task.TaskId.putStatsCountModel(v6_2);
        return v4_1;
    }

    public final boolean Q(com.yunke.common.net.entity.TiktokVideoPromotionConfigEntity p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "promotionConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "title");
        com.yunke.helper.script.TiktokScriptSend.e = "";
        com.yunke.rpa.api.By.a.P0(6000);
        if (this.f(p4, p5).length() != 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final com.yunke.rpa.uni.UiObject u(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "str");
        com.yunke.rpa.uni.BySelector v0_1 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_1 = v0_1.q("android.widget.TextView").n0(p7).w0(1).P(500);
        if (v2_1 == null) {
            v2_1 = v0_1.q("android.widget.TextView").v(p7).w0(1).P(500);
        }
        if (v2_1 == null) {
            v2_1 = v0_1.q("Button").n0(p7).w0(1).P(500);
        }
        if (v2_1 != null) {
            return v2_1;
        } else {
            return v0_1.q("Button").v(p7).w0(1).P(500);
        }
    }
}
