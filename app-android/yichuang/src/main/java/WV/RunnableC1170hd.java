package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1170hd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC1170hd(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                C1809rd c1809rd = (C1809rd) this.b;
                if (!c1809rd.l && !c1809rd.n && !c1809rd.E) {
                    boolean z = true;
                    if (!c1809rd.t) {
                        C1809rd.N = true;
                    }
                    boolean z2 = c1809rd.w.h;
                    boolean z3 = c1809rd.x.h;
                    ServiceConnectionC0418Qd serviceConnectionC0418Qd = c1809rd.y;
                    if (serviceConnectionC0418Qd == null || !serviceConnectionC0418Qd.h) {
                        z = false;
                    }
                    boolean z4 = c1809rd.z.h;
                    c1809rd.i();
                    if ((!z2 || c1809rd.w.a()) && ((!z3 || c1809rd.x.a()) && ((!z || c1809rd.y.a()) && z4))) {
                        c1809rd.z.a();
                    }
                    if (c1809rd.u) {
                        AbstractC1663pK.h(2, 4, "Android.ChildProcessConectionEventCounts");
                        return;
                    } else {
                        AbstractC1663pK.h(3, 4, "Android.ChildProcessConectionEventCounts");
                        return;
                    }
                }
                return;
            default:
                ((C1426ld) this.b).a.h();
                return;
        }
    }
}
