package com.yunke.helper.autoTask;
final class AiAutoDBUtil$getNotReplyMessageXHSVideo$1$1$1$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.entity.YunkeDataListEntity b;
    final synthetic java.util.List c;
    final synthetic com.yunke.repository.db.dao.XhsVideoCommentMessageReplyDao d;

    AiAutoDBUtil$getNotReplyMessageXHSVideo$1$1$1$a(com.yunke.entity.YunkeDataListEntity p1, java.util.List p2, com.yunke.repository.db.dao.XhsVideoCommentMessageReplyDao p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.autoTask.AiAutoDBUtil$getNotReplyMessageXHSVideo$1$1$1$a(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiAutoDBUtil$getNotReplyMessageXHSVideo$1$1$1$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p41)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p41);
            com.yunke.helper.autoTask.AiAutoDBUtil.e();
            String v3_0 = this.c;
            java.util.Set v4_0 = this.d;
            kotlin.Unit v0_1 = this.b.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "body.data");
            kotlin.Unit v0_8 = v0_1.iterator();
            while (v0_8.hasNext()) {
                String v5_8 = ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) v0_8.next());
                String v6_6 = com.yunke.util.GsonUtils.a;
                StringBuilder v7_4 = v6_6.d(v5_8);
                String v8_16 = new StringBuilder();
                v8_16.append("---当前操作数据--");
                v8_16.append(v7_4);
                com.yunke.util.j.d(v8_16.toString());
                if (v5_8.getReplyStatus() == 1) {
                    String v6_7 = v6_6.d(v5_8);
                    String v8_19 = new StringBuilder();
                    v8_19.append("保存内容");
                    v8_19.append(v6_7);
                    com.yunke.util.j.a("getNotReplyMessageWechatVideo====", v8_19.toString());
                    StringBuilder v7_8 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "mContext");
                    String v6_11 = com.yunke.repository.db.AppDB.Companion.get(v7_8).getXhsVideoCommentAggregateChatDao();
                    StringBuilder v7_10 = new com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1073741823, 0);
                    v7_10.setId(v5_8.getId());
                    v7_10.setVideoName(v5_8.getVideoName());
                    v7_10.setThirdUserId(v5_8.getThirdUserId());
                    v7_10.setThirdUserNickName(v5_8.getThirdUserNickName());
                    v7_10.setThirdFriendId(v5_8.getThirdFriendId());
                    v7_10.setThirdFriendNickName(v5_8.getThirdFriendNickName());
                    v7_10.setComment(v5_8.getComment());
                    v7_10.setPrivateReply(v5_8.getPrivateReply());
                    v7_10.setCommentReply(v5_8.getCommentReply());
                    v7_10.setLike(v5_8.isLike());
                    v7_10.setFollow(v5_8.isFollow());
                    v7_10.setReplyCommentPmEnabled(v5_8.getReplyCommentPmEnabled());
                    v7_10.setReplyCommentPmType(v5_8.getReplyCommentPmType());
                    v7_10.setReplyCommentPmContent(v5_8.getReplyCommentPmContent());
                    String v8_13 = com.yunke.login.l0.C().userId;
                    if (v8_13 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_13, "LoginModule.getNotNullAPPUser().userId ?: \"\"");
                    } else {
                        v8_13 = "";
                    }
                    v7_10.setUserId(v8_13);
                    v6_11.aggregateChatInsert(v7_10);
                }
                com.yunke.helper.autoTask.AiAutoDBUtil.i().remove(v5_8.getId());
                if (v5_8.getReplyStatus() != 0) {
                    String v5_3 = v5_8.getId();
                    String v6_4 = com.yunke.login.l0.C().userId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "getNotNullAPPUser().userId");
                    String v5_4 = v4_0.delete(v5_3, v6_4);
                    StringBuilder v7_3 = new StringBuilder();
                    v7_3.append("删除结果: ");
                    v7_3.append(v5_4);
                    com.yunke.util.j.c("getNotReplyMessageWechatVideo", v7_3.toString());
                }
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
