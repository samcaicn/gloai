package android.view.viewcache;

import android.content.ComponentName;
import android.content.Context;
import android.os.SystemProperties;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.content.OplusFeatures;
import com.oplus.view.OplusViewCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusViewCacheManager implements IOplusViewCacheManager {
    private static final String TAG = "OplusViewCacheManager";
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static boolean sSupportViewCacheFeature = OplusFeatureConfigManager.getInstance().hasFeature(OplusFeatures.ReadonlyFeature.FEATURE_VIEW_INFLATE_SETTINGS_SCENE);
    private final ArrayList<String> mViewCacheComponentName = new ArrayList<>();
    private final SparseArray<List<View>> mViewCache = new SparseArray<>();
    private volatile OplusViewCache.OnActivityAttachedListener mListener = null;
    private boolean mSupportViewCacheCurrentActivity = false;

    @Override // android.view.viewcache.IOplusViewCacheManager
    public void init(Context context) {
        this.mViewCacheComponentName.add("com.android.settings/com.android.settings.Settings");
        this.mViewCacheComponentName.add("com.oplus.wirelesssettings/com.android.settings.SettingsActivity");
        this.mViewCacheComponentName.add("com.android.phone/com.android.simsettings.activity.OplusSimSettingsActivity");
        this.mViewCacheComponentName.add("com.oplus.wallpapers/com.oplus.wallpapers.personal.PersonalActivity");
        this.mViewCacheComponentName.add("com.oplus.sos/com.oplus.sos.ui.SOSHelperSettingActivity");
        this.mViewCacheComponentName.add("com.coloros.digitalwellbeing/com.coloros.digitalwellbeing.ui.activity.PhoneUseTimeActivity");
        this.mViewCacheComponentName.add("com.oplus.securitypermission/com.oplusos.securitypermission.privacy.PrivacySettingsDashboardActivity");
        this.mViewCacheComponentName.add("com.oplus.battery/com.oplus.powermanager.fuelgaue.PowerConsumptionActivity");
        this.mViewCacheComponentName.add("com.oplus.notificationmanager/com.oplus.notificationmanager.NotificationCenterActivity");
    }

    @Override // android.view.viewcache.IOplusViewCacheManager
    public void setListener(OplusViewCache.OnActivityAttachedListener listener) {
        this.mListener = listener;
    }

    @Override // android.view.viewcache.IOplusViewCacheManager
    public void onActivityAttached(Context context, ComponentName componentName) {
        this.mSupportViewCacheCurrentActivity = componentName != null && this.mViewCacheComponentName.contains(componentName.flattenToString());
        if (DEBUG) {
            Log.w(TAG, "preLoad isEnable: " + isEnable() + " mSupportViewCacheCurrentActivity: " + this.mSupportViewCacheCurrentActivity);
        }
        if (isEnable() && this.mListener != null) {
            this.mListener.onAttach(context, componentName);
        }
    }

    @Override // android.view.viewcache.IOplusViewCacheManager
    public boolean isEnable() {
        return sSupportViewCacheFeature && this.mSupportViewCacheCurrentActivity;
    }

    @Override // android.view.viewcache.IOplusViewCacheManager
    public void put(int layoutId, View view) {
        synchronized (this.mViewCache) {
            if (isEnable()) {
                List<View> viewList = this.mViewCache.get(layoutId);
                if (viewList == null) {
                    viewList = new ArrayList();
                    this.mViewCache.put(layoutId, viewList);
                }
                viewList.add(view);
                if (DEBUG) {
                    Log.d(TAG, "put " + layoutId + "  " + viewList.size());
                }
            }
        }
    }

    @Override // android.view.viewcache.IOplusViewCacheManager
    public View get(int layoutId) {
        synchronized (this.mViewCache) {
            if (!isEnable()) {
                return null;
            }
            List<View> viewList = this.mViewCache.get(layoutId);
            if (viewList != null && !viewList.isEmpty()) {
                if (DEBUG) {
                    Log.d(TAG, "get " + layoutId + "  " + viewList.size());
                }
                return viewList.remove(0);
            }
            return null;
        }
    }

    @Override // android.view.viewcache.IOplusViewCacheManager
    public void clear() {
        synchronized (this.mViewCache) {
            if (DEBUG) {
                Log.d(TAG, "clear ");
            }
            this.mViewCache.clear();
        }
        this.mListener = null;
    }
}
