package com.bytedance.android.livesdk.authorize;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.VcdAuthorizationSource;
import com.bytedance.android.live.user.authorize.AuthorizeApi;
import com.bytedance.android.live.user.authorize.AuthorizeCertificationData;
import com.bytedance.android.live.user.authorize.AuthorizeContentData;
import com.bytedance.android.live.user.authorize.AuthorizeRelationData;
import com.bytedance.android.live.user.authorize.AuthorizeResponseData;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.x;
import kotlin.t;

/* compiled from: AuthorizeGuideViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b\u0013\u0018\u0000 Q2\u00020\u0001:\u0007OPQRSTUB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0006\u0010B\u001a\u00020CJ\u0006\u0010D\u001a\u00020CJ\u0006\u0010E\u001a\u00020CJ\b\u0010F\u001a\u0004\u0018\u00010\u0003J\b\u0010G\u001a\u0004\u0018\u00010\u0003J\u0010\u0010H\u001a\u00020C2\u0006\u0010I\u001a\u00020\u0003H\u0002J\u0006\u0010J\u001a\u00020CJ\u001c\u0010K\u001a\u00020\u000f2\b\b\u0002\u00103\u001a\u00020\u000f2\b\b\u0002\u0010L\u001a\u00020\u000fH\u0002J\b\u0010M\u001a\u00020CH\u0007J\b\u0010N\u001a\u00020CH\u0007R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u000f0\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00120\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00140\u00140\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00160\u00160\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u000f0\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00190\u00190\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u000f0\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u001c0\u001c0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u000f0\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001f8F¢\u0006\u0006\u001a\u0004\b#\u0010!R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010&\u001a\u0004\u0018\u00010%2\b\u0010$\u001a\u0004\u0018\u00010%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00120\u001f8F¢\u0006\u0006\u001a\u0004\b.\u0010!R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140\u001f8F¢\u0006\u0006\u001a\u0004\b0\u0010!R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160\u001f8F¢\u0006\u0006\u001a\u0004\b2\u0010!R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001f8F¢\u0006\u0006\u001a\u0004\b4\u0010!R\u000e\u00105\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R/\u00106\u001a\u0004\u0018\u00010%2\b\u0010$\u001a\u0004\u0018\u00010%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010,\u001a\u0004\b7\u0010(\"\u0004\b8\u0010*R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00190\u001f8F¢\u0006\u0006\u001a\u0004\b;\u0010!R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001f8F¢\u0006\u0006\u001a\u0004\b=\u0010!R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f8F¢\u0006\u0006\u001a\u0004\b?\u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001f8F¢\u0006\u0006\u001a\u0004\bA\u0010!¨\u0006V"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "source", "", "logSource", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Ljava/lang/String;Ljava/lang/String;Landroid/arch/lifecycle/LifecycleOwner;Landroid/support/v4/app/FragmentActivity;)V", "_accountContentDataSubject", "Lio/reactivex/subjects/BehaviorSubject;", "Lcom/bytedance/android/live/user/authorize/AuthorizeContentData;", "kotlin.jvm.PlatformType", "_accountContentStateSubject", "", "_dialogInfoSubject", "Lio/reactivex/subjects/PublishSubject;", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$DialogInfo;", "_dismissActionSubject", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$DismissAction;", "_nameVerifyDataSubject", "Lcom/bytedance/android/live/user/authorize/AuthorizeCertificationData;", "_nameVerifyStateSubject", "_relationshipDataSubject", "Lcom/bytedance/android/live/user/authorize/AuthorizeRelationData;", "_relationshipStateSubject", "_serverDataStateSubject", "", "_tasksCompleteStateSubject", "accountContentData", "Lio/reactivex/Observable;", "getAccountContentData", "()Lio/reactivex/Observable;", "accountContentState", "getAccountContentState", "<set-?>", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$AbsCallback;", "contentCallback", "getContentCallback", "()Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$AbsCallback;", "setContentCallback", "(Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$AbsCallback;)V", "contentCallback$delegate", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$CallbackDelegate;", "dialogInfoData", "getDialogInfoData", "dismissAction", "getDismissAction", "nameVerifyData", "getNameVerifyData", "nameVerifyState", "getNameVerifyState", "needRefreshState", "relationshipCallback", "getRelationshipCallback", "setRelationshipCallback", "relationshipCallback$delegate", "relationshipData", "getRelationshipData", "relationshipState", "getRelationshipState", "serverDataState", "getServerDataState", "tasksCompleteState", "getTasksCompleteState", "applyContentAuthorize", "", "applyNameVerify", "applyRelationshipAuthorize", "getRefuseReason", "getSuccessText", "logClick", "type", "logSubmit", "reduceTaskCompleteState", "contentAuthorizeState", "refreshStateIfNeeded", "releaseCallbacks", "AbsCallback", "CallbackDelegate", "Companion", "ContentCallback", "DialogInfo", "DismissAction", "RelationshipCallback", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AuthorizeGuideViewModel implements LifecycleObserver {
    static final /* synthetic */ kotlin.c.h[] a = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new kotlin.jvm.internal.p(x.b(AuthorizeGuideViewModel.class), "contentCallback", "getContentCallback()Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$AbsCallback;")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new kotlin.jvm.internal.p(x.b(AuthorizeGuideViewModel.class), "relationshipCallback", "getRelationshipCallback()Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$AbsCallback;")), kotlin.c.h.class, "com.byted.broadcast.lite")};
    public static final c b = new c(null);
    private final BehaviorSubject<AuthorizeCertificationData> c;
    private final BehaviorSubject<AuthorizeContentData> d;
    private final BehaviorSubject<AuthorizeRelationData> e;
    private final BehaviorSubject<Boolean> f;
    private final BehaviorSubject<Boolean> g;
    private final BehaviorSubject<Boolean> h;
    private final BehaviorSubject<Integer> i;
    private final BehaviorSubject<Boolean> j;
    private final PublishSubject<DismissAction> k;
    private final PublishSubject<DialogInfo> l;
    private boolean m;
    private final b n;
    private final b o;
    private final String p;
    private final String q;
    private final LifecycleOwner r;
    private final FragmentActivity s;

    private final void a(a aVar) {
        this.n.a(this, a[0], aVar);
    }

    private final boolean a(boolean z, boolean z2) {
        return z && z2;
    }

    private final void b(a aVar) {
        this.o.a(this, a[1], aVar);
    }

    private final a q() {
        return this.n.a(this, a[0]);
    }

    private final a r() {
        return this.o.a(this, a[1]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthorizeGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lio/reactivex/disposables/Disposable;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<Disposable> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Disposable) ZeusTransformUtils.preCheckCast(obj, Disposable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Disposable disposable) {
            AuthorizeGuideViewModel.this.i.onNext(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthorizeGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/user/authorize/AuthorizeResponseData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Consumer<com.bytedance.android.live.network.response.d<AuthorizeResponseData>> {
        i() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<AuthorizeResponseData> dVar) {
            AuthorizeGuideViewModel.this.i.onNext(3);
            AuthorizeResponseData authorizeResponseData = (AuthorizeResponseData) ZeusTransformUtils.preCheckCast(dVar.data, AuthorizeResponseData.class, "com.byted.broadcast.lite");
            if (authorizeResponseData != null) {
                if (authorizeResponseData.getC()) {
                    AuthorizeGuideViewModel.this.l.onNext(new DialogInfo(authorizeResponseData.getA(), authorizeResponseData.getB()));
                    AuthorizeCertificationData e = authorizeResponseData.getE();
                    if (e != null) {
                        AuthorizeGuideViewModel.this.c.onNext(e);
                        AuthorizeGuideViewModel.this.f.onNext(Boolean.valueOf(e.getA()));
                    }
                    AuthorizeContentData f = authorizeResponseData.getF();
                    if (f != null) {
                        AuthorizeGuideViewModel.this.d.onNext(f);
                        AuthorizeGuideViewModel.this.g.onNext(Boolean.valueOf(glide.getA()));
                    }
                    AuthorizeRelationData g = authorizeResponseData.getG();
                    if (g != null) {
                        AuthorizeGuideViewModel.this.e.onNext(g);
                        AuthorizeGuideViewModel.this.h.onNext(Boolean.valueOf(g.getA()));
                        return;
                    }
                    return;
                }
                AuthorizeGuideViewModel.this.k.onNext(new DismissAction(authorizeResponseData.getD()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthorizeGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Consumer<Throwable> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            AuthorizeGuideViewModel.this.m = true;
            AuthorizeGuideViewModel.this.i.onNext(2);
        }
    }

    public AuthorizeGuideViewModel(String str, String str2, LifecycleOwner lifecycleOwner, FragmentActivity fragmentActivity) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "source");
        kotlin.jvm.internal.l.d(str2, "logSource");
        kotlin.jvm.internal.l.d(lifecycleOwner2, "lifecycleOwner");
        kotlin.jvm.internal.l.d(fragmentActivity2, "activity");
        this.p = str;
        this.q = str2;
        this.r = lifecycleOwner2;
        this.s = fragmentActivity2;
        BehaviorSubject<AuthorizeCertificationData> create = BehaviorSubject.create();
        kotlin.jvm.internal.l.b(create, "BehaviorSubject.create<A…orizeCertificationData>()");
        this.c = create;
        BehaviorSubject<AuthorizeContentData> create2 = BehaviorSubject.create();
        kotlin.jvm.internal.l.b(create2, "BehaviorSubject.create<AuthorizeContentData>()");
        this.d = create2;
        BehaviorSubject<AuthorizeRelationData> create3 = BehaviorSubject.create();
        kotlin.jvm.internal.l.b(create3, "BehaviorSubject.create<AuthorizeRelationData>()");
        this.e = create3;
        BehaviorSubject<Boolean> create4 = BehaviorSubject.create();
        kotlin.jvm.internal.l.b(create4, "BehaviorSubject.create<Boolean>()");
        this.f = create4;
        BehaviorSubject<Boolean> create5 = BehaviorSubject.create();
        kotlin.jvm.internal.l.b(create5, "BehaviorSubject.create<Boolean>()");
        this.g = create5;
        BehaviorSubject<Boolean> create6 = BehaviorSubject.create();
        kotlin.jvm.internal.l.b(create6, "BehaviorSubject.create<Boolean>()");
        this.h = create6;
        BehaviorSubject<Integer> createDefault = BehaviorSubject.createDefault(1);
        kotlin.jvm.internal.l.b(createDefault, "BehaviorSubject.createDefault(STATE_FETCHING)");
        this.i = createDefault;
        BehaviorSubject<Boolean> createDefault2 = BehaviorSubject.createDefault(false);
        kotlin.jvm.internal.l.b(createDefault2, "BehaviorSubject.createDefault(false)");
        this.j = createDefault2;
        PublishSubject<DismissAction> create7 = PublishSubject.create();
        kotlin.jvm.internal.l.b(create7, "PublishSubject.create<DismissAction>()");
        this.k = create7;
        PublishSubject<DialogInfo> create8 = PublishSubject.create();
        kotlin.jvm.internal.l.b(create8, "PublishSubject.create<DialogInfo>()");
        this.l = create8;
        this.m = true;
        this.n = new b();
        this.o = new b();
        lifecycleOwner2.getLifecycle().addObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(this, LifecycleObserver.class, "com.byted.broadcast.lite"));
        ((y) ZeusTransformUtils.preCheckCast(create4.as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(lifecycleOwner2), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Boolean>() { // from class: com.bytedance.android.livesdk.authorize.AuthorizeGuideViewModel.1
            public /* synthetic */ void accept(Object obj) {
                a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
            }

            public final void a(Boolean bool) {
                boolean z;
                BehaviorSubject behaviorSubject = AuthorizeGuideViewModel.this.j;
                AuthorizeGuideViewModel authorizeGuideViewModel = AuthorizeGuideViewModel.this;
                AuthorizeCertificationData authorizeCertificationData = (AuthorizeCertificationData) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.c.getValue(), AuthorizeCertificationData.class, "com.byted.broadcast.lite");
                if (authorizeCertificationData != null ? authorizeCertificationData.getA() : false) {
                    kotlin.jvm.internal.l.b(bool, "state");
                    if (!bool.booleanValue()) {
                        z = false;
                        behaviorSubject.onNext(Boolean.valueOf(AuthorizeGuideViewModel.a(authorizeGuideViewModel, z, false, 2, null)));
                    }
                }
                z = true;
                behaviorSubject.onNext(Boolean.valueOf(AuthorizeGuideViewModel.a(authorizeGuideViewModel, z, false, 2, null)));
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
        ((y) ZeusTransformUtils.preCheckCast(create5.as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(lifecycleOwner2), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Boolean>() { // from class: com.bytedance.android.livesdk.authorize.AuthorizeGuideViewModel.2
            public /* synthetic */ void accept(Object obj) {
                a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
            }

            public final void a(Boolean bool) {
                boolean z;
                BehaviorSubject behaviorSubject = AuthorizeGuideViewModel.this.j;
                AuthorizeGuideViewModel authorizeGuideViewModel = AuthorizeGuideViewModel.this;
                AuthorizeContentData authorizeContentData = (AuthorizeContentData) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.d.getValue(), AuthorizeContentData.class, "com.byted.broadcast.lite");
                if (authorizeContentData != null ? authorizeContentData.getA() : false) {
                    kotlin.jvm.internal.l.b(bool, "state");
                    if (!bool.booleanValue()) {
                        z = false;
                        behaviorSubject.onNext(Boolean.valueOf(AuthorizeGuideViewModel.a(authorizeGuideViewModel, false, z, 1, null)));
                    }
                }
                z = true;
                behaviorSubject.onNext(Boolean.valueOf(AuthorizeGuideViewModel.a(authorizeGuideViewModel, false, z, 1, null)));
            }
        }, Consumer.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.log.h.a().a("authorize_page_show", ak.a(new kotlin.n[]{t.a("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b()), t.a("scene_type", str2)}), new Object[0]);
    }

    /* compiled from: AuthorizeGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\t0\b\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$Companion;", "", "()V", "STATE_FAILED", "", "STATE_FETCHING", "STATE_SUCCEED", "createObservable", "Lio/reactivex/Observable;", "T", "observable", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <T> Observable<T> a(Observable<T> observable) {
            Observable<T> observeOn = observable.observeOn(AndroidSchedulers.mainThread());
            kotlin.jvm.internal.l.b(observeOn, "observable.observeOn(And…dSchedulers.mainThread())");
            return observeOn;
        }
    }

    public final Observable<AuthorizeCertificationData> a() {
        return b.a((Observable) ZeusTransformUtils.preCheckCast(this.c, Observable.class, "com.byted.broadcast.lite"));
    }

    public final Observable<AuthorizeContentData> b() {
        return b.a((Observable) ZeusTransformUtils.preCheckCast(this.d, Observable.class, "com.byted.broadcast.lite"));
    }

    public final Observable<AuthorizeRelationData> c() {
        return b.a((Observable) ZeusTransformUtils.preCheckCast(this.e, Observable.class, "com.byted.broadcast.lite"));
    }

    public final Observable<Boolean> d() {
        return b.a((Observable) ZeusTransformUtils.preCheckCast(this.f, Observable.class, "com.byted.broadcast.lite"));
    }

    public final Observable<Boolean> e() {
        return b.a((Observable) ZeusTransformUtils.preCheckCast(this.g, Observable.class, "com.byted.broadcast.lite"));
    }

    public final Observable<Boolean> f() {
        return b.a((Observable) ZeusTransformUtils.preCheckCast(this.h, Observable.class, "com.byted.broadcast.lite"));
    }

    public final Observable<Integer> g() {
        return b.a((Observable) ZeusTransformUtils.preCheckCast(this.i, Observable.class, "com.byted.broadcast.lite"));
    }

    public final Observable<Boolean> h() {
        return b.a((Observable) ZeusTransformUtils.preCheckCast(this.j, Observable.class, "com.byted.broadcast.lite"));
    }

    public final Observable<DismissAction> i() {
        return b.a((Observable) ZeusTransformUtils.preCheckCast(this.k, Observable.class, "com.byted.broadcast.lite"));
    }

    public final Observable<DialogInfo> j() {
        return b.a((Observable) ZeusTransformUtils.preCheckCast(this.l, Observable.class, "com.byted.broadcast.lite"));
    }

    public final void k() {
        if (this.m) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "guest_connection");
        ((ILiveSDKService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveSDKService.class), ILiveSDKService.class, "com.byted.broadcast.lite")).handleRealNameConflictWithoutDialog((Activity) ZeusTransformUtils.preCheckCast(this.s, Activity.class, "com.byted.broadcast.lite"), 12345, null, bundle);
        this.m = true;
        a("authorize");
    }

    public final void l() {
        String str;
        if (q() != null) {
            return;
        }
        d dVar = new d(this);
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        FragmentActivity fragmentActivity = this.s;
        AuthorizeContentData authorizeContentData = (AuthorizeContentData) ZeusTransformUtils.preCheckCast(this.d.getValue(), AuthorizeContentData.class, "com.byted.broadcast.lite");
        if (authorizeContentData == null || (str = authorizeContentData.getD()) == null) {
            str = "";
        }
        iUserService.showVcdContentGrant(fragmentActivity, str, this.q, (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.preCheckCast(dVar, IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite"));
        a((a) ZeusTransformUtils.preCheckCast(dVar, a.class, "com.byted.broadcast.lite"));
        a("id");
    }

    public final void m() {
        String str;
        if (r() != null) {
            return;
        }
        g gVar = new g(this);
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        FragmentActivity fragmentActivity = this.s;
        AuthorizeRelationData authorizeRelationData = (AuthorizeRelationData) ZeusTransformUtils.preCheckCast(this.e.getValue(), AuthorizeRelationData.class, "com.byted.broadcast.lite");
        if (authorizeRelationData == null || (str = authorizeRelationData.getD()) == null) {
            str = "";
        }
        iUserService.showVcdRelationshipGrant(fragmentActivity, str, this.q, (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.preCheckCast(gVar, IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite"));
        b((a) ZeusTransformUtils.preCheckCast(gVar, a.class, "com.byted.broadcast.lite"));
        a("relation");
    }

    public final String n() {
        if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.j.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            return null;
        }
        if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.f.getValue(), Boolean.class, "com.byted.broadcast.lite"), false) && kotlin.jvm.internal.l.a(this.p, VcdAuthorizationSource.LINK_IN_ROOM.getH())) {
            if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.g.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_authorize_name_verify_required, "string", "ttlive_authorize_name_verify_required"));
            }
            return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_authorize_name_verify_and_content_required, "string", "ttlive_authorize_name_verify_and_content_required"));
        }
        if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.g.getValue(), Boolean.class, "com.byted.broadcast.lite"), false)) {
            return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_authorize_content_required, "string", "ttlive_authorize_content_required"));
        }
        return null;
    }

    public final String o() {
        if (!kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.j.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            return null;
        }
        if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.h.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_authorize_all_succeed, "string", "ttlive_authorize_all_succeed"));
        }
        return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_authorize_content_succeed, "string", "ttlive_authorize_content_succeed"));
    }

    public final void p() {
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        kotlin.n[] nVarArr = new kotlin.n[3];
        nVarArr[0] = t.a("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        nVarArr[1] = t.a("scene_type", this.q);
        nVarArr[2] = t.a("is_relation", kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(this.h.getValue(), Boolean.class, "com.byted.broadcast.lite"), true) ? "yes" : "no");
        a2.a("authorize_button_submit_success", ak.a(nVarArr), new Object[0]);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void refreshStateIfNeeded() {
        if (this.m) {
            this.m = false;
            IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            ((y) ZeusTransformUtils.preCheckCast(((AuthorizeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(AuthorizeApi.class), AuthorizeApi.class, "com.byted.broadcast.lite")).checkAuthorizationStatus(this.p, currentRoom != null ? currentRoom.getId() : 0L).subscribeOn(Schedulers.io()).doOnSubscribe((Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.r), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new i(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void releaseCallbacks() {
        a((a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite"));
        b((a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ boolean a(AuthorizeGuideViewModel authorizeGuideViewModel, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.f.getValue(), Boolean.class, "com.byted.broadcast.lite");
            if (!(bool != null ? bool.booleanValue() : true)) {
                AuthorizeCertificationData authorizeCertificationData = (AuthorizeCertificationData) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.c.getValue(), AuthorizeCertificationData.class, "com.byted.broadcast.lite");
                if (authorizeCertificationData != null ? authorizeCertificationData.getA() : false) {
                    z = false;
                }
            }
            z = true;
        }
        if ((i2 & 2) != 0) {
            Boolean bool2 = (Boolean) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.g.getValue(), Boolean.class, "com.byted.broadcast.lite");
            if (!(bool2 != null ? bool2.booleanValue() : true)) {
                AuthorizeContentData authorizeContentData = (AuthorizeContentData) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.d.getValue(), AuthorizeContentData.class, "com.byted.broadcast.lite");
                if (authorizeContentData != null ? authorizeContentData.getA() : false) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        return authorizeGuideViewModel.a(z, z2);
    }

    private final void a(String str) {
        com.bytedance.android.livesdk.log.h.a().a("authorize_icon_click", ak.a(new kotlin.n[]{t.a("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b()), t.a("scene_type", this.q), t.a("icon_type", str)}), new Object[0]);
    }

    /* compiled from: AuthorizeGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J!\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0086\u0002J)\u0010\t\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0086\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$CallbackDelegate;", "", "()V", "callback", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$AbsCallback;", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "setValue", "", "value", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private a a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AuthorizeGuideViewModel.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$CallbackDelegate$setValue$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends kotlin.jvm.internal.m implements Function0<ab> {
            a() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                b.this.a = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite");
            }
        }

        public final a a(Object obj, kotlin.c.h<?> hVar) {
            kotlin.jvm.internal.l.d((kotlin.c.h) ZeusTransformUtils.wrapperContextForParams(hVar, kotlin.c.h.class, "com.byted.broadcast.lite"), "property");
            return this.a;
        }

        public final void a(Object obj, kotlin.c.h<?> hVar, a aVar) {
            kotlin.jvm.internal.l.d((kotlin.c.h) ZeusTransformUtils.wrapperContextForParams(hVar, kotlin.c.h.class, "com.byted.broadcast.lite"), "property");
            if (aVar == null) {
                a aVar2 = this.a;
                if (aVar2 != null) {
                    aVar2.a((AuthorizeGuideViewModel) ZeusTransformUtils.preCheckCast((Object) null, AuthorizeGuideViewModel.class, "com.byted.broadcast.lite"));
                }
                this.a = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite");
                return;
            }
            aVar.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
            this.a = aVar;
        }
    }

    /* compiled from: AuthorizeGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0007H\u0016R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0004¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$AbsCallback;", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$AuthorizeCallback;", "viewModel", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;", "(Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;)V", "releaseCallbackTask", "Lkotlin/Function0;", "", "getReleaseCallbackTask", "()Lkotlin/jvm/functions/Function0;", "setReleaseCallbackTask", "(Lkotlin/jvm/functions/Function0;)V", "getViewModel", "()Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;", "setViewModel", "clearCallback", "onAuthorized", "onDisauthorized", "onInterrupted", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class a implements IHostBusiness.AuthorizeCallback {
        public Function0<ab> a;
        private AuthorizeGuideViewModel b;

        public a(AuthorizeGuideViewModel authorizeGuideViewModel) {
            this.b = authorizeGuideViewModel;
        }

        /* renamed from: a, reason: from getter */
        public final AuthorizeGuideViewModel getB() {
            return this.b;
        }

        public final void a(AuthorizeGuideViewModel authorizeGuideViewModel) {
            this.b = authorizeGuideViewModel;
        }

        public final void a(Function0<ab> function0) {
            Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(function02, "<set-?>");
            this.a = function02;
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onAuthorized() {
            b();
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onDisauthorized() {
            b();
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onInterrupted() {
            b();
        }

        private final void b() {
            Function0<ab> function0 = this.a;
            if (function0 == null) {
                kotlin.jvm.internal.l.c("releaseCallbackTask");
            }
            function0.invoke();
        }
    }

    /* compiled from: AuthorizeGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$ContentCallback;", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$AbsCallback;", "viewModel", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;", "(Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;)V", "onAuthorized", "", "onDisauthorized", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AuthorizeGuideViewModel authorizeGuideViewModel) {
            super(authorizeGuideViewModel);
            kotlin.jvm.internal.l.d(authorizeGuideViewModel, "viewModel");
        }

        @Override // com.bytedance.android.livesdk.authorize.AuthorizeGuideViewModel.a, com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onAuthorized() {
            BehaviorSubject behaviorSubject;
            super.onAuthorized();
            AuthorizeGuideViewModel a = getB();
            if (a == null || (behaviorSubject = a.g) == null) {
                return;
            }
            behaviorSubject.onNext(true);
        }

        @Override // com.bytedance.android.livesdk.authorize.AuthorizeGuideViewModel.a, com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onDisauthorized() {
            super.onDisauthorized();
            AuthorizeGuideViewModel a = getB();
            String str = null;
            String str2 = a != null ? a.p : null;
            if (kotlin.jvm.internal.l.a(str2, VcdAuthorizationSource.LOTTERY_CREATE.getH())) {
                str = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_authorize_lottery_create_content_required, "string", "ttlive_authorize_lottery_create_content_required"));
            } else if (kotlin.jvm.internal.l.a(str2, VcdAuthorizationSource.LOTTERY_PARTICIPATE.getH())) {
                str = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_authorize_lottery_participate_content_required, "string", "ttlive_authorize_lottery_participate_content_required"));
            } else if (kotlin.jvm.internal.l.a(str2, VcdAuthorizationSource.LUCKY_BOX_RUSH.getH())) {
                str = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_authorize_lucky_box_rush_content_required, "string", "ttlive_authorize_lucky_box_rush_content_required"));
            } else if (kotlin.jvm.internal.l.a(str2, VcdAuthorizationSource.LUCKY_BOX_SEND.getH())) {
                str = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_authorize_lucky_box_send_content_required, "string", "ttlive_authorize_lucky_box_send_content_required"));
            } else if (kotlin.jvm.internal.l.a(str2, VcdAuthorizationSource.LINK_IN_ROOM.getH())) {
                str = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_authorize_link_in_room_content_required, "string", "ttlive_authorize_link_in_room_content_required"));
            }
            if (str != null) {
                au.a(str);
            }
        }
    }

    /* compiled from: AuthorizeGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$RelationshipCallback;", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$AbsCallback;", "viewModel", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;", "(Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;)V", "onAuthorized", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AuthorizeGuideViewModel authorizeGuideViewModel) {
            super(authorizeGuideViewModel);
            kotlin.jvm.internal.l.d(authorizeGuideViewModel, "viewModel");
        }

        @Override // com.bytedance.android.livesdk.authorize.AuthorizeGuideViewModel.a, com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onAuthorized() {
            BehaviorSubject behaviorSubject;
            super.onAuthorized();
            AuthorizeGuideViewModel a = getB();
            if (a == null || (behaviorSubject = a.h) == null) {
                return;
            }
            behaviorSubject.onNext(true);
        }
    }

    /* compiled from: AuthorizeGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$DismissAction;", "", "toastContent", "", "(Ljava/lang/String;)V", "getToastContent", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.AuthorizeGuideViewModel$f, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class DismissAction {

        /* renamed from: a, reason: from toString */
        private final String toastContent;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, DismissAction.class)) {
                return kotlin.jvm.internal.l.a(this.toastContent, ((DismissAction) ZeusTransformUtils.preCheckCast(other, DismissAction.class, "com.byted.broadcast.lite")).toastContent);
            }
            return false;
        }

        public int hashCode() {
            String str = this.toastContent;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "DismissAction(toastContent=" + this.toastContent + ")";
        }

        public DismissAction(String str) {
            this.toastContent = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getToastContent() {
            return this.toastContent;
        }
    }

    /* compiled from: AuthorizeGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$DialogInfo;", "", IHostAction.BUNDLE_TITLE, "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getTitle", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.AuthorizeGuideViewModel$e, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class DialogInfo {

        /* renamed from: a, reason: from toString */
        private final String title;

        /* renamed from: b, reason: from toString */
        private final String content;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, DialogInfo.class)) {
                return false;
            }
            DialogInfo dialogInfo = (DialogInfo) ZeusTransformUtils.preCheckCast(other, DialogInfo.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.title, dialogInfo.title) && kotlin.jvm.internal.l.a(this.content, dialogInfo.content);
        }

        public int hashCode() {
            String str = this.title;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.content;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "DialogInfo(title=" + this.title + ", content=" + this.content + ")";
        }

        public DialogInfo(String str, String str2) {
            this.title = str;
            this.content = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: b, reason: from getter */
        public final String getContent() {
            return this.content;
        }
    }
}
