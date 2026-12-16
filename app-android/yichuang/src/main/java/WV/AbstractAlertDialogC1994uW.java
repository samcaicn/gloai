package WV;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.uW, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractAlertDialogC1994uW extends AlertDialog implements DialogInterface.OnClickListener {
    public final AbstractC1930tW a;
    public final C0540Uv b;

    public AbstractAlertDialogC1994uW(Context context, C0540Uv c0540Uv, int i, int i2, double d, double d2) {
        super(context, 0);
        this.b = c0540Uv;
        setButton(-1, context.getText(AbstractC0763bK.f0), this);
        setButton(-2, context.getText(R.string.cancel), (DialogInterface.OnClickListener) null);
        setIcon(0);
        AbstractC1930tW a = a(context, d, d2);
        this.a = a;
        setView(a);
        a.h(i, i2);
        a.i();
        a.c = this;
    }

    public abstract AbstractC1930tW a(Context context, double d, double d2);

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C0540Uv c0540Uv = this.b;
        if (c0540Uv != null) {
            AbstractC1930tW abstractC1930tW = this.a;
            abstractC1930tW.clearFocus();
            int g = abstractC1930tW.g();
            int f = abstractC1930tW.f();
            int i2 = c0540Uv.a;
            if (i2 == 11) {
                c0540Uv.b.b(i2, g, f, 0, 0, 0, 0, 0, 0);
            } else {
                c0540Uv.b.b(i2, g, 0, 0, 0, 0, 0, 0, f);
            }
        }
    }
}
