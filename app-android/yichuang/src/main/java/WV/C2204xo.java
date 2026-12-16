package WV;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xo, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2204xo implements TextWatcher {
    public boolean a;
    public final /* synthetic */ C0092Do b;

    public C2204xo(C0092Do c0092Do) {
        this.b = c0092Do;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Drawable drawable;
        C0092Do c0092Do = this.b;
        c0092Do.b0.c.filter(charSequence);
        boolean isEmpty = charSequence.toString().isEmpty();
        boolean z = !isEmpty;
        if (this.a != z) {
            final EditText editText = c0092Do.d0;
            int color = c0092Do.h().getColor(TJ.p);
            final Drawable drawable2 = c0092Do.h().getDrawable(VJ.Y);
            drawable2.mutate();
            drawable2.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            Drawable[] compoundDrawablesRelative = editText.getCompoundDrawablesRelative();
            if (!isEmpty) {
                drawable = drawable2;
            } else {
                drawable = null;
            }
            compoundDrawablesRelative[2] = drawable;
            editText.setCompoundDrawablesRelativeWithIntrinsicBounds(compoundDrawablesRelative[0], compoundDrawablesRelative[1], drawable, compoundDrawablesRelative[3]);
            if (!isEmpty) {
                editText.setOnTouchListener(new View.OnTouchListener() { // from class: WV.wo
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        String[] strArr = C0092Do.e0;
                        int x = (int) motionEvent.getX();
                        EditText editText2 = editText;
                        int width = editText2.getWidth() - drawable2.getIntrinsicWidth();
                        int width2 = editText2.getWidth();
                        if (x >= width && x <= width2) {
                            if (motionEvent.getAction() == 1) {
                                editText2.setText("");
                            }
                            return true;
                        }
                        return false;
                    }
                });
            } else {
                editText.setOnTouchListener(null);
            }
        }
        this.a = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
