package android.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface INotificationChannelWrapper {
    default INotificationChannelExt getExtImpl() {
        return new INotificationChannelExt() { // from class: android.app.INotificationChannelWrapper.1
        };
    }
}
