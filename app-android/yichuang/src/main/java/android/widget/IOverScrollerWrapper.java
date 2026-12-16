package android.widget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IOverScrollerWrapper {
    default IOplusOverScrollerExt getExtImpl() {
        return new IOplusOverScrollerExt() { // from class: android.widget.IOverScrollerWrapper.1
        };
    }

    default int getMode() {
        return 0;
    }
}
