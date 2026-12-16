package android.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface INotificationManagerExt {
    default void fixTotalCustom(Notification notification) {
    }

    default String formatReason(String pkg, String reason) {
        return reason;
    }

    default boolean isUseAppIcon(String packageName) {
        return false;
    }
}
