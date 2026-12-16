package yu.yu.yu.ab.yu;

import android.text.TextUtils;
import java.util.Locale;
import java.util.UUID;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class a {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public final String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k = "MD5";
    public String l = "thingidp";
    public c m = null;

    public a(String str) {
        this.f = str;
        String a = yu.yu.yu.nz.a.a("mq_finger");
        this.g = a;
        if (TextUtils.isEmpty(a)) {
            String a2 = yu.yu.yu.ab.a.a((UUID.randomUUID().toString() + System.nanoTime()).getBytes(), "SHA-1");
            this.g = a2;
            yu.yu.yu.nz.a.a("mq_finger", a2);
        }
        yu.yu.yu.ab.d.a("mqtt_finger=%s", this.g);
    }

    public void a(b bVar) {
        if (this.m != null) {
            return;
        }
        if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(this.f) && !TextUtils.isEmpty(this.h) && !TextUtils.isEmpty(this.c) && !TextUtils.isEmpty(this.b) && !TextUtils.isEmpty(this.j)) {
            f fVar = new f(this, bVar);
            this.m = fVar;
            fVar.b.connect(fVar.c);
            return;
        }
        yu.yu.yu.ab.d.b("create mq with invalid param:%s-%s", this.a, this.f);
    }

    public String b() {
        try {
            return yu.yu.yu.ab.a.a(String.format(Locale.ROOT, "%s&0&%s%s", this.b, this.k, this.j).getBytes(), this.k).toLowerCase();
        } catch (Exception e) {
            yu.yu.yu.ab.d.a(6, e.toString());
            return "";
        }
    }

    public String c() {
        return String.format(Locale.ROOT, "%s@%s|%s|0|%s", this.l, this.h, this.b, this.k);
    }

    public String a() {
        if (TextUtils.isEmpty(this.i)) {
            this.i = this.f + "_" + yu.yu.yu.ab.a.a((this.f + "_" + this.a + "_" + this.g).getBytes(), "SHA-1");
        }
        return this.i;
    }
}
