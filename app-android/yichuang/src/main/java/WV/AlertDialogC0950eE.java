package WV;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.NumberPicker;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.eE, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AlertDialogC0950eE extends AlertDialog implements DialogInterface.OnClickListener {
    public final NumberPicker a;
    public final NumberPicker b;
    public final NumberPicker c;
    public final NumberPicker d;
    public final NumberPicker e;
    public final C0540Uv f;
    public final int g;
    public final int h;
    public final boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00d7, code lost:
    
        if (r14 == 0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fe A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x022b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AlertDialogC0950eE(android.content.Context r19, int r20, int r21, int r22, int r23, int r24, int r25, int r26, boolean r27, WV.C0540Uv r28) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AlertDialogC0950eE.<init>(android.content.Context, int, int, int, int, int, int, int, boolean, WV.Uv):void");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        NumberPicker numberPicker = this.a;
        numberPicker.clearFocus();
        int value = numberPicker.getValue();
        NumberPicker numberPicker2 = this.b;
        numberPicker2.clearFocus();
        int value2 = numberPicker2.getValue();
        NumberPicker numberPicker3 = this.c;
        numberPicker3.clearFocus();
        int value3 = numberPicker3.getValue();
        NumberPicker numberPicker4 = this.d;
        numberPicker4.clearFocus();
        int value4 = (numberPicker4.getValue() * this.g) + this.h;
        if (!this.i) {
            NumberPicker numberPicker5 = this.e;
            numberPicker5.clearFocus();
            int value5 = numberPicker5.getValue();
            if (value == 12) {
                value = 0;
            }
            value += value5 * 12;
        }
        C0540Uv c0540Uv = this.f;
        c0540Uv.b.b(c0540Uv.a, 0, 0, 0, value, value2, value3, value4, 0);
    }
}
