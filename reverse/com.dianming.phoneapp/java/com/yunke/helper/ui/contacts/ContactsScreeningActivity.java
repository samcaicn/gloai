package com.yunke.helper.ui.contacts;
public final class ContactsScreeningActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int b = 8;
    private android.widget.BaseAdapter a;

    static ContactsScreeningActivity()
    {
        return;
    }

    public ContactsScreeningActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.contacts.ContactsScreeningActivity p0, android.widget.TextView p1, java.util.Date p2, android.view.View p3)
    {
        com.yunke.helper.ui.contacts.ContactsScreeningActivity.N(p0, p1, p2, p3);
        return;
    }

    private final String K(java.util.Date p3)
    {
        String v3_1 = new java.text.SimpleDateFormat("yyyy-MM-dd").format(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format.format(date)");
        return v3_1;
    }

    private final void L()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.helper.ui.contacts.ContactsScreeningActivity$initGridView$1 v1_0 = 0;
        while (v1_0 < 10) {
            String v2_0 = new StringBuilder();
            v2_0.append("标签");
            v2_0.append(v1_0);
            v0_1.add(v2_0.toString());
            v1_0++;
        }
        this.a = new com.yunke.helper.ui.contacts.ContactsScreeningActivity$initGridView$1(v0_1);
        return;
    }

    private final void M(android.widget.TextView p7)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        java.util.Calendar v1 = java.util.Calendar.getInstance();
        java.util.Calendar v2 = java.util.Calendar.getInstance();
        v1.set(1999, 0, 1);
        v2.set(v2.get(1), v2.get(2), v2.get(5));
        new m.b(this, new com.yunke.helper.ui.contacts.d(this, p7)).G("请选择时间").E(-16777216).x(android.graphics.Color.parseColor("#15D192")).h(android.graphics.Color.parseColor("#15D192")).k(v0).v(v1, v2).b().x();
        return;
    }

    private static final void N(com.yunke.helper.ui.contacts.ContactsScreeningActivity p0, android.widget.TextView p1, java.util.Date p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$view");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "date");
        String v0_1 = p0.K(p2);
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            p1.setText(v0_1);
        }
        return;
    }

    protected void initView()
    {
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558542;
    }
}
