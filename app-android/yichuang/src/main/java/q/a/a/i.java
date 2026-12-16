package q.a.a;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PendingPost.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class i {
    public static final List<i> d = new ArrayList();
    public Object a;
    public p b;
    public i c;

    public i(Object obj, p pVar) {
        this.a = obj;
        this.b = pVar;
    }

    public static i a(p pVar, Object obj) {
        List<i> list = d;
        synchronized (list) {
            int size = list.size();
            if (size > 0) {
                i remove = list.remove(size - 1);
                remove.a = obj;
                remove.b = pVar;
                remove.c = null;
                return remove;
            }
            return new i(obj, pVar);
        }
    }

    public static void b(i iVar) {
        iVar.a = null;
        iVar.b = null;
        iVar.c = null;
        List<i> list = d;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(iVar);
            }
        }
    }
}
