package com.yunke.home.model.db.dao;
 class PasterMaterialGroupDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.home.model.db.dao.PasterMaterialGroupDao_Impl this$0;

    public PasterMaterialGroupDao_Impl$2(com.yunke.home.model.db.dao.PasterMaterialGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.home.model.db.table.PasterMaterialGroupEntity p4)
    {
        p3.bindLong(1, p4.getId());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM `paster_material_group_table` WHERE `id` = ?";
    }
}
