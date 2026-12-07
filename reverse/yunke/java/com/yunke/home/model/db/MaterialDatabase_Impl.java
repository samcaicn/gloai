package com.yunke.home.model.db;
public final class MaterialDatabase_Impl extends com.yunke.home.model.db.MaterialDatabase {
    private volatile com.yunke.home.model.db.dao.BGMusicMaterialDao _bGMusicMaterialDao;
    private volatile com.yunke.home.model.db.dao.BGMusicMaterialGroupDao _bGMusicMaterialGroupDao;
    private volatile com.yunke.home.model.db.dao.CommentMaterialDao _commentMaterialDao;
    private volatile com.yunke.home.model.db.dao.InteractionMaterialDao _interactionMaterialDao;
    private volatile com.yunke.home.model.db.dao.InteractionMaterialGroupDao _interactionMaterialGroupDao;
    private volatile com.yunke.home.model.db.dao.InteractionMaterialOldDao _interactionMaterialOldDao;
    private volatile com.yunke.home.model.db.dao.InteractionMaterialVoiceDao _interactionMaterialVoiceDao;
    private volatile com.yunke.home.model.db.dao.KeywordDao _keywordDao;
    private volatile com.yunke.home.model.db.dao.PasterLayerConfigDao _pasterLayerConfigDao;
    private volatile com.yunke.home.model.db.dao.PasterLayerGroupDao _pasterLayerGroupDao;
    private volatile com.yunke.home.model.db.dao.PasterMaterialDao _pasterMaterialDao;
    private volatile com.yunke.home.model.db.dao.PasterMaterialGroupDao _pasterMaterialGroupDao;
    private volatile com.yunke.home.model.db.dao.VideoMaterialDao _videoMaterialDao;
    private volatile com.yunke.home.model.db.dao.VideoMaterialGroupDao _videoMaterialGroupDao;
    private volatile com.yunke.home.model.db.dao.VoiceMaterialDao _voiceMaterialDao;
    private volatile com.yunke.home.model.db.dao.VoiceMaterialGroupDao _voiceMaterialGroupDao;

    public MaterialDatabase_Impl()
    {
        return;
    }

    public static synthetic java.util.List access$000(com.yunke.home.model.db.MaterialDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$100(com.yunke.home.model.db.MaterialDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic androidx.sqlite.db.SupportSQLiteDatabase access$202(com.yunke.home.model.db.MaterialDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.mDatabase = p1;
        return p1;
    }

    public static synthetic void access$300(com.yunke.home.model.db.MaterialDatabase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.internalInitInvalidationTracker(p1);
        return;
    }

    public static synthetic java.util.List access$400(com.yunke.home.model.db.MaterialDatabase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public com.yunke.home.model.db.dao.BGMusicMaterialDao bgMusicMaterialDao()
    {
        if (this._bGMusicMaterialDao == null) {
            if (this._bGMusicMaterialDao == null) {
                this._bGMusicMaterialDao = new com.yunke.home.model.db.dao.BGMusicMaterialDao_Impl(this);
            }
            return this._bGMusicMaterialDao;
        } else {
            return this._bGMusicMaterialDao;
        }
    }

    public com.yunke.home.model.db.dao.BGMusicMaterialGroupDao bgMusicMaterialGroupDao()
    {
        if (this._bGMusicMaterialGroupDao == null) {
            if (this._bGMusicMaterialGroupDao == null) {
                this._bGMusicMaterialGroupDao = new com.yunke.home.model.db.dao.BGMusicMaterialGroupDao_Impl(this);
            }
            return this._bGMusicMaterialGroupDao;
        } else {
            return this._bGMusicMaterialGroupDao;
        }
    }

    public void clearAllTables()
    {
        super.assertNotMainThread();
        androidx.sqlite.db.SupportSQLiteDatabase v2_1 = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            v2_1.execSQL("PRAGMA defer_foreign_keys = TRUE");
            v2_1.execSQL("DELETE FROM `video_material_group_table`");
            v2_1.execSQL("DELETE FROM `video_material_table`");
            v2_1.execSQL("DELETE FROM `voice_material_table`");
            v2_1.execSQL("DELETE FROM `voice_material_group_table`");
            v2_1.execSQL("DELETE FROM `interaction_material_table`");
            v2_1.execSQL("DELETE FROM `interaction_table`");
            v2_1.execSQL("DELETE FROM `comment_material_table`");
            v2_1.execSQL("DELETE FROM `paster_material_group_table`");
            v2_1.execSQL("DELETE FROM `paster_material_table`");
            v2_1.execSQL("DELETE FROM `paster_layer_group_table`");
            v2_1.execSQL("DELETE FROM `paster_layer_config_table`");
            v2_1.execSQL("DELETE FROM `interaction_material_group_table`");
            v2_1.execSQL("DELETE FROM `keyword_table`");
            v2_1.execSQL("DELETE FROM `bgmusic_material_group_table`");
            v2_1.execSQL("DELETE FROM `bgmusic_material_table`");
            v2_1.execSQL("DELETE FROM `interaction_material_voice_table`");
            super.setTransactionSuccessful();
            super.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
        } catch (Throwable v3_16) {
            super.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!v2_1.inTransaction()) {
                v2_1.execSQL("VACUUM");
            }
            throw v3_16;
        }
        if (!v2_1.inTransaction()) {
            v2_1.execSQL("VACUUM");
        }
        return;
    }

    public com.yunke.home.model.db.dao.CommentMaterialDao commentMaterialDao()
    {
        if (this._commentMaterialDao == null) {
            if (this._commentMaterialDao == null) {
                this._commentMaterialDao = new com.yunke.home.model.db.dao.CommentMaterialDao_Impl(this);
            }
            return this._commentMaterialDao;
        } else {
            return this._commentMaterialDao;
        }
    }

    public androidx.room.InvalidationTracker createInvalidationTracker()
    {
        String v5 = "voice_material_table";
        String v7 = "interaction_material_table";
        String v9 = "comment_material_table";
        String v11 = "paster_material_table";
        String v13 = "paster_layer_config_table";
        String v15 = "keyword_table";
        return new androidx.room.InvalidationTracker(this, new java.util.HashMap(0), new java.util.HashMap(0), new String[] {"video_material_group_table", "interaction_material_voice_table"}));
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper createOpenHelper(androidx.room.DatabaseConfiguration p4)
    {
        return p4.sqliteOpenHelperFactory.create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.builder(p4.context).name(p4.name).callback(new androidx.room.RoomOpenHelper(p4, new com.yunke.home.model.db.MaterialDatabase_Impl$1(this, 8), "4f6d62b4f211cbe118e8441020c2b2fd", "ec4695a9cddf6e6c387f43463404e3bf")).build());
    }

