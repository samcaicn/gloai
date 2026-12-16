package q.a.b.j;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.greenrobot.greendao.DaoException;
import q.a.b.j.h;

/* compiled from: WhereCollector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class g<T> {
    public final q.a.b.a<T, ?> a;
    public final List<h> b = new ArrayList();

    public g(q.a.b.a<T, ?> aVar, String str) {
        this.a = aVar;
    }

    public void a(h hVar, h... hVarArr) {
        c(hVar);
        this.b.add(hVar);
        for (h hVar2 : hVarArr) {
            c(hVar2);
            this.b.add(hVar2);
        }
    }

    public void b(StringBuilder sb, String str, List<Object> list) {
        ListIterator<h> listIterator = this.b.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb.append(" AND ");
            }
            h next = listIterator.next();
            next.b(sb, str);
            next.a(list);
        }
    }

    public void c(h hVar) {
        if (hVar instanceof h.b) {
            d(((h.b) hVar).d);
        }
    }

    public void d(q.a.b.f fVar) {
        q.a.b.a<T, ?> aVar = this.a;
        if (aVar != null) {
            q.a.b.f[] t2 = aVar.t();
            int length = t2.length;
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (fVar == t2[i2]) {
                    z = true;
                    break;
                }
                i2++;
            }
            if (z) {
                return;
            }
            throw new DaoException("Property '" + fVar.c + "' is not part of " + this.a);
        }
    }

    public boolean e() {
        return this.b.isEmpty();
    }
}
