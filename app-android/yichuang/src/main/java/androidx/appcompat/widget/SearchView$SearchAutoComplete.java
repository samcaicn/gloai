package androidx.appcompat.widget;

import WV.AbstractC0810c3;
import WV.C1069g3;
import WV.C1242il;
import WV.C1434ll;
import WV.RunnableC2113wN;
import WV.T2;
import WV.W2;
import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class SearchView$SearchAutoComplete extends AutoCompleteTextView {
    public static final int[] g = {R.attr.popupBackground};
    public final T2 a;
    public final C1069g3 b;
    public final W2 c;
    public int d;
    public boolean e;
    public final RunnableC2113wN f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SearchView$SearchAutoComplete(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            int r0 = WV.SJ.h
            WV.AbstractC1418lV.a(r5)
            r4.<init>(r5, r6, r0)
            android.content.Context r5 = r4.getContext()
            WV.AbstractC2248yU.a(r5, r4)
            android.content.Context r5 = r4.getContext()
            int[] r1 = androidx.appcompat.widget.SearchView$SearchAutoComplete.g
            WV.oV r5 = WV.C1610oV.d(r5, r6, r1, r0)
            android.content.res.TypedArray r1 = r5.b
            r2 = 0
            boolean r1 = r1.hasValue(r2)
            if (r1 == 0) goto L29
            android.graphics.drawable.Drawable r1 = r5.b(r2)
            r4.setDropDownBackgroundDrawable(r1)
        L29:
            r5.e()
            WV.T2 r5 = new WV.T2
            r5.<init>(r4)
            r4.a = r5
            r5.b(r6, r0)
            WV.g3 r5 = new WV.g3
            r5.<init>(r4)
            r4.b = r5
            r5.e(r6, r0)
            r5.b()
            WV.W2 r5 = new WV.W2
            r5.<init>(r4)
            r4.c = r5
            android.content.Context r1 = r4.getContext()
            int[] r3 = WV.AbstractC0892dK.o
            android.content.res.TypedArray r6 = r1.obtainStyledAttributes(r6, r3, r0, r2)
            r0 = 14
            boolean r1 = r6.hasValue(r0)     // Catch: java.lang.Throwable -> L62
            r2 = 1
            if (r1 == 0) goto L64
            boolean r2 = r6.getBoolean(r0, r2)     // Catch: java.lang.Throwable -> L62
            goto L64
        L62:
            r4 = move-exception
            goto Lb5
        L64:
            r6.recycle()
            WV.il r6 = r5.a
            WV.vl r6 = r6.b
            boolean r0 = r6.b
            if (r0 == r2) goto L79
            r0 = 0
            r6.b = r2
            if (r2 != 0) goto L75
            goto L79
        L75:
            WV.AbstractC1178hl.a()
            throw r0
        L79:
            android.text.method.KeyListener r6 = r4.getKeyListener()
            boolean r0 = r6 instanceof android.text.method.NumberKeyListener
            if (r0 != 0) goto La7
            boolean r0 = super.isFocusable()
            boolean r1 = super.isClickable()
            boolean r2 = super.isLongClickable()
            int r3 = super.getInputType()
            android.text.method.KeyListener r5 = r5.a(r6)
            if (r5 != r6) goto L98
            goto La7
        L98:
            super.setKeyListener(r5)
            super.setRawInputType(r3)
            super.setFocusable(r0)
            super.setClickable(r1)
            super.setLongClickable(r2)
        La7:
            WV.wN r5 = new WV.wN
            r5.<init>(r4)
            r4.f = r5
            int r5 = r4.getThreshold()
            r4.d = r5
            return
        Lb5:
            r6.recycle()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView$SearchAutoComplete.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final InputConnection a(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        C1242il c1242il = this.c.a;
        c1242il.getClass();
        if (onCreateInputConnection == null) {
            return null;
        }
        if (onCreateInputConnection instanceof C1434ll) {
            return onCreateInputConnection;
        }
        return new C1434ll(c1242il.a, onCreateInputConnection);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        T2 t2 = this.a;
        if (t2 != null) {
            t2.a();
        }
        C1069g3 c1069g3 = this.b;
        if (c1069g3 != null) {
            c1069g3.b();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public final boolean enoughToFilter() {
        if (this.d > 0 && !super.enoughToFilter()) {
            return false;
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection a = a(editorInfo);
        if (this.e) {
            RunnableC2113wN runnableC2113wN = this.f;
            removeCallbacks(runnableC2113wN);
            post(runnableC2113wN);
        }
        return a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        int i;
        super.onFinishInflate();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Configuration configuration = getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (i2 >= 960 && i3 >= 720 && configuration.orientation == 2) {
            i = 256;
        } else if (i2 < 600 && (i2 < 640 || i3 < 480)) {
            i = 160;
        } else {
            i = 192;
        }
        setMinWidth((int) TypedValue.applyDimension(1, i, displayMetrics));
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        throw null;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                if (keyDispatcherState != null) {
                    keyDispatcherState.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.handleUpEvent(keyEvent);
                }
                if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                    throw null;
                }
            }
        }
        return super.onKeyPreIme(i, keyEvent);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z) {
        } else {
            throw null;
        }
    }

    @Override // android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        T2 t2 = this.a;
        if (t2 != null) {
            t2.c();
        }
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        T2 t2 = this.a;
        if (t2 != null) {
            t2.d(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1069g3 c1069g3 = this.b;
        if (c1069g3 != null) {
            c1069g3.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1069g3 c1069g3 = this.b;
        if (c1069g3 != null) {
            c1069g3.b();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public final void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(AbstractC0810c3.b(getContext(), i));
    }

    @Override // android.widget.TextView
    public final void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.c.a(keyListener));
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1069g3 c1069g3 = this.b;
        if (c1069g3 != null) {
            c1069g3.f(context, i);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public final void setThreshold(int i) {
        super.setThreshold(i);
        this.d = i;
    }

    @Override // android.widget.AutoCompleteTextView
    public final void performCompletion() {
    }

    @Override // android.widget.AutoCompleteTextView
    public final void replaceText(CharSequence charSequence) {
    }
}
