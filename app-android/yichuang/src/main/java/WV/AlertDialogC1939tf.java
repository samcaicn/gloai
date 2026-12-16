package WV;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import org.chromium.base.Callback;
import org.chromium.components.embedder_support.delegate.ColorPickerAdvanced;
import org.chromium.components.embedder_support.delegate.ColorPickerSuggestionsView;
import org.chromium.ui.widget.ButtonCompat;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tf, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AlertDialogC1939tf extends AlertDialog {
    public Callback a;
    public Callback b;
    public Callback c;
    public Callback d;
    public final ColorPickerSuggestionsView e;
    public final View f;
    public final LinearLayout g;
    public final ButtonCompat h;
    public final ColorPickerAdvanced i;

    public AlertDialogC1939tf(Context context) {
        super(context);
        int i = YJ.p;
        LayoutInflater from = LayoutInflater.from(context);
        C1670pR c = C1670pR.c();
        try {
            View inflate = from.inflate(i, (ViewGroup) null, false);
            c.close();
            setView(inflate);
            setTitle(context.getString(AbstractC0763bK.E));
            this.e = (ColorPickerSuggestionsView) inflate.findViewById(WJ.p);
            this.f = inflate.findViewById(WJ.n);
            this.g = (LinearLayout) inflate.findViewById(WJ.m);
            ColorPickerAdvanced colorPickerAdvanced = (ColorPickerAdvanced) inflate.findViewById(WJ.l);
            this.i = colorPickerAdvanced;
            colorPickerAdvanced.d = this;
            ButtonCompat buttonCompat = (ButtonCompat) inflate.findViewById(WJ.q);
            this.h = buttonCompat;
            buttonCompat.setOnClickListener(new View.OnClickListener() { // from class: WV.pf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlertDialogC1939tf.this.b.a(null);
                }
            });
            final int i2 = 0;
            setButton(-1, context.getString(AbstractC0763bK.A), new DialogInterface.OnClickListener(this) { // from class: WV.qf
                public final /* synthetic */ AlertDialogC1939tf b;

                {
                    this.b = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    switch (i2) {
                        case 0:
                            this.b.c.a(Boolean.TRUE);
                            return;
                        default:
                            this.b.c.a(Boolean.FALSE);
                            return;
                    }
                }
            });
            final int i3 = 1;
            setButton(-2, context.getString(AbstractC0763bK.u), new DialogInterface.OnClickListener(this) { // from class: WV.qf
                public final /* synthetic */ AlertDialogC1939tf b;

                {
                    this.b = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i32) {
                    switch (i3) {
                        case 0:
                            this.b.c.a(Boolean.TRUE);
                            return;
                        default:
                            this.b.c.a(Boolean.FALSE);
                            return;
                    }
                }
            });
            setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: WV.rf
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    AlertDialogC1939tf alertDialogC1939tf = AlertDialogC1939tf.this;
                    alertDialogC1939tf.d.a(Integer.valueOf(((ColorDrawable) alertDialogC1939tf.f.getBackground()).getColor()));
                }
            });
        } catch (Throwable th) {
            try {
                c.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }
}
