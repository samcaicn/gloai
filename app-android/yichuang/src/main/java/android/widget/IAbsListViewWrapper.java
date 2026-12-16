package android.widget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IAbsListViewWrapper {
    default IAbsListviewExt getExtImpl() {
        return new IAbsListviewExt() { // from class: android.widget.IAbsListViewWrapper.1
        };
    }

    default Runnable getFlingRunnable() {
        return null;
    }

    default void setFlingRunnable() {
    }

    default void startSpringback() {
    }

    default OverScroller getOverScroller() {
        return null;
    }
}
