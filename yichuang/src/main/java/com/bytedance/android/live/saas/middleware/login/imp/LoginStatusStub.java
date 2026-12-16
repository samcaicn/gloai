package com.bytedance.android.live.saas.middleware.login.imp;

import com.bytedance.android.live.saas.middleware.login.ILogin;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.n;
import kotlin.t;

/* compiled from: LoginStatusStub.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\u0005H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0016J\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0006\u0010\u000f\u001a\u00020\fJ\u0012\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016J,\u0010\u0012\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u0001H\u0014\u0012\u0004\u0012\u0002H\u00140\u00130\n\"\u0004\b\u0000\u0010\u0014*\b\u0012\u0004\u0012\u0002H\u00140\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/login/imp/LoginStatusStub;", "Lcom/bytedance/android/live/saas/middleware/login/ILogin;", "", "()V", "currentAuthUserOpenId", "", "ob", "Lio/reactivex/subjects/PublishSubject;", "getUid", "getUidObservable", "Lio/reactivex/Observable;", "init", "", "isLogin", "", "unInit", "updateCurrentAuthUserOpenId", "openId", "diffCompat", "Lkotlin/Pair;", "T", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LoginStatusStub implements ILogin<Object> {
    public static final LoginStatusStub INSTANCE = new LoginStatusStub();
    private static String currentAuthUserOpenId;
    private static PublishSubject<String> ob;

    public final void init() {
    }

    static {
        PublishSubject<String> create = PublishSubject.create();
        l.b(create, "PublishSubject.create()");
        ob = create;
        currentAuthUserOpenId = "";
    }

    private LoginStatusStub() {
    }

    public final void unInit() {
        ob.onComplete();
    }

    @Override // com.bytedance.android.live.saas.middleware.login.ILogin
    public void updateCurrentAuthUserOpenId(String openId) {
        if (openId == null) {
            openId = "";
        }
        currentAuthUserOpenId = openId;
        ob.onNext(openId);
    }

    @Override // com.bytedance.android.live.saas.middleware.login.ILogin
    public boolean isLogin() {
        return ((CharSequence) ZeusTransformUtils.preCheckCast(currentAuthUserOpenId, CharSequence.class, "com.byted.broadcast.lite")).length() > 0;
    }

    @Override // com.bytedance.android.live.saas.middleware.login.ILogin
    public String getUid() {
        return currentAuthUserOpenId;
    }

    @Override // com.bytedance.android.live.saas.middleware.login.ILogin
    public Observable<String> getUidObservable() {
        Observable<String> map = diffCompat((Observable) ZeusTransformUtils.preCheckCast(ob, Observable.class, "com.byted.broadcast.lite")).filter((Predicate) ZeusTransformUtils.preCheckCast(new Predicate<n<? extends String, ? extends String>>() { // from class: com.bytedance.android.live.saas.middleware.login.imp.LoginStatusStub$getUidObservable$1
            public /* synthetic */ boolean test(Object obj) {
                return test((n<String, String>) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
            }

            public final boolean test(n<String, String> nVar) {
                l.d(nVar, "<name for destructuring parameter 0>");
                String str = (String) ZeusTransformUtils.preCheckCast(nVar.c(), String.class, "com.byted.broadcast.lite");
                return str == null || (l.a((String) ZeusTransformUtils.preCheckCast(nVar.d(), String.class, "com.byted.broadcast.lite"), str) ^ true);
            }
        }, Predicate.class, "com.byted.broadcast.lite")).map((Function) ZeusTransformUtils.preCheckCast(new Function<T, R>() { // from class: com.bytedance.android.live.saas.middleware.login.imp.LoginStatusStub$getUidObservable$2
            public /* synthetic */ Object apply(Object obj) {
                return apply((n<String, String>) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
            }

            public final String apply(n<String, String> nVar) {
                l.d(nVar, "it");
                return (String) ZeusTransformUtils.preCheckCast(nVar.b(), String.class, "com.byted.broadcast.lite");
            }
        }, Function.class, "com.byted.broadcast.lite"));
        l.b(map, "ob.diffCompat().filter {… prev }.map { it.second }");
        return map;
    }

    private final <T> Observable<n<T, T>> diffCompat(final Observable<T> observable) {
        Observable<n<T, T>> defer = Observable.defer((Callable) ZeusTransformUtils.preCheckCast(new Callable<ObservableSource<? extends T>>() { // from class: com.bytedance.android.live.saas.middleware.login.imp.LoginStatusStub$diffCompat$1
            @Override // java.util.concurrent.Callable
            public final Observable<n<T, T>> call() {
                final w.d dVar = new w.d();
                dVar.a = null;
                return observable.map((Function) ZeusTransformUtils.preCheckCast(new Function<T, R>() { // from class: com.bytedance.android.live.saas.middleware.login.imp.LoginStatusStub$diffCompat$1.1
                    /* JADX WARN: Multi-variable type inference failed */
                    public /* bridge */ /* synthetic */ Object apply(Object obj) {
                        return m35apply((AnonymousClass1<T, R>) obj);
                    }

                    /* renamed from: apply, reason: collision with other method in class */
                    public final n<T, T> m35apply(T t) {
                        n<T, T> a = t.a(dVar.a, t);
                        dVar.a = t;
                        return a;
                    }
                }, Function.class, "com.byted.broadcast.lite"));
            }
        }, Callable.class, "com.byted.broadcast.lite"));
        l.b(defer, "Observable.defer {\n     …t\n            }\n        }");
        return defer;
    }
}
