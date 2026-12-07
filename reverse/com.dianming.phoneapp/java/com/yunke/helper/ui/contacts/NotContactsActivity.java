package com.yunke.helper.ui.contacts;
public final class NotContactsActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int f = 8;
    private com.yunke.helper.ui.contacts.adapter.ContactsAdapter a;
    private int b;
    private final int c;
    private com.yunke.helper.utils.l d;
    private java.util.List e;

    static NotContactsActivity()
    {
        return;
    }

    public NotContactsActivity()
    {
        this.b = 1;
        this.c = 10;
        return;
    }

    private final void J()
    {
        this.e = new java.util.ArrayList();
        int v0_2 = 0;
        while (v0_2 < 10) {
            com.yunke.common.net.entity.ContactsEntity v1_2 = new com.yunke.common.net.entity.ContactsEntity();
            java.util.ArrayList v2_0 = new StringBuilder();
            v2_0.append("1761225649");
            v2_0.append(v0_2);
            v1_2.setCellPhone(v2_0.toString());
            java.util.ArrayList v2_3 = new StringBuilder();
            v2_3.append("张");
            v2_3.append(v0_2);
            v1_2.setCustomerName(v2_3.toString());
            java.util.ArrayList v2_6 = new StringBuilder();
            v2_6.append("云客");
            v2_6.append(v0_2);
            v1_2.setCompany(v2_6.toString());
            java.util.ArrayList v2_9 = new StringBuilder();
            v2_9.append("1234");
            v2_9.append(v0_2);
            v1_2.setUserKey(v2_9.toString());
            java.util.ArrayList v2_11 = this.e;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_11, "null cannot be cast to non-null type java.util.ArrayList<com.yunke.common.net.entity.ContactsEntity>");
            ((java.util.ArrayList) v2_11).add(v1_2);
            v0_2++;
        }
        return;
    }

    public final void K()
    {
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
        return 2131558621;
    }
}
