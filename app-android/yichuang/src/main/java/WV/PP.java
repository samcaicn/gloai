package WV;

import android.view.textclassifier.SelectionEvent;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PP {
    public WindowAndroid a;
    public TextClassifier b;
    public QN c;

    public final void a() {
        TextClassifier textClassifier = this.b;
        if (textClassifier != null && !textClassifier.isDestroyed()) {
            this.b.destroy();
            this.b = null;
        }
    }

    public final void b(SelectionEvent selectionEvent) {
        this.b.onSelectionEvent(selectionEvent);
    }

    public final void c(String str, int i, int i2, PN pn) {
        TextClassification textClassification;
        if (this.b != null) {
            if (!this.c.b(i, str)) {
                a();
                return;
            }
            int[] iArr = new int[2];
            if (!this.c.a(i, str.length() + i, iArr)) {
                a();
                return;
            }
            if (pn != null && (textClassification = pn.g) != null) {
                b(SelectionEvent.createSelectionActionEvent(iArr[0], iArr[1], i2, textClassification));
            } else {
                b(SelectionEvent.createSelectionActionEvent(iArr[0], iArr[1], i2));
            }
            if (SelectionEvent.isTerminal(i2)) {
                a();
            }
        }
    }

    public final void d(String str, int i, PN pn) {
        TextClassification textClassification;
        TextSelection textSelection;
        if (this.b == null) {
            return;
        }
        if (!this.c.b(i, str)) {
            a();
            return;
        }
        int[] iArr = new int[2];
        if (!this.c.a(i, str.length() + i, iArr)) {
            a();
            return;
        }
        if (pn != null && (textSelection = pn.h) != null) {
            b(SelectionEvent.createSelectionModifiedEvent(iArr[0], iArr[1], textSelection));
        } else if (pn != null && (textClassification = pn.g) != null) {
            b(SelectionEvent.createSelectionModifiedEvent(iArr[0], iArr[1], textClassification));
        } else {
            b(SelectionEvent.createSelectionModifiedEvent(iArr[0], iArr[1]));
        }
    }
}
