package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final synthetic class d implements android.widget.TextView$OnEditorActionListener {
    public final synthetic android.widget.EditText a;
    public final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter b;

    public synthetic d(android.widget.EditText p1, com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final boolean onEditorAction(android.widget.TextView p3, int p4, android.view.KeyEvent p5)
    {
        return com.yunke.helper.ui.materialHome.aiWork.adapter.LabelFlexAdapter.a(this.a, this.b, p3, p4, p5);
    }
}
