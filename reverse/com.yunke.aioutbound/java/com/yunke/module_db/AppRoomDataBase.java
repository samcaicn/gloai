package com.yunke.module_db;
public abstract class AppRoomDataBase extends androidx.room.RoomDatabase {
    private static final androidx.room.migration.Migration[] ALL_MIGRATIONS = None;
    public static final com.yunke.module_db.AppRoomDataBase$Companion Companion = None;
    private static final String DATA_BASE_NAME = "aiOutbound.db";
    private static volatile com.yunke.module_db.AppRoomDataBase INSTANCE;
    private static final androidx.room.migration.Migration MIGRATION_10_11;
    private static final androidx.room.migration.Migration MIGRATION_11_12;
    private static final androidx.room.migration.Migration MIGRATION_12_13;
    private static final androidx.room.migration.Migration MIGRATION_13_14;
    private static final androidx.room.migration.Migration MIGRATION_14_15;
    private static final androidx.room.migration.Migration MIGRATION_15_16;
    private static final androidx.room.migration.Migration MIGRATION_16_17;
    private static final androidx.room.migration.Migration MIGRATION_17_18;
    private static final androidx.room.migration.Migration MIGRATION_18_19;
    private static final androidx.room.migration.Migration MIGRATION_19_20;
    private static final androidx.room.migration.Migration MIGRATION_20_21;
    private static final androidx.room.migration.Migration MIGRATION_21_22;
    private static final androidx.room.migration.Migration MIGRATION_22_23;
    private static final androidx.room.migration.Migration MIGRATION_23_24;
    private static final androidx.room.migration.Migration MIGRATION_24_25;
    private static final androidx.room.migration.Migration MIGRATION_25_26;
    private static final androidx.room.migration.Migration MIGRATION_26_27;
    private static final androidx.room.migration.Migration MIGRATION_27_28;
    private static final androidx.room.migration.Migration MIGRATION_28_29;
    private static final androidx.room.migration.Migration MIGRATION_29_30;
    private static final androidx.room.migration.Migration MIGRATION_2_3;
    private static final androidx.room.migration.Migration MIGRATION_30_31;
    private static final androidx.room.migration.Migration MIGRATION_31_32;
    private static final androidx.room.migration.Migration MIGRATION_3_4;
    private static final androidx.room.migration.Migration MIGRATION_4_5;
    private static final androidx.room.migration.Migration MIGRATION_5_6;
    private static final androidx.room.migration.Migration MIGRATION_6_7;
    private static final androidx.room.migration.Migration MIGRATION_7_8;
    private static final androidx.room.migration.Migration MIGRATION_8_9;
    private static final androidx.room.migration.Migration MIGRATION_9_10;

