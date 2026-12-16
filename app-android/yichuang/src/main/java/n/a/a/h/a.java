package n.a.a.h;

import java.util.ArrayList;
import n.a.a.d.m;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: ZipEngine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a extends Thread {
    public final /* synthetic */ b a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ m c;
    public final /* synthetic */ n.a.a.e.a d;

    public a(b bVar, String str, ArrayList arrayList, m mVar, n.a.a.e.a aVar) {
        super(str);
        this.a = bVar;
        this.b = arrayList;
        this.c = mVar;
        this.d = aVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.a.g(this.b, this.c, this.d);
        } catch (ZipException unused) {
        }
    }
}
