package com.yunke.home.ui.interactionbank.detail.keyword;
public final synthetic class p implements android.widget.TextView$OnEditorActionListener {
    public final synthetic android.widget.EditText a;
    public final synthetic com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment b;
    public final synthetic int c;
    public final synthetic android.view.View d;

    public synthetic p(android.widget.EditText p1, com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p2, int p3, android.view.View p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final boolean onEditorAction(android.widget.TextView p8, int p9, android.view.KeyEvent p10)
    {
        return com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment.N(this.a, this.b, this.c, this.d, p8, p9, p10);
    }
}
