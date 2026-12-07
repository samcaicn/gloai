package com.yunke.helper.ui;
 class SelectMassRangePeopleCount$massRangeAdapter extends android.widget.BaseAdapter {
    private android.content.Context a;
    private java.util.ArrayList b;
    final synthetic com.yunke.helper.ui.SelectMassRangePeopleCount c;

    public SelectMassRangePeopleCount$massRangeAdapter(com.yunke.helper.ui.SelectMassRangePeopleCount p1, android.content.Context p2, java.util.ArrayList p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public int getCount()
    {
        return 13;
    }

    public Object getItem(int p1)
    {
        return 0;
    }

    public long getItemId(int p3)
    {
        return 0;
    }

    public android.view.View getView(int p5, android.view.View p6, android.view.ViewGroup p7)
    {
        android.view.View v6_1 = android.view.View.inflate(this.a, 2131559643, 0);
        com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter$ViewHolder v7_2 = new com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter$ViewHolder(this);
        v7_2.a = ((android.widget.TextView) v6_1.findViewById(2131364918));
        v7_2.b = ((android.widget.TextView) v6_1.findViewById(2131364919));
        v7_2.c = ((android.widget.TextView) v6_1.findViewById(2131361952));
        v6_1.setTag(v7_2);
        if (p5 == null) {
            v7_2.c.setVisibility(0);
        }
        android.widget.TextView v5_1 = (p5 * 2);
        if (v5_1 < this.b.size()) {
            v7_2.a.setText(String.format("%s-%s", new Object[] {Integer.valueOf(((com.yunke.helper.entity.MassSendCountEntity) this.b.get(v5_1)).getStart()), Integer.valueOf(((com.yunke.helper.entity.MassSendCountEntity) this.b.get(v5_1)).getEnd())})));
            android.widget.TextView v5_2 = (v5_1 + 1);
            if (v5_2 >= this.b.size()) {
                v7_2.b.setVisibility(4);
            } else {
                v7_2.b.setText(String.format("%s-%s", new Object[] {Integer.valueOf(((com.yunke.helper.entity.MassSendCountEntity) this.b.get(v5_2)).getStart()), Integer.valueOf(((com.yunke.helper.entity.MassSendCountEntity) this.b.get(v5_2)).getEnd())})));
            }
        }
        v7_2.c.setOnClickListener(new com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter$1(this));
        v7_2.a.setOnClickListener(new com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter$2(this, v7_2));
        v7_2.b.setOnClickListener(new com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter$3(this, v7_2));
        return v6_1;
    }
}
