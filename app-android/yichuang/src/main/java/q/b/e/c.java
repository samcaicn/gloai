package q.b.e;

/* compiled from: ParseError.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class c {
    public String a;
    public String b;

    public c(a aVar, String str) {
        aVar.Q();
        this.a = aVar.w();
        this.b = str;
    }

    public String toString() {
        return "<" + this.a + ">: " + this.b;
    }

    public c(a aVar, String str, Object... objArr) {
        aVar.Q();
        this.a = aVar.w();
        this.b = String.format(str, objArr);
    }
}
