package com.yunke.helper.ui;
 class SelectMassRangePeopleCount$massRangeAdapter$2 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter$ViewHolder a;
    final synthetic com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter b;

    SelectMassRangePeopleCount$massRangeAdapter$2(com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter p1, com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter$ViewHolder p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p2)
    {
        if (com.yunke.helper.ui.SelectMassRangePeopleCount.a(this.b.c) != null) {
            com.yunke.helper.ui.SelectMassRangePeopleCount.a(this.b.c).a(this.a.a.getText().toString());
            com.yunke.helper.ui.SelectMassRangePeopleCount.b(this.b.c);
        }
        return;
    }
}
