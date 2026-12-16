package android.telephony.satellite;

import android.annotation.SystemApi;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class EnableRequestAttributes {
    private boolean mIsDemoMode;
    private boolean mIsEmergencyMode;
    private boolean mIsEnabled;

    private EnableRequestAttributes(Builder builder) {
        this.mIsEnabled = builder.mIsEnabled;
        this.mIsDemoMode = builder.mIsDemoMode;
        this.mIsEmergencyMode = builder.mIsEmergencyMode;
    }

    public boolean isEnabled() {
        return this.mIsEnabled;
    }

    public boolean isDemoMode() {
        return this.mIsDemoMode;
    }

    public boolean isEmergencyMode() {
        return this.mIsEmergencyMode;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public static final class Builder {
        private boolean mIsDemoMode = false;
        private boolean mIsEmergencyMode = false;
        private boolean mIsEnabled;

        public Builder(boolean isEnabled) {
            this.mIsEnabled = isEnabled;
        }

        public Builder setDemoMode(boolean isDemoMode) {
            if (this.mIsEnabled) {
                this.mIsDemoMode = isDemoMode;
            }
            return this;
        }

        public Builder setEmergencyMode(boolean isEmergencyMode) {
            if (this.mIsEnabled) {
                this.mIsEmergencyMode = isEmergencyMode;
            }
            return this;
        }

        public EnableRequestAttributes build() {
            return new EnableRequestAttributes(this);
        }
    }
}
