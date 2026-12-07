package com.yunke.helper.service;
public final class TaskManagerService extends android.app.IntentService {
    public static final int a;

    static TaskManagerService()
    {
        return;
    }

    public TaskManagerService()
    {
        super(com.yunke.helper.service.TaskManagerService.getName());
        return;
    }

    private final void b(String p3)
    {
        retrofit2.Call v0_1 = new StringBuilder();
        v0_1.append("postHyyLogHistory--发送内容实体---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.common.net.entity.FriendVerificationTemplateModel v3_2 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.service.TaskManagerService$postHyyLogHistory$entity$1().getType()));
            if (v3_2 != null) {
                com.yunke.common.net.d.witchNewWxz().G0(v3_2).enqueue(new com.yunke.helper.service.TaskManagerService$postHyyLogHistory$1(v3_2));
                return;
            }
        }
        return;
    }

    private final void c(String p3)
    {
        com.yunke.helper.service.TaskManagerService$postTiktokVideoCommentHistory$1 v0_1 = new StringBuilder();
        v0_1.append("postTiktokVideoCommentHistory--发送内容实体---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.common.net.d.witchNewWxz().v(((java.util.List) new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.service.TaskManagerService$postTiktokVideoCommentHistory$model$1().getType()))).enqueue(new com.yunke.helper.service.TaskManagerService$postTiktokVideoCommentHistory$1());
            return;
        } else {
            return;
        }
    }

    private final void d(String p3)
    {
        com.yunke.helper.service.TaskManagerService$postWechatVideoCommentHistory$1 v0_1 = new StringBuilder();
        v0_1.append("postWechatVideoCommentHistory--发送内容实体---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.common.net.d.witchNewWxz().v(((java.util.List) new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.service.TaskManagerService$postWechatVideoCommentHistory$model$1().getType()))).enqueue(new com.yunke.helper.service.TaskManagerService$postWechatVideoCommentHistory$1());
            return;
        } else {
            return;
        }
    }

    private final void e(String p3)
    {
        com.yunke.helper.service.TaskManagerService$postWechatVideoPrivateNotSendType$1 v0_1 = new StringBuilder();
        v0_1.append("postWechatVideoPrivateNotSendType--发送内容实体---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            retrofit2.Call v3_2 = ((com.yunke.repository.model.WechatVideoMessageAnalysisModel) com.yunke.util.GsonUtils.a.a(p3, com.yunke.repository.model.WechatVideoMessageAnalysisModel));
            if (v3_2 != null) {
                com.yunke.common.net.d.witchNewWxz().d3(v3_2).enqueue(new com.yunke.helper.service.TaskManagerService$postWechatVideoPrivateNotSendType$1());
                return;
            }
        }
        return;
    }

    private final void f(String p3)
    {
        com.yunke.helper.service.TaskManagerService$postWechatVideoReplyStatus$1 v0_1 = new StringBuilder();
        v0_1.append("postWechatVideoReplyStatus--发送内容实体---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            retrofit2.Call v3_2 = ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) com.yunke.util.GsonUtils.a.a(p3, com.yunke.common.net.entity.WechatVideoCommentMessageStatus));
            if (v3_2 != null) {
                com.yunke.common.net.d.witchNewWxz().F1(v3_2).enqueue(new com.yunke.helper.service.TaskManagerService$postWechatVideoReplyStatus$1());
                return;
            }
        }
        return;
    }

    private final void g(String p3)
    {
        com.yunke.helper.service.TaskManagerService$postXhsVideoCommentHistory$1 v0_1 = new StringBuilder();
        v0_1.append("postXhsVideoCommentHistory--发送内容实体---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.common.net.d.witchNewWxz().v(((java.util.List) new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.service.TaskManagerService$postXhsVideoCommentHistory$model$1().getType()))).enqueue(new com.yunke.helper.service.TaskManagerService$postXhsVideoCommentHistory$1());
            return;
        } else {
            return;
        }
    }

