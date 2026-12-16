package android.inputmethodservice;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface IInputMethodServiceWrapper {
    default IInputMethodServiceExt getExtImpl() {
        return new IInputMethodServiceExt() { // from class: android.inputmethodservice.IInputMethodServiceWrapper.1
        };
    }

    default void resetStateForNewConfiguration() {
    }
}
