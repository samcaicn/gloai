package android.view;

import android.graphics.Paint;
import android.graphics.RenderNode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IViewWrapper {
    default int computeVerticalScrollRange() {
        return 0;
    }

    default int computeVerticalScrollOffset() {
        return 0;
    }

    default int computeVerticalScrollExtent() {
        return 0;
    }

    default int computeHorizontalScrollRange() {
        return 0;
    }

    default int computeHorizontalScrollOffset() {
        return 0;
    }

    default int computeHorizontalScrollExtent() {
        return 0;
    }

    default IViewExt getViewExt() {
        return null;
    }

    default int getScrollX() {
        return 0;
    }

    default void setScrollX(int scrollX) {
    }

    default int getScrollY() {
        return 0;
    }

    default void setScrollY(int scrollY) {
    }

    default RenderNode getRenderNode() {
        return null;
    }

    default ViewParent getParent() {
        return null;
    }

    default Paint getLayerPaint() {
        return null;
    }

    default boolean canReceivePointerEvents() {
        return false;
    }

    default boolean setFrame(int left, int top, int right, int bottom) {
        return false;
    }

    default void damageInParent() {
    }

    default CharSequence getContentDescription() {
        return "";
    }

    default void setDragBitmapPathToAttachInfo(String dragBitmapPath) {
    }

    default boolean isSkipDraw() {
        return false;
    }
}
