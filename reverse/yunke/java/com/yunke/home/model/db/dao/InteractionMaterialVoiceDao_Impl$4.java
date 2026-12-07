package com.yunke.home.model.db.dao;
 class InteractionMaterialVoiceDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl this$0;

    public InteractionMaterialVoiceDao_Impl$4(com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM INTERACTION_MATERIAL_VOICE_TABLE WHERE interactionMid=?";
    }
}
