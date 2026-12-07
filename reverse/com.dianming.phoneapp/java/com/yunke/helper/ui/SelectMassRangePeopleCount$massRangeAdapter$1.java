package com.yunke.helper.ui;
 class SelectMassRangePeopleCount$massRangeAdapter$1 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter a;

    SelectMassRangePeopleCount$massRangeAdapter$1(com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p2)
    {
        if (com.yunke.helper.ui.SelectMassRangePeopleCount.a(this.a.c) != null) {
            com.yunke.helper.ui.SelectMassRangePeopleCount.a(this.a.c).a("发送所有好友");
            com.yunke.helper.ui.SelectMassRangePeopleCount.b(this.a.c);
        }
        return;
    }
}
