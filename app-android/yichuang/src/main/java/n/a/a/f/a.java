package n.a.a.f;

import java.util.ArrayList;
import n.a.a.d.h;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: Unzip.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a extends Thread {
    public final /* synthetic */ b a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ h c;
    public final /* synthetic */ n.a.a.e.a d;
    public final /* synthetic */ String e;

    public a(b bVar, String str, ArrayList arrayList, h hVar, n.a.a.e.a aVar, String str2) {
        super(str);
        this.a = bVar;
        this.b = arrayList;
        this.d = aVar;
        this.e = str2;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.a.e(this.b, this.c, this.d, this.e);
            this.d.c();
        } catch (ZipException unused) {
        }
    }
}
