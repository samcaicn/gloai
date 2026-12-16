package android.content;

import android.os.OplusThermalState;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class OplusBatteryStatsInternal {
    public abstract void noteScreenBrightnessModeChangedImpl(boolean z);

    public abstract void setThermalConfigImpl();

    public abstract void setThermalStateImpl(OplusThermalState oplusThermalState);
}
