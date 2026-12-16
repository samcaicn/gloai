package ca.da.ca.da;

import android.text.TextUtils;
import ca.da.ca.ia.h;
import java.util.ArrayList;

/* compiled from: Engine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f318a;

    /* compiled from: Engine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = b.this.f318a;
            cVar.a(cVar.i);
        }
    }

    public b(c cVar) {
        this.f318a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h a2;
        a2 = this.f318a.a();
        if (a2 != null) {
            try {
                ArrayList<ca.da.ca.ia.b> arrayList = new ArrayList<>();
                arrayList.add(a2);
                this.f318a.b().a(arrayList);
                String b2 = this.f318a.f.b();
                if (this.f318a.g == null || TextUtils.isEmpty(b2)) {
                    return;
                }
                this.f318a.g.post(new a());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
