package com.mediatek.boostfwk.policy.refreshrate;

import android.app.Activity;
import android.content.Context;
import android.view.Display;
import android.view.ViewConfiguration;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import java.util.ArrayList;
import java.util.Comparator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class RefreshRateInfo {
    private static final int DEFAULT_MIN_SUPPORT_REFRESHRATE_NUMBER = 3;
    private static final int DEFAULT_MIN_SUPPORT_WHEN_FLING = 30;
    private static final int DEFAULT_MIN_SUPPORT_WHEN_FLING_WITH_VIDEO = 60;
    private static final int DEFAULT_SUPPORT_REFRESHRATE_NUMBER = 4;
    private static final int DEFAULT_TOUCH_SCROLL_VELOCITY_THRESHOLED = 150;
    private static final float INFLEXION_DEFAULT = 0.35f;
    private static final float INFLEXION_MSYNC = 0.26f;
    private static final String TAG = "M-ProMotion";
    private static final String USER_CONFIG_DEFAULT_VALUE = "-1";
    private String mCurrentActivityName;
    private float mInflextion;
    private float mMaximumVelocity;
    private String mPackageName;
    private ArrayList<Integer> mHardwareSupportedRefreshRate = new ArrayList<>();
    private ArrayList<Integer> mFlingSupportedRefreshRate = new ArrayList<>();
    private ArrayList<Float> mFlingRefreshRateChangeGap = new ArrayList<>();
    private ArrayList<Float> mFlingRefreshRateChangeTimeOffset = new ArrayList<>();
    private ArrayList<Float> mFlingRefreshRateVSyncTime = new ArrayList<>();
    private ArrayList<Float> mFlingVelocityThreshhold = new ArrayList<>();
    private boolean mIsDataInited = false;
    private boolean mIsSameActivity = false;
    private int mFlingSupportedRefreshRateSize = 0;
    private int mTouchScrollSpeedLow = -1;
    private int mVideoFloorRefreshRate = -1;
    private int mTouchScrollVelocityThreshold = -1;
    private int mCustomerConfig = -1;

    public RefreshRateInfo() {
        this.mInflextion = Config.isMSync3SmoothFlingEnabled() ? INFLEXION_MSYNC : INFLEXION_DEFAULT;
    }

    public void updateCurrentActivityName(Context activityContext) {
        Activity activity = (Activity) activityContext;
        String lastActivityName = this.mCurrentActivityName;
        this.mCurrentActivityName = activity.getLocalClassName();
        this.mIsSameActivity = this.mCurrentActivityName.equals(lastActivityName);
        LogUtil.mLogd(TAG, "mCurrentActivityName = " + this.mCurrentActivityName);
    }

    public boolean isSameActivity(Context activityContext) {
        return this.mIsSameActivity;
    }

    public void initPackageInfo(Context activityContext) {
        ViewConfiguration configuration = ViewConfiguration.get(activityContext);
        this.mMaximumVelocity = configuration.getScaledMaximumFlingVelocity();
        this.mPackageName = activityContext.getApplicationInfo().packageName;
    }

    public void initHardwareSupportRefreshRate(Context activityContext) {
        Display display = ((Activity) activityContext).getWindowManager().getDefaultDisplay();
        Display.Mode[] displayMode = display.getSupportedModes();
        for (Display.Mode mode : displayMode) {
            int refreshRate = (int) mode.getRefreshRate();
            if (!this.mHardwareSupportedRefreshRate.contains(Integer.valueOf(refreshRate))) {
                this.mHardwareSupportedRefreshRate.add(Integer.valueOf(refreshRate));
            }
        }
        this.mHardwareSupportedRefreshRate.sort(Comparator.reverseOrder());
        if (LogUtil.DEBUG) {
            LogUtil.mLogd(TAG, "mHardwareSupportedRefreshRate = " + this.mHardwareSupportedRefreshRate.toString());
        }
    }

    public boolean initMSync3SupportRefreshRate() {
        boolean isInitSuccess = false;
        String userConfigRefreshRate = Config.MSYNC3_FLING_SUPPORT_REFRESHRATE;
        String userConfigRefreshChangeGap = Config.MSYNC3_FLING_REFRESHRATE_CHANGE_GAP;
        String touchScrollVelocityThreshold = Config.MSYNC3_TOUCH_SCROLL_VELOCITY;
        if (LogUtil.DEBUG) {
            LogUtil.mLogd(TAG, "userConfigRefreshRate = " + userConfigRefreshRate + " userConfigRefreshChangeGap = " + userConfigRefreshChangeGap + " touchScrollVelocityThreshold = " + touchScrollVelocityThreshold);
        }
        if (!"-1".equals(userConfigRefreshRate) && !"-1".equals(userConfigRefreshChangeGap)) {
            String[] userConfigRefreshRates = userConfigRefreshRate.split(",");
            String[] userConfigRefreshChangeGaps = userConfigRefreshChangeGap.split(",");
            String[] touchScrollVelocityThresholds = touchScrollVelocityThreshold.split(",");
            if (userConfigRefreshRates.length < 3) {
                isInitSuccess = false;
            } else {
                for (String str : userConfigRefreshRates) {
                    this.mFlingSupportedRefreshRate.add(Integer.valueOf(str));
                }
                for (String str2 : userConfigRefreshChangeGaps) {
                    this.mFlingRefreshRateChangeGap.add(Float.valueOf(str2));
                }
                for (String str3 : touchScrollVelocityThresholds) {
                    this.mFlingVelocityThreshhold.add(Float.valueOf(str3));
                }
                isInitSuccess = true;
            }
            if (LogUtil.DEBUG) {
                LogUtil.mLogd(TAG, "Userconfig mMSyncSupportedRefreshRate = " + this.mFlingSupportedRefreshRate.toString() + " mFlingRefreshRateChangeGap = " + this.mFlingRefreshRateChangeGap.toString() + " isInitSuccess = " + isInitSuccess);
            }
        }
        this.mTouchScrollSpeedLow = Integer.valueOf(Config.MSYNC3_TOUCHSCROLL_REFRESHRATE_SPEED_LOW).intValue();
        this.mVideoFloorRefreshRate = Integer.valueOf(Config.MSYNC3_VIDEO_FLOOR_FPS).intValue();
        this.mCustomerConfig = Integer.valueOf(Config.MSYNC3_MSYNC3_CUSTOMERCONFIG).intValue();
        if (LogUtil.DEBUG) {
            LogUtil.mLogd(TAG, "Userconfig  = mTouchScrollSpeedLow = " + this.mTouchScrollSpeedLow + " mVideoFloorRefreshRate = " + this.mVideoFloorRefreshRate);
        }
        if (!isInitSuccess) {
            int totalSupportRefreshRateSize = this.mHardwareSupportedRefreshRate.size();
            if (totalSupportRefreshRateSize < 3) {
                isInitSuccess = false;
            } else if ((totalSupportRefreshRateSize == 3 || totalSupportRefreshRateSize == 4) && this.mHardwareSupportedRefreshRate.get(totalSupportRefreshRateSize - 1).intValue() >= DEFAULT_MIN_SUPPORT_WHEN_FLING) {
                this.mFlingSupportedRefreshRate.addAll(this.mHardwareSupportedRefreshRate);
                for (int i = 0; i < totalSupportRefreshRateSize; i++) {
                    this.mFlingRefreshRateChangeGap.add(Float.valueOf(1.83f));
                }
                isInitSuccess = true;
            } else if (totalSupportRefreshRateSize > 4) {
                for (int i2 = 0; i2 < 4; i2++) {
                    this.mFlingSupportedRefreshRate.add(this.mHardwareSupportedRefreshRate.get(i2));
                    this.mFlingRefreshRateChangeGap.add(Float.valueOf(1.83f));
                }
                isInitSuccess = true;
            }
        }
        if (isInitSuccess) {
            this.mFlingSupportedRefreshRateSize = this.mFlingSupportedRefreshRate.size();
            for (int i3 = 0; i3 < this.mFlingSupportedRefreshRateSize - 1; i3++) {
                float currentRefreshRateVsyncIntervalMS = (1.0f / Float.valueOf(this.mFlingSupportedRefreshRate.get(i3).intValue()).floatValue()) * 1000.0f;
                float nextLevelRefreshRateVsyncIntervalMS = (1.0f / Float.valueOf(this.mFlingSupportedRefreshRate.get(i3 + 1).intValue()).floatValue()) * 1000.0f;
                this.mFlingRefreshRateChangeTimeOffset.add(Float.valueOf(nextLevelRefreshRateVsyncIntervalMS - currentRefreshRateVsyncIntervalMS));
                this.mFlingRefreshRateVSyncTime.add(Float.valueOf(currentRefreshRateVsyncIntervalMS));
            }
            this.mFlingRefreshRateVSyncTime.add(Float.valueOf((1.0f / Float.valueOf(this.mFlingSupportedRefreshRate.get(this.mFlingSupportedRefreshRateSize - 1).intValue()).floatValue()) * 1000.0f));
        }
        if (LogUtil.DEBUG) {
            LogUtil.mLogd(TAG, "SupportedRefreshRate = " + this.mFlingSupportedRefreshRate.toString() + " mFlingChangeGap = " + this.mFlingRefreshRateChangeGap.toString() + " mFlingChangeTimeOffset = " + this.mFlingRefreshRateChangeTimeOffset.toString() + " mFlingRefreshRateVSyncTime = " + this.mFlingRefreshRateVSyncTime.toString() + " mFlingRefreshRateSpeed = " + this.mFlingVelocityThreshhold.toString() + " isInitSuccess = " + isInitSuccess);
        }
        return isInitSuccess;
    }

    public float getMaximumVelocity() {
        return this.mMaximumVelocity;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public String getCurrentActivityName() {
        return this.mCurrentActivityName;
    }

    public ArrayList getFlingSupportedRefreshRate() {
        return this.mFlingSupportedRefreshRate;
    }

    public ArrayList getFlingRefreshRateChangeGap() {
        return this.mFlingRefreshRateChangeGap;
    }

    public ArrayList getFlingRefreshRateTimeOffset() {
        return this.mFlingRefreshRateChangeTimeOffset;
    }

    public ArrayList getFlingRefreshRateVSyncTime() {
        return this.mFlingRefreshRateVSyncTime;
    }

    public ArrayList getFlingVelocityThreshhold() {
        return this.mFlingVelocityThreshhold;
    }

    public int getMaxFlingSupportedRefreshRate() {
        if (this.mFlingSupportedRefreshRate.size() < 3) {
            return -1;
        }
        return this.mFlingSupportedRefreshRate.get(0).intValue();
    }

    public int getSlowScrollRefreshRate() {
        if (this.mFlingSupportedRefreshRate.size() < 3) {
            return -1;
        }
        return this.mTouchScrollSpeedLow != -1 ? this.mTouchScrollSpeedLow : this.mFlingSupportedRefreshRate.get(1).intValue();
    }

    public int getVideoFloorRefreshRate() {
        return this.mVideoFloorRefreshRate != -1 ? this.mVideoFloorRefreshRate : DEFAULT_MIN_SUPPORT_WHEN_FLING_WITH_VIDEO;
    }

    public int getFlingSupportedRefreshRateCount() {
        return this.mFlingSupportedRefreshRateSize;
    }

    public int getTouchScrollVelocityThreshold() {
        return this.mTouchScrollVelocityThreshold != -1 ? this.mTouchScrollVelocityThreshold : DEFAULT_TOUCH_SCROLL_VELOCITY_THRESHOLED;
    }

    public int getCustomerFlingPolicyIndex() {
        return this.mCustomerConfig;
    }

    public boolean getIsCustomerFlingPolicy() {
        return this.mCustomerConfig != -1;
    }

    public boolean getIsDataInited() {
        return this.mIsDataInited;
    }

    public float getInflextion() {
        return this.mInflextion;
    }
}
