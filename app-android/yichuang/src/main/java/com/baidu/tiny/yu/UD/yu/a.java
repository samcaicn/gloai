package com.baidu.tiny.yu.UD.yu;

import android.content.IntentFilter;
import com.baidu.tiny.yu.P.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public enum a {
    INS;

    private Map<String, Map<String, List<IntentFilter>>> c = new HashMap();
    private Map<String, Map<String, List<IntentFilter>>> d = new HashMap();
    private Map<String, Map<String, List<IntentFilter>>> e = new HashMap();
    private Map<String, Set<String>> f = new HashMap();
    private Map<String, Set<String>> g = new HashMap();

    a() {
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.baidu.tiny.yu.UD.yu.b b(java.lang.String r6) {
        /*
            r5 = this;
            com.baidu.tiny.yu.UD.yu.b r0 = new com.baidu.tiny.yu.UD.yu.b
            r0.<init>()
            r1 = 0
            javax.xml.parsers.SAXParserFactory r2 = javax.xml.parsers.SAXParserFactory.newInstance()     // Catch: java.lang.Throwable -> L18
            javax.xml.parsers.SAXParser r2 = r2.newSAXParser()     // Catch: java.lang.Throwable -> L18
            org.xml.sax.XMLReader r2 = r2.getXMLReader()     // Catch: java.lang.Throwable -> L18
            r2.setContentHandler(r0)     // Catch: java.lang.Throwable -> L16
            goto L24
        L16:
            r3 = move-exception
            goto L1b
        L18:
            r2 = move-exception
            r3 = r2
            r2 = r1
        L1b:
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "tiny"
            ab.yu.yu.ab.a.d(r4, r3)
        L24:
            if (r2 == 0) goto L56
            java.io.StringReader r3 = new java.io.StringReader     // Catch: java.lang.Throwable -> L3d java.lang.Throwable -> L3f
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L3d java.lang.Throwable -> L3f
            org.xml.sax.InputSource r6 = new org.xml.sax.InputSource     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3a
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3a
            r2.parse(r6)     // Catch: java.lang.Throwable -> L37 java.lang.Throwable -> L3a
            r3.close()
            goto L56
        L37:
            r6 = move-exception
            r1 = r3
            goto L50
        L3a:
            r6 = move-exception
            r1 = r3
            goto L40
        L3d:
            r6 = move-exception
            goto L50
        L3f:
            r6 = move-exception
        L40:
            java.lang.String r2 = "tiny"
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L4f
            ab.yu.yu.ab.a.d(r2, r6)     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L56
            r1.close()
            goto L56
        L4f:
            r6 = move-exception
        L50:
            if (r1 == 0) goto L55
            r1.close()
        L55:
            throw r6
        L56:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.tiny.yu.UD.yu.a.b(java.lang.String):com.baidu.tiny.yu.UD.yu.b");
    }

    public void a(c cVar, String str) {
        b b2 = b(str);
        HashMap hashMap = new HashMap();
        a(this.c, hashMap, cVar);
        a(cVar.a(), hashMap, b2.a(), this.f);
        HashMap hashMap2 = new HashMap();
        a(this.d, hashMap2, cVar);
        a(cVar.a(), hashMap2, b2.c(), this.g);
        HashMap hashMap3 = new HashMap();
        a(this.e, hashMap3, cVar);
        a(cVar.a(), hashMap3, b2.b(), null);
    }

    private void a(Map<String, Map<String, List<IntentFilter>>> map, Map<String, List<IntentFilter>> map2, c cVar) {
        map.put(cVar.a(), map2);
    }

    private void a(String str, Map<String, List<IntentFilter>> map, List<com.baidu.tiny.yu.UD.yu.yu.a> list, Map<String, Set<String>> map2) {
        if (list != null) {
            for (com.baidu.tiny.yu.UD.yu.yu.a aVar : list) {
                a(aVar, map);
                a(str, aVar, map2);
            }
        }
    }

    private void a(com.baidu.tiny.yu.UD.yu.yu.a aVar, Map<String, List<IntentFilter>> map) {
        String str = aVar.a;
        List<IntentFilter> list = map.get(str);
        if (list == null) {
            list = new ArrayList<>();
            map.put(str, list);
        }
        List<IntentFilter> list2 = aVar.b;
        if (list2 != null) {
            list.addAll(list2);
        }
    }

    private void a(String str, com.baidu.tiny.yu.UD.yu.yu.a aVar, Map<String, Set<String>> map) {
        List<IntentFilter> list;
        if (map == null || (list = aVar.b) == null) {
            return;
        }
        Iterator<IntentFilter> it = list.iterator();
        while (it.hasNext()) {
            Iterator<String> actionsIterator = it.next().actionsIterator();
            while (actionsIterator.hasNext()) {
                String next = actionsIterator.next();
                Set<String> set = map.get(next);
                if (set == null) {
                    set = new HashSet<>();
                    map.put(next, set);
                }
                set.add(str);
            }
        }
    }

    public Map<String, List<IntentFilter>> a(String str) {
        return this.e.get(str);
    }
}
