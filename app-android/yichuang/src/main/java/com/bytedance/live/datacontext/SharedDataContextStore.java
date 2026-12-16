package com.bytedance.live.datacontext;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.subjects.CompletableSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DataContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0086\u0002J\u0012\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0002J\u001b\u0010\u000e\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0002R.\u0010\u0003\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00050\u0004j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/live/datacontext/SharedDataContextStore;", "", "()V", "map", "Ljava/util/HashMap;", "Lcom/bytedance/live/datacontext/SharedDataContextStore$Entry;", "Lkotlin/collections/HashMap;", "compareAndRemove", "", Api.KEY_ENCRYPT_RESP_KEY, "dc", "Lcom/bytedance/live/datacontext/DataContext;", "get", "remove", "set", "Entry", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.ag, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SharedDataContextStore {
    private final HashMap<Object, Entry> a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/live/datacontext/SharedDataContextStore$Entry;", "", "dataContext", "Lcom/bytedance/live/datacontext/DataContext;", "subscription", "Lio/reactivex/disposables/Disposable;", "(Lcom/bytedance/live/datacontext/DataContext;Lio/reactivex/disposables/Disposable;)V", "getDataContext", "()Lcom/bytedance/live/datacontext/DataContext;", "getSubscription", "()Lio/reactivex/disposables/Disposable;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "datacontext_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.c.a.ag$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class Entry {

        /* renamed from: a, reason: from toString */
        private final DataContext dataContext;

        /* renamed from: b, reason: from toString */
        private final Disposable subscription;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Entry.class)) {
                return false;
            }
            Entry entry = (Entry) ZeusTransformUtils.preCheckCast(other, Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return l.a(this.dataContext, entry.dataContext) && l.a(this.subscription, entry.subscription);
        }

        public int hashCode() {
            DataContext dataContext = this.dataContext;
            int hashCode = (dataContext != null ? dataContext.hashCode() : 0) * 31;
            Disposable disposable = this.subscription;
            return hashCode + (disposable != null ? disposable.hashCode() : 0);
        }

        public String toString() {
            return "Entry(dataContext=" + this.dataContext + ", subscription=" + this.subscription + ")";
        }

        public Entry(DataContext dataContext, Disposable disposable) {
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(dataContext, "dataContext");
            l.d(disposable2, "subscription");
            this.dataContext = dataContext;
            this.subscription = disposable2;
        }

        /* renamed from: a, reason: from getter */
        public final DataContext getDataContext() {
            return this.dataContext;
        }

        /* renamed from: b, reason: from getter */
        public final Disposable getSubscription() {
            return this.subscription;
        }
    }

    public final DataContext a(Object obj) {
        Entry entry = (Entry) ZeusTransformUtils.preCheckCast(this.a.get(obj), Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (entry != null) {
            return entry.getDataContext();
        }
        return null;
    }

    public final synchronized void a(Object obj, DataContext dataContext) {
        l.d(dataContext, "dc");
        b(obj);
        CompletableSubject create = CompletableSubject.create();
        l.b(create, "CompletableSubject.create()");
        Disposable subscribe = create.subscribe((Action) ZeusTransformUtils.preCheckCast(new b(obj, dataContext), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Map map = (Map) ZeusTransformUtils.preCheckCast(this.a, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.b(subscribe, "disposable");
        map.put(obj, new Entry(dataContext, subscribe));
        dataContext.getOnCleared().subscribe((CompletableObserver) ZeusTransformUtils.preCheckCast(create, CompletableObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: DataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.c.a.ag$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b implements Action {
        final /* synthetic */ Object b;
        final /* synthetic */ DataContext c;

        b(Object obj, DataContext dataContext) {
            this.b = obj;
            this.c = dataContext;
        }

        public final void run() {
            SharedDataContextStore.this.b(this.b, this.c);
        }
    }

    private final synchronized void b(Object obj) {
        Disposable subscription;
        Entry entry = (Entry) ZeusTransformUtils.preCheckCast(this.a.remove(obj), Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (entry != null && (subscription = entry.getSubscription()) != null) {
            subscription.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void b(Object obj, DataContext dataContext) {
        Entry entry;
        Disposable subscription;
        Entry entry2 = (Entry) ZeusTransformUtils.preCheckCast(this.a.get(obj), Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((entry2 != null ? entry2.getDataContext() : null) == dataContext && (entry = (Entry) ZeusTransformUtils.preCheckCast(this.a.remove(obj), Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && (subscription = entry.getSubscription()) != null) {
            subscription.dispose();
        }
    }
}
