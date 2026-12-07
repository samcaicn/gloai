package com.yunke.home.ui.newai.document;
public final synthetic class a implements androidx.activity.result.ActivityResultCallback {
    public final synthetic com.yunke.home.ui.newai.document.CreateDocumentFragment a;

    public synthetic a(com.yunke.home.ui.newai.document.CreateDocumentFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void onActivityResult(Object p1)
    {
        com.yunke.home.ui.newai.document.CreateDocumentFragment.B(this.a, ((android.net.Uri) p1));
        return;
    }
}
