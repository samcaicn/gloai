package com.yunke.rpa.model.db.dao;
public interface LiveMatchingRulesDao {

    public abstract com.yunke.rpa.model.db.MatchingRuleRecordEntity queryActionResult(long p0, String p1);

    public abstract int queryCount(long p0, String p1, String p2);

    public abstract int queryCountGroupBYUid(long p0, String p1, String p2);

    public abstract com.yunke.rpa.model.db.MatchingRuleRecordEntity queryLastKeywordResult(long p0, String p1, String p2, String p3);

    public abstract int queryLastKeywordResultAfterRecordTime(long p0, long p1, String p2);

    public abstract int queryUserCount(long p0, String p1, String p2);

    public abstract void upsert(com.yunke.rpa.model.db.MatchingRuleRecordEntity p0);
}
