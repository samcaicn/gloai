package WV;

import java.util.Date;
import java.util.Locale;
import java.util.function.LongConsumer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nM, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1537nM implements LongConsumer {
    public final /* synthetic */ C1665pM a;

    @Override // java.util.function.LongConsumer
    public final void accept(long j) {
        this.a.Z.setText(String.format(Locale.US, "Enabled on %s", new Date(j)));
    }
}
