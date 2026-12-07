package com.yunke.helper.ui.contactAddress.viewModel;
public final class ContactAddressViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int j = 8;
    private int b;
    private final int c;
    private int d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;
    private int g;
    private int h;
    private final androidx.lifecycle.MutableLiveData i;

    static ContactAddressViewModel()
    {
        return;
    }

    public ContactAddressViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.c = 20;
        super.e = new androidx.lifecycle.MutableLiveData();
        super.f = new androidx.lifecycle.MutableLiveData();
        super.i = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic void h(com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.g(p1);
        return;
    }

    public static synthetic void j(com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.i(p1);
        return;
    }

    public final int a()
    {
        return this.h;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.f;
    }

    public final int c()
    {
        return this.d;
    }

    public final int d()
    {
        return this.g;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData f()
    {
        return this.i;
    }

    public final void g(boolean p4)
    {
        if (p4 == null) {
            this.d = (this.d + 1);
        } else {
            this.d = 0;
            this.i.postValue(Integer.valueOf(0));
            this.h = 0;
        }
        int v1_1 = this.c;
        this.f.setValue(com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getPhoneAddressBookDao().phoneAddressBookQueryIsAdd(v1_1, (this.d * v1_1)));
        return;
    }

    public final int getPageNum()
    {
        return this.b;
    }

    public final int getPageSize()
    {
        return this.c;
    }

    public final void i(boolean p4)
    {
        if (p4 == null) {
            this.b = (this.b + 1);
        } else {
            this.b = 0;
            this.i.postValue(Integer.valueOf(0));
            this.g = 0;
        }
        int v1_1 = this.c;
        this.e.postValue(com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getPhoneAddressBookDao().phoneAddressBookQueryNotAdd(v1_1, (this.b * v1_1)));
        return;
    }

    public final void k(int p1)
    {
        this.h = p1;
        return;
    }

    public final void l(int p1)
    {
        this.d = p1;
        return;
    }

    public final void m(int p1)
    {
        this.g = p1;
        return;
    }

    public final void n(int p2)
    {
        this.i.setValue(Integer.valueOf(p2));
        return;
    }

    public final void setPageNum(int p1)
    {
        this.b = p1;
        return;
    }
}
