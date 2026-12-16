package android.net;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkWrapper {
    public static Network copyNetwork(Network that) {
        return new Network(that);
    }

    public static Network copyNetwork(int netId) {
        return new Network(netId);
    }

    public static int getNetId(Network network) {
        return network.getNetId();
    }
}
