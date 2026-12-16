package WV;

import android.text.SpannableString;
import org.chromium.content.browser.input.TextSuggestionHost;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CQ extends PR {
    public String[] r;

    @Override // WV.PR
    public final void a(int i) {
        String str = this.r[i];
        TextSuggestionHost textSuggestionHost = this.b;
        J.N.VJOO(21, textSuggestionHost.a, textSuggestionHost, str);
    }

    @Override // WV.PR
    public final Object b(int i) {
        return this.r[i];
    }

    @Override // WV.PR
    public final SpannableString c(int i) {
        return new SpannableString(this.r[i]);
    }

    @Override // WV.PR
    public final int d() {
        return this.r.length;
    }
}
