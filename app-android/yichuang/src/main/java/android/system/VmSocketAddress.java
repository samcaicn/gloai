package android.system;

import java.net.SocketAddress;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class VmSocketAddress extends SocketAddress {
    private int svmCid;
    private int svmPort;

    public VmSocketAddress(int svmPort, int svmCid) {
        this.svmPort = svmPort;
        this.svmCid = svmCid;
    }

    public int getSvmPort() {
        return this.svmPort;
    }

    public int getSvmCid() {
        return this.svmCid;
    }
}
