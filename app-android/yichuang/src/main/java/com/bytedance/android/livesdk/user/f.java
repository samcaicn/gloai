package com.bytedance.android.livesdk.user;

import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.e;
import com.bytedance.android.livesdk.user.j;
import com.bytedance.android.livesdk.user.k;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;

/* compiled from: IUserCenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface f {
    com.bytedance.android.live.base.model.user.h a();

    Observable<com.bytedance.android.live.base.model.user.h> a(Context context, LoginParams loginParams);

    Observable<FollowPair> a(b bVar);

    Observable<FollowPair> a(e eVar);

    Observable<FollowPair> a(j jVar);

    Observable<FollowPair> a(k kVar);

    Single<com.bytedance.android.live.network.response.b<User, User.b>> a(String str, String str2);

    Single<com.bytedance.android.live.network.response.b<User, User.b>> a(String str, String str2, long j, String str3, String str4);

    String a(String str);

    void a(int i);

    void a(com.bytedance.android.live.base.model.user.h hVar);

    void a(com.bytedance.android.live.base.model.user.k kVar);

    void a(FollowPair followPair);

    void a(String str, DialogInterface.OnClickListener onClickListener, Context context, String str2, String str3, String str4, boolean z, DialogInterface.OnCancelListener onCancelListener);

    void a(boolean z);

    boolean a(h hVar);

    Single<com.bytedance.android.live.network.response.b<User, User.b>> b(String str);

    String b();

    Observable<FollowPair> c(String str);

    String c();

    boolean d();

    boolean e();

    void f();

    boolean g();

    boolean h();

    Flowable<com.bytedance.android.live.base.model.user.l> i();

    Single<com.bytedance.android.live.base.model.user.h> j();

    Single<com.bytedance.android.live.base.model.user.h> k();

    Observable<com.bytedance.android.live.base.model.user.h> l();

    Observable<FollowPair> m();

    /* compiled from: IUserCenter.java */
    /* renamed from: com.bytedance.android.livesdk.user.f$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final /* synthetic */ class CC {
        public static <T extends b.C0012b<T>> b.C0012b<T> n() {
            return new b.C0012b<>();
        }

        public static <T extends e.b<T>> e.b<T> o() {
            return new e.b<>();
        }

        public static <T extends j.b<T>> j.b<T> p() {
            return new j.b<>();
        }

        public static <T extends k.b<T>> k.b<T> q() {
            return new k.b<>();
        }
    }
}
