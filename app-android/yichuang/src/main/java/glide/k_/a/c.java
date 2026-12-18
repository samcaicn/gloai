package glide.k_.a;

import java.io.File;

/* compiled from: Config.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {
    public final File a;
    public final glide.k_.a.q.c b;

    /* renamed from: c, reason: collision with root package name */
    public final glide.k_.a.q.a f1388c;

    /* renamed from: d, reason: collision with root package name */
    public final glide.k_.a.s.c f1389d;

    /* renamed from: e, reason: collision with root package name */
    public final glide.k_.a.r.b f1390e;

    public c(File file, glide.k_.a.q.c cVar, glide.k_.a.q.a aVar, glide.k_.a.s.c cVar2, glide.k_.a.r.b bVar) {
        this.a = file;
        this.b = cVar;
        this.f1388c = aVar;
        this.f1389d = cVar2;
        this.f1390e = bVar;
    }

    public File a(String str) {
        return new File(this.a, this.b.a(str));
    }
}
