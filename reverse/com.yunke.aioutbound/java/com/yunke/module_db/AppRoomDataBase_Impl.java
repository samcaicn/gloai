package com.yunke.module_db;
public final class AppRoomDataBase_Impl extends com.yunke.module_db.AppRoomDataBase {
    private volatile com.yunke.module_db.dao.CallConfigDao _callConfigDao;
    private volatile com.yunke.module_db.dao.CallRecordDao _callRecordDao;
    private volatile com.yunke.module_db.dao.CallTaskCustomerDao _callTaskCustomerDao;
    private volatile com.yunke.module_db.dao.CustomerDao _customerDao;
    private volatile com.yunke.module_db.dao.NoAICallDao _noAICallDao;
    private volatile com.yunke.module_db.dao.PromptDao _promptDao;
    private volatile com.yunke.module_db.dao.ScriptDao _scriptDao;
    private volatile com.yunke.module_db.dao.ScriptGroupDao _scriptGroupDao;
    private volatile com.yunke.module_db.dao.ScriptListDao _scriptListDao;
    private volatile com.yunke.module_db.dao.ScriptRecordDao _scriptRecordDao;
    private volatile com.yunke.module_db.dao.ScriptTagDao _scriptTagDao;
    private volatile com.yunke.module_db.dao.WxQueueItemDao _wxQueueItemDao;

    public AppRoomDataBase_Impl()
    {
        return;
    }

