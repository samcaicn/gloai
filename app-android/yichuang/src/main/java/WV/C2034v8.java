package WV;

import java.io.File;
import java.util.Comparator;
import org.chromium.android_webview.services.AwNetLogService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.v8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2034v8 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return (int) (AwNetLogService.a(((File) obj).getName()).longValue() - AwNetLogService.a(((File) obj2).getName()).longValue());
    }
}
