package q.b.e;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.ParseErrorList;
import q.b.d.m;

/* compiled from: Parser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class e {
    public i a;
    public d c;
    public boolean d = false;
    public ParseErrorList b = ParseErrorList.noTracking();

    public e(i iVar) {
        this.a = iVar;
        this.c = iVar.c();
    }

    public static e c() {
        return new e(new b());
    }

    public static e l() {
        return new e(new j());
    }

    public ParseErrorList a() {
        return this.b;
    }

    public i b() {
        return this.a;
    }

    public boolean d(String str) {
        return b().f(str);
    }

    public boolean e() {
        return this.b.getMaxSize() > 0;
    }

    public boolean f() {
        return this.d;
    }

    public List<m> g(String str, Element element, String str2) {
        return this.a.j(str, element, str2, this);
    }

    public Document h(Reader reader, String str) {
        return this.a.i(reader, str, this);
    }

    public Document i(String str, String str2) {
        return this.a.i(new StringReader(str), str2, this);
    }

    public d j() {
        return this.c;
    }

    public e k(d dVar) {
        this.c = dVar;
        return this;
    }
}
