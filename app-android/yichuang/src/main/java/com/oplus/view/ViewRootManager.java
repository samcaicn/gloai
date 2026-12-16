package com.oplus.view;

import android.graphics.drawable.Drawable;
import android.telecom.Log;
import android.view.View;
import android.view.ViewRootImpl;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import com.oplus.graphics.OplusBlurParam;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ViewRootManager {
    private static final String TAG = "ViewRootManager";
    private BackgroundBlurDrawable mBackgroundBlurDrawable;

    public ViewRootManager(View view) {
        this.mBackgroundBlurDrawable = null;
        ViewRootImpl viewRootImpl = view.getViewRootImpl();
        if (viewRootImpl != null) {
            this.mBackgroundBlurDrawable = viewRootImpl.createBackgroundBlurDrawable();
        } else {
            Log.d(TAG, "viewRootImpl is null return null", new Object[0]);
        }
    }

    public Drawable getBackgroundBlurDrawable() {
        return this.mBackgroundBlurDrawable;
    }

    public void setBlurRadius(int blurRadius) {
        if (this.mBackgroundBlurDrawable == null) {
            Log.d(TAG, "BackgroundBlurDrawable is null return null", new Object[0]);
        } else {
            this.mBackgroundBlurDrawable.setBlurRadius(blurRadius);
        }
    }

    public void setCornerRadius(float cornerRadius) {
        if (this.mBackgroundBlurDrawable == null) {
            Log.d(TAG, "BackgroundBlurDrawable is null return null", new Object[0]);
        } else {
            this.mBackgroundBlurDrawable.setCornerRadius(cornerRadius);
        }
    }

    public void setCornerRadius(float cornerRadiusTL, float cornerRadiusTR, float cornerRadiusBL, float cornerRadiusBR) {
        if (this.mBackgroundBlurDrawable == null) {
            Log.d(TAG, "BackgroundBlurDrawable is null return null by four", new Object[0]);
        } else {
            this.mBackgroundBlurDrawable.setCornerRadius(cornerRadiusTL, cornerRadiusTR, cornerRadiusBL, cornerRadiusBR);
        }
    }

    public void setColor(int color) {
        if (this.mBackgroundBlurDrawable == null) {
            Log.d(TAG, "BackgroundBlurDrawable is null return null", new Object[0]);
        } else {
            this.mBackgroundBlurDrawable.setColor(color);
        }
    }

    public void setBlurParams(OplusBlurParam params) {
        this.mBackgroundBlurDrawable.getWrapper().getExtImpl().setBlurParams(params);
    }
}
