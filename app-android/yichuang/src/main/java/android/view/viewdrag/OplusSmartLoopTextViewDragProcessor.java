package android.view.viewdrag;

import android.content.ClipData;
import android.telephony.OplusTelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.viewdrag.OplusSmartLoopDragShadowBuilder;
import android.widget.ITextViewWrapper;
import android.widget.TextView;
import java.util.function.BiConsumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSmartLoopTextViewDragProcessor extends OplusSmartLoopDragProcessor {
    private static final String TAG = "OplusSmartLoopTextViewDragProcessor";

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000c, code lost:
    
        if ((r5.getDragType() & 1) != 0) goto L8;
     */
    @Override // android.view.viewdrag.OplusSmartLoopDragProcessor, android.view.viewdrag.IOplusViewDragProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isSupport(android.view.View r4, android.view.viewdrag.OplusViewDragManager.BaseDragConfig r5) {
        /*
            r3 = this;
            boolean r0 = r3.couldBeTextView(r4)
            if (r0 == 0) goto Lf
            int r0 = r5.getDragType()
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lf
            goto L10
        Lf:
            r1 = 0
        L10:
            r0 = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "For "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r2 = " isSupported "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "OplusSmartLoopTextViewDragProcessor"
            android.util.Log.d(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.view.viewdrag.OplusSmartLoopTextViewDragProcessor.isSupport(android.view.View, android.view.viewdrag.OplusViewDragManager$BaseDragConfig):boolean");
    }

    private boolean couldBeTextView(View view) {
        String className = view.getClass().getSimpleName();
        return (view instanceof TextView) || className.contains("extView");
    }

    @Override // android.view.viewdrag.OplusSmartLoopDragProcessor, android.view.viewdrag.IOplusViewDragProcessor
    public void processView(View view, MotionEvent ev, int bitmapConfig, float bitmapScale, BiConsumer<ClipData, View.DragShadowBuilder> dragTask) {
        try {
            CharSequence text = "";
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                text = ((ITextViewWrapper) textView.getWrapper()).getText();
            }
            if (TextUtils.isEmpty(text)) {
                text = view.getViewWrapper().getContentDescription();
            }
            if (TextUtils.isEmpty(text)) {
                text = getAccessibilityText(view);
            }
            if (TextUtils.isEmpty(text)) {
                Log.v(TAG, "this view has not text and has feature,so return");
                return;
            }
            Log.d(TAG, "processView " + view + " text is " + ((Object) text));
            ClipData clipData = ClipData.newPlainText(OplusTelephonyManager.BUNDLE_CONTENT, text);
            dragTask.accept(clipData, new OplusSmartLoopDragShadowBuilder.SmartLoopDragTextBuilder(text.toString()));
        } catch (Exception e) {
            Log.e(TAG, "Failed to processView " + view + " " + e.getMessage());
        }
    }

    private CharSequence getAccessibilityText(View view) {
        AccessibilityNodeInfo info = new AccessibilityNodeInfo();
        view.onInitializeAccessibilityNodeInfo(info);
        return TextUtils.isEmpty(info.getText()) ? info.getContentDescription() : info.getText();
    }
}
