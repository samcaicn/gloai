package yu.yu.yu.ab.ab;

import yu.yu.yu.Hx.d;
import yu.yu.yu.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class b extends b.a {
    public final /* synthetic */ a a;

    public b(a aVar) {
        this.a = aVar;
    }

    @Override // yu.yu.yu.b
    public void a(int i) {
        d.a aVar = (d.a) this.a;
        yu.yu.yu.Hx.d.this.b = i;
        aVar.a.countDown();
    }
}
