package WV;

import java.io.File;
import java.util.Comparator;
import org.chromium.android_webview.services.ComponentsProviderPathUtil;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1429lg implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComponentsProviderPathUtil.c((File) obj2).intValue() - ComponentsProviderPathUtil.c((File) obj).intValue();
    }
}
