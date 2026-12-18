package cn.sharesdk.framework.a_.b_;

import com.mob.MobSDK;

/* compiled from: BaseEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class e {

    /* renamed from: e, reason: collision with root package name */
    public long f97e;

    /* renamed from: f, reason: collision with root package name */
    public String f98f;
    public String g;
    public int h;
    public String i;
    public int j;
    public String k;
    public String l;
    public String m;
    public String n;

    public abstract String a();

    public abstract void a(long j);

    public abstract int b();

    public abstract int c();

    public abstract long d();

    public abstract long e();

    public abstract void f();

    public boolean g() {
        int b = b();
        int c2 = c();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - e() < b) {
            return d() < ((long) c2);
        }
        a(currentTimeMillis);
        return true;
    }

    public void h() {
        f();
    }

    public String toString() {
        return a() + ':' + this.f97e + '|' + this.f98f + '|' + MobSDK.getAppkey() + '|' + this.g + '|' + this.h + '|' + this.i + '|' + this.j + '|' + this.k;
    }
}
