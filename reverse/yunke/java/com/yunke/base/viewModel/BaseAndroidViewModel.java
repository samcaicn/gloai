package com.yunke.base.viewModel;
public abstract class BaseAndroidViewModel extends androidx.lifecycle.AndroidViewModel {

    public BaseAndroidViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        return;
    }

    public void onCleared()
    {
        String v0_2 = this.getClass().getName();
        String v1_2 = new StringBuilder();
        v1_2.append(v0_2);
        v1_2.append(this);
        v1_2.append(" onCleared()");
        android.util.Log.v("BaseViewModel", v1_2.toString());
        super.onCleared();
        return;
    }
}
