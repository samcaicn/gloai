package com.yunke.api.home.model;
 class LiveScriptDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.api.home.model.LiveScriptDao_Impl this$0;

    public LiveScriptDao_Impl$4(com.yunke.api.home.model.LiveScriptDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE live_script_table SET name = ?, speakerId = ?, speakerName = ?, speakerVersion = ?, speakerResourceId = ?, updateTime = ? WHERE id = ?";
    }
}
