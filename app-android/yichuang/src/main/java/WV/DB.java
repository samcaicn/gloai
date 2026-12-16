package WV;

import android.adservices.measurement.MeasurementManager;
import android.adservices.measurement.WebSourceParams;
import android.adservices.measurement.WebSourceRegistrationRequest;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DB extends US implements InterfaceC0172Gq {
    public int e;
    public final /* synthetic */ FB f;
    public final /* synthetic */ BZ g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DB(FB fb, BZ bz, InterfaceC0786bh interfaceC0786bh) {
        super(interfaceC0786bh);
        this.f = fb;
        this.g = bz;
    }

    @Override // WV.InterfaceC0172Gq
    public final Object e(Object obj, Object obj2) {
        return ((DB) h((InterfaceC0786bh) obj2, (InterfaceC0111Eh) obj)).i(MW.a);
    }

    @Override // WV.US
    public final InterfaceC0786bh h(InterfaceC0786bh interfaceC0786bh, Object obj) {
        return new DB(this.f, this.g, interfaceC0786bh);
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [WV.HB, java.lang.Object] */
    @Override // WV.US
    public final Object i(Object obj) {
        WebSourceRegistrationRequest.Builder webDestination;
        WebSourceRegistrationRequest.Builder appDestination;
        WebSourceRegistrationRequest.Builder inputEvent;
        WebSourceRegistrationRequest.Builder verifiedDestination;
        WebSourceRegistrationRequest build;
        WebSourceParams.Builder debugKeyAllowed;
        WebSourceParams build2;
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
        BZ bz = this.g;
        AZ.e();
        ArrayList arrayList = new ArrayList();
        for (C2317zZ c2317zZ : bz.a) {
            AbstractC2253yZ.d();
            debugKeyAllowed = AbstractC2253yZ.b(c2317zZ.a).setDebugKeyAllowed(c2317zZ.b);
            build2 = debugKeyAllowed.build();
            arrayList.add(build2);
        }
        webDestination = AZ.c(arrayList, bz.b).setWebDestination(null);
        appDestination = webDestination.setAppDestination(null);
        inputEvent = appDestination.setInputEvent(bz.c);
        verifiedDestination = inputEvent.setVerifiedDestination(null);
        build = verifiedDestination.build();
        measurementManager.registerWebSource(build, new Object(), new C0979eh(c2320zc));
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
