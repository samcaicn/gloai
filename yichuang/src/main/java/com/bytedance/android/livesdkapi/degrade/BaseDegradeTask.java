package com.bytedance.android.livesdkapi.degrade;

import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class BaseDegradeTask {
    public abstract boolean onRecoverAllFeatures(Map<String, String> map, IDegradeMonitor iDegradeMonitor);

    public abstract boolean onTriggerDegradeOne(int i, Map<String, String> map, IDegradeMonitor iDegradeMonitor);

    public abstract boolean onTriggerDegradeTwo(int i, Map<String, String> map, IDegradeMonitor iDegradeMonitor);

    public abstract boolean onTriggerLowPowerMode(int i, Map<String, String> map, IDegradeMonitor iDegradeMonitor);
}
