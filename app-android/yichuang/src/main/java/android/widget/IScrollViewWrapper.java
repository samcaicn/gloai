package android.widget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IScrollViewWrapper {
    default IOplusScrollViewExt getExtImpl() {
        return new IOplusScrollViewExt() { // from class: android.widget.IScrollViewWrapper.1
        };
    }

    default OverScroller getOverScroller() {
        return null;
    }
}
