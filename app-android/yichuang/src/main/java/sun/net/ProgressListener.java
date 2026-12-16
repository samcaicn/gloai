package sun.net;

import java.util.EventListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface ProgressListener extends EventListener {
    void progressFinish(ProgressEvent progressEvent);

    void progressStart(ProgressEvent progressEvent);

    void progressUpdate(ProgressEvent progressEvent);
}
