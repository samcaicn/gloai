package com.bytedance.android.livesdk.feed.repository;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.feed.a;
import com.bytedance.android.livesdk.feed.l_.c;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class BaseFeedRepository implements com.bytedance.android.livesdk.feed.a, b<FeedItem> {
    private com.bytedance.android.livesdk.feed.c_.b a;
    private final CompositeDisposable b;
    private PublishSubject<a> c;
    private PublishSubject<a> d;
    private c e;
    protected com.bytedance.android.livesdk.feed.l_.b o;
    protected final com.bytedance.android.live.core.a_.b<com.bytedance.android.livesdk.feed.k_.c, FeedItem> p;
    protected com.bytedance.android.live.core.e.b<FeedItem> q;

    public abstract com.bytedance.android.livesdk.feed.k_.c j();

    public abstract com.bytedance.android.livesdk.feed.k_.a<com.bytedance.android.live.core.e.b<FeedItem>, com.bytedance.android.livesdk.feed.k_.b> query();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        START,
        SUCCESS,
        FAIL;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public BaseFeedRepository(com.bytedance.android.livesdk.feed.c_.b bVar, com.bytedance.android.livesdk.feed.l_.b bVar2, com.bytedance.android.live.core.a_.b<com.bytedance.android.livesdk.feed.k_.c, FeedItem> bVar3) {
        com.bytedance.android.livesdk.feed.c_.b bVar4 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.l_.b bVar5 = (com.bytedance.android.livesdk.feed.l_.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.bytedance.android.livesdk.feed.l_.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.a_.b<com.bytedance.android.livesdk.feed.k_.c, FeedItem> bVar6 = (com.bytedance.android.live.core.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar3, com.bytedance.android.live.core.a_.b.class, "com.byted.broadcast.lite");
        this.b = new CompositeDisposable();
        this.c = PublishSubject.create();
        this.d = PublishSubject.create();
        this.a = bVar4;
        this.o = bVar5;
        this.p = bVar6;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void registerFeedRepository() {
        if (j() == null) {
            return;
        }
        this.a.a(j(), this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void unRegisterFeedRepository() {
        if (this.a.b(j(), this)) {
            e();
            this.b.clear();
        }
    }

    public void a(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        if (lifecycleOwner2 == null) {
            return;
        }
        lifecycleOwner2.getLifecycle().addObserver(this);
    }

    public final void a(Disposable disposable) {
        this.b.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.feed.a
    public void a(a.EnumC0094a enumC0094a, String str) {
        c cVar = new c();
        this.e = cVar;
        cVar.a();
        if (enumC0094a == a.EnumC0094a.REFRESH) {
            this.c.onNext(a.START);
            com.bytedance.android.livesdk.feed.l_.b bVar = this.o;
            if (bVar != null) {
                bVar.a(j().a(), TextUtils.equals(str, "enter_auto"));
                return;
            }
            return;
        }
        if (enumC0094a == a.EnumC0094a.LOAD_MORE) {
            this.d.onNext(a.START);
            c cVar2 = this.e;
            if (cVar2 != null) {
                cVar2.a();
            }
            com.bytedance.android.livesdk.feed.l_.b bVar2 = this.o;
            if (bVar2 != null) {
                bVar2.a(j().a());
            }
        }
    }

    @Override // com.bytedance.android.livesdk.feed.a
    public void a(a.EnumC0094a enumC0094a, String str, com.bytedance.android.live.base.model.feed.a aVar) {
        if (enumC0094a == a.EnumC0094a.REFRESH) {
            this.c.onNext(a.SUCCESS);
            com.bytedance.android.livesdk.feed.l_.b bVar = this.o;
            if (bVar != null) {
                bVar.a(j().a(), 1, null, 0L, TextUtils.equals(str, "enter_auto"), aVar != null ? aVar.a : 0L);
            }
            c cVar = this.e;
            if (cVar != null) {
                cVar.a("refresh");
                return;
            }
            return;
        }
        if (enumC0094a == a.EnumC0094a.LOAD_MORE) {
            this.d.onNext(a.SUCCESS);
            com.bytedance.android.livesdk.feed.l_.b bVar2 = this.o;
            if (bVar2 != null) {
                bVar2.a(j().a(), 1, null, 0L, aVar != null ? aVar.a : 0L);
            }
            c cVar2 = this.e;
            if (cVar2 != null) {
                cVar2.a("load_more");
            }
        }
    }

    @Override // com.bytedance.android.livesdk.feed.a
    public void a(a.EnumC0094a enumC0094a, String str, Throwable th) {
        if (enumC0094a == a.EnumC0094a.REFRESH) {
            this.c.onNext(a.FAIL);
            com.bytedance.android.livesdk.feed.l_.b bVar = this.o;
            if (bVar != null) {
                bVar.a(j().a(), 0, null, 0L, TextUtils.equals(str, "enter_auto"), 0L);
            }
            if (this.e == null || !NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                return;
            }
            this.e.a("refresh", th);
            return;
        }
        if (enumC0094a == a.EnumC0094a.LOAD_MORE) {
            this.d.onNext(a.FAIL);
            com.bytedance.android.livesdk.feed.l_.b bVar2 = this.o;
            if (bVar2 != null) {
                bVar2.a(j().a(), 0, null, 0L, 0L);
            }
            if (this.e == null || !NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                return;
            }
            this.e.a("load_more", th);
        }
    }

    public Observable<a> m() {
        return this.c;
    }

    public Observable<a> n() {
        return this.d;
    }

    public com.bytedance.android.live.core.e.b<FeedItem> l() {
        return this.q;
    }
}
