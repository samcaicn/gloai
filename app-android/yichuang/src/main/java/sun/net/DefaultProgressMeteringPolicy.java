package sun.net;

import java.net.URL;

/* compiled from: ProgressMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class DefaultProgressMeteringPolicy implements ProgressMeteringPolicy {
    @Override // sun.net.ProgressMeteringPolicy
    public boolean shouldMeterInput(URL url, String method) {
        return false;
    }

    @Override // sun.net.ProgressMeteringPolicy
    public int getProgressUpdateThreshold() {
        return 8192;
    }
}
