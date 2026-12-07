package com.yunke.home.ui.script;
final class ScriptComposeViewModel$scriptDao$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.ui.script.ScriptComposeViewModel$scriptDao$2 INSTANCE;

    static ScriptComposeViewModel$scriptDao$2()
    {
        com.yunke.home.ui.script.ScriptComposeViewModel$scriptDao$2.INSTANCE = new com.yunke.home.ui.script.ScriptComposeViewModel$scriptDao$2();
        return;
    }

    public ScriptComposeViewModel$scriptDao$2()
    {
        super(0);
        return;
    }

    public final com.yunke.api.home.model.ScriptDao invoke()
    {
        return com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().scriptDao();
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
