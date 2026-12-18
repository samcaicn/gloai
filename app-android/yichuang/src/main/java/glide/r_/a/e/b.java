package glide.r_.a.e;

import java.io.IOException;
import o.e0;
import o.g0;
import o.j;
import o.k;

/* compiled from: FileDownloadContract.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {

    /* compiled from: FileDownloadContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements k {
        public final /* synthetic */ InterfaceC0173b a;
        public final /* synthetic */ String b;

        public a(b bVar, InterfaceC0173b interfaceC0173b, String str) {
            this.a = interfaceC0173b;
            this.b = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:62:0x01bc  */
        /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x01fd A[Catch: IOException -> 0x01f8, TRY_LEAVE, TryCatch #3 {IOException -> 0x01f8, blocks: (B:87:0x01f4, B:73:0x01fd), top: B:86:0x01f4 }] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x020f  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x022c  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(o.j r13, o.i0 r14) {
            /*
                Method dump skipped, instructions count: 566
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.e.b.a.a(o.j, o.i0):void");
        }

        public void b(j jVar, IOException iOException) {
            this.a.a();
            g.a(iOException.getLocalizedMessage());
        }
    }

    /* compiled from: FileDownloadContract.java */
    /* renamed from: glide.r_.a.e.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface InterfaceC0173b {
        void a();

        void b(String str);

        void e(int i, long j);
    }

    public void a(String str, String str2, InterfaceC0173b interfaceC0173b) {
        g.b("文件路径: " + str2);
        g0.a aVar = new g0.a();
        aVar.k(str);
        new e0().b(aVar.b().h().b()).U(new a(this, interfaceC0173b, str2));
    }
}
