package android.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusINotificationExtImpl implements INotificationExt {
    public OplusINotificationExtImpl(Object base) {
    }

    public boolean isTotalCustom(Notification notification) {
        return notification.extras.getBoolean("oplus_total_custom_layout", false);
    }
}
