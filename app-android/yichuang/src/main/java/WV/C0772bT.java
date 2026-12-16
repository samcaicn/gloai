package WV;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bT, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0772bT {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final ArrayList c = new ArrayList();

    public C0772bT(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Y9 y9 = (Y9) it.next();
            if (TextUtils.isEmpty(y9.e())) {
                Log.w("MobStore.FileStorage", "Cannot register backend, name empty");
            } else {
                Y9 y92 = (Y9) this.a.put(y9.e(), y9);
                if (y92 != null) {
                    throw new IllegalArgumentException("Cannot override Backend " + y92.getClass().getCanonicalName() + " with " + y9.getClass().getCanonicalName());
                }
            }
        }
        List list2 = Collections.EMPTY_LIST;
        Iterator it2 = list2.iterator();
        if (!it2.hasNext()) {
            this.c.addAll(list2);
        } else {
            it2.next().getClass();
            throw new ClassCastException();
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [WV.VG, java.lang.Object] */
    public final WG a(Uri uri) {
        List list;
        C0021Av j = AbstractC0125Ev.j();
        Pattern pattern = AbstractC2343zz.a;
        C0021Av j2 = AbstractC0125Ev.j();
        String encodedFragment = uri.getEncodedFragment();
        if (!TextUtils.isEmpty(encodedFragment) && encodedFragment.startsWith("transform=")) {
            list = AbstractC0125Ev.k(new FQ(new GQ(new EQ(new C0391Pc("+".charAt(0))), true), encodedFragment.substring(10)));
        } else {
            list = LK.e;
        }
        C0047Bv listIterator = list.listIterator(0);
        while (listIterator.hasNext()) {
            String str = (String) listIterator.next();
            Matcher matcher = AbstractC2343zz.a.matcher(str);
            if (matcher.matches()) {
                j2.a(matcher.group(1));
            } else {
                throw new IllegalArgumentException(AbstractC0247Jn.a("Invalid fragment spec: ", str));
            }
        }
        C0047Bv listIterator2 = j2.e().listIterator(0);
        if (!listIterator2.hasNext()) {
            AbstractC0125Ev o = j.e().o();
            ?? obj = new Object();
            String scheme = uri.getScheme();
            Y9 y9 = (Y9) this.a.get(scheme);
            if (y9 != null) {
                obj.a = y9;
                obj.c = this.c;
                obj.b = o;
                if (!o.isEmpty()) {
                    ArrayList arrayList = new ArrayList(uri.getPathSegments());
                    if (!arrayList.isEmpty() && !uri.getPath().endsWith("/")) {
                        String str2 = (String) arrayList.get(arrayList.size() - 1);
                        C0047Bv listIterator3 = o.listIterator(o.size());
                        if (!listIterator3.hasPrevious()) {
                            arrayList.set(arrayList.size() - 1, str2);
                            uri = uri.buildUpon().path(TextUtils.join("/", arrayList)).encodedFragment(null).build();
                        } else {
                            listIterator3.previous().getClass();
                            throw new ClassCastException();
                        }
                    }
                }
                obj.d = uri;
                return new WG(obj);
            }
            throw new IOException(AbstractC0247Jn.a("Requested backend isn't registered: ", scheme));
        }
        String str3 = (String) listIterator2.next();
        if (this.b.get(str3) == null) {
            throw new IOException("Requested transform isn't registered: " + str3 + ": " + String.valueOf(uri));
        }
        throw new ClassCastException();
    }
}
