package sun.net;

import java.net.URL;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface ProgressMeteringPolicy {
    int getProgressUpdateThreshold();

    boolean shouldMeterInput(URL url, String str);
}
