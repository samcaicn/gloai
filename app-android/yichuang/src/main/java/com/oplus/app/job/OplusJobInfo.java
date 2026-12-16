package com.oplus.app.job;

import android.app.job.IJobInfoExt;
import android.app.job.JobInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusJobInfo {
    public static final int PROTECT_FORE_NET = 1;
    public static final int PROTECT_FORE_FRAME = 0;
    public static final int SCENE_MODE_VIDEO = 1;
    public static final int SCENE_MODE_VIDEO_CALL = 2;
    public static final int SCENE_MODE_GAME = 4;

    private OplusJobInfo() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Builder {
        private JobInfo.Builder mBuilder;

        public Builder(JobInfo.Builder builder) {
            this.mBuilder = null;
            if (builder == null) {
                return;
            }
            this.mBuilder = builder;
        }

        public void setRequiresBattIdle(boolean requiresBattIdle) {
            if (this.mBuilder == null) {
                return;
            }
            this.mBuilder.getWrapper().makeBuilderExt().setRequiresBattIdle(requiresBattIdle, 0);
        }

        public boolean getRequiresBattIdle() {
            IJobInfoExt.JobBuilderExt builderExt;
            return (this.mBuilder == null || (builderExt = this.mBuilder.getWrapper().getExtImpl()) == null || !builderExt.mRequiresBattIdle) ? false : true;
        }

        public void setExtraJob(boolean isExtraJob) {
            if (this.mBuilder == null) {
                return;
            }
            this.mBuilder.getWrapper().makeBuilderExt().mIsOplusJob = isExtraJob;
        }

        public boolean isExtraJob() {
            IJobInfoExt.JobBuilderExt builderExt;
            return (this.mBuilder == null || (builderExt = this.mBuilder.getWrapper().getExtImpl()) == null || !builderExt.mIsOplusJob) ? false : true;
        }

        public void setRequiresProtectFore(boolean requiresProtectFore) {
            if (this.mBuilder == null) {
                return;
            }
            this.mBuilder.getWrapper().makeBuilderExt().mRequiresProtectFore = requiresProtectFore;
        }

        public void setRequiresProtectFore(boolean requiresProtectFore, int protectForeType) {
            if (this.mBuilder == null) {
                return;
            }
            IJobInfoExt.JobBuilderExt builderExt = this.mBuilder.getWrapper().makeBuilderExt();
            builderExt.mRequiresProtectFore = requiresProtectFore;
            builderExt.mProtectForeType = protectForeType;
        }

        public boolean getRequiresProtectFore() {
            IJobInfoExt.JobBuilderExt builderExt;
            return (this.mBuilder == null || (builderExt = this.mBuilder.getWrapper().getExtImpl()) == null || !builderExt.mRequiresProtectFore) ? false : true;
        }

        public void setHasCpuConstraint(boolean hasCpuConstraint) {
            if (this.mBuilder == null) {
                return;
            }
            this.mBuilder.getWrapper().makeBuilderExt().mHasCpuConstraint = hasCpuConstraint;
        }

        public boolean getHasCpuConstraint() {
            IJobInfoExt.JobBuilderExt builderExt;
            return (this.mBuilder == null || (builderExt = this.mBuilder.getWrapper().getExtImpl()) == null || !builderExt.mHasCpuConstraint) ? false : true;
        }

        public void setExtraStr(String str) {
            if (this.mBuilder == null) {
                return;
            }
            this.mBuilder.getWrapper().makeBuilderExt().mOplusExtraStr = str;
        }

        public String getExtraStr() {
            IJobInfoExt.JobBuilderExt builderExt;
            if (this.mBuilder == null || (builderExt = this.mBuilder.getWrapper().getExtImpl()) == null) {
                return null;
            }
            return builderExt.mOplusExtraStr;
        }

        public void setHasTemperatureConstraint(boolean hasTemperatureConstraint) {
            if (this.mBuilder == null) {
                return;
            }
            this.mBuilder.getWrapper().makeBuilderExt().mHasTemperatureConstraint = hasTemperatureConstraint;
        }

        public boolean getHasTemperatureConstraint() {
            if (this.mBuilder == null) {
                return false;
            }
            IJobInfoExt.JobBuilderExt builderExt = this.mBuilder.getWrapper().getExtImpl();
            return (builderExt != null ? Boolean.valueOf(builderExt.mHasTemperatureConstraint) : null).booleanValue();
        }

        public void setRequiresProtectScene(boolean requiresProtectScene, int protectScene) {
            if (this.mBuilder == null) {
                return;
            }
            IJobInfoExt.JobBuilderExt builderExt = this.mBuilder.getWrapper().makeBuilderExt();
            builderExt.mHasProtectSceneConstraint = requiresProtectScene;
            builderExt.mProtectScene = protectScene;
        }

        public boolean getRequiresProtectScene() {
            if (this.mBuilder == null) {
                return false;
            }
            IJobInfoExt.JobBuilderExt builderExt = this.mBuilder.getWrapper().getExtImpl();
            return (builderExt != null ? Boolean.valueOf(builderExt.mHasProtectSceneConstraint) : null).booleanValue();
        }
    }
}
