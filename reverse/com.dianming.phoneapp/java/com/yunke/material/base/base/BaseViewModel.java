package com.yunke.material.base.base;
public abstract class BaseViewModel extends androidx.lifecycle.ViewModel {

    public BaseViewModel()
    {
        return;
    }

    public final kotlinx.coroutines.Job a(kotlin.jvm.functions.Function2 p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "block");
        return kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.material.base.base.BaseViewModel$a(p8, 0), 3, 0);
    }

    public void extras(android.os.Bundle p1)
    {
        this.toString();
        return;
    }
}
