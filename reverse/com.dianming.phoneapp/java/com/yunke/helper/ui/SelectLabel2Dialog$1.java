package com.yunke.helper.ui;
 class SelectLabel2Dialog$1 extends com.yunke.helper.ui.LabelSelectAdapter {
    final synthetic android.app.Activity d;
    final synthetic com.yunke.helper.ui.SelectLabel2Dialog e;

    SelectLabel2Dialog$1(com.yunke.helper.ui.SelectLabel2Dialog p1, android.content.Context p2, android.app.Activity p3)
    {
        this.e = p1;
        this.d = p3;
        super(p2);
        return;
    }

    protected com.yunke.helper.card.SelectLabelCard g(android.view.ViewGroup p2, int p3)
    {
        return new com.yunke.helper.card.SelectLabelCard(p2, this.d);
    }
}
