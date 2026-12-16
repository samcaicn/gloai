package com.mediatek.boostfwk;

import android.os.SystemProperties;
import android.util.SparseArray;
import com.mediatek.boostfwk.identify.BaseIdentify;
import com.mediatek.boostfwk.identify.frame.FrameIdentify;
import com.mediatek.boostfwk.identify.ime.IMEIdentify;
import com.mediatek.boostfwk.identify.launch.LaunchIdentify;
import com.mediatek.boostfwk.identify.message.MsgIdentify;
import com.mediatek.boostfwk.identify.refreshrate.RefreshRateIdentify;
import com.mediatek.boostfwk.identify.scroll.ScrollIdentify;
import com.mediatek.boostfwk.identify.scroll.ScrollIdentifyFlip;
import com.mediatek.boostfwk.scenario.BasicScenario;
import com.mediatek.boostfwk.utils.LogUtil;
import com.mediatek.boostfwk.utils.Util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public final class BoostModuleDispatcher {
    private static final String PROJECT_INFO_PROPERTY_NAME = "ro.boot.prjname";
    private static final String PROJECT_NAME = SystemProperties.get(PROJECT_INFO_PROPERTY_NAME);
    private static final SparseArray<BaseIdentify> SCENARIO_DIENTIFY;
    private static final String TAG = "BoostModuleDispatcher";
    private static final boolean isFlip;
    private static BoostModuleDispatcher sInstance;
    private static Object sLock;

    static {
        isFlip = PROJECT_NAME.equals("22021") || PROJECT_NAME.equals("22221");
        sInstance = null;
        sLock = new Object();
        SCENARIO_DIENTIFY = new SparseArray<>();
    }

    public static BoostModuleDispatcher getInstance() {
        if (sInstance == null) {
            synchronized (sLock) {
                if (sInstance == null) {
                    sInstance = new BoostModuleDispatcher();
                }
            }
        }
        return sInstance;
    }

    public BoostModuleDispatcher() {
        rigisterScenarioCallback(1, isFlip ? ScrollIdentifyFlip.getInstance() : ScrollIdentify.getInstance());
        rigisterScenarioCallback(2, FrameIdentify.getInstance());
        rigisterScenarioCallback(3, LaunchIdentify.getInstance());
        rigisterScenarioCallback(5, IMEIdentify.getInstance());
        rigisterScenarioCallback(4, MsgIdentify.getInstance());
        rigisterScenarioCallback(6, RefreshRateIdentify.getInstance());
        rigisterScenarioCallback(7, RefreshRateIdentify.getInstance());
    }

    public void scenarioActionDispatcher(BasicScenario scenario) {
        if (scenario == null) {
            LogUtil.mLogw(TAG, "No scenario to dispatcher.");
            return;
        }
        int scenarioId = scenario.getScenario();
        BaseIdentify identify = SCENARIO_DIENTIFY.get(scenarioId);
        if (identify == null) {
            LogUtil.mLogw(TAG, "Not found identify scenario.");
        } else {
            if (identify.isMainThreadOnly() && !Util.isMainThread()) {
                return;
            }
            identify.dispatchScenario(scenario);
        }
    }

    public boolean rigisterScenarioCallback(int scenarioId, BaseIdentify baseIdentity) {
        if (baseIdentity != null) {
            SCENARIO_DIENTIFY.put(scenarioId, baseIdentity);
            return true;
        }
        return false;
    }
}
