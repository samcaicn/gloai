package com.yunke.helper.service;
public final class PushSnsContentService extends android.app.IntentService {
    public static final int a;

    static PushSnsContentService()
    {
        return;
    }

    public PushSnsContentService()
    {
        super(com.yunke.helper.service.PushSnsContentService.getSimpleName());
        return;
    }

    public static final synthetic void a(com.yunke.helper.service.PushSnsContentService p0, java.util.List p1)
    {
        p0.e(p1);
        return;
    }

    private final void b(String p3)
    {
        com.yunke.util.j.d("---getSnsRepeatList----");
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            com.yunke.common.net.d.witchNewWxz().U2(new com.yunke.common.net.request.BatchIdBody().batchId(p3)).enqueue(new com.yunke.helper.service.PushSnsContentService$getSnsRepeatList$1(this));
            return;
        } else {
            com.yunke.util.j.d("---当前任务结束了，不去处理了---");
            return;
        }
    }

    private final void c(java.util.List p7)
    {
        com.yunke.repository.db.dao.AiSnsInteractionDao v0_2 = com.yunke.repository.db.AppDB.Companion.get(this).getAiSnsInteractionDao();
        java.util.Iterator v7_1 = p7.iterator();
        while (v7_1.hasNext()) {
            String v1_1 = ((com.yunke.common.net.request.AiSnsContentsBody) v7_1.next());
            com.yunke.repository.db.table.AiSnsInteractionModel v2_1 = new com.yunke.repository.db.table.AiSnsInteractionModel();
            com.yunke.util.LogUtils v3_1 = com.yunke.login.l0.C().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getNotNullAPPUser().userId");
            v2_1.setUserId(v3_1);
            com.yunke.util.LogUtils v3_2 = v1_1.getOtherId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "contentsBody.otherId");
            v2_1.setMd5(v3_2);
            com.yunke.util.LogUtils v3_3 = v1_1.getWxNickName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "contentsBody.wxNickName");
            v2_1.setWxNickName(v3_3);
            String v1_2 = v1_1.getContent();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "contentsBody.content");
            v2_1.setContent(v1_2);
            v2_1.setCreateTime(new java.util.Date());
            String v1_5 = v0_2.aiSnsInteractionInsert(v2_1);
            StringBuilder v4_4 = new StringBuilder();
            v4_4.append("添加结果：");
            v4_4.append(v1_5);
            com.yunke.util.LogUtils.a.c(v4_4.toString());
        }
        return;
    }

    private final void d(java.util.List p4)
    {
        com.yunke.util.j.d("---pushSnsContent-----");
        com.yunke.helper.service.PushSnsContentService$pushSnsContent$1 v0_2 = new com.yunke.common.net.request.AiQuestionBody();
        v0_2.setQuestionType(3);
        v0_2.setContents(p4);
        if (com.yunke.util.TaskAutoManager.a.k()) {
            v0_2.setExecuteBatchId(com.yunke.helper.task.TaskId.get().taskCreateUUID);
            retrofit2.Call v4_3 = v0_2.getExecuteBatchId();
            String v1_1 = new StringBuilder();
            v1_1.append("pushSnsContent");
            v1_1.append(v4_3);
            com.yunke.util.j.a("AutoTaskQueueService", v1_1.toString());
        }
        com.yunke.common.net.d.witchNewWxz().t2(v0_2).enqueue(new com.yunke.helper.service.PushSnsContentService$pushSnsContent$1());
        return;
    }

    private final void e(java.util.List p6)
    {
        com.yunke.repository.db.dao.AiSnsInteractionDao v0_2 = com.yunke.repository.db.AppDB.Companion.get(this).getAiSnsInteractionDao();
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            String v1_1 = ((com.yunke.common.net.entity.SnsContentReplyEntity) v6_1.next());
            com.yunke.repository.db.table.AiSnsInteractionModel v2_1 = com.yunke.login.l0.C().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getNotNullAPPUser().userId");
            String v3_1 = v1_1.getOtherId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "it.otherId");
            com.yunke.repository.db.table.AiSnsInteractionModel v2_2 = v0_2.selectAiSnsInteractionModel(v2_1, v3_1);
            if (v2_2 != null) {
                String v3_2 = v1_1.getReply();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "it.reply");
                v2_2.setReply(v3_2);
                v2_2.setLike(String.valueOf(v1_1.getLike()));
                v0_2.updateAiSnsInteractionModel(v2_2);
            }
        }
        return;
    }

    protected void onHandleIntent(android.content.Intent p11)
    {
        int v3_1;
        com.yunke.util.j.d("---PushSnsContentService");
        StringBuilder v1_2 = com.yunke.util.LogUtils.a;
        v1_2.c("---PushSnsContentService");
        String v2_2 = 0;
        if (p11 == null) {
            v3_1 = 0;
        } else {
            v3_1 = ((String) com.demon.corektx.IntentExtKt.get(p11, "type", ""));
        }
        String v0_6;
        if (p11 == null) {
            v0_6 = 0;
        } else {
            v0_6 = ((String) com.demon.corektx.IntentExtKt.get(p11, "batchId", ""));
        }
        String v0_8;
        String v6 = String.valueOf(v0_6);
        if (p11 == null) {
            v0_8 = 0;
        } else {
            v0_8 = p11.getStringExtra("body");
        }
        if (p11 != null) {
            v2_2 = p11.getStringExtra("id");
        }
        if ((!android.text.TextUtils.isEmpty(v3_1)) && (v3_1 != 0)) {
            switch (v3_1.hashCode()) {
                case 48:
                    if ((v3_1.equals("0")) && (!android.text.TextUtils.isEmpty(v0_8))) {
                        String v11_26 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.service.PushSnsContentService$onHandleIntent$type$1().getType()));
                        String v0_2 = com.yunke.util.GsonUtils.a.d(v11_26);
                        StringBuilder v1_1 = new StringBuilder();
                        v1_1.append("---去上传分析内容---");
                        v1_1.append(v0_2);
                        com.yunke.util.j.d(v1_1.toString());
                        if ((v11_26 != null) && (!v11_26.isEmpty())) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_26, "listBody");
                            this.c(v11_26);
                            this.d(v11_26);
                        }
                    }
                    break;
                case 49:
                    if (v3_1.equals("1")) {
                        String v11_16 = new StringBuilder();
                        v11_16.append("---PushSnsContentService--获取");
                        v11_16.append(v6);
                        v1_2.c(v11_16.toString());
                        if (!android.text.TextUtils.isEmpty(v6)) {
                            this.b(v6);
                            return;
                        }
                    }
                case 50:
                    if (v3_1.equals("2")) {
                        com.yunke.repository.db.dao.AiSnsInteractionDao v4_1 = com.yunke.repository.db.AppDB.Companion.get(this).getAiSnsInteractionDao();
                        String v5 = com.yunke.login.l0.C().userId;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "getNotNullAPPUser().userId");
                        com.yunke.repository.db.dao.AiSnsInteractionDao$DefaultImpls.updateAiSnsInteractionReply$default(v4_1, v5, v6, 0, 4, 0);
                        return;
                    }
                case 51:
                    if ((v3_1.equals("3")) && ((v2_2 != null) && (!android.text.TextUtils.isEmpty(v2_2)))) {
                        com.yunke.util.j.d("----去主动拉数据-----");
                        this.b(v2_2);
                        return;
                    }
                default:
            }
        }
        return;
    }
}
