package com.ss.optimizer.live.sdk.dns;

import androidx.collection.ArrayMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OptRecord.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h {
    public final String a;
    private k c;

    /* renamed from: d, reason: collision with root package name */
    private k f1065d;

    /* renamed from: e, reason: collision with root package name */
    private ReentrantLock f1066e = new ReentrantLock();

    /* renamed from: f, reason: collision with root package name */
    private final List<String> f1067f = new ArrayList(10);

    /* renamed from: g, reason: collision with root package name */
    private final Map<String, i> f1068g = new ArrayMap();
    private final List<String> h = new ArrayList();
    private String i = null;
    private final Random b = new Random(System.currentTimeMillis());

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(String str) {
        this.a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a() {
        this.f1066e.lock();
        List<String> list = this.h;
        if (list != null && !list.isEmpty()) {
            List<String> list2 = this.h;
            String str = (String) ZeusTransformUtils.preCheckCast(list2.get(this.b.nextInt(list2.size())), String.class, "com.byted.broadcast.lite");
            this.f1066e.unlock();
            return str;
        }
        k kVar = this.c;
        if (kVar != null && kVar.b != null && !this.c.b.isEmpty()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(this.c.b.get(0), String.class, "com.byted.broadcast.lite");
            this.f1066e.unlock();
            return str2;
        }
        k kVar2 = this.f1065d;
        if (kVar2 != null && kVar2.b != null && !this.f1065d.b.isEmpty()) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(this.f1065d.b.get(this.b.nextInt(this.f1065d.b.size())), String.class, "com.byted.broadcast.lite");
            this.f1066e.unlock();
            return str3;
        }
        this.f1066e.unlock();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<String> b() {
        this.f1066e.lock();
        ArrayList arrayList = new ArrayList();
        k kVar = this.f1065d;
        if (kVar != null && kVar.b != null && !this.f1065d.b.isEmpty()) {
            arrayList.addAll(this.f1065d.b);
        }
        this.f1066e.unlock();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<String> c() {
        this.f1066e.lock();
        ArrayList arrayList = new ArrayList();
        k kVar = this.c;
        if (kVar != null && kVar.b != null && !this.c.b.isEmpty()) {
            arrayList.addAll(this.c.b);
        }
        this.f1066e.unlock();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a(String str) {
        k kVar = this.c;
        if (kVar == null || kVar.b == null) {
            return null;
        }
        return this.c.b.contains(str) ? this.i : "local_dns";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(k kVar) {
        this.f1066e.lock();
        this.c = kVar;
        this.f1066e.unlock();
        return f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str) {
        this.i = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(k kVar) {
        this.f1066e.lock();
        this.f1065d = kVar;
        this.f1066e.unlock();
        return f();
    }

    public k d() {
        return this.f1065d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<String> e() {
        return Collections.unmodifiableList(this.f1067f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(i iVar) {
        this.f1068g.put(iVar.a, iVar);
        boolean z = this.f1068g.size() == this.f1067f.size();
        if (z) {
            ArrayList arrayList = new ArrayList(this.f1067f);
            Collections.sort(arrayList, new Comparator<String>() { // from class: com.ss.optimizer.live.sdk.dns.h.1
                @Override // java.util.Comparator
                public /* synthetic */ int compare(String str, String str2) {
                    return a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(str2, String.class, "com.byted.broadcast.lite"));
                }

                public int a(String str, String str2) {
                    i iVar2 = (i) ZeusTransformUtils.preCheckCast(h.this.f1068g.get(str), i.class, "com.byted.broadcast.lite");
                    i iVar3 = (i) ZeusTransformUtils.preCheckCast(h.this.f1068g.get(str2), i.class, "com.byted.broadcast.lite");
                    if (iVar2 == null && iVar3 == null) {
                        return 0;
                    }
                    if (iVar2 == null) {
                        return 1;
                    }
                    if (iVar3 == null) {
                        return -1;
                    }
                    int signum = (int) Math.signum(iVar2.c - iVar3.c);
                    return signum == 0 ? (int) Math.signum(iVar2.f1069d - iVar3.f1069d) : signum;
                }
            });
            this.h.clear();
            if (arrayList.size() <= 3) {
                this.h.addAll(arrayList);
            } else {
                this.h.addAll(arrayList.subList(0, 3));
            }
        }
        return z;
    }

    private boolean f() {
        this.f1067f.clear();
        k kVar = this.c;
        if (kVar == null || this.f1065d == null) {
            return false;
        }
        if (kVar.b.size() > 5) {
            this.f1067f.addAll(this.c.b.subList(0, 5));
        } else {
            this.f1067f.addAll(this.c.b);
        }
        ArrayList arrayList = new ArrayList(this.f1065d.b);
        arrayList.removeAll(this.c.b);
        int size = 10 - this.f1067f.size();
        if (arrayList.size() >= size) {
            this.f1067f.addAll(arrayList.subList(0, size));
            return true;
        }
        this.f1067f.addAll(arrayList);
        int size2 = 10 - this.f1067f.size();
        if (this.c.b.size() - 5 > size2) {
            this.f1067f.addAll(this.c.b.subList(5, size2 + 5));
            return true;
        }
        if (this.c.b.size() - 5 <= 0) {
            return true;
        }
        this.f1067f.addAll(this.c.b.subList(5, this.c.b.size()));
        return true;
    }
}
