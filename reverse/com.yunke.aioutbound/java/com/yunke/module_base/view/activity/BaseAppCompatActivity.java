package com.yunke.module_base.view.activity;
public abstract class BaseAppCompatActivity extends te {
    private final String TAG;
    private final kotlin.Lazy mContext$delegate;
    private com.yunke.module_base.view.dialog.LoadingDialog mLoading;
    private com.yunke.module_base.view.activity.view.AppToolBarView mToolBarView;
    private androidx.viewbinding.ViewBinding mViewBinding;

    public BaseAppCompatActivity()
    {
        this.TAG = this.getClass().getSimpleName();
        this.mContext$delegate = kotlin.LazyKt.lazy(new f(this, 7));
        return;
    }

    private final void clearData()
    {
        this.dismissLoading();
        this.mLoading = 0;
        this.mToolBarView = 0;
        this.mViewBinding = 0;
        return;
    }

    public static synthetic com.yunke.module_base.view.activity.BaseAppCompatActivity g(com.yunke.module_base.view.activity.BaseAppCompatActivity p0)
    {
        return com.yunke.module_base.view.activity.BaseAppCompatActivity.mContext_delegate$lambda$0(p0);
    }

    private final android.content.Context getMContext()
    {
        return ((android.content.Context) this.mContext$delegate.getValue());
    }

