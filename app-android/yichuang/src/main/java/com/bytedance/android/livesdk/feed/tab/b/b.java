package com.bytedance.android.livesdk.feed.tab.b;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.live.core.utils.ac;
import com.bytedance.android.livesdk.feed.k;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: BaseLocalFeedTabDataSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements d {
    private Context a;
    private com.bytedance.android.livesdk.feed.tab.config.c b;
    private List<com.bytedance.android.livesdk.feed.k.f> c;
    private k<com.bytedance.android.livesdk.feed.k.f> d;
    private Gson e;
    private Map<Long, com.bytedance.android.livesdk.feed.k.f> f;
    private com.bytedance.android.livesdk.feed.k.g g;
    private com.bytedance.android.livesdk.feed.tab.config.b h;

    public b(com.bytedance.android.livesdk.feed.tab.config.b bVar, com.bytedance.android.livesdk.feed.tab.config.c cVar, Context context, k<com.bytedance.android.livesdk.feed.k.f> kVar) {
        com.bytedance.android.livesdk.feed.tab.config.b bVar2 = (com.bytedance.android.livesdk.feed.tab.config.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.tab.config.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.tab.config.c cVar2 = (com.bytedance.android.livesdk.feed.tab.config.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.livesdk.feed.tab.config.c.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        k<com.bytedance.android.livesdk.feed.k.f> kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, "com.byted.broadcast.lite");
        this.f = new ConcurrentHashMap();
        this.g = null;
        this.h = bVar2;
        this.b = cVar2;
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.d = kVar2;
        this.e = com.bytedance.android.livesdk.feed.n.c.a().d();
    }

    @Override // com.bytedance.android.livesdk.feed.tab.b.d
    public Observable<List<com.bytedance.android.livesdk.feed.k.f>> a() {
        return Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.feed.tab.b.-$$Lambda$b$A8RDeARKPLumKs2DzlTzVx6Cyfc
            public final void subscribe(ObservableEmitter observableEmitter) {
                b.this.a(observableEmitter);
            }
        }).subscribeOn(Schedulers.io());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ObservableEmitter observableEmitter) throws Exception {
        ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
        d();
        if (c(this.c)) {
            observableEmitter2.onNext(new ArrayList(this.c));
            observableEmitter2.onComplete();
        } else {
            observableEmitter2.onError(new IllegalStateException("tab list wrong"));
        }
    }

    @Override // com.bytedance.android.livesdk.feed.tab.b.d
    public List<com.bytedance.android.livesdk.feed.k.f> b() {
        d();
        return new ArrayList(this.c);
    }

    private synchronized void b(List<com.bytedance.android.livesdk.feed.k.f> list) {
        List<com.bytedance.android.livesdk.feed.k.f> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.c = list2;
        e(list2);
    }

    private synchronized void d() {
        if (c(this.c)) {
            return;
        }
        b((List) ZeusTransformUtils.preCheckCast(a(new TypeToken<List<com.bytedance.android.livesdk.feed.k.f>>() { // from class: com.bytedance.android.livesdk.feed.tab.b.b.1
        }, this.h.a(), ""), List.class, "com.byted.broadcast.lite"));
        if (!c(this.c)) {
            b(this.b.a());
        }
    }

    private static boolean c(List<com.bytedance.android.livesdk.feed.k.f> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        return (list2 == null || list2.isEmpty()) ? false : true;
    }

    private static boolean d(List<com.bytedance.android.livesdk.feed.k.f> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (!c(list2)) {
            return false;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.feed.k.f fVar = (com.bytedance.android.livesdk.feed.k.f) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.feed.k.f.class, "com.byted.broadcast.lite");
            if (fVar == null || !fVar.l()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.feed.tab.b.d
    public synchronized boolean a(List<com.bytedance.android.livesdk.feed.k.f> list) {
        List<com.bytedance.android.livesdk.feed.k.f> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null && !list2.isEmpty() && d(list2)) {
            if (this.d.a(list2, this.c)) {
                return false;
            }
            b(new ArrayList(list2));
            try {
                String json = this.e.toJson(list2);
                SharedPreferences.Editor edit = this.a.getSharedPreferences("ttlive_tabs_cache", 0).edit();
                edit.putString(this.h.a(), json);
                SharedPrefsEditorCompat.apply(edit);
                return true;
            } catch (JsonIOException e) {
                Logger.e("BaseLocalFeedTabDataSource", "saveFeedTab: ", e);
                return false;
            }
        }
        return false;
    }

    private <T> T a(TypeToken<T> typeToken, String str, String str2) {
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("ttlive_tabs_cache", 0);
        if (str2 == null) {
            str2 = "";
        }
        String string = sharedPreferences.getString(str, str2);
        if (StringUtils.isEmpty(string)) {
            return null;
        }
        try {
            return (T) ac.a(string, typeToken.getType());
        } catch (JsonParseException e) {
            Logger.throwException(e);
            return null;
        }
    }

    @Override // com.bytedance.android.livesdk.feed.tab.b.d
    public com.bytedance.android.livesdk.feed.k.f a(long j) {
        d();
        return (com.bytedance.android.livesdk.feed.k.f) ZeusTransformUtils.preCheckCast(this.f.get(Long.valueOf(j)), com.bytedance.android.livesdk.feed.k.f.class, "com.byted.broadcast.lite");
    }

    private void e(List<com.bytedance.android.livesdk.feed.k.f> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2)) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.feed.k.f fVar = (com.bytedance.android.livesdk.feed.k.f) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.feed.k.f.class, "com.byted.broadcast.lite");
            if (fVar != null) {
                this.f.put(Long.valueOf(fVar.h()), fVar);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.feed.tab.b.d
    public boolean a(com.bytedance.android.livesdk.feed.k.g gVar) {
        if (gVar == null) {
            return true;
        }
        if (this.g != null && gVar.now < this.g.now) {
            return true;
        }
        try {
            String json = this.e.toJson(gVar);
            SharedPreferences.Editor edit = this.a.getSharedPreferences("ttlive_tabs_cache", 0).edit();
            edit.putString(this.h.b(), json);
            SharedPrefsEditorCompat.apply(edit);
            this.g = gVar;
            return true;
        } catch (JsonIOException e) {
            Logger.e("BaseLocalFeedTabDataSource", "saveFeedTabExtra: ", e);
            return false;
        }
    }

    @Override // com.bytedance.android.livesdk.feed.tab.b.d
    public com.bytedance.android.livesdk.feed.k.g c() {
        com.bytedance.android.livesdk.feed.k.g gVar = (com.bytedance.android.livesdk.feed.k.g) ZeusTransformUtils.preCheckCast(a(new TypeToken<com.bytedance.android.livesdk.feed.k.g>() { // from class: com.bytedance.android.livesdk.feed.tab.b.b.2
        }, this.h.b(), ""), com.bytedance.android.livesdk.feed.k.g.class, "com.byted.broadcast.lite");
        this.g = gVar;
        return gVar;
    }
}
