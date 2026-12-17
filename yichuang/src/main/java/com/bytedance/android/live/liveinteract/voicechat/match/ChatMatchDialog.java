package com.bytedance.android.live.liveinteract.voicechat.match;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.plantform.base.g;
import com.bytedance.android.live.liveinteract.voicechat.match.controller.ChatMatchController;
import com.bytedance.android.live.liveinteract.voicechat.match.utils.VibratorUtils;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.FastMatchTopicItemView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.model.interact.GetUserWaitingRankResult;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bz;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdk.utils.StringLimitUtils;
import com.bytedance.android.livesdk.widget.CountDownWithDescTextView;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.u;

/* compiled from: ChatMatchDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\n\u0002\u0018\u0002\n\u0002\u0010\\ChatMatchLogger\n\u0002\\ChatMatchLogger\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0005\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0005\n\u0002\u0010\u000e\n\u0002\\ChatMatchLogger\u0004\n\u0002\u0010\u000b\n\u0002\\ChatMatchLogger\u0005\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0006\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\r\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0005\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0005\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0003\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0007\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0003\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\\ChatMatchLogger\u0002\u0018\u0000 \u0085\u00012\u00020\u0001:\u0002\u0085\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010P\u001a\u00020Q2\\ChatMatchLogger\u0010R\u001a\u0004\u0018\u00010S2\f\u0010T\u001a\\ChatMatchLogger\u0012\u0004\u0012\u00020Q0UH\u0002J\u0010\u0010V\u001a\u00020Q2\u0006\u0010W\u001a\u00020XH\u0002J\u0010\u0010Y\u001a\u00020Q2\u0006\u0010W\u001a\u00020XH\u0002J\\ChatMatchLogger\u0010Z\u001a\u00020QH\u0002J\u0017\u0010[\u001a\u00020Q2\\ChatMatchLogger\u0010\\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010]J\u0012\u0010^\u001a\u00020Q2\\ChatMatchLogger\u0010_\u001a\u0004\u0018\u00010`H\u0016J\u0012\u0010a\u001a\u00020Q2\\ChatMatchLogger\u0010_\u001a\u0004\u0018\u00010`H\u0016J\u0012\u0010b\u001a\u00020c2\\ChatMatchLogger\u0010_\u001a\u0004\u0018\u00010`H\u0016J&\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010f\u001a\u00020g2\\ChatMatchLogger\u0010h\u001a\u0004\u0018\u00010i2\\ChatMatchLogger\u0010_\u001a\u0004\u0018\u00010`H\u0016J\\ChatMatchLogger\u0010j\u001a\u00020QH\u0016J\u0012\u0010k\u001a\u00020Q2\\ChatMatchLogger\u0010l\u001a\u0004\u0018\u00010mH\u0016J\u001a\u0010n\u001a\u00020Q2\u0006\u0010o\u001a\u00020e2\\ChatMatchLogger\u0010_\u001a\u0004\u0018\u00010`H\u0016J\\ChatMatchLogger\u0010p\u001a\u00020 H\u0002J\u0006\u0010q\u001a\u00020QJ\u0006\u0010r\u001a\u00020QJ\u0010\u0010s\u001a\u00020Q2\u0006\u0010t\u001a\u00020\u0005H\u0002J\u0010\u0010u\u001a\u00020Q2\u0006\u0010v\u001a\u00020\u0005H\u0002J\u0010\u0010w\u001a\u00020Q2\u0006\u0010x\u001a\u00020SH\u0002J\u0010\u0010y\u001a\u00020Q2\u0006\u0010x\u001a\u00020SH\u0002J\u0010\u0010z\u001a\u00020Q2\u0006\u0010{\u001a\u00020 H\u0002J\u0010\u0010|\u001a\u00020Q2\\ChatMatchLogger\u0010}\u001a\u0004\u0018\u00010AJ\u0010\u0010~\u001a\u00020Q2\u0006\u0010\u007f\u001a\u00020\u0005H\u0002J%\u0010\u0080\u0001\u001a\u00020Q2\\ChatMatchLogger\u0010\u0081\u0001\u001a\u00030\u0082\u00012\u0010\u0010\u0083\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0084\u0001H\u0002R \u0010\u0003\u001a\\ChatMatchLogger\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\ChatMatchLogger\u0006\u0010\u0007\"\u0004\\ChatMatchLogger\\ChatMatchLogger\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\ChatMatchLogger\u0010\u0010\u0011\"\u0004\\ChatMatchLogger\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\ChatMatchLogger\u0016\u0010\u0017\"\u0004\\ChatMatchLogger\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u0005X\u0086D¢\u0006\\ChatMatchLogger\n\u0000\u001a\u0004\\ChatMatchLogger\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\ChatMatchLogger!\u0010\"\"\u0004\\ChatMatchLogger#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\ChatMatchLogger'\u0010(\"\u0004\\ChatMatchLogger)\u0010*R\u000e\u0010+\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\ChatMatchLogger.\u0010/\"\u0004\b0\u00101R\u0014\u00102\u001a\u00020\u0005X\u0086D¢\u0006\\ChatMatchLogger\n\u0000\u001a\u0004\b3\u0010\u001eR\u001a\u00104\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\"\"\u0004\b6\u0010$R\u001a\u00107\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\"\"\u0004\b9\u0010$R\u001c\u0010:\u001a\u0004\u0018\u00010;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\ChatMatchLogger<\u0010=\"\u0004\\ChatMatchLogger>\u0010?R\u001c\u0010@\u001a\u0004\u0018\u00010AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0011\u0010F\u001a\u00020G¢\u0006\\ChatMatchLogger\n\u0000\u001a\u0004\bH\u0010IR\u001c\u0010J\u001a\u0004\u0018\u00010KX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006\u0086\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchDialog;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "applyStateObserver", "Lcom/bytedance/android/livesdkapi/base/Observer;", "", "getApplyStateObserver", "()Lcom/bytedance/android/livesdkapi/base/Observer;", "setApplyStateObserver", "(Lcom/bytedance/android/livesdkapi/base/Observer;)V", "chatMatchController", "Lcom/bytedance/android/live/liveinteract/voicechat/match/controller/ChatMatchController;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "dialogHeightAnim", "Landroid/animation/ValueAnimator;", "getDialogHeightAnim", "()Landroid/animation/ValueAnimator;", "setDialogHeightAnim", "(Landroid/animation/ValueAnimator;)V", "fastMatchIconUrl", "", "female", "getFemale", "()I", "fromApplyReason", "", "getFromApplyReason", "()Z", "setFromApplyReason", "(Z)V", "guideLine", "Lcom/bytedance/android/livesdk/message/model/LinkMicGuideMessage$FastMatchGuideline;", "getGuideLine", "()Lcom/bytedance/android/livesdk/message/model/LinkMicGuideMessage$FastMatchGuideline;", "setGuideLine", "(Lcom/bytedance/android/livesdk/message/model/LinkMicGuideMessage$FastMatchGuideline;)V", "isAnchor", "logger", "Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchLogger;", "getLogger", "()Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchLogger;", "setLogger", "(Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchLogger;)V", "male", "getMale", "matchStateWhenCreate", "getMatchStateWhenCreate", "setMatchStateWhenCreate", "needVibratorAfterViewCreated", "getNeedVibratorAfterViewCreated", "setNeedVibratorAfterViewCreated", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "titleText", "Lcom/bytedance/android/livesdkapi/message/Text;", "getTitleText", "()Lcom/bytedance/android/livesdkapi/message/Text;", "setTitleText", "(Lcom/bytedance/android/livesdkapi/message/Text;)V", "vibratorUtils", "Lcom/bytedance/android/live/liveinteract/voicechat/match/utils/VibratorUtils;", "getVibratorUtils", "()Lcom/bytedance/android/live/liveinteract/voicechat/match/utils/VibratorUtils;", "vm", "Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchViewModel;", "getVm", "()Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchViewModel;", "setVm", "(Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchViewModel;)V", "adjustDialogHeightWithAnim", "", "matchData", "Lcom/bytedance/android/live/liveinteract/voicechat/match/model/FastMatchData;", "animEnd", "Lkotlin/Function0;", "bindWaitCount", "matchedUser", "Lcom/bytedance/android/live/base/model/user/User;", "bindWaitCountStyleV2", "hideKeyBoard", "jumpIfNeed", "wattingCount", "(Ljava/lang/Integer;)V", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onViewCreated", "view", "shouldHideTopView", "startMatch", "startMatchForShake", "startVibratorForMatch", "vibratorLevel", "updateApplyText", "state", "updateMatched", "fastMatchData", "updateMatchedStyleV2", "updateMatching", "matching", "updateTitleText", "text", "updateTopView", "visible", "updateTopicList", "topicContainer", "Landroid/widget/LinearLayout;", "topicList", "", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ChatMatchDialog extends LiveDialogFragment {
    public static final a a = new a(null);
    private Room d;
    private ChatMatchViewModel e;
    private com.bytedance.ies.sdk.widgets.a f;
    private Text g;
    private boolean h;
    private bz.c i;
    private ChatMatchLogger k;
    private boolean l;
    private ValueAnimator m;
    private boolean o;
    private ChatMatchController q;
    private boolean r;
    private HashMap t;
    private final int ChatMatchLogger = 1;
    private final int c = 2;
    private CompositeDisposable j = new CompositeDisposable();
    private final VibratorUtils n = new VibratorUtils();
    private final String p = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/fast_match_icon_style_v2.webp";
    private Observer<Integer> s = (Observer) ZeusTransformUtils.preCheckCast(new d(), Observer.class, "com.byted.broadcast.lite");

    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\ChatMatchLogger\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\\ChatMatchLogger\u0002"}, d2 = {"<anonymous>", "", "disableDragDown"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements g.c {
        public static final f a = new f();

        f() {
        }

        public /* synthetic */ boolean a(int i) {
            return g.c.-CC.$default$a(this, i);
        }

        public final boolean disableDragDown() {
            return true;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.t;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public View _$_findCachedViewById(int i2) {
        if (this.t == null) {
            this.t = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.t.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.t.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\\ChatMatchLogger\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "matchData", "Lcom/bytedance/android/live/liveinteract/voicechat/match/model/FastMatchData;", "onChanged", "com/bytedance/android/live/liveinteract/voicechat/match/ChatMatchDialog$onViewCreated$2$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements androidx.lifecycle.Observer<com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a> {
        i() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ChatMatchDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\\ChatMatchLogger\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/live/liveinteract/voicechat/match/ChatMatchDialog$onViewCreated$2$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$i$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function0<ab> {
            final /* synthetic */ com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a ChatMatchLogger;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar) {
                super(0);
                this.ChatMatchLogger = aVar;
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                ChatMatchDialog.this.a(this.ChatMatchLogger);
            }
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar) {
            if (aVar != null) {
                ChatMatchDialog.this.a(VibratorUtils.a.ChatMatchLogger());
                ChatMatchDialog.a(ChatMatchDialog.this, aVar, (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(aVar), Function0.class, "com.byted.broadcast.lite"));
                return;
            }
            com.facebook.drawee.ChatMatchLogger.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(ChatMatchDialog.this.p).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(ChatMatchDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ivHead, "id", "ivHead")), HSImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.ChatMatchLogger(hSImageView, "ivHead");
            hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(ChatMatchDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ivGender, "id", "ivGender")), ImageView.class, "com.byted.broadcast.lite");
            if (imageView != null) {
                imageView.setVisibility(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n implements View.OnClickListener {
        n() {
        }

        /* compiled from: ChatMatchDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\ChatMatchLogger\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\\ChatMatchLogger\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$n$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function0<ab> {
            AnonymousClass1() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                Dialog dialog = ChatMatchDialog.this.getDialog();
                if (dialog != null) {
                    dialog.setCanceledOnTouchOutside(true);
                }
                ChatMatchViewModel e = ChatMatchDialog.this.getE();
                if (e != null) {
                    e.q();
                    ChatMatchLogger k = ChatMatchDialog.this.getK();
                    if (k != null) {
                        k.a(ChatMatchLogger.a.a((Integer) ZeusTransformUtils.preCheckCast(e.f().getValue(), Integer.class, "com.byted.broadcast.lite"), (Boolean) ZeusTransformUtils.preCheckCast(e.e().getValue(), Boolean.class, "com.byted.broadcast.lite")).a(), "cancel_play", ChatMatchLogger.a.ChatMatchLogger());
                    }
                    ChatMatchLogger k2 = ChatMatchDialog.this.getK();
                    if (k2 != null) {
                        k2.a(com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c.ChatMatchLogger.a());
                    }
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChatMatchDialog.a(ChatMatchDialog.this, null, (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o implements View.OnClickListener {
        o() {
        }

        /* compiled from: ChatMatchDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\ChatMatchLogger\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\\ChatMatchLogger\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$o$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function0<ab> {
            AnonymousClass1() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                ChatMatchViewModel e = ChatMatchDialog.this.getE();
                if (e != null) {
                    ChatMatchViewModel.a(e, ChatMatchDialog.this.getD(), 0, 2, null);
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChatMatchLogger k;
            ChatMatchViewModel e = ChatMatchDialog.this.getE();
            if (e != null && (k = ChatMatchDialog.this.getK()) != null) {
                k.a(ChatMatchLogger.a.a((Integer) ZeusTransformUtils.preCheckCast(e.f().getValue(), Integer.class, "com.byted.broadcast.lite"), (Boolean) ZeusTransformUtils.preCheckCast(e.e().getValue(), Boolean.class, "com.byted.broadcast.lite")).a(), "again_match", ChatMatchLogger.a.ChatMatchLogger());
            }
            Dialog dialog = ChatMatchDialog.this.getDialog();
            if (dialog != null) {
                dialog.setCanceledOnTouchOutside(true);
            }
            ChatMatchDialog.a(ChatMatchDialog.this, null, (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, "com.byted.broadcast.lite"));
            ChatMatchLogger k2 = ChatMatchDialog.this.getK();
            if (k2 != null) {
                k2.a(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\\ChatMatchLogger\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/live/liveinteract/voicechat/match/ChatMatchDialog$startMatch$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class q implements Runnable {
        final /* synthetic */ ChatMatchViewModel a;
        final /* synthetic */ ChatMatchDialog ChatMatchLogger;

        q(ChatMatchViewModel chatMatchViewModel, ChatMatchDialog chatMatchDialog) {
            this.a = chatMatchViewModel;
            this.ChatMatchLogger = chatMatchDialog;
        }

        /* compiled from: ChatMatchDialog.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\\ChatMatchLogger\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/live/liveinteract/voicechat/match/ChatMatchDialog$startMatch$1$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$q$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function0<ab> {
            AnonymousClass1() {
                super(0);
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                q.this.a.a(q.this.ChatMatchLogger.getD(), 0);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            ChatMatchDialog.a(this.ChatMatchLogger, null, (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\\ChatMatchLogger\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\\ChatMatchLogger\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\\ChatMatchLogger\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Observer<Integer> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            ChatMatchViewModel e;
            ChatMatchLogger k;
            MutableLiveData<Boolean> ChatMatchLogger;
            if (num != null) {
                if (num != null && num.intValue() == 2) {
                    ChatMatchViewModel e2 = ChatMatchDialog.this.getE();
                    if (kotlin.jvm.internal.l.a((e2 == null || (ChatMatchLogger = e2.ChatMatchLogger()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(ChatMatchLogger.getValue(), Boolean.class, "com.byted.broadcast.lite"), true) && (e = ChatMatchDialog.this.getE()) != null && (k = ChatMatchDialog.this.getK()) != null) {
                        k.ChatMatchLogger(ChatMatchLogger.a.a((Integer) ZeusTransformUtils.preCheckCast(e.f().getValue(), Integer.class, "com.byted.broadcast.lite"), (Boolean) ZeusTransformUtils.preCheckCast(e.e().getValue(), Boolean.class, "com.byted.broadcast.lite")).a(), "occupation", ChatMatchLogger.a.ChatMatchLogger());
                    }
                    ChatMatchViewModel e3 = ChatMatchDialog.this.getE();
                    if (e3 != null) {
                        e3.q();
                    }
                    ChatMatchDialog.this.dismiss();
                }
                ChatMatchDialog chatMatchDialog = ChatMatchDialog.this;
                kotlin.jvm.internal.l.ChatMatchLogger(num, "it");
                chatMatchDialog.ChatMatchLogger(num.intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\\ChatMatchLogger\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\\ChatMatchLogger\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\\ChatMatchLogger\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements androidx.lifecycle.Observer<Integer> {
        final /* synthetic */ int ChatMatchLogger;

        e(int i) {
            this.ChatMatchLogger = i;
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            String str = "";
            if (this.ChatMatchLogger == 9) {
                if (ChatMatchDialog.this.r) {
                    CountDownWithDescTextView countDownWithDescTextView = (CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(ChatMatchDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.match_go_btn, "id", "match_go_btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite");
                    String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_ktv_go, "string", "ttlive_interact_match_ktv_go"));
                    kotlin.jvm.internal.l.ChatMatchLogger(a, "ResUtil.getString(R.stri…ve_interact_match_ktv_go)");
                    countDownWithDescTextView.setDescText(a);
                } else {
                    CountDownWithDescTextView countDownWithDescTextView2 = (CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(ChatMatchDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.match_go_btn, "id", "match_go_btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite");
                    String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_ktv_go, "string", "ttlive_interact_match_ktv_go"));
                    kotlin.jvm.internal.l.ChatMatchLogger(a2, "ResUtil.getString(R.stri…ve_interact_match_ktv_go)");
                    if (num != null && !ChatMatchDialog.this.r) {
                        str = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_go_count_down, "string", "ttlive_interact_match_go_count_down"), new Object[]{String.valueOf(num.intValue())});
                    }
                    kotlin.jvm.internal.l.ChatMatchLogger(str, "if ((it == null)|| (isAn…ount_down, it.toString())");
                    countDownWithDescTextView2.a(a2, str);
                }
            } else if (ChatMatchDialog.this.r) {
                CountDownWithDescTextView countDownWithDescTextView3 = (CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(ChatMatchDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.match_go_btn, "id", "match_go_btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite");
                String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_chat_go, "string", "ttlive_interact_match_chat_go"));
                kotlin.jvm.internal.l.ChatMatchLogger(a3, "ResUtil.getString(R.stri…e_interact_match_chat_go)");
                countDownWithDescTextView3.setDescText(a3);
            } else {
                CountDownWithDescTextView countDownWithDescTextView4 = (CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(ChatMatchDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.match_go_btn, "id", "match_go_btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite");
                String a4 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_chat_go, "string", "ttlive_interact_match_chat_go"));
                kotlin.jvm.internal.l.ChatMatchLogger(a4, "ResUtil.getString(R.stri…e_interact_match_chat_go)");
                if (num != null && !ChatMatchDialog.this.r) {
                    str = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_go_count_down, "string", "ttlive_interact_match_go_count_down"), new Object[]{String.valueOf(num.intValue())});
                }
                kotlin.jvm.internal.l.ChatMatchLogger(str, "if ((it == null)|| (isAn…ount_down, it.toString())");
                countDownWithDescTextView4.a(a4, str);
            }
            ChatMatchDialog.this.a(num);
        }
    }

    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\\ChatMatchLogger\u0002\n\u0002\\ChatMatchLogger\u0003\u0010\u0000\u001a\u00020\u00012\\ChatMatchLogger\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\\ChatMatchLogger\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "isMatching", "", "onChanged", "(Ljava/lang/Boolean;)V", "com/bytedance/android/live/liveinteract/voicechat/match/ChatMatchDialog$onViewCreated$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h<T> implements androidx.lifecycle.Observer<Boolean> {
        h() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            ChatMatchDialog.this.ChatMatchLogger(kotlin.jvm.internal.l.a(bool, true));
        }
    }

    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\n\u0002\\ChatMatchLogger\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "respose", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/interact/GetUserWaitingRankResult;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/voicechat/match/ChatMatchDialog$onViewCreated$3$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j<T> implements Consumer<com.bytedance.android.live.network.response.d<GetUserWaitingRankResult>> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<GetUserWaitingRankResult> dVar) {
            GetUserWaitingRankResult getUserWaitingRankResult;
            TextView textView;
            if (dVar == null || (getUserWaitingRankResult = (GetUserWaitingRankResult) ZeusTransformUtils.preCheckCast(dVar.data, GetUserWaitingRankResult.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            ChatMatchDialog.this.a(getUserWaitingRankResult.getDisplayText());
            if (ChatMatchDialog.this.getG() == null || (textView = (TextView) ZeusTransformUtils.preCheckCast(ChatMatchDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvMatchTitle, "id", "tvMatchTitle")), TextView.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.chatroom.textmessage.e.a(getUserWaitingRankResult.getDisplayText(), ""), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k<T> implements Consumer<Throwable> {
        public static final k a = new k();

        k() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public static final /* synthetic */ void a(ChatMatchDialog chatMatchDialog, com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar, Function0 function0) {
        chatMatchDialog.a(aVar, (Function0<ab>) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: from getter */
    public final Room getD() {
        return this.d;
    }

    public final void a(Room room) {
        this.d = room;
    }

    public final void a(ChatMatchViewModel chatMatchViewModel) {
        this.e = chatMatchViewModel;
    }

    /* renamed from: ChatMatchLogger, reason: from getter */
    public final ChatMatchViewModel getE() {
        return this.e;
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.f = aVar;
    }

    public final void a(Text text) {
        this.g = text;
    }

    /* renamed from: c, reason: from getter */
    public final Text getG() {
        return this.g;
    }

    public final void a(boolean z) {
        this.h = z;
    }

    public final void a(bz.c cVar) {
        this.i = cVar;
    }

    /* renamed from: d, reason: from getter */
    public final ChatMatchLogger getK() {
        return this.k;
    }

    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\\ChatMatchLogger\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\\ChatMatchLogger\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\\ChatMatchLogger\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0005\u001a\u00020\u00062\\ChatMatchLogger\u0010\u0007\u001a\u0004\u0018\u00010\b2\\ChatMatchLogger\u0010\t\u001a\u0004\u0018\u00010\n2\\ChatMatchLogger\u0010\u000b\u001a\u0004\u0018\u00010\f2\\ChatMatchLogger\u0010\r\u001a\u0004\u0018\u00010\u000e2\\ChatMatchLogger\\ChatMatchLogger\u0002\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchDialog$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchDialog;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "guideLine", "Lcom/bytedance/android/livesdk/message/model/LinkMicGuideMessage$FastMatchGuideline;", "titleText", "Lcom/bytedance/android/livesdkapi/message/Text;", "fromApplyReason", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final ChatMatchDialog a(Room room, com.bytedance.ies.sdk.widgets.a aVar, bz.c cVar, Text text, boolean z) {
            ChatMatchDialog chatMatchDialog = new ChatMatchDialog();
            chatMatchDialog.a(room);
            chatMatchDialog.a(aVar);
            chatMatchDialog.a(cVar);
            chatMatchDialog.a(text);
            chatMatchDialog.a(z);
            chatMatchDialog.a((ChatMatchViewModel) ZeusTransformUtils.preCheckCast(com.bytedance.live.datacontext.DataContexts.a(ChatMatchWidget.a, ChatMatchViewModel.class), ChatMatchViewModel.class, "com.byted.broadcast.lite"));
            return chatMatchDialog;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Room room = this.d;
        if (room != null) {
            this.k = new ChatMatchLogger(room);
        }
        ChatMatchViewModel chatMatchViewModel = this.e;
        if (chatMatchViewModel != null) {
            this.q = new ChatMatchController((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.f, chatMatchViewModel);
        }
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
        com.bytedance.ies.sdk.widgets.a aVar = this.f;
        this.r = kotlin.jvm.internal.l.a(aVar != null ? (Boolean) ZeusTransformUtils.preCheckCast(aVar.ChatMatchLogger("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite") : null, true);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_chat_match, "layout", "ttlive_dialog_chat_match"), container, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Integer num;
        MutableLiveData<com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a> a2;
        MutableLiveData<Boolean> b2;
        ChatMatchLogger chatMatchLogger;
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a3 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        kotlin.jvm.internal.l.ChatMatchLogger(a3, "LinkPlayerState.inst()");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(a3.q(), Integer.class, "com.byted.broadcast.lite");
        if (num2 == null || num2.intValue() != 2) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().ChatMatchLogger(this.s);
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a4 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        kotlin.jvm.internal.l.ChatMatchLogger(a4, "LinkPlayerState.inst()");
        if (a4.c()) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a5 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
            kotlin.jvm.internal.l.ChatMatchLogger(a5, "LinkPlayerState.inst()");
            num = (Integer) ZeusTransformUtils.preCheckCast(a5.q(), Integer.class, "com.byted.broadcast.lite");
        } else {
            num = -1;
        }
        kotlin.jvm.internal.l.ChatMatchLogger(num, "if (LinkPlayerState.inst…State.inst().data else -1");
        ChatMatchLogger(num.intValue());
        ChatMatchViewModel chatMatchViewModel = this.e;
        if (chatMatchViewModel != null && (b2 = chatMatchViewModel.ChatMatchLogger()) != null) {
            this.l = kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(b2.getValue(), Boolean.class, "com.byted.broadcast.lite"), true);
            if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(b2.getValue(), Boolean.class, "com.byted.broadcast.lite"), false) && (chatMatchLogger = this.k) != null) {
                chatMatchLogger.a(com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c.ChatMatchLogger.a());
            }
            ChatMatchLogger(kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(b2.getValue(), Boolean.class, "com.byted.broadcast.lite"), true));
            bz.c cVar = this.i;
            if (cVar != null) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvBodyTitle, "id", "tvBodyTitle")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(textView, "tvBodyTitle");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(cVar.a, CharSequence.class, "com.byted.broadcast.lite"));
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvBodyDes, "id", "tvBodyDes")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(textView2, "tvBodyDes");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(cVar.ChatMatchLogger, CharSequence.class, "com.byted.broadcast.lite"));
            }
            if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(b2.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ivSuccess, "id", "ivSuccess")), ImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(imageView, "ivSuccess");
                imageView.setVisibility(8);
            } else {
                ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ivSuccess, "id", "ivSuccess")), ImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(imageView2, "ivSuccess");
                imageView2.setVisibility(0);
            }
            b2.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new h(), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        }
        ChatMatchViewModel chatMatchViewModel2 = this.e;
        if (chatMatchViewModel2 != null && (a2 = chatMatchViewModel2.a()) != null) {
            com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar = (com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a) ZeusTransformUtils.preCheckCast(a2.getValue(), com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a.class, "com.byted.broadcast.lite");
            if (aVar != null) {
                kotlin.jvm.internal.l.ChatMatchLogger(aVar, "matchData");
                a(aVar);
            }
            a2.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new i(), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        }
        com.facebook.drawee.ChatMatchLogger.a j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(this.p).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ivHead, "id", "ivHead")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.ChatMatchLogger(hSImageView, "ivHead");
        hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        Room room = this.d;
        if (room != null && this.g == null && this.i == null) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a6 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
            kotlin.jvm.internal.l.ChatMatchLogger(a6, "LinkPlayerState.inst()");
            Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(a6.q(), Integer.class, "com.byted.broadcast.lite");
            if (num3 == null || num3.intValue() != 2) {
                ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ivSuccess, "id", "ivSuccess")), ImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(imageView3, "ivSuccess");
                imageView3.setVisibility(8);
                int d2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.d() != 0 ? com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.d() : 5;
                LinkAudienceApi linkAudienceApi = (LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.ChatMatchLogger.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite");
                long id = room.getId();
                com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
                kotlin.jvm.internal.l.ChatMatchLogger(h2, "LinkInRoomDataHolder.inst()");
                Disposable subscribe = linkAudienceApi.getUserWaitingRankPosition(id, h2.e(), d2, 1).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(k.a, Consumer.class, "com.byted.broadcast.lite"));
                if (subscribe != null) {
                    this.j.add(subscribe);
                }
            }
        }
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvCancel, "id", "tvCancel")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new l(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn, "id", "btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new m(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.cancel_btn, "id", "cancel_btn")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new n(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.rematch_btn, "id", "rematch_btn")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new o(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.match_go_btn, "id", "match_go_btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new p(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        if (this.o) {
            this.o = false;
            a(VibratorUtils.a.a());
        }
    }

    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l implements View.OnClickListener {
        l() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            IVideoTalkGuestService a;
            IVideoTalkGuestService a2;
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a3 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
            kotlin.jvm.internal.l.ChatMatchLogger(a3, "LinkPlayerState.inst()");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(a3.q(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 0) {
                com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
                kotlin.jvm.internal.l.ChatMatchLogger(s, "ILinkInternalService.getInstance()");
                if (com.bytedance.android.live.liveinteract.api.l.ChatMatchLogger(s.k(), 32) && (a2 = IVideoTalkGuestService.ChatMatchLogger.a()) != null) {
                    a2.apply(-1, com.bytedance.android.live.liveinteract.plantform.c.a.g, "chat_match_dialog_idle");
                }
            } else {
                com.bytedance.android.live.liveinteract.plantform.base.g s2 = g.CC.s();
                kotlin.jvm.internal.l.ChatMatchLogger(s2, "ILinkInternalService.getInstance()");
                if (com.bytedance.android.live.liveinteract.api.l.ChatMatchLogger(s2.k(), 32) && (a = IVideoTalkGuestService.ChatMatchLogger.a()) != null) {
                    a.cancelApply();
                }
            }
            ChatMatchViewModel e = ChatMatchDialog.this.getE();
            if (e != null) {
                e.o();
            }
        }
    }

    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChatMatchViewModel e = ChatMatchDialog.this.getE();
            if (e != null) {
                if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(e.ChatMatchLogger().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                    e.p();
                    ChatMatchLogger k = ChatMatchDialog.this.getK();
                    if (k != null) {
                        k.ChatMatchLogger(ChatMatchLogger.a.a((Integer) ZeusTransformUtils.preCheckCast(e.f().getValue(), Integer.class, "com.byted.broadcast.lite"), (Boolean) ZeusTransformUtils.preCheckCast(e.e().getValue(), Boolean.class, "com.byted.broadcast.lite")).a(), "cancel", ChatMatchLogger.a.ChatMatchLogger());
                    }
                    ChatMatchLogger k2 = ChatMatchDialog.this.getK();
                    if (k2 != null) {
                        k2.a(com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c.ChatMatchLogger.a());
                    }
                    Dialog dialog = ChatMatchDialog.this.getDialog();
                    if (dialog != null) {
                        dialog.setCanceledOnTouchOutside(true);
                    }
                    com.bytedance.android.live.core.ChatMatchLogger.a.c("ChatMatchDialog", "user cancel match.");
                } else if (e.d().getValue() != null) {
                    com.bytedance.android.live.core.ChatMatchLogger.a.c("ChatMatchDialog", "user cancel jump.");
                    e.q();
                    Dialog dialog2 = ChatMatchDialog.this.getDialog();
                    if (dialog2 != null) {
                        dialog2.setCanceledOnTouchOutside(true);
                    }
                    ChatMatchLogger k3 = ChatMatchDialog.this.getK();
                    if (k3 != null) {
                        k3.a(ChatMatchLogger.a.a((Integer) ZeusTransformUtils.preCheckCast(e.f().getValue(), Integer.class, "com.byted.broadcast.lite"), (Boolean) ZeusTransformUtils.preCheckCast(e.e().getValue(), Boolean.class, "com.byted.broadcast.lite")).a(), "cancel_play", ChatMatchLogger.a.ChatMatchLogger());
                    }
                    ChatMatchLogger k4 = ChatMatchDialog.this.getK();
                    if (k4 != null) {
                        k4.a(com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c.ChatMatchLogger.a());
                    }
                } else {
                    com.bytedance.android.live.core.ChatMatchLogger.a.c("ChatMatchDialog", "user cancel start match.");
                    ChatMatchViewModel.a(e, ChatMatchDialog.this.getD(), false, 0, 6, null);
                    Dialog dialog3 = ChatMatchDialog.this.getDialog();
                    if (dialog3 != null) {
                        dialog3.setCanceledOnTouchOutside(!ChatMatchDialog.this.r);
                    }
                    ChatMatchLogger k5 = ChatMatchDialog.this.getK();
                    if (k5 != null) {
                        ChatMatchLogger.a(k5, false, 1, null);
                    }
                }
                e.o();
            }
        }
    }

    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class p implements View.OnClickListener {
        p() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.live.core.ChatMatchLogger.a.c("ChatMatchDialog", "user jump.");
            ChatMatchController chatMatchController = ChatMatchDialog.this.q;
            if (chatMatchController != null) {
                chatMatchController.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        this.n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i2);
    }

    public final void e() {
        Integer num;
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a2 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        kotlin.jvm.internal.l.ChatMatchLogger(a2, "LinkPlayerState.inst()");
        if (a2.c()) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a3 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
            kotlin.jvm.internal.l.ChatMatchLogger(a3, "LinkPlayerState.inst()");
            num = (Integer) ZeusTransformUtils.preCheckCast(a3.q(), Integer.class, "com.byted.broadcast.lite");
        } else {
            num = -1;
        }
        kotlin.jvm.internal.l.ChatMatchLogger(num, "if (LinkPlayerState.inst…State.inst().data else -1");
        ChatMatchLogger(num.intValue());
        ChatMatchViewModel chatMatchViewModel = this.e;
        if (chatMatchViewModel == null || kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(chatMatchViewModel.ChatMatchLogger().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            return;
        }
        if (chatMatchViewModel.d().getValue() != null) {
            View view = getView();
            if (view != null) {
                view.post((Runnable) ZeusTransformUtils.preCheckCast(new q(chatMatchViewModel, this), Runnable.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        ChatMatchViewModel.a(chatMatchViewModel, this.d, false, 0, 2, null);
    }

    public final void ChatMatchLogger(Text text) {
        this.g = text;
        if (text != null) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvMatchTitle, "id", "tvMatchTitle")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.ChatMatchLogger(textView, "tvMatchTitle");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.chatroom.textmessage.e.a(text, ""), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar) {
        MutableLiveData<Integer> f2;
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_view, "id", "avatar_view")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.ChatMatchLogger(hSImageView, "avatar_view");
        hSImageView.setVisibility(0);
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_gender_view, "id", "avatar_gender_view")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.ChatMatchLogger(hSImageView2, "avatar_gender_view");
        hSImageView2.setVisibility(0);
        if (aVar.c <= 0 || aVar.ChatMatchLogger == null) {
            return;
        }
        HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_view, "id", "avatar_view")), HSImageView.class, "com.byted.broadcast.lite");
        User user = aVar.ChatMatchLogger;
        kotlin.jvm.internal.l.ChatMatchLogger(user, "fastMatchData.matchedUser");
        z.a(hSImageView3, user.getAvatarThumb());
        HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_gender_view, "id", "avatar_gender_view")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.ChatMatchLogger(hSImageView4, "avatar_gender_view");
        hSImageView4.setVisibility(0);
        User user2 = aVar.ChatMatchLogger;
        kotlin.jvm.internal.l.ChatMatchLogger(user2, "fastMatchData.matchedUser");
        int gender = user2.getGender();
        if (gender == this.ChatMatchLogger) {
            ((HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_gender_view, "id", "avatar_gender_view")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, "drawable", "ttlive_gender_male_icon"));
        } else if (gender == this.c) {
            ((HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_gender_view, "id", "avatar_gender_view")), HSImageView.class, "com.byted.broadcast.lite")).setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, "drawable", "ttlive_gender_female_icon"));
        } else {
            HSImageView hSImageView5 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_gender_view, "id", "avatar_gender_view")), HSImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.ChatMatchLogger(hSImageView5, "avatar_gender_view");
            hSImageView5.setVisibility(4);
        }
        User user3 = aVar.ChatMatchLogger;
        kotlin.jvm.internal.l.ChatMatchLogger(user3, "fastMatchData.matchedUser");
        a(user3);
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_topic_list_view, "id", "avatar_topic_list_view")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.ChatMatchLogger(linearLayout, "avatar_topic_list_view");
        a(linearLayout, aVar.f);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        ChatMatchLogger chatMatchLogger = this.k;
        if (chatMatchLogger != null) {
            chatMatchLogger.a(com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c.c.a());
        }
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(aVar.c));
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        User user4 = aVar.ChatMatchLogger;
        map.put("anchor_id", user4 != null ? user4.getIdStr() : null);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from_merge", "live_detail");
        ChatMatchViewModel chatMatchViewModel = this.e;
        Integer num = (chatMatchViewModel == null || (f2 = chatMatchViewModel.f()) == null) ? null : (Integer) ZeusTransformUtils.preCheckCast(f2.getValue(), Integer.class, "com.byted.broadcast.lite");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_method", (num != null && num.intValue() == 1) ? "shake" : "match");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "click");
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        ar arVar = ar.a;
        Room room = this.d;
        map2.put("live_type", arVar.a(room != null ? room.getStreamType() : null));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class});
    }

    private final void a(com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar, Function0<ab> function0) {
        int d2;
        int d3;
        ValueAnimator ofFloat;
        List<String> list;
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        boolean f2 = f();
        if (f2) {
            d2 = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_fast_match_search_container_height, "dimen", "ttlive_fast_match_search_container_height"));
        } else {
            d2 = (an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_fast_match_search_container_margin, "dimen", "ttlive_fast_match_search_container_margin")) * 2) + an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_fast_match_title_container_height, "dimen", "ttlive_fast_match_title_container_height")) + an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_fast_match_search_container_height, "dimen", "ttlive_fast_match_search_container_height"));
        }
        if (aVar != null && (list = aVar.f) != null && (!((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            d3 = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_fast_match_result_v2_container_height, "dimen", "ttlive_fast_match_result_v2_container_height"));
        } else {
            d3 = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_fast_match_result_v2_container_height_no_topic, "dimen", "ttlive_fast_match_result_v2_container_height_no_topic"));
        }
        int i2 = d3;
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float[] fArr = {1.0f, 0.0f};
        if (aVar != null) {
            // fill-array-data instruction
            fArr[0] = 0.0f;
            fArr[1] = 1.0f;
            ofFloat = ValueAnimator.ofFloat(fArr);
        } else {
            ofFloat = ValueAnimator.ofFloat(fArr);
        }
        this.m = ofFloat;
        if (ofFloat != null) {
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new ChatMatchLogger(i2, d2, f2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        }
        ValueAnimator valueAnimator2 = this.m;
        if (valueAnimator2 != null) {
            valueAnimator2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(this, aVar, i2, f2, function02), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }
        ValueAnimator valueAnimator3 = this.m;
        if (valueAnimator3 != null) {
            valueAnimator3.setDuration(200L);
        }
        ValueAnimator valueAnimator4 = this.m;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$ChatMatchLogger */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ChatMatchLogger implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int ChatMatchLogger;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;

        ChatMatchLogger(int i, int i2, boolean z) {
            this.ChatMatchLogger = i;
            this.c = i2;
            this.d = z;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            LinearLayout linearLayout;
            kotlin.jvm.internal.l.ChatMatchLogger(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(ChatMatchDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.chat_match_container, "id", "chat_match_container")), ConstraintLayout.class, "com.byted.broadcast.lite");
            if (constraintLayout != null) {
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                int i = this.ChatMatchLogger;
                layoutParams.height = (int) (((i - r5) * floatValue) + this.c);
                constraintLayout.setLayoutParams(layoutParams);
            }
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(ChatMatchDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body, "id", "body")), ConstraintLayout.class, "com.byted.broadcast.lite");
            if (constraintLayout2 != null) {
                constraintLayout2.setAlpha(1 - floatValue);
            }
            if (!this.d && (linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(ChatMatchDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.topView, "id", "topView")), LinearLayout.class, "com.byted.broadcast.lite")) != null) {
                linearLayout.setAlpha(1 - floatValue);
            }
            ConstraintLayout constraintLayout3 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(ChatMatchDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body_with_rematch, "id", "body_with_rematch")), ConstraintLayout.class, "com.byted.broadcast.lite");
            if (constraintLayout3 != null) {
                constraintLayout3.setAlpha(floatValue);
            }
        }
    }

    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0003*\u0001\u0000\\ChatMatchLogger\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\\ChatMatchLogger\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\\ChatMatchLogger\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\\ChatMatchLogger\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\\ChatMatchLogger"}, d2 = {"com/bytedance/android/live/liveinteract/voicechat/match/ChatMatchDialog$adjustDialogHeightWithAnim$3", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationStart", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ ChatMatchDialog a;
        final /* synthetic */ com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a ChatMatchLogger;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;
        final /* synthetic */ Function0 e;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
        }

        c(ChatMatchDialog chatMatchDialog, com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar, int i, boolean z, Function0 function0) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            this.a = chatMatchDialog;
            this.ChatMatchLogger = aVar;
            this.c = i;
            this.d = z;
            this.e = function02;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            LinearLayout linearLayout;
            if (this.ChatMatchLogger != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(this.a._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body_with_rematch, "id", "body_with_rematch")), ConstraintLayout.class, "com.byted.broadcast.lite");
                if (constraintLayout != null) {
                    ay.c((View) ZeusTransformUtils.preCheckCast(constraintLayout, View.class, "com.byted.broadcast.lite"));
                }
                ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(this.a._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body_with_rematch, "id", "body_with_rematch")), ConstraintLayout.class, "com.byted.broadcast.lite");
                ViewGroup.LayoutParams layoutParams = constraintLayout2 != null ? constraintLayout2.getLayoutParams() : null;
                if (layoutParams != null) {
                    layoutParams.height = this.c;
                }
                ConstraintLayout constraintLayout3 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(this.a._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body_with_rematch, "id", "body_with_rematch")), ConstraintLayout.class, "com.byted.broadcast.lite");
                if (constraintLayout3 != null) {
                    constraintLayout3.setLayoutParams(layoutParams);
                }
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) ZeusTransformUtils.preCheckCast(this.a._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_view, "id", "avatar_view")), HSImageView.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
                return;
            }
            UIUtils.setViewVisibility((ConstraintLayout) ZeusTransformUtils.preCheckCast(this.a._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body, "id", "body")), ConstraintLayout.class, "com.byted.broadcast.lite"), 0);
            if (this.d || (linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(this.a._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.topView, "id", "topView")), LinearLayout.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            ay.c((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            if (this.ChatMatchLogger != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(this.a._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body, "id", "body")), ConstraintLayout.class, "com.byted.broadcast.lite");
                if (constraintLayout != null) {
                    ay.a((View) ZeusTransformUtils.preCheckCast(constraintLayout, View.class, "com.byted.broadcast.lite"));
                }
                LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(this.a._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.topView, "id", "topView")), LinearLayout.class, "com.byted.broadcast.lite");
                if (linearLayout != null) {
                    ay.a((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"));
                }
            } else {
                ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(this.a._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body_with_rematch, "id", "body_with_rematch")), ConstraintLayout.class, "com.byted.broadcast.lite");
                if (constraintLayout2 != null) {
                    ay.a((View) ZeusTransformUtils.preCheckCast(constraintLayout2, View.class, "com.byted.broadcast.lite"));
                }
            }
            this.e.invoke();
        }
    }

    private final void a(User user) {
        MutableLiveData<Integer> d2;
        MutableLiveData<com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a> a2;
        com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a aVar;
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_name_view, "id", "avatar_name_view")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.ChatMatchLogger(textView, "avatar_name_view");
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_interact_target_room, "string", "ttlive_interact_target_room");
        String nickName = user.getNickName();
        kotlin.jvm.internal.l.ChatMatchLogger(nickName, "matchedUser.nickName");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes, new Object[]{bn.a(nickName, 12, (String) null, 4, (Object) null)}), CharSequence.class, "com.byted.broadcast.lite"));
        ((CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.match_go_btn, "id", "match_go_btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite")).setCountDownViewWidth(an.a(36.0f));
        ChatMatchViewModel chatMatchViewModel = this.e;
        int i2 = (chatMatchViewModel == null || (a2 = chatMatchViewModel.a()) == null || (aVar = (com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a) ZeusTransformUtils.preCheckCast(a2.getValue(), com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a.class, "com.byted.broadcast.lite")) == null) ? 5 : aVar.g;
        ChatMatchViewModel chatMatchViewModel2 = this.e;
        if (chatMatchViewModel2 == null || (d2 = chatMatchViewModel2.d()) == null) {
            return;
        }
        d2.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new e(i2), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Integer num) {
        ChatMatchController chatMatchController;
        if (num == null || num.intValue() > 0 || (chatMatchController = this.q) == null) {
            return;
        }
        chatMatchController.a();
    }

    private final void a(LinearLayout linearLayout, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvBodyDes, "id", "tvBodyDes")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.ChatMatchLogger(textView, "tvBodyDes");
        ay.a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
        linearLayout.removeAllViews();
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            ay.a((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"));
            return;
        }
        ay.c((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.ChatMatchLogger(context, "ResUtil.getContext()");
            FastMatchTopicItemView fastMatchTopicItemView = new FastMatchTopicItemView(context, null, 0, 6, null);
            fastMatchTopicItemView.a(str);
            linearLayout.addView((View) ZeusTransformUtils.preCheckCast(fastMatchTopicItemView, View.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ChatMatchLogger(int i2) {
        if (getIsViewValid()) {
            if (this.i != null) {
                c(8);
                ((ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body, "id", "body")), ConstraintLayout.class, "com.byted.broadcast.lite")).setBackgroundResource(0);
                return;
            }
            if (this.h) {
                c(8);
                ((ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body, "id", "body")), ConstraintLayout.class, "com.byted.broadcast.lite")).setBackgroundResource(0);
                return;
            }
            if (i2 == 0) {
                c(0);
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvCancel, "id", "tvCancel")), TextView.class, "com.byted.broadcast.lite");
                if (textView != null) {
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_apply_link, "string", "ttlive_interact_apply_link")), CharSequence.class, "com.byted.broadcast.lite"));
                }
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvMatchTitle, "id", "tvMatchTitle")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(textView2, "tvMatchTitle");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_apply_canceled, "string", "ttlive_interact_apply_canceled")), CharSequence.class, "com.byted.broadcast.lite"));
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ivSuccess, "id", "ivSuccess")), ImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(imageView, "ivSuccess");
                imageView.setVisibility(8);
                return;
            }
            if (i2 == 1) {
                c(0);
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvCancel, "id", "tvCancel")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(textView3, "tvCancel");
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_cancel_apply, "string", "ttlive_anchor_link_cancel_apply")), CharSequence.class, "com.byted.broadcast.lite"));
                Text text = this.g;
                if (text != null) {
                    TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvMatchTitle, "id", "tvMatchTitle")), TextView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.ChatMatchLogger(textView4, "tvMatchTitle");
                    textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.chatroom.textmessage.e.a(text, ""), CharSequence.class, "com.byted.broadcast.lite"));
                }
                ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ivSuccess, "id", "ivSuccess")), ImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(imageView2, "ivSuccess");
                imageView2.setVisibility(0);
                return;
            }
            c(8);
            ((ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body, "id", "body")), ConstraintLayout.class, "com.byted.broadcast.lite")).setBackgroundResource(0);
        }
    }

    private final boolean f() {
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a2 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        kotlin.jvm.internal.l.ChatMatchLogger(a2, "LinkPlayerState.inst()");
        return (!this.h && a2.c() && this.i == null) ? false : true;
    }

    private final void c(int i2) {
        if (i2 == 8) {
            UIUtils.updateLayoutMargin((ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body, "id", "body")), ConstraintLayout.class, "com.byted.broadcast.lite"), -3, 0, -3, 0);
        } else {
            UIUtils.updateLayoutMargin((ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.body, "id", "body")), ConstraintLayout.class, "com.byted.broadcast.lite"), -3, an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_fast_match_search_container_margin, "dimen", "ttlive_fast_match_search_container_margin")), -3, an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_fast_match_search_container_margin, "dimen", "ttlive_fast_match_search_container_margin")));
        }
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.topView, "id", "topView")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.ChatMatchLogger(linearLayout, "topView");
        linearLayout.setVisibility(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ChatMatchLogger(boolean z) {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvBodyDes, "id", "tvBodyDes")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.ChatMatchLogger(textView, "tvBodyDes");
        ay.c((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.topicListBody, "id", "topicListBody")), LinearLayout.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.ChatMatchLogger(linearLayout, "topicListBody");
        ay.a((View) ZeusTransformUtils.preCheckCast(linearLayout, View.class, "com.byted.broadcast.lite"));
        if (z) {
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvBodyTitle, "id", "tvBodyTitle")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.ChatMatchLogger(textView2, "tvBodyTitle");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_chat_matching, "string", "ttlive_interact_chat_matching")), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvBodyDes, "id", "tvBodyDes")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.ChatMatchLogger(textView3, "tvBodyDes");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_chat_matching_des, "string", "ttlive_interact_chat_matching_des")), CharSequence.class, "com.byted.broadcast.lite"));
            CountDownWithDescTextView countDownWithDescTextView = (CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn, "id", "btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite");
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"));
            kotlin.jvm.internal.l.ChatMatchLogger(a2, "ResUtil.getString(R.string.ttlive_cancel)");
            countDownWithDescTextView.setDescText(a2);
            ((CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn, "id", "btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite")).setContainerBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_btn_unmatch_chat, "drawable", "ttlive_btn_unmatch_chat"));
            ((CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn, "id", "btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite")).setTextColor(an.ChatMatchLogger(ZeusTransformUtils.mapRes(R.color.ttlive_black, "color", "ttlive_black")));
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.setCanceledOnTouchOutside(!this.r);
                return;
            }
            return;
        }
        if (this.i != null) {
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvBodyTitle, "id", "tvBodyTitle")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.ChatMatchLogger(textView4, "tvBodyTitle");
            bz.c cVar = this.i;
            textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(cVar != null ? cVar.a : null, CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvBodyDes, "id", "tvBodyDes")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.ChatMatchLogger(textView5, "tvBodyDes");
            bz.c cVar2 = this.i;
            textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(cVar2 != null ? cVar2.ChatMatchLogger : null, CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a3 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
            kotlin.jvm.internal.l.ChatMatchLogger(a3, "LinkPlayerState.inst()");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(a3.q(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 2) {
                TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvBodyTitle, "id", "tvBodyTitle")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(textView6, "tvBodyTitle");
                textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_guide_online, "string", "ttlive_interact_match_guide_online")), CharSequence.class, "com.byted.broadcast.lite"));
                TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvBodyDes, "id", "tvBodyDes")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(textView7, "tvBodyDes");
                textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_guide_des_online, "string", "ttlive_interact_match_guide_des_online")), CharSequence.class, "com.byted.broadcast.lite"));
            } else {
                TextView textView8 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvBodyTitle, "id", "tvBodyTitle")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(textView8, "tvBodyTitle");
                textView8.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_guide, "string", "ttlive_interact_match_guide")), CharSequence.class, "com.byted.broadcast.lite"));
                TextView textView9 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tvBodyDes, "id", "tvBodyDes")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.ChatMatchLogger(textView9, "tvBodyDes");
                textView9.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_guide_des, "string", "ttlive_interact_match_guide_des")), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        CountDownWithDescTextView countDownWithDescTextView2 = (CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn, "id", "btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite");
        String a4 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_match_oneclick, "string", "ttlive_interact_match_oneclick"));
        kotlin.jvm.internal.l.ChatMatchLogger(a4, "ResUtil.getString(R.stri…_interact_match_oneclick)");
        countDownWithDescTextView2.setDescText(a4);
        ((CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn, "id", "btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite")).setContainerBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_btn_match_chat, "drawable", "ttlive_btn_match_chat"));
        ((CountDownWithDescTextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn, "id", "btn")), CountDownWithDescTextView.class, "com.byted.broadcast.lite")).setTextColor(an.ChatMatchLogger(ZeusTransformUtils.mapRes(R.color.ttlive_white, "color", "ttlive_white")));
    }

    /* compiled from: ChatMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\\ChatMatchLogger\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onCancel"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g implements DialogInterface.OnCancelListener {
        g() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            ChatMatchDialog.this.g();
        }
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setOnCancelListener((DialogInterface.OnCancelListener) ZeusTransformUtils.preCheckCast(new g(), DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite"));
        onCreateDialog.setCanceledOnTouchOutside(true);
        return onCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        kotlin.jvm.internal.l.ChatMatchLogger(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            window.setGravity(80);
        }
        setBottomSheetSlideProcessor((g.c) ZeusTransformUtils.preCheckCast(f.a, g.c.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        InputMethodManager inputMethodManager;
        Dialog dialog = getDialog();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (dialog == null || context == null) {
            return;
        }
        Dialog dialog2 = getDialog();
        kotlin.jvm.internal.l.ChatMatchLogger(dialog2, "getDialog()");
        View currentFocus = dialog2.getCurrentFocus();
        if (currentFocus == null || (inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(context.getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite")) == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    public void onDestroy() {
        super.onDestroy();
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
        CompositeDisposable compositeDisposable = this.j;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(this.s);
        this.n.ChatMatchLogger();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite"));
        ChatMatchWidget.ChatMatchLogger.a("");
    }
}
