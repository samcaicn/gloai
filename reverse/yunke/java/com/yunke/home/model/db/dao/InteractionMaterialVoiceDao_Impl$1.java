package com.yunke.home.model.db.dao;
 class InteractionMaterialVoiceDao_Impl$1 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl this$0;

    public InteractionMaterialVoiceDao_Impl$1(com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p5)
    {
        p4.bindLong(1, ((long) p5.getId()));
        p4.bindLong(2, ((long) p5.getGroupId()));
        p4.bindLong(3, p5.getInteractionMid());
        p4.bindLong(4, p5.getDuration());
        p4.bindString(5, p5.getUrl());
        p4.bindLong(6, p5.getSize());
        if (p5.getFileName() != null) {
            p4.bindString(7, p5.getFileName());
        } else {
            p4.bindNull(7);
        }
        int v3_3 = com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl.a(this.this$0).dateToTimestamp(p5.getCreateTime());
        if (v3_3 != 0) {
            p4.bindLong(8, v3_3.longValue());
        } else {
            p4.bindNull(8);
        }
        p4.bindLong(9, ((long) p5.getType()));
        p4.bindLong(10, ((long) p5.getId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE OR ABORT `interaction_material_voice_table` SET `id` = ?,`groupId` = ?,`interactionMid` = ?,`duration` = ?,`url` = ?,`size` = ?,`fileName` = ?,`createTime` = ?,`type` = ? WHERE `id` = ?";
    }
}
