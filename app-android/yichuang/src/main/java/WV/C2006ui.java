package WV;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.TextAppearanceInfo;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.gfx.mojom.Rect;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ui, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2006ui {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public float e;
    public float f;
    public float g;
    public boolean h;
    public boolean i;
    public float j;
    public float k;
    public float l;
    public CursorAnchorInfo m;
    public C0410Pv n;
    public final Matrix o = new Matrix();
    public final int[] p = new int[2];
    public final CursorAnchorInfo.Builder q = new CursorAnchorInfo.Builder();
    public final C0644Yv r;
    public final C1508mv s;
    public final C1942ti t;

    public C2006ui(C0644Yv c0644Yv, C1508mv c1508mv, C1942ti c1942ti) {
        this.r = c0644Yv;
        this.s = c1508mv;
        this.t = c1942ti;
    }

    public static Rect[] a(float[] fArr) {
        int length = fArr.length / 4;
        Rect[] rectArr = new Rect[length];
        for (int i = 0; i < length; i++) {
            Rect rect = new Rect();
            rectArr[i] = rect;
            int i2 = i * 4;
            rect.b = Math.round(fArr[i2]);
            rectArr[i].c = Math.round(fArr[i2 + 1]);
            Rect rect2 = rectArr[i];
            int round = Math.round(fArr[i2 + 2]);
            Rect rect3 = rectArr[i];
            rect2.d = round - rect3.b;
            rect3.e = Math.round(fArr[i2 + 3]) - rectArr[i].c;
        }
        return rectArr;
    }

    public static boolean b(Rect[] rectArr, Rect[] rectArr2) {
        if (rectArr != null && rectArr.length == rectArr2.length) {
            for (int i = 0; i < rectArr.length; i++) {
                Rect rect = rectArr[i];
                int i2 = rect.b;
                Rect rect2 = rectArr2[i];
                if (i2 == rect2.b && rect.c == rect2.c && rect.d == rect2.d && rect.e == rect2.e) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean c(boolean z, boolean z2, View view) {
        boolean z3 = this.a;
        if (!z3) {
            return false;
        }
        if (this.c && !z2 && z3) {
            this.m = null;
        }
        this.c = z2;
        if (z) {
            this.b = true;
            d(view);
        }
        return true;
    }

    public final void d(View view) {
        EditorBoundsInfo.Builder editorBounds;
        EditorBoundsInfo.Builder handwritingBounds;
        EditorBoundsInfo build;
        TextAppearanceInfo.Builder textColor;
        TextAppearanceInfo build2;
        Rect[] rectArr;
        if (!this.d) {
            return;
        }
        if (this.m == null) {
            CursorAnchorInfo.Builder builder = this.q;
            builder.reset();
            ImeAdapterImpl imeAdapterImpl = this.s.a;
            String str = imeAdapterImpl.t;
            int i = imeAdapterImpl.r;
            int i2 = imeAdapterImpl.s;
            int i3 = imeAdapterImpl.u;
            int i4 = imeAdapterImpl.v;
            int i5 = 1;
            if (str != null && i3 >= 0 && i4 <= str.length()) {
                builder.setComposingText(i3, str.subSequence(i3, i4));
                C0410Pv c0410Pv = this.n;
                if (c0410Pv != null && (rectArr = c0410Pv.b) != null) {
                    int i6 = i3;
                    for (Rect rect : rectArr) {
                        int i7 = rect.b;
                        int i8 = rect.c;
                        this.q.addCharacterBounds(i6, i7, i8, i7 + rect.d, i8 + rect.e, 1);
                        i6++;
                    }
                }
            }
            builder.setSelectionRange(i, i2);
            Matrix matrix = this.o;
            float f = this.e;
            matrix.setScale(f, f);
            matrix.postTranslate(this.f, this.g);
            builder.setMatrix(matrix);
            if (this.h) {
                float f2 = this.j;
                float f3 = this.k;
                float f4 = this.l;
                if (!this.i) {
                    i5 = 2;
                }
                this.q.setInsertionMarkerLocation(f2, f3, f4, f4, i5);
            }
            C0410Pv c0410Pv2 = this.n;
            if (c0410Pv2 != null) {
                if (Build.VERSION.SDK_INT >= 34) {
                    Rect[] rectArr2 = c0410Pv2.e;
                    if (rectArr2 != null) {
                        for (Rect rect2 : rectArr2) {
                            builder.addVisibleLineBounds(rect2.b, rect2.c, r7 + rect2.d, r9 + rect2.e);
                        }
                    }
                    if (this.n.d.b != null) {
                        textColor = AbstractC1814ri.a().setTextColor(this.n.d.b.b);
                        build2 = textColor.build();
                        builder.setTextAppearanceInfo(build2);
                    }
                }
                C0725al c0725al = this.n.c;
                C1918tK c1918tK = c0725al.b;
                C1918tK c1918tK2 = c0725al.c;
                if (Build.VERSION.SDK_INT >= 33 && c1918tK != null && c1918tK2 != null) {
                    EditorBoundsInfo.Builder a = AbstractC1878si.a();
                    float f5 = c1918tK.b;
                    float f6 = c1918tK.c;
                    editorBounds = a.setEditorBounds(new RectF(f5, f6, c1918tK.d + f5, c1918tK.e + f6));
                    float f7 = c1918tK2.b;
                    float f8 = c1918tK2.c;
                    handwritingBounds = editorBounds.setHandwritingBounds(new RectF(f7, f8, c1918tK2.d + f7, c1918tK2.e + f8));
                    build = handwritingBounds.build();
                    builder.setEditorBoundsInfo(build);
                }
            }
            this.m = builder.build();
        }
        C0644Yv c0644Yv = this.r;
        if (c0644Yv != null) {
            CursorAnchorInfo cursorAnchorInfo = this.m;
            InputMethodManager a2 = c0644Yv.a();
            if (a2 != null) {
                a2.updateCursorAnchorInfo(view, cursorAnchorInfo);
            }
        }
        this.b = false;
    }
}
