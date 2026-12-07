package com.yunke.api.home.model;
public abstract class ScriptDatabase extends androidx.room.RoomDatabase {
    public static final com.yunke.api.home.model.ScriptDatabase$Companion Companion = None;
    private static final String DB_NAME = "yk_scripts.db";
    private static volatile com.yunke.api.home.model.ScriptDatabase instance;

    static ScriptDatabase()
    {
        com.yunke.api.home.model.ScriptDatabase.Companion = new com.yunke.api.home.model.ScriptDatabase$Companion(0);
        return;
    }

    public ScriptDatabase()
    {
        return;
    }

    public static final synthetic com.yunke.api.home.model.ScriptDatabase access$getInstance$cp()
    {
        return com.yunke.api.home.model.ScriptDatabase.instance;
    }

    public static final synthetic void access$setInstance$cp(com.yunke.api.home.model.ScriptDatabase p0)
    {
        com.yunke.api.home.model.ScriptDatabase.instance = p0;
        return;
    }

    public static final com.yunke.api.home.model.ScriptDatabase getInstance()
    {
        return com.yunke.api.home.model.ScriptDatabase.Companion.getInstance();
    }

    public abstract com.yunke.api.home.model.LiveScriptDao liveScriptDao();

    public abstract com.yunke.api.home.model.RemoteScriptDao remoteScriptDao();

    public abstract com.yunke.api.home.model.RoomScriptGoodsDao roomScriptGoodsDao();

    public abstract com.yunke.api.home.model.ScriptDao scriptDao();
}
