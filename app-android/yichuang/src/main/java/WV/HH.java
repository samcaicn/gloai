package WV;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HH {
    public ViewGroup a;

    public final void a(String str, View.OnClickListener onClickListener) {
        Button button = (Button) this.a.findViewById(WJ.e);
        if (str == null) {
            button.setVisibility(8);
            button.setOnClickListener(null);
        } else {
            button.setVisibility(0);
            button.setText(str);
            button.setOnClickListener(onClickListener);
        }
    }

    public final void b(String str) {
        ((TextView) this.a.findViewById(WJ.W)).setText(str);
    }
}
