package com.yunke.repository.db.dao;
public final class TiktokVideoCommentMessageReplyDao$DefaultImpls {

    public static Object executeInTransaction(com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao p0, kotlin.jvm.functions.Function1 p1, kotlin.coroutines.Continuation p2)
    {
        kotlin.Unit v0_0 = p1.invoke(p2);
        if (v0_0 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v0_0;
        }
    }
}
