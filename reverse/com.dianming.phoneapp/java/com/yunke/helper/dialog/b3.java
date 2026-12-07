package com.yunke.helper.dialog;
public final synthetic class b3 implements android.widget.TextView$OnEditorActionListener {
    public final synthetic android.widget.EditText a;
    public final synthetic com.yunke.helper.dialog.ScriptLibraryGroupDialog b;
    public final synthetic android.content.Context c;
    public final synthetic int d;
    public final synthetic android.view.View e;

    public synthetic b3(android.widget.EditText p1, com.yunke.helper.dialog.ScriptLibraryGroupDialog p2, android.content.Context p3, int p4, android.view.View p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public final boolean onEditorAction(android.widget.TextView p9, int p10, android.view.KeyEvent p11)
    {
        return com.yunke.helper.dialog.ScriptLibraryGroupDialog.Z(this.a, this.b, this.c, this.d, this.e, p9, p10, p11);
    }
}
