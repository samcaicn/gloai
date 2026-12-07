package com.yunke.module_db;
public final class YunkePushMsgDatabase$Companion {

    private YunkePushMsgDatabase$Companion()
    {
        return;
    }

    public synthetic YunkePushMsgDatabase$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    private final com.yunke.module_db.YunkePushMsgDatabase createInstance(android.content.Context p2)
    {
        com.yunke.module_db.YunkePushMsgDatabase v1_4 = androidx.room.Room.databaseBuilder(p2.getApplicationContext(), com.yunke.module_db.YunkePushMsgDatabase, "aiOutbound_yunke_push_msg.db").fallbackToDestructiveMigration().build();
        v1_4.getClass();
        return ((com.yunke.module_db.YunkePushMsgDatabase) v1_4);
    }

    public final com.yunke.module_db.YunkePushMsgDatabase getINSTANCE()
    {
        return com.yunke.module_db.YunkePushMsgDatabase.access$getINSTANCE$cp();
    }

    public final void init(android.content.Context p2)
    {
        p2.getClass();
        if (this.getINSTANCE() == null) {
            com.yunke.module_db.YunkePushMsgDatabase.Companion.setINSTANCE(this.createInstance(p2));
        }
        return;
    }

    public final void setINSTANCE(com.yunke.module_db.YunkePushMsgDatabase p1)
    {
        com.yunke.module_db.YunkePushMsgDatabase.access$setINSTANCE$cp(p1);
        return;
    }
}
