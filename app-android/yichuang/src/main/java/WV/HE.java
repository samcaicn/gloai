package WV;

import java.util.ArrayList;
import org.chromium.net.NetworkChangeNotifier;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HE implements UE {
    public final /* synthetic */ NetworkChangeNotifier a;

    public HE(NetworkChangeNotifier networkChangeNotifier) {
        this.a = networkChangeNotifier;
    }

    @Override // WV.UE
    public final void a(int i, long j) {
        NetworkChangeNotifier networkChangeNotifier = this.a;
        ArrayList arrayList = networkChangeNotifier.a;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = i;
            long j2 = j;
            J.N.VIJJO(6, i3, ((Long) arrayList.get(i2)).longValue(), j2, networkChangeNotifier);
            i = i3;
            j = j2;
        }
    }

    @Override // WV.UE
    public final void b(int i) {
        NetworkChangeNotifier networkChangeNotifier = this.a;
        networkChangeNotifier.d = i;
        networkChangeNotifier.c(i, networkChangeNotifier.getCurrentDefaultNetId());
    }

    @Override // WV.UE
    public final void c(long[] jArr) {
        NetworkChangeNotifier networkChangeNotifier = this.a;
        ArrayList arrayList = networkChangeNotifier.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            J.N.VJOO(29, ((Long) obj).longValue(), networkChangeNotifier, jArr);
        }
    }

    @Override // WV.UE
    public final void d(long j) {
        NetworkChangeNotifier networkChangeNotifier = this.a;
        ArrayList arrayList = networkChangeNotifier.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long j2 = j;
            J.N.VJJO(13, ((Long) arrayList.get(i)).longValue(), j2, networkChangeNotifier);
            j = j2;
        }
    }

    @Override // WV.UE
    public final void e(int i) {
        this.a.b(i);
    }

    @Override // WV.UE
    public final void f(long j) {
        NetworkChangeNotifier networkChangeNotifier = this.a;
        ArrayList arrayList = networkChangeNotifier.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long j2 = j;
            J.N.VJJO(14, ((Long) arrayList.get(i)).longValue(), j2, networkChangeNotifier);
            j = j2;
        }
    }

    @Override // WV.UE
    public final void g(int i) {
        this.a.a(i);
    }
}
