package org.chromium.components.embedder_support.delegate;

import WV.AbstractC0763bK;
import WV.AlertDialogC1939tf;
import WV.C1300jf;
import WV.YJ;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class ColorPickerAdvanced extends LinearLayout implements SeekBar.OnSeekBarChangeListener {
    public final C1300jf a;
    public final C1300jf b;
    public final C1300jf c;
    public AlertDialogC1939tf d;
    public int e;
    public final float[] f;

    public ColorPickerAdvanced(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        float[] fArr = new float[3];
        this.f = fArr;
        setOrientation(1);
        this.a = a(AbstractC0763bK.F, 360, this);
        this.b = a(AbstractC0763bK.H, 100, this);
        this.c = a(AbstractC0763bK.I, 100, this);
        int max = Math.max(Math.min(Math.round(fArr[1] * 100.0f), 100), 0);
        int max2 = Math.max(Math.min(Math.round(fArr[2] * 100.0f), 100), 0);
        this.a.b.setProgress((int) fArr[0]);
        this.b.b.setProgress(max);
        this.c.b.setProgress(max2);
        b();
        c();
        d();
    }

    public final C1300jf a(int i, int i2, ColorPickerAdvanced colorPickerAdvanced) {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(YJ.o, (ViewGroup) null);
        addView(inflate);
        return new C1300jf(inflate, i, i2, colorPickerAdvanced);
    }

    public final void b() {
        float[] fArr = new float[3];
        float[] fArr2 = this.f;
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
        int[] iArr = new int[7];
        for (int i = 0; i < 7; i++) {
            fArr[0] = i * 60.0f;
            iArr[i] = Color.HSVToColor(fArr);
        }
        this.a.a(iArr);
    }

    public final void c() {
        float[] fArr = this.f;
        float[] fArr2 = {fArr[0], 0.0f, fArr[2]};
        int HSVToColor = Color.HSVToColor(fArr2);
        fArr2[1] = 1.0f;
        this.b.a(new int[]{HSVToColor, Color.HSVToColor(fArr2)});
    }

    public final void d() {
        float[] fArr = this.f;
        float[] fArr2 = {fArr[0], fArr[1], 0.0f};
        int HSVToColor = Color.HSVToColor(fArr2);
        fArr2[2] = 1.0f;
        this.c.a(new int[]{HSVToColor, Color.HSVToColor(fArr2)});
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            float progress = this.a.b.getProgress();
            float[] fArr = this.f;
            fArr[0] = progress;
            fArr[1] = this.b.b.getProgress() / 100.0f;
            fArr[2] = this.c.b.getProgress() / 100.0f;
            this.e = Color.HSVToColor(fArr);
            b();
            c();
            d();
            AlertDialogC1939tf alertDialogC1939tf = this.d;
            if (alertDialogC1939tf != null) {
                alertDialogC1939tf.a.a(Integer.valueOf(this.e));
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
    }
}
