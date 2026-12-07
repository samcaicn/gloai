package com.yunke.helper.ui.automaticHosting;
public final class AutomaticHostingReminderAlarm {
    public static final com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm a = None;
    private static final String b = "com.wxz.helper.schedule.alarm";
    private static android.app.AlarmManager c;
    private static android.app.PendingIntent d;
    private static int e;
    private static android.content.Context f;
    private static final com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm$timeReceiver$1 g;
    private static long h;
    private static long i;
    public static final int j;

    static AutomaticHostingReminderAlarm()
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a = new com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm();
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.e = 300000;
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.g = new com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm$timeReceiver$1();
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.i = 3000;
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.j = 8;
        return;
    }

    private AutomaticHostingReminderAlarm()
    {
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm p0, android.content.Context p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p1, "mContext");
        }
        p0.a(p1);
        return;
    }

    private final void d(com.yunke.repository.model.GetEnterpriseBodyDetailsModel p7, android.content.Context p8)
    {
        int v7_1;
        if (p7 == 0) {
            v7_1 = 0;
        } else {
            String v2_6 = p7.getWorkStart();
            String v3_1 = p7.getWorkEnd();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("handleDayType--it.workStart--");
            v4_1.append(v2_6);
            v4_1.append("--it.workEnd--");
            v4_1.append(v3_1);
            com.yunke.util.j.c("wxz", v4_1.toString());
            if (!com.yunke.common.utils.e.u(p7.getWorkStart(), p7.getWorkEnd())) {
                com.yunke.util.j.c("wxz", "当前超出指定时间以内，设置到第二天");
                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.q(p7.getWorkStart(), p7.getWorkEnd());
            } else {
                com.yunke.util.j.c("wxz", "当前在指定时间以内，设置时间");
                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.j(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.e, p8);
            }
            v7_1 = kotlin.Unit.INSTANCE;
        }
        if (v7_1 == 0) {
            com.yunke.util.j.c("wxz", "当前配置异常，直接结束");
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(this, 0, 1, 0);
        }
        return;
    }

    public static synthetic boolean g(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm p0, com.yunke.repository.model.GetEnterpriseBodyDetailsModel p1, android.content.Context p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.f(p1, p2, p3);
    }

    private final void i(android.content.Context p4)
    {
        this.a(p4);
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.t(this, 0, 1, 0);
        p4.registerReceiver(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.g, new android.content.IntentFilter("com.wxz.helper.schedule.alarm"));
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.f = p4;
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.d = android.app.PendingIntent.getBroadcast(p4, 99999, new android.content.Intent("com.wxz.helper.schedule.alarm"), 268435456);
        android.app.AlarmManager v4_1 = p4.getSystemService("alarm");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1, "null cannot be cast to non-null type android.app.AlarmManager");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.c = ((android.app.AlarmManager) v4_1);
        return;
    }

    private final void k(long p3)
    {
        int v0_1 = new StringBuilder();
        v0_1.append("ScheduleAlarm repeatDayAlarm call delay time111 :");
        v0_1.append(p3);
        com.yunke.util.j.c("wxz", v0_1.toString());
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(this, 0, 1, 0);
        this.o(p3);
        return;
    }

    private final void o(long p4)
    {
        com.yunke.util.j.c("wxz", "---AutomaticHostingReminderAlarm---setAlarmExact");
        android.app.AlarmManager v0_1 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.c;
        if (v0_1 != null) {
            v0_1.setExactAndAllowWhileIdle(0, p4, com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.d);
        }
        return;
    }

    public static synthetic void t(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm p0, android.content.Context p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.s(p1);
        return;
    }

    public final void a(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        try {
            com.yunke.util.j.c("wxz", "---AutomaticHostingReminderAlarm---cancel");
            android.app.AlarmManager v0_5 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.c;
        } catch (Exception) {
            return;
        }
        if (v0_5 != null) {
            android.content.Intent v1_4 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.d;
            if ((v1_4 != null) && (v0_5 != null)) {
                v0_5.cancel(v1_4);
            }
        }
        android.app.AlarmManager v0_2 = p5.getSystemService("alarm");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2, "null cannot be cast to non-null type android.app.AlarmManager");
        android.app.AlarmManager v0_3 = ((android.app.AlarmManager) v0_2);
        android.app.PendingIntent v5_1 = android.app.PendingIntent.getBroadcast(p5, 99999, new android.content.Intent("com.wxz.helper.schedule.alarm"), 268435456);
        if (v5_1 == null) {
            return;
        } else {
            v0_3.cancel(v5_1);
            v5_1.cancel();
            return;
        }
    }

    public final com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity c()
    {
        int v0_3 = com.yunke.common.utils.b0.h("key_custody_time", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "string");
        if (v0_3.length() <= 0) {
            return 0;
        } else {
            return ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_3, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
        }
    }

    public final int e(boolean p7)
    {
        String v0_0 = this.c();
        if (v0_0 != null) {
            String v2_8 = v0_0.g();
            String v3_1 = v0_0.h();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("start===");
            v4_1.append(v2_8);
            v4_1.append("---starting===");
            v4_1.append(v3_1);
            com.yunke.util.j.a("托管实体", v4_1.toString());
            String v2_2 = v0_0.g();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
            if (!v2_2.booleanValue()) {
                String v2_4 = v0_0.h();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
                if (!v2_4.booleanValue()) {
                    return -2;
                }
            }
            String v0_1 = v0_0.f();
            if (v0_1 != null) {
                if (!com.yunke.common.utils.e.u(v0_1.getWorkStart(), v0_1.getWorkEnd())) {
                    if (p7 != null) {
                        com.yunke.util.j.c("wxz", "---当前时间超出了结束时间，定时设置到第二天");
                        this.q(v0_1.getWorkStart(), v0_1.getWorkEnd());
                    }
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return -1;
            }
        } else {
            return -2;
        }
    }

    public final boolean f(com.yunke.repository.model.GetEnterpriseBodyDetailsModel p4, android.content.Context p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        if (p4 != 0) {
            if (!com.yunke.common.utils.e.u(p4.getWorkStart(), p4.getWorkEnd())) {
                com.yunke.helper.ui.windows.Windows.a.H();
                return 0;
            } else {
                String v1_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                if (!v1_0.N0(p4.isModify())) {
                    com.yunke.helper.ui.windows.Windows.a.H();
                    int v4_6 = new android.content.Intent();
                    v4_6.putExtra("type", "startTask");
                    v4_6.putExtra("isFromMqtt", 0);
                    v4_6.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AutoTaskQueueService);
                    p5.startService(v4_6);
                } else {
                    if (p6 == null) {
                        int v4_8 = new android.content.Intent();
                        v4_8.putExtra("ids", v1_0.Y());
                        v4_8.setClass(p5, com.yunke.helper.autoTask.AiMoreAppInfoActivity);
                        p5.startActivity(v4_8);
                    } else {
                        v1_0.J1(p5);
                    }
                }
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final void h()
    {
        String v0_1;
        String v0_4 = com.yunke.common.utils.b0.h("key_custody_time", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "string");
        if (v0_4.length() <= 0) {
            v0_1 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        } else {
            String v0_2 = com.yunke.util.GsonUtils.a.a(v0_4, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            v0_1 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v0_2);
        }
        com.yunke.util.GsonUtils v2_1 = Boolean.TRUE;
        v0_1.q(v2_1);
        v0_1.p(v2_1);
        com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v0_1));
        return;
    }

    public final void j(int p3, android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        long v0_4 = new StringBuilder();
        v0_4.append("---setrepeatAlarm---");
        v0_4.append(p3);
        com.yunke.util.j.c("wxz", v0_4.toString());
        this.a(p4);
        this.i(p4);
        this.h();
        this.o((System.currentTimeMillis() + ((long) p3)));
        return;
    }

    public final void l(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        if ((com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.c != null) && (com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.d != null)) {
            com.yunke.util.j.c("wxz", "m定时不为空，不去处理");
            return;
        } else {
            com.yunke.util.j.c("wxz", "mAlarmManager == null || pIntent == null");
            this.n(p3, 0);
            return;
        }
    }

    public final void m()
    {
        String v0_0 = this.c();
        if (v0_0 != null) {
            String v0_3 = v0_0.f();
            if (v0_3 != null) {
                if (v0_3.getIdleTime() <= 0) {
                    v0_3 = 0;
                }
                if ((v0_3 != null) && (com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.e != (v0_3.getIdleTime() * 60000))) {
                    String v1_2 = (v0_3.getIdleTime() * 60000);
                    com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.e = v1_2;
                    String v0_1 = v0_3.getIdleTime();
                    StringBuilder v2_3 = new StringBuilder();
                    v2_3.append("---restDelayTime--");
                    v2_3.append(v1_2);
                    v2_3.append("-----it.idleTime");
                    v2_3.append(v0_1);
                    com.yunke.util.j.c("wxz", v2_3.toString());
                }
            }
        }
        return;
    }

    public final void n(android.content.Context p9, int p10)
    {
        int v4_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v0_3 = new StringBuilder();
        v0_3.append("ScheduleAlarm : setAlarm");
        v0_3.append(p10);
        com.yunke.util.j.c("wxz", v0_3.toString());
        this.i(p9);
        com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v0_1 = this.c();
        com.yunke.repository.model.GetEnterpriseBodyDetailsModel v3 = 0;
        if (v0_1 == null) {
            v4_0 = 0;
        } else {
            v4_0 = v0_1.f();
        }
        int v4_3;
        String v2_1 = com.yunke.util.GsonUtils.a.d(v4_0);
        int v4_2 = new StringBuilder();
        v4_2.append("---hostingEntity?.settingBean--");
        v4_2.append(v2_1);
        com.yunke.util.j.c("wxz", v4_2.toString());
        String v2_3 = 0;
        if (v0_1 == null) {
            v4_3 = 0;
        } else {
            v4_3 = kotlin.jvm.internal.Intrinsics.areEqual(v0_1.g(), Boolean.FALSE);
        }
        if (v4_3 == 0) {
            int v4_5;
            if (v0_1 == null) {
                v4_5 = 0;
            } else {
                v4_5 = kotlin.jvm.internal.Intrinsics.areEqual(v0_1.h(), Boolean.FALSE);
            }
            if (v4_5 == 0) {
                if (v0_1 != null) {
                    int v5_3 = v0_1.f();
                    if (v5_3 != 0) {
                        if (v5_3.getIdleTime() > 0) {
                            v2_3 = 1;
                        }
                        if (v2_3 == null) {
                            v5_3 = 0;
                        }
                        if (v5_3 != 0) {
                            String v2_5 = (v5_3.getIdleTime() * 60000);
                            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.e = v2_5;
                            int v5_4 = v5_3.getIdleTime();
                            StringBuilder v6_3 = new StringBuilder();
                            v6_3.append("---设置mDelayTime--");
                            v6_3.append(v2_5);
                            v6_3.append("------it.idleTime");
                            v6_3.append(v5_4);
                            com.yunke.util.j.c("wxz", v6_3.toString());
                        }
                    }
                }
                if (p10 == 0) {
                    if (v0_1 != null) {
                        v3 = v0_1.f();
                    }
                    this.d(v3, p9);
                    return;
                } else {
                    if (p10 == 1) {
                        this.j(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.e, p9);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        com.yunke.util.j.c("wxz", "---当前是关闭状态---");
        return;
    }

    public final void p()
    {
        return;
    }

    public final void q(String p20, String p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "workEnd");
        String v7_1 = System.currentTimeMillis();
        if ((v7_1 - com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.h) >= com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.i) {
            long v11_1;
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.h = v7_1;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p21, "00:00")) {
                v11_1 = p21;
            } else {
                v11_1 = "24:00";
            }
            StringBuilder v1_7 = kotlin.text.StringsKt.split$default(p20, new String[] {":"}), 0, 0, 6, 0);
            void v2_8 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_7, 10));
            StringBuilder v1_8 = v1_7.iterator();
            while (v1_8.hasNext()) {
                v2_8.add(Integer.valueOf(Integer.parseInt(((String) v1_8.next()))));
            }
            int v4_9 = ((Number) v2_8.get(0)).intValue();
            void v2_11 = ((Number) v2_8.get(1)).intValue();
            int v12_7 = kotlin.text.StringsKt.split$default(v11_1, new String[] {":"}), 0, 0, 6, 0);
            java.util.Calendar v13_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v12_7, 10));
            int v3_17 = v12_7.iterator();
            while (v3_17.hasNext()) {
                v13_3.add(Integer.valueOf(Integer.parseInt(((String) v3_17.next()))));
            }
            int v3_1;
            int v10_0;
            int v3_20 = ((Number) v13_3.get(0)).intValue();
            int v12_11 = ((Number) v13_3.get(1)).intValue();
            java.util.Calendar v13_0 = java.util.Calendar.getInstance();
            v13_0.set(11, v4_9);
            v13_0.set(12, v2_11);
            v13_0.set(13, 0);
            v13_0.set(14, 0);
            long v17 = v13_0.getTimeInMillis();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_1, "24:00")) {
                v10_0 = 12;
                long v11_3 = java.util.Calendar.getInstance();
                v11_3.set(11, v3_20);
                v11_3.set(12, v12_11);
                v11_3.set(13, 0);
                v11_3.set(14, 0);
                v3_1 = v11_3;
            } else {
                v3_1 = java.util.Calendar.getInstance();
                v3_1.add(5, 1);
                v3_1.set(11, 0);
                v10_0 = 12;
                v3_1.set(12, 0);
                v3_1.set(13, 0);
                v3_1.set(14, 0);
            }
            long v11_0 = v3_1.getTimeInMillis();
            int v3_2 = java.util.Calendar.getInstance();
            v3_2.setTimeInMillis(v7_1);
            int v3_7 = String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v3_2.get(11)), Integer.valueOf(v3_2.get(v10_0))}), 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "format(format, *args)");
            if (v7_1 >= v17) {
                if (v7_1 <= v11_0) {
                    int v5_8 = new StringBuilder();
                    v5_8.append("--- 当前时间(");
                    v5_8.append(v3_7);
                    v5_8.append(")在工作时间内(");
                    v5_8.append(p20);
                    v5_8.append("-");
                    v5_8.append(p21);
                    v5_8.append(")，设置为明天 ");
                    v5_8.append(p20);
                    com.yunke.util.j.c("wxz", v5_8.toString());
                    v13_0 = java.util.Calendar.getInstance();
                    v13_0.add(5, 1);
                    v13_0.set(11, v4_9);
                    v13_0.set(12, v2_11);
                    v13_0.set(13, 0);
                    v13_0.set(14, 0);
                } else {
                    int v5_11 = new StringBuilder();
                    v5_11.append("--- 当前时间(");
                    v5_11.append(v3_7);
                    v5_11.append(") > 结束时间(");
                    v5_11.append(p21);
                    v5_11.append(")，设置为明天 ");
                    v5_11.append(p20);
                    com.yunke.util.j.c("wxz", v5_11.toString());
                    v13_0 = java.util.Calendar.getInstance();
                    v13_0.add(5, 1);
                    v13_0.set(11, v4_9);
                    v13_0.set(12, v2_11);
                    v13_0.set(13, 0);
                    v13_0.set(14, 0);
                }
            } else {
                StringBuilder v1_4 = new StringBuilder();
                v1_4.append("--- 当前时间(");
                v1_4.append(v3_7);
                v1_4.append(") < 开始时间(");
                v1_4.append(p20);
                v1_4.append(")，设置为今天 ");
                v1_4.append(p20);
                com.yunke.util.j.c("wxz", v1_4.toString());
            }
            int v0_6 = v13_0.getTimeInMillis();
            void v2_3 = new StringBuilder();
            v2_3.append("--- 下一次提醒时间 (毫秒): ");
            v2_3.append(v0_6);
            com.yunke.util.j.c("wxz", v2_3.toString());
            this.k(v0_6);
            com.yunke.helper.ui.automaticHosting.OneTimeWorkerKt.scheduleOneTimeWork(v0_6);
            return;
        } else {
            com.yunke.util.j.c("wxz", "--- 防止重复进入，距离上次调用不足3秒");
            return;
        }
    }

    public final void r(android.content.Context p7)
    {
        String v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil v0_3 = this.c();
        String v1_1 = 0;
        if (v0_3 == null) {
            v2_0 = 0;
        } else {
            v2_0 = kotlin.jvm.internal.Intrinsics.areEqual(v0_3.g(), Boolean.FALSE);
        }
        if (v2_0 != null) {
            com.yunke.util.j.c("wxz", "timeReceiver---当前是关闭状态，不去处理---");
        } else {
            if (v0_3 != null) {
                v1_1 = kotlin.jvm.internal.Intrinsics.areEqual(v0_3.h(), Boolean.FALSE);
            }
            if (v1_1 != null) {
            }
        }
        com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil v0_2;
        if (v0_3 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_3.f();
        }
        String v2_2;
        if (v0_2 == null) {
            v2_2 = 0;
        } else {
            v2_2 = v0_2.getWorkEnd();
        }
        kotlin.Unit v7_1;
        String v4_1 = new StringBuilder();
        v4_1.append("ScheduleAlarm : timeReceiver mDelayTime=");
        v4_1.append(v2_2);
        com.yunke.util.j.c("wxz", v4_1.toString());
        if (v0_2 == null) {
            v7_1 = 0;
        } else {
            String v2_5 = com.yunke.util.GsonUtils.a.d(v0_2);
            String v4_3 = new StringBuilder();
            v4_3.append("----hostingEntity");
            v4_3.append(v2_5);
            com.yunke.util.j.c("wxz", v4_3.toString());
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.e = (v0_2.getIdleTime() * 60000);
            if (com.yunke.common.utils.e.u(v0_2.getWorkStart(), v0_2.getWorkEnd())) {
                com.yunke.util.j.c("wxz", "---在结束时间内，五分钟，");
                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.j(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.e, p7);
                com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil v0_6 = com.yunke.util.TaskAutoManager.a;
                if (!v0_6.l()) {
                    com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil.a.d(p7);
                } else {
                    com.yunke.util.j.c("wxz", "---当前托管正在执行中，不用去重新启动了，");
                    kotlin.Unit v7_3 = v0_6.k();
                    com.yunke.helper.ui.automaticHosting.AutomaticHostingUtil v0_9 = new StringBuilder();
                    v0_9.append("--sss---");
                    v0_9.append(v7_3);
                    com.yunke.util.j.c("wxz", v0_9.toString());
                }
                v7_1 = kotlin.Unit.INSTANCE;
            } else {
                com.yunke.util.j.c("wxz", "---当前时间超出了结束时间，定时设置到第二天");
                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.q(v0_2.getWorkStart(), v0_2.getWorkEnd());
                return;
            }
        }
        if (v7_1 == null) {
            com.yunke.util.j.c("wxz", "当前配置异常，直接结束");
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(this, 0, 1, 0);
        }
        return;
    }

    public final void s(android.content.Context p4)
    {
        android.content.Context v1_3;
        if (p4 != 0) {
            v1_3 = p4;
            if (v1_3 != null) {
                v1_3.unregisterReceiver(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.g);
                com.yunke.util.j.c("wxz", "AutomaticHostingReminderAlarm: 注销BroadcastReceiver成功");
                if ((p4 == 0) || (kotlin.jvm.internal.Intrinsics.areEqual(p4, com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.f))) {
                    com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.f = 0;
                    return;
                }
            }
        } else {
            v1_3 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.f;
        }
        return;
    }
}
