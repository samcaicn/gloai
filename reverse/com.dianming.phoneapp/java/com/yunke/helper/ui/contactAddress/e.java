package com.yunke.helper.ui.contactAddress;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic com.yunke.repository.db.dao.PhoneAddressBookDao a;
    public final synthetic java.util.List b;
    public final synthetic kotlin.jvm.internal.Ref$BooleanRef c;

    public synthetic e(com.yunke.repository.db.dao.PhoneAddressBookDao p1, java.util.List p2, kotlin.jvm.internal.Ref$BooleanRef p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$getContactData$1.a(this.a, this.b, this.c);
        return;
    }
}
