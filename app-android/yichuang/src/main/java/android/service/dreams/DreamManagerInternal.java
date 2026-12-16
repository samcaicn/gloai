package android.service.dreams;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public abstract class DreamManagerInternal {
    public abstract boolean canStartDreaming(boolean z);

    public abstract boolean isDreaming();

    public abstract void registerDreamManagerStateListener(DreamManagerStateListener dreamManagerStateListener);

    public abstract void requestDream();

    public abstract void startDream(boolean z, String str);

    public abstract void stopDream(boolean z, String str);

    public abstract void unregisterDreamManagerStateListener(DreamManagerStateListener dreamManagerStateListener);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public interface DreamManagerStateListener {
        default void onKeepDreamingWhenUnpluggingChanged(boolean keepDreaming) {
        }

        default void onDreamingStarted() {
        }

        default void onDreamingStopped() {
        }
    }
}
