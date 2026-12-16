package android.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IWindowWrapper {
    default IWindowExt getExtImpl() {
        return new IWindowExt() { // from class: android.view.IWindowWrapper.1
        };
    }

    default boolean isSetCloseOnTouchOutside() {
        return false;
    }

    default void setCloseOnTouchOutside(boolean closeOnTouchOutside) {
    }
}
