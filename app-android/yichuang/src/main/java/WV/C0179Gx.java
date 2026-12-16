package WV;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Gx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0179Gx {
    public final C0988eq a;
    public final RunnableC0127Ex b = new RunnableC0127Ex(this, 1);
    public final AtomicBoolean c = new AtomicBoolean(false);

    public C0179Gx(C0988eq c0988eq) {
        this.a = c0988eq;
        AbstractC0153Fx.a.post(new RunnableC0127Ex(this, 0));
    }
}
