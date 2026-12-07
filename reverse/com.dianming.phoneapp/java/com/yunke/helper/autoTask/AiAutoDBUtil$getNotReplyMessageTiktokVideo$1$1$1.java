package com.yunke.helper.autoTask;
public final class AiAutoDBUtil$getNotReplyMessageTiktokVideo$1$1$1 extends com.yunke.net.a {
    final synthetic java.util.List a;
    final synthetic com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao b;

    AiAutoDBUtil$getNotReplyMessageTiktokVideo$1$1$1(java.util.List p1, com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p5)
    {
        super.onError(p5);
        com.yunke.helper.autoTask.AiAutoDBUtil.d();
        StringBuilder v1_3 = this.a.iterator();
        while (v1_3.hasNext()) {
            com.yunke.helper.autoTask.AiAutoDBUtil.g().remove(((String) v1_3.next()));
        }
        String v5_1;
        if (p5 == null) {
            v5_1 = 0;
        } else {
            v5_1 = p5.getMessage();
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("网络请求失败: ");
        v1_1.append(v5_1);
        com.yunke.util.j.c("getNotReplyMessageWechatVideo", v1_1.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p8)
    {
        if ((p8 != null) && (p8.getData() != null)) {
            java.util.List v0_4 = com.yunke.util.GsonUtils.a.d(p8.getData());
            kotlinx.coroutines.CoroutineScope v1_0 = new StringBuilder();
            v1_0.append("---所有未读消息--");
            v1_0.append(v0_4);
            com.yunke.util.j.d(v1_0.toString());
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getDefaultScope(), 0, 0, new com.yunke.helper.autoTask.AiAutoDBUtil$getNotReplyMessageTiktokVideo$1$1$1$a(p8, this.a, this.b, 0), 3, 0);
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p4, Throwable p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "t");
        com.yunke.helper.autoTask.AiAutoDBUtil.c();
        StringBuilder v0_4 = this.a.iterator();
        while (v0_4.hasNext()) {
            com.yunke.helper.autoTask.AiAutoDBUtil.g().remove(((String) v0_4.next()));
        }
        String v5_1 = p5.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("网络请求失败: ");
        v0_2.append(v5_1);
        com.yunke.util.j.c("getNotReplyMessageWechatVideo", v0_2.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
