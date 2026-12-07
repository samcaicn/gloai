package com.yunke.view;
public abstract class YunkeBaseActivity extends androidx.appcompat.app.AppCompatActivity {
    private android.view.View rootView;

    public YunkeBaseActivity()
    {
        return;
    }

    private com.yunke.view.a getLifeStyle()
    {
        return com.yunke.view.n.c().d();
    }

    private android.view.View getRootView()
    {
        return this.rootView;
    }

    private void hasNotch()
    {
        if (android.os.Build$VERSION.SDK_INT < 28) {
            com.yunke.util.e.c(this);
            return;
        } else {
            com.yunke.util.e.b(this.getWindow());
            return;
        }
    }

    public boolean dontCheckoutCallResultActivity()
    {
        return 0;
    }

    public void hideIM()
    {
        android.view.inputmethod.InputMethodManager v0_2 = ((android.view.inputmethod.InputMethodManager) this.getSystemService("input_method"));
        if ((v0_2 != null) && (this.getCurrentFocus() != null)) {
            v0_2.hideSoftInputFromWindow(this.getCurrentFocus().getWindowToken(), 0);
        }
        return;
    }

    protected abstract void initView();

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.getLifeStyle().onCreateBefore(this, p2);
        this.setSelfTheme();
        this.hasNotch();
        if (this.setContentId() <= 0) {
            if (this.setContentId() != -1) {
                this.setContentView(this.getRootView());
            }
        } else {
            this.setContentView(this.setContentId());
        }
        this.initView();
        this.refresh();
        return;
    }

    protected void onDestroy()
    {
        this.getLifeStyle().onDestroyBefore(this);
        super.onDestroy();
        return;
    }

    protected void onPause()
    {
        this.getLifeStyle().onPauseBefore(this);
        this.hideIM();
        super.onPause();
        this.getLifeStyle().onPauseAfter(this);
        return;
    }

    protected void onResume()
    {
        this.getLifeStyle().onResumeBefore(this);
        super.onResume();
        this.getLifeStyle().onResumeAfter(this);
        return;
    }

    protected void onStart()
    {
        super.onStart();
        this.getLifeStyle().onStartAfter(this);
        return;
    }

    protected abstract void refresh();

    protected abstract int setContentId();

    public void setRootView(android.view.View p1)
    {
        if (p1 != null) {
            this.rootView = p1;
        }
        return;
    }

    protected void setSelfTheme()
    {
        return;
    }
}
