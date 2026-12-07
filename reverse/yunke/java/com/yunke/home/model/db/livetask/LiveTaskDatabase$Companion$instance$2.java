package com.yunke.home.model.db.livetask;
final class LiveTaskDatabase$Companion$instance$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.model.db.livetask.LiveTaskDatabase$Companion$instance$2 INSTANCE;

    static LiveTaskDatabase$Companion$instance$2()
    {
        com.yunke.home.model.db.livetask.LiveTaskDatabase$Companion$instance$2.INSTANCE = new com.yunke.home.model.db.livetask.LiveTaskDatabase$Companion$instance$2();
        return;
    }

    public LiveTaskDatabase$Companion$instance$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.model.db.livetask.LiveTaskDatabase invoke()
    {
        return ((com.yunke.home.model.db.livetask.LiveTaskDatabase) androidx.room.Room.databaseBuilder(com.yunke.base.YKAppContext.Companion.getContext(), com.yunke.home.model.db.livetask.LiveTaskDatabase, "yk_director_task.db").build());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
