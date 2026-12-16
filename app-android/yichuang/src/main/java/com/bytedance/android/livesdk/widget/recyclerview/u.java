package com.bytedance.android.livesdk.widget.recyclerview;

import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.core.util.Pools;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ViewInfoStore.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class u {
    final ArrayMap<LiveOuterRecyclerView.v, a> a = new ArrayMap<>();
    final LongSparseArray<LiveOuterRecyclerView.v> b = new LongSparseArray<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewInfoStore.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(LiveOuterRecyclerView.v vVar);

        void a(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.ItemAnimator.c cVar, LiveOuterRecyclerView.ItemAnimator.c cVar2);

        void b(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.ItemAnimator.c cVar, LiveOuterRecyclerView.ItemAnimator.c cVar2);

        void c(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.ItemAnimator.c cVar, LiveOuterRecyclerView.ItemAnimator.c cVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.a.clear();
        this.b.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.ItemAnimator.c cVar) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(vVar), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null) {
            aVar = a.a();
            this.a.put(vVar, aVar);
        }
        aVar.b = cVar;
        aVar.a |= 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(LiveOuterRecyclerView.v vVar) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(vVar), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (aVar == null || (aVar.a & 1) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveOuterRecyclerView.ItemAnimator.c b(LiveOuterRecyclerView.v vVar) {
        return a(vVar, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveOuterRecyclerView.ItemAnimator.c c(LiveOuterRecyclerView.v vVar) {
        return a(vVar, 8);
    }

    private LiveOuterRecyclerView.ItemAnimator.c a(LiveOuterRecyclerView.v vVar, int i) {
        a aVar;
        LiveOuterRecyclerView.ItemAnimator.c cVar;
        int indexOfKey = this.a.indexOfKey(vVar);
        if (indexOfKey < 0 || (aVar = (a) ZeusTransformUtils.preCheckCast(this.a.valueAt(indexOfKey), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (aVar.a & i) == 0) {
            return null;
        }
        aVar.a &= ~i;
        if (i == 4) {
            cVar = aVar.b;
        } else if (i == 8) {
            cVar = aVar.c;
        } else {
            throw new IllegalArgumentException("Must provide flag PRE or POST");
        }
        if ((aVar.a & 12) == 0) {
            this.a.removeAt(indexOfKey);
            a.a(aVar);
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j, LiveOuterRecyclerView.v vVar) {
        this.b.put(j, vVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.ItemAnimator.c cVar) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(vVar), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null) {
            aVar = a.a();
            this.a.put(vVar, aVar);
        }
        aVar.a |= 2;
        aVar.b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(LiveOuterRecyclerView.v vVar) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(vVar), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (aVar == null || (aVar.a & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveOuterRecyclerView.v a(long j) {
        return (LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(this.b.get(j), LiveOuterRecyclerView.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(LiveOuterRecyclerView.v vVar, LiveOuterRecyclerView.ItemAnimator.c cVar) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(vVar), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null) {
            aVar = a.a();
            this.a.put(vVar, aVar);
        }
        aVar.c = cVar;
        aVar.a |= 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(LiveOuterRecyclerView.v vVar) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(vVar), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null) {
            aVar = a.a();
            this.a.put(vVar, aVar);
        }
        aVar.a |= 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(LiveOuterRecyclerView.v vVar) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(vVar), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null) {
            return;
        }
        aVar.a &= -2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int size = this.a.size() - 1; size >= 0; size--) {
            LiveOuterRecyclerView.v vVar = (LiveOuterRecyclerView.v) ZeusTransformUtils.preCheckCast(this.a.keyAt(size), LiveOuterRecyclerView.v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.removeAt(size), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if ((aVar.a & 3) == 3) {
                bVar2.a(vVar);
            } else if ((aVar.a & 1) != 0) {
                if (aVar.b == null) {
                    bVar2.a(vVar);
                } else {
                    bVar2.a(vVar, aVar.b, aVar.c);
                }
            } else if ((aVar.a & 14) == 14) {
                bVar2.b(vVar, aVar.b, aVar.c);
            } else if ((aVar.a & 12) == 12) {
                bVar2.c(vVar, aVar.b, aVar.c);
            } else if ((aVar.a & 4) != 0) {
                bVar2.a(vVar, aVar.b, null);
            } else if ((aVar.a & 8) != 0) {
                bVar2.b(vVar, aVar.b, aVar.c);
            } else {
                int i = aVar.a;
            }
            a.a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(LiveOuterRecyclerView.v vVar) {
        int size = this.b.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            if (vVar == this.b.valueAt(size)) {
                this.b.removeAt(size);
                break;
            }
            size--;
        }
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.a.remove(vVar), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null) {
            a.a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        a.b();
    }

    public void h(LiveOuterRecyclerView.v vVar) {
        f(vVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewInfoStore.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        static Pools.Pool<a> d = new Pools.SimplePool(20);
        int a;
        LiveOuterRecyclerView.ItemAnimator.c b;
        LiveOuterRecyclerView.ItemAnimator.c c;

        private a() {
        }

        static a a() {
            a aVar = (a) ZeusTransformUtils.preCheckCast(d.acquire(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return aVar == null ? new a() : aVar;
        }

        static void a(a aVar) {
            aVar.a = 0;
            aVar.b = null;
            aVar.c = null;
            d.release(aVar);
        }

        static void b() {
            do {
            } while (d.acquire() != null);
        }
    }
}
