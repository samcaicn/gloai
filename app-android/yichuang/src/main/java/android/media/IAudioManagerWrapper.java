package android.media;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface IAudioManagerWrapper {
    default IAudioManagerExt getExtImpl() {
        return new IAudioManagerExt() { // from class: android.media.IAudioManagerWrapper.1
        };
    }
}
