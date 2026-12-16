package WV;

import android.app.TimePickerDialog;
import android.widget.TimePicker;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Vv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0566Vv implements TimePickerDialog.OnTimeSetListener {
    public final int a;
    public final /* synthetic */ C0592Wv b;

    public C0566Vv(C0592Wv c0592Wv, int i) {
        this.b = c0592Wv;
        this.a = i;
    }

    @Override // android.app.TimePickerDialog.OnTimeSetListener
    public final void onTimeSet(TimePicker timePicker, int i, int i2) {
        this.b.b(this.a, 0, 0, 0, i, i2, 0, 0, 0);
    }
}
