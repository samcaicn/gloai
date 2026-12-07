package com.yunke.view;
public abstract class YunkeBaseAppBarActivity extends com.yunke.view.YunkeBaseActivity {

    public YunkeBaseAppBarActivity()
    {
        return;
    }

    protected void setSelfTheme()
    {
        super.setSelfTheme();
        android.view.Window v0 = this.getWindow();
        v0.clearFlags(67108864);
        v0.getDecorView().setSystemUiVisibility(9472);
        v0.addFlags(-2147483648);
        v0.setStatusBarColor(0);
        return;
    }
}
