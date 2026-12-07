package com.yunke.repository.db.dao;
public interface WechatFriendInformationDao {

    public abstract void wechatFriendInfoDelete();

    public abstract com.yunke.repository.db.table.WechatFriendInformationModel wechatFriendInfoQueryByFriendWxId(String p0, String p1, String p2);

    public abstract com.yunke.repository.db.table.WechatFriendInformationModel wechatFriendInfoQueryExists(String p0, String p1, String p2, String p3, String p4, String p5, String p6);

    public abstract void wechatFriendInfoUpdateLabel(String p0, java.util.Date p1, String p2, String p3, String p4);

    public abstract void wechatFriendInfoUpdateStart(int p0, String p1, String p2, String p3);

    public abstract void wechatFriendInfoUpdateStart(int p0, java.util.Date p1, String p2, String p3, String p4);

    public abstract String wechatFriendInformationCheck(String p0, String p1, String p2);

    public abstract long wechatFriendInformationInsert(com.yunke.repository.db.table.WechatFriendInformationModel p0);

    public abstract int wechatFriendInformationQueryAddFriends(String p0, String p1);

    public abstract com.yunke.repository.db.table.WechatFriendInformationModel wechatFriendInformationQueryAddressBookFriendFromModel(int p0, String p1, String p2, String p3, String p4);

    public abstract java.util.List wechatFriendInformationQueryAll(String p0, int p1, int p2);

    public abstract com.yunke.repository.db.table.WechatFriendInformationModel wechatFriendInformationQueryByFriendWxId(String p0, String p1, String p2);

    public abstract java.util.List wechatFriendInformationQueryByFrinedWx(String p0, java.util.List p1, int p2, int p3);

    public abstract java.util.List wechatFriendInformationQueryByFrinedWxIds(String p0, java.util.List p1, int p2, int p3);

    public abstract androidx.lifecycle.LiveData wechatFriendInformationQueryCount(String p0, String p1);

    public abstract java.util.List wechatFriendInformationQueryFriendHeadImage(String p0);

    public abstract androidx.lifecycle.LiveData wechatFriendInformationQueryFriendsCount(String p0);

    public abstract int wechatFriendInformationQueryNewFriendCount();

    public abstract java.util.List wechatFriendInformationQueryNotLabel(String p0);

    public abstract java.util.List wechatFriendInformationQueryNotSnyc(String p0);

    public abstract java.util.List wechatFriendInformationQueryNotSync(String p0);

    public abstract java.util.List wechatFriendInformationQueryNote(String p0, String p1);

    public abstract com.yunke.repository.db.table.WechatFriendInformationModel wechatFriendInformationQueryQuickFriendFromModel(int p0, String p1, String p2);

    public abstract java.util.List wechatFriendInformationQuerySearch(String p0, int p1, int p2, String p3);

    public abstract java.util.List wechatFriendInformationQuerySearchByLabel(String p0, String p1, int p2, int p3, String p4);

    public abstract java.util.List wechatFriendInformationQuerySearchNotCommunicated(String p0, int p1, int p2, String p3);

    public abstract java.util.List wechatFriendInformationQuerySearchSevenDaysCommunicated(String p0, int p1, int p2, String p3, long p4);

    public abstract java.util.List wechatFriendInformationQuerySevenDaysCommunicated(String p0, long p1);

    public abstract java.util.List wechatFriendInformationQueryStartFriendInfo(String p0);

    public abstract com.yunke.repository.db.table.WechatFriendInformationModel wechatFriendInformationQueryWechactAlias(String p0, String p1, String p2);

    public abstract androidx.lifecycle.LiveData wechatFriendInformationStatistics(String p0);

    public abstract int wechatFriendInformationUpdateAvatarLocalPath(String p0, java.util.Date p1, String p2, String p3, String p4);

    public abstract int wechatFriendInformationUpdateAvatarUrl(String p0, java.util.Date p1, String p2, String p3, String p4);

    public abstract int wechatFriendInformationUpdateCommunicationTime(java.util.Date p0, String p1, String p2, String p3);

    public abstract int wechatFriendInformationUpdateContactResults(String p0, String p1, String p2, String p3);

    public abstract int wechatFriendInformationUpdateInfo(String p0, String p1, String p2, Integer p3, String p4, String p5, String p6, java.util.Date p7, String p8, String p9, String p10, Integer p11, String p12);

    public abstract int wechatFriendInformationUpdateRemark(String p0, String p1, String p2, String p3);

    public abstract int wechatFriendInformationUpdateSalesProgress(String p0, String p1, String p2, String p3);

    public abstract int wechatFriendInformationUpdateSyncInfo(String p0, Integer p1, java.util.Date p2, String p3, String p4, String p5);

    public abstract int wechatFriendInformationUpdateWeWorkState(Integer p0, java.util.Date p1, String p2, String p3, String p4);

    public abstract int wechatFriendSysInformationUpdateInfo(String p0, String p1, String p2, Integer p3, String p4, String p5, String p6, java.util.Date p7, String p8, String p9, String p10, Integer p11, String p12);

    public abstract androidx.lifecycle.LiveData wechatLabelInformationStatistics(String p0, String p1);
}
