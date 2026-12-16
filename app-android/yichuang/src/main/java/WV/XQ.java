package WV;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class XQ {
    public final GA a;
    public final String b;
    public final C2183xT c;
    public final C0546Vb d;
    public final AO e;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, WV.RQ] */
    public XQ(Context context, GA ga, C0546Vb c0546Vb) {
        C2183xT c2183xT = new C2183xT();
        this.c = c2183xT;
        this.b = context.getPackageName();
        this.a = ga;
        this.d = c0546Vb;
        AO ao = new AO(context, ga, YQ.a, new Object());
        this.e = ao;
        ao.c(new SQ(this, c2183xT, context));
    }

    public static boolean a(XQ xq, int i) {
        int i2;
        xq.getClass();
        if (i != 0) {
            i2 = 83830000;
        } else {
            i2 = 83420000;
        }
        C2183xT c2183xT = xq.c;
        if (c2183xT.a.j() && ((Integer) c2183xT.a.i()).intValue() < i2) {
            return true;
        }
        return false;
    }

    public static Bundle b(XQ xq, A5 a5, long j, long j2, int i) {
        xq.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("package.name", xq.b);
        bundle.putLong("cloud.prj", j);
        bundle.putString("nonce", a5.a);
        bundle.putLong("warm.up.sid", j2);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        int i2 = 0;
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", i);
        bundle.putIntegerArrayList("request.verdict.opt.out", new ArrayList<>(a5.b));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1967u5(5, System.currentTimeMillis()));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            C1967u5 c1967u5 = (C1967u5) obj;
            c1967u5.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("event_type", c1967u5.a);
            bundle2.putLong("event_timestamp", c1967u5.b);
            arrayList2.add(bundle2);
        }
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(arrayList2));
        return bundle;
    }

    public static Bundle c(XQ xq, long j, int i) {
        xq.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("package.name", xq.b);
        bundle.putLong("cloud.prj", j);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        int i2 = 0;
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", i);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1967u5(4, System.currentTimeMillis()));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            C1967u5 c1967u5 = (C1967u5) obj;
            c1967u5.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("event_type", c1967u5.a);
            bundle2.putLong("event_timestamp", c1967u5.b);
            arrayList2.add(bundle2);
        }
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(arrayList2));
        return bundle;
    }

    public static boolean d(XQ xq) {
        C2183xT c2183xT = xq.c;
        if (c2183xT.a.j() && ((Integer) c2183xT.a.i()).intValue() == 0) {
            return true;
        }
        return false;
    }
}
