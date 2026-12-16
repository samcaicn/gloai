package android.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RenderNode;
import android.graphics.Typeface;
import android.view.inputmethod.CursorAnchorInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface ITextViewExt {
    default void init(Context context) {
    }

    default boolean getClipboardStatus() {
        return true;
    }

    default int getTypefaceIndex(int originIndex, int oplusIndex) {
        return originIndex;
    }

    default void replaceFakeBoldToMedium(TextView textView, Typeface typeface, int style) {
        textView.setTypeface(typeface, style);
    }

    default Typeface flipTypeface(Typeface typeface, Paint paint) {
        return typeface;
    }

    default void setMultiNode(boolean multiNode) {
    }

    default void setTextAlpha(float alpha) {
    }

    default RenderNode setMultiNodeText(boolean multiNodeText) {
        return null;
    }

    default RenderNode setMultiNodeIcon(boolean multiNodeIcon) {
        return null;
    }

    default Canvas beginRecordText(Canvas canvas) {
        return canvas;
    }

    default Canvas endRecordText(Canvas canvas) {
        return canvas;
    }

    default Canvas beginRecordIcon(Canvas canvas) {
        return canvas;
    }

    default Canvas endRecordIcon(Canvas canvas) {
        return canvas;
    }

    default int updateColorByAlpha(Canvas canvas, int color) {
        return color;
    }

    default void setInsertionMarkerLocation(CursorAnchorInfo.Builder builder, float insertionMarkerX, float insertionMarkerTop, float insertionMarkerBaseline, float insertionMarkerBottom, int insertionMarkerFlags) {
        builder.setInsertionMarkerLocation(insertionMarkerX, insertionMarkerTop, insertionMarkerBaseline, insertionMarkerBottom, insertionMarkerFlags);
    }
}
