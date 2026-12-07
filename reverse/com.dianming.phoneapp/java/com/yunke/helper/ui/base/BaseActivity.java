package com.yunke.helper.ui.base;
public abstract class BaseActivity extends androidx.appcompat.app.AppCompatActivity {
    public static final int $stable;

    static BaseActivity()
    {
        return;
    }

    public BaseActivity()
    {
        return;
    }

    private final com.yunke.view.a getLifeStyle()
    {
        return com.yunke.view.n.c().d();
    }

    private final void hasNotch()
    {
        if (android.os.Build$VERSION.SDK_INT < 28) {
            com.yunke.util.e.c(this);
            return;
        } else {
            com.yunke.util.e.b(this.getWindow());
            return;
        }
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

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        com.yunke.view.a v0 = this.getLifeStyle();
        if (v0 != null) {
            v0.onCreateBefore(this, p2);
        }
        this.hasNotch();
        return;
    }

    protected void onDestroy()
    {
        com.yunke.view.a v0 = this.getLifeStyle();
        if (v0 != null) {
            v0.onDestroyBefore(this);
        }
        super.onDestroy();
        return;
    }

    protected void onPause()
    {
        com.yunke.view.a v0_0 = this.getLifeStyle();
        if (v0_0 != null) {
            v0_0.onPauseBefore(this);
        }
        this.hideIM();
        super.onPause();
        com.yunke.view.a v0_1 = this.getLifeStyle();
        if (v0_1 != null) {
            v0_1.onPauseAfter(this);
        }
        return;
    }

    protected void onResume()
    {
        com.yunke.view.a v0_0 = this.getLifeStyle();
        if (v0_0 != null) {
            v0_0.onResumeBefore(this);
        }
        super.onResume();
        com.yunke.view.a v0_1 = this.getLifeStyle();
        if (v0_1 != null) {
            v0_1.onResumeAfter(this);
        }
        return;
    }

    protected void onStart()
    {
        super.onStart();
        com.yunke.view.a v0 = this.getLifeStyle();
        if (v0 != null) {
            v0.onStartAfter(this);
        }
        return;
    }
}
