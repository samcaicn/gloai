package f.c.c.a.a.c;

import java.text.SimpleDateFormat;
import java.util.Calendar;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a {
    public String a;
    public String b;

    /* renamed from: c, reason: collision with root package name */
    public String f822c;

    /* renamed from: d, reason: collision with root package name */
    public String f823d;

    /* renamed from: e, reason: collision with root package name */
    public String f824e;

    /* renamed from: f, reason: collision with root package name */
    public String f825f;
    public String g;

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.a = str;
        this.b = str2;
        this.f822c = str3;
        this.f823d = str4;
        this.f824e = str5;
        this.f825f = str6;
        this.g = str7;
    }

    public final String toString() {
        StringBuilder sb;
        String str;
        StringBuilder sb2;
        String str2;
        StringBuilder sb3;
        String str3;
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Calendar.getInstance().getTime()));
        stringBuffer.append("," + this.a);
        stringBuffer.append("," + this.b);
        stringBuffer.append("," + this.f822c);
        stringBuffer.append("," + this.f823d);
        if (f.c.c.a.a.a.b.d(this.f824e) || this.f824e.length() < 20) {
            sb = new StringBuilder(",");
            str = this.f824e;
        } else {
            sb = new StringBuilder(",");
            str = this.f824e.substring(0, 20);
        }
        sb.append(str);
        stringBuffer.append(sb.toString());
        if (f.c.c.a.a.a.b.d(this.f825f) || this.f825f.length() < 20) {
            sb2 = new StringBuilder(",");
            str2 = this.f825f;
        } else {
            sb2 = new StringBuilder(",");
            str2 = this.f825f.substring(0, 20);
        }
        sb2.append(str2);
        stringBuffer.append(sb2.toString());
        if (f.c.c.a.a.a.b.d(this.g) || this.g.length() < 20) {
            sb3 = new StringBuilder(",");
            str3 = this.g;
        } else {
            sb3 = new StringBuilder(",");
            str3 = this.g.substring(0, 20);
        }
        sb3.append(str3);
        stringBuffer.append(sb3.toString());
        return stringBuffer.toString();
    }
}
