package android.speech;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface ModelDownloadListener {
    void onError(int i);

    void onProgress(int i);

    void onScheduled();

    void onSuccess();
}
