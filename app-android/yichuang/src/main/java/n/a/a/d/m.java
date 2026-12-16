package n.a.a.d;

import java.util.TimeZone;

/* compiled from: ZipParameters.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class m implements Cloneable {
    public int b;

    /* renamed from: f, reason: collision with root package name */
    public char[] f201f;

    /* renamed from: i, reason: collision with root package name */
    public String f204i;

    /* renamed from: k, reason: collision with root package name */
    public int f206k;

    /* renamed from: l, reason: collision with root package name */
    public String f207l;

    /* renamed from: m, reason: collision with root package name */
    public String f208m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f209n;
    public int a = 8;
    public boolean c = false;
    public boolean e = true;
    public int d = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f202g = -1;

    /* renamed from: h, reason: collision with root package name */
    public boolean f203h = true;

    /* renamed from: j, reason: collision with root package name */
    public TimeZone f205j = TimeZone.getDefault();

    public int b() {
        return this.f202g;
    }

    public int c() {
        return this.b;
    }

    public Object clone() {
        return super.clone();
    }

    public int d() {
        return this.a;
    }

    public String e() {
        return this.f207l;
    }

    public int f() {
        return this.d;
    }

    public String g() {
        return this.f208m;
    }

    public char[] h() {
        return this.f201f;
    }

    public String i() {
        return this.f204i;
    }

    public int j() {
        return this.f206k;
    }

    public TimeZone k() {
        return this.f205j;
    }

    public boolean l() {
        return this.c;
    }

    public boolean m() {
        return this.f203h;
    }

    public boolean n() {
        return this.e;
    }

    public boolean o() {
        return this.f209n;
    }

    public void p(int i2) {
        this.f202g = i2;
    }

    public void q(int i2) {
        this.b = i2;
    }

    public void r(int i2) {
        this.a = i2;
    }

    public void s(String str) {
        this.f207l = str;
    }

    public void t(boolean z) {
        this.c = z;
    }

    public void u(int i2) {
        this.d = i2;
    }

    public void v(String str) {
        if (str == null) {
            return;
        }
        w(str.toCharArray());
    }

    public void w(char[] cArr) {
        this.f201f = cArr;
    }

    public void x(int i2) {
        this.f206k = i2;
    }
}