    public static synthetic java.util.List access$000(com.yunke.module_db.AppRoomDataBase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$100(com.yunke.module_db.AppRoomDataBase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$1000(com.yunke.module_db.AppRoomDataBase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$200(com.yunke.module_db.AppRoomDataBase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$300(com.yunke.module_db.AppRoomDataBase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$400(com.yunke.module_db.AppRoomDataBase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$500(com.yunke.module_db.AppRoomDataBase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic androidx.sqlite.db.SupportSQLiteDatabase access$602(com.yunke.module_db.AppRoomDataBase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.mDatabase = p1;
        return p1;
    }

    public static synthetic void access$700(com.yunke.module_db.AppRoomDataBase_Impl p0, androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p0.internalInitInvalidationTracker(p1);
        return;
    }

    public static synthetic java.util.List access$800(com.yunke.module_db.AppRoomDataBase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public static synthetic java.util.List access$900(com.yunke.module_db.AppRoomDataBase_Impl p0)
    {
        return p0.mCallbacks;
    }

    public com.yunke.module_db.dao.CallConfigDao callConfigDao()
    {
        if (this._callConfigDao == null) {
            if (this._callConfigDao == null) {
                this._callConfigDao = new com.yunke.module_db.dao.CallConfigDao_Impl(this);
            }
            return this._callConfigDao;
        } else {
            return this._callConfigDao;
        }
    }

    public com.yunke.module_db.dao.CallRecordDao callRecordDao()
    {
        if (this._callRecordDao == null) {
            if (this._callRecordDao == null) {
                this._callRecordDao = new com.yunke.module_db.dao.CallRecordDao_Impl(this);
            }
            return this._callRecordDao;
        } else {
            return this._callRecordDao;
        }
    }

    public com.yunke.module_db.dao.CallTaskCustomerDao callTaskCustomerDao()
    {
        if (this._callTaskCustomerDao == null) {
            if (this._callTaskCustomerDao == null) {
                this._callTaskCustomerDao = new com.yunke.module_db.dao.CallTaskCustomerDao_Impl(this);
            }
            return this._callTaskCustomerDao;
        } else {
            return this._callTaskCustomerDao;
        }
    }

    public void clearAllTables()
    {
        super.assertNotMainThread();
        androidx.sqlite.db.SupportSQLiteDatabase v2_1 = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            v2_1.execSQL("DELETE FROM `script`");
            v2_1.execSQL("DELETE FROM `customer`");
            v2_1.execSQL("DELETE FROM `script_tag`");
            v2_1.execSQL("DELETE FROM `script_record`");
            v2_1.execSQL("DELETE FROM `script_group`");
            v2_1.execSQL("DELETE FROM `script_list`");
            v2_1.execSQL("DELETE FROM `call_record`");
            v2_1.execSQL("DELETE FROM `call_task_customer`");
            v2_1.execSQL("DELETE FROM `prompt`");
            v2_1.execSQL("DELETE FROM `wx_queue_item`");
            v2_1.execSQL("DELETE FROM `call_config`");
            v2_1.execSQL("DELETE FROM `no_ai_call`");
            super.setTransactionSuccessful();
            super.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
        } catch (Throwable v3_11) {
            super.endTransaction();
            v2_1.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!v2_1.inTransaction()) {
                v2_1.execSQL("VACUUM");
            }
            throw v3_11;
        }
        if (!v2_1.inTransaction()) {
            v2_1.execSQL("VACUUM");
        }
        return;
    }

    public androidx.room.InvalidationTracker createInvalidationTracker()
    {
        String v5 = "script_tag";
        String v7 = "script_group";
        String v9 = "call_record";
        String v11 = "prompt";
        return new androidx.room.InvalidationTracker(this, new java.util.HashMap(0), new java.util.HashMap(0), new String[] {"script", "no_ai_call"}));
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper createOpenHelper(androidx.room.DatabaseConfiguration p4)
    {
        return p4.sqliteOpenHelperFactory.create(androidx.sqlite.db.SupportSQLiteOpenHelper$Configuration.builder(p4.context).name(p4.name).callback(new androidx.room.RoomOpenHelper(p4, new com.yunke.module_db.AppRoomDataBase_Impl$1(this, 32), "195049b800ad0ad9c1a4ab9ac656dfb1", "34c4634f483458f8aa3a82001970a537")).build());
    }

    public com.yunke.module_db.dao.CustomerDao customerDao()
    {
        if (this._customerDao == null) {
            if (this._customerDao == null) {
                this._customerDao = new com.yunke.module_db.dao.CustomerDao_Impl(this);
            }
            return this._customerDao;
        } else {
            return this._customerDao;
        }
    }

    public java.util.List getAutoMigrations(java.util.Map p1)
    {
        java.util.List v0_1 = new androidx.room.migration.Migration[0];
        return java.util.Arrays.asList(v0_1);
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
        this.put(com.yunke.module_db.dao.ScriptDao, com.yunke.module_db.dao.ScriptDao_Impl.getRequiredConverters());
        this.put(com.yunke.module_db.dao.CustomerDao, com.yunke.module_db.dao.CustomerDao_Impl.getRequiredConverters());
        this.put(com.yunke.module_db.dao.ScriptTagDao, com.yunke.module_db.dao.ScriptTagDao_Impl.getRequiredConverters());
        this.put(com.yunke.module_db.dao.ScriptRecordDao, com.yunke.module_db.dao.ScriptRecordDao_Impl.getRequiredConverters());
        this.put(com.yunke.module_db.dao.ScriptListDao, com.yunke.module_db.dao.ScriptListDao_Impl.getRequiredConverters());
        this.put(com.yunke.module_db.dao.ScriptGroupDao, com.yunke.module_db.dao.ScriptGroupDao_Impl.getRequiredConverters());
        this.put(com.yunke.module_db.dao.CallRecordDao, com.yunke.module_db.dao.CallRecordDao_Impl.getRequiredConverters());
        this.put(com.yunke.module_db.dao.CallTaskCustomerDao, com.yunke.module_db.dao.CallTaskCustomerDao_Impl.getRequiredConverters());
        this.put(com.yunke.module_db.dao.PromptDao, com.yunke.module_db.dao.PromptDao_Impl.getRequiredConverters());
        this.put(com.yunke.module_db.dao.WxQueueItemDao, com.yunke.module_db.dao.WxQueueItemDao_Impl.getRequiredConverters());
        this.put(com.yunke.module_db.dao.CallConfigDao, com.yunke.module_db.dao.CallConfigDao_Impl.getRequiredConverters());
        this.put(com.yunke.module_db.dao.NoAICallDao, com.yunke.module_db.dao.NoAICallDao_Impl.getRequiredConverters());
        return this;
    }

    public com.yunke.module_db.dao.NoAICallDao noAICallDao()
    {
        if (this._noAICallDao == null) {
            if (this._noAICallDao == null) {
                this._noAICallDao = new com.yunke.module_db.dao.NoAICallDao_Impl(this);
            }
            return this._noAICallDao;
        } else {
            return this._noAICallDao;
        }
    }

    public com.yunke.module_db.dao.PromptDao promptDao()
    {
        if (this._promptDao == null) {
            if (this._promptDao == null) {
                this._promptDao = new com.yunke.module_db.dao.PromptDao_Impl(this);
            }
            return this._promptDao;
        } else {
            return this._promptDao;
        }
    }

    public com.yunke.module_db.dao.ScriptDao scriptDao()
    {
        if (this._scriptDao == null) {
            if (this._scriptDao == null) {
                this._scriptDao = new com.yunke.module_db.dao.ScriptDao_Impl(this);
            }
            return this._scriptDao;
        } else {
            return this._scriptDao;
        }
    }

    public com.yunke.module_db.dao.ScriptGroupDao scriptGroupDao()
    {
        if (this._scriptGroupDao == null) {
            if (this._scriptGroupDao == null) {
                this._scriptGroupDao = new com.yunke.module_db.dao.ScriptGroupDao_Impl(this);
            }
            return this._scriptGroupDao;
        } else {
            return this._scriptGroupDao;
        }
    }

    public com.yunke.module_db.dao.ScriptListDao scriptListDao()
    {
        if (this._scriptListDao == null) {
            if (this._scriptListDao == null) {
                this._scriptListDao = new com.yunke.module_db.dao.ScriptListDao_Impl(this);
            }
            return this._scriptListDao;
        } else {
            return this._scriptListDao;
        }
    }

    public com.yunke.module_db.dao.ScriptRecordDao scriptRecordDao()
    {
        if (this._scriptRecordDao == null) {
            if (this._scriptRecordDao == null) {
                this._scriptRecordDao = new com.yunke.module_db.dao.ScriptRecordDao_Impl(this);
            }
            return this._scriptRecordDao;
        } else {
            return this._scriptRecordDao;
        }
    }

    public com.yunke.module_db.dao.ScriptTagDao scriptTagDao()
    {
        if (this._scriptTagDao == null) {
            if (this._scriptTagDao == null) {
                this._scriptTagDao = new com.yunke.module_db.dao.ScriptTagDao_Impl(this);
            }
            return this._scriptTagDao;
        } else {
            return this._scriptTagDao;
        }
    }

    public com.yunke.module_db.dao.WxQueueItemDao wxQueueItemDao()
    {
        if (this._wxQueueItemDao == null) {
            if (this._wxQueueItemDao == null) {
                this._wxQueueItemDao = new com.yunke.module_db.dao.WxQueueItemDao_Impl(this);
            }
            return this._wxQueueItemDao;
        } else {
            return this._wxQueueItemDao;
        }
    }
}
