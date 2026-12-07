package com.yunke.home.data;
final class HomeLiveRepository$getCurrentTaskFromRemote$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.data.HomeLiveRepository this$0;

    public HomeLiveRepository$getCurrentTaskFromRemote$2(com.yunke.home.data.HomeLiveRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.HomeLiveRepository$getCurrentTaskFromRemote$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeLiveRepository$getCurrentTaskFromRemote$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p26)
    {
        Object[] v2_2;
        com.yunke.home.data.HomeLiveRepository v1_3;
        com.yunke.home.data.HomeLiveRepository v1_11 = kotlin.coroutines.intrinsics.a.e();
        Object[] v2_7 = this.label;
        try {
            if (v2_7 == null) {
                kotlin.e.b(p26);
                Object[] v2_3 = new com.yunke.home.data.HomeLiveRepository$getCurrentTaskFromRemote$2$currentTaskResponse$1(this.this$0, 0);
                this.label = 1;
                v2_2 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v2_3, this, 1, 0);
                if (v2_2 != v1_11) {
                    v2_2 = ((com.yunke.api.live.model.CurrentTaskResponse) v2_2);
                    if (v2_2 == null) {
                        com.yunke.home.data.HomeLiveRepository.g(this.this$0);
                        return v2_2;
                    } else {
                        if (com.yunke.home.data.HomeLiveRepository.f(this.this$0).getNotPreExecuteTaskIdByTaskId(v2_2.getTaskNumber()) == null) {
                            if (com.yunke.home.data.HomeLiveRepository.e(this.this$0).getNotPreExecuteTaskIdByTaskId(v2_2.getTaskNumber()) == null) {
                                if (v2_2.getExecuteJob() != null) {
                                    String v8_16;
                                    String v8_15 = v2_2.getExecuteJob();
                                    if (v8_15 == null) {
                                        v8_16 = 0;
                                    } else {
                                        v8_16 = v8_15.getExecuteType();
                                    }
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_16, "live")) {
                                        String v8_18 = v2_2.getExecuteJob();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_18);
                                        v2_2.setStatus(v8_18.getExecuteStatus());
                                        if (v2_2.getStatus() == 0) {
                                            String v8_21 = v2_2.getCreateTime();
                                            if (v8_21 == null) {
                                                com.yunke.home.data.HomeLiveRepository v1_5 = com.yunke.api.live.model.TaskInfo.Companion;
                                                v2_2.setStart(v1_5.getDateFormat().format(new java.util.Date()));
                                                com.yunke.home.data.HomeLiveRepository v9_0 = new Object[0];
                                                timber.log.Timber.a.a("强制设置开始时间为当前时间", v9_0);
                                                Object v4_3 = v2_2.getEnd();
                                                if ((v4_3 == null) || (v4_3.length() == 0)) {
                                                    com.yunke.home.data.HomeLiveRepository v1_9;
                                                    Object v4_5 = java.util.Calendar.getInstance();
                                                    v4_5.add(11, 8);
                                                    v2_2.setEnd(v1_5.getDateFormat().format(v4_5.getTime()));
                                                    if (v2_2.getDuration() != 0) {
                                                        v1_9 = v2_2.getDuration();
                                                    } else {
                                                        v1_9 = 28800;
                                                    }
                                                    v2_2.setDuration(v1_9);
                                                }
                                            } else {
                                                com.yunke.home.data.HomeLiveRepository v9_6 = this.this$0;
                                                String v8_22 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().parse(v8_21);
                                                if ((v8_22 == null) || ((System.currentTimeMillis() - v8_22.getTime()) < 86400000)) {
                                                } else {
                                                    Object[] v11_2 = new Object[0];
                                                    timber.log.Timber.a.a("任务已过期", v11_2);
                                                    String v8_25 = v2_2.getId();
                                                    this.L$0 = v2_2;
                                                    this.L$1 = v9_6;
                                                    this.label = 2;
                                                    if (v9_6.z(v8_25, 2, this) != v1_11) {
                                                        v1_3 = v9_6;
                                                        com.yunke.home.data.HomeLiveRepository.f(v1_3).removeTaskByTaskId(v2_2.getTaskNumber());
                                                        return 0;
                                                    } else {
                                                        return v1_11;
                                                    }
                                                }
                                            }
                                        } else {
                                            com.yunke.home.data.HomeLiveRepository.f(this.this$0).removeTaskByTaskId(v2_2.getTaskNumber());
                                            return 0;
                                        }
                                    }
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    }
                }
            } else {
                if (v2_7 == 1) {
                    kotlin.e.b(p26);
                    v2_2 = p26;
                } else {
                    if (v2_7 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_3 = ((com.yunke.home.data.HomeLiveRepository) this.L$1);
                        v2_2 = ((com.yunke.api.live.model.CurrentTaskResponse) this.L$0);
                        kotlin.e.b(p26);
                        com.yunke.home.data.HomeLiveRepository.f(v1_3).removeTaskByTaskId(v2_2.getTaskNumber());
                        return 0;
                    }
                }
            }
        } catch (Exception) {
        }
        com.yunke.home.data.HomeLiveRepository v1_10 = timber.log.Timber.a;
        String v8_6 = v1_10.v("WebLiveDebug");
        com.yunke.home.data.HomeLiveRepository v9_1 = v2_2.getId();
        String v10_0 = v2_2.getStatus();
        Object[] v11_0 = v2_2.getStart();
        long v12_0 = v2_2.getEnd();
        long v13_1 = new StringBuilder();
        v13_1.append("拉取到任务 ");
        v13_1.append(v9_1);
        v13_1.append(" status=");
        v13_1.append(v10_0);
        v13_1.append(" start=");
        v13_1.append(v11_0);
        v13_1.append(" end=");
        v13_1.append(v12_0);
        v13_1.append(" 已执行过检查通过");
        Object[] v11_1 = new Object[0];
        v8_6.a(v13_1.toString(), v11_1);
        if ((v2_2.getStatus() == 1) && (v2_2.isLocalTask() == 0)) {
            v2_2.setStatus(0);
        }
        if (v2_2.getStatus() == 0) {
            long v7_0 = v2_2.getStartTime();
            String v10_5 = v2_2.getEndTime();
            if (v7_0 == 0) {
                StringBuilder v5_3 = java.util.Calendar.getInstance();
                v5_3.add(11, 24);
                v7_0 = System.currentTimeMillis();
                v10_5 = v5_3.getTimeInMillis();
                v2_2.setDuration(86400);
            }
            long v12_3 = new com.yunke.home.model.db.livetask.TaskContent(v2_2.getTaskNumber(), v2_2.getId(), v7_0, v10_5, (((long) v2_2.getDuration()) * 1000), v2_2.getStatus(), com.yunke.api.live.model.LivePlatformKt.stringToLivePlatform(v2_2.getPlatform()).getValue(), com.yunke.base.utils.JsonUtils.a.d(v2_2));
            com.yunke.home.data.HomeLiveRepository.g(this.this$0);
            com.yunke.home.data.HomeLiveRepository.f(this.this$0).upsert(v12_3);
            com.yunke.home.model.db.livetask.TaskContentDao v0_6 = v1_10.v("WebLiveDebug");
            Object[] v3_6 = v12_3.getTaskId();
            com.yunke.home.data.HomeLiveRepository v1_12 = v12_3.getStatus();
            long v7_3 = v12_3.getStartTime();
            String v10_7 = v12_3.getEndTime();
            StringBuilder v5_5 = new StringBuilder();
            v5_5.append("任务已入库 taskId=");
            v5_5.append(v3_6);
            v5_5.append(" status=");
            v5_5.append(v1_12);
            v5_5.append(" startTime=");
            v5_5.append(v7_3);
            v5_5.append(" endTime=");
            v5_5.append(v10_7);
            Object[] v3_7 = new Object[0];
            v0_6.k(v5_5.toString(), v3_7);
            return v2_2;
        } else {
            com.yunke.home.model.db.livetask.TaskContentDao v0_7 = v1_10.v("WebLiveDebug");
            com.yunke.home.data.HomeLiveRepository v1_16 = v2_2.getStatus();
            Object[] v2_5 = new StringBuilder();
            v2_5.append("任务 status=");
            v2_5.append(v1_16);
            v2_5.append(" 非0，放弃调度");
            Object[] v2_6 = new Object[0];
            v0_7.r(v2_5.toString(), v2_6);
            return 0;
        }
    }
}
