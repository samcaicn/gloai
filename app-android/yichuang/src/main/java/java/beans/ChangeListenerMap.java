package java.beans;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EventListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
abstract class ChangeListenerMap<L extends EventListener> {
    private Map<String, L[]> map;

    public abstract L extract(L l);

    protected abstract L[] newArray(int i);

    protected abstract L newProxy(String str, L l);

    public final synchronized void add(String name, L listener) {
        int size;
        if (this.map == null) {
            this.map = new HashMap();
        }
        L[] array = this.map.get(name);
        if (array != null) {
            size = array.length;
        } else {
            size = 0;
        }
        L[] clone = newArray(size + 1);
        clone[size] = listener;
        if (array != null) {
            System.arraycopy(array, 0, clone, 0, size);
        }
        this.map.put(name, clone);
    }

    public final synchronized void remove(String name, L listener) {
        L[] array;
        if (this.map != null && (array = this.map.get(name)) != null) {
            int i = 0;
            while (true) {
                if (i >= array.length) {
                    break;
                }
                if (!listener.equals(array[i])) {
                    i++;
                } else {
                    int size = array.length - 1;
                    if (size > 0) {
                        L[] clone = newArray(size);
                        System.arraycopy(array, 0, clone, 0, i);
                        System.arraycopy(array, i + 1, clone, i, size - i);
                        this.map.put(name, clone);
                    } else {
                        this.map.remove(name);
                        if (this.map.isEmpty()) {
                            this.map = null;
                        }
                    }
                }
            }
        }
    }

    public final synchronized L[] get(String name) {
        L[] lArr;
        if (this.map != null) {
            lArr = this.map.get(name);
        } else {
            lArr = null;
        }
        return lArr;
    }

    public final void set(String name, L[] listeners) {
        if (listeners != null) {
            if (this.map == null) {
                this.map = new HashMap();
            }
            this.map.put(name, listeners);
        } else if (this.map != null) {
            this.map.remove(name);
            if (this.map.isEmpty()) {
                this.map = null;
            }
        }
    }

    public final synchronized L[] getListeners() {
        if (this.map == null) {
            return newArray(0);
        }
        ArrayList arrayList = new ArrayList();
        L[] lArr = this.map.get(null);
        if (lArr != null) {
            for (L l : lArr) {
                arrayList.add(l);
            }
        }
        for (Map.Entry<String, L[]> entry : this.map.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                for (L l2 : entry.getValue()) {
                    arrayList.add(newProxy(key, l2));
                }
            }
        }
        return (L[]) ((EventListener[]) arrayList.toArray(newArray(arrayList.size())));
    }

    public final L[] getListeners(String str) {
        L[] lArr;
        if (str != null && (lArr = get(str)) != null) {
            return (L[]) ((EventListener[]) lArr.clone());
        }
        return newArray(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001b, code lost:
    
        if (r3.map.get(r4) != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean hasListeners(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.Map<java.lang.String, L extends java.util.EventListener[]> r0 = r3.map     // Catch: java.lang.Throwable -> L20
            r1 = 0
            if (r0 != 0) goto L8
            monitor-exit(r3)
            return r1
        L8:
            java.util.Map<java.lang.String, L extends java.util.EventListener[]> r0 = r3.map     // Catch: java.lang.Throwable -> L20
            r2 = 0
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L20
            java.util.EventListener[] r0 = (java.util.EventListener[]) r0     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto L1d
            if (r4 == 0) goto L1e
            java.util.Map<java.lang.String, L extends java.util.EventListener[]> r2 = r3.map     // Catch: java.lang.Throwable -> L20
            java.lang.Object r2 = r2.get(r4)     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto L1e
        L1d:
            r1 = 1
        L1e:
            monitor-exit(r3)
            return r1
        L20:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: java.beans.ChangeListenerMap.hasListeners(java.lang.String):boolean");
    }

    public final Set<Map.Entry<String, L[]>> getEntries() {
        if (this.map != null) {
            return this.map.entrySet();
        }
        return Collections.emptySet();
    }
}
