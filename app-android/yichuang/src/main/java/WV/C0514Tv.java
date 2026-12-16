package WV;

import android.app.DatePickerDialog;
import android.widget.DatePicker;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Tv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0514Tv implements DatePickerDialog.OnDateSetListener {
    public final int a;
    public final /* synthetic */ C0592Wv b;

    public C0514Tv(C0592Wv c0592Wv, int i) {
        this.b = c0592Wv;
        this.a = i;
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
        this.b.b(this.a, i, i2, i3, 0, 0, 0, 0, 0);
    }
}
