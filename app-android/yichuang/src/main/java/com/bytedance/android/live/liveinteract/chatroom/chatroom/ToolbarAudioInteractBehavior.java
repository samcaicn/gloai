package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.SingleConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;

/* compiled from: ToolbarAudioInteractBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001[B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010:\u001a\b\u0012\u0004\u0012\u0002H<0;\"\u0004\b\u0000\u0010<J\u0006\u0010=\u001a\u00020>J\b\u0010?\u001a\u00020>H\u0002J\u000e\u0010@\u001a\u00020>2\u0006\u0010A\u001a\u00020\u0017J\u0012\u0010B\u001a\u00020>2\b\u0010C\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010D\u001a\u00020>2\u0006\u0010E\u001a\u000203H\u0016J\u0010\u0010F\u001a\u00020>2\u0006\u0010G\u001a\u00020HH\u0016J\u0018\u0010I\u001a\u00020>2\u0006\u0010J\u001a\u0002032\u0006\u0010K\u001a\u00020\u000fH\u0016J\u0018\u0010L\u001a\u00020>2\u0006\u0010J\u001a\u0002032\u0006\u0010K\u001a\u00020\u000fH\u0016J\u0010\u0010M\u001a\u00020>2\u0006\u0010N\u001a\u00020\bH\u0002J\u0010\u0010O\u001a\u00020>2\b\u0010P\u001a\u0004\u0018\u00010 J\u000e\u0010Q\u001a\u00020>2\u0006\u0010R\u001a\u00020\bJ\u0010\u0010S\u001a\u00020>2\u0006\u0010T\u001a\u00020\bH\u0002J\u0010\u0010U\u001a\u00020>2\u0006\u0010V\u001a\u00020WH\u0002J\u0015\u0010X\u001a\u00020>2\b\u0010Y\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010ZR\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u000e\u00108\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarAudioInteractBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "Lcom/bytedance/android/livesdkapi/base/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "mLifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Landroid/arch/lifecycle/LifecycleOwner;)V", "TIP_X_OFFSET_DP", "", "TIP_Y_OFFSET_DP", "foldedBehavior", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarInteractMoreBehavior;", "mContext", "Landroid/content/Context;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mIsAnchor", "", "getMIsAnchor", "()Z", "setMIsAnchor", "(Z)V", "mLastCount", "getMLifecycleOwner", "()Landroid/arch/lifecycle/LifecycleOwner;", "mListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarAudioInteractBehavior$OnToolbarAudienceClickListener;", "getMListener", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarAudioInteractBehavior$OnToolbarAudienceClickListener;", "setMListener", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarAudioInteractBehavior$OnToolbarAudienceClickListener;)V", "mLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "getMLottieView", "()Lcom/airbnb/lottie/LottieAnimationView;", "setMLottieView", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "mNumberDot", "Landroid/widget/TextView;", "mPlayerStateObserver", "getMPlayerStateObserver", "()Lcom/bytedance/android/livesdkapi/base/Observer;", "mPopup", "Lcom/bytedance/android/livesdk/popup/LivePopup;", "mView", "Landroid/view/View;", "getMView", "()Landroid/view/View;", "setMView", "(Landroid/view/View;)V", "moveToFolded", "visible", "autoDispose", "Lcom/bytedance/android/live/core/rxutils/autodispose/AutoDisposeConverter;", "T", "dismissPopup", "", "logGuestConnected", "onAudioStatusChange", "enable", "onChanged", "t", "onClick", "v", "onCommand", "command", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/AbsToolbarCommand;", "onLoad", "view", "dataCenter", "onUnload", "setDrawable", "drawable", "setOnClickListener", "l", "setVisibility", "visibility", "showApplyTips", "count", "showPopup", "text", "", "updateImageWithMode", "mode", "(Ljava/lang/Integer;)V", "OnToolbarAudienceClickListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ToolbarAudioInteractBehavior implements n.b, Observer<com.bytedance.ies.sdk.widgets.d> {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f4673a;

    /* renamed from: b, reason: collision with root package name */
    private TextView f4674b;

    /* renamed from: c, reason: collision with root package name */
    private View f4675c;
    private LottieAnimationView d;
    private boolean e;
    private a f;
    private final Observer<Integer> g;
    private ToolbarInteractMoreBehavior h;
    private boolean i;
    private boolean j;
    private Context k;
    private com.bytedance.android.livesdk.popup.c l;
    private int m;
    private Disposable n;
    private final int o;
    private final int p;
    private final LifecycleOwner q;

    /* compiled from: ToolbarAudioInteractBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarAudioInteractBehavior$OnToolbarAudienceClickListener;", "", "onClickToolbarAudience", "", NotificationCompat.CATEGORY_STATUS, "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(int i);
    }

    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.d dVar) {
        n.b.-CC.$default$a(this, dVar);
    }

    public /* synthetic */ void b(boolean z) {
        n.b.-CC.$default$b(this, z);
    }

    /* compiled from: ToolbarAudioInteractBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "integer", "", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements Observer<Integer> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            ToolbarAudioInteractBehavior.this.a(num);
        }
    }

    /* compiled from: ToolbarAudioInteractBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lkotlin/ParameterName;", "name", "t", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final /* synthetic */ class c extends j implements Function1<com.bytedance.ies.sdk.widgets.d, ab> {
        c(ToolbarAudioInteractBehavior toolbarAudioInteractBehavior) {
            super(1, toolbarAudioInteractBehavior);
        }

        public final String getName() {
            return "onChanged";
        }

        public final kotlin.c.d getOwner() {
            return x.b(ToolbarAudioInteractBehavior.class);
        }

        public final String getSignature() {
            return "onChanged(Lcom/bytedance/ies/sdk/widgets/KVData;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
            ((ToolbarAudioInteractBehavior) ZeusTransformUtils.preCheckCast(this.receiver, ToolbarAudioInteractBehavior.class, "com.byted.broadcast.lite")).a(dVar);
        }
    }

    /* compiled from: ToolbarAudioInteractBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lkotlin/ParameterName;", "name", "t", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final /* synthetic */ class d extends j implements Function1<com.bytedance.ies.sdk.widgets.d, ab> {
        d(ToolbarAudioInteractBehavior toolbarAudioInteractBehavior) {
            super(1, toolbarAudioInteractBehavior);
        }

        public final String getName() {
            return "onChanged";
        }

        public final kotlin.c.d getOwner() {
            return x.b(ToolbarAudioInteractBehavior.class);
        }

        public final String getSignature() {
            return "onChanged(Lcom/bytedance/ies/sdk/widgets/KVData;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
            ((ToolbarAudioInteractBehavior) ZeusTransformUtils.preCheckCast(this.receiver, ToolbarAudioInteractBehavior.class, "com.byted.broadcast.lite")).a(dVar);
        }
    }

    public ToolbarAudioInteractBehavior(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        l.d(lifecycleOwner2, "mLifecycleOwner");
        this.q = lifecycleOwner2;
        this.g = (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite");
        this.o = 1;
        this.p = -4;
    }

    public static final /* synthetic */ void a(ToolbarAudioInteractBehavior toolbarAudioInteractBehavior, Disposable disposable) {
        toolbarAudioInteractBehavior.n = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        this.f4675c = view;
        this.k = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        View view2 = this.f4675c;
        if (view2 != null) {
            view2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view3 = this.f4675c;
        this.f4674b = view3 != null ? (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.number_dot, "id", "number_dot")), TextView.class, "com.byted.broadcast.lite") : null;
        View view4 = this.f4675c;
        this.d = view4 != null ? (LottieAnimationView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.image, "id", "image")), LottieAnimationView.class, "com.byted.broadcast.lite") : null;
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a2 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a2, "LinkPlayerState.inst()");
        a((Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite"));
        this.e = com.bytedance.android.live.core.utils.l.a(aVar).getIsAnchor();
        this.f4673a = aVar;
        if (aVar != null) {
            aVar.b("data_audio_talk_dot_with_number_show", (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new f((Function1) ZeusTransformUtils.preCheckCast(new c((ToolbarAudioInteractBehavior) ZeusTransformUtils.preCheckCast(this, ToolbarAudioInteractBehavior.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b(this.g);
    }

    public final void a(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() == 0) {
            b(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest, "drawable", "ttlive_ic_audience_guest"));
            return;
        }
        if (1 == num.intValue()) {
            SettingKey settingKey = LiveSettingKeys.ASSET_ANIM_ID_MAP;
            l.b(settingKey, "LiveSettingKeys.ASSET_ANIM_ID_MAP");
            com.bytedance.android.live.liveinteract.plantform.g.h.a(((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(settingKey.getValue(), com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).e, this.d, this.q);
        } else {
            if (2 == num.intValue()) {
                SettingKey settingKey2 = LiveSettingKeys.ASSET_ANIM_ID_MAP;
                l.b(settingKey2, "LiveSettingKeys.ASSET_ANIM_ID_MAP");
                com.bytedance.android.live.liveinteract.plantform.g.h.a(((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).b, this.d, this.q);
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_intersct_guest_connect_hint, "string", "ttlive_live_intersct_guest_connect_hint"));
                c();
                return;
            }
            b(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"));
        }
    }

    public final void a(boolean z) {
        if (z) {
            SettingKey settingKey = LiveSettingKeys.ASSET_ANIM_ID_MAP;
            l.b(settingKey, "LiveSettingKeys.ASSET_ANIM_ID_MAP");
            com.bytedance.android.live.liveinteract.plantform.g.h.a(((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(settingKey.getValue(), com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).b, this.d, this.q);
            return;
        }
        b(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_silence, "drawable", "ttlive_ic_audience_interact_silence"));
    }

    private final void c() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("live_type", "voice_live");
        map.put("room_type", "radio");
        com.bytedance.android.livesdk.log.h.a().a("audience_connection_success", map, new Object[]{new s().a("live_detail").b(ILivePushWrapper.ClickTypeWrapper.LIVE), Room.class});
    }

    public void onClick(View v) {
        l.d(v, "v");
        a aVar = this.f;
        if (aVar != null) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a2 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
            l.b(a2, "LinkPlayerState.inst()");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(a2.q(), Integer.class, "com.byted.broadcast.lite");
            l.b(num, "LinkPlayerState.inst().data");
            aVar.a(num.intValue());
        }
    }

    private final void b(int i) {
        LottieAnimationView lottieAnimationView = this.d;
        if (lottieAnimationView != null) {
            lottieAnimationView.clearAnimation();
        }
        LottieAnimationView lottieAnimationView2 = this.d;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setImageResource(i);
        }
    }

    public final void a(a aVar) {
        this.f = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        com.bytedance.ies.sdk.widgets.a aVar2 = this.f4673a;
        if (aVar2 != null) {
            aVar2.a((androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new f((Function1) ZeusTransformUtils.preCheckCast(new d((ToolbarAudioInteractBehavior) ZeusTransformUtils.preCheckCast(this, ToolbarAudioInteractBehavior.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(this.g);
    }

    public final void a(int i) {
        this.j = i == 0;
        if (!this.i) {
            if (this.h != null) {
                ak b2 = al.b();
                ToolbarButton toolbarButton = ToolbarButton.INTERACTION_MORE;
                ToolbarInteractMoreBehavior toolbarInteractMoreBehavior = this.h;
                if (toolbarInteractMoreBehavior == null) {
                    l.a();
                }
                b2.b(toolbarButton, (n.b) ZeusTransformUtils.preCheckCast(toolbarInteractMoreBehavior, n.b.class, "com.byted.broadcast.lite"));
                this.h = (ToolbarInteractMoreBehavior) ZeusTransformUtils.preCheckCast((Object) null, ToolbarInteractMoreBehavior.class, "com.byted.broadcast.lite");
            }
            View view = this.f4675c;
            if (view != null && view != null) {
                view.setVisibility(i);
            }
        } else {
            View view2 = this.f4675c;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (this.j) {
                if (this.h == null) {
                    this.h = new ToolbarInteractMoreBehavior((n.b) ZeusTransformUtils.preCheckCast(this, n.b.class, "com.byted.broadcast.lite"));
                    ak b3 = al.b();
                    ToolbarButton toolbarButton2 = ToolbarButton.INTERACTION_MORE;
                    ToolbarInteractMoreBehavior toolbarInteractMoreBehavior2 = this.h;
                    if (toolbarInteractMoreBehavior2 == null) {
                        l.a();
                    }
                    b3.a(toolbarButton2, (n.b) ZeusTransformUtils.preCheckCast(toolbarInteractMoreBehavior2, n.b.class, "com.byted.broadcast.lite"));
                }
            } else if (this.h != null) {
                ak b4 = al.b();
                ToolbarButton toolbarButton3 = ToolbarButton.INTERACTION_MORE;
                ToolbarInteractMoreBehavior toolbarInteractMoreBehavior3 = this.h;
                if (toolbarInteractMoreBehavior3 == null) {
                    l.a();
                }
                b4.b(toolbarButton3, (n.b) ZeusTransformUtils.preCheckCast(toolbarInteractMoreBehavior3, n.b.class, "com.byted.broadcast.lite"));
                this.h = (ToolbarInteractMoreBehavior) ZeusTransformUtils.preCheckCast((Object) null, ToolbarInteractMoreBehavior.class, "com.byted.broadcast.lite");
            }
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.f4673a;
        if (aVar != null) {
            aVar.a("data_has_interact_more", Boolean.valueOf(this.j && this.i));
        }
    }

    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        l.d(aVar, "command");
        if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.d.a.l.class)) {
            a(((com.bytedance.android.livesdk.chatroom.viewmodule.d.a.l) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.d.a.l.class, "com.byted.broadcast.lite")).a());
        } else if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.d.a.h.class)) {
            this.i = ((com.bytedance.android.livesdk.chatroom.viewmodule.d.a.h) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.d.a.h.class, "com.byted.broadcast.lite")).a();
            a(this.j ? 0 : 8);
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        String str;
        if (!l.a(dVar != null ? dVar.a() : null, "data_audio_talk_dot_with_number_show") || (str = (String) ZeusTransformUtils.preCheckCast(dVar.b(), String.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            TextView textView = this.f4674b;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = this.f4674b;
            if (textView2 != null) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView textView3 = this.f4674b;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
        l.b(str, "it");
        Integer c2 = kotlin.e.n.c(str);
        c(c2 != null ? c2.intValue() : 0);
    }

    private final void c(int i) {
        if ((this.e || ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) && this.f4675c != null) {
            if (i <= 0 || i - this.m <= 0) {
                this.m = i;
                return;
            }
            Disposable disposable = this.n;
            if (disposable != null) {
                disposable.dispose();
            }
            this.m = i;
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_waiting_hint, "string", "ttlive_live_interact_waiting_hint"), Integer.valueOf(i));
            View view = this.f4675c;
            if (view != null) {
                view.post((Runnable) ZeusTransformUtils.preCheckCast(new e(a2), Runnable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarAudioInteractBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4712b;

        e(String str) {
            this.f4712b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ToolbarAudioInteractBehavior toolbarAudioInteractBehavior = ToolbarAudioInteractBehavior.this;
            String str = this.f4712b;
            l.b(str, "tvTips");
            toolbarAudioInteractBehavior.a(str);
            ToolbarAudioInteractBehavior.a(ToolbarAudioInteractBehavior.this, ((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as((SingleConverter) ZeusTransformUtils.preCheckCast(ToolbarAudioInteractBehavior.this.b(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.e.e.1
                public /* synthetic */ void accept(Object obj) {
                    a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void a(Long l) {
                    ToolbarAudioInteractBehavior.this.a();
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        a();
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.k), ZeusTransformUtils.mapRes(R.layout.ttlive_view_popup_pk_tip, "layout", "ttlive_view_popup_pk_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_interact_tip, "id", "tv_interact_tip")), TextView.class, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_interact_tip_arrow, "id", "iv_interact_tip_arrow"));
        l.b(textView, "tvTips");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.popup.c cVar = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b(this.k).b(inflate), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c(), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
        this.l = cVar;
        View view = this.f4675c;
        if (view != null) {
            if (cVar != null) {
                cVar.a(view, 1, 0, an.a(this.o), an.a(this.p));
            }
            if (this.e) {
                UIUtils.updateLayoutMargin(findViewById, (int) (view.getX() + (view.getWidth() / 2)), -3, -3, -3);
                return;
            }
            l.b(findViewById, "arrow");
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            if (layoutParams == null || !ZeusTransformUtils.instanceOf(layoutParams, LinearLayout.LayoutParams.class)) {
                return;
            }
            ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite")).gravity = 17;
            findViewById.setLayoutParams(layoutParams);
        }
    }

    public final void a() {
        com.bytedance.android.livesdk.popup.c cVar = this.l;
        if (cVar == null || !cVar.i()) {
            return;
        }
        cVar.j();
    }

    public final <T> com.bytedance.android.live.core.rxutils.autodispose.f<T> b() {
        com.bytedance.android.live.core.rxutils.autodispose.f<T> a2 = com.bytedance.android.live.core.rxutils.autodispose.d.a(this.q);
        l.b(a2, "AutoDispose.bind(mLifecycleOwner)");
        return a2;
    }
}
