package com.yunke.home.ui.remotescript;
public final synthetic class b implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter a;
    public final synthetic com.yunke.home.model.response.ScriptLibrary b;

    public synthetic b(com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter p1, com.yunke.home.model.response.ScriptLibrary p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onClick(android.view.View p2)
    {
        com.yunke.home.ui.remotescript.ScriptLibraryPickAdapter.u(this.a, this.b, p2);
        return;
    }
}
