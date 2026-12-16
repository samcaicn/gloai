package android.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBitmapExt {
    default boolean hasCalculatedColor() {
        return false;
    }

    default void setHasCalculatedColor(boolean isCalculatedColor) {
    }

    default boolean isAssetSource() {
        return false;
    }

    default void setIsAssetSource(boolean isAssetSource) {
    }

    default int getColorState() {
        return 0;
    }

    default void setColorState(int colorState) {
    }

    default boolean isCanvasBaseBitmap() {
        return false;
    }

    default void setIsCanvasBaseBitmap(boolean isCanvasBaseBitmap) {
    }

    default boolean isViewSrc() {
        return false;
    }

    default void setIsViewSrc(boolean isViewSrc) {
    }

    default boolean checkLM(byte[] hash, boolean getHash, int width, int height) {
        return false;
    }

    default long osenseSetSceneAction(int timeout, int mWidth, int mHeight) {
        return -1L;
    }

    default void osenseClrSceneAction(long request, int mWidth, int mHeight) {
    }

    default void compressStart() {
    }

    default void compressEnd(int width, int hight, int format, int quality) {
    }
}
