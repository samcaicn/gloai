package com.yunke.repository.db.dao;
public final class AiSnsInteractionDao$DefaultImpls {

    public static synthetic int updateAiSnsInteractionReply$default(com.yunke.repository.db.dao.AiSnsInteractionDao p0, String p1, String p2, java.util.Date p3, int p4, Object p5)
    {
        if (p5 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateAiSnsInteractionReply");
        } else {
            if ((p4 & 4) != 0) {
                p3 = new java.util.Date();
            }
            return p0.updateAiSnsInteractionReply(p1, p2, p3);
        }
    }
}
