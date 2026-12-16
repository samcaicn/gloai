package android.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface ISurfaceViewWrapper {
    default SurfaceControl getBlastSurfaceControl() {
        return null;
    }

    default ISurfaceViewExt getExtImpl() {
        return new ISurfaceViewExt() { // from class: android.view.ISurfaceViewWrapper.1
        };
    }

    default void performDrawFinished() {
    }

    default void onDrawFinished() {
    }
}
