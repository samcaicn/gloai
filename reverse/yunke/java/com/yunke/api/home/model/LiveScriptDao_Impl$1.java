package com.yunke.api.home.model;
 class LiveScriptDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.api.home.model.LiveScriptDao_Impl this$0;

    public LiveScriptDao_Impl$1(com.yunke.api.home.model.LiveScriptDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.api.home.model.LiveScriptEntity p4)
    {
        p3.bindLong(1, p4.getId());
        p3.bindString(2, p4.getName());
        p3.bindString(3, p4.getSpeakerId());
        p3.bindString(4, p4.getSpeakerName());
        p3.bindString(5, p4.getSpeakerVersion());
        p3.bindString(6, p4.getSpeakerResourceId());
        p3.bindLong(7, p4.getCreateTime());
        p3.bindLong(8, p4.getUpdateTime());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.api.home.model.LiveScriptEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `live_script_table` (`id`,`name`,`speakerId`,`speakerName`,`speakerVersion`,`speakerResourceId`,`createTime`,`updateTime`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
    }
}
