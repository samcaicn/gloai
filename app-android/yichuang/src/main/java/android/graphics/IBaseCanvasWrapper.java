package android.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBaseCanvasWrapper {
    default IBaseCanvasExt getExtImpl() {
        return new IBaseCanvasExt() { // from class: android.graphics.IBaseCanvasWrapper.1
        };
    }

    default void drawSmoothRoundRect(float left, float top, float right, float bottom, float rx, float ry, Paint paint, float weight) {
    }

    default void drawSmoothRoundRect(float left, float top, float right, float bottom, float rx, float ry, Paint paint) {
    }
}
