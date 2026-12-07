package com.yunke.helper.ui.wxWindows.viewModel;
public final class AwtCustomersViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int e = 8;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;

    static AwtCustomersViewModel()
    {
        return;
    }

    public AwtCustomersViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.b = new androidx.lifecycle.MutableLiveData();
        super.c = new androidx.lifecycle.MutableLiveData();
        super.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic void f(com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel p0, android.content.Context p1, com.yunke.common.net.request.AwtSaveInfoBody p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.e(p1, p2, p3);
        return;
    }

    public final void a(android.content.Context p3, com.yunke.common.net.request.AwtWxBody p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        com.yunke.util.LogUtils.a.c("---getCustomersUrl");
        com.yunke.common.net.d.E().k(p4).enqueue(new com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel$getCustomersUrl$1(this, p3));
        return;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.d;
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.c;
    }

    public final void e(android.content.Context p2, com.yunke.common.net.request.AwtSaveInfoBody p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        com.yunke.common.net.d.E().l(p3).enqueue(new com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel$saveAwtPhones$1(p4, this, p2));
        return;
    }
}