    public java.util.List getAutoMigrations(java.util.Map p1)
    {
        this = new java.util.ArrayList;
        this();
        this.add(new com.yunke.home.model.db.MaterialDatabase_AutoMigration_1_2_Impl());
        this.add(new com.yunke.home.model.db.MaterialDatabase_AutoMigration_2_3_Impl());
        this.add(new com.yunke.home.model.db.MaterialDatabase_AutoMigration_3_4_Impl());
        this.add(new com.yunke.home.model.db.MaterialDatabase_AutoMigration_4_5_Impl());
        this.add(new com.yunke.home.model.db.MaterialDatabase_AutoMigration_5_6_Impl());
        this.add(new com.yunke.home.model.db.MaterialDatabase_AutoMigration_6_7_Impl());
        this.add(new com.yunke.home.model.db.MaterialDatabase_AutoMigration_7_8_Impl());
        return this;
    }

    public java.util.Set getRequiredAutoMigrationSpecs()
    {
        this = new java.util.HashSet;
        this();
        return this;
    }

    public java.util.Map getRequiredTypeConverters()
    {
        this = new java.util.HashMap;
        this();
        this.put(com.yunke.home.model.db.dao.VideoMaterialGroupDao, com.yunke.home.model.db.dao.VideoMaterialGroupDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.VideoMaterialDao, com.yunke.home.model.db.dao.VideoMaterialDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.VoiceMaterialDao, com.yunke.home.model.db.dao.VoiceMaterialDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.VoiceMaterialGroupDao, com.yunke.home.model.db.dao.VoiceMaterialGroupDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.BGMusicMaterialDao, com.yunke.home.model.db.dao.BGMusicMaterialDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.BGMusicMaterialGroupDao, com.yunke.home.model.db.dao.BGMusicMaterialGroupDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.PasterMaterialGroupDao, com.yunke.home.model.db.dao.PasterMaterialGroupDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.PasterLayerGroupDao, com.yunke.home.model.db.dao.PasterLayerGroupDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.PasterMaterialDao, com.yunke.home.model.db.dao.PasterMaterialDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.PasterLayerConfigDao, com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.InteractionMaterialDao, com.yunke.home.model.db.dao.InteractionMaterialDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.CommentMaterialDao, com.yunke.home.model.db.dao.CommentMaterialDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.InteractionMaterialGroupDao, com.yunke.home.model.db.dao.InteractionMaterialGroupDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.KeywordDao, com.yunke.home.model.db.dao.KeywordDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.InteractionMaterialVoiceDao, com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl.getRequiredConverters());
        this.put(com.yunke.home.model.db.dao.InteractionMaterialOldDao, com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl.getRequiredConverters());
        return this;
    }

    public com.yunke.home.model.db.dao.InteractionMaterialDao interactionMaterialDao()
    {
        if (this._interactionMaterialDao == null) {
            if (this._interactionMaterialDao == null) {
                this._interactionMaterialDao = new com.yunke.home.model.db.dao.InteractionMaterialDao_Impl(this);
            }
            return this._interactionMaterialDao;
        } else {
            return this._interactionMaterialDao;
        }
    }

