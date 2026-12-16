package f.r.a.e;

import f.r.a.e.b;
import java.util.HashMap;

/* compiled from: FileDownloadManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {
    public final HashMap<String, String> a;
    public final f.r.a.e.b b;

    /* compiled from: FileDownloadManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements b.InterfaceC0173b {
        public final /* synthetic */ String a;
        public final /* synthetic */ b.InterfaceC0173b b;

        public a(String str, b.InterfaceC0173b interfaceC0173b) {
            this.a = str;
            this.b = interfaceC0173b;
        }

        @Override // f.r.a.e.b.InterfaceC0173b
        public void a() {
            c.this.a.remove(this.a);
            b.InterfaceC0173b interfaceC0173b = this.b;
            if (interfaceC0173b != null) {
                interfaceC0173b.a();
            }
        }

        @Override // f.r.a.e.b.InterfaceC0173b
        public void b(String str) {
            c.this.a.remove(this.a);
            b.InterfaceC0173b interfaceC0173b = this.b;
            if (interfaceC0173b != null) {
                interfaceC0173b.b(str);
            }
        }

        @Override // f.r.a.e.b.InterfaceC0173b
        public void e(int i, long j) {
            b.InterfaceC0173b interfaceC0173b = this.b;
            if (interfaceC0173b != null) {
                interfaceC0173b.e(i, j);
            }
        }
    }

    /* compiled from: FileDownloadManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final c a = new c(null);
    }

    public /* synthetic */ c(a aVar) {
        this();
    }

    public static c d() {
        return b.a;
    }

    public boolean b(String str) {
        return this.a.containsKey(str);
    }

    public void c(String str, String str2, b.InterfaceC0173b interfaceC0173b) {
        if (this.a.containsKey(str)) {
            return;
        }
        this.a.put(str, str2);
        this.b.a(str, str2, new a(str, interfaceC0173b));
    }

    public c() {
        this.a = new HashMap<>();
        this.b = new f.r.a.e.b();
    }
}
