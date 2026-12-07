package com.yunke.helper.ui.newMain;
public final class TaskStatListActivity$viewModel$2$1 implements androidx.lifecycle.ViewModelProvider$Factory {
    final synthetic com.yunke.helper.ui.newMain.TaskStatListActivity a;

    TaskStatListActivity$viewModel$2$1(com.yunke.helper.ui.newMain.TaskStatListActivity p1)
    {
        this.a = p1;
        return;
    }

    public androidx.lifecycle.ViewModel create(Class p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "modelClass");
        return new com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel(com.yunke.helper.ui.newMain.TaskStatListActivity.J(this.a));
    }
}
