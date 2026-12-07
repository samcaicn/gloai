package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressBookCustomerDetailsViewModelFactory extends androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory {
    public static final int f = 8;
    private final String a;
    private final String b;
    private final String c;
    private final android.app.Application d;
    private final String e;

    static AddressBookCustomerDetailsViewModelFactory()
    {
        return;
    }

    public AddressBookCustomerDetailsViewModelFactory(String p2, String p3, String p4, android.app.Application p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "friendWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "application");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "labelName");
        super(p5);
        super.a = p2;
        super.b = p3;
        super.c = p4;
        super.d = p5;
        super.e = p6;
        return;
    }

    public androidx.lifecycle.ViewModel create(Class p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "modelClass");
        return new com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel(this.a, this.b, this.c, this.d, this.e);
    }
}
