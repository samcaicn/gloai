package android.view.springscroll;

import android.common.IOplusCommonFeature;
import android.common.OplusFeatureList;
import android.content.pm.ApplicationInfo;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusScrollManager extends IOplusCommonFeature {
    public static final String BLACK_HOST = "webconfig_blackhost";
    public static final String BLACK_LIST = "webconfig_blacklist";
    public static final String CONTAINER = "webconfig_container";
    public static final String HIGH_LEVEL_CONFIG = "high_level_config";
    public static final String LEVEL = "webonfig_level";
    public static final String MODE = "config_mode";
    public static final int MODE_OVER_SCROLLER = 1;
    public static final int MODE_WEB_VIEW = 2;
    public static final String TYPE = "webconfig_type";
    public static final int UNSET = -1;
    public static final String VIEW = "webconfig_view";
    public static final String WHITE_LIST = "webconfig_whitelist";
    public static final String TAG = OplusScrollManager.class.getSimpleName();
    public static final IOplusScrollManager mDefault = new IOplusScrollManager() { // from class: android.view.springscroll.IOplusScrollManager.1
    };

    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusScrollManager;
    }

    default IOplusCommonFeature getDefault() {
        return mDefault;
    }

    default IOplusScrollManager getInstance() {
        return mDefault;
    }

    default void hookHandleBindApplication(ApplicationInfo appInfo) {
    }

    default boolean isOverScrollerEnableSpringScroll() {
        return false;
    }

    default boolean isWebViewEnableSpringScroll() {
        return false;
    }

    default String getHighLevelScrollConfig() {
        return null;
    }

    default int getWebConfigLevel() {
        return -1;
    }

    default int getWebConfigType() {
        return -1;
    }

    default String getWebConfigViewName() {
        return null;
    }

    default String getWebConfigContainerName() {
        return null;
    }

    default String getWebConfigBlackList() {
        return null;
    }

    default String getWebConfigWhiteList() {
        return null;
    }

    default String getWebConfigBlackHost() {
        return null;
    }

    default void markOnAddView(View view) {
    }

    default boolean onInterceptTouchEvent(ViewGroup viewGroup, MotionEvent ev) {
        return false;
    }
}
