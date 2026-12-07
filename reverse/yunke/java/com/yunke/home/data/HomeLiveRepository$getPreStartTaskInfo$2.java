package com.yunke.home.data;
final class HomeLiveRepository$getPreStartTaskInfo$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.data.HomeLiveRepository this$0;

    public HomeLiveRepository$getPreStartTaskInfo$2(com.yunke.home.data.HomeLiveRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.home.data.HomeLiveRepository$getPreStartTaskInfo$2 v0_1 = new com.yunke.home.data.HomeLiveRepository$getPreStartTaskInfo$2(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeLiveRepository$getPreStartTaskInfo$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p43)
    {
        String v1_13 = kotlin.coroutines.intrinsics.a.e();
        Object[] v2_11 = this.label;
        String v4 = 0;
        if (v2_11 == null) {
            kotlin.e.b(p43);
            timber.log.Timber$b v5_0 = System.currentTimeMillis();
            Object[] v2_3 = com.yunke.home.data.HomeLiveRepository.f(this.this$0).getPreStartTask(v5_0);
            if (v2_3 == null) {
                v2_3 = com.yunke.home.data.HomeLiveRepository.f(this.this$0).getInWindowNotStartedTask(v5_0);
                if (v2_3 == null) {
                    Object[] v2_10 = new Object[0];
                    timber.log.Timber.a.v("WebLiveDebug").r("调度查询无任务：未来任务=null 已到点任务=null", v2_10);
                    return 0;
                }
            }
            timber.log.Timber$b v5_2 = timber.log.Timber.a;
            com.yunke.home.data.HomeLiveRepository v6_0 = v5_2.v("WebLiveDebug");
            long v9_2 = v2_3.getTaskId();
            timber.log.Timber$b v11_2 = v2_3.getStatus();
            int v12_1 = new StringBuilder();
            v12_1.append("调度查询命中 taskId=");
            v12_1.append(v9_2);
            v12_1.append(" status=");
            v12_1.append(v11_2);
            boolean v10_0 = new Object[0];
            v6_0.a(v12_1.toString(), v10_0);
            com.yunke.home.data.HomeLiveRepository v6_1 = this.this$0;
            long v9_6 = com.yunke.home.data.HomeLiveRepository.e(v6_1).getTaskById(v2_3.getTaskId());
            if ((v9_6 == 0) || (v9_6.getStatus() == 0)) {
                if (v9_6 != 0) {
                    long v9_9 = ((com.yunke.api.live.model.LiveInfo) com.yunke.base.utils.JsonUtils.a.a(v9_6.getContent(), com.yunke.api.live.model.LiveInfo));
                    if (v9_9 == 0) {
                        v9_9 = 0;
                    } else {
                        v9_9.getTaskInfo().setLocalTask(1);
                    }
                    if ((v9_9 != 0) && (!v9_9.isNewInfo())) {
                        return v9_9;
                    }
                }
                long v9_10 = com.yunke.base.utils.JsonUtils.a;
                boolean v10_8 = ((com.yunke.api.live.model.CurrentTaskResponse) v9_10.b(v2_3.getContent(), com.yunke.api.live.model.CurrentTaskResponse));
                if (v10_8) {
                    timber.log.Timber$b v11_5 = v10_8.getYunkeRoomId();
                    if ((v11_5 != null) && ((v11_5.length() != 0) && ((v10_8.getRoom() != null) && (v10_8.getType() != 6)))) {
                        timber.log.Timber$b v11_9 = v5_2.v("WebLiveDebug");
                        String v13_3 = v10_8.getType();
                        Object[] v14_2 = new StringBuilder();
                        v14_2.append("房间任务 type=");
                        v14_2.append(v13_3);
                        v14_2.append(" 归一为 6(LIVE_STUDIO)");
                        Object[] v14_0 = new Object[0];
                        v11_9.r(v14_2.toString(), v14_0);
                        v10_8.setType(6);
                    }
                    timber.log.Timber$b v11_0 = com.yunke.home.data.j.b(v10_8, 0, 1, 0);
                    if (v11_0 != null) {
                        timber.log.Timber$b v0_8;
                        Object[] v2_0 = new Object[0];
                        v5_2.v("WebLiveDebug").a("trans2TasInfo 成功，开始构建 LiveInfo", v2_0);
                        v11_0.setRenderFormat(com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE.getRequestSizeByLivePlatform(v11_0.getRatioType()));
                        timber.log.Timber$b v0_4 = v10_8.getYunkeRoomId();
                        if ((v0_4 == null) || ((v0_4.length() == 0) || (v10_8.getRoom() == null))) {
                            v0_8 = 0;
                        } else {
                            v0_8 = com.yunke.base.utils.ComponentParser.a.a(v10_8);
                        }
                        int v22;
                        String v17 = v10_8.getRealTaskType();
                        String v1_2 = v10_8.getTaskAgent();
                        if (v1_2 == null) {
                            v22 = 0;
                        } else {
                            v22 = d4.a.c(v1_2.getVoiceVolume());
                        }
                        int v32;
                        com.yunke.api.rpa.model.InteractionNewRule v20 = com.yunke.home.data.HomeLiveRepository.a(v6_1, v10_8);
                        com.yunke.api.rpa.model.ShopCarRule v21 = com.yunke.home.data.HomeLiveRepository.b(v6_1, v10_8);
                        String v18 = v10_8.getId();
                        String v19 = v10_8.getTiktokRoomId();
                        String v31 = v10_8.getYunkeRoomId();
                        String v1_5 = v10_8.getRoom();
                        if (v1_5 == null) {
                            v32 = 0;
                        } else {
                            v32 = v1_5.getName();
                        }
                        int v33;
                        String v1_7 = v10_8.getRoom();
                        if (v1_7 == null) {
                            v33 = 0;
                        } else {
                            v33 = v1_7.getThumbnail();
                        }
                        String v1_9;
                        if (v0_8 == null) {
                            v1_9 = com.yunke.api.live.model.RoomType.NORMAL;
                        } else {
                            v1_9 = v0_8.getRoomType();
                            if (v1_9 == null) {
                            }
                        }
                        com.yunke.api.live.model.RoomType v34 = v1_9;
                        String v1_10;
                        if (v0_8 == null) {
                            v1_10 = kotlin.collections.o.j();
                        } else {
                            v1_10 = v0_8.getComponents();
                            if (v1_10 == null) {
                            }
                        }
                        java.util.List v35 = v1_10;
                        String v1_11;
                        if (v0_8 == null) {
                            v1_11 = 0;
                        } else {
                            v1_11 = v0_8.getComponents();
                        }
                        int v37;
                        String v36 = v9_10.d(v1_11);
                        if (v0_8 == null) {
                            v37 = 0;
                        } else {
                            v37 = v0_8.getDurationByComponentId();
                        }
                        if (v0_8 != null) {
                            v4 = v0_8.getBackgroundPath();
                        }
                        Object[] v39;
                        if (v10_8.getTimerTask() != 1) {
                            v39 = 0;
                        } else {
                            v39 = 1;
                        }
                        com.yunke.api.live.model.LiveInfo v15_2 = new com.yunke.api.live.model.LiveInfo(v11_0, v17, v18, v19, v20, v21, v22, 0, 0, 0, 0, v10_8.getHumanType(), v10_8.getHumanRoomId(), 0, 0, v31, v32, v33, v34, v35, v36, v37, v4, v39, 26496, 0);
                        timber.log.Timber$b v0_10 = v5_2.v("WebLiveDebug");
                        String v1_15 = v15_2.getComponents().size();
                        Object[] v2_7 = new StringBuilder();
                        v2_7.append("LiveInfo 构建完成，返回调度 components=");
                        v2_7.append(v1_15);
                        Object[] v2_8 = new Object[0];
                        v0_10.k(v2_7.toString(), v2_8);
                        return v15_2;
                    } else {
                        timber.log.Timber$b v5_1 = v5_2.v("WebLiveDebug");
                        long v9_0 = v2_3.getTaskId();
                        long v7_2 = new StringBuilder();
                        v7_2.append("trans2TasInfo 返回 null，标记任务错误 taskId=");
                        v7_2.append(v9_0);
                        Object[] v8_1 = new Object[0];
                        v5_1.r(v7_2.toString(), v8_1);
                        long v7_4 = v2_3.getTaskId();
                        this.label = 1;
                        if (v6_1.x(v7_4, this) == v1_13) {
                            return v1_13;
                        }
                    }
                } else {
                    Object[] v2_9 = new Object[0];
                    v5_2.v("WebLiveDebug").r("currentTaskResponse == null（content 解析失败）", v2_9);
                    return 0;
                }
            } else {
                timber.log.Timber$b v0_13 = v5_2.v("WebLiveDebug");
                String v1_18 = v9_6.getStatus();
                long v9_1 = v2_3.getTaskId();
                String v3_2 = new StringBuilder();
                v3_2.append("本地任务 status=");
                v3_2.append(v1_18);
                v3_2.append(" 已结束，跳过调度并清理 taskId=");
                v3_2.append(v9_1);
                String v3_3 = new Object[0];
                v0_13.r(v3_2.toString(), v3_3);
                com.yunke.home.data.HomeLiveRepository.f(v6_1).removeTaskByTaskId(v2_3.getTaskId());
                return 0;
            }
        } else {
            if (v2_11 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p43);
            }
        }
        return 0;
    }
}
