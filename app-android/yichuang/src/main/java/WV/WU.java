package WV;

import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import android.view.inputmethod.SurroundingText;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.function.IntConsumer;
import org.chromium.base.ThreadUtils;
import org.chromium.base.task.PostTask;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.gfx.mojom.Rect;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WU extends BaseInputConnection implements InputConnection {
    public static final UU l = new C1800rU("", new C1151hK(0, 0), new C1151hK(-1, -1), false, false);
    public final TU a;
    public final TU b;
    public final TU c;
    public final ImeAdapterImpl d;
    public final Handler e;
    public int f;
    public final LinkedBlockingQueue g;
    public int h;
    public C1800rU i;
    public int j;
    public boolean k;

    public WU(View view, ImeAdapterImpl imeAdapterImpl, Handler handler) {
        super(view, true);
        this.a = new TU(this, 1);
        this.b = new TU(this, 2);
        this.c = new TU(this, 3);
        this.g = new LinkedBlockingQueue();
        AbstractC2083vv.a();
        this.d = imeAdapterImpl;
        this.e = handler;
    }

    public static ExtractedText c(C1800rU c1800rU) {
        if (c1800rU == null) {
            return null;
        }
        ExtractedText extractedText = new ExtractedText();
        String str = c1800rU.a;
        extractedText.text = str;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        C1151hK c1151hK = c1800rU.b;
        extractedText.selectionStart = c1151hK.a;
        extractedText.selectionEnd = c1151hK.b;
        extractedText.flags = c1800rU.d ? 1 : 0;
        return extractedText;
    }

    public final void a() {
        if (this.e.getLooper() == Looper.myLooper()) {
        } else {
            throw new AssertionError();
        }
    }

    public final void b(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.appendCodePoint(i);
        this.d.k(sb.toString(), 1, true, 0);
        this.h = i2;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        a();
        a();
        this.f++;
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        return false;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        return false;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        return false;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        if (charSequence == null) {
            return false;
        }
        if (TextUtils.equals(charSequence, "\n")) {
            beginBatchEdit();
            commitText("", 1);
            PostTask.c(7, new TU(this, 5));
            endBatchEdit();
            return true;
        }
        PostTask.c(7, new VU(this, charSequence, i, 1));
        return true;
    }

    public final C1800rU d() {
        if (ThreadUtils.f()) {
            Log.w("cr_Ime", "InputConnection API is not called on IME thread. Returning cached result.");
            return this.i;
        }
        a();
        PostTask.c(7, this.b);
        a();
        boolean z = false;
        while (true) {
            try {
                C1800rU c1800rU = (C1800rU) this.g.take();
                c1800rU.getClass();
                if (c1800rU instanceof UU) {
                    return null;
                }
                if (c1800rU.e) {
                    if (z) {
                        e(c1800rU);
                    }
                    return c1800rU;
                }
                z = true;
            } catch (InterruptedException e) {
                e.printStackTrace();
                throw new AssertionError();
            }
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        PostTask.c(7, new RU(this, i, i2, 0));
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        PostTask.c(7, new RU(this, i, i2, 1));
        return true;
    }

    public final void e(C1800rU c1800rU) {
        if (c1800rU != null) {
            a();
            if (this.f != 0) {
                return;
            }
            if (this.k) {
                ExtractedText c = c(c1800rU);
                int i = this.j;
                ImeAdapterImpl imeAdapterImpl = this.d;
                ViewGroup viewGroup = imeAdapterImpl.g.b;
                InputMethodManager a = imeAdapterImpl.b.a();
                if (a != null) {
                    a.updateExtractedText(viewGroup, i, c);
                }
            }
            final C1151hK c1151hK = c1800rU.b;
            final C1151hK c1151hK2 = c1800rU.c;
            PostTask.c(7, new Runnable() { // from class: WV.NU
                @Override // java.lang.Runnable
                public final void run() {
                    WU wu = WU.this;
                    wu.getClass();
                    C1151hK c1151hK3 = c1151hK;
                    int i2 = c1151hK3.a;
                    int i3 = c1151hK3.b;
                    C1151hK c1151hK4 = c1151hK2;
                    int i4 = c1151hK4.a;
                    int i5 = c1151hK4.b;
                    ImeAdapterImpl imeAdapterImpl2 = wu.d;
                    ViewGroup viewGroup2 = imeAdapterImpl2.g.b;
                    InputMethodManager a2 = imeAdapterImpl2.b.a();
                    if (a2 == null) {
                        return;
                    }
                    a2.updateSelection(viewGroup2, i2, i3, i4, i5);
                }
            });
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        a();
        int i = this.f;
        if (i == 0) {
            return false;
        }
        int i2 = i - 1;
        this.f = i2;
        if (i2 == 0) {
            e(d());
        }
        if (this.f == 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        PostTask.c(7, this.c);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        C1800rU d = d();
        if (d != null) {
            return TextUtils.getCapsMode(d.a, d.b.a, i);
        }
        return 0;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        a();
        boolean z = true;
        int i2 = 0;
        if ((i & 1) <= 0) {
            z = false;
        }
        this.k = z;
        if (z) {
            if (extractedTextRequest != null) {
                i2 = extractedTextRequest.token;
            }
            this.j = i2;
        }
        return c(d());
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return this.e;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        C1151hK c1151hK;
        int i2;
        int i3;
        C1800rU d = d();
        if (d == null || (i2 = (c1151hK = d.b).a) == (i3 = c1151hK.b)) {
            return null;
        }
        return TextUtils.substring(d.a, i2, i3);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final SurroundingText getSurroundingText(int i, int i2, int i3) {
        C1800rU d = d();
        if (d == null) {
            return null;
        }
        C1151hK c1151hK = d.b;
        int max = Math.max(0, Math.min(i, c1151hK.a));
        String str = d.a;
        String substring = TextUtils.substring(str, c1151hK.a - max, c1151hK.b + Math.max(0, Math.min(i2, str.length() - c1151hK.b)));
        int i4 = c1151hK.b - (c1151hK.a - max);
        AbstractC1737qU.b();
        return AbstractC1737qU.a(max, i4, substring);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        C1800rU d = d();
        if (d == null) {
            return null;
        }
        String str = d.a;
        int length = str.length();
        C1151hK c1151hK = d.b;
        return TextUtils.substring(str, c1151hK.b, Math.min(str.length(), c1151hK.b + Math.max(0, Math.min(i, length - c1151hK.b))));
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        C1800rU d = d();
        if (d == null) {
            return null;
        }
        C1151hK c1151hK = d.b;
        return TextUtils.substring(d.a, Math.max(0, c1151hK.a - Math.max(0, Math.min(i, c1151hK.a))), c1151hK.a);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        PostTask.c(7, new QU(this, i, 1));
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        PostTask.c(7, new QU(this, i, 0));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, final Executor executor, final IntConsumer intConsumer) {
        final ER er;
        int granularity;
        String fallbackText;
        RectF deletionStartArea;
        RectF deletionEndArea;
        int granularity2;
        String fallbackText2;
        RectF selectionStartArea;
        RectF selectionEndArea;
        String fallbackText3;
        PointF joinOrSplitPoint;
        String fallbackText4;
        PointF startPoint;
        PointF endPoint;
        int granularity3;
        int i;
        String fallbackText5;
        RectF deletionArea;
        String fallbackText6;
        String textToInsert;
        PointF insertionPoint;
        int granularity4;
        int i2;
        String fallbackText7;
        RectF selectionArea;
        if (!C0395Pg.b.b("StylusRichGestures")) {
            return;
        }
        int i3 = 1;
        if (AbstractC2053vR.v(handwritingGesture)) {
            AbstractC2181xR.a(4);
            SelectGesture d = AbstractC2117wR.d(handwritingGesture);
            er = new ER();
            er.b = 4;
            granularity4 = d.getGranularity();
            if (granularity4 == 1) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            er.c = i2;
            fallbackText7 = d.getFallbackText();
            er.f = AbstractC2181xR.d(fallbackText7);
            selectionArea = d.getSelectionArea();
            Rect[] e = AbstractC2181xR.e(selectionArea);
            er.d = e[0];
            er.e = e[1];
        } else if (AbstractC2117wR.e(handwritingGesture)) {
            AbstractC2181xR.a(5);
            InsertGesture c = AbstractC2117wR.c(handwritingGesture);
            er = new ER();
            er.b = 1;
            er.c = 0;
            fallbackText6 = c.getFallbackText();
            er.f = AbstractC2181xR.d(fallbackText6);
            textToInsert = c.getTextToInsert();
            er.g = AbstractC2181xR.d(textToInsert);
            insertionPoint = c.getInsertionPoint();
            er.d = AbstractC2181xR.b(insertionPoint);
        } else if (AbstractC2117wR.f(handwritingGesture)) {
            AbstractC2181xR.a(6);
            DeleteGesture a = AbstractC2117wR.a(handwritingGesture);
            er = new ER();
            er.b = 0;
            granularity3 = a.getGranularity();
            if (granularity3 == 1) {
                i = 1;
            } else {
                i = 0;
            }
            er.c = i;
            fallbackText5 = a.getFallbackText();
            er.f = AbstractC2181xR.d(fallbackText5);
            deletionArea = a.getDeletionArea();
            Rect[] e2 = AbstractC2181xR.e(deletionArea);
            er.d = e2[0];
            er.e = e2[1];
        } else if (AbstractC2053vR.A(handwritingGesture)) {
            AbstractC2181xR.a(7);
            RemoveSpaceGesture m = AbstractC2053vR.m(handwritingGesture);
            er = new ER();
            er.b = 2;
            er.c = 0;
            fallbackText4 = m.getFallbackText();
            er.f = AbstractC2181xR.d(fallbackText4);
            startPoint = m.getStartPoint();
            er.d = AbstractC2181xR.b(startPoint);
            endPoint = m.getEndPoint();
            er.e = AbstractC2181xR.b(endPoint);
        } else if (AbstractC2053vR.B(handwritingGesture)) {
            AbstractC2181xR.a(8);
            JoinOrSplitGesture l2 = AbstractC2053vR.l(handwritingGesture);
            er = new ER();
            er.b = 3;
            er.c = 0;
            fallbackText3 = l2.getFallbackText();
            er.f = AbstractC2181xR.d(fallbackText3);
            joinOrSplitPoint = l2.getJoinOrSplitPoint();
            er.d = AbstractC2181xR.b(joinOrSplitPoint);
        } else if (AbstractC2053vR.C(handwritingGesture)) {
            AbstractC2181xR.a(9);
            SelectRangeGesture n = AbstractC2053vR.n(handwritingGesture);
            er = new ER();
            er.b = 4;
            granularity2 = n.getGranularity();
            if (granularity2 != 1) {
                i3 = 0;
            }
            er.c = i3;
            fallbackText2 = n.getFallbackText();
            er.f = AbstractC2181xR.d(fallbackText2);
            selectionStartArea = n.getSelectionStartArea();
            er.d = AbstractC2181xR.c(selectionStartArea);
            selectionEndArea = n.getSelectionEndArea();
            er.e = AbstractC2181xR.c(selectionEndArea);
        } else if (AbstractC2053vR.D(handwritingGesture)) {
            AbstractC2181xR.a(10);
            DeleteRangeGesture b = AbstractC2117wR.b(handwritingGesture);
            er = new ER();
            er.b = 0;
            granularity = b.getGranularity();
            if (granularity != 1) {
                i3 = 0;
            }
            er.c = i3;
            fallbackText = b.getFallbackText();
            er.f = AbstractC2181xR.d(fallbackText);
            deletionStartArea = b.getDeletionStartArea();
            er.d = AbstractC2181xR.c(deletionStartArea);
            deletionEndArea = b.getDeletionEndArea();
            er.e = AbstractC2181xR.c(deletionEndArea);
        } else {
            er = null;
        }
        if (er == null) {
            executor.execute(new Runnable() { // from class: WV.OU
                @Override // java.lang.Runnable
                public final void run() {
                    intConsumer.accept(2);
                }
            });
        } else {
            PostTask.c(8, new Runnable() { // from class: WV.PU
                @Override // java.lang.Runnable
                public final void run() {
                    WU wu = WU.this;
                    ER er2 = er;
                    TG tg = new TG(er2, executor, intConsumer);
                    ImeAdapterImpl imeAdapterImpl = wu.d;
                    SparseArray sparseArray = imeAdapterImpl.y;
                    int i4 = tg.a;
                    sparseArray.put(i4, tg);
                    int[] iArr = new int[2];
                    imeAdapterImpl.g.b.getLocationOnScreen(iArr);
                    Rect rect = er2.d;
                    int i5 = rect.b;
                    int i6 = iArr[0];
                    rect.b = i5 - i6;
                    int i7 = rect.c;
                    int i8 = iArr[1];
                    rect.c = i7 - i8;
                    Rect rect2 = er2.e;
                    if (rect2 != null) {
                        rect2.b -= i6;
                        rect2.c -= i8;
                    }
                    if (imeAdapterImpl.x == null) {
                        imeAdapterImpl.x = new C1508mv(imeAdapterImpl);
                    }
                    imeAdapterImpl.x.a(i4, er2);
                }
            });
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        PostTask.c(7, new TU(this, str, bundle));
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        PostTask.c(7, new QU(this, i, 2));
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        PostTask.c(7, new SU(this, keyEvent, 0));
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        PostTask.c(7, new RU(this, i, i2, 3));
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        if (charSequence == null) {
            return false;
        }
        PostTask.c(7, new VU(this, charSequence, i, 0));
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        PostTask.c(7, new RU(this, i, i2, 2));
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final void closeConnection() {
    }
}
