package com.yunke.home.ui.main.router;
public final class HomeVideoModel extends androidx.lifecycle.ViewModel {
    public final com.android.lib.base.utils.common.SingleLiveData a;

    public HomeVideoModel()
    {
        this.a = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData a(com.yunke.home.ui.main.router.HomeVideoModel p0)
    {
        return p0.a;
    }

    public final void b()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.main.router.HomeVideoModel$checkLsAuthStatus$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData c()
    {
        return this.a;
    }
}
