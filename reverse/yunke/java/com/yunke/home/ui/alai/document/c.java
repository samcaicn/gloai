package com.yunke.home.ui.alai.document;
public final synthetic class c implements androidx.activity.result.ActivityResultCallback {
    public final synthetic com.yunke.home.ui.alai.document.ALCreateDocumentFragment a;

    public synthetic c(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void onActivityResult(Object p1)
    {
        com.yunke.home.ui.alai.document.ALCreateDocumentFragment.z(this.a, ((android.net.Uri) p1));
        return;
    }
}
