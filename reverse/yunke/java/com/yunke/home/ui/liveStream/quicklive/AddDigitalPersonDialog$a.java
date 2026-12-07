package com.yunke.home.ui.liveStream.quicklive;
public final class AddDigitalPersonDialog$a implements android.text.TextWatcher {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog a;

    public AddDigitalPersonDialog$a(com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p1)
    {
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog.S(this.a);
        int v2_1 = 0;
        if ((p1 != 0) && (p1.length() > 0)) {
            v2_1 = 1;
        }
        com.yunke.home.ui.liveStream.quicklive.AddDigitalPersonDialog.T(this.a, v2_1);
        return;
    }
}
