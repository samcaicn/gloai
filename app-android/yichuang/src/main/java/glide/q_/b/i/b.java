package glide.q_.b.i;

import android.content.Context;
import android.graphics.Bitmap;
import com.lansosdk.svga.SVGAParser;
import com.lansosdk.svga.SVGAVideoEntity;
import glide.a_.c_.j;
import glide.q_.b.e;
import glide.q_.b.j.d;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: TestSvgaDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b implements Runnable, j {
    public final String a;
    public int b;
    public int c;
    public InterfaceC0171b g;
    public Context i;
    public c k;
    public boolean l;
    public int m;
    public long d = 0;
    public long e = -1;

    /* renamed from: f, reason: collision with root package name */
    public final List<glide.q_.b.i.a> f348f = new ArrayList();
    public final List<String> h = new ArrayList();
    public volatile int j = 1;
    public long n = 0;

    /* compiled from: TestSvgaDecoder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements SVGAParser.c {
        public final /* synthetic */ SVGAParser a;
        public final /* synthetic */ e b;
        public final /* synthetic */ String c;

        /* compiled from: TestSvgaDecoder.java */
        /* renamed from: glide.q_.b.i.b$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0169a implements Runnable {

            /* compiled from: TestSvgaDecoder.java */
            /* renamed from: glide.q_.b.i.b$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0170a implements e.a {
                public C0170a() {
                }

                @Override // glide.q_.b.e.a
                public void a(Bitmap bitmap, long j) {
                    String str = a.this.c + File.separator + j + ".png";
                    b.this.h.add(str);
                    b.this.s(bitmap, str);
                    b.this.e = j;
                    b.this.f348f.add(new glide.q_.b.i.a(str, b.this.e));
                    if (b.this.f348f.size() != 1 || b.this.g == null) {
                        return;
                    }
                    b.this.g.a(b.this.d);
                }
            }

            public RunnableC0169a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                aVar.b.e(new C0170a(), b.this.b, b.this.c);
            }
        }

        public a(SVGAParser sVGAParser, e eVar, String str) {
            this.a = sVGAParser;
            this.b = eVar;
            this.c = str;
        }

        @Override // com.lansosdk.svga.SVGAParser.c
        public void a() {
        }

        @Override // com.lansosdk.svga.SVGAParser.c
        public void b(SVGAVideoEntity sVGAVideoEntity) {
            if (sVGAVideoEntity == null) {
                return;
            }
            int b = (int) sVGAVideoEntity.o().b();
            int a = (int) sVGAVideoEntity.o().a();
            b.this.b = b;
            b.this.c = a;
            this.a.z(b.this.b, b.this.c);
            long l = (sVGAVideoEntity.l() / sVGAVideoEntity.k()) * 1000 * 1000;
            if (l > 10000000) {
                l = 10000000;
            }
            b.this.d = l;
            this.b.c(sVGAVideoEntity);
            if (!d.d(this.c)) {
                d.a(this.c);
            }
            glide.q_.b.j.e.a().b(new RunnableC0169a());
        }
    }

    /* compiled from: TestSvgaDecoder.java */
    /* renamed from: glide.q_.b.i.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface InterfaceC0171b {
        void a(long j);
    }

    /* compiled from: TestSvgaDecoder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a();
    }

    public b(Context context, String str) {
        this.i = context;
        this.a = str;
        SVGAParser.i.b().u(context);
    }

    public boolean a(byte[] bArr, long j) {
        if (this.f348f.size() == 0) {
            return false;
        }
        long j2 = this.e;
        if (j > j2 && j2 > 0) {
            while (true) {
                long j3 = this.e;
                if (j <= j3) {
                    break;
                }
                j -= j3;
            }
        }
        String o = o(j);
        if (o != null) {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(o));
                bufferedInputStream.read(bArr);
                bufferedInputStream.close();
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public int getHeight() {
        return this.c;
    }

    public int getWidth() {
        return this.b;
    }

    public String n(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes("UTF-8"));
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public final String o(long j) {
        if (j == 0) {
            this.m = 0;
            return this.f348f.get(0).a;
        }
        if (this.j == 2 && this.m == this.f348f.size() - 1) {
            return this.f348f.get(r6.size() - 1).a;
        }
        if (this.j == 3 && this.m == this.f348f.size() - 1) {
            c cVar = this.k;
            if (cVar != null) {
                cVar.a();
            }
            return this.f348f.get(r6.size() - 1).a;
        }
        for (int i = 0; i < this.f348f.size(); i++) {
            glide.q_.b.i.a aVar = this.f348f.get(i);
            if (aVar.b >= j) {
                this.m = i;
                return aVar.a;
            }
        }
        this.m = this.f348f.size() - 1;
        return this.f348f.get(r6.size() - 1).a;
    }

    public String p(long j) {
        if (this.f348f.size() == 0) {
            return "";
        }
        if (j == 0) {
            this.n = this.f348f.get(0).b;
            return this.f348f.get(0).a;
        }
        for (int i = 0; i < this.f348f.size(); i++) {
            glide.q_.b.i.a aVar = this.f348f.get(i);
            long j2 = aVar.b;
            if (j2 >= j) {
                this.n = j2;
                return aVar.a;
            }
        }
        int size = this.f348f.size() - 1;
        this.n = this.f348f.get(size).b;
        return this.f348f.get(size).a;
    }

    public long q() {
        return this.n;
    }

    public void r() {
        String str = this.i.getExternalFilesDir("svga").getAbsolutePath() + File.separator + n(this.a);
        d.b(str, true);
        e eVar = new e();
        SVGAParser b = SVGAParser.i.b();
        b.r(this.a, new a(b, eVar, str), null);
    }

    public void release() {
        try {
            List<String> list = this.h;
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    d.c(it.next());
                }
                this.h.clear();
            }
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            r();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void s(Bitmap bitmap, String str) {
        try {
            if (this.l) {
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                bitmap.compress(Bitmap.CompressFormat.PNG, 60, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            } else {
                glide.q_.b.i.c cVar = new glide.q_.b.i.c(str);
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bitmap.getRowBytes() * bitmap.getHeight());
                bitmap.copyPixelsToBuffer(allocateDirect);
                cVar.b(allocateDirect);
            }
        } catch (Exception unused) {
        }
    }

    public void t(InterfaceC0171b interfaceC0171b) {
        this.g = interfaceC0171b;
    }

    public void u(c cVar) {
        this.k = cVar;
    }

    public void v(int i) {
        this.j = i;
    }

    public void w(boolean z) {
        this.l = z;
    }
}
