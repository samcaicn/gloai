package WV;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.DatePicker;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ei, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DatePickerDialogC0112Ei extends DatePickerDialog {
    public final C0514Tv a;

    public DatePickerDialogC0112Ei(Context context, C0514Tv c0514Tv, int i, int i2, int i3) {
        super(context, c0514Tv, i, i2, i3);
        this.a = c0514Tv;
    }

    @Override // android.app.DatePickerDialog, android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C0514Tv c0514Tv;
        if (i == -1 && (c0514Tv = this.a) != null) {
            DatePicker datePicker = getDatePicker();
            datePicker.clearFocus();
            c0514Tv.onDateSet(datePicker, datePicker.getYear(), datePicker.getMonth(), datePicker.getDayOfMonth());
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle("");
    }
}
