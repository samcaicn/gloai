package com.yunke.home.data;
final class HomeLiveRepository$getPreStartTaskInfoList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.data.HomeLiveRepository this$0;

    public HomeLiveRepository$getPreStartTaskInfoList$2(com.yunke.home.data.HomeLiveRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.HomeLiveRepository$getPreStartTaskInfoList$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeLiveRepository$getPreStartTaskInfoList$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p34)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.e.b(p34);
            java.util.Iterator v1_1 = (System.currentTimeMillis() + ((long) 5000));
            java.util.ArrayList v3_3 = new java.util.ArrayList();
            java.util.Iterator v1_3 = com.yunke.home.data.HomeLiveRepository.f(this.this$0).getPreStartTaskList(v1_1);
            if (v1_3 != null) {
                java.util.List v0_1 = this.this$0;
                java.util.Iterator v1_4 = v1_3.iterator();
                while (v1_4.hasNext()) {
                    timber.log.Timber$a v2_6 = ((com.yunke.home.model.db.livetask.TaskContent) v1_4.next());
                    String v4_9 = com.yunke.home.data.HomeLiveRepository.e(v0_1).getTaskById(v2_6.getTaskId());
                    if ((v4_9 == null) || (v4_9.getStatus() == 0)) {
                        com.yunke.api.live.model.TaskInfo v7_0 = 0;
                        if (v4_9 == null) {
                            timber.log.Timber$a v2_9 = ((com.yunke.api.live.model.CurrentTaskResponse) com.yunke.base.utils.JsonUtils.a.b(v2_6.getContent(), com.yunke.api.live.model.CurrentTaskResponse));
                            if (v2_9 != null) {
                                String v4_11 = 0;
                                com.yunke.api.live.model.TaskInfo v7_3 = com.yunke.home.data.j.a(v2_9, 0);
                                if (v7_3 != null) {
                                    com.yunke.api.live.model.CurrentTaskResponse v23;
                                    String v8_2 = v2_9.getRealTaskType();
                                    String v22 = v2_9.getYunkeRoomId();
                                    int v9_3 = v2_9.getRoom();
                                    if (v9_3 == 0) {
                                        v23 = 0;
                                    } else {
                                        v23 = v9_3.getName();
                                    }
                                    com.yunke.api.live.model.CurrentTaskResponse v24;
                                    int v9_5 = v2_9.getRoom();
                                    if (v9_5 == 0) {
                                        v24 = 0;
                                    } else {
                                        v24 = v9_5.getThumbnail();
                                    }
                                    com.yunke.api.live.model.RoomType v25 = com.yunke.home.data.HomeLiveRepository.h(v0_1, v2_9);
                                    int v9_7 = v2_9.getRoom();
                                    if (v9_7 != 0) {
                                        int v9_8 = v9_7.getRoomConfigMap();
                                        if (v9_8 != 0) {
                                            v4_11 = v9_8.getComponents();
                                        }
                                    }
                                    Object[] v30;
                                    if (v2_9.getTimerTask() != 1) {
                                        v30 = 0;
                                    } else {
                                        v30 = 1;
                                    }
                                    v3_3.add(new com.yunke.api.live.model.LiveInfo(v7_3, v8_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, v2_9.getHumanType(), v2_9.getHumanRoomId(), 0, 0, v22, v23, v24, v25, 0, v4_11, 0, 0, v30, 6842364, 0));
                                }
                            } else {
                                Object[] v5_0 = new Object[0];
                                timber.log.Timber.a.r("currentTaskResponse == null", v5_0);
                            }
                        } else {
                            timber.log.Timber$a v2_3 = ((com.yunke.api.live.model.LiveInfo) com.yunke.base.utils.JsonUtils.a.a(v4_9.getContent(), com.yunke.api.live.model.LiveInfo));
                            if (v2_3 != null) {
                                v2_3.getTaskInfo().setLocalTask(1);
                                com.yunke.home.data.HomeLiveRepository.c(v0_1, v2_3, v4_9.getContent());
                                v7_0 = v2_3;
                            }
                            if (v7_0 != null) {
                                v3_3.add(v7_0);
                            }
                        }
                    } else {
                        com.yunke.api.live.model.LiveInfo v6_3 = timber.log.Timber.a.v("WebLiveDebug");
                        String v4_2 = v4_9.getStatus();
                        com.yunke.api.live.model.TaskInfo v7_2 = v2_6.getTaskId();
                        int v9_2 = new StringBuilder();
                        v9_2.append("本地任务 status=");
                        v9_2.append(v4_2);
                        v9_2.append(" 已结束，跳过调度并清理 taskId=");
                        v9_2.append(v7_2);
                        Object[] v5_3 = new Object[0];
                        v6_3.r(v9_2.toString(), v5_3);
                        com.yunke.home.data.HomeLiveRepository.f(v0_1).removeTaskByTaskId(v2_6.getTaskId());
                    }
                }
            }
            return kotlin.collections.CollectionsKt___CollectionsKt.y0(v3_3, new com.yunke.home.data.HomeLiveRepository$getPreStartTaskInfoList$2$a());
        }
    }
}
