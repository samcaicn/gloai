package com.yunke.helper.ui.base;
public abstract class BaseAndroidViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int a;

    static BaseAndroidViewModel()
    {
        return;
    }

    public BaseAndroidViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        return;
    }

    public void extras(android.os.Bundle p1)
    {
        this.toString();
        return;
    }

    protected void onCleared()
    {
        this.toString();
        super.onCleared();
        return;
    }
}
