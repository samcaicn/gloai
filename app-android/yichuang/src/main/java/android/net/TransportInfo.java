package android.net;

import android.annotation.SystemApi;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface TransportInfo {
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    default TransportInfo makeCopy(long redactions) {
        return this;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    default long getApplicableRedactions() {
        return 0L;
    }
}
