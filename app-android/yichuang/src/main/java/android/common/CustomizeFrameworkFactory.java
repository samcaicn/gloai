package android.common;

import android.common.OplusFeatureList;
import android.convert.ICustomizeTransformHelper;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class CustomizeFrameworkFactory implements IOplusCommonFactory {
    private static final String TAG = "CustomizeFrameworkFactory";
    private static volatile CustomizeFrameworkFactory sInstance = null;

    public static CustomizeFrameworkFactory getInstance() {
        if (sInstance == null) {
            synchronized (CustomizeFrameworkFactory.class) {
                if (sInstance == null) {
                    sInstance = new CustomizeFrameworkFactory();
                }
            }
        }
        return sInstance;
    }

    @Override // android.common.IOplusCommonFactory
    public <T extends IOplusCommonFeature> T getFeature(T t, Object... objArr) {
        verityParams(t);
        if (!OplusFeatureManager.isSupport(t)) {
            return t;
        }
        switch (t.index()) {
            case ICustomizeTransformHelper:
                return (T) OplusFeatureManager.getTraceMonitor(getCustomizeTransformHelper());
            default:
                Log.i(TAG, "Unknow feature:" + t.index().name());
                return t;
        }
    }

    @Override // android.common.IOplusCommonFactory
    public boolean isValid(int index) {
        boolean validCustomize = index < OplusFeatureList.OplusIndex.EndCustomizeFrameworkFactory.ordinal() && index > OplusFeatureList.OplusIndex.StartCustomizeFrameworkFactory.ordinal();
        Log.i(TAG, "isValid = " + validCustomize + "index = " + index);
        return validCustomize;
    }

    public ICustomizeTransformHelper getCustomizeTransformHelper() {
        return CustomizeTransformHelper.getInstance();
    }
}
