package WV;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zB, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2293zB extends US implements InterfaceC0172Gq {
    public int e;
    public final /* synthetic */ FB f;
    public final /* synthetic */ C1432lj g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2293zB(FB fb, C1432lj c1432lj, InterfaceC0786bh interfaceC0786bh) {
        super(interfaceC0786bh);
        this.f = fb;
        this.g = c1432lj;
    }

    @Override // WV.InterfaceC0172Gq
    public final Object e(Object obj, Object obj2) {
        return ((C2293zB) h((InterfaceC0786bh) obj2, (InterfaceC0111Eh) obj)).i(MW.a);
    }

    @Override // WV.US
    public final InterfaceC0786bh h(InterfaceC0786bh interfaceC0786bh, Object obj) {
        return new C2293zB(this.f, this.g, interfaceC0786bh);
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [WV.HB, java.lang.Object] */
    @Override // WV.US
    public final Object i(Object obj) {
        DeletionRequest.Builder deletionMode;
        DeletionRequest.Builder matchBehavior;
        DeletionRequest.Builder start;
        DeletionRequest.Builder end;
        DeletionRequest.Builder domainUris;
        DeletionRequest.Builder originUris;
        DeletionRequest build;
        EnumC0163Gh enumC0163Gh = EnumC0163Gh.a;
        int i = this.e;
        MW mw = MW.a;
        if (i != 0) {
            if (i == 1) {
                CL.a(obj);
                return mw;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        CL.a(obj);
        KB kb = this.f.a;
        this.e = 1;
        C2320zc c2320zc = new C2320zc(AbstractC1253ix.a(this));
        c2320zc.m();
        MeasurementManager measurementManager = kb.a;
        C1432lj c1432lj = this.g;
        deletionMode = AbstractC1368kj.a().setDeletionMode(c1432lj.a);
        matchBehavior = deletionMode.setMatchBehavior(c1432lj.b);
        start = matchBehavior.setStart(c1432lj.c);
        end = start.setEnd(c1432lj.d);
        domainUris = end.setDomainUris(c1432lj.e);
        originUris = domainUris.setOriginUris(c1432lj.f);
        build = originUris.build();
        measurementManager.deleteRegistrations(build, new Object(), new C0979eh(c2320zc));
        Object l = c2320zc.l();
        if (l != enumC0163Gh) {
            l = mw;
        }
        if (l == enumC0163Gh) {
            return enumC0163Gh;
        }
        return mw;
    }
}
