package q.b.f;

import java.util.Iterator;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.jsoup.select.NodeFilter;
import q.b.d.m;

/* compiled from: NodeTraversor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class f {
    public static NodeFilter.FilterResult a(NodeFilter nodeFilter, m mVar) {
        m mVar2 = mVar;
        int i2 = 0;
        while (mVar2 != null) {
            NodeFilter.FilterResult a = nodeFilter.a(mVar2, i2);
            if (a == NodeFilter.FilterResult.STOP) {
                return a;
            }
            if (a == NodeFilter.FilterResult.CONTINUE && mVar2.o() > 0) {
                mVar2 = mVar2.n(0);
                i2++;
            } else {
                while (mVar2.G() == null && i2 > 0) {
                    NodeFilter.FilterResult filterResult = NodeFilter.FilterResult.CONTINUE;
                    if ((a == filterResult || a == NodeFilter.FilterResult.SKIP_CHILDREN) && (a = nodeFilter.b(mVar2, i2)) == NodeFilter.FilterResult.STOP) {
                        return a;
                    }
                    m Q = mVar2.Q();
                    i2--;
                    if (a == NodeFilter.FilterResult.REMOVE) {
                        mVar2.X();
                    }
                    a = filterResult;
                    mVar2 = Q;
                }
                if ((a == NodeFilter.FilterResult.CONTINUE || a == NodeFilter.FilterResult.SKIP_CHILDREN) && (a = nodeFilter.b(mVar2, i2)) == NodeFilter.FilterResult.STOP) {
                    return a;
                }
                if (mVar2 == mVar) {
                    return a;
                }
                m G = mVar2.G();
                if (a == NodeFilter.FilterResult.REMOVE) {
                    mVar2.X();
                }
                mVar2 = G;
            }
        }
        return NodeFilter.FilterResult.CONTINUE;
    }

    public static void b(NodeFilter nodeFilter, Elements elements) {
        q.b.b.e.k(nodeFilter);
        q.b.b.e.k(elements);
        Iterator it = elements.iterator();
        while (it.hasNext() && a(nodeFilter, (Element) it.next()) != NodeFilter.FilterResult.STOP) {
        }
    }

    public static void c(h hVar, m mVar) {
        q.b.b.e.k(hVar);
        q.b.b.e.k(mVar);
        m mVar2 = mVar;
        int i2 = 0;
        while (mVar2 != null) {
            m Q = mVar2.Q();
            int o2 = Q != null ? Q.o() : 0;
            m G = mVar2.G();
            hVar.a(mVar2, i2);
            if (Q != null && !mVar2.B()) {
                if (o2 == Q.o()) {
                    mVar2 = Q.n(mVar2.h0());
                } else if (G == null) {
                    i2--;
                    mVar2 = Q;
                } else {
                    mVar2 = G;
                }
            }
            if (mVar2.o() > 0) {
                mVar2 = mVar2.n(0);
                i2++;
            } else {
                while (mVar2.G() == null && i2 > 0) {
                    hVar.b(mVar2, i2);
                    mVar2 = mVar2.Q();
                    i2--;
                }
                hVar.b(mVar2, i2);
                if (mVar2 == mVar) {
                    return;
                } else {
                    mVar2 = mVar2.G();
                }
            }
        }
    }

    public static void d(h hVar, Elements elements) {
        q.b.b.e.k(hVar);
        q.b.b.e.k(elements);
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            c(hVar, (Element) it.next());
        }
    }
}
