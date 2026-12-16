package android.net.connectivity.org.chromium.base;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface UnownedUserData {
    default void onDetachedFromHost(UnownedUserDataHost host) {
    }

    default boolean informOnDetachmentFromHost() {
        return true;
    }
}
