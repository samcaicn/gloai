package WV;

import sun.misc.Unsafe;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.l, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract /* synthetic */ class AbstractC1385l {
    public static /* synthetic */ boolean a(Unsafe unsafe, com.google.common.util.concurrent.m mVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(mVar, j, obj, obj2)) {
            if (unsafe.getObject(mVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
