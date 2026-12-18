package glide.w_.b.b;

import java.util.Objects;

/* compiled from: MsFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public String f81613a;

    /* renamed from: b, reason: collision with root package name */
    public int f81614b;

    /* renamed from: c, reason: collision with root package name */
    public String f81615c;

    public b(String str, int i2, String str2) {
        this.f81613a = str;
        this.f81614b = i2;
        this.f81615c = str2;
    }

    public int a() {
        return this.f81614b;
    }

    public String b() {
        return this.f81615c;
    }

    public String c() {
        return this.f81613a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f81613a, ((b) obj).f81613a);
    }

    public int hashCode() {
        String str = this.f81613a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "Filter{name='" + this.f81613a + "', iconId=" + this.f81614b + '}';
    }
}
