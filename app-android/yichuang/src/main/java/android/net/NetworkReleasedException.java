package android.net;

import android.annotation.SystemApi;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class NetworkReleasedException extends Exception {
    public NetworkReleasedException() {
        super("The network was released and is no longer available");
    }
}
