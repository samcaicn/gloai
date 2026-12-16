package WV;

import android.R;
import android.app.AlertDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.format.DateFormat;
import android.util.Log;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Wv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0592Wv {
    public final Context a;
    public boolean b;
    public AlertDialog c;
    public final C0138Fi d;

    public C0592Wv(Context context, C0138Fi c0138Fi) {
        this.a = context;
        this.d = c0138Fi;
    }

    public final void a() {
        AlertDialog alertDialog = this.c;
        if (alertDialog != null && alertDialog.isShowing()) {
            try {
                this.c.dismiss();
            } catch (IllegalArgumentException e) {
                Log.w("cr_InputDialogContainer", "Ignoring exception from dialog.dismiss", e);
            }
        }
    }

    public final void b(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if (this.b) {
            return;
        }
        this.b = true;
        C0138Fi c0138Fi = this.d;
        if (i == 11) {
            c0138Fi.a(((i2 - 1970) * 12) + i3);
            return;
        }
        if (i == 13) {
            c0138Fi.a(J00.j(i2, i9).getTimeInMillis());
            return;
        }
        if (i == 12) {
            c0138Fi.a(TimeUnit.SECONDS.toMillis(i7) + TimeUnit.MINUTES.toMillis(i6) + TimeUnit.HOURS.toMillis(i5) + i8);
            return;
        }
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.clear();
        calendar.set(1, i2);
        calendar.set(2, i3);
        calendar.set(5, i4);
        calendar.set(11, i5);
        calendar.set(12, i6);
        calendar.set(13, i7);
        calendar.set(14, i8);
        c0138Fi.a(calendar.getTimeInMillis());
    }

    public final void c(int i, double d, double d2, double d3, double d4) {
        Calendar calendar;
        if (Double.isNaN(d)) {
            calendar = Calendar.getInstance();
            calendar.set(14, 0);
        } else if (i == 11) {
            calendar = VD.j(d);
        } else if (i == 13) {
            int i2 = J00.g;
            calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
            calendar.clear();
            calendar.setFirstDayOfWeek(2);
            calendar.setMinimalDaysInFirstWeek(4);
            calendar.setTimeInMillis((long) d);
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
            gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
            gregorianCalendar.setTimeInMillis((long) d);
            calendar = gregorianCalendar;
        }
        if (i == 8) {
            d(i, calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0, 0, 0, d2, d3, d4);
            AbstractC0191Hj.a(0);
            return;
        }
        if (i == 12) {
            d(i, 0, 0, 0, calendar.get(11), calendar.get(12), 0, 0, 0, d2, d3, d4);
            AbstractC0191Hj.a(1);
            return;
        }
        if (i != 9 && i != 10) {
            if (i == 11) {
                d(i, calendar.get(1), calendar.get(2), 0, 0, 0, 0, 0, 0, d2, d3, d4);
                AbstractC0191Hj.a(3);
                return;
            } else {
                if (i == 13) {
                    d(i, J00.k(calendar), 0, 0, 0, 0, 0, 0, calendar.get(3), d2, d3, d4);
                    AbstractC0191Hj.a(4);
                    return;
                }
                return;
            }
        }
        d(i, calendar.get(1), calendar.get(2), calendar.get(5), calendar.get(11), calendar.get(12), calendar.get(13), calendar.get(14), 0, d2, d3, d4);
        AbstractC0191Hj.a(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.app.AlertDialog, android.content.DialogInterface$OnClickListener, android.app.Dialog] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final void d(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, double d, double d2, double d3) {
        DialogInterface.OnClickListener onClickListener;
        Context context;
        AlertDialog alertDialogC0164Gi;
        ?? r4;
        a();
        int i10 = (int) d3;
        Context context2 = this.a;
        if (i == 8) {
            DatePickerDialogC0112Ei datePickerDialogC0112Ei = new DatePickerDialogC0112Ei(context2, new C0514Tv(this, i), i2, i3, i4);
            AbstractC0086Di.a(datePickerDialogC0112Ei.getDatePicker(), datePickerDialogC0112Ei, i2, i3, i4, (long) d, (long) d2);
            datePickerDialogC0112Ei.setTitle(context2.getText(AbstractC0763bK.g0));
            onClickListener = null;
            r4 = datePickerDialogC0112Ei;
            context = context2;
        } else if (i != 12) {
            onClickListener = null;
            context = context2;
            if (i == 9 || i == 10) {
                alertDialogC0164Gi = new AlertDialogC0164Gi(context, new C0540Uv(this, i), i2, i3, i4, i5, i6, DateFormat.is24HourFormat(context), d, d2);
            } else if (i == 11) {
                alertDialogC0164Gi = new AbstractAlertDialogC1994uW(context, new C0540Uv(this, i), i2, i3, d, d2);
                alertDialogC0164Gi.setTitle(AbstractC0763bK.j0);
            } else if (i == 13) {
                alertDialogC0164Gi = new AbstractAlertDialogC1994uW(context, new C0540Uv(this, i), i2, i9, d, d2);
                alertDialogC0164Gi.setTitle(AbstractC0763bK.t0);
            } else {
                r4 = 0;
            }
            r4 = alertDialogC0164Gi;
        } else if (i10 >= 0 && i10 < 60000) {
            context = context2;
            onClickListener = null;
            alertDialogC0164Gi = new AlertDialogC0950eE(context, i5, i6, i7, i8, (int) d, (int) d2, i10, DateFormat.is24HourFormat(context2), new C0540Uv(this, i));
            r4 = alertDialogC0164Gi;
        } else {
            onClickListener = null;
            context = context2;
            r4 = new TimePickerDialog(context, new C0566Vv(this, i), i5, i6, DateFormat.is24HourFormat(context));
        }
        r4.setButton(-1, context.getText(AbstractC0763bK.f0), r4);
        r4.setButton(-2, context.getText(R.string.cancel), onClickListener);
        r4.setButton(-3, context.getText(AbstractC0763bK.d0), new DialogInterfaceOnClickListenerC0462Rv(this, 1));
        r4.setOnDismissListener(new DialogInterfaceOnDismissListenerC0488Sv(this, 1));
        this.c = r4;
        this.b = false;
        r4.show();
    }
}
