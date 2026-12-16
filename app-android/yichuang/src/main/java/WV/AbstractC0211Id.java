package WV;

import java.util.Comparator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Id, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0211Id implements Comparator {
    public static int a(C0185Hd c0185Hd, C0185Hd c0185Hd2) {
        boolean z = c0185Hd.d;
        if (z && !c0185Hd2.d) {
            return -1;
        }
        if (!z && c0185Hd2.d) {
            return 1;
        }
        return Long.signum(c0185Hd.c - c0185Hd2.c);
    }
}
