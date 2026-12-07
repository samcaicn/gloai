package com.yunke.repository.db.dao;
public final class XhsVideoCommentAggregateChatDao$DefaultImpls {

    public static Object executeInTransaction(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao p0, kotlin.jvm.functions.Function1 p1, kotlin.coroutines.Continuation p2)
    {
        kotlin.Unit v0_0 = p1.invoke(p2);
        if (v0_0 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v0_0;
        }
    }

    public static synthetic com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionByAccount$default(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao p0, String p1, Integer p2, String p3, String p4, int p5, Object p6)
    {
        if (p6 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPrivateSendMessageInteractionByAccount");
        } else {
            if ((p5 & 2) != 0) {
                p2 = Integer.valueOf(1);
            }
            return p0.selectPrivateSendMessageInteractionByAccount(p1, p2, p3, p4);
        }
    }

    public static synthetic com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionByTaskKey$default(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao p6, String p7, Integer p8, String p9, String p10, String p11, int p12, Object p13)
    {
        if (p13 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPrivateSendMessageInteractionByTaskKey");
        } else {
            if ((p12 & 2) != 0) {
                p8 = Integer.valueOf(1);
            }
            return p6.selectPrivateSendMessageInteractionByTaskKey(p7, p8, p9, p10, p11);
        }
    }

    public static synthetic com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionByTaskKeyOne$default(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao p0, Integer p1, String p2, int p3, Object p4)
    {
        if (p4 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPrivateSendMessageInteractionByTaskKeyOne");
        } else {
            if ((p3 & 1) != 0) {
                p1 = Integer.valueOf(1);
            }
            return p0.selectPrivateSendMessageInteractionByTaskKeyOne(p1, p2);
        }
    }

    public static synthetic com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel$default(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao p0, String p1, Integer p2, int p3, Object p4)
    {
        if (p4 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPrivateSendMessageInteractionOnlyAllModel");
        } else {
            if ((p3 & 2) != 0) {
                p2 = Integer.valueOf(1);
            }
            return p0.selectPrivateSendMessageInteractionOnlyAllModel(p1, p2);
        }
    }

    public static synthetic com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel$default(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao p0, String p1, Integer p2, String p3, String p4, int p5, Object p6)
    {
        if (p6 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPrivateSendMessageInteractionOnlyAllModel");
        } else {
            if ((p5 & 2) != 0) {
                p2 = Integer.valueOf(1);
            }
            return p0.selectPrivateSendMessageInteractionOnlyAllModel(p1, p2, p3, p4);
        }
    }

    public static synthetic com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyAllModelByToday$default(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao p0, String p1, Integer p2, int p3, Object p4)
    {
        if (p4 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPrivateSendMessageInteractionOnlyAllModelByToday");
        } else {
            if ((p3 & 2) != 0) {
                p2 = Integer.valueOf(1);
            }
            return p0.selectPrivateSendMessageInteractionOnlyAllModelByToday(p1, p2);
        }
    }

    public static synthetic com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel selectPrivateSendMessageInteractionOnlyModel$default(com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao p0, String p1, Integer p2, int p3, Object p4)
    {
        if (p4 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPrivateSendMessageInteractionOnlyModel");
        } else {
            if ((p3 & 2) != 0) {
                p2 = Integer.valueOf(1);
            }
            return p0.selectPrivateSendMessageInteractionOnlyModel(p1, p2);
        }
    }
}
