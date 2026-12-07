package com.yunke.versioncontrol.widget;
public abstract class LoadingPage extends android.widget.FrameLayout {
    public static final int STATE_EXPIRE = 6;
    public static final int STATE_LOADING = 1;
    public static final int STATE_LOAD_EMPTY = 2;
    public static final int STATE_LOAD_ERROR = 3;
    public static final int STATE_LOAD_SUCCESS = 4;
    public static final int STATE_NOT_BOUND_ENTERPRISE = 5;
    public static final int STATE_UNLOAD;
    private int mCurrentState;
    private android.view.View mEmptyView;
    private android.view.View mErrorView;
    private android.view.View mLoadingView;
    private android.view.View mNotBoundEntView;
    private android.view.View mSuccessView;

    public LoadingPage(android.content.Context p1)
    {
        super(p1);
        super.mCurrentState = 0;
        super.initView();
        return;
    }

    private void initView()
    {
        if (this.mLoadingView == null) {
            android.view.View v0_5 = this.onCreateLoadingView();
            this.mLoadingView = v0_5;
            this.addView(v0_5);
        }
        if (this.mErrorView == null) {
            android.view.View v0_7 = this.onCreateErrorView();
            this.mErrorView = v0_7;
            this.addView(v0_7);
        }
        if (this.mEmptyView == null) {
            android.view.View v0_2 = this.onCreateEmptyView();
            this.mEmptyView = v0_2;
            this.addView(v0_2);
        }
        if (this.mNotBoundEntView == null) {
            android.view.View v0_4 = this.onCreateNotBoundView();
            this.mNotBoundEntView = v0_4;
            this.addView(v0_4);
        }
        this.showRightPage();
        return;
    }

    private android.view.View onCreateEmptyView()
    {
        return com.yunke.versioncontrol.utils.UIUtils.inflate(2131427394);
    }

    private android.view.View onCreateErrorView()
    {
        return com.yunke.versioncontrol.utils.UIUtils.inflate(2131427395);
    }

    private android.view.View onCreateLoadingView()
    {
        return com.yunke.versioncontrol.utils.UIUtils.inflate(2131427396);
    }

    private android.view.View onCreateNotBoundView()
    {
        return com.yunke.versioncontrol.utils.UIUtils.inflate(2131427398);
    }

    public void loadData()
    {
        int v0_0 = this.mCurrentState;
        if ((v0_0 == 2) || ((v0_0 == 3) || ((v0_0 == 4) || (v0_0 == 5)))) {
            this.mCurrentState = 0;
        }
        if (this.mCurrentState == 0) {
            this.onLoad();
        }
        return;
    }

    public abstract android.view.View onCreateSuccessView();

    public abstract void onLoad();

    public void setState(int p1)
    {
        this.mCurrentState = p1;
        return;
    }

    public void showRightPage()
    {
        android.view.View v0_0 = this.mLoadingView;
        int v1 = 0;
        if (v0_0 != null) {
            int v3_10;
            int v3_7 = this.mCurrentState;
            if ((v3_7 != 1) && (v3_7 != 0)) {
                v3_10 = 8;
            } else {
                v3_10 = 0;
            }
            v0_0.setVisibility(v3_10);
        }
        android.view.View v0_1 = this.mEmptyView;
        if (v0_1 != null) {
            int v3_1;
            if (this.mCurrentState != 2) {
                v3_1 = 8;
            } else {
                v3_1 = 0;
            }
            v0_1.setVisibility(v3_1);
        }
        android.view.View v0_2 = this.mErrorView;
        if (v0_2 != null) {
            int v3_3;
            if (this.mCurrentState != 3) {
                v3_3 = 8;
            } else {
                v3_3 = 0;
            }
            v0_2.setVisibility(v3_3);
        }
        android.view.View v0_3 = this.mNotBoundEntView;
        if (v0_3 != null) {
            int v3_5;
            if (this.mCurrentState != 5) {
                v3_5 = 8;
            } else {
                v3_5 = 0;
            }
            v0_3.setVisibility(v3_5);
        }
        if ((this.mSuccessView == null) && (this.mCurrentState == 4)) {
            android.view.View v0_6 = this.onCreateSuccessView();
            this.mSuccessView = v0_6;
            if (v0_6 != null) {
                this.addView(v0_6);
            }
        }
        android.view.View v0_7 = this.mSuccessView;
        if (v0_7 != null) {
            int v3_8;
            if (this.mCurrentState != 4) {
                v3_8 = 8;
            } else {
                v3_8 = 0;
            }
            v0_7.setVisibility(v3_8);
        }
        android.view.View v0_8 = this.mErrorView;
        if (v0_8 != null) {
            if (this.mCurrentState != 6) {
                v1 = 8;
            }
            v0_8.setVisibility(v1);
        }
        return;
    }
}
