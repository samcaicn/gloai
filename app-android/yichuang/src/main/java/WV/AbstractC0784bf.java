package WV;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: WV.bf, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0784bf extends Cif {
    public static List b(Iterable iterable) {
        ArrayList arrayList;
        Object next;
        boolean z = iterable instanceof Collection;
        C0037Bl c0037Bl = C0037Bl.a;
        if (z) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return new ArrayList(collection);
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = collection.iterator().next();
                }
                return Collections.singletonList(next);
            }
        } else {
            if (z) {
                arrayList = new ArrayList((Collection) iterable);
            } else {
                arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            int size2 = arrayList.size();
            if (size2 != 0) {
                if (size2 != 1) {
                    return arrayList;
                }
                return Collections.singletonList(arrayList.get(0));
            }
        }
        return c0037Bl;
    }

    public static Set c(ArrayList arrayList) {
        C0089Dl c0089Dl = C0089Dl.a;
        int size = arrayList.size();
        if (size != 0) {
            int i = 0;
            if (size != 1) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1909tB.a(arrayList.size()));
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    linkedHashSet.add(obj);
                }
                return linkedHashSet;
            }
            return Collections.singleton(arrayList.get(0));
        }
        return c0089Dl;
    }
}
