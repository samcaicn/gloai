package com.bytedance.ttnet.cronet;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CronetDataStorageAccess extends Observable {
    public static final String REGION_SOURCE = "region_source";
    public static final String STORE_IDC = "store_idc";
    public static final String STORE_REGION = "store_region";
    private static final String TAG = "CronetDataStorageAccess";
    private static volatile CronetDataStorageAccess sInstance = null;
    private static volatile String sRegionSource = "";
    private static volatile String sUserIdc = "";
    private static volatile String sUserRegion = "";

    public static String getRegionSource() {
        return sRegionSource;
    }

    public static String getUserIdc() {
        return sUserIdc;
    }

    public static String getUserRegion() {
        return sUserRegion;
    }

    public static CronetDataStorageAccess inst() {
        if (sInstance == null) {
            synchronized (CronetDataStorageAccess.class) {
                if (sInstance == null) {
                    sInstance = new CronetDataStorageAccess();
                }
            }
        }
        return sInstance;
    }

    private void notifyCronetDataObservers(Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        setChanged();
        notifyObservers(map2);
    }

    public void onStoreIdcChanged(String str, String str2, String str3) {
        Logger.d(TAG, "onStoreIdcChanged idc: " + str + " region: " + str2 + " source: " + str3);
        sUserIdc = str;
        sUserRegion = str2;
        sRegionSource = str3;
        HashMap hashMap = new HashMap();
        hashMap.put(STORE_IDC, str);
        hashMap.put(STORE_REGION, str2);
        hashMap.put(REGION_SOURCE, str3);
        notifyCronetDataObservers(hashMap);
    }
}
