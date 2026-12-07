package com.yunke.home.model.db;
final class MaterialDatabase$Companion$instance$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.model.db.MaterialDatabase$Companion$instance$2 INSTANCE;

    static MaterialDatabase$Companion$instance$2()
    {
        com.yunke.home.model.db.MaterialDatabase$Companion$instance$2.INSTANCE = new com.yunke.home.model.db.MaterialDatabase$Companion$instance$2();
        return;
    }

    public MaterialDatabase$Companion$instance$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.model.db.MaterialDatabase invoke()
    {
        return ((com.yunke.home.model.db.MaterialDatabase) androidx.room.Room.databaseBuilder(com.yunke.base.YKAppContext.Companion.getContext(), com.yunke.home.model.db.MaterialDatabase, "yk_material.db").allowMainThreadQueries().build());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
