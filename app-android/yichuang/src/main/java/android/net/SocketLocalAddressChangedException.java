package android.net;

import android.annotation.SystemApi;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class SocketLocalAddressChangedException extends Exception {
    public SocketLocalAddressChangedException() {
        super("The local address of the socket changed");
    }
}
