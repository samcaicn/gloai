package WV;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pW, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1675pW extends AbstractC1455m4 {
    public final /* synthetic */ C1739qW g;

    public C1675pW(C1739qW c1739qW) {
        this.g = c1739qW;
    }

    @Override // WV.AbstractC1455m4
    public final Object b() {
        TraceEvent i = TraceEvent.i("TtsEngine:initialize_default.async_task", null);
        try {
            Locale[] availableLocales = Locale.getAvailableLocales();
            ArrayList arrayList = new ArrayList();
            for (Locale locale : availableLocales) {
                if (locale.getVariant().isEmpty()) {
                    try {
                        if (this.g.a.isLanguageAvailable(locale) > 0) {
                            String displayLanguage = locale.getDisplayLanguage();
                            if (!locale.getCountry().isEmpty()) {
                                displayLanguage = displayLanguage + " " + locale.getDisplayCountry();
                            }
                            arrayList.add(new C1802rW(displayLanguage, locale.toString()));
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            if (i != null) {
                i.close();
            }
            return arrayList;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused2) {
                }
            }
            throw th;
        }
    }

    @Override // WV.AbstractC1455m4
    public final void g(Object obj) {
        C1739qW c1739qW = this.g;
        c1739qW.b = (List) obj;
        c1739qW.c = true;
        J.N.VJ(46, c1739qW.f);
        C1483mW c1483mW = c1739qW.e;
        if (c1483mW != null) {
            c1483mW.a.speak(c1483mW.b, c1483mW.c, c1483mW.d, c1483mW.e, c1483mW.f, c1483mW.g, c1483mW.h);
        }
        TraceEvent.c(c1739qW.hashCode(), "TtsEngine:initialize_default");
    }
}
