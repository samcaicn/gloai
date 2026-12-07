package com.yunke.home.model.db;
public abstract class MaterialDatabase extends androidx.room.RoomDatabase {
    public static final com.yunke.home.model.db.MaterialDatabase$Companion Companion;
    private static final kotlin.c instance$delegate;

    static MaterialDatabase()
    {
        com.yunke.home.model.db.MaterialDatabase.Companion = new com.yunke.home.model.db.MaterialDatabase$Companion(0);
        com.yunke.home.model.db.MaterialDatabase.instance$delegate = kotlin.d.b(kotlin.LazyThreadSafetyMode.SYNCHRONIZED, com.yunke.home.model.db.MaterialDatabase$Companion$instance$2.INSTANCE);
        return;
    }

    public MaterialDatabase()
    {
        return;
    }

    public static final synthetic kotlin.c access$getInstance$delegate$cp()
    {
        return com.yunke.home.model.db.MaterialDatabase.instance$delegate;
    }

    public static final com.yunke.home.model.db.MaterialDatabase getInstance()
    {
        return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance();
    }

    public abstract com.yunke.home.model.db.dao.BGMusicMaterialDao bgMusicMaterialDao();

    public abstract com.yunke.home.model.db.dao.BGMusicMaterialGroupDao bgMusicMaterialGroupDao();

    public abstract com.yunke.home.model.db.dao.CommentMaterialDao commentMaterialDao();

    public abstract com.yunke.home.model.db.dao.InteractionMaterialDao interactionMaterialDao();

    public abstract com.yunke.home.model.db.dao.InteractionMaterialGroupDao interactionMaterialGroupDao();

    public abstract com.yunke.home.model.db.dao.InteractionMaterialOldDao interactionMaterialOldDao();

    public abstract com.yunke.home.model.db.dao.InteractionMaterialVoiceDao interactionMaterialVoiceDao();

    public abstract com.yunke.home.model.db.dao.KeywordDao keywordDao();

    public abstract com.yunke.home.model.db.dao.PasterLayerConfigDao pasterLayerConfigDao();

    public abstract com.yunke.home.model.db.dao.PasterLayerGroupDao pasterLayerGroupDao();

    public abstract com.yunke.home.model.db.dao.PasterMaterialDao pasterMaterialDao();

    public abstract com.yunke.home.model.db.dao.PasterMaterialGroupDao pasterMaterialGroupDao();

    public abstract com.yunke.home.model.db.dao.VideoMaterialDao videoMaterialDao();

    public abstract com.yunke.home.model.db.dao.VideoMaterialGroupDao videoMaterialGroupDao();

    public abstract com.yunke.home.model.db.dao.VoiceMaterialDao voiceMaterialDao();

    public abstract com.yunke.home.model.db.dao.VoiceMaterialGroupDao voiceMaterialGroupDao();
}
