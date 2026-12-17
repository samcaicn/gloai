package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interact.audience.log.InteractAudienceGuestLog;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.model.interact.q;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.WebpOptimizeConfig;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.SingleConverter;
import io.reactivex.SingleTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;

/* compiled from: ToolbarVideoInteractBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001{B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010W\u001a\b\u0012\u0004\u0012\u0002HY0X\"\u0004\b\u0000\u0010YJ\u0010\u0010Z\u001a\u00020[2\u0006\u0010\\u001a\u00020:H\u0002J\u0010\u0010]\u001a\u00020[2\u0006\u0010^\u001a\u00020:H\u0002J\u0006\u0010_\u001a\u00020[J\u0006\u0010`\u001a\u00020\u000fJ\b\u0010a\u001a\u00020[H\u0002J\u0012\u0010b\u001a\u00020[2\b\u0010c\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010d\u001a\u00020[2\u0006\u0010e\u001a\u00020&H\u0016J\u0010\u0010f\u001a\u00020[2\u0006\u0010g\u001a\u00020hH\u0016J\u0018\u0010i\u001a\u00020[2\u0006\u0010j\u001a\u00020&2\u0006\u0010k\u001a\u00020\u001eH\u0016J\u0018\u0010l\u001a\u00020[2\u0006\u0010j\u001a\u00020&2\u0006\u0010k\u001a\u00020\u001eH\u0016J\u000e\u0010m\u001a\u00020[2\u0006\u0010n\u001a\u00020oJ\u001e\u0010p\u001a\u00020[2\u0006\u0010q\u001a\u00020\n2\u0006\u0010r\u001a\u00020\n2\u0006\u0010n\u001a\u00020oJ\u0016\u0010s\u001a\u00020[2\u0006\u0010t\u001a\u00020\n2\u0006\u0010u\u001a\u00020hJ\u0006\u0010v\u001a\u00020[J\u0010\u0010w\u001a\u00020[2\u0006\u0010x\u001a\u00020:H\u0002J\b\u0010y\u001a\u00020[H\u0002J\b\u0010z\u001a\u00020[H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001a\u0010.\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00101\u001a\u0004\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00109\u001a\u00020:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010C\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010(\"\u0004\bE\u0010*R\u001c\u0010F\u001a\u0004\u0018\u00010GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010L\u001a\u0004\u0018\u00010MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u000e\u0010R\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006|"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarVideoInteractBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "mOnInteractClickListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarVideoInteractBehavior$OnInteractClickListener;", "mLifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarVideoInteractBehavior$OnInteractClickListener;Landroid/arch/lifecycle/LifecycleOwner;)V", "TIP_X_OFFSET_DP", "", "TIP_Y_OFFSET_DP", "foldedBehavior", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarInteractMoreBehavior;", "landscapeControlVisible", "", "lastVisible", "linkStateObserver", "Lcom/bytedance/android/livesdkapi/base/Observer;", "mCanLinkCrossRoom", "getMCanLinkCrossRoom", "()Z", "setMCanLinkCrossRoom", "(Z)V", "mCanLinkInRoom", "getMCanLinkInRoom", "setMCanLinkInRoom", "mContext", "Landroid/content/Context;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mDisposable", "Lio/reactivex/disposables/Disposable;", "mDot", "Landroid/view/View;", "getMDot", "()Landroid/view/View;", "setMDot", "(Landroid/view/View;)V", "mIsAnchor", "getMIsAnchor", "setMIsAnchor", "mIsPortrait", "getMIsPortrait", "setMIsPortrait", "mLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "getMLottieView", "()Lcom/airbnb/lottie/LottieAnimationView;", "setMLottieView", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "mNumberDot", "Landroid/widget/TextView;", "mNumberDotText", "", "getMNumberDotText", "()Ljava/lang/String;", "setMNumberDotText", "(Ljava/lang/String;)V", "getMOnInteractClickListener", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarVideoInteractBehavior$OnInteractClickListener;", "mPopup", "Lcom/bytedance/android/livesdk/popup/LivePopup;", "mView", "getMView", "setMView", "mWebpView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getMWebpView", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "setMWebpView", "(Lcom/bytedance/android/live/core/widget/HSImageView;)V", "mWebpViewBg", "Landroid/widget/ImageView;", "getMWebpViewBg", "()Landroid/widget/ImageView;", "setMWebpViewBg", "(Landroid/widget/ImageView;)V", "moveToFolded", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "showChatGuide", "visible", "autoDispose", "Lcom/bytedance/android/live/core/rxutils/autodispose/AutoDisposeConverter;", "T", "changeAnchorIcon", "", "numberDotStr", "changeNumberDot", "dotStr", "dismissPopup", "getVisible", "logIconShowWhenMoveFromToolbarMoreDialog", "onChanged", "t", "onClick", "v", "onCommand", "command", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/AbsToolbarCommand;", "onLoad", "view", "dataCenter", "onUnload", "setAlpha", "alpha", "", "setDrawable", "drawable", "broadcastDrawable", "setVisibility", "visibility", "invokeCommand", "showCallLinkGuide", "showPopup", "text", "switch2OnlineStatus", "switch2WaitingStatus", "OnInteractClickListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ToolbarVideoInteractBehavior implements Observer<com.bytedance.ies.sdk.widgets.d>, n.b {
    private LifecycleOwner A;

    /* renamed from: a, reason: collision with root package name */
    private TextView f4786a;

    /* renamed from: b, reason: collision with root package name */
    private View f4787b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4788c;
    private boolean d;
    private boolean e;
    private com.bytedance.ies.sdk.widgets.a f;
    private boolean g;
    private boolean h;
    private Context i;
    private com.bytedance.android.livesdk.popup.c j;
    private Disposable k;
    private LottieAnimationView l;
    private HSImageView m;
    private ImageView n;
    private View o;
    private String p;
    private ToolbarInteractMoreBehavior q;
    private boolean r;
    private boolean s;
    private boolean t;
    private Room u;
    private com.bytedance.android.livesdkapi.base.Observer<Integer> v;
    private final int w;
    private final int x;
    private int y;
    private final a z;

    /* compiled from: ToolbarVideoInteractBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/ToolbarVideoInteractBehavior$OnInteractClickListener;", "", "getCurrentMode", "", "handleInteractClick", "", "fromScenePanel", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(boolean z);

        int k();
    }

    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.d dVar) {
        n.b.-CC.$default$a(this, dVar);
    }

    public /* synthetic */ void b(boolean z) {
        n.b.-CC.$default$b(this, z);
    }

    /* compiled from: ToolbarVideoInteractBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements com.bytedance.android.livesdkapi.base.Observer<Integer> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            if (ToolbarVideoInteractBehavior.this.getE()) {
                if (num != null && num.intValue() == 0) {
                    ToolbarVideoInteractBehavior.this.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), 1.0f);
                    return;
                }
                return;
            }
            if (num != null && num.intValue() == 1) {
                ToolbarVideoInteractBehavior.this.h();
                return;
            }
            if (num != null && num.intValue() == 2) {
                ToolbarVideoInteractBehavior.this.g();
                return;
            }
            com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
            if (s != null) {
                if (s.p()) {
                    ToolbarVideoInteractBehavior.this.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interact_opened, "drawable", "ttlive_ic_interact_opened"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interact_opened, "drawable", "ttlive_ic_interact_opened"), 1.0f);
                } else {
                    ToolbarVideoInteractBehavior.this.a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest, "drawable", "ttlive_ic_audience_guest"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_guest, "drawable", "ttlive_ic_audience_guest"), 1.0f);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarVideoInteractBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "t", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/interact/ShowGuidelineResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<q>> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f4790a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<q> dVar) {
            if (dVar != null) {
                com.bytedance.android.live.core.b.a.b("ApplyPop", "count : " + ((q) ZeusTransformUtils.preCheckCast(dVar.data, q.class, "com.byted.broadcast.lite")).a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarVideoInteractBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.i$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f4791a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.b.a.b("ttlive_link", th);
        }
    }

    public ToolbarVideoInteractBehavior(a aVar, LifecycleOwner lifecycleOwner) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        l.d(aVar2, "mOnInteractClickListener");
        l.d(lifecycleOwner2, "mLifecycleOwner");
        this.z = aVar2;
        this.A = lifecycleOwner2;
        this.g = true;
        this.p = "";
        this.s = true;
        this.v = (com.bytedance.android.livesdkapi.base.Observer) ZeusTransformUtils.preCheckCast(new b(), com.bytedance.android.livesdkapi.base.Observer.class, "com.byted.broadcast.lite");
        this.w = 1;
        this.x = -4;
        this.y = -1;
    }

    public static final /* synthetic */ void a(ToolbarVideoInteractBehavior toolbarVideoInteractBehavior, Disposable disposable) {
        toolbarVideoInteractBehavior.k = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: from getter */
    public final boolean getE() {
        return this.e;
    }

    public final void b() {
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a2 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
        l.b(a2, "LinkPlayerState.inst()");
        if (a2.d()) {
            SettingKey settingKey = LiveSettingKeys.LIVE_ROOM_CALL_LINK_GUIDE_URL;
            l.b(settingKey, "LiveSettingKeys.LIVE_ROOM_CALL_LINK_GUIDE_URL");
            String str = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
            if (StringUtils.isEmpty(str)) {
                return;
            }
            LottieAnimationView lottieAnimationView = this.l;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            HSImageView hSImageView = this.m;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            com.facebook.drawee.b.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(str).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
            HSImageView hSImageView2 = this.m;
            if (hSImageView2 != null) {
                hSImageView2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
            }
            ImageView imageView = this.n;
            if (imageView != null) {
                imageView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_toolbar_audience_interact, "drawable", "ttlive_bg_toolbar_audience_interact"));
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("function_type", "audience");
            map.put("live_type", "video_live");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_audience_call_up_show", map, new Object[]{s.class});
        }
    }

    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        this.f4787b = view;
        this.i = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.e = com.bytedance.android.live.core.utils.l.a(aVar).getIsAnchor();
        this.f = aVar;
        this.g = com.bytedance.android.live.core.utils.l.a(aVar).getIsPortrait();
        this.l = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv, "id", "iv")), LottieAnimationView.class, "com.byted.broadcast.lite");
        this.m = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.webp_iv, "id", "webp_iv")), HSImageView.class, "com.byted.broadcast.lite");
        this.n = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.webp_bg_iv, "id", "webp_bg_iv")), ImageView.class, "com.byted.broadcast.lite");
        this.o = view.findViewById(ZeusTransformUtils.mapRes(R.id.red_dot, "id", "red_dot"));
        this.f4786a = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.number_dot, "id", "number_dot")), TextView.class, "com.byted.broadcast.lite");
        this.d = true;
        this.f4788c = true;
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_enter_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.u = room;
        if (room == null) {
            this.u = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        }
        a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), 1.0f);
        aVar.a("data_interact_tips_show", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        aVar.a("cmd_send_show_apply_popup_success", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        aVar.a("data_video_talk_dot_with_number_show", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        aVar.a("data_interact_number_dot_show", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        aVar.a("data_online_changed_list", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        Room room2 = this.u;
        if (room2 != null && !room2.isLiveTypeAudio()) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.gk;
            l.b(cVar, "LivePluginProperties.LIVE_START_SOURCE");
            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(cVar.getValue(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("1", CharSequence.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.gk;
                l.b(cVar2, "LivePluginProperties.LIVE_START_SOURCE");
                cVar2.setValue("");
                this.h = true;
                view.post((Runnable) ZeusTransformUtils.preCheckCast(new e(), Runnable.class, "com.byted.broadcast.lite"));
            }
            if (!this.h) {
                SettingKey settingKey = LiveSettingKeys.LIVE_INTERACT_AUDIENCE_ENABLE;
                l.b(settingKey, "LiveSettingKeys.LIVE_INTERACT_AUDIENCE_ENABLE");
                Object value = settingKey.getValue();
                l.b(value, "LiveSettingKeys.LIVE_INT…ACT_AUDIENCE_ENABLE.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.e) {
                    com.bytedance.android.livesdk.ao.c cVar3 = com.bytedance.android.livesdk.ao.b.dE;
                    l.b(cVar3, "LivePluginProperties.INTERACT_AUDIENCE_TIPS_SHOW");
                    if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        com.bytedance.android.livesdk.ao.c cVar4 = com.bytedance.android.livesdk.ao.b.dE;
                        l.b(cVar4, "LivePluginProperties.INTERACT_AUDIENCE_TIPS_SHOW");
                        cVar4.setValue(true);
                        view.post((Runnable) ZeusTransformUtils.preCheckCast(new f(), Runnable.class, "com.byted.broadcast.lite"));
                    }
                }
            }
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b(this.v);
        w.d dVar = new w.d();
        dVar.a = (LiveMode) ZeusTransformUtils.preCheckCast(aVar.e("data_live_mode"), LiveMode.class, "com.byted.broadcast.lite");
        if (this.e && (((LiveMode) ZeusTransformUtils.preCheckCast(dVar.a, LiveMode.class, "com.byted.broadcast.lite")) == LiveMode.VIDEO || ((LiveMode) ZeusTransformUtils.preCheckCast(dVar.a, LiveMode.class, "com.byted.broadcast.lite")) == LiveMode.AUDIO)) {
            new Handler().postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new g(dVar), Runnable.class, "com.byted.broadcast.lite"), 3000L);
        }
        if (this.e) {
            return;
        }
        aVar.a("data_audience_interact_game", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        aVar.a("DATA_LINK_DISMISS_WHEN_FLOATBALL_SHOW", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarVideoInteractBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.i$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ToolbarVideoInteractBehavior toolbarVideoInteractBehavior = ToolbarVideoInteractBehavior.this;
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_chat_room_guide, "string", "ttlive_chat_room_guide"));
            l.b(a2, "ResUtil.getString(R.string.ttlive_chat_room_guide)");
            toolbarVideoInteractBehavior.c(a2);
            ToolbarVideoInteractBehavior.a(ToolbarVideoInteractBehavior.this, ((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as((SingleConverter) ZeusTransformUtils.preCheckCast(ToolbarVideoInteractBehavior.this.c(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.i.e.1
                public /* synthetic */ void accept(Object obj) {
                    a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void a(Long l) {
                    ToolbarVideoInteractBehavior.this.d();
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarVideoInteractBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.i$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ToolbarVideoInteractBehavior toolbarVideoInteractBehavior = ToolbarVideoInteractBehavior.this;
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_anchor_tips, "string", "ttlive_interact_audience_anchor_tips"));
            l.b(a2, "ResUtil.getString(R.stri…act_audience_anchor_tips)");
            toolbarVideoInteractBehavior.c(a2);
            ToolbarVideoInteractBehavior.a(ToolbarVideoInteractBehavior.this, ((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as((SingleConverter) ZeusTransformUtils.preCheckCast(ToolbarVideoInteractBehavior.this.c(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.i.f.1
                public /* synthetic */ void accept(Object obj) {
                    a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void a(Long l) {
                    ToolbarVideoInteractBehavior.this.d();
                }
            }, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* compiled from: ToolbarVideoInteractBehavior.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.i$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ w.d f4796a;

        g(w.d dVar) {
            this.f4796a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "show");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
            l.b(a2, "ServiceManager.getServic…eractService::class.java)");
            j.a(map, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", ((LiveMode) ZeusTransformUtils.preCheckCast(this.f4796a.a, LiveMode.class, "com.byted.broadcast.lite")) == LiveMode.VIDEO ? "video_live" : "voice_live");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_anchor", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
        }
    }

    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.-CC.$default$b(this, view, aVar);
        com.bytedance.ies.sdk.widgets.a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(this.v);
    }

    public void onClick(View v) {
        l.d(v, "v");
        com.bytedance.ies.sdk.widgets.a aVar = this.f;
        LiveMode liveMode = aVar != null ? (LiveMode) ZeusTransformUtils.preCheckCast(aVar.e("data_live_mode"), LiveMode.class, "com.byted.broadcast.lite") : null;
        if (this.e && (liveMode == LiveMode.VIDEO || liveMode == LiveMode.AUDIO)) {
            HashMap hashMap = new HashMap();
            hashMap.put("action_type", "click");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
            l.b(a2, "ServiceManager.getServic…eractService::class.java)");
            j.a(map, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
            hashMap.put("live_type", liveMode == LiveMode.VIDEO ? "video_live" : "voice_live");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_anchor", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
        }
        if (this.r) {
            com.bytedance.android.live.linkpk.d.h().r = "more_panel_show";
        } else {
            com.bytedance.android.live.linkpk.d.h().r = "live_room_show";
        }
        this.z.a(false);
    }

    public final void a(int i, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        l.d(aVar, "invokeCommand");
        boolean z = i == 0;
        this.t = z;
        if (!this.g) {
            View view = this.f4787b;
            if (view != null) {
                ay.a(view, z && this.s);
                return;
            }
            return;
        }
        if (!this.r) {
            if (this.q != null) {
                ak b2 = al.b();
                ToolbarButton toolbarButton = ToolbarButton.INTERACTION_MORE;
                ToolbarInteractMoreBehavior toolbarInteractMoreBehavior = this.q;
                if (toolbarInteractMoreBehavior == null) {
                    l.a();
                }
                b2.b(toolbarButton, (n.b) ZeusTransformUtils.preCheckCast(toolbarInteractMoreBehavior, n.b.class, "com.byted.broadcast.lite"));
                this.q = (ToolbarInteractMoreBehavior) ZeusTransformUtils.preCheckCast((Object) null, ToolbarInteractMoreBehavior.class, "com.byted.broadcast.lite");
            }
            View view2 = this.f4787b;
            if (view2 != null) {
                ay.a(view2, this.t);
            }
            if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.d.a.h.class)) {
                f();
            }
        } else {
            View view3 = this.f4787b;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            if (this.t) {
                if (this.q == null) {
                    this.q = new ToolbarInteractMoreBehavior((n.b) ZeusTransformUtils.preCheckCast(this, n.b.class, "com.byted.broadcast.lite"));
                    ak b3 = al.b();
                    ToolbarButton toolbarButton2 = ToolbarButton.INTERACTION_MORE;
                    ToolbarInteractMoreBehavior toolbarInteractMoreBehavior2 = this.q;
                    if (toolbarInteractMoreBehavior2 == null) {
                        l.a();
                    }
                    b3.a(toolbarButton2, (n.b) ZeusTransformUtils.preCheckCast(toolbarInteractMoreBehavior2, n.b.class, "com.byted.broadcast.lite"));
                }
            } else if (this.q != null) {
                ak b4 = al.b();
                ToolbarButton toolbarButton3 = ToolbarButton.INTERACTION_MORE;
                ToolbarInteractMoreBehavior toolbarInteractMoreBehavior3 = this.q;
                if (toolbarInteractMoreBehavior3 == null) {
                    l.a();
                }
                b4.b(toolbarButton3, (n.b) ZeusTransformUtils.preCheckCast(toolbarInteractMoreBehavior3, n.b.class, "com.byted.broadcast.lite"));
                this.q = (ToolbarInteractMoreBehavior) ZeusTransformUtils.preCheckCast((Object) null, ToolbarInteractMoreBehavior.class, "com.byted.broadcast.lite");
            }
        }
        com.bytedance.ies.sdk.widgets.a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.a("data_has_interact_more", Boolean.valueOf(this.t && this.r));
        }
    }

    private final void f() {
        if (this.t) {
            View view = this.f4787b;
            if ((view == null || view.getVisibility() != 0) && !this.e) {
                com.bytedance.android.live.linkpk.d.h().r = "live_room_show";
                InteractAudienceGuestLog.f5494a.e();
            }
        }
    }

    public final void a(int i, int i2, float f2) {
        SettingKey settingKey = LiveSettingKeys.LIVE_TALK_ROOM_LOTTIE_ANIM_OPTIMIZE;
        l.b(settingKey, "LiveSettingKeys.LIVE_TAL…ROOM_LOTTIE_ANIM_OPTIMIZE");
        if (((bm) ZeusTransformUtils.preCheckCast(settingKey.getValue(), bm.class, "com.byted.broadcast.lite")).a()) {
            ImageView imageView = this.n;
            if (imageView != null) {
                imageView.setBackgroundResource(0);
            }
            if (com.bytedance.android.live.core.utils.l.c(this.f) || com.bytedance.android.live.core.utils.l.d(this.f)) {
                HSImageView hSImageView = this.m;
                if (hSImageView != null) {
                    hSImageView.setImageResource(i2);
                }
                HSImageView hSImageView2 = this.m;
                if (hSImageView2 != null) {
                    hSImageView2.setAlpha(f2);
                    return;
                }
                return;
            }
            HSImageView hSImageView3 = this.m;
            if (hSImageView3 != null) {
                hSImageView3.setImageResource(i);
                return;
            }
            return;
        }
        LottieAnimationView lottieAnimationView = this.l;
        if (lottieAnimationView != null) {
            lottieAnimationView.clearAnimation();
        }
        LottieAnimationView lottieAnimationView2 = this.l;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setBackgroundResource(0);
        }
        if (com.bytedance.android.live.core.utils.l.c(this.f) || com.bytedance.android.live.core.utils.l.d(this.f)) {
            LottieAnimationView lottieAnimationView3 = this.l;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setImageResource(i2);
            }
            LottieAnimationView lottieAnimationView4 = this.l;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setAlpha(f2);
                return;
            }
            return;
        }
        LottieAnimationView lottieAnimationView5 = this.l;
        if (lottieAnimationView5 != null) {
            lottieAnimationView5.setImageResource(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        SettingKey settingKey = LiveSettingKeys.LIVE_TALK_ROOM_LOTTIE_ANIM_OPTIMIZE;
        l.b(settingKey, "LiveSettingKeys.LIVE_TAL…ROOM_LOTTIE_ANIM_OPTIMIZE");
        if (((bm) ZeusTransformUtils.preCheckCast(settingKey.getValue(), bm.class, "com.byted.broadcast.lite")).a()) {
            LottieAnimationView lottieAnimationView = this.l;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            HSImageView hSImageView = this.m;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            com.facebook.drawee.backends.pipeline.e a2 = com.facebook.drawee.backends.pipeline.c.a();
            SettingKey settingKey2 = LiveSettingKeys.LIVE_TALK_ROOM_LOTTIE_ANIM_OPTIMIZE;
            l.b(settingKey2, "LiveSettingKeys.LIVE_TAL…ROOM_LOTTIE_ANIM_OPTIMIZE");
            com.facebook.drawee.b.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(a2.a(((bm) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), bm.class, "com.byted.broadcast.lite")).b()).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
            HSImageView hSImageView2 = this.m;
            if (hSImageView2 != null) {
                hSImageView2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
            }
            ImageView imageView = this.n;
            if (imageView != null) {
                imageView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_toolbar_audience_interact, "drawable", "ttlive_bg_toolbar_audience_interact"));
                return;
            }
            return;
        }
        HSImageView hSImageView3 = this.m;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView2 = this.l;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(0);
        }
        SettingKey settingKey3 = LiveSettingKeys.ASSET_ANIM_ID_MAP;
        l.b(settingKey3, "LiveSettingKeys.ASSET_ANIM_ID_MAP");
        com.bytedance.android.live.liveinteract.plantform.g.h.a(((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).b, this.l, this.A);
        LottieAnimationView lottieAnimationView3 = this.l;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_toolbar_audience_interact, "drawable", "ttlive_bg_toolbar_audience_interact"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        SettingKey settingKey = LiveSettingKeys.LIVE_TALK_ROOM_LOTTIE_ANIM_OPTIMIZE;
        l.b(settingKey, "LiveSettingKeys.LIVE_TAL…ROOM_LOTTIE_ANIM_OPTIMIZE");
        if (((bm) ZeusTransformUtils.preCheckCast(settingKey.getValue(), bm.class, "com.byted.broadcast.lite")).a()) {
            LottieAnimationView lottieAnimationView = this.l;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            HSImageView hSImageView = this.m;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            com.facebook.drawee.backends.pipeline.e a2 = com.facebook.drawee.backends.pipeline.c.a();
            SettingKey settingKey2 = LiveSettingKeys.LIVE_TALK_ROOM_LOTTIE_ANIM_OPTIMIZE;
            l.b(settingKey2, "LiveSettingKeys.LIVE_TAL…ROOM_LOTTIE_ANIM_OPTIMIZE");
            com.facebook.drawee.b.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(a2.a(((bm) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), bm.class, "com.byted.broadcast.lite")).c()).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
            HSImageView hSImageView2 = this.m;
            if (hSImageView2 != null) {
                hSImageView2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
            }
            ImageView imageView = this.n;
            if (imageView != null) {
                imageView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_toolbar_audience_interact, "drawable", "ttlive_bg_toolbar_audience_interact"));
                return;
            }
            return;
        }
        HSImageView hSImageView3 = this.m;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView2 = this.l;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(0);
        }
        SettingKey settingKey3 = LiveSettingKeys.ASSET_ANIM_ID_MAP;
        l.b(settingKey3, "LiveSettingKeys.ASSET_ANIM_ID_MAP");
        com.bytedance.android.live.liveinteract.plantform.g.h.a(((com.bytedance.android.livesdk.ITobTaskMgrProxy.b) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), com.bytedance.android.livesdk.ITobTaskMgrProxy.b.class, "com.byted.broadcast.lite")).e, this.l, this.A);
        LottieAnimationView lottieAnimationView3 = this.l;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_toolbar_audience_interact, "drawable", "ttlive_bg_toolbar_audience_interact"));
        }
    }

    public final void a(float f2) {
        View view = this.f4787b;
        if (view != null) {
            view.setAlpha(f2);
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (l.a(dVar != null ? dVar.a() : null, "data_video_talk_dot_with_number_show")) {
            String str = (String) ZeusTransformUtils.preCheckCast(dVar.b(), String.class, "com.byted.broadcast.lite");
            if (str != null) {
                l.b(str, "it");
                a(str);
                return;
            }
            return;
        }
        if (l.a(dVar != null ? dVar.a() : null, "data_interact_number_dot_show")) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(dVar.b(), String.class, "com.byted.broadcast.lite");
            if (str2 != null) {
                l.b(str2, "it");
                a(str2);
                return;
            }
            return;
        }
        if (l.a(dVar != null ? dVar.a() : null, "cmd_send_show_apply_popup_success")) {
            IService a2 = com.bytedance.android.live.m.e.a(m.class);
            l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom != null) {
                ((ac) ZeusTransformUtils.preCheckCast(((LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite")).showApplyPopupSuccess(currentRoom.getId(), 1L).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(c(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(c.f4790a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.f4791a, Consumer.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (l.a(dVar != null ? dVar.a() : null, "data_audience_interact_game")) {
            if (dVar.b() == null) {
                al.a().b(ToolbarButton.GAME_GUESS.extended());
                if (this.y == 0) {
                    this.y = -1;
                    al.a().a(ToolbarButton.INTERACTION, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.viewmodule.d.a.h(false), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            return;
        }
        if (!l.a(dVar != null ? dVar.a() : null, "DATA_LINK_DISMISS_WHEN_FLOATBALL_SHOW")) {
            if (l.a(dVar != null ? dVar.a() : null, "data_online_changed_list")) {
                b(this.p);
            }
        } else if (l.a((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite"), true)) {
            View view = this.f4787b;
            Integer valueOf = view != null ? Integer.valueOf(view.getVisibility()) : null;
            if (valueOf == null) {
                l.a();
            }
            this.y = valueOf.intValue();
            al.a().a(ToolbarButton.INTERACTION, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.viewmodule.d.a.h(true), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(String str) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            TextView textView = this.f4786a;
            if (textView != null) {
                textView.setVisibility(8);
            }
            this.p = str;
        } else {
            this.p = str;
            TextView textView2 = this.f4786a;
            if (textView2 != null) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView textView3 = this.f4786a;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
        b(str);
    }

    private final void b(String str) {
        if (this.e) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
                Boolean bool = null;
                List<com.bytedance.android.live.liveinteract.plantform.model.d> list = (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite");
                if (com.bytedance.android.live.liveinteract.api.l.b(this.z.k(), 2)) {
                    list = com.bytedance.android.live.liveinteract.c.a(this.e);
                }
                if (list != null) {
                    bool = Boolean.valueOf(list.size() <= 1);
                }
                if (bool == null || l.a(bool, true)) {
                    a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_audience_interact_normal, "drawable", "ttlive_ic_audience_interact_normal"), 1.0f);
                    return;
                } else {
                    a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interact_opened, "drawable", "ttlive_ic_interact_opened"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interact_opened, "drawable", "ttlive_ic_interact_opened"), 1.0f);
                    return;
                }
            }
            if (com.bytedance.android.live.liveinteract.api.l.b(this.z.k(), 32)) {
                return;
            }
            a(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interact_opened, "drawable", "ttlive_ic_interact_opened"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_interact_opened, "drawable", "ttlive_ic_interact_opened"), 1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        d();
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.i), ZeusTransformUtils.mapRes(R.layout.ttlive_view_popup_pk_tip, "layout", "ttlive_view_popup_pk_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_interact_tip, "id", "tv_interact_tip")), TextView.class, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_interact_tip_arrow, "id", "iv_interact_tip_arrow"));
        l.b(textView, "tvTips");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.popup.c cVar = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b(this.i).b(inflate), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c(), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
        this.j = cVar;
        View view = this.f4787b;
        if (view != null) {
            if (cVar != null) {
                cVar.a(view, 1, 0, an.a(this.w), an.a(this.x));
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

    public final <T> com.bytedance.android.live.core.rxutils.autodispose.f<T> c() {
        com.bytedance.android.live.core.rxutils.autodispose.f<T> a2 = com.bytedance.android.live.core.rxutils.autodispose.d.a(this.A);
        l.b(a2, "AutoDispose.bind(mLifecycleOwner)");
        return a2;
    }

    public final void d() {
        com.bytedance.android.livesdk.popup.c cVar = this.j;
        if (cVar == null || !cVar.i()) {
            return;
        }
        cVar.j();
    }

    /* renamed from: e, reason: from getter */
    public final boolean getT() {
        return this.t;
    }

    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        l.d(aVar, "command");
        boolean t = getT();
        if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.d.a.l.class)) {
            a(((com.bytedance.android.livesdk.chatroom.viewmodule.d.a.l) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.d.a.l.class, "com.byted.broadcast.lite")).a(), aVar);
            return;
        }
        if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.d.a.h.class)) {
            this.r = ((com.bytedance.android.livesdk.chatroom.viewmodule.d.a.h) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.d.a.h.class, "com.byted.broadcast.lite")).a();
            a(t ? 0 : 8, aVar);
            if (this.r && t) {
                com.bytedance.ies.sdk.widgets.a aVar2 = this.f;
                if (aVar2 != null) {
                    aVar2.a("data_more_dialog_is_show_interact_more", true);
                    return;
                }
                return;
            }
            com.bytedance.ies.sdk.widgets.a aVar3 = this.f;
            if (aVar3 != null) {
                aVar3.a("data_more_dialog_is_show_interact_more", false);
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.d.a.g.class)) {
            this.s = ((com.bytedance.android.livesdk.chatroom.viewmodule.d.a.g) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.d.a.g.class, "com.byted.broadcast.lite")).a() == 0;
            a(t ? 0 : 8, aVar);
        }
    }
}
