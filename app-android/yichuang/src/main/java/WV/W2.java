package WV;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class W2 {
    public final C1242il a;

    public W2(SearchView$SearchAutoComplete searchView$SearchAutoComplete) {
        this.a = new C1242il(searchView$SearchAutoComplete);
    }

    public final KeyListener a(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            this.a.getClass();
            if (keyListener instanceof C1626ol) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new C1626ol(keyListener);
        }
        return keyListener;
    }
}
