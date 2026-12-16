package android.net.connectivity.org.chromium.net.impl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ImplVersion {
    private static final int API_LEVEL = 26;
    private static final String CRONET_VERSION = "121.0.6167.71";
    private static final String LAST_CHANGE = "4b7cc55f9aca1fe017b847e8e10091161961ddab-refs/branch-heads/6167@{#1425}";

    private ImplVersion() {
    }

    public static String getCronetVersionWithLastChange() {
        return "121.0.6167.71@" + LAST_CHANGE.substring(0, 8);
    }

    public static int getApiLevel() {
        return 26;
    }

    public static String getCronetVersion() {
        return CRONET_VERSION;
    }

    public static String getLastChange() {
        return LAST_CHANGE;
    }
}
