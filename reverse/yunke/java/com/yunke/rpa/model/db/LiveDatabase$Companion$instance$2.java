package com.yunke.rpa.model.db;
final class LiveDatabase$Companion$instance$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.rpa.model.db.LiveDatabase$Companion$instance$2 INSTANCE;

    static LiveDatabase$Companion$instance$2()
    {
        com.yunke.rpa.model.db.LiveDatabase$Companion$instance$2.INSTANCE = new com.yunke.rpa.model.db.LiveDatabase$Companion$instance$2();
        return;
    }

    public LiveDatabase$Companion$instance$2()
    {
        super(0);
        return;
    }

    public final com.yunke.rpa.model.db.LiveDatabase invoke()
    {
        return ((com.yunke.rpa.model.db.LiveDatabase) androidx.room.Room.databaseBuilder(com.yunke.base.YKAppContext.Companion.getContext(), com.yunke.rpa.model.db.LiveDatabase, "yk_live_data.db").build());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