    private final void h(String p3)
    {
        com.yunke.helper.service.TaskManagerService$pushAutoTaskLog$1 v0_1 = new StringBuilder();
        v0_1.append("----pushTaskLog---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            retrofit2.Call v3_2 = ((com.yunke.common.net.entity.PostAutoTaskLogModel) com.yunke.util.GsonUtils.a.a(p3, com.yunke.common.net.entity.PostAutoTaskLogModel));
            if (v3_2 != null) {
                com.yunke.common.net.d.witchNewWxz().X0(v3_2).enqueue(new com.yunke.helper.service.TaskManagerService$pushAutoTaskLog$1());
            }
        }
        return;
    }

    private final void i(String p3)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("----pushTaskLog---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            retrofit2.Call v3_2 = ((com.yunke.common.net.request.TaskCompleteBody) com.yunke.util.GsonUtils.a.a(p3, com.yunke.common.net.request.TaskCompleteBody));
            if (v3_2 != null) {
                String v0_3 = v3_2.getTaskKey();
                if (v0_3 == null) {
                    v0_3 = "";
                }
                com.yunke.common.net.d.with().O0(v3_2).enqueue(new com.yunke.helper.service.TaskManagerService$pushTaskLog$1(v0_3));
            }
        }
        return;
    }

    private final void j(com.yunke.repository.db.table.TaskAddFriendModel p5)
    {
        retrofit2.Call v0_1;
        retrofit2.Call v0_4 = com.yunke.repository.db.AppDB.Companion.get(this).getTaskAddFriendDao();
        com.yunke.helper.service.TaskManagerService$pushTaskProgress$1 v1_3 = p5.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
        retrofit2.Call v0_10 = v0_4.taskAddFriendQueryTaskComplete(v1_3);
        if (v0_10 == null) {
            v0_1 = 0;
        } else {
            v0_1 = Integer.valueOf(v0_10.getNoPushCount());
        }
        retrofit2.Call v0_6;
        com.yunke.helper.service.TaskManagerService$pushTaskProgress$1 v1_0 = com.yunke.common.net.d.with();
        com.yunke.common.net.request.TaskCompleteBody v2_5 = new com.yunke.common.net.request.TaskCompleteBody().friendKey(p5.getFriendKey()).friendStatus(p5.getStatus()).userId(com.yunke.common.i.d().getUserId()).taskKey(p5.getTaskKey());
        if ((v0_1 == null) || (v0_1.intValue() != 1)) {
            v0_6 = 2;
        } else {
            v0_6 = 3;
        }
        v1_0.O0(v2_5.doStatus(v0_6).num(1)).enqueue(new com.yunke.helper.service.TaskManagerService$pushTaskProgress$1(p5, this));
        return;
    }

    private final void k(String p3)
    {
        com.yunke.helper.service.TaskManagerService$pushTiktokFollowersTaskLog$1 v0_1 = new StringBuilder();
        v0_1.append("抖音吸粉上传日志----pushTiktokFollowersTaskLog---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            retrofit2.Call v3_2 = ((com.yunke.repository.model.TiktokFollowersPushTaskModel) com.yunke.util.GsonUtils.a.a(p3, com.yunke.repository.model.TiktokFollowersPushTaskModel));
            if (v3_2 != null) {
                com.yunke.common.net.d.witchNewWxz().U1(v3_2).enqueue(new com.yunke.helper.service.TaskManagerService$pushTiktokFollowersTaskLog$1());
            }
        }
        return;
    }

    private final void l(String p3)
    {
        com.yunke.helper.service.TaskManagerService$pushTiktokGrowUpTaskLog$1 v0_1 = new StringBuilder();
        v0_1.append("成长上传日志----pushTaskLog---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            retrofit2.Call v3_2 = ((java.util.List) new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.service.TaskManagerService$pushTiktokGrowUpTaskLog$needDeleteFiles$1().getType()));
            if (v3_2 != null) {
                com.yunke.common.net.d.witchNewWxz().W(v3_2).enqueue(new com.yunke.helper.service.TaskManagerService$pushTiktokGrowUpTaskLog$1());
            }
        }
        return;
    }

    public final void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "result");
        com.yunke.helper.service.TaskManagerService$postCommentHistory$1 v0_7 = new StringBuilder();
        v0_7.append("postCommentHistory--发送内容实体---");
        v0_7.append(p3);
        com.yunke.util.j.d(v0_7.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            retrofit2.Call v3_2 = ((com.yunke.repository.model.GetCommentContentModel) com.yunke.util.GsonUtils.a.a(p3, com.yunke.repository.model.GetCommentContentModel));
            if (v3_2 != null) {
                com.yunke.common.net.d.A().b(v3_2).enqueue(new com.yunke.helper.service.TaskManagerService$postCommentHistory$1());
                return;
            }
        }
        return;
    }

    protected void onHandleIntent(android.content.Intent p7)
    {
        com.yunke.util.j.a("postCommentHistory----", "TaskManagerService---");
        if (p7 != null) {
            int v1_1 = 0;
            int v0_16 = p7.getIntExtra("type", 0);
            if (v0_16 == 1) {
                com.yunke.helper.entity.SocketPullEntity v7_8 = com.yunke.repository.db.AppDB.Companion.get(this).getTaskAddFriendDao().taskAddFriendQueryNotPushTaskStatus();
                if ((v7_8 != null) && (!android.text.TextUtils.isEmpty(v7_8.getTaskKey()))) {
                    com.yunke.util.GsonUtils.a.d(v7_8);
                    this.j(v7_8);
                }
            } else {
                if (v0_16 == 2) {
                    this.i(String.valueOf(p7.getStringExtra("body")));
                    return;
                } else {
                    if (v0_16 == 55) {
                        this.a(String.valueOf(p7.getStringExtra("body")));
                        return;
                    } else {
                        if (v0_16 == 66) {
                            this.h(String.valueOf(p7.getStringExtra("body")));
                            return;
                        } else {
                            if (v0_16 == 88) {
                                this.l(String.valueOf(p7.getStringExtra("body")));
                                return;
                            } else {
                                if (v0_16 == 99) {
                                    this.k(String.valueOf(p7.getStringExtra("body")));
                                    return;
                                } else {
                                    switch (v0_16) {
                                        case 77:
                                            this.d(String.valueOf(p7.getStringExtra("body")));
                                            return;
                                        case 78:
                                            this.f(String.valueOf(p7.getStringExtra("body")));
                                            return;
                                        case 79:
                                            this.e(String.valueOf(p7.getStringExtra("body")));
                                            return;
                                        case 80:
                                            this.c(String.valueOf(p7.getStringExtra("body")));
                                            return;
                                        case 81:
                                            this.g(String.valueOf(p7.getStringExtra("body")));
                                            return;
                                        case 82:
                                            this.b(String.valueOf(p7.getStringExtra("body")));
                                            return;
                                        default:
                                            com.yunke.helper.entity.SocketPullEntity v7_3 = p7.getStringExtra("data");
                                            if (!android.text.TextUtils.isEmpty(v7_3)) {
                                                com.yunke.helper.entity.SocketPullEntity v7_4 = com.yunke.util.GsonUtils.a.a(v7_3, com.yunke.helper.entity.SocketPullEntity);
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_4, "null cannot be cast to non-null type com.yunke.helper.entity.SocketPullEntity");
                                                com.yunke.helper.entity.SocketPullEntity v7_5 = ((com.yunke.helper.entity.SocketPullEntity) v7_4);
                                                if (v7_5.getData() != null) {
                                                    int v0_7;
                                                    int v0_6 = v7_5.getData();
                                                    if (v0_6 == 0) {
                                                        v0_7 = 0;
                                                    } else {
                                                        v0_7 = Integer.valueOf(v0_6.size());
                                                    }
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
                                                    if (v0_7.intValue() > 0) {
                                                        int v0_10 = v7_5.getData();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_10);
                                                        int v0_11 = v0_10.size();
                                                        while (v1_1 < v0_11) {
                                                            com.yunke.repository.db.dao.TaskAddFriendDao v2_1 = com.yunke.repository.db.AppDB.Companion;
                                                            com.yunke.repository.db.table.TaskAddFriendModel v3_1 = v2_1.get(this).getTaskAddFriendDao();
                                                            long v4_0 = v7_5.getData();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_0);
                                                            long v4_3 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4_0.get(v1_1)).getAddFriendId();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "body.data!![i].addFriendId");
                                                            if (v3_1.taskAddFriendQueryAddFriendId(v4_3.intValue()) == null) {
                                                                com.yunke.repository.db.dao.TaskAddFriendDao v2_3 = v2_1.get(this).getTaskAddFriendDao();
                                                                com.yunke.repository.db.table.TaskAddFriendModel v3_4 = new com.yunke.repository.db.table.TaskAddFriendModel();
                                                                long v4_5 = v7_5.getData();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5);
                                                                long v4_8 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4_5.get(v1_1)).getAddFriendId();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "body.data!![i].addFriendId");
                                                                v3_4.setAddFriendId(v4_8.intValue());
                                                                long v4_10 = v7_5.getData();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_10);
                                                                v3_4.setTaskKey(((com.yunke.common.net.entity.AddFriendItemEntity) v4_10.get(v1_1)).getTaskKey());
                                                                long v4_14 = v7_5.getData();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_14);
                                                                v3_4.setFriendKey(((com.yunke.common.net.entity.AddFriendItemEntity) v4_14.get(v1_1)).getFriendKey());
                                                                long v4_18 = v7_5.getData();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_18);
                                                                v3_4.setSecurityFriendKey(((com.yunke.common.net.entity.AddFriendItemEntity) v4_18.get(v1_1)).getSecurityFriendKey());
                                                                long v4_22 = v7_5.getData();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_22);
                                                                v3_4.setFriendCompany(((com.yunke.common.net.entity.AddFriendItemEntity) v4_22.get(v1_1)).getFriendCompany());
                                                                long v4_26 = v7_5.getData();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_26);
                                                                v3_4.setFriendPhone(((com.yunke.common.net.entity.AddFriendItemEntity) v4_26.get(v1_1)).getFriendPhone());
                                                                long v4_30 = v7_5.getData();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_30);
                                                                v3_4.setMessage(((com.yunke.common.net.entity.AddFriendItemEntity) v4_30.get(v1_1)).getMessage());
                                                                long v4_34 = v7_5.getData();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_34);
                                                                v3_4.setRemark(((com.yunke.common.net.entity.AddFriendItemEntity) v4_34.get(v1_1)).getRemark());
                                                                long v4_38 = v7_5.getData();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_38);
                                                                v3_4.setLabel(((com.yunke.common.net.entity.AddFriendItemEntity) v4_38.get(v1_1)).getLabel());
                                                                long v4_42 = v7_5.getData();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_42);
                                                                v3_4.setDetail(((com.yunke.common.net.entity.AddFriendItemEntity) v4_42.get(v1_1)).getDetail());
                                                                long v4_46 = v7_5.getData();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_46);
                                                                v3_4.setStatus(((com.yunke.common.net.entity.AddFriendItemEntity) v4_46.get(v1_1)).getStatus());
                                                                v3_4.setCreateTime(new java.util.Date().getTime());
                                                                v2_3.taskAddFriendInsert(v3_4);
                                                            }
                                                            v1_1++;
                                                        }
                                                    }
                                                }
                                            }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }
}
