package android.widget;

import android.content.Context;
import android.graphics.RenderNode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSuperTextHelper {
    public static void startInsertionActionMode(TextView textView) {
        Context context;
        if (textView != null && (context = textView.getContext()) != null) {
            context.enforceCallingOrSelfPermission("com.oplus.permission.safe.PROTECT", "SuperText Permission");
            Editor editor = ((ITextViewWrapper) textView.getWrapper()).getEditor();
            if (editor != null) {
                editor.startInsertionActionMode();
            }
        }
    }

    public static void setMultiNode(TextView textView, boolean multiNode) {
        ((ITextViewWrapper) textView.getWrapper()).setMultiNode(multiNode);
    }

    public static void setTextAlpha(TextView textView, float textAlpha) {
        ((ITextViewWrapper) textView.getWrapper()).setTextAlpha(textAlpha);
    }

    public static RenderNode setMultiNodeText(TextView textView, boolean multiNodeText) {
        return ((ITextViewWrapper) textView.getWrapper()).setMultiNodeText(multiNodeText);
    }

    public static RenderNode setMultiNodeIcon(TextView textView, boolean multiNodeIcon) {
        return ((ITextViewWrapper) textView.getWrapper()).setMultiNodeIcon(multiNodeIcon);
    }
}
