package android.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface AnrController {
    long getAnrDelayMillis(String str, int i);

    boolean onAnrDelayCompleted(String str, int i);

    void onAnrDelayStarted(String str, int i);
}
