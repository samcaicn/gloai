package com.yunke.repository.db.dao;
 class NewPhraseryDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.NewPhraseryDao_Impl this$0;

    NewPhraseryDao_Impl$1(com.yunke.repository.db.dao.NewPhraseryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.NewPhraseryMaterialModel p6)
    {
        if (p6.getId() != null) {
            p5.bindString(1, p6.getId());
        } else {
            p5.bindNull(1);
        }
        if (p6.getUserId() != null) {
            p5.bindString(2, p6.getUserId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getTitle() != null) {
            p5.bindString(3, p6.getTitle());
        } else {
            p5.bindNull(3);
        }
        if (p6.getGroupId() != null) {
            p5.bindLong(4, ((long) p6.getGroupId().intValue()));
        } else {
            p5.bindNull(4);
        }
        if (p6.getGroupName() != null) {
            p5.bindString(5, p6.getGroupName());
        } else {
            p5.bindNull(5);
        }
        if (p6.getPhraseryType() != null) {
            p5.bindLong(6, ((long) p6.getPhraseryType().intValue()));
        } else {
            p5.bindNull(6);
        }
        if (p6.getSupportMoments() != null) {
            p5.bindLong(7, ((long) p6.getSupportMoments().intValue()));
        } else {
            p5.bindNull(7);
        }
        p5.bindLong(8, ((long) p6.getMaterialTimeEnabled()));
        if (p6.getMaterialStartTime() != null) {
            p5.bindString(9, p6.getMaterialStartTime());
        } else {
            p5.bindNull(9);
        }
        if (p6.getMaterialEndTime() != null) {
            p5.bindString(10, p6.getMaterialEndTime());
        } else {
            p5.bindNull(10);
        }
        if (p6.getPayload() != null) {
            p5.bindString(11, p6.getPayload());
        } else {
            p5.bindNull(11);
        }
        if (p6.getUpdateTime() != null) {
            p5.bindString(12, p6.getUpdateTime());
            return;
        } else {
            p5.bindNull(12);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.NewPhraseryMaterialModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `new_phrasery_material_table` (`id`,`userId`,`title`,`groupId`,`groupName`,`phraseryType`,`supportMoments`,`materialTimeEnabled`,`materialStartTime`,`materialEndTime`,`payload`,`updateTime`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
