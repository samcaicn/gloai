package com.yunke.helper.autoTask;
public final class AITaskTimeUtil {
    public static final com.yunke.helper.autoTask.AITaskTimeUtil a;
    public static final int b;

    static AITaskTimeUtil()
    {
        com.yunke.helper.autoTask.AITaskTimeUtil.a = new com.yunke.helper.autoTask.AITaskTimeUtil();
        return;
    }

    private AITaskTimeUtil()
    {
        return;
    }

    private final int c(boolean p11)
    {
        if (com.yunke.helper.script.Script.a.u().get()) {
            int v0_4 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            if (v0_4.r1()) {
                if (v0_4.n1()) {
                    if (com.yunke.helper.UiApp.mContext != null) {
                        StringBuilder v1_0 = v0_4.e0();
                        int v3_0 = v0_4.w0();
                        if ((v0_4.S() <= 0) || ((v1_0 - v0_4.S()) >= ((long) v0_4.w0()))) {
                            v0_4.B1();
                        } else {
                            StringBuilder v4_5 = ((int) (((long) (v3_0 + 10)) - (v1_0 - v0_4.S())));
                            String v6_6 = new StringBuilder();
                            v6_6.append("setAddFriendAlarmManager1111---");
                            v6_6.append(v4_5);
                            com.yunke.util.j.a("AutoTaskQueueService", v6_6.toString());
                        }
                        int v0_3 = v0_4.v1();
                        StringBuilder v4_8 = new StringBuilder();
                        v4_8.append("setAddFriendAlarmManager2222----time===");
                        v4_8.append(v3_0);
                        v4_8.append("----");
                        v4_8.append(v1_0);
                        com.yunke.util.j.a("AutoTaskQueueService", v4_8.toString());
                        StringBuilder v1_4 = new StringBuilder();
                        v1_4.append("setAddFriendAlarmManager3333----time===");
                        v1_4.append(v3_0);
                        v1_4.append("-----isOpenSendAlarmType==");
                        v1_4.append(p11);
                        v1_4.append("---privateMsgDetailTime==");
                        v1_4.append(v0_3);
                        com.yunke.util.j.a("AutoTaskQueueService", v1_4.toString());
                        if ((p11 != null) && (v3_0 > v0_3)) {
                            String v11_1 = (v0_3 * 1000);
                            StringBuilder v1_7 = new StringBuilder();
                            v1_7.append("setAddFriendAlarmManager4444----改成sendTime---");
                            v1_7.append(v11_1);
                            com.yunke.util.j.a("AutoTaskQueueService", v1_7.toString());
                            v3_0 = v0_3;
                        }
                        return (v3_0 * 1000);
                    } else {
                        return -1;
                    }
                } else {
                    return -1;
                }
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public final int a()
    {
        int v0_2;
        int v0_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.p0();
        if (v0_1 == 0) {
            v0_2 = 0;
        } else {
            v0_2 = (v0_1.isEmpty() ^ 1);
        }
        int v0_13 = this.b(v0_2);
        int v1_0 = this.d();
        int v2 = this.f();
        int v3 = this.e();
        int v4 = this.g();
        java.util.ArrayList v5_1 = new StringBuilder();
        v5_1.append("oneTime==");
        v5_1.append(v0_13);
        v5_1.append("--twoTime==");
        v5_1.append(v1_0);
        v5_1.append("--threeTime==");
        v5_1.append(v2);
        v5_1.append("--fourTime==");
        v5_1.append(v3);
        v5_1.append("--fiveTime==");
        v5_1.append(v4);
        com.yunke.util.j.a("AutoTaskQueueService", v5_1.toString());
        java.util.ArrayList v5_4 = new java.util.ArrayList();
        if (v0_13 > 0) {
            v5_4.add(Integer.valueOf(v0_13));
        }
        if (v1_0 > 0) {
            v5_4.add(Integer.valueOf(v1_0));
        }
        if (v2 > 0) {
            v5_4.add(Integer.valueOf(v2));
        }
        if (v3 > 0) {
            v5_4.add(Integer.valueOf(v3));
        }
        if (v4 > 0) {
            v5_4.add(Integer.valueOf(v4));
        }
        if (!v5_4.isEmpty()) {
            int v0_11 = ((Integer) kotlin.collections.CollectionsKt.minOrNull(v5_4));
            if (v0_11 == 0) {
                return -1;
            } else {
                return v0_11.intValue();
            }
        } else {
            return -1;
        }
    }

    public final int b(boolean p15)
    {
        if (com.yunke.helper.UiApp.mContext != null) {
            com.yunke.helper.autoTask.AITaskTimeUtil v0_6 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.a0();
            if (!v0_6.isEmpty()) {
                if (!v0_6.isEmpty()) {
                    com.yunke.helper.autoTask.AITaskTimeUtil v0_1 = v0_6.iterator();
                    while (v0_1.hasNext()) {
                        com.yunke.helper.autoTask.AiAutoDBUtil v2_3 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_1.next());
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getTaskType(), "3")) && ((v2_3.getTaskTypeQ().length() == 0) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getTaskTypeQ(), "1")))) {
                            java.util.ArrayList v8_1 = new java.util.ArrayList();
                            v8_1.add("3");
                            com.yunke.helper.autoTask.AITaskTimeUtil v0_4 = com.yunke.login.l0.C().userId;
                            if (v0_4 == null) {
                                v0_4 = "";
                            }
                            String v6 = v0_4;
                            com.yunke.helper.autoTask.AiAutoDBUtil v2_6 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "mContext");
                            if (com.yunke.repository.db.dao.PendingTasksDao$DefaultImpls.getFailureTaskByUserIdOrdered$default(com.yunke.repository.db.AppDB.Companion.get(v2_6).getPendingTasksDao(), v6, Integer.valueOf(1), v8_1, 0, com.yunke.common.util.DateUtils.a.f(), com.yunke.helper.autoTask.AiAutoDBUtil.x(com.yunke.helper.autoTask.AiAutoDBUtil.a, 0, 1, 0), 8, 0) == null) {
                                break;
                            }
                            com.yunke.util.j.a("AutoTaskQueueService", "加好友间隔时间");
                            return com.yunke.helper.autoTask.AITaskTimeUtil.a.c(p15);
                        }
                    }
                }
                return -1;
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public final int d()
    {
        if (com.yunke.helper.script.Script.a.u().get()) {
            int v0_5 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            if (v0_5.r1()) {
                if (v0_5.n1()) {
                    if (com.yunke.helper.UiApp.mContext != null) {
                        int v0_2 = (v0_5.v1() * 1000);
                        String v1_1 = new StringBuilder();
                        v1_1.append("---sendTime===");
                        v1_1.append(v0_2);
                        com.yunke.util.j.a("AutoTaskQueueService", v1_1.toString());
                        return v0_2;
                    } else {
                        return -1;
                    }
                } else {
                    return -1;
                }
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public final int e()
    {
        int v0_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if ((v0_0.X0()) && (v0_0.Q0())) {
            if (com.yunke.helper.script.Script.a.u().get()) {
                if (v0_0.r1()) {
                    if (v0_0.n1()) {
                        if (com.yunke.helper.UiApp.mContext != null) {
                            int v0_1 = v0_0.z0();
                            if (v0_1 != 0) {
                                String v1_6 = v0_1.getFrequencyType();
                                if (v1_6 != 3) {
                                    int v0_3;
                                    com.yunke.util.j.a("启动抖音评论定时任务", "启动托管");
                                    if (v1_6 != 2) {
                                        v0_3 = (v0_1.getFrequencyInterval() * 60);
                                    } else {
                                        v0_3 = (v0_1.getFrequencyInterval() * 3600);
                                    }
                                    String v1_8 = new StringBuilder();
                                    v1_8.append("抖音评论---sendTime===");
                                    v1_8.append(v0_3);
                                    com.yunke.util.j.a("AutoTaskQueueService", v1_8.toString());
                                    return (v0_3 * 1000);
                                } else {
                                    com.yunke.util.j.a("启动抖音评论定时任务", "按天，不需要起定时");
                                    return -1;
                                }
                            } else {
                                return -1;
                            }
                        } else {
                            return -1;
                        }
                    } else {
                        return -1;
                    }
                } else {
                    return -1;
                }
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public final int f()
    {
        int v0_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if ((v0_0.Z0()) && (v0_0.R0())) {
            if (com.yunke.helper.script.Script.a.u().get()) {
                if (v0_0.r1()) {
                    if (v0_0.n1()) {
                        if (com.yunke.helper.UiApp.mContext != null) {
                            int v0_1 = v0_0.C0();
                            if (v0_1 != 0) {
                                String v1_6 = v0_1.getFrequencyType();
                                if (v1_6 != 3) {
                                    int v0_3;
                                    com.yunke.util.j.a("启动视频号定时任务", "启动托管");
                                    if (v1_6 != 2) {
                                        v0_3 = (v0_1.getFrequencyInterval() * 60);
                                    } else {
                                        v0_3 = (v0_1.getFrequencyInterval() * 3600);
                                    }
                                    String v1_8 = new StringBuilder();
                                    v1_8.append("---sendTime===");
                                    v1_8.append(v0_3);
                                    com.yunke.util.j.a("AutoTaskQueueService", v1_8.toString());
                                    return (v0_3 * 1000);
                                } else {
                                    com.yunke.util.j.a("启动视频号定时任务", "按天，不需要起定时");
                                    return -1;
                                }
                            } else {
                                return -1;
                            }
                        } else {
                            return -1;
                        }
                    } else {
                        return -1;
                    }
                } else {
                    return -1;
                }
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public final int g()
    {
        int v0_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if ((v0_0.a1()) && (v0_0.S0())) {
            if (com.yunke.helper.script.Script.a.u().get()) {
                if (v0_0.r1()) {
                    if (v0_0.n1()) {
                        if (com.yunke.helper.UiApp.mContext != null) {
                            int v0_1 = v0_0.D0();
                            if (v0_1 != 0) {
                                String v1_6 = v0_1.getFrequencyType();
                                if (v1_6 != 3) {
                                    int v0_3;
                                    com.yunke.util.j.a("启动抖音评论定时任务", "启动托管");
                                    if (v1_6 != 2) {
                                        v0_3 = (v0_1.getFrequencyInterval() * 60);
                                    } else {
                                        v0_3 = (v0_1.getFrequencyInterval() * 3600);
                                    }
                                    String v1_8 = new StringBuilder();
                                    v1_8.append("小红书评论---sendTime===");
                                    v1_8.append(v0_3);
                                    com.yunke.util.j.a("AutoTaskQueueService", v1_8.toString());
                                    return (v0_3 * 1000);
                                } else {
                                    com.yunke.util.j.a("启动抖音评论定时任务", "按天，不需要起定时");
                                    return -1;
                                }
                            } else {
                                return -1;
                            }
                        } else {
                            return -1;
                        }
                    } else {
                        return -1;
                    }
                } else {
                    return -1;
                }
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public final void h(android.content.Context p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        if (p7 >= 0) {
            int v0_3;
            int v0_2 = p6.getSystemService("alarm");
            if (!(v0_2 instanceof android.app.AlarmManager)) {
                v0_3 = 0;
            } else {
                v0_3 = ((android.app.AlarmManager) v0_2);
            }
            long v1_1 = new android.content.Intent();
            v1_1.putExtra("type", "startTask");
            v1_1.putExtra("isFromMqtt", 0);
            v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AutoTaskQueueService);
            android.app.PendingIntent v6_1 = android.app.PendingIntent.getService(p6, 0, v1_1, 134217728);
            long v1_3 = new StringBuilder();
            v1_3.append("---sendTime===");
            v1_3.append(p7);
            com.yunke.util.j.a("AutoTaskQueueService", v1_3.toString());
            long vtmp9 = android.os.SystemClock.elapsedRealtime();
            if (v0_3 != 0) {
                v0_3.setExactAndAllowWhileIdle(2, (vtmp9 + ((long) p7)), v6_1);
            }
        }
        return;
    }
}
