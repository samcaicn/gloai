package com.yunke.helper.service;
public final class PushSnsContentService$getSnsRepeatList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.PushSnsContentService a;

    PushSnsContentService$getSnsRepeatList$1(com.yunke.helper.service.PushSnsContentService p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(java.util.Map p0)
    {
        com.yunke.helper.service.PushSnsContentService$getSnsRepeatList$1.d(p0);
        return;
    }

    private static final void d(java.util.Map p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$replyMap");
        com.yunke.helper.task.data.m0.D(((java.util.HashMap) p1));
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p4)
    {
        super.onError(p4);
        com.yunke.util.j.d("---------onError----");
        String v4_2 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("---onError--");
        v1_2.append(v4_2);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    public void c(com.yunke.entity.YunkeDataListEntity p6)
    {
        com.yunke.helper.service.d v1_0 = com.yunke.util.GsonUtils.a;
        String v2_2 = v1_0.d(p6);
        java.util.List v3_1 = new StringBuilder();
        v3_1.append("---onSuccess--");
        v3_1.append(v2_2);
        com.yunke.util.LogUtils.a.c(v3_1.toString());
        java.util.LinkedHashMap v0_1 = v1_0.d(p6);
        com.yunke.helper.service.d v1_2 = new StringBuilder();
        v1_2.append("---onSuccess--");
        v1_2.append(v0_1);
        com.yunke.util.j.d(v1_2.toString());
        if ((p6 != null) && (p6.getData() != null)) {
            java.util.LinkedHashMap v0_4 = this.a;
            com.yunke.helper.service.d v1_3 = p6.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "body.data");
            com.yunke.helper.service.PushSnsContentService.a(v0_4, v1_3);
            Thread v6_1 = p6.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "body.data");
            java.util.LinkedHashMap v0_6 = new java.util.LinkedHashMap();
            Thread v6_2 = v6_1.iterator();
            while (v6_2.hasNext()) {
                com.yunke.helper.service.d v1_9 = v6_2.next();
                String v2_6 = ((com.yunke.common.net.entity.SnsContentReplyEntity) v1_9).getWxNickName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "it.wxNickName");
                java.util.List v3_3 = v0_6.get(v2_6);
                if (v3_3 == null) {
                    v3_3 = new java.util.ArrayList();
                    v0_6.put(v2_6, v3_3);
                }
                ((java.util.List) v3_3).add(v1_9);
            }
            Thread v6_4 = com.yunke.util.GsonUtils.a.d(v0_6);
            com.yunke.helper.service.d v1_6 = new StringBuilder();
            v1_6.append("----当前整合后的待回复内容---");
            v1_6.append(v6_4);
            com.yunke.util.j.d(v1_6.toString());
            new Thread(new com.yunke.helper.service.d(v0_6)).start();
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.LogUtils.a.c("---onFailure--");
        com.yunke.util.j.d("------onFailure--");
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.c(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
