package android.content.pm;

import android.os.Bundle;
import android.os.Parcel;
import com.oplus.dynamicframerate.OplusDynamicFrameRateConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IApplicationInfoExt {
    public static final String DARK_MODE_DATA_LIST = "dark_mode_list";
    public static final String RESOURCES_CACHE_LIST = "resources_cache_list";

    default void init(ApplicationInfo refApplicationInfo) {
    }

    default void init(ApplicationInfo refApplicationInfo, ApplicationInfo origin) {
    }

    default void init(ApplicationInfo refApplicationInfo, Parcel source) {
    }

    default String[] getSpecialNativeLibraryDirs() {
        return new String[0];
    }

    default int getPrivateFlags() {
        return 0;
    }

    default void setAppScale(float scale) {
    }

    default float getAppScale() {
        return 0.0f;
    }

    default void setNewAppScale(float scale) {
    }

    default float getNewAppScale() {
        return 0.0f;
    }

    default void setAppInvScale(float scale) {
    }

    default float getAppInvScale() {
        return 0.0f;
    }

    default int getOverrideDensity() {
        return 0;
    }

    default void setOverrideDensity(int newValue) {
    }

    default int getCompatDensity() {
        return 0;
    }

    default void setCompatDensity(int newValue) {
    }

    default void setOplusFreezeState(int state) {
    }

    default int getOplusFreezeState() {
        return 0;
    }

    default boolean firstCheckSupportLowResolution() {
        return false;
    }

    default boolean enableLowResolution() {
        return false;
    }

    default void setEnableLowResolution(boolean enable) {
    }

    default int getLaunchingDisplayId() {
        return 0;
    }

    default void setLaunchingDisplayId(int displayId) {
    }

    default void setCmpactModeFlag(int flag) {
    }

    default int getCompatModeFlag() {
        return 0;
    }

    default void setNormalModeFlag(int flag) {
    }

    default int getNormalModeFlag() {
        return 0;
    }

    default void writeToParcel(Parcel dest, int flags) {
    }

    default void setAutoLayoutExtraBundle(Bundle bundle) {
    }

    default Bundle getAutoLayoutExtraBundle() {
        return null;
    }

    default void setRGBNormalizeExtraBundle(Bundle bundle) {
    }

    default Bundle getRGBNormalizeExtraBundle() {
        return null;
    }

    default boolean isInScrollToTopWhiteList() {
        return false;
    }

    default void setIsInScrollToTopWhiteList(boolean isInWhiteList) {
    }

    default int isInAppHeapWhiteList() {
        return 0;
    }

    default void setIsInAppHeapWhiteList(int isInWhiteList) {
    }

    default boolean isNeedShowScrollToTopGuidePopup() {
        return false;
    }

    default void setIsNeedShowScrollToTopGuidePopup(boolean needShowGuidPopup) {
    }

    default int getTaskBarFlag() {
        return 0;
    }

    default void setTaskBarFlag(int flag) {
    }

    default void setResourcesManagerExtraBundle(Bundle bundle) {
    }

    default Bundle getResourcesManagerExtraBundle() {
        return null;
    }

    default void setViewDragExtraBundle(Bundle bundle) {
    }

    default Bundle getViewDragExtraBundle() {
        return null;
    }

    default void setScrollExtraBundle(Bundle bundle) {
    }

    default Bundle getScrollExtraBundle() {
        return null;
    }

    default void setDynamicFrameRateConfig(OplusDynamicFrameRateConfig.PackageItem packageItem) {
    }

    default OplusDynamicFrameRateConfig.PackageItem getDynamicFrameRateConfig() {
        return null;
    }
}
