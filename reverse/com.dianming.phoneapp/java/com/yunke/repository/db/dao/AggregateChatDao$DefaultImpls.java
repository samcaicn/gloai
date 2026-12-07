package com.yunke.repository.db.dao;
public final class AggregateChatDao$DefaultImpls {

    public static synthetic com.yunke.repository.db.table.AggregateChatModel selectPrivateSendMessageInteractionOnlyAllModel$default(com.yunke.repository.db.dao.AggregateChatDao p0, String p1, Integer p2, java.util.List p3, Integer p4, int p5, Object p6)
    {
        if (p6 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPrivateSendMessageInteractionOnlyAllModel");
        } else {
            if ((p5 & 2) != 0) {
                p2 = Integer.valueOf(1);
            }
            if ((p5 & 8) != 0) {
                p4 = Integer.valueOf(-1);
            }
            return p0.selectPrivateSendMessageInteractionOnlyAllModel(p1, p2, p3, p4);
        }
    }

    public static synthetic com.yunke.repository.db.table.AggregateChatModel selectPrivateSendMessageInteractionOnlyModel$default(com.yunke.repository.db.dao.AggregateChatDao p0, String p1, Integer p2, java.util.List p3, Integer p4, int p5, Object p6)
    {
        if (p6 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectPrivateSendMessageInteractionOnlyModel");
        } else {
            if ((p5 & 2) != 0) {
                p2 = Integer.valueOf(1);
            }
            if ((p5 & 8) != 0) {
                p4 = Integer.valueOf(-1);
            }
            return p0.selectPrivateSendMessageInteractionOnlyModel(p1, p2, p3, p4);
        }
    }
}
