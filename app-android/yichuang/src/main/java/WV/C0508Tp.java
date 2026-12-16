package WV;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Tp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0508Tp {
    public final ArrayList a = new ArrayList();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public C0378Op d;

    public final void a(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        if (!this.a.contains(abstractComponentCallbacksC1117gp)) {
            synchronized (this.a) {
                this.a.add(abstractComponentCallbacksC1117gp);
            }
            abstractComponentCallbacksC1117gp.k = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + abstractComponentCallbacksC1117gp);
    }

    public final AbstractComponentCallbacksC1117gp b(String str) {
        C0482Sp c0482Sp = (C0482Sp) this.b.get(str);
        if (c0482Sp != null) {
            return c0482Sp.c;
        }
        return null;
    }

    public final AbstractComponentCallbacksC1117gp c(String str) {
        for (C0482Sp c0482Sp : this.b.values()) {
            if (c0482Sp != null) {
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c0482Sp.c;
                if (!str.equals(abstractComponentCallbacksC1117gp.e)) {
                    abstractComponentCallbacksC1117gp = abstractComponentCallbacksC1117gp.v.c.c(str);
                }
                if (abstractComponentCallbacksC1117gp != null) {
                    return abstractComponentCallbacksC1117gp;
                }
            }
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (C0482Sp c0482Sp : this.b.values()) {
            if (c0482Sp != null) {
                arrayList.add(c0482Sp);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (C0482Sp c0482Sp : this.b.values()) {
            if (c0482Sp != null) {
                arrayList.add(c0482Sp.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List f() {
        ArrayList arrayList;
        if (this.a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.a) {
            arrayList = new ArrayList(this.a);
        }
        return arrayList;
    }

    public final void g(C0482Sp c0482Sp) {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c0482Sp.c;
        String str = abstractComponentCallbacksC1117gp.e;
        HashMap hashMap = this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(abstractComponentCallbacksC1117gp.e, c0482Sp);
    }

    public final void h(C0482Sp c0482Sp) {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c0482Sp.c;
        if (abstractComponentCallbacksC1117gp.C) {
            C0378Op c0378Op = this.d;
            if (!c0378Op.g) {
                c0378Op.b.remove(abstractComponentCallbacksC1117gp.e);
            }
        }
        HashMap hashMap = this.b;
        if (hashMap.get(abstractComponentCallbacksC1117gp.e) != c0482Sp) {
            return;
        }
    }

    public final Bundle i(String str, Bundle bundle) {
        HashMap hashMap = this.c;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }
}
