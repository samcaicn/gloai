package WV;

import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import org.chromium.content.browser.input.SuggestionInfo;
import org.chromium.content.browser.input.TextSuggestionHost;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vU, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2056vU extends PR {
    public SuggestionInfo[] r;
    public TextAppearanceSpan s;
    public TextAppearanceSpan t;

    @Override // WV.PR
    public final void a(int i) {
        SuggestionInfo suggestionInfo = this.r[i];
        int i2 = suggestionInfo.a;
        TextSuggestionHost textSuggestionHost = this.b;
        J.N.VIIJO(5, i2, suggestionInfo.b, textSuggestionHost.a, textSuggestionHost);
    }

    @Override // WV.PR
    public final Object b(int i) {
        return this.r[i];
    }

    @Override // WV.PR
    public final SpannableString c(int i) {
        SuggestionInfo suggestionInfo = this.r[i];
        String str = suggestionInfo.c;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = suggestionInfo.d;
        sb.append(str2);
        String str3 = suggestionInfo.e;
        sb.append(str3);
        SpannableString spannableString = new SpannableString(sb.toString());
        TextAppearanceSpan textAppearanceSpan = this.s;
        String str4 = suggestionInfo.c;
        spannableString.setSpan(textAppearanceSpan, 0, str4.length(), 33);
        spannableString.setSpan(this.t, str2.length() + str4.length(), str3.length() + str2.length() + str4.length(), 33);
        return spannableString;
    }

    @Override // WV.PR
    public final int d() {
        return this.r.length;
    }
}
