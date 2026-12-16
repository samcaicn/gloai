package android.widget;

import android.graphics.RenderNode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface ITextViewWrapper {
    default Editor getEditor() {
        return null;
    }

    default CharSequence getText() {
        return "";
    }

    default void setMultiNode(boolean multiNode) {
    }

    default void setTextAlpha(float textAlpha) {
    }

    default RenderNode setMultiNodeText(boolean multiNodeText) {
        return null;
    }

    default RenderNode setMultiNodeIcon(boolean multiNodeIcon) {
        return null;
    }
}
