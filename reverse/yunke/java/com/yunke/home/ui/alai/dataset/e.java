package com.yunke.home.ui.alai.dataset;
public final synthetic class e implements android.content.DialogInterface$OnClickListener {
    public final synthetic com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment a;
    public final synthetic com.yunke.home.model.response.Document b;
    public final synthetic String c;

    public synthetic e(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment p1, com.yunke.home.model.response.Document p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.content.DialogInterface p3, int p4)
    {
        com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailFragment$provideListImplementation$1.a(this.a, this.b, this.c, p3, p4);
        return;
    }
}
