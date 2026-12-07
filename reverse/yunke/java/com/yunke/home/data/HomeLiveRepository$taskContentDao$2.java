package com.yunke.home.data;
final class HomeLiveRepository$taskContentDao$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.data.HomeLiveRepository$taskContentDao$2 INSTANCE;

    static HomeLiveRepository$taskContentDao$2()
    {
        com.yunke.home.data.HomeLiveRepository$taskContentDao$2.INSTANCE = new com.yunke.home.data.HomeLiveRepository$taskContentDao$2();
        return;
    }

    public HomeLiveRepository$taskContentDao$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.model.db.livetask.TaskContentDao invoke()
    {
        return com.yunke.home.model.db.livetask.LiveTaskDatabase.Companion.getInstance().taskContentDao();
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
