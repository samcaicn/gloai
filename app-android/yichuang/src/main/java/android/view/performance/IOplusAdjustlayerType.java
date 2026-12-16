package android.view.performance;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusAdjustlayerType {
    public static final IOplusAdjustlayerType DEFAULT = new IOplusAdjustlayerType() { // from class: android.view.performance.IOplusAdjustlayerType.1
    };

    default void adjustImageViewLayerType(int width, int height) {
    }

    default boolean checkMutiTouchView() {
        return false;
    }

    default void adjustPendingLayertype(int layerType) {
    }
}
