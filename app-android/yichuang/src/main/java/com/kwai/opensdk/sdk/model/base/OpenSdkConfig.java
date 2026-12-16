package com.kwai.opensdk.sdk.model.base;

import android.os.Bundle;
import com.kwai.opensdk.sdk.constants.KwaiOpenSdkConstants;
import com.kwai.opensdk.sdk.utils.BundleUtil;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class OpenSdkConfig implements Serializable {
    private static final long serialVersionUID = 5705896069743590223L;
    private boolean isGoToMargetAppNotInstall;
    private boolean isGoToMargetAppVersionNotSupport;
    private boolean isSetClearTaskFlag;
    private boolean isSetNewTaskFlag;
    private boolean isShowDefaultLoading;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static final class Builder {
        private boolean isSetNewTaskFlag = false;
        private boolean isSetClearTaskFlag = false;
        private boolean isGoToMargetAppNotInstall = false;
        private boolean isGoToMargetAppVersionNotSupport = false;
        private boolean isShowDefaultLoading = false;

        public OpenSdkConfig build() {
            return new OpenSdkConfig(this);
        }

        public Builder setGoToMargetAppNotInstall(boolean z) {
            this.isGoToMargetAppNotInstall = z;
            return this;
        }

        public Builder setGoToMargetAppVersionNotSupport(boolean z) {
            this.isGoToMargetAppVersionNotSupport = z;
            return this;
        }

        public Builder setSetClearTaskFlag(boolean z) {
            this.isSetClearTaskFlag = z;
            return this;
        }

        public Builder setSetNewTaskFlag(boolean z) {
            this.isSetNewTaskFlag = z;
            return this;
        }

        public Builder setShowDefaultLoading(boolean z) {
            this.isShowDefaultLoading = z;
            return this;
        }
    }

    public void fromBundle(Bundle bundle) {
        this.isSetNewTaskFlag = BundleUtil.getBooleanExtra(bundle, KwaiOpenSdkConstants.BUNDLE_IS_SET_NEW_TASK_FLAG);
        this.isSetClearTaskFlag = BundleUtil.getBooleanExtra(bundle, KwaiOpenSdkConstants.BUNDLE_IS_SET_CLEAR_TASK_FLAG);
        this.isGoToMargetAppNotInstall = BundleUtil.getBooleanExtra(bundle, KwaiOpenSdkConstants.BUNDLE_IS_GOTO_MARGET_APP_NOT_INSTALL);
        this.isGoToMargetAppVersionNotSupport = BundleUtil.getBooleanExtra(bundle, KwaiOpenSdkConstants.BUNDLE_IS_GOTO_MARGET_APP_VERSION_NOT_SUPPORT);
        this.isShowDefaultLoading = BundleUtil.getBooleanExtra(bundle, KwaiOpenSdkConstants.BUNDLE_IS_SHOW_DEFAULT_LOADING);
    }

    public boolean isGoToMargetAppNotInstall() {
        return this.isGoToMargetAppNotInstall;
    }

    public boolean isGoToMargetAppVersionNotSupport() {
        return this.isGoToMargetAppVersionNotSupport;
    }

    public boolean isSetClearTaskFlag() {
        return this.isSetClearTaskFlag;
    }

    public boolean isSetNewTaskFlag() {
        return this.isSetNewTaskFlag;
    }

    public boolean isShowDefaultLoading() {
        return this.isShowDefaultLoading;
    }

    public void toBundle(Bundle bundle) {
        bundle.putBoolean(KwaiOpenSdkConstants.BUNDLE_IS_SET_NEW_TASK_FLAG, this.isSetNewTaskFlag);
        bundle.putBoolean(KwaiOpenSdkConstants.BUNDLE_IS_SET_CLEAR_TASK_FLAG, this.isSetClearTaskFlag);
        bundle.putBoolean(KwaiOpenSdkConstants.BUNDLE_IS_GOTO_MARGET_APP_NOT_INSTALL, this.isGoToMargetAppNotInstall);
        bundle.putBoolean(KwaiOpenSdkConstants.BUNDLE_IS_GOTO_MARGET_APP_VERSION_NOT_SUPPORT, this.isGoToMargetAppVersionNotSupport);
        bundle.putBoolean(KwaiOpenSdkConstants.BUNDLE_IS_SHOW_DEFAULT_LOADING, this.isShowDefaultLoading);
    }

    private OpenSdkConfig(Builder builder) {
        this.isSetNewTaskFlag = false;
        this.isSetClearTaskFlag = false;
        this.isGoToMargetAppNotInstall = false;
        this.isGoToMargetAppVersionNotSupport = false;
        this.isShowDefaultLoading = false;
        this.isSetNewTaskFlag = builder.isSetNewTaskFlag;
        this.isSetClearTaskFlag = builder.isSetClearTaskFlag;
        this.isGoToMargetAppNotInstall = builder.isGoToMargetAppNotInstall;
        this.isGoToMargetAppVersionNotSupport = builder.isGoToMargetAppVersionNotSupport;
        this.isShowDefaultLoading = builder.isShowDefaultLoading;
    }
}
