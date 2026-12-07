package com.yunke.home.data.checker;
final class ScriptChecker$remoteScriptDao$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.data.checker.ScriptChecker$remoteScriptDao$2 INSTANCE;

    static ScriptChecker$remoteScriptDao$2()
    {
        com.yunke.home.data.checker.ScriptChecker$remoteScriptDao$2.INSTANCE = new com.yunke.home.data.checker.ScriptChecker$remoteScriptDao$2();
        return;
    }

    public ScriptChecker$remoteScriptDao$2()
    {
        super(0);
        return;
    }

    public final com.yunke.api.home.model.RemoteScriptDao invoke()
    {
        return com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().remoteScriptDao();
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
