package org.chromium.content.browser.input;

import WV.AbstractC0721ah;
import WV.AbstractC0763bK;
import WV.C0138Fi;
import WV.C0190Hi;
import WV.C0436Qv;
import WV.C0592Wv;
import WV.DialogInterfaceOnClickListenerC0462Rv;
import WV.DialogInterfaceOnDismissListenerC0488Sv;
import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.Arrays;
import org.chromium.content.browser.picker.DateTimeSuggestion;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DateTimeChooserAndroid {
    public long a;
    public final C0592Wv b;

    public DateTimeChooserAndroid(long j, Context context) {
        this.a = j;
        this.b = new C0592Wv(context, new C0138Fi(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static DateTimeChooserAndroid createDateTimeChooser(WindowAndroid windowAndroid, long j, int i, double d, double d2, double d3, double d4, DateTimeSuggestion[] dateTimeSuggestionArr) {
        Context context = (Context) windowAndroid.d.get();
        if (context != null && AbstractC0721ah.a(context) != null) {
            DateTimeChooserAndroid dateTimeChooserAndroid = new DateTimeChooserAndroid(j, context);
            C0592Wv c0592Wv = dateTimeChooserAndroid.b;
            c0592Wv.a();
            if (dateTimeSuggestionArr == null) {
                c0592Wv.c(i, d, d2, d3, d4);
                return dateTimeChooserAndroid;
            }
            Context context2 = c0592Wv.a;
            ListView listView = new ListView(context2);
            C0190Hi c0190Hi = new C0190Hi(context2, Arrays.asList(dateTimeSuggestionArr));
            listView.setAdapter((ListAdapter) c0190Hi);
            listView.setOnItemClickListener(new C0436Qv(c0592Wv, c0190Hi, i, d, d2, d3, d4));
            int i2 = AbstractC0763bK.g0;
            if (i == 12) {
                i2 = AbstractC0763bK.s0;
            } else if (i != 9 && i != 10) {
                if (i == 11) {
                    i2 = AbstractC0763bK.j0;
                } else if (i == 13) {
                    i2 = AbstractC0763bK.t0;
                }
            } else {
                i2 = AbstractC0763bK.h0;
            }
            AlertDialog create = new AlertDialog.Builder(context2).setTitle(i2).setView(listView).setNegativeButton(context2.getText(R.string.cancel), new DialogInterfaceOnClickListenerC0462Rv(c0592Wv, 0)).create();
            c0592Wv.c = create;
            create.setOnDismissListener(new DialogInterfaceOnDismissListenerC0488Sv(c0592Wv, 0));
            c0592Wv.b = false;
            c0592Wv.c.show();
            return dateTimeChooserAndroid;
        }
        return null;
    }

    public static DateTimeSuggestion[] createSuggestionsArray(int i) {
        return new DateTimeSuggestion[i];
    }

    public static void setDateTimeSuggestionAt(DateTimeSuggestion[] dateTimeSuggestionArr, int i, double d, String str, String str2) {
        dateTimeSuggestionArr[i] = new DateTimeSuggestion(d, str, str2);
    }

    public final void dismissAndDestroy() {
        this.a = 0L;
        this.b.a();
    }
}
