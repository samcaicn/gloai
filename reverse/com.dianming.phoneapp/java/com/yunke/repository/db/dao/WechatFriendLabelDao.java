package com.yunke.repository.db.dao;
public interface WechatFriendLabelDao {

    public abstract void wechatFriendLabelDelete();

    public abstract void wechatFriendLabelDeleteFriendLabel(String p0, String p1, String p2, String p3);

    public abstract void wechatFriendLabelDeleteFriends(String p0, String p1, String p2);

    public abstract long wechatFriendLabelInsert(com.yunke.repository.db.table.WechatFriendLabelModel p0);

    public abstract varargs void wechatFriendLabelInsert(com.yunke.repository.db.table.WechatFriendLabelModel[] p0);

    public abstract java.util.List wechatFriendLabelQueryFriends(String p0, String p1, String p2);

    public abstract java.util.List wechatFriendLabelQueryFriends2(String p0, String p1, int p2, int p3);

    public abstract java.util.List wechatFriendLabelQueryFriendsLabels(String p0, String p1, String p2);

    public abstract androidx.lifecycle.LiveData wechatFriendLabelQueryLabelCount(String p0);

    public abstract java.util.List wechatFriendLabelQueryLabelFriends(String p0, String p1);

    public abstract java.util.List wechatFriendLabelQueryLabelFromStar(String p0, boolean p1);

    public abstract java.util.List wechatFriendLabelQueryLabels(String p0);

    public abstract boolean wechatFriendLabelQueryStartLabel(String p0, String p1);

    public abstract java.util.List wechatFriendLabelQueryStartLabelCount(String p0);

    public abstract java.util.List wechatFriendLabelQueryWechatId(String p0);

    public abstract java.util.List wechatFriendLabelQueryWechatIdLabel(String p0, String p1);

    public abstract int wechatFriendLabelUpdateCancelStartLabel(String p0, java.util.Date p1, String p2, java.util.List p3);

    public abstract void wechatFriendLabelUpdateStart(boolean p0, java.util.Date p1, String p2, String p3);

    public abstract void wechatFriendLabelUpdateStartColor(String p0, java.util.Date p1, String p2, String p3);

    public abstract int wechatFriendLabelUpdateStartLabel(String p0, java.util.Date p1, String p2, java.util.List p3);
}
