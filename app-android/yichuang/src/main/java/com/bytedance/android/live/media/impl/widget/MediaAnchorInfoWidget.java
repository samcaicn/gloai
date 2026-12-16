package com.bytedance.android.live.media.impl.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.AuthenticationInfo;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.HostInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.FitTextView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.media.impl.portrait.IIntroductionView;
import com.bytedance.android.live.media.impl.utils.FollowMoveDownUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.ab;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.e;
import com.bytedance.android.livesdk.utils.ar;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.facebook.drawee.d.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.SingleConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.u;

/* compiled from: MediaAnchorInfoWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0011\u0018\u0000 Z2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001ZB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010;\u001a\u00020\fH\u0002J\b\u0010<\u001a\u00020=H\u0016J\u0012\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010AH\u0002J\u0012\u0010B\u001a\u00020?2\b\u0010C\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010D\u001a\u00020?2\u0006\u0010E\u001a\u00020FH\u0002J\u001f\u0010G\u001a\u00020?2\u0010\u0010H\u001a\f\u0012\u0006\b\u0001\u0012\u00020J\u0018\u00010IH\u0016¢\u0006\u0002\u0010KJ\u001f\u0010L\u001a\u00020?2\u0010\u0010H\u001a\f\u0012\u0006\b\u0001\u0012\u00020J\u0018\u00010IH\u0016¢\u0006\u0002\u0010KJ\b\u0010M\u001a\u00020?H\u0016J\b\u0010N\u001a\u00020?H\u0002J\b\u0010O\u001a\u00020?H\u0002J\b\u0010P\u001a\u00020?H\u0002J\b\u0010Q\u001a\u00020?H\u0002J\b\u0010R\u001a\u00020?H\u0002J\u0010\u0010S\u001a\u00020?2\u0006\u0010T\u001a\u00020=H\u0002J\b\u0010U\u001a\u00020?H\u0002J\b\u0010V\u001a\u00020?H\u0002J\b\u0010W\u001a\u00020?H\u0002J\b\u0010X\u001a\u00020?H\u0002J\b\u0010Y\u001a\u00020?H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u001b\u0010 \u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R#\u0010%\u001a\n &*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b'\u0010(R#\u0010*\u001a\n &*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010$\u001a\u0004\b+\u0010,R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R#\u00102\u001a\n &*\u0004\u0018\u00010\u00140\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010$\u001a\u0004\b3\u0010,R#\u00105\u001a\n &*\u0004\u0018\u000106068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010$\u001a\u0004\b7\u00108R\u0010\u0010:\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/bytedance/android/live/media/impl/widget/MediaAnchorInfoWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "activity", "Landroidx/fragment/app/FragmentActivity;", "anchorName", "Landroid/widget/TextView;", "avatar", "Lcom/bytedance/android/live/core/widget/HSImageView;", "clickHere", "", "enterLiveSource", "", "followLayout", "Landroid/view/View;", "followProgress", "Landroid/widget/ProgressBar;", "followSinglePlus", "Landroid/widget/ImageView;", "followView", "hasClickFollow", "introductionView", "Lcom/bytedance/android/live/media/impl/portrait/IIntroductionView;", "getIntroductionView", "()Lcom/bytedance/android/live/media/impl/portrait/IIntroductionView;", "setIntroductionView", "(Lcom/bytedance/android/live/media/impl/portrait/IIntroductionView;)V", "isFollowStyle3", "isPortrait", "Ljava/lang/Boolean;", "mFollowAniPath", "getMFollowAniPath", "()Ljava/lang/String;", "mFollowAniPath$delegate", "Lkotlin/Lazy;", "mMediaFollowAnimator", "kotlin.jvm.PlatformType", "getMMediaFollowAnimator", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "mMediaFollowAnimator$delegate", "normalBg", "getNormalBg", "()Landroid/widget/ImageView;", "normalBg$delegate", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "successBg", "getSuccessBg", "successBg$delegate", "successLabel", "Lcom/bytedance/android/live/core/widget/FitTextView;", "getSuccessLabel", "()Lcom/bytedance/android/live/core/widget/FitTextView;", "successLabel$delegate", "verifyIcon", "enableFollowMoveDown", "getLayoutId", "", "logOnWannaFollow", "", "user", "Lcom/bytedance/android/live/base/model/user/User;", "onChanged", "kvData", "onFollowSuccess", "pair", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "playFollowSuccessAnimator", "setFollowBg", "setFollowContent", "setFollowStyle", "setFollowViewStyle", "setFollowViewVisible", "visible", "showAnchorProfile", "updateUiOnFollowCanceled", "updateUiOnFollowSuccess", "updateUiOnLoad", "wannaFollow", "Companion", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MediaAnchorInfoWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private HSImageView b;
    private TextView c;
    private HSImageView d;
    private View e;
    private TextView f;
    private ProgressBar g;
    private ImageView h;
    private FragmentActivity m;
    private Room n;
    private boolean o;
    private String p;
    private Boolean q;
    private boolean r;
    private IIntroductionView s;
    private boolean t;
    public static final a a = new a(null);
    private static final String w = w;
    private static final String w = w;
    private final kotlin.g i = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g j = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g k = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new n(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g l = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new o(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g u = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
    private final CompositeDisposable v = new CompositeDisposable();

    /* JADX INFO: Access modifiers changed from: private */
    public final HSImageView d() {
        return (HSImageView) ZeusTransformUtils.preCheckCast(this.i.a(), HSImageView.class, "com.byted.broadcast.lite");
    }

    private final ImageView e() {
        return (ImageView) ZeusTransformUtils.preCheckCast(this.j.a(), ImageView.class, "com.byted.broadcast.lite");
    }

    private final ImageView f() {
        return (ImageView) ZeusTransformUtils.preCheckCast(this.k.a(), ImageView.class, "com.byted.broadcast.lite");
    }

    private final FitTextView j() {
        return (FitTextView) ZeusTransformUtils.preCheckCast(this.l.a(), FitTextView.class, "com.byted.broadcast.lite");
    }

    private final String k() {
        return (String) ZeusTransformUtils.preCheckCast(this.u.a(), String.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\"\u0010\u0003\u001a\u001e\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00050\u00050\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/base/model/user/User;", "kotlin.jvm.PlatformType", "response", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Lcom/bytedance/android/live/base/model/user/User$UserExtra;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T, R> implements Function<T, R> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.b.class, "com.byted.broadcast.lite"));
        }

        public final User a(com.bytedance.android.live.network.response.b<User, User.b> bVar) {
            kotlin.jvm.internal.l.d(bVar, "response");
            return (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "iuser", "Lcom/bytedance/android/live/base/model/user/User;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<User> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((User) ZeusTransformUtils.preCheckCast(obj, User.class, "com.byted.broadcast.lite"));
        }

        public final void a(User user) {
            User owner;
            if (MediaAnchorInfoWidget.this.isViewValid()) {
                User from = User.from((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(user, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
                Room room = (Room) ZeusTransformUtils.preCheckCast(MediaAnchorInfoWidget.this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
                if (room != null && (owner = room.getOwner()) != null) {
                    kotlin.jvm.internal.l.b(from, "user");
                    owner.setFollowInfo(from.getFollowInfo());
                }
                if (from.isFollowingByRoomAuth(room != null ? room.getRoomAuthStatus() : null)) {
                    MediaAnchorInfoWidget.this.z();
                } else if (MediaAnchorInfoWidget.this.o) {
                    MediaAnchorInfoWidget.this.m();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Throwable> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k<T> implements Consumer<FollowPair> {
        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
        }

        public final void a(FollowPair followPair) {
            MediaAnchorInfoWidget mediaAnchorInfoWidget = MediaAnchorInfoWidget.this;
            kotlin.jvm.internal.l.b(followPair, "it");
            mediaAnchorInfoWidget.a(followPair);
        }
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l<T> implements Consumer<Throwable> {
        public static final l a = new l();

        l() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/user/FollowWithVerifyParams;", "kotlin.jvm.PlatformType", "allow", "", "invoke", "com/bytedance/android/live/media/impl/widget/MediaAnchorInfoWidget$wannaFollow$1$followObservable$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class p extends kotlin.jvm.internal.m implements Function1<Boolean, com.bytedance.android.livesdk.user.e> {
        final /* synthetic */ User a;
        final /* synthetic */ MediaAnchorInfoWidget b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(User user, MediaAnchorInfoWidget mediaAnchorInfoWidget) {
            super(1);
            this.a = user;
            this.b = mediaAnchorInfoWidget;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }

        public final com.bytedance.android.livesdk.user.e a(boolean z) {
            e.c cVar = new e.c();
            User user = this.a;
            kotlin.jvm.internal.l.b(user, "user");
            b.a aVar = (b.a) ZeusTransformUtils.preCheckCast(cVar.a(user.getId()), b.a.class, "com.byted.broadcast.lite");
            Room room = this.b.n;
            e.c cVar2 = (e.c) ZeusTransformUtils.preCheckCast(((e.c) ZeusTransformUtils.preCheckCast(((e.c) ZeusTransformUtils.preCheckCast(aVar.c(room != null ? room.getRequestId() : null), e.c.class, "com.byted.broadcast.lite")).d(this.b.p), e.c.class, "com.byted.broadcast.lite")).e("live"), e.c.class, "com.byted.broadcast.lite");
            Room room2 = this.b.n;
            Long valueOf = room2 != null ? Long.valueOf(room2.getId()) : null;
            if (valueOf == null) {
                kotlin.jvm.internal.l.a();
            }
            com.bytedance.android.livesdk.user.e d = ((e.c) ZeusTransformUtils.preCheckCast(((e.c) ZeusTransformUtils.preCheckCast(((e.c) ZeusTransformUtils.preCheckCast(((e.c) ZeusTransformUtils.preCheckCast(((e.c) ZeusTransformUtils.preCheckCast(cVar2.a(valueOf.longValue()), e.c.class, "com.byted.broadcast.lite")).a((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.m, "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")), e.c.class, "com.byted.broadcast.lite")).f("live_detail"), e.c.class, "com.byted.broadcast.lite")).a(z), e.c.class, "com.byted.broadcast.lite")).g("follow"), e.c.class, "com.byted.broadcast.lite")).d();
            kotlin.jvm.internal.l.b(d, "FollowWithVerifyParams.B…etScene(\"follow\").build()");
            return d;
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/media/impl/widget/MediaAnchorInfoWidget$Companion;", "", "()V", "WEBP_PREFIX", "", "getWEBP_PREFIX", "()Ljava/lang/String;", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String a() {
            return MediaAnchorInfoWidget.w;
        }
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/widget/HSImageView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<HSImageView> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HSImageView invoke() {
            return (HSImageView) ZeusTransformUtils.preCheckCast(MediaAnchorInfoWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.media_follow_animator, "id", "media_follow_animator")), HSImageView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<ImageView> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ImageView invoke() {
            return (ImageView) ZeusTransformUtils.preCheckCast(MediaAnchorInfoWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_background, "id", "media_normal_background")), ImageView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class n extends kotlin.jvm.internal.m implements Function0<ImageView> {
        n() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ImageView invoke() {
            return (ImageView) ZeusTransformUtils.preCheckCast(MediaAnchorInfoWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.media_follow_success_bg, "id", "media_follow_success_bg")), ImageView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/widget/FitTextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class o extends kotlin.jvm.internal.m implements Function0<FitTextView> {
        o() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FitTextView invoke() {
            return (FitTextView) ZeusTransformUtils.preCheckCast(MediaAnchorInfoWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.follow_success, "id", "follow_success")), FitTextView.class, "com.byted.broadcast.lite");
        }
    }

    public final void a(IIntroductionView iIntroductionView) {
        this.s = (IIntroductionView) ZeusTransformUtils.wrapperContextForParams(iIntroductionView, IIntroductionView.class, "com.byted.broadcast.lite");
    }

    /* renamed from: b, reason: from getter */
    public final IIntroductionView getS() {
        return this.s;
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<String> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return MediaAnchorInfoWidget.a.a() + ZeusTransformUtils.mapRes(R.drawable.ttlive_media_follow_success, "drawable", "ttlive_media_follow_success");
        }
    }

    public void a(Object[] objArr) {
        this.b = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_anchor_avatar, "id", "media_anchor_avatar")), HSImageView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_anchor_name, "id", "media_anchor_name")), TextView.class, "com.byted.broadcast.lite");
        this.d = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_anchor_verify, "id", "media_anchor_verify")), HSImageView.class, "com.byted.broadcast.lite");
        this.e = findViewById(ZeusTransformUtils.mapRes(R.id.follow_layout, "id", "follow_layout"));
        this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), TextView.class, "com.byted.broadcast.lite");
        this.g = (ProgressBar) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.follow_progress, "id", "follow_progress")), ProgressBar.class, "com.byted.broadcast.lite");
        TextView textView = this.f;
        if (textView != null) {
            textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_follow_single_plus, "id", "media_follow_single_plus")), ImageView.class, "com.byted.broadcast.lite");
        this.h = imageView;
        if (imageView != null) {
            imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new i(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        this.contentView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new j(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MediaAnchorInfoWidget.this.r = true;
            MediaAnchorInfoWidget.this.m();
        }
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MediaAnchorInfoWidget.this.r = true;
            MediaAnchorInfoWidget.this.m();
        }
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            IIntroductionView s = MediaAnchorInfoWidget.this.getS();
            if (s != null) {
                s.c();
            }
            MediaAnchorInfoWidget.this.l();
        }
    }

    public void b(Object[] objArr) {
        ImageModel imageModel;
        User owner;
        View view;
        int i2;
        String str;
        Context context = this.context;
        if (context == null) {
            throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
        }
        this.m = (FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        this.n = com.bytedance.android.live.core.utils.l.a(aVar).a();
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar2, "dataCenter");
        this.q = Boolean.valueOf(com.bytedance.android.live.core.utils.l.a(aVar2).b());
        TextView textView = this.f;
        if (textView != null) {
            textView.setVisibility(0);
        }
        n();
        Room room = this.n;
        String str2 = null;
        User owner2 = room != null ? room.getOwner() : null;
        HSImageView hSImageView = this.b;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        this.contentView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_media_anchor_bg, "drawable", "ttlive_media_anchor_bg"));
        HSImageView hSImageView2 = this.b;
        if (owner2 != null) {
            Room room2 = this.n;
            imageModel = owner2.getAvatarThumbByRoomAuth(room2 != null ? room2.getRoomAuthStatus() : null);
        } else {
            imageModel = null;
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, imageModel, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setMaxWidth(ay.b(90.0f));
        }
        if (!w()) {
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setAlpha(0.8f);
            }
            TextView textView4 = this.c;
            if (textView4 != null) {
                textView4.setTypeface(null, 0);
            }
        } else {
            TextView textView5 = this.c;
            if (textView5 != null) {
                textView5.setAlpha(1.0f);
            }
            TextView textView6 = this.c;
            if (textView6 != null) {
                textView6.setTypeface(null, 1);
            }
        }
        TextView textView7 = this.c;
        if (textView7 != null) {
            if (owner2 != null) {
                Room room3 = this.n;
                str = owner2.getNickNameByRoomAuth(room3 != null ? room3.getRoomAuthStatus() : null);
            } else {
                str = null;
            }
            textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
        this.o = false;
        this.p = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("log_enter_live_source", ""), String.class, "com.byted.broadcast.lite");
        if (owner2 != null) {
            View view2 = this.e;
            if (view2 != null) {
                Room room4 = this.n;
                if (owner2.isFollowingByRoomAuth(room4 != null ? room4.getRoomAuthStatus() : null)) {
                    Boolean bool = this.q;
                    if (bool == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    if (!bool.booleanValue()) {
                        i2 = 8;
                        view2.setVisibility(i2);
                    }
                }
                i2 = 0;
                view2.setVisibility(i2);
            }
            if (FollowMoveDownUtils.a.a()) {
                Boolean bool2 = this.q;
                if (bool2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (bool2.booleanValue() && (view = this.e) != null) {
                    view.setVisibility(0);
                }
            }
            Room room5 = this.n;
            if (owner2.isFollowingByRoomAuth(room5 != null ? room5.getRoomAuthStatus() : null)) {
                UIUtils.setViewVisibility(findViewById(ZeusTransformUtils.mapRes(R.id.space, "id", "space")), 0);
            }
            if (owner2.isVerifyUser()) {
                HSImageView hSImageView3 = this.d;
                AuthenticationInfo authenticationInfo = owner2.mAuthenticationInfo;
                com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView3, authenticationInfo != null ? authenticationInfo.authenticationBadge : null);
                UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.d, View.class, "com.byted.broadcast.lite"), 0);
            }
        }
        CompositeDisposable compositeDisposable = this.v;
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        Room room6 = this.n;
        if (room6 != null && (owner = room6.getOwner()) != null) {
            str2 = owner.getId();
        }
        if (str2 == null) {
            kotlin.jvm.internal.l.a();
        }
        compositeDisposable.add(user.c(str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new k(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(l.a, Consumer.class, "com.byted.broadcast.lite")));
        this.dataCenter.b("data_login_event", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("cmd_update_live_hotspot_show", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        if (!w()) {
            this.contentView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_media_anchor_landscape_bg_new, "drawable", "ttlive_media_anchor_landscape_bg_new"));
            this.contentView.setPadding(0, 0, ay.b(6), 0);
            UIUtils.setLayoutParams((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), ay.b(26), ay.b(26));
        } else {
            this.contentView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_media_anchor_bg, "drawable", "ttlive_media_anchor_bg"));
            this.contentView.setPadding(0, 0, ay.b(2), 0);
            UIUtils.setLayoutParams((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), ay.b(18), ay.b(18));
        }
        this.t = false;
        y();
        o();
    }

    public void a_() {
        this.v.clear();
        if (this.dataCenter != null) {
            this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_media_anchor_widget, "layout", "ttlive_media_anchor_widget");
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        User owner;
        if (!isViewValid() || dVar == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.a(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        String a2 = dVar.a();
        int hashCode = a2.hashCode();
        if (hashCode != 256598095) {
            if (hashCode == 506917167 && a2.equals("data_login_event")) {
                ab abVar = (ab) ZeusTransformUtils.preCheckCast(dVar.b(), ab.class, "com.byted.broadcast.lite");
                if (abVar == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (abVar.a) {
                    com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
                    Room room = this.n;
                    String id = (room == null || (owner = room.getOwner()) == null) ? null : owner.getId();
                    if (id == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    ((ac) ZeusTransformUtils.preCheckCast(user.b(id).observeOn(AndroidSchedulers.mainThread()).map((Function) ZeusTransformUtils.preCheckCast(e.a, Function.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDispose(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.a, Consumer.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            return;
        }
        if (a2.equals("cmd_update_live_hotspot_show")) {
            if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                TextView textView = this.c;
                if (textView != null) {
                    textView.setMaxWidth((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(this.m, Context.class, "com.byted.broadcast.lite"), 60.0f));
                    return;
                }
                return;
            }
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setMaxWidth((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(this.m, Context.class, "com.byted.broadcast.lite"), 90.0f));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        Room room = this.n;
        User owner = room != null ? room.getOwner() : null;
        String id = owner != null ? owner.getId() : null;
        if (id == null) {
            kotlin.jvm.internal.l.a();
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(id);
        userProfileEvent.setClickUserPosition(UserProfileEvent.POSITION_OPEN_TOP_LEFT_ANCHOR);
        com.bytedance.android.livesdk.ak.a.a().a(userProfileEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        if (isViewValid()) {
            if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", "live_detail");
                bundle.putString("action_type", "follow");
                bundle.putString("source", "live");
                bundle.putString("v1_source", "follow");
                this.o = true;
                ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(this.context, LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setEnterFrom("live_detail").setActionType("follow").setSource("follow").setFromType(1).build()).subscribe((io.reactivex.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), io.reactivex.Observer.class, "com.byted.broadcast.lite"));
                return;
            }
            Room room = this.n;
            if (room != null) {
                User owner = room.getOwner();
                IInternalFollowTool iInternalFollowTool = (IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite");
                Context context = this.context;
                kotlin.jvm.internal.l.b(context, "context");
                iInternalFollowTool.makeFollowByRoom(context, room, (Function1) ZeusTransformUtils.preCheckCast(new p(owner, this), Function1.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(getAutoUnbindTransformer(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((io.reactivex.Observer) ZeusTransformUtils.preCheckCast(new q(iInternalFollowTool, room, this), io.reactivex.Observer.class, "com.byted.broadcast.lite"));
                a(8);
                ProgressBar progressBar = this.g;
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                }
                a(owner);
            }
        }
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/media/impl/widget/MediaAnchorInfoWidget$wannaFollow$1$1", "Lio/reactivex/Observer;", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "onComplete", "", "onError", "e", "", "onNext", "pair", "onSubscribe", "d", "Lio/reactivex/disposables/Disposable;", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class q implements io.reactivex.Observer<FollowPair> {
        final /* synthetic */ IInternalFollowTool a;
        final /* synthetic */ Room b;
        final /* synthetic */ MediaAnchorInfoWidget c;

        public void onComplete() {
        }

        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.l.d((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"), "d");
        }

        q(IInternalFollowTool iInternalFollowTool, Room room, MediaAnchorInfoWidget mediaAnchorInfoWidget) {
            this.a = (IInternalFollowTool) ZeusTransformUtils.wrapperContextForParams(iInternalFollowTool, IInternalFollowTool.class, "com.byted.broadcast.lite");
            this.b = room;
            this.c = mediaAnchorInfoWidget;
        }

        public /* synthetic */ void onNext(Object obj) {
            a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
        }

        public void a(FollowPair followPair) {
            kotlin.jvm.internal.l.d(followPair, "pair");
            IInternalFollowTool iInternalFollowTool = this.a;
            Context context = this.c.context;
            kotlin.jvm.internal.l.b(context, "context");
            iInternalFollowTool.showToastWithFollowStateSyncCheck(context, this.b, followPair);
            this.c.a(followPair);
        }

        public void onError(Throwable th) {
            kotlin.jvm.internal.l.d(th, "e");
            if (this.c.isViewValid()) {
                this.c.a(0);
                ProgressBar progressBar = this.c.g;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                com.bytedance.android.live.core.utils.o.a(this.c.context, th);
            }
        }
    }

    private final void a(User user) {
        if (x()) {
            Boolean bool = this.q;
            if (bool == null) {
                kotlin.jvm.internal.l.a();
            }
            if (bool.booleanValue() && !this.r) {
                return;
            }
        }
        try {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("growth_deepevent", String.valueOf(1));
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            ar arVar = ar.a;
            Room room = this.n;
            map.put("live_type", arVar.a(room != null ? room.getStreamType() : null));
            hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(ar.a.a(this.n), Map.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.u.h a2 = com.bytedance.android.livesdk.u.h.a();
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Object[] objArr = new Object[6];
            objArr[0] = com.bytedance.android.livesdk.u.c.p.class;
            String id = user != null ? user.getId() : null;
            if (id == null) {
                kotlin.jvm.internal.l.a();
            }
            objArr[1] = new com.bytedance.android.livesdk.u.c.e("live", id);
            objArr[2] = new s().b("live_interact").a("live_detail");
            objArr[3] = Room.class;
            objArr[4] = com.bytedance.android.livesdk.u.c.u.class;
            objArr[5] = com.bytedance.android.livesdk.u.c.j.a();
            a2.a("livesdk_follow", map2, objArr);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.f, View.class, "com.byted.broadcast.lite"), i2);
        if (this.t) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.h, View.class, "com.byted.broadcast.lite"), i2);
        }
    }

    private final void n() {
        if (!x() || !w()) {
            try {
                View view = this.e;
                if (view != null) {
                    view.setBackgroundDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_follow_layout_bg, "drawable", "ttlive_follow_layout_bg")));
                }
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_media_follow_btn_text, "color", "ttlive_media_follow_btn_text")));
                }
                ImageView e2 = e();
                kotlin.jvm.internal.l.b(e2, "normalBg");
                e2.setVisibility(8);
                FitTextView j2 = j();
                kotlin.jvm.internal.l.b(j2, "successLabel");
                j2.setVisibility(8);
                ImageView f2 = f();
                kotlin.jvm.internal.l.b(f2, "successBg");
                f2.setVisibility(8);
                return;
            } catch (Exception e3) {
                e3.printStackTrace();
                return;
            }
        }
        try {
            View view2 = this.e;
            if (view2 != null) {
                view2.setBackgroundResource(0);
            }
            View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_background, "id", "media_normal_background"));
            kotlin.jvm.internal.l.b(findViewById, "findViewById<ImageView>(….media_normal_background)");
            ((ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite")).setAlpha(1.0f);
            View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.media_follow_success_bg, "id", "media_follow_success_bg"));
            kotlin.jvm.internal.l.b(findViewById2, "findViewById<ImageView>(….media_follow_success_bg)");
            ((ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite")).setAlpha(0.0f);
            ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_background, "id", "media_normal_background")), ImageView.class, "com.byted.broadcast.lite")).setImageDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_follow_red, "drawable", "ttlive_bg_live_follow_red")));
            TextView textView2 = this.f;
            if (textView2 != null) {
                textView2.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private final void o() {
        TextView textView;
        if (w() && (textView = this.f) != null) {
            textView.setCompoundDrawables(null, null, null, null);
        }
        if (x()) {
            return;
        }
        p();
        q();
    }

    private final void p() {
        try {
            View view = this.e;
            if (view != null) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "getContext()");
                view.setBackgroundDrawable(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_follow_red, "drawable", "ttlive_bg_live_follow_red")));
            }
        } catch (Exception unused) {
        }
    }

    private final void q() {
        TextView textView = this.f;
        if (textView != null) {
            textView.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_random_cancel_text, "color", "ttlive_pk_random_cancel_text")));
        }
        HSImageView d2 = d();
        if (d2 != null) {
            ae.a((View) ZeusTransformUtils.preCheckCast(d2, View.class, "com.byted.broadcast.lite"), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_media_follow_animator_width, "dimen", "ttlive_media_follow_animator_width")));
        }
        View view = this.e;
        if (view != null) {
            ae.b(view, an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_media_anchor_follow_height, "dimen", "ttlive_media_anchor_follow_height")));
        }
        View view2 = this.e;
        if (view2 != null) {
            ae.a(view2, -2);
        }
        int d3 = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_media_follow_plus_size, "dimen", "ttlive_media_follow_plus_size"));
        int d4 = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_media_follow_padding_horizontal, "dimen", "ttlive_media_follow_padding_horizontal"));
        Drawable c2 = an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_follow_button_image_white_46, "drawable", "ttlive_follow_button_image_white_46"));
        if (c2 != null) {
            c2.setBounds(0, 0, d3, d3);
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setCompoundDrawables(c2, null, null, null);
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
        }
        TextView textView4 = this.f;
        if (textView4 != null) {
            textView4.setCompoundDrawablePadding(an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_media_follow_padding_icon, "dimen", "ttlive_media_follow_padding_icon")));
        }
        TextView textView5 = this.f;
        if (textView5 != null) {
            textView5.setPadding(d4, 0, d4, 0);
        }
    }

    private final boolean x() {
        return w();
    }

    private final void y() {
        User owner;
        if (w() && x()) {
            ImageView e2 = e();
            kotlin.jvm.internal.l.b(e2, "normalBg");
            e2.setVisibility(0);
            ImageView f2 = f();
            kotlin.jvm.internal.l.b(f2, "successBg");
            f2.setVisibility(0);
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
            if (room == null || (owner = room.getOwner()) == null) {
                return;
            }
            if (owner.isFollowingByRoomAuth(room.getRoomAuthStatus())) {
                TextView textView = this.f;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView e3 = e();
                kotlin.jvm.internal.l.b(e3, "normalBg");
                e3.setAlpha(0.0f);
                ImageView f3 = f();
                kotlin.jvm.internal.l.b(f3, "successBg");
                f3.setAlpha(1.0f);
                FitTextView j2 = j();
                kotlin.jvm.internal.l.b(j2, "successLabel");
                j2.setVisibility(0);
                FitTextView j3 = j();
                kotlin.jvm.internal.l.b(j3, "successLabel");
                j3.setAlpha(1.0f);
                return;
            }
            TextView textView2 = this.f;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            ImageView e4 = e();
            kotlin.jvm.internal.l.b(e4, "normalBg");
            e4.setAlpha(1.0f);
            ImageView f4 = f();
            kotlin.jvm.internal.l.b(f4, "successBg");
            f4.setAlpha(0.0f);
            FitTextView j4 = j();
            kotlin.jvm.internal.l.b(j4, "successLabel");
            j4.setVisibility(8);
            return;
        }
        ImageView e5 = e();
        kotlin.jvm.internal.l.b(e5, "normalBg");
        e5.setVisibility(8);
        ImageView f5 = f();
        kotlin.jvm.internal.l.b(f5, "successBg");
        f5.setVisibility(8);
        FitTextView j5 = j();
        kotlin.jvm.internal.l.b(j5, "successLabel");
        j5.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FollowPair followPair) {
        Room room;
        HostInfo hostInfo;
        if (isViewValid() && (room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite")) != null) {
            User owner = room.getOwner();
            if (owner != null) {
                owner.setFollowStatus(followPair.getFollowStatus());
            }
            if (followPair.isSyncFollow()) {
                User owner2 = room.getOwner();
                if (((owner2 == null || (hostInfo = owner2.getHostInfo()) == null) ? null : hostInfo.getFollowInfo()) != null) {
                    User owner3 = room.getOwner();
                    kotlin.jvm.internal.l.b(owner3, "room.owner");
                    HostInfo hostInfo2 = owner3.getHostInfo();
                    kotlin.jvm.internal.l.b(hostInfo2, "room.owner.hostInfo");
                    FollowInfo followInfo = hostInfo2.getFollowInfo();
                    kotlin.jvm.internal.l.b(followInfo, "room.owner.hostInfo.followInfo");
                    followInfo.setFollowStatus(followPair.getFollowStatus());
                }
            }
            if (!room.getOwner().isFollowingByRoomAuth(room.mRoomAuthStatus)) {
                B();
            } else {
                z();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        if (x()) {
            Boolean bool = this.q;
            if (bool == null) {
                kotlin.jvm.internal.l.a();
            }
            if (bool.booleanValue()) {
                ProgressBar progressBar = this.g;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                TextView textView = this.f;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                A();
                return;
            }
        }
        ProgressBar progressBar2 = this.g;
        if (progressBar2 != null) {
            progressBar2.setVisibility(8);
        }
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
        UIUtils.setViewVisibility(findViewById(ZeusTransformUtils.mapRes(R.id.space, "id", "space")), 0);
    }

    /* compiled from: MediaAnchorInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/media/impl/widget/MediaAnchorInfoWidget$playFollowSuccessAnimator$listener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFinalImageSet", "", "id", "", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        m() {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                ((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).c();
                ((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).a((com.facebook.fresco.animation.b.b) ZeusTransformUtils.preCheckCast(new a(), com.facebook.fresco.animation.b.b.class, "com.byted.broadcast.lite"));
            }
        }

        /* compiled from: MediaAnchorInfoWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/media/impl/widget/MediaAnchorInfoWidget$playFollowSuccessAnimator$listener$1$onFinalImageSet$1", "Lcom/facebook/fresco/animation/drawable/BaseAnimationListener;", "onAnimationFrame", "", "drawable2", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "frameNumber", "", "onAnimationStart", "onAnimationStop", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends com.facebook.fresco.animation.b.c {
            public void onAnimationFrame(com.facebook.fresco.animation.b.a aVar, int i) {
            }

            public void onAnimationStart(com.facebook.fresco.animation.b.a aVar) {
            }

            a() {
            }

            public void onAnimationStop(com.facebook.fresco.animation.b.a aVar) {
                HSImageView d = MediaAnchorInfoWidget.this.d();
                kotlin.jvm.internal.l.b(d, "mMediaFollowAnimator");
                d.setVisibility(8);
            }
        }
    }

    private final void A() {
        m mVar = new m();
        com.facebook.drawee.backends.pipeline.e a2 = com.facebook.drawee.backends.pipeline.c.a();
        a2.a(k());
        a2.a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(mVar, com.facebook.drawee.b.e.class, "com.byted.broadcast.lite"));
        a2.c(true);
        com.facebook.drawee.b.a j2 = a2.j();
        HSImageView d2 = d();
        kotlin.jvm.internal.l.b(d2, "mMediaFollowAnimator");
        com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(d2.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(aVar, "mMediaFollowAnimator.hierarchy");
        aVar.a(q.b.g);
        HSImageView d3 = d();
        kotlin.jvm.internal.l.b(d3, "mMediaFollowAnimator");
        d3.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        HSImageView d4 = d();
        kotlin.jvm.internal.l.b(d4, "mMediaFollowAnimator");
        d4.setVisibility(0);
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_background, "id", "media_normal_background")), ImageView.class, "com.byted.broadcast.lite");
        ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_follow_success_bg, "id", "media_follow_success_bg")), ImageView.class, "com.byted.broadcast.lite");
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.follow_success, "id", "follow_success"));
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        textView.setAlpha(0.0f);
        textView.setVisibility(0);
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(150L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, "alpha", 0.0f, 1.0f);
        ofFloat2.setDuration(150L);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textView2, "alpha", 0.0f, 1.0f);
        ofFloat3.setDuration(150L);
        ofFloat3.setStartDelay(1000L);
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.start();
    }

    private final void B() {
        if (x()) {
            Boolean bool = this.q;
            if (bool == null) {
                kotlin.jvm.internal.l.a();
            }
            if (bool.booleanValue()) {
                View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.media_normal_background, "id", "media_normal_background"));
                kotlin.jvm.internal.l.b(findViewById, "findViewById<ImageView>(….media_normal_background)");
                ((ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite")).setAlpha(1.0f);
                View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.media_follow_success_bg, "id", "media_follow_success_bg"));
                kotlin.jvm.internal.l.b(findViewById2, "findViewById<ImageView>(….media_follow_success_bg)");
                ((ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite")).setAlpha(0.0f);
                View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.follow_success, "id", "follow_success"));
                kotlin.jvm.internal.l.b(findViewById3, "findViewById<TextView>(R.id.follow_success)");
                ((TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite")).setVisibility(8);
                TextView textView = this.f;
                if (textView != null) {
                    textView.setVisibility(0);
                }
            }
        }
        View view = this.e;
        if (view != null) {
            view.setVisibility(0);
        }
        a(0);
        ProgressBar progressBar = this.g;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }
}
