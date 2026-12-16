package com.facebook.imagepipeline.memory;

import android.util.SparseArray;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedList;
import javax.annotation.Nullable;

/* compiled from: BucketMap.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g<T> {
    protected final SparseArray<a<T>> a = new SparseArray<>();

    @Nullable
    a<T> b;

    @Nullable
    a<T> c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BucketMap.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a<I> {

        @Nullable
        a<I> a;
        int b;
        LinkedList<I> c;

        @Nullable
        a<I> d;

        private a(@Nullable a<I> aVar, int i, LinkedList<I> linkedList, @Nullable a<I> aVar2) {
            this.a = aVar;
            this.b = i;
            this.c = linkedList;
            this.d = aVar2;
        }

        public String toString() {
            return "LinkedEntry(key: " + this.b + ")";
        }
    }

    @Nullable
    public synchronized T a(int i) {
        a<T> aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(i), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null) {
            return null;
        }
        T pollFirst = aVar.c.pollFirst();
        b(aVar);
        return pollFirst;
    }

    public synchronized void a(int i, T t) {
        a<T> aVar = (a) ZeusTransformUtils.preCheckCast(this.a.get(i), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar == null) {
            aVar = new a<>(null, i, new LinkedList(), null);
            this.a.put(i, aVar);
        }
        aVar.c.addLast(t);
        b(aVar);
    }

    private synchronized void a(a<T> aVar) {
        a aVar2 = (a<T>) aVar.a;
        a aVar3 = (a<T>) aVar.d;
        if (aVar2 != null) {
            aVar2.d = aVar3;
        }
        if (aVar3 != null) {
            aVar3.a = aVar2;
        }
        aVar.a = null;
        aVar.d = null;
        if (aVar == this.b) {
            this.b = aVar3;
        }
        if (aVar == this.c) {
            this.c = aVar2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(a<T> aVar) {
        if (this.b == aVar) {
            return;
        }
        a(aVar);
        a<T> aVar2 = this.b;
        if (aVar2 == 0) {
            this.b = aVar;
            this.c = aVar;
        } else {
            aVar.d = aVar2;
            this.b.a = aVar;
            this.b = aVar;
        }
    }

    @Nullable
    public synchronized T a() {
        a<T> aVar = this.c;
        if (aVar == null) {
            return null;
        }
        T pollLast = aVar.c.pollLast();
        c(aVar);
        return pollLast;
    }

    private void c(a<T> aVar) {
        if (aVar == null || !aVar.c.isEmpty()) {
            return;
        }
        a(aVar);
        this.a.remove(aVar.b);
    }
}