    static AppRoomDataBase()
    {
        com.yunke.module_db.AppRoomDataBase.Companion = new com.yunke.module_db.AppRoomDataBase$Companion(0);
        androidx.room.migration.Migration[] v0_3 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_2_3$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_2_3 = v0_3;
        int v1_30 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_3_4$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_3_4 = v1_30;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_4_5$1 v2_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_4_5$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_4_5 = v2_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_5_6$1 v3_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_5_6$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_5_6 = v3_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_6_7$1 v4_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_6_7$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_6_7 = v4_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_7_8$1 v5_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_7_8$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_7_8 = v5_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_8_9$1 v6_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_8_9$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_8_9 = v6_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_9_10$1 v7_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_9_10$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_9_10 = v7_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_10_11$1 v8_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_10_11$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_10_11 = v8_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_11_12$1 v9_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_11_12$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_11_12 = v9_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_12_13$1 v10_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_12_13$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_12_13 = v10_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_13_14$1 v11_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_13_14$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_13_14 = v11_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_14_15$1 v12_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_14_15$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_14_15 = v12_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_15_16$1 v13_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_15_16$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_15_16 = v13_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_16_17$1 v14_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_16_17$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_16_17 = v14_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_17_18$1 v15_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_17_18$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_17_18 = v15_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_18_19$1 v16_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_18_19$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_18_19 = v16_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_19_20$1 v17_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_19_20$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_19_20 = v17_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_20_21$1 v18_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_20_21$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_20_21 = v18_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_21_22$1 v19_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_21_22$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_21_22 = v19_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_22_23$1 v20_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_22_23$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_22_23 = v20_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_23_24$1 v21_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_23_24$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_23_24 = v21_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_24_25$1 v22_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_24_25$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_24_25 = v22_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_25_26$1 v23_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_25_26$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_25_26 = v23_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_26_27$1 v24_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_26_27$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_26_27 = v24_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_27_28$1 v25_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_27_28$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_27_28 = v25_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_28_29$1 v26_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_28_29$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_28_29 = v26_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_29_30$1 v27_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_29_30$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_29_30 = v27_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_30_31$1 v28_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_30_31$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_30_31 = v28_1;
        com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_31_32$1 v29_1 = new com.yunke.module_db.AppRoomDataBase$Companion$MIGRATION_31_32$1();
        com.yunke.module_db.AppRoomDataBase.MIGRATION_31_32 = v29_1;
        androidx.room.migration.Migration[] v0_5 = new androidx.room.migration.Migration[30];
        v0_5[0] = v0_3;
        v0_5[1] = v1_30;
        v0_5[2] = v2_1;
        v0_5[3] = v3_1;
        v0_5[4] = v4_1;
        v0_5[5] = v5_1;
        v0_5[6] = v6_1;
        v0_5[7] = v7_1;
        v0_5[8] = v8_1;
        v0_5[9] = v9_1;
        v0_5[10] = v10_1;
        v0_5[11] = v11_1;
        v0_5[12] = v12_1;
        v0_5[13] = v13_1;
        v0_5[14] = v14_1;
        v0_5[15] = v15_1;
        v0_5[16] = v16_1;
        v0_5[17] = v17_1;
        v0_5[18] = v18_1;
        v0_5[19] = v19_1;
        v0_5[20] = v20_1;
        v0_5[21] = v21_1;
        v0_5[22] = v22_1;
        v0_5[23] = v23_1;
        v0_5[24] = v24_1;
        v0_5[25] = v25_1;
        v0_5[26] = v26_1;
        v0_5[27] = v27_1;
        v0_5[28] = v28_1;
        v0_5[29] = v29_1;
        com.yunke.module_db.AppRoomDataBase.ALL_MIGRATIONS = v0_5;
        return;
    }

    public AppRoomDataBase()
    {
        return;
    }

    public static final synthetic androidx.room.migration.Migration[] access$getALL_MIGRATIONS$cp()
    {
        return com.yunke.module_db.AppRoomDataBase.ALL_MIGRATIONS;
    }

    public static final synthetic com.yunke.module_db.AppRoomDataBase access$getINSTANCE$cp()
    {
        return com.yunke.module_db.AppRoomDataBase.INSTANCE;
    }

    public static final synthetic void access$setINSTANCE$cp(com.yunke.module_db.AppRoomDataBase p0)
    {
        com.yunke.module_db.AppRoomDataBase.INSTANCE = p0;
        return;
    }

    public abstract com.yunke.module_db.dao.CallConfigDao callConfigDao();

    public abstract com.yunke.module_db.dao.CallRecordDao callRecordDao();

    public abstract com.yunke.module_db.dao.CallTaskCustomerDao callTaskCustomerDao();

    public abstract com.yunke.module_db.dao.CustomerDao customerDao();

    public abstract com.yunke.module_db.dao.NoAICallDao noAICallDao();

    public abstract com.yunke.module_db.dao.PromptDao promptDao();

    public abstract com.yunke.module_db.dao.ScriptDao scriptDao();

    public abstract com.yunke.module_db.dao.ScriptGroupDao scriptGroupDao();

    public abstract com.yunke.module_db.dao.ScriptListDao scriptListDao();

    public abstract com.yunke.module_db.dao.ScriptRecordDao scriptRecordDao();

    public abstract com.yunke.module_db.dao.ScriptTagDao scriptTagDao();

    public abstract com.yunke.module_db.dao.WxQueueItemDao wxQueueItemDao();
}
