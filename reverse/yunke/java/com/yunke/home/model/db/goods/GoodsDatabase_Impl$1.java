package com.yunke.home.model.db.goods;
 class GoodsDatabase_Impl$1 extends androidx.room.RoomOpenHelper$Delegate {
    final synthetic com.yunke.home.model.db.goods.GoodsDatabase_Impl this$0;

    public GoodsDatabase_Impl$1(com.yunke.home.model.db.goods.GoodsDatabase_Impl p1, int p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `goods_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `price` INTEGER NOT NULL, `originPrice` INTEGER NOT NULL, `mainPicPaths` TEXT NOT NULL, `detailPicPaths` TEXT NOT NULL, `goodsUrl` TEXT NOT NULL, `firstCategory` TEXT, `secondCategory` TEXT, `saleTips` TEXT, `discounts` TEXT, `salesGuarantee` TEXT, `createTime` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        p1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'cc23e006d6216a5a7b004a063862e624\')");
        return;
    }

    public void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("DROP TABLE IF EXISTS `goods_table`");
        java.util.Iterator v1_2 = com.yunke.home.model.db.goods.GoodsDatabase_Impl.access$000(this.this$0);
        if (v1_2 != null) {
            java.util.Iterator v1_3 = v1_2.iterator();
            while (v1_3.hasNext()) {
                ((androidx.room.RoomDatabase$Callback) v1_3.next()).onDestructiveMigration(p2);
            }
        }
        return;
    }

    public void onCreate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        java.util.Iterator v1_2 = com.yunke.home.model.db.goods.GoodsDatabase_Impl.access$100(this.this$0);
        if (v1_2 != null) {
            java.util.Iterator v1_3 = v1_2.iterator();
            while (v1_3.hasNext()) {
                ((androidx.room.RoomDatabase$Callback) v1_3.next()).onCreate(p2);
            }
        }
        return;
    }

    public void onOpen(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        com.yunke.home.model.db.goods.GoodsDatabase_Impl.access$202(this.this$0, p2);
        com.yunke.home.model.db.goods.GoodsDatabase_Impl.access$300(this.this$0, p2);
        java.util.Iterator v1_2 = com.yunke.home.model.db.goods.GoodsDatabase_Impl.access$400(this.this$0);
        if (v1_2 != null) {
            java.util.Iterator v1_3 = v1_2.iterator();
            while (v1_3.hasNext()) {
                ((androidx.room.RoomDatabase$Callback) v1_3.next()).onOpen(p2);
            }
        }
        return;
    }

    public void onPostMigrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        return;
    }

    public void onPreMigrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        androidx.room.util.DBUtil.dropFtsSyncTriggers(p1);
        return;
    }

    public androidx.room.RoomOpenHelper$ValidationResult onValidateSchema(androidx.sqlite.db.SupportSQLiteDatabase p17)
    {
        androidx.room.RoomOpenHelper$ValidationResult v0_6 = new java.util.HashMap(13);
        v0_6.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
        v0_6.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
        v0_6.put("price", new androidx.room.util.TableInfo$Column("price", "INTEGER", 1, 0, 0, 1));
        v0_6.put("originPrice", new androidx.room.util.TableInfo$Column("originPrice", "INTEGER", 1, 0, 0, 1));
        v0_6.put("mainPicPaths", new androidx.room.util.TableInfo$Column("mainPicPaths", "TEXT", 1, 0, 0, 1));
        v0_6.put("detailPicPaths", new androidx.room.util.TableInfo$Column("detailPicPaths", "TEXT", 1, 0, 0, 1));
        v0_6.put("goodsUrl", new androidx.room.util.TableInfo$Column("goodsUrl", "TEXT", 1, 0, 0, 1));
        v0_6.put("firstCategory", new androidx.room.util.TableInfo$Column("firstCategory", "TEXT", 0, 0, 0, 1));
        v0_6.put("secondCategory", new androidx.room.util.TableInfo$Column("secondCategory", "TEXT", 0, 0, 0, 1));
        v0_6.put("saleTips", new androidx.room.util.TableInfo$Column("saleTips", "TEXT", 0, 0, 0, 1));
        v0_6.put("discounts", new androidx.room.util.TableInfo$Column("discounts", "TEXT", 0, 0, 0, 1));
        v0_6.put("salesGuarantee", new androidx.room.util.TableInfo$Column("salesGuarantee", "TEXT", 0, 0, 0, 1));
        v0_6.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
        int v2_1 = 0;
        String v4_3 = new androidx.room.util.TableInfo("goods_table", v0_6, new java.util.HashSet(v2_1), new java.util.HashSet(v2_1));
        androidx.room.RoomOpenHelper$ValidationResult v0_2 = androidx.room.util.TableInfo.read(p17, "goods_table");
        if (v4_3.equals(v0_2)) {
            return new androidx.room.RoomOpenHelper$ValidationResult(1, 0);
        } else {
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append("goods_table(com.yunke.home.model.db.goods.GoodsEntity).\n Expected:\n");
            v3_4.append(v4_3);
            v3_4.append("\n Found:\n");
            v3_4.append(v0_2);
            return new androidx.room.RoomOpenHelper$ValidationResult(0, v3_4.toString());
        }
    }
}
