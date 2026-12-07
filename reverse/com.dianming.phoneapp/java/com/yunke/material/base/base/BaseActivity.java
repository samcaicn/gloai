package com.yunke.material.base.base;
public abstract class BaseActivity extends androidx.appcompat.app.AppCompatActivity {

    public BaseActivity()
    {
        return;
    }

    protected abstract android.view.View J();

    protected abstract void K();

    protected void L()
    {
        return;
    }

    protected void M()
    {
        return;
    }

    public void hideIM()
    {
        android.view.inputmethod.InputMethodManager v0_1 = this.getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        android.view.inputmethod.InputMethodManager v0_2 = ((android.view.inputmethod.InputMethodManager) v0_1);
        if (this.getCurrentFocus() != null) {
            android.os.IBinder v1_0 = this.getCurrentFocus();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            v0_2.hideSoftInputFromWindow(v1_0.getWindowToken(), 0);
        }
        return;
    }

    protected abstract void initView();

    protected void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.M();
        this.setContentView(this.J());
        this.initView();
        this.L();
        this.K();
        return;
    }

    protected void onDestroy()
    {
        this.hideIM();
        super.onDestroy();
        return;
    }
}