    private final androidx.viewbinding.ViewBinding getViewBinding()
    {
        reflect.Method v0_3 = this.getClass().getGenericSuperclass();
        v0_3.getClass();
        reflect.Method v0_6 = ((reflect.ParameterizedType) v0_3).getActualTypeArguments()[0];
        v0_6.getClass();
        androidx.viewbinding.ViewBinding v3_3 = ((Class) v0_6).getMethod("inflate", new Class[] {android.view.LayoutInflater})).invoke(0, new Object[] {this.getLayoutInflater()}));
        v3_3.getClass();
        return ((androidx.viewbinding.ViewBinding) v3_3);
    }

    private final void init(android.os.Bundle p1)
    {
        this.mViewBinding = this.getViewBinding();
        this.setContentView();
        this.mLoading = new com.yunke.module_base.view.dialog.LoadingDialog(this);
        this.initData();
        this.setListener();
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setActivityName(this.getClass().getSimpleName());
        return;
    }

    private static final com.yunke.module_base.view.activity.BaseAppCompatActivity mContext_delegate$lambda$0(com.yunke.module_base.view.activity.BaseAppCompatActivity p0)
    {
        return p0;
    }

    private final void removeActivity()
    {
        return;
    }

    private final void setContentView()
    {
        android.view.View v1 = 0;
        if (!this.isDefaultTitle()) {
            com.yunke.module_base.view.activity.view.AppToolBarView v0_6 = this.mViewBinding;
            if (v0_6 != null) {
                v1 = v0_6.getRoot();
            }
            this.setContentView(v1);
            return;
        } else {
            this.mToolBarView = new com.yunke.module_base.view.activity.view.AppToolBarView(this);
            com.yunke.module_base.view.activity.view.AppToolBarView v0_4 = new android.widget.FrameLayout$LayoutParams(-1, -1);
            int v3_1 = this.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.title_height);
            v0_4.topMargin = v3_1;
            android.widget.FrameLayout$LayoutParams v4_2 = new android.widget.FrameLayout$LayoutParams(-1, v3_1);
            androidx.viewbinding.ViewBinding v2_1 = this.mViewBinding;
            if (v2_1 != null) {
                v1 = v2_1.getRoot();
            }
            this.setContentView(v1, v0_4);
            this.addContentView(this.mToolBarView, v4_2);
            this.setToolBarListener();
            return;
        }
    }

    private final void setStatusBarTransparent()
    {
        android.view.Window v1_1 = this.getWindow();
        v1_1.addFlags(-2147483648);
        v1_1.setStatusBarColor(0);
        return;
    }

    private final void setToolBarListener()
    {
        com.yunke.module_base.view.activity.view.AppToolBarView v0 = this.getToolBarView();
        if (v0 != null) {
            v0.setBackListener(new com.yunke.module_base.view.activity.BaseAppCompatActivity$setToolBarListener$1(this));
        }
        return;
    }

    public final void closeKeyBord(android.view.View p2)
    {
        if (p2 != null) {
            android.view.inputmethod.InputMethodManager v1_1 = this.getSystemService("input_method");
            v1_1.getClass();
            ((android.view.inputmethod.InputMethodManager) v1_1).hideSoftInputFromWindow(p2.getWindowToken(), 0);
        }
        return;
    }

    public final void dismissLoading()
    {
        boolean v0_0 = this.mLoading;
        if ((v0_0) && (v0_0.isShowing() == 1)) {
            com.yunke.module_base.view.dialog.LoadingDialog v2_1 = this.mLoading;
            if (v2_1 != null) {
                v2_1.onDismiss();
            }
        }
        return;
    }

    public void exitAlpha()
    {
        this.exitAnimation(com.yunke.module_base.R$anim.activity_no_anim, com.yunke.module_base.R$anim.view_out_alpha);
        return;
    }

    public void exitAnimation(int p1, int p2)
    {
        this.removeActivity();
        this.finish();
        this.overridePendingTransition(p1, p2);
        return;
    }

    public void exitFromRight()
    {
        this.exitAnimation(com.yunke.module_base.R$anim.activity_no_anim, com.yunke.module_base.R$anim.view_out_from_right);
        return;
    }

    public void exitTopToDown()
    {
        this.exitAnimation(com.yunke.module_base.R$anim.activity_no_anim, com.yunke.module_base.R$anim.view_out_from_down);
        return;
    }

    public void finish()
    {
        if (!this.isTaskRoot()) {
            com.yunke.lib_common.util.AppUtil.INSTANCE.markInAppNavigation();
        }
        super.finish();
        return;
    }

    public android.content.Context getContext()
    {
        return this.getMContext();
    }

    public String getTAG()
    {
        return this.TAG;
    }

    public com.yunke.module_base.view.activity.view.AppToolBarView getToolBarView()
    {
        return this.mToolBarView;
    }

    public abstract void initData();

    public boolean isDefaultTitle()
    {
        return 0;
    }

    public boolean isStatusBarTransparent()
    {
        return 1;
    }

    public void onBackPressed()
    {
        super.onBackPressed();
        this.exitFromRight();
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        this.getWindow().addFlags(128);
        super.onCreate(p3);
        this.setStatusBarLightOrDark(1);
        this.init(p3);
        return;
    }

    public void onDestroy()
    {
        this.clearData();
        super.onDestroy();
        return;
    }

    public void onStop()
    {
        this.dismissLoading();
        super.onStop();
        return;
    }

    public void onUserLeaveHint()
    {
        super.onUserLeaveHint();
        com.yunke.lib_common.util.AppUtil.INSTANCE.notifyUserLeaving();
        return;
    }

    public final void openKeyBord(android.view.View p2)
    {
        if (p2 != 0) {
            android.view.inputmethod.InputMethodManager v1_1 = this.getSystemService("input_method");
            v1_1.getClass();
            android.view.inputmethod.InputMethodManager v1_2 = ((android.view.inputmethod.InputMethodManager) v1_1);
            v1_2.showSoftInput(p2, 2);
            v1_2.toggleSoftInput(2, 1);
        }
        return;
    }

    public abstract void setListener();

    public void setStatusBarLightOrDark(boolean p2)
    {
        int v0_0 = this.getWindow();
        if (v0_0 != 0) {
            int v0_1 = v0_0.getDecorView();
            if (v0_1 != 0) {
                int v0_2 = v0_1.getSystemUiVisibility();
                android.view.View v1_2 = this.getWindow();
                if (v1_2 != null) {
                    android.view.View v1_1 = v1_2.getDecorView();
                    if (v1_1 != null) {
                        int v2_1;
                        if (p2 != 0) {
                            v2_1 = (v0_2 | 8192);
                        } else {
                            v2_1 = (v0_2 & -8193);
                        }
                        v1_1.setSystemUiVisibility(v2_1);
                    }
                }
            }
        }
        return;
    }

    public final void showLoading(String p1)
    {
        this.dismissLoading();
        com.yunke.module_base.view.dialog.LoadingDialog v0_1 = this.mLoading;
        if (v0_1 != null) {
            com.yunke.module_base.view.dialog.LoadingDialog v0_2 = v0_1.onShow();
            if (v0_2 != null) {
                v0_2.setText(p1);
            }
        }
        return;
    }

    public void startActivityForResult(android.content.Intent p2, int p3, android.os.Bundle p4)
    {
        p2.getClass();
        com.yunke.lib_common.util.AppUtil.INSTANCE.markInAppNavigation(this, p2);
        super.startActivityForResult(p2, p3, p4);
        return;
    }

    public androidx.viewbinding.ViewBinding viewBinding()
    {
        return this.mViewBinding;
    }
}
