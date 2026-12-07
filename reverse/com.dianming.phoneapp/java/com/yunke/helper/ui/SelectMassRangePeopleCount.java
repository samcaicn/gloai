package com.yunke.helper.ui;
public class SelectMassRangePeopleCount extends android.app.AlertDialog$Builder implements android.view.View$OnClickListener {
    private static java.util.ArrayList e = None;
    private static final int f = 10000;
    private android.app.AlertDialog a;
    private com.yunke.helper.ui.SelectMassRangePeopleCount$selectTextCountClickListener b;
    private android.app.Activity c;
    private android.widget.ListView d;

    static SelectMassRangePeopleCount()
    {
        com.yunke.helper.ui.SelectMassRangePeopleCount.e = new java.util.ArrayList();
        int v0_2 = 0;
        while (v0_2 < 50) {
            int v3_1 = ((v0_2 * 200) + 1);
            v0_2++;
            com.yunke.helper.ui.SelectMassRangePeopleCount.e.add(new com.yunke.helper.entity.MassSendCountEntity().start(v3_1).end((v0_2 * 200)));
        }
        return;
    }

    public SelectMassRangePeopleCount(android.app.Activity p1)
    {
        super(p1);
        super.c = p1;
        super.d(p1);
        return;
    }

    static bridge synthetic com.yunke.helper.ui.SelectMassRangePeopleCount$selectTextCountClickListener a(com.yunke.helper.ui.SelectMassRangePeopleCount p0)
    {
        return p0.b;
    }

    static bridge synthetic void b(com.yunke.helper.ui.SelectMassRangePeopleCount p0)
    {
        p0.c();
        return;
    }

    private void c()
    {
        android.app.AlertDialog v0 = this.a;
        if (v0 != null) {
            v0.dismiss();
        }
        return;
    }

    private void d(android.content.Context p4)
    {
        com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter v0_4 = android.view.LayoutInflater.from(p4).inflate(2131559132, 0);
        this.setView(v0_4);
        this.d = ((android.widget.ListView) v0_4.findViewById(2131363921));
        this.d.setAdapter(new com.yunke.helper.ui.SelectMassRangePeopleCount$massRangeAdapter(this, p4, com.yunke.helper.ui.SelectMassRangePeopleCount.e));
        return;
    }

    public com.yunke.helper.ui.SelectMassRangePeopleCount e(com.yunke.helper.ui.SelectMassRangePeopleCount$selectTextCountClickListener p1)
    {
        this.b = p1;
        return this;
    }

    public void onClick(android.view.View p1)
    {
        p1.getId();
        return;
    }

    public android.app.AlertDialog show()
    {
        android.app.AlertDialog v0_0 = super.show();
        this.a = v0_0;
        v0_0.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        return this.a;
    }
}
