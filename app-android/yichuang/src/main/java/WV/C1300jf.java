package WV;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import org.chromium.components.embedder_support.delegate.ColorPickerAdvanced;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jf, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1300jf {
    public final View a;
    public final SeekBar b;
    public final GradientDrawable c;

    public C1300jf(View view, int i, int i2, ColorPickerAdvanced colorPickerAdvanced) {
        this.a = view.findViewById(WJ.h0);
        ((TextView) view.findViewById(WJ.v1)).setText(i);
        this.c = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        SeekBar seekBar = (SeekBar) view.findViewById(WJ.W0);
        this.b = seekBar;
        seekBar.setOnSeekBarChangeListener(colorPickerAdvanced);
        seekBar.setMax(i2);
        seekBar.setThumbOffset(K2.b(view.getContext().getResources(), VJ.U).getIntrinsicWidth() / 2);
    }

    public final void a(int[] iArr) {
        int[] iArr2 = (int[]) iArr.clone();
        GradientDrawable gradientDrawable = this.c;
        gradientDrawable.setColors(iArr2);
        this.a.setBackground(gradientDrawable);
    }
}
