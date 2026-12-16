package android.content.res;

import android.common.OplusFeatureCache;
import android.view.autolayout.IOplusAutoLayoutManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ConfigurationExtImpl implements IConfigurationExt {
    private IOplusAutoLayoutManager mAutoLayoutManager;
    private Configuration mConfiguration;

    public ConfigurationExtImpl(Object configImpl) {
        this.mAutoLayoutManager = null;
        this.mConfiguration = (Configuration) configImpl;
        this.mAutoLayoutManager = (IOplusAutoLayoutManager) OplusFeatureCache.getOrCreate(IOplusAutoLayoutManager.mDefault, new Object[0]);
    }

    public void hookSetTo(Configuration configuration) {
        getAutoLayoutManager().setTo(configuration);
    }

    public void hookUpdateFrom(Configuration configuration) {
        getAutoLayoutManager().updateFrom(configuration);
    }

    private IOplusAutoLayoutManager getAutoLayoutManager() {
        return this.mAutoLayoutManager;
    }

    public void setMultiWindowConfigTo(Configuration other) {
        if (other == null) {
            return;
        }
        this.mConfiguration.orientation = other.orientation;
        this.mConfiguration.screenLayout = other.screenLayout;
        this.mConfiguration.screenWidthDp = other.screenWidthDp;
        this.mConfiguration.screenHeightDp = other.screenHeightDp;
        this.mConfiguration.smallestScreenWidthDp = other.smallestScreenWidthDp;
        this.mConfiguration.densityDpi = other.densityDpi;
        this.mConfiguration.compatScreenWidthDp = other.compatScreenWidthDp;
        this.mConfiguration.compatScreenHeightDp = other.compatScreenHeightDp;
        this.mConfiguration.compatSmallestScreenWidthDp = other.compatSmallestScreenWidthDp;
        this.mConfiguration.windowConfiguration.setTo(other.windowConfiguration);
        this.mConfiguration.getOplusExtraConfiguration().setTo(other.getOplusExtraConfiguration());
    }
}
