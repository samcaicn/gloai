package ca.da.ca.fa;

import java.util.ArrayList;
import java.util.LinkedList;

/* compiled from: AppLogCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedList<ca.da.ca.ia.b> f330a = new LinkedList<>();

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedList<String> f331b = new LinkedList<>();

    public static int a(ArrayList<ca.da.ca.ia.b> arrayList) {
        int size;
        LinkedList<ca.da.ca.ia.b> linkedList = f330a;
        synchronized (linkedList) {
            size = linkedList.size();
            arrayList.addAll(linkedList);
            linkedList.clear();
        }
        return size;
    }
}
