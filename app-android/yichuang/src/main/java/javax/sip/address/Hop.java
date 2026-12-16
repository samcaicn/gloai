package javax.sip.address;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface Hop {
    String getHost();

    int getPort();

    String getTransport();

    boolean isURIRoute();

    void setURIRouteFlag();

    String toString();
}
