package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.net.impl.CronetLogger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class NoOpLogger extends CronetLogger {
    @Override // android.net.connectivity.org.chromium.net.impl.CronetLogger
    public void logCronetEngineCreation(int cronetEngineId, CronetLogger.CronetEngineBuilderInfo engineBuilderInfo, CronetLogger.CronetVersion version, CronetLogger.CronetSource source) {
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetLogger
    public void logCronetTrafficInfo(int cronetEngineId, CronetLogger.CronetTrafficInfo trafficInfo) {
    }
}