    public com.yunke.home.model.db.dao.InteractionMaterialGroupDao interactionMaterialGroupDao()
    {
        if (this._interactionMaterialGroupDao == null) {
            if (this._interactionMaterialGroupDao == null) {
                this._interactionMaterialGroupDao = new com.yunke.home.model.db.dao.InteractionMaterialGroupDao_Impl(this);
            }
            return this._interactionMaterialGroupDao;
        } else {
            return this._interactionMaterialGroupDao;
        }
    }

    public com.yunke.home.model.db.dao.InteractionMaterialOldDao interactionMaterialOldDao()
    {
        if (this._interactionMaterialOldDao == null) {
            if (this._interactionMaterialOldDao == null) {
                this._interactionMaterialOldDao = new com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl(this);
            }
            return this._interactionMaterialOldDao;
        } else {
            return this._interactionMaterialOldDao;
        }
    }

    public com.yunke.home.model.db.dao.InteractionMaterialVoiceDao interactionMaterialVoiceDao()
    {
        if (this._interactionMaterialVoiceDao == null) {
            if (this._interactionMaterialVoiceDao == null) {
                this._interactionMaterialVoiceDao = new com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl(this);
            }
            return this._interactionMaterialVoiceDao;
        } else {
            return this._interactionMaterialVoiceDao;
        }
    }

    public com.yunke.home.model.db.dao.KeywordDao keywordDao()
    {
        if (this._keywordDao == null) {
            if (this._keywordDao == null) {
                this._keywordDao = new com.yunke.home.model.db.dao.KeywordDao_Impl(this);
            }
            return this._keywordDao;
        } else {
            return this._keywordDao;
        }
    }

    public com.yunke.home.model.db.dao.PasterLayerConfigDao pasterLayerConfigDao()
    {
        if (this._pasterLayerConfigDao == null) {
            if (this._pasterLayerConfigDao == null) {
                this._pasterLayerConfigDao = new com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl(this);
            }
            return this._pasterLayerConfigDao;
        } else {
            return this._pasterLayerConfigDao;
        }
    }

    public com.yunke.home.model.db.dao.PasterLayerGroupDao pasterLayerGroupDao()
    {
        if (this._pasterLayerGroupDao == null) {
            if (this._pasterLayerGroupDao == null) {
                this._pasterLayerGroupDao = new com.yunke.home.model.db.dao.PasterLayerGroupDao_Impl(this);
            }
            return this._pasterLayerGroupDao;
        } else {
            return this._pasterLayerGroupDao;
        }
    }

    public com.yunke.home.model.db.dao.PasterMaterialDao pasterMaterialDao()
    {
        if (this._pasterMaterialDao == null) {
            if (this._pasterMaterialDao == null) {
                this._pasterMaterialDao = new com.yunke.home.model.db.dao.PasterMaterialDao_Impl(this);
            }
            return this._pasterMaterialDao;
        } else {
            return this._pasterMaterialDao;
        }
    }

    public com.yunke.home.model.db.dao.PasterMaterialGroupDao pasterMaterialGroupDao()
    {
        if (this._pasterMaterialGroupDao == null) {
            if (this._pasterMaterialGroupDao == null) {
                this._pasterMaterialGroupDao = new com.yunke.home.model.db.dao.PasterMaterialGroupDao_Impl(this);
            }
            return this._pasterMaterialGroupDao;
        } else {
            return this._pasterMaterialGroupDao;
        }
    }

    public com.yunke.home.model.db.dao.VideoMaterialDao videoMaterialDao()
    {
        if (this._videoMaterialDao == null) {
            if (this._videoMaterialDao == null) {
                this._videoMaterialDao = new com.yunke.home.model.db.dao.VideoMaterialDao_Impl(this);
            }
            return this._videoMaterialDao;
        } else {
            return this._videoMaterialDao;
        }
    }

    public com.yunke.home.model.db.dao.VideoMaterialGroupDao videoMaterialGroupDao()
    {
        if (this._videoMaterialGroupDao == null) {
            if (this._videoMaterialGroupDao == null) {
                this._videoMaterialGroupDao = new com.yunke.home.model.db.dao.VideoMaterialGroupDao_Impl(this);
            }
            return this._videoMaterialGroupDao;
        } else {
            return this._videoMaterialGroupDao;
        }
    }

    public com.yunke.home.model.db.dao.VoiceMaterialDao voiceMaterialDao()
    {
        if (this._voiceMaterialDao == null) {
            if (this._voiceMaterialDao == null) {
                this._voiceMaterialDao = new com.yunke.home.model.db.dao.VoiceMaterialDao_Impl(this);
            }
            return this._voiceMaterialDao;
        } else {
            return this._voiceMaterialDao;
        }
    }

    public com.yunke.home.model.db.dao.VoiceMaterialGroupDao voiceMaterialGroupDao()
    {
        if (this._voiceMaterialGroupDao == null) {
            if (this._voiceMaterialGroupDao == null) {
                this._voiceMaterialGroupDao = new com.yunke.home.model.db.dao.VoiceMaterialGroupDao_Impl(this);
            }
            return this._voiceMaterialGroupDao;
        } else {
            return this._voiceMaterialGroupDao;
        }
    }
}
