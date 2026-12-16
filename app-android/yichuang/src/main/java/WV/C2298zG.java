package WV;

import java.util.concurrent.Executor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2298zG implements InterfaceC1991uT {
    public final Executor a;
    public final Object b = new Object();
    public final AG c;

    public C2298zG(Executor executor, AG ag) {
        this.a = executor;
        this.c = ag;
    }

    @Override // WV.InterfaceC1991uT
    public final void a(ET et) {
        synchronized (this.b) {
        }
        this.a.execute(new RunnableC2234yG(this, et));
    }
}
