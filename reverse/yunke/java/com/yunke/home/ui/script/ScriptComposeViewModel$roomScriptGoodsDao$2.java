package com.yunke.home.ui.script;
final class ScriptComposeViewModel$roomScriptGoodsDao$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.ui.script.ScriptComposeViewModel$roomScriptGoodsDao$2 INSTANCE;

    static ScriptComposeViewModel$roomScriptGoodsDao$2()
    {
        com.yunke.home.ui.script.ScriptComposeViewModel$roomScriptGoodsDao$2.INSTANCE = new com.yunke.home.ui.script.ScriptComposeViewModel$roomScriptGoodsDao$2();
        return;
    }

    public ScriptComposeViewModel$roomScriptGoodsDao$2()
    {
        super(0);
        return;
    }

    public final com.yunke.api.home.model.RoomScriptGoodsDao invoke()
    {
        return com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().roomScriptGoodsDao();
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
