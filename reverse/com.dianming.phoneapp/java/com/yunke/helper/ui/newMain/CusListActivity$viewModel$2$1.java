package com.yunke.helper.ui.newMain;
public final class CusListActivity$viewModel$2$1 implements androidx.lifecycle.ViewModelProvider$Factory {
    final synthetic com.yunke.helper.ui.newMain.CusListActivity a;

    CusListActivity$viewModel$2$1(com.yunke.helper.ui.newMain.CusListActivity p1)
    {
        this.a = p1;
        return;
    }

    public androidx.lifecycle.ViewModel create(Class p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "modelClass");
        return new com.yunke.helper.ui.newMain.viewModel.CusListViewModel(com.yunke.helper.ui.newMain.CusListActivity.K(this.a));
    }
}
