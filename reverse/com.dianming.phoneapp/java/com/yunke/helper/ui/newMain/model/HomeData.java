package com.yunke.helper.ui.newMain.model;
public final class HomeData {
    public static final com.yunke.helper.ui.newMain.model.HomeData a;
    private static final com.yunke.helper.ui.newMain.model.HomeDeadlineTodo b;
    private static final com.yunke.helper.ui.newMain.model.HomeOverview c;
    private static final java.util.List d;
    private static final com.yunke.helper.ui.newMain.model.HomeRecommendMaterial e;
    public static final int f;

    static HomeData()
    {
        com.yunke.helper.ui.newMain.model.HomeData.a = new com.yunke.helper.ui.newMain.model.HomeData();
        com.yunke.helper.ui.newMain.model.HomeData.b = new com.yunke.helper.ui.newMain.model.HomeDeadlineTodo("批量群发：618活动话术", "18:00");
        com.yunke.helper.ui.newMain.model.HomeData.c = new com.yunke.helper.ui.newMain.model.HomeOverview(new com.yunke.helper.ui.newMain.model.HomePendingStats(0, 0, 0), new com.yunke.helper.ui.newMain.model.HomeResultStats(0, 0, 0));
        com.yunke.helper.ui.newMain.model.HomeQuickAction v4_1 = new com.yunke.helper.ui.newMain.model.HomeQuickAction("massSend", "批量群发", 2131232418);
        new com.yunke.helper.ui.newMain.model.HomeQuickAction("addFriend", "添加好友", 2131232419);
        new com.yunke.helper.ui.newMain.model.HomeQuickAction("scriptLibrary", "话术库", 2131231972);
        new com.yunke.helper.ui.newMain.model.HomeQuickAction("likeComment", "点赞评论", 2131232246);
        new com.yunke.helper.ui.newMain.model.HomeQuickAction("autoGreet", "自动打招呼", 2131232266);
        com.yunke.helper.ui.newMain.model.HomeData.d = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.model.HomeQuickAction[] {v4_1, new com.yunke.helper.ui.newMain.model.HomeQuickAction("autoReply", "自动回复", 2131232267)}));
        com.yunke.helper.ui.newMain.model.HomeData.f = 8;
        return;
    }

    private HomeData()
    {
        return;
    }

    public final com.yunke.helper.ui.newMain.model.HomeDeadlineTodo a()
    {
        return com.yunke.helper.ui.newMain.model.HomeData.b;
    }

    public final com.yunke.helper.ui.newMain.model.HomeOverview b()
    {
        return com.yunke.helper.ui.newMain.model.HomeData.c;
    }

    public final java.util.List c()
    {
        return com.yunke.helper.ui.newMain.model.HomeData.d;
    }

    public final com.yunke.helper.ui.newMain.model.HomeRecommendMaterial d()
    {
        return com.yunke.helper.ui.newMain.model.HomeData.e;
    }
}
