package com.ss.android.videoshop.e.a;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.b.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* compiled from: BaseVideoLayerHost.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements com.ss.android.videoshop.e.b {

    /* renamed from: f, reason: collision with root package name */
    private a f400f;
    private e l;
    private final SparseArray<TreeSet<com.ss.android.videoshop.e.a>> a = new SparseArray<>();
    private final SparseArray<TreeSet<com.ss.android.videoshop.e.a>> b = new SparseArray<>();
    private final SparseArray<com.ss.android.videoshop.e.a> c = new SparseArray<>();

    /* renamed from: d, reason: collision with root package name */
    private final SparseArray<Object> f398d = new SparseArray<>();

    /* renamed from: e, reason: collision with root package name */
    private final TreeSet<com.ss.android.videoshop.e.a> f399e = new TreeSet<>();

    /* renamed from: g, reason: collision with root package name */
    private final Map<Class<? extends Object>, Object> f401g = new HashMap();
    private boolean h = false;
    private boolean i = false;
    private final Set<Integer> j = new LinkedHashSet();
    private boolean k = false;

    /* compiled from: BaseVideoLayerHost.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        Context getContext();

        ViewGroup getLayerMainContainer();

        VideoStateInquirer getVideoStateInquirer();
    }

    public void a(a aVar) {
        this.f400f = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void a(boolean z) {
        this.h = z;
    }

    public boolean b() {
        return this.h;
    }

    public boolean c() {
        return this.i;
    }

    public void b(boolean z) {
        this.i = z;
    }

    public void a(e eVar) {
        this.l = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
    }

    public e d() {
        return this.l;
    }

    public boolean a(k kVar) {
        boolean z;
        k kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, "com.byted.broadcast.lite");
        if (kVar2 == null || this.a == null) {
            return false;
        }
        if (this.j.isEmpty() && !this.h) {
            Iterator<com.ss.android.videoshop.e.a> it = this.f399e.iterator();
            while (it.hasNext()) {
                com.ss.android.videoshop.e.a aVar = (com.ss.android.videoshop.e.a) ZeusTransformUtils.preCheckCast(it.next(), com.ss.android.videoshop.e.a.class, "com.byted.broadcast.lite");
                if (!aVar.d()) {
                    aVar.a(true);
                }
            }
        }
        this.j.add(Integer.valueOf(kVar2.getType()));
        if (this.h) {
            TreeSet<com.ss.android.videoshop.e.a> treeSet = (TreeSet) ZeusTransformUtils.preCheckCast(this.b.get(kVar2.getType()), TreeSet.class, "com.byted.broadcast.lite");
            if (treeSet != null && !treeSet.isEmpty()) {
                TreeSet<com.ss.android.videoshop.e.a> treeSet2 = new TreeSet<>();
                a(treeSet, treeSet2);
                Iterator<com.ss.android.videoshop.e.a> it2 = treeSet2.iterator();
                while (it2.hasNext()) {
                    com.ss.android.videoshop.e.a aVar2 = (com.ss.android.videoshop.e.a) ZeusTransformUtils.preCheckCast(it2.next(), com.ss.android.videoshop.e.a.class, "com.byted.broadcast.lite");
                    if (!aVar2.d()) {
                        aVar2.a(true);
                        aVar2.a(Collections.singletonList(Integer.valueOf(kVar2.getType())), e());
                    }
                }
            }
            if (!this.k && this.i) {
                Iterator<com.ss.android.videoshop.e.a> it3 = this.f399e.iterator();
                while (it3.hasNext()) {
                    com.ss.android.videoshop.e.a aVar3 = (com.ss.android.videoshop.e.a) ZeusTransformUtils.preCheckCast(it3.next(), com.ss.android.videoshop.e.a.class, "com.byted.broadcast.lite");
                    if (aVar3 != null && aVar3.c() == null && !aVar3.d()) {
                        aVar3.a(true);
                        aVar3.a(Collections.singletonList(Integer.valueOf(kVar2.getType())), e());
                    }
                }
                this.k = true;
            }
        }
        TreeSet<com.ss.android.videoshop.e.a> treeSet3 = (TreeSet) ZeusTransformUtils.preCheckCast(this.a.get(kVar2.getType()), TreeSet.class, "com.byted.broadcast.lite");
        if (treeSet3 == null || treeSet3.isEmpty()) {
            z = false;
        } else {
            TreeSet<com.ss.android.videoshop.e.a> treeSet4 = new TreeSet<>();
            a(treeSet3, treeSet4);
            Iterator<com.ss.android.videoshop.e.a> it4 = treeSet4.iterator();
            loop3: while (true) {
                z = false;
                while (it4.hasNext()) {
                    com.ss.android.videoshop.e.a aVar4 = (com.ss.android.videoshop.e.a) ZeusTransformUtils.preCheckCast(it4.next(), com.ss.android.videoshop.e.a.class, "com.byted.broadcast.lite");
                    if (ZeusTransformUtils.instanceOf(aVar4, d.class)) {
                        if (!((d) ZeusTransformUtils.preCheckCast(aVar4, d.class, "com.byted.broadcast.lite")).b(kVar2) && !z) {
                            break;
                        }
                    } else if (a(aVar4) && ZeusTransformUtils.instanceOf(aVar4, com.ss.android.videoshop.e.a.a.class)) {
                        z = ((com.ss.android.videoshop.e.a.a) ZeusTransformUtils.preCheckCast(aVar4, com.ss.android.videoshop.e.a.a.class, "com.byted.broadcast.lite")).b(kVar2);
                    } else if (a(aVar4) && aVar4.a(kVar2)) {
                    }
                    z = true;
                }
            }
        }
        e eVar = this.l;
        if (eVar != null) {
            eVar.a(kVar2);
        }
        if (kVar2.getType() == 101) {
            this.j.clear();
            if (this.h && this.i) {
                Iterator<com.ss.android.videoshop.e.a> it5 = this.f399e.iterator();
                while (it5.hasNext()) {
                    com.ss.android.videoshop.e.a aVar5 = (com.ss.android.videoshop.e.a) ZeusTransformUtils.preCheckCast(it5.next(), com.ss.android.videoshop.e.a.class, "com.byted.broadcast.lite");
                    if (aVar5 != null) {
                        aVar5.a(false);
                    }
                }
                this.k = false;
            }
        }
        return z;
    }

    private boolean a(com.ss.android.videoshop.e.a aVar) {
        return !this.h || ((com.ss.android.videoshop.e.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.videoshop.e.a.class, "com.byted.broadcast.lite")).d();
    }

    private void a(TreeSet<com.ss.android.videoshop.e.a> treeSet, TreeSet<com.ss.android.videoshop.e.a> treeSet2) {
        Iterator<com.ss.android.videoshop.e.a> it = treeSet.iterator();
        while (it.hasNext()) {
            com.ss.android.videoshop.e.a aVar = (com.ss.android.videoshop.e.a) ZeusTransformUtils.preCheckCast(it.next(), com.ss.android.videoshop.e.a.class, "com.byted.broadcast.lite");
            if (aVar != null) {
                treeSet2.add(aVar);
            }
        }
    }

    @Override // com.ss.android.videoshop.e.b
    public int a(com.ss.android.videoshop.e.a aVar, ViewGroup viewGroup) {
        TreeSet<com.ss.android.videoshop.e.a> treeSet;
        int a2;
        int a3;
        com.ss.android.videoshop.e.a aVar2 = (com.ss.android.videoshop.e.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.videoshop.e.a.class, "com.byted.broadcast.lite");
        if (aVar2 == null || viewGroup == null || (treeSet = this.f399e) == null || !treeSet.contains(aVar2)) {
            return -1;
        }
        com.ss.android.videoshop.e.a aVar3 = (com.ss.android.videoshop.e.a) ZeusTransformUtils.preCheckCast(this.f399e.lower(aVar2), com.ss.android.videoshop.e.a.class, "com.byted.broadcast.lite");
        while (aVar3 != null && !aVar3.a()) {
            aVar3 = (com.ss.android.videoshop.e.a) ZeusTransformUtils.preCheckCast(this.f399e.lower(aVar3), com.ss.android.videoshop.e.a.class, "com.byted.broadcast.lite");
        }
        if (aVar3 != null && (a3 = a(aVar3.a(viewGroup), viewGroup)) >= 0) {
            return a3 + 1;
        }
        com.ss.android.videoshop.e.a aVar4 = (com.ss.android.videoshop.e.a) ZeusTransformUtils.preCheckCast(this.f399e.higher(aVar2), com.ss.android.videoshop.e.a.class, "com.byted.broadcast.lite");
        while (aVar4 != null && !aVar4.a()) {
            aVar4 = (com.ss.android.videoshop.e.a) ZeusTransformUtils.preCheckCast(this.f399e.higher(aVar4), com.ss.android.videoshop.e.a.class, "com.byted.broadcast.lite");
        }
        return (aVar4 == null || (a2 = a(aVar4.b(viewGroup), viewGroup)) < 0) ? viewGroup.getChildCount() : a2;
    }

    public int a(View view, ViewGroup viewGroup) {
        if (view == null || viewGroup == null) {
            return -1;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (view == viewGroup.getChildAt(i)) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.ss.android.videoshop.e.b
    public ViewGroup a() {
        a aVar = this.f400f;
        if (aVar != null) {
            return aVar.getLayerMainContainer();
        }
        return null;
    }

    public VideoStateInquirer e() {
        a aVar = this.f400f;
        if (aVar != null) {
            return aVar.getVideoStateInquirer();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.e.b
    public Context getContext() {
        a aVar = this.f400f;
        if (aVar != null) {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        }
        return null;
    }
}
