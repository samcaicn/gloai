package com.android.ttcjpaysdk.base.framework;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.android.ttcjpaysdk.base.service.api.CJPayDataKeepAPI;
import com.android.ttcjpaysdk.base.theme.CJPayThemeManager;
import com.android.ttcjpaysdk.base.theme.CJPayTranslucentHelper;
import com.android.ttcjpaysdk.base.ui.SwipeToFinishView;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogBuilder;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogUtils;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseActivity extends AppCompatActivity {
    public CJPayCommonDialog mCommonDialog;
    public SwipeToFinishView mSwipeToFinishView;
    private boolean isSupportMultipleTheme = false;
    private boolean isSwipeThemeType = false;
    private boolean isNotTranslucent = false;
    private boolean isHalfTranslucent = false;

    public void beforeSetContentView() {
    }

    public abstract int getLayout();

    public boolean isActivityPortrait() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.core.app.ComponentActivity
    public void onCreate(Bundle bundle) {
        if (bundle != null) {
            CJPayDataKeepAPI.restoreData(bundle, this);
        } else {
            CJPayDataKeepAPI.autoWiredData(bundle, this);
        }
        if (isActivityPortrait()) {
            setRequestedOrientation(1);
        }
        CJPayThemeManager.getInstance().applyStyle(this, this.isSupportMultipleTheme, this.isSwipeThemeType);
        super.onCreate(bundle);
        CJPayBasicUtils.switchLanguage(this);
        beforeSetContentView();
        setContentView(getLayout());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.core.app.ComponentActivity
    public void onSaveInstanceState(Bundle bundle) {
        CJPayDataKeepAPI.saveData(bundle, this);
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity
    public void onResume() {
        super.onResume();
        if (SystemIssue.willFixTransparentIssue() && this.isNotTranslucent) {
            CJPayTranslucentHelper.setTranslucent(this);
            this.isNotTranslucent = false;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        super.onStart();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        SwipeToFinishView swipeToFinishView;
        super.onStop();
        if (!SystemIssue.willFixTransparentIssue() || (swipeToFinishView = this.mSwipeToFinishView) == null || swipeToFinishView.isSwipeToFinish() || this.isHalfTranslucent) {
            return;
        }
        this.isNotTranslucent = CJPayTranslucentHelper.cancelTranslucent(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        dismissCommonDialog();
    }

    public void setRequestedOrientation(int i) {
        hookSetRequestedOrientation(i);
    }

    private void hookSetRequestedOrientation(int i) {
        if (getApplicationInfo().targetSdkVersion >= 27 && (Build.VERSION.SDK_INT == 26 || Build.VERSION.SDK_INT == 27)) {
            if (i != 0 && i != 1 && i != 11 && i != 12 && i != 14) {
                switch (i) {
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        break;
                    default:
                        super.setRequestedOrientation(i);
                        return;
                }
            }
            super.setRequestedOrientation(3);
            return;
        }
        super.setRequestedOrientation(i);
    }

    public void supportMultipleTheme() {
        this.isSupportMultipleTheme = true;
    }

    public void setSwipeThemeType() {
        this.isSwipeThemeType = true;
    }

    public boolean isSupportMultipleTheme() {
        return this.isSupportMultipleTheme;
    }

    public void setCJPaySwipeToFinishView(SwipeToFinishView swipeToFinishView) {
        this.mSwipeToFinishView = swipeToFinishView;
    }

    public void setHalfTranslucent() {
        this.isHalfTranslucent = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStatusBar(View view) {
        CJPayThemeManager.getInstance().setStatusBar(this, view, this.isSupportMultipleTheme);
    }

    public void showCommonDialog(CJPayDialogBuilder cJPayDialogBuilder) {
        CJPayCommonDialog initDialog = CJPayDialogUtils.initDialog(cJPayDialogBuilder);
        this.mCommonDialog = initDialog;
        if (initDialog == null || isFinishing()) {
            return;
        }
        this.mCommonDialog.show();
    }

    public void showDialogIfNotNull(CJPayDialogBuilder cJPayDialogBuilder) {
        if (this.mCommonDialog == null) {
            this.mCommonDialog = CJPayDialogUtils.initDialog(cJPayDialogBuilder);
        }
        if (this.mCommonDialog == null || isFinishing()) {
            return;
        }
        this.mCommonDialog.show();
    }

    public void dismissCommonDialog() {
        CJPayCommonDialog cJPayCommonDialog = this.mCommonDialog;
        if (cJPayCommonDialog == null || !cJPayCommonDialog.isShowing()) {
            return;
        }
        this.mCommonDialog.dismiss();
    }

    public String getStringRes(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return context2 != null ? context2.getString(i) : "";
    }
}
