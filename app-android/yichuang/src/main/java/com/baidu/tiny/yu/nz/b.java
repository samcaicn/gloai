package com.baidu.tiny.yu.nz;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.baidu.tiny.Tiny;
import com.baidu.tiny.yu.P.c;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class b {
    private static String a;
    private static StringBuilder b = new StringBuilder();
    private static AtomicInteger c = new AtomicInteger(0);
    private static StringBuilder d = new StringBuilder();
    private static InterfaceC0002b e;

    @SuppressLint({"StaticFieldLeak"})
    private static Context f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    private static class a implements ab.yu.ab.ZP.c {
        private String a;
        private int b;
        private com.baidu.tiny.yu.P.c c;
        private int d;
        private boolean e;

        @Override // ab.yu.ab.ZP.c
        public void a() {
        }

        @Override // ab.yu.ab.ZP.c
        public void a(int i, int i2) {
            this.b = i;
            if (this.e || this.b >= this.d) {
                return;
            }
            ab.yu.Vb.a.c(this.c.c + "+" + this.c.b);
            this.e = true;
        }

        @Override // ab.yu.ab.ZP.c
        public void a(boolean z, float f) {
        }

        @Override // ab.yu.ab.ZP.c
        public void b() {
        }

        private a(com.baidu.tiny.yu.P.c cVar) {
            this.a = cVar.c + "+" + cVar.b + "_downloading";
            this.c = cVar;
            this.d = ab.yu.yu.yu.h.INSTANCE.a(this.a, -1);
        }

        @Override // ab.yu.ab.ZP.c
        public void a(int i, String str, int i2, int i3) {
            ab.yu.Hx.e.a().a(this.c.a + "+" + this.c.b, str);
            b.e();
            ab.yu.yu.ab.a.c(Tiny.TAG, "download failed : " + this.c.toString());
            ab.yu.yu.yu.h.INSTANCE.b(this.a, this.b);
        }

        @Override // ab.yu.ab.ZP.c
        public void a(int i, int i2, String str) {
            try {
                StringBuilder sb = b.d;
                sb.append(this.c.a);
                sb.append("+");
                sb.append(this.c.b);
                sb.append(";");
                File file = new File(b.a(this.c.c));
                if (!ab.yu.yu.b.a(b.f)) {
                    if (TextUtils.equals(ab.yu.yu.yu.f.a(file).toLowerCase(Locale.ROOT), this.c.e.b.toLowerCase(Locale.ROOT))) {
                        if (!com.baidu.tiny.yu.UD.b.a(b.f, file.getAbsolutePath())) {
                            b.e.a(false, "sign not match BaiDu", this.c);
                            ab.yu.yu.ab.a.b(Tiny.TAG, "sign not match BaiDu");
                            b.e();
                            return;
                        }
                    } else {
                        ab.yu.yu.ab.a.b(Tiny.TAG, "download suc, but md5 mismatch!!!, just return");
                        b.e.a(false, "download suc, but md5 mismatch!!!, just return", this.c);
                        if (file.exists() && !file.delete()) {
                            ab.yu.yu.ab.a.b(Tiny.TAG, "delete file failed");
                        }
                        b.e();
                        return;
                    }
                }
                b.e.a(true, "", this.c);
            } catch (Exception e) {
            } catch (Throwable th) {
                b.e();
                throw th;
            }
            b.e();
            ab.yu.yu.yu.h.INSTANCE.b(this.a, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.baidu.tiny.yu.nz.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public interface InterfaceC0002b {
        void a();

        void a(boolean z, String str, com.baidu.tiny.yu.P.c cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e() {
        int decrementAndGet = c.decrementAndGet();
        ab.yu.yu.ab.a.c(Tiny.TAG, "detectDownload num :" + decrementAndGet);
        if (decrementAndGet == 0) {
            e.a();
            if (d.length() > 0) {
                ab.yu.Hx.e.a().b(b.toString(), d.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, InterfaceC0002b interfaceC0002b, StringBuilder sb) {
        e = interfaceC0002b;
        f = context;
        b = sb;
        a = context.getFilesDir() + File.separator + "plugin";
        new File(a).mkdirs();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(List<com.baidu.tiny.yu.P.c> list) {
        ab.yu.yu.ab.a.c(Tiny.TAG, "begin download plugins");
        c.set(list.size());
        for (com.baidu.tiny.yu.P.c cVar : list) {
            c.a aVar = cVar.e;
            if (aVar != null && !TextUtils.isEmpty(aVar.a)) {
                ab.yu.yu.ab.a.c(Tiny.TAG, "download : " + cVar.e.toString());
                ab.yu.ab.ZP.d.a(false);
                ab.yu.ab.ZP.b a2 = ab.yu.ab.ZP.a.a(cVar.e.a, true, a(cVar.c));
                a2.a(3000);
                a2.c(3);
                a2.b(10000);
                a2.a(new a(cVar));
                ab.yu.ab.ZP.a.a(a2);
            } else {
                ab.yu.yu.ab.a.d(Tiny.TAG, "download url empty");
                e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str) {
        return a + File.separator + str + ".apk";
    }
}
