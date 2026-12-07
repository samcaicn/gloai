package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final synthetic class l implements java.lang.Runnable {
    public final synthetic android.app.Activity a;
    public final synthetic java.util.ArrayList b;

    public synthetic l(android.app.Activity p1, java.util.ArrayList p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$downloadScriptLibrary$2.c(this.a, this.b);
        return;
    }
}
