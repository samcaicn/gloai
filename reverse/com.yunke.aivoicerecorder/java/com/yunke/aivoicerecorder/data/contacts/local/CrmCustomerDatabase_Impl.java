package com.yunke.aivoicerecorder.data.contacts.local;
public final class CrmCustomerDatabase_Impl extends com.yunke.aivoicerecorder.data.contacts.local.CrmCustomerDatabase {
    public final k4.m j;

    public CrmCustomerDatabase_Impl()
    {
        this.j = L.c.M(new B3.p0(10, this));
        return;
    }

    public final java.util.List a(java.util.LinkedHashMap p1)
    {
        this = new java.util.ArrayList;
        this();
        return this;
    }

    public final V1.h b()
    {
        return new V1.h(this, new java.util.LinkedHashMap(), new java.util.LinkedHashMap(), new String[] {"crm_customers"}));
    }

    public final E1.f c()
    {
        return new q3.b(this);
    }

    public final java.util.Set d()
    {
        this = new java.util.LinkedHashSet;
        this();
        return this;
    }

    public final java.util.LinkedHashMap e()
    {
        this = new java.util.LinkedHashMap;
        this();
        this.put(z4.v.a(q3.a), l4.u.d);
        return this;
    }

    public final q3.a i()
    {
        return ((q3.a) this.j.getValue());
    }
}
