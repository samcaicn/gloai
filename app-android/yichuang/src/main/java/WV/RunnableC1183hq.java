package WV;

import java.util.ArrayDeque;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1183hq implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Object remove = AbstractC1375kq.d.remove();
        Object obj = AbstractC1375kq.f;
        ArrayDeque arrayDeque = AbstractC1375kq.e;
        if (remove == obj) {
            arrayDeque.pop();
        } else {
            arrayDeque.push((LV) remove);
        }
    }
}
