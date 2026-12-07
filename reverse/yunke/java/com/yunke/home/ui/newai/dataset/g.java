package com.yunke.home.ui.newai.dataset;
public final synthetic class g implements android.content.DialogInterface$OnClickListener {
    public final synthetic com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment a;
    public final synthetic com.yunke.home.model.response.Document b;
    public final synthetic String c;

    public synthetic g(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment p1, com.yunke.home.model.response.Document p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.content.DialogInterface p3, int p4)
    {
        com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailFragment.J(this.a, this.b, this.c, p3, p4);
        return;
    }
}
