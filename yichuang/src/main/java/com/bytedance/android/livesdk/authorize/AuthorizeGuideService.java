package com.bytedance.android.livesdk.authorize;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.x;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.user.AuthorizeResultWithSource;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.VcdAuthorizationSource;
import com.bytedance.android.live.user.authorize.AuthorizeCertificationData;
import com.bytedance.android.live.user.authorize.AuthorizeContentData;
import com.bytedance.android.live.user.authorize.AuthorizeRelationData;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.authorize.AuthorizeGuideViewModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.MaybeConverter;
import io.reactivex.ObservableConverter;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.SingleSubject;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: AuthorizeGuideService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\rH\u0002J\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tJ\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tJ$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideService;", "", "()V", "authorizeGuideSubject", "Lio/reactivex/subjects/SingleSubject;", "", "dialog", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideService$AuthorizeGuideDialog;", "source", "Lcom/bytedance/android/live/user/VcdAuthorizationSource;", "createSubjectAndGuideDialog", "Lio/reactivex/Single;", "release", "", "resumeAfterSwitchedToPortrait", "Lcom/bytedance/android/live/user/AuthorizeResultWithSource;", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "showAuthorizeGuideDialogAfterSwitchToPortrait", "showAuthorizeGuideDialogIfNeeded", "showGuideWithSingle", "subject", "AuthorizeGuideDialog", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AuthorizeGuideService {
    public static final AuthorizeGuideService a = new AuthorizeGuideService();
    private static VcdAuthorizationSource b;
    private static SingleSubject<Boolean> c;
    private static a d;

    /* compiled from: AuthorizeGuideService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/user/AuthorizeResultWithSource;", "it", "", "apply", "(Ljava/lang/Boolean;)Lcom/bytedance/android/live/user/AuthorizeResultWithSource;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T, R> implements Function<T, R> {
        final /* synthetic */ VcdAuthorizationSource a;

        b(VcdAuthorizationSource vcdAuthorizationSource) {
            this.a = vcdAuthorizationSource;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final AuthorizeResultWithSource a(Boolean bool) {
            kotlin.jvm.internal.l.d(bool, "it");
            return new AuthorizeResultWithSource(this.a, bool.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthorizeGuideService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Boolean> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            AuthorizeGuideService.a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthorizeGuideService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            AuthorizeGuideService.a.a();
        }
    }

    private AuthorizeGuideService() {
    }

    public static final /* synthetic */ SingleSubject a(AuthorizeGuideService authorizeGuideService) {
        return c;
    }

    public final Single<Boolean> a(FragmentActivity fragmentActivity, VcdAuthorizationSource vcdAuthorizationSource) {
        User owner;
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(fragmentActivity2, "fragmentActivity");
        kotlin.jvm.internal.l.d(vcdAuthorizationSource, "source");
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom == null || (owner = currentRoom.getOwner()) == null || !owner.isVcdAdversaryContentAuthorized()) {
            Single<Boolean> just = Single.just(true);
            kotlin.jvm.internal.l.b(just, "Single.just(true)");
            return just;
        }
        if (c != null) {
            Single<Boolean> just2 = Single.just(false);
            kotlin.jvm.internal.l.b(just2, "Single.just(false)");
            return just2;
        }
        com.bytedance.android.live.base.model.user.h a3 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic….java).user().currentUser");
        if (a3.isVcdAdversaryContentAuthorized() && vcdAuthorizationSource != VcdAuthorizationSource.LINK_IN_ROOM) {
            Single<Boolean> just3 = Single.just(true);
            kotlin.jvm.internal.l.b(just3, "Single.just(true)");
            return just3;
        }
        return a(a(vcdAuthorizationSource), fragmentActivity2);
    }

    public final boolean b(FragmentActivity fragmentActivity, VcdAuthorizationSource vcdAuthorizationSource) {
        User owner;
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(fragmentActivity2, "fragmentActivity");
        kotlin.jvm.internal.l.d(vcdAuthorizationSource, "source");
        if (fragmentActivity2.getRequestedOrientation() != 0) {
            return false;
        }
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom == null || (owner = currentRoom.getOwner()) == null || !owner.isVcdAdversaryContentAuthorized() || c != null) {
            return false;
        }
        com.bytedance.android.live.base.model.user.h a3 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic….java).user().currentUser");
        if (a3.isVcdAdversaryContentAuthorized() && vcdAuthorizationSource != VcdAuthorizationSource.LINK_IN_ROOM) {
            return false;
        }
        a(vcdAuthorizationSource);
        com.bytedance.android.livesdk.log.h.a = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        com.bytedance.android.livesdk.log.j.b().b("ttlive_room_exit", "showAuthorizeGuide cause to hide interaction");
        com.bytedance.android.livesdk.ak.a.a().a(new HorizontalPlayEvent(1));
        return true;
    }

    public final Single<AuthorizeResultWithSource> a(FragmentActivity fragmentActivity) {
        VcdAuthorizationSource vcdAuthorizationSource;
        SingleSubject<Boolean> singleSubject;
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(fragmentActivity2, "fragmentActivity");
        if (fragmentActivity2.getRequestedOrientation() != 1 || (vcdAuthorizationSource = b) == null || (singleSubject = c) == null) {
            return null;
        }
        return a((Single<Boolean>) ZeusTransformUtils.preCheckCast(singleSubject, Single.class, "com.byted.broadcast.lite"), fragmentActivity2).map((Function) ZeusTransformUtils.preCheckCast(new b(vcdAuthorizationSource), Function.class, "com.byted.broadcast.lite"));
    }

    private final Single<Boolean> a(VcdAuthorizationSource vcdAuthorizationSource) {
        b = vcdAuthorizationSource;
        a aVar = new a();
        Bundle bundle = new Bundle();
        bundle.putString("source", vcdAuthorizationSource.getH());
        aVar.setArguments(bundle);
        d = aVar;
        SingleSubject<Boolean> create = SingleSubject.create();
        c = create;
        kotlin.jvm.internal.l.b(create, "SingleSubject.create<Boo…ideSubject = it\n        }");
        return (Single) ZeusTransformUtils.preCheckCast(create, Single.class, "com.byted.broadcast.lite");
    }

    private final Single<Boolean> a(Single<Boolean> single, FragmentActivity fragmentActivity) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        a aVar = d;
        if (aVar != null) {
            aVar.showNow(fragmentActivity2.getSupportFragmentManager(), a.class.getName());
        }
        Single<Boolean> observeOn = single.doOnDispose((Action) ZeusTransformUtils.preCheckCast(c.a, Action.class, "com.byted.broadcast.lite")).doOnSuccess((Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite")).doOnError((Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread());
        kotlin.jvm.internal.l.b(observeOn, "subject\n                …dSchedulers.mainThread())");
        return observeOn;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthorizeGuideService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements Action {
        public static final c a = new c();

        c() {
        }

        public final void run() {
            AuthorizeGuideService.a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        a aVar = d;
        if (aVar != null) {
            aVar.dismissAllowingStateLoss();
        }
        d = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite");
        c = (SingleSubject) ZeusTransformUtils.preCheckCast((Object) null, SingleSubject.class, "com.byted.broadcast.lite");
        b = (VcdAuthorizationSource) ZeusTransformUtils.preCheckCast((Object) null, VcdAuthorizationSource.class, "com.byted.broadcast.lite");
    }

    /* compiled from: AuthorizeGuideService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J&\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideService$AuthorizeGuideDialog;", "Lcom/bytedance/android/live/BaseDialogFragmentV2;", "()V", "contentAuthorizeItem", "Lcom/bytedance/android/livesdk/authorize/ContentAuthorizeItem;", "nameVerifyItem", "Lcom/bytedance/android/livesdk/authorize/NameVerifyItem;", "relationshipAuthorizeItem", "Lcom/bytedance/android/livesdk/authorize/RelationshipAuthorizeItem;", "taskCompleted", "", "viewModel", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends com.bytedance.android.live.a {
        public static final C0043a a = new C0043a(null);
        private AuthorizeGuideViewModel b;
        private NameVerifyItem c;
        private ContentAuthorizeItem d;
        private RelationshipAuthorizeItem e;
        private boolean f;
        private HashMap g;

        public View a(int i2) {
            if (this.g == null) {
                this.g = new HashMap();
            }
            View view = (View) ZeusTransformUtils.preCheckCast(this.g.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
            if (view != null) {
                return view;
            }
            View view2 = getView();
            if (view2 == null) {
                return null;
            }
            View findViewById = view2.findViewById(i2);
            this.g.put(Integer.valueOf(i2), findViewById);
            return findViewById;
        }

        public void a() {
            HashMap hashMap = this.g;
            if (hashMap != null) {
                hashMap.clear();
            }
        }

        public /* synthetic */ void onDestroyView() {
            super.onDestroyView();
            a();
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "info", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$DialogInfo;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/authorize/AuthorizeGuideService$AuthorizeGuideDialog$onActivityCreated$5$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b<T> implements Consumer<AuthorizeGuideViewModel.DialogInfo> {
            b() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((AuthorizeGuideViewModel.DialogInfo) ZeusTransformUtils.preCheckCast(obj, AuthorizeGuideViewModel.DialogInfo.class, "com.byted.broadcast.lite"));
            }

            public final void a(AuthorizeGuideViewModel.DialogInfo dialogInfo) {
                String content;
                String title;
                if (dialogInfo != null && (title = dialogInfo.getTitle()) != null) {
                    TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a.this.a(ZeusTransformUtils.mapRes(R.id.authorize_title, "id", "authorize_title")), TextView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(textView, "authorize_title");
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(title, CharSequence.class, "com.byted.broadcast.lite"));
                }
                if (dialogInfo == null || (content = dialogInfo.getContent()) == null) {
                    return;
                }
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a.this.a(ZeusTransformUtils.mapRes(R.id.authorize_content, "id", "authorize_content")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView2, "authorize_content");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(content, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Integer;)V", "com/bytedance/android/livesdk/authorize/AuthorizeGuideService$AuthorizeGuideDialog$onActivityCreated$5$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class c<T> implements Consumer<Integer> {
            c() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
            }

            public final void a(Integer num) {
                View view = a.this.getView();
                if (view == null) {
                    throw new u("null cannot be cast to non-null type android.view.ViewGroup");
                }
                TransitionManager.beginDelayedTransition((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite"), (Transition) ZeusTransformUtils.preCheckCast(new AutoTransition().setDuration(200L), Transition.class, "com.byted.broadcast.lite"));
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a.this.a(ZeusTransformUtils.mapRes(R.id.retry_container, "id", "retry_container")), LinearLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(linearLayout, "retry_container");
                linearLayout.setVisibility((num != null && num.intValue() == 2) ? 0 : 8);
                LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a.this.a(ZeusTransformUtils.mapRes(R.id.normal_container, "id", "normal_container")), LinearLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(linearLayout2, "normal_container");
                linearLayout2.setVisibility((num != null && num.intValue() == 2) ? 8 : 0);
                ProgressBar progressBar = (ProgressBar) ZeusTransformUtils.preCheckCast(a.this.a(ZeusTransformUtils.mapRes(R.id.progress_bar, "id", "progress_bar")), ProgressBar.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(progressBar, "progress_bar");
                progressBar.setVisibility((num != null && num.intValue() == 1) ? 0 : 8);
                LinearLayout linearLayout3 = (LinearLayout) ZeusTransformUtils.preCheckCast(a.this.a(ZeusTransformUtils.mapRes(R.id.item_container, "id", "item_container")), LinearLayout.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(linearLayout3, "item_container");
                linearLayout3.setVisibility((num == null || num.intValue() != 3) ? 8 : 0);
            }
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "data", "Lcom/bytedance/android/live/user/authorize/AuthorizeCertificationData;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/authorize/AuthorizeGuideService$AuthorizeGuideDialog$onActivityCreated$5$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class d<T> implements Consumer<AuthorizeCertificationData> {
            final /* synthetic */ AuthorizeGuideViewModel a;
            final /* synthetic */ a b;

            d(AuthorizeGuideViewModel authorizeGuideViewModel, a aVar) {
                this.a = authorizeGuideViewModel;
                this.b = aVar;
            }

            public /* synthetic */ void accept(Object obj) {
                a((AuthorizeCertificationData) ZeusTransformUtils.preCheckCast(obj, AuthorizeCertificationData.class, "com.byted.broadcast.lite"));
            }

            public final void a(AuthorizeCertificationData authorizeCertificationData) {
                TextView b;
                TextView a;
                if (authorizeCertificationData.getA()) {
                    NameVerifyItem nameVerifyItem = this.b.c;
                    if (nameVerifyItem == null) {
                        nameVerifyItem = new NameVerifyItem(this.a, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this.b, LifecycleOwner.class, "com.byted.broadcast.lite"));
                        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(this.b.a(ZeusTransformUtils.mapRes(R.id.item_container, "id", "item_container")), LinearLayout.class, "com.byted.broadcast.lite");
                        LayoutInflater layoutInflater = this.b.getLayoutInflater();
                        kotlin.jvm.internal.l.b(layoutInflater, "layoutInflater");
                        LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(this.b.a(ZeusTransformUtils.mapRes(R.id.item_container, "id", "item_container")), LinearLayout.class, "com.byted.broadcast.lite");
                        kotlin.jvm.internal.l.b(linearLayout2, "item_container");
                        linearLayout.addView(nameVerifyItem.a(layoutInflater, (ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout2, ViewGroup.class, "com.byted.broadcast.lite")));
                        this.b.c = nameVerifyItem;
                        String c = authorizeCertificationData.getB();
                        if (c != null && (a = nameVerifyItem.getB()) != null) {
                            a.setText((CharSequence) ZeusTransformUtils.preCheckCast(c, CharSequence.class, "com.byted.broadcast.lite"));
                        }
                        String d = authorizeCertificationData.getC();
                        if (d != null && (b = nameVerifyItem.getC()) != null) {
                            b.setText((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite"));
                        }
                    }
                    nameVerifyItem.a(authorizeCertificationData.getA());
                }
            }
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "data", "Lcom/bytedance/android/live/user/authorize/AuthorizeContentData;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/authorize/AuthorizeGuideService$AuthorizeGuideDialog$onActivityCreated$5$4"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$e */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class e<T> implements Consumer<AuthorizeContentData> {
            final /* synthetic */ AuthorizeGuideViewModel a;
            final /* synthetic */ a b;

            e(AuthorizeGuideViewModel authorizeGuideViewModel, a aVar) {
                this.a = authorizeGuideViewModel;
                this.b = aVar;
            }

            public /* synthetic */ void accept(Object obj) {
                a((AuthorizeContentData) ZeusTransformUtils.preCheckCast(obj, AuthorizeContentData.class, "com.byted.broadcast.lite"));
            }

            public final void a(AuthorizeContentData authorizeContentData) {
                TextView b;
                TextView a;
                if (authorizeContentData.getA()) {
                    ContentAuthorizeItem contentAuthorizeItem = this.b.d;
                    if (contentAuthorizeItem == null) {
                        contentAuthorizeItem = new ContentAuthorizeItem(this.a, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this.b, LifecycleOwner.class, "com.byted.broadcast.lite"));
                        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(this.b.a(ZeusTransformUtils.mapRes(R.id.item_container, "id", "item_container")), LinearLayout.class, "com.byted.broadcast.lite");
                        LayoutInflater layoutInflater = this.b.getLayoutInflater();
                        kotlin.jvm.internal.l.b(layoutInflater, "layoutInflater");
                        LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(this.b.a(ZeusTransformUtils.mapRes(R.id.item_container, "id", "item_container")), LinearLayout.class, "com.byted.broadcast.lite");
                        kotlin.jvm.internal.l.b(linearLayout2, "item_container");
                        linearLayout.addView(contentAuthorizeItem.a(layoutInflater, (ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout2, ViewGroup.class, "com.byted.broadcast.lite")));
                        this.b.d = contentAuthorizeItem;
                        String c = authorizeContentData.getB();
                        if (c != null && (a = contentAuthorizeItem.getB()) != null) {
                            a.setText((CharSequence) ZeusTransformUtils.preCheckCast(c, CharSequence.class, "com.byted.broadcast.lite"));
                        }
                        String d = authorizeContentData.getC();
                        if (d != null && (b = contentAuthorizeItem.getC()) != null) {
                            b.setText((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite"));
                        }
                    }
                    contentAuthorizeItem.a(authorizeContentData.getA());
                }
            }
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "data", "Lcom/bytedance/android/live/user/authorize/AuthorizeRelationData;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/authorize/AuthorizeGuideService$AuthorizeGuideDialog$onActivityCreated$5$5"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$f */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class f<T> implements Consumer<AuthorizeRelationData> {
            final /* synthetic */ AuthorizeGuideViewModel a;
            final /* synthetic */ a b;

            f(AuthorizeGuideViewModel authorizeGuideViewModel, a aVar) {
                this.a = authorizeGuideViewModel;
                this.b = aVar;
            }

            public /* synthetic */ void accept(Object obj) {
                a((AuthorizeRelationData) ZeusTransformUtils.preCheckCast(obj, AuthorizeRelationData.class, "com.byted.broadcast.lite"));
            }

            public final void a(AuthorizeRelationData authorizeRelationData) {
                TextView b;
                TextView a;
                if (authorizeRelationData.getA()) {
                    RelationshipAuthorizeItem relationshipAuthorizeItem = this.b.e;
                    if (relationshipAuthorizeItem == null) {
                        relationshipAuthorizeItem = new RelationshipAuthorizeItem(this.a, (LifecycleOwner) ZeusTransformUtils.preCheckCast(this.b, LifecycleOwner.class, "com.byted.broadcast.lite"));
                        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(this.b.a(ZeusTransformUtils.mapRes(R.id.item_container, "id", "item_container")), LinearLayout.class, "com.byted.broadcast.lite");
                        LayoutInflater layoutInflater = this.b.getLayoutInflater();
                        kotlin.jvm.internal.l.b(layoutInflater, "layoutInflater");
                        LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(this.b.a(ZeusTransformUtils.mapRes(R.id.item_container, "id", "item_container")), LinearLayout.class, "com.byted.broadcast.lite");
                        kotlin.jvm.internal.l.b(linearLayout2, "item_container");
                        linearLayout.addView(relationshipAuthorizeItem.a(layoutInflater, (ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout2, ViewGroup.class, "com.byted.broadcast.lite")));
                        this.b.e = relationshipAuthorizeItem;
                        String c = authorizeRelationData.getB();
                        if (c != null && (a = relationshipAuthorizeItem.getB()) != null) {
                            a.setText((CharSequence) ZeusTransformUtils.preCheckCast(c, CharSequence.class, "com.byted.broadcast.lite"));
                        }
                        String d = authorizeRelationData.getC();
                        if (d != null && (b = relationshipAuthorizeItem.getC()) != null) {
                            b.setText((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite"));
                        }
                    }
                    relationshipAuthorizeItem.a(authorizeRelationData.getA());
                }
            }
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V", "com/bytedance/android/livesdk/authorize/AuthorizeGuideService$AuthorizeGuideDialog$onActivityCreated$5$6"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$g */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class g<T> implements Consumer<Boolean> {
            g() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
            }

            public final void a(Boolean bool) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a.this.a(ZeusTransformUtils.mapRes(R.id.apply_button, "id", "apply_button")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView, "apply_button");
                kotlin.jvm.internal.l.b(bool, "it");
                textView.setActivated(bool.booleanValue());
                a.this.f = bool.booleanValue();
            }
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "action", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel$DismissAction;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/authorize/AuthorizeGuideService$AuthorizeGuideDialog$onActivityCreated$5$10"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$h */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class h<T> implements Consumer<AuthorizeGuideViewModel.DismissAction> {
            h() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((AuthorizeGuideViewModel.DismissAction) ZeusTransformUtils.preCheckCast(obj, AuthorizeGuideViewModel.DismissAction.class, "com.byted.broadcast.lite"));
            }

            public final void a(AuthorizeGuideViewModel.DismissAction dismissAction) {
                String toastContent = dismissAction.getToastContent();
                if (toastContent != null) {
                    au.a(toastContent);
                }
                a.this.dismissAllowingStateLoss();
            }
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "test", "(Ljava/lang/Boolean;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$l */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class l<T> implements Predicate<Boolean> {
            public static final l a = new l();

            l() {
            }

            public final Boolean a(Boolean bool) {
                kotlin.jvm.internal.l.d(bool, "it");
                return bool;
            }

            public /* synthetic */ boolean test(Object obj) {
                return a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            }
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$m */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class m<T> implements Consumer<Boolean> {
            public static final m a = new m();

            m() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
            }

            public final void a(Boolean bool) {
                SingleSubject a2 = AuthorizeGuideService.a(AuthorizeGuideService.a);
                if (a2 != null) {
                    a2.onSuccess(bool);
                }
            }
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$n */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class n<T> implements Consumer<Throwable> {
            public static final n a = new n();

            n() {
            }

            public final void a(Throwable th) {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideService$AuthorizeGuideDialog$Companion;", "", "()V", "KEY_SOURCE", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0043a {
            private C0043a() {
            }

            public /* synthetic */ C0043a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }

        public Dialog onCreateDialog(Bundle savedInstanceState) {
            Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
            kotlin.jvm.internal.l.b(onCreateDialog, "super.onCreateDialog(savedInstanceState)");
            ak.a(onCreateDialog, 1);
            Window window = onCreateDialog.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.windowAnimations = ZeusTransformUtils.mapRes(R.style.ttlive_webview_dialog_bottom_popup_anim_vertical, "style", "ttlive_webview_dialog_bottom_popup_anim_vertical");
                window.setAttributes(attributes);
            }
            return onCreateDialog;
        }

        public void onDismiss(DialogInterface dialog) {
            SingleSubject a2;
            super.onDismiss((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite"));
            SingleSubject a3 = AuthorizeGuideService.a(AuthorizeGuideService.a);
            if (a3 == null || a3.hasValue() || (a2 = AuthorizeGuideService.a(AuthorizeGuideService.a)) == null) {
                return;
            }
            a2.onSuccess(false);
        }

        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            kotlin.jvm.internal.l.d(inflater, "inflater");
            return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_authorize_guide, "layout", "ttlive_dialog_authorize_guide"), container, false, "com.byted.broadcast.lite");
        }

        public void onActivityCreated(Bundle savedInstanceState) {
            String str;
            Window window;
            super.onActivityCreated(savedInstanceState);
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.height = -1;
                window.setAttributes(attributes);
                window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            }
            Bundle arguments = getArguments();
            if (arguments == null || (str = arguments.getString("source")) == null) {
                str = "";
            }
            a(ZeusTransformUtils.mapRes(R.id.outside_area, "id", "outside_area")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new i(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.retry_text, "id", "retry_text")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new j(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.apply_button, "id", "apply_button")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new k(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            LifecycleOwner lifecycleOwner = (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite");
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(fragmentActivity, "activity!!");
            AuthorizeGuideViewModel authorizeGuideViewModel = new AuthorizeGuideViewModel(str, str, lifecycleOwner, fragmentActivity);
            ((y) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.j().as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
            ((y) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.g().as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
            ((y) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.a().as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new d(authorizeGuideViewModel, this), Consumer.class, "com.byted.broadcast.lite"));
            ((y) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.b().as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new e(authorizeGuideViewModel, this), Consumer.class, "com.byted.broadcast.lite"));
            ((y) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.c().as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new f(authorizeGuideViewModel, this), Consumer.class, "com.byted.broadcast.lite"));
            ((y) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.h().as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"));
            ((x) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.h().firstOrError().filter((Predicate) ZeusTransformUtils.preCheckCast(l.a, Predicate.class, "com.byted.broadcast.lite")).as((MaybeConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), MaybeConverter.class, "com.byted.broadcast.lite")), x.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(m.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(n.a, Consumer.class, "com.byted.broadcast.lite"));
            ((y) ZeusTransformUtils.preCheckCast(authorizeGuideViewModel.i().as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"));
            this.b = authorizeGuideViewModel;
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$i */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class i implements View.OnClickListener {
            i() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.dismissAllowingStateLoss();
            }
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$j */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class j implements View.OnClickListener {
            j() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuthorizeGuideViewModel authorizeGuideViewModel = a.this.b;
                if (authorizeGuideViewModel != null) {
                    authorizeGuideViewModel.refreshStateIfNeeded();
                }
            }
        }

        /* compiled from: AuthorizeGuideService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.authorize.b$a$k */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class k implements View.OnClickListener {
            k() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String n;
                String o;
                kotlin.jvm.internal.l.b(view, "view");
                if (!view.isActivated()) {
                    AuthorizeGuideViewModel authorizeGuideViewModel = a.this.b;
                    if (authorizeGuideViewModel == null || (n = authorizeGuideViewModel.n()) == null) {
                        return;
                    }
                    au.a(n);
                    return;
                }
                SingleSubject a = AuthorizeGuideService.a(AuthorizeGuideService.a);
                if (a != null) {
                    a.onSuccess(Boolean.valueOf(a.this.f));
                }
                AuthorizeGuideViewModel authorizeGuideViewModel2 = a.this.b;
                if (authorizeGuideViewModel2 != null) {
                    authorizeGuideViewModel2.p();
                }
                AuthorizeGuideViewModel authorizeGuideViewModel3 = a.this.b;
                if (authorizeGuideViewModel3 == null || (o = authorizeGuideViewModel3.o()) == null) {
                    return;
                }
                au.a(o);
            }
        }
    }
}
