package com.bytedance.android.live.liveinteract.multianchor;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter;
import com.bytedance.android.live.liveinteract.multianchor.pk.widget.MultiAnchorPkWidget;
import com.bytedance.android.live.liveinteract.multianchor.presenter.IMultiAnchorLinkView;
import com.bytedance.android.live.liveinteract.multianchor.presenter.MultiAnchorLinkPresenter;
import com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow;
import com.bytedance.android.live.liveinteract.multianchor.widgt.MultiPKLastResultWidget;
import com.bytedance.android.live.liveinteract.plantform.a.b;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.LinkOutManager;
import com.bytedance.android.live.liveinteract.plantform.widgt.BaseEqualLinkWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BattleStatsMeta;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.avframework.livestreamv2.c.b;
import com.ss.avframework.livestreamv2.c.b.e.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleConverter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.u;

/* compiled from: MultiAnchorLinkWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ù\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000*\u0001\u0019\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005B\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010Q\u001a\u00020RJ\n\u0010S\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010T\u001a\u00020R2\b\u0010U\u001a\u0004\u0018\u0001072\u0006\u0010V\u001a\u00020#H\u0016J\b\u0010W\u001a\u00020XH\u0016J\b\u0010Y\u001a\u00020/H\u0016J\n\u0010Z\u001a\u0004\u0018\u00010[H\u0016J\b\u0010\\u001a\u00020/H\u0014J\u0006\u0010]\u001a\u00020^J\b\u0010_\u001a\u00020RH\u0002J\u0010\u0010`\u001a\u00020R2\u0006\u0010a\u001a\u00020bH\u0016J\b\u0010c\u001a\u00020RH\u0002J\u001a\u0010d\u001a\u00020R2\b\u0010e\u001a\u0004\u0018\u00010#2\u0006\u0010f\u001a\u00020\u000eH\u0016J\u0012\u0010g\u001a\u00020R2\b\u0010h\u001a\u0004\u0018\u00010iH\u0016J\b\u0010j\u001a\u00020RH\u0016J\b\u0010k\u001a\u00020RH\u0016J,\u0010l\u001a\u00020R2\b\u0010m\u001a\u0004\u0018\u00010#2\b\u0010n\u001a\u0004\u0018\u00010o2\u0006\u0010p\u001a\u00020/2\u0006\u0010q\u001a\u00020/H\u0016J\b\u0010r\u001a\u00020RH\u0016J\"\u0010s\u001a\u00020R2\u0006\u0010e\u001a\u00020#2\u0006\u0010t\u001a\u00020\u000e2\b\u0010u\u001a\u0004\u0018\u00010#H\u0016J\b\u0010v\u001a\u00020RH\u0016J\u0010\u0010w\u001a\u00020R2\b\u0010x\u001a\u0004\u0018\u00010#J\b\u0010y\u001a\u00020RH\u0016J\u0010\u0010z\u001a\u00020R2\u0006\u0010{\u001a\u00020#H\u0016J\u001a\u0010|\u001a\u00020R2\b\u0010}\u001a\u0004\u0018\u00010#2\u0006\u0010~\u001a\u00020\u0016H\u0016J\u0006\u0010\u007f\u001a\u00020RJ\u001f\u0010\u0080\u0001\u001a\u00020R2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010#2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010#H\u0016J\t\u0010\u0083\u0001\u001a\u00020RH\u0016J\u0015\u0010\u0084\u0001\u001a\u00020R2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0016R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00100\u001a\u000201X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00108\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010%\"\u0004\b:\u0010'R\u001c\u0010;\u001a\u0004\u0018\u00010<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010A\u001a\u0004\u0018\u00010BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001c\u0010G\u001a\u0004\u0018\u00010HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0010\u0010M\u001a\u0004\u0018\u00010NX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0087\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/MultiAnchorLinkWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/widgt/BaseEqualLinkWidget;", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "Lcom/bytedance/android/live/liveinteract/multianchor/presenter/IMultiAnchorLinkView;", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkInListener;", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow$MultiAnchorMuteListener;", "liveVideoClientFactory", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "(Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "dialog", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "isSwitchToPK", "", "lastBattleResultWidget", "Lcom/bytedance/android/live/liveinteract/multianchor/widgt/MultiPKLastResultWidget;", "getLiveVideoClientFactory", "()Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "setLiveVideoClientFactory", "(Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;)V", "mAnchorLinkStartTime", "", "mAudienceEnterTime", "mCallback", "com/bytedance/android/live/liveinteract/multianchor/MultiAnchorLinkWidget$mCallback$1", "Lcom/bytedance/android/live/liveinteract/multianchor/MultiAnchorLinkWidget$mCallback$1;", "mChannelId", "getMChannelId", "()J", "setMChannelId", "(J)V", "mFinishDialog", "Lcom/bytedance/android/livesdk/widget/LiveDialog;", "mInviteeList", "", "getMInviteeList", "()Ljava/lang/String;", "setMInviteeList", "(Ljava/lang/String;)V", "mLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "getMLinkUserCenter", "()Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "setMLinkUserCenter", "(Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;)V", "mMostLinkAnchor", "", "mPresenter", "Lcom/bytedance/android/live/liveinteract/multianchor/presenter/MultiAnchorLinkPresenter;", "getMPresenter", "()Lcom/bytedance/android/live/liveinteract/multianchor/presenter/MultiAnchorLinkPresenter;", "setMPresenter", "(Lcom/bytedance/android/live/liveinteract/multianchor/presenter/MultiAnchorLinkPresenter;)V", "mRunnable", "Ljava/lang/Runnable;", "mSeiStr", "getMSeiStr", "setMSeiStr", "mStreamMixer", "Lcom/bytedance/android/live/liveinteract/multianchor/MultiAnchorStreamMixer;", "getMStreamMixer", "()Lcom/bytedance/android/live/liveinteract/multianchor/MultiAnchorStreamMixer;", "setMStreamMixer", "(Lcom/bytedance/android/live/liveinteract/multianchor/MultiAnchorStreamMixer;)V", "mWindowManager", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindowManger;", "getMWindowManager", "()Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindowManger;", "setMWindowManager", "(Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindowManger;)V", "pkDataContext", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;", "getPkDataContext", "()Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;", "setPkDataContext", "(Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;)V", "pkDisposable", "Lio/reactivex/disposables/Disposable;", "pkWidget", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/widget/MultiAnchorPkWidget;", "clickInteract", "", "createLiveClient", "finishInternal", "runnable", "reqSrc", "getAnchorLinkRematchView", "Landroid/view/ViewGroup;", "getLayoutId", "getLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter;", "getScene", "getVideoQuality", "Lcom/ss/avframework/livestreamv2/core/interact/model/Config$VideoQuality;", "loadLastPKResultWidget", "loadPkWidget", "battleSetting", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleSetting;", "logClickInteract", "onAnchorStateChanged", "interactId", "isForeGround", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "onDestroy", "onFirstRemoteVideoFrame", "linkId", "surfaceView", "Landroid/view/SurfaceView;", "width", "height", "onLeaveSuccess", "onMuteStateChanged", "isMute", "toUserId", "onPause", "onSei", "sei", "onStartSuccess", "onUserJoined", "s", "onUserLeaved", "linkInd", "reason", "startSwitchPk", "switchToPk", "rtcExtInfo", "liveCoreExtInfo", "unloadModule", "updateConfig", "config", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MultiAnchorLinkWidget extends BaseEqualLinkWidget<com.bytedance.android.live.liveinteract.multianchor.g.e> implements IMultiAnchorLinkView, f.b, com.bytedance.android.live.liveinteract.plantform.a.f {

    /* renamed from: a, reason: collision with root package name */
    public MultiAnchorLinkPresenter f5512a;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.android.live.liveinteract.multianchor.d f5513c;
    private AnchorLinkUserCenter d;
    private com.bytedance.android.live.liveinteract.multianchor.ui.g e;
    private String f;
    private long g;
    private String h;
    private long i;
    private j j;
    private Runnable k;
    private long l;
    private int m;
    private boolean n;
    private com.bytedance.android.livesdk.widget.CommonBottomDialog o;
    private final a p;
    private MultiAnchorPkWidget q;
    private MultiPKLastResultWidget r;
    private com.bytedance.android.live.liveinteract.multianchor.pk.b s;
    private Disposable t;
    private com.bytedance.android.livesdk.chatroom.g.e u;

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    public int getScene() {
        return 7;
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    public void onUserJoined(String s) {
        l.d(s, "s");
    }

    /* compiled from: MultiAnchorLinkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/live/linker/BattleStatsMeta;", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Observer<BattleStatsMeta> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        public /* synthetic */ void onChanged(BattleStatsMeta battleStatsMeta) {
            a((BattleStatsMeta) ZeusTransformUtils.preCheckCast(battleStatsMeta, BattleStatsMeta.class, "com.byted.broadcast.lite"));
        }

        public final void a(BattleStatsMeta battleStatsMeta) {
            if (battleStatsMeta != null) {
                MultiAnchorLinkWidget multiAnchorLinkWidget = MultiAnchorLinkWidget.this;
                BattleSetting battleSetting = battleStatsMeta.battleSetting;
                l.b(battleSetting, "it.battleSetting");
                multiAnchorLinkWidget.a(battleSetting);
            }
        }
    }

    /* compiled from: MultiAnchorLinkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Observer<Integer> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        public /* synthetic */ void onChanged(Integer num) {
            a((Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            com.bytedance.android.live.liveinteract.multianchor.ui.g e = MultiAnchorLinkWidget.this.getE();
            if (e != null) {
                e.c(num);
            }
        }
    }

    /* compiled from: MultiAnchorLinkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: a, reason: collision with root package name */
        public static final e f5518a = new e();

        e() {
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: MultiAnchorLinkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final f f5519a = new f();

        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MultiAnchorLinkWidget(com.bytedance.android.livesdk.chatroom.g.e r3, com.bytedance.android.live.linkpk.a r4) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.g.e> r0 = com.bytedance.android.livesdk.chatroom.g.e.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.chatroom.g.e r3 = (com.bytedance.android.livesdk.chatroom.g.e) r3
            java.lang.Class<com.bytedance.android.live.linkpk.a> r0 = com.bytedance.android.live.linkpk.a.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.live.linkpk.a r4 = (com.bytedance.android.live.linkpk.a) r4
            java.lang.String r0 = "dataHolder"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r4)
            r2.u = r3
            java.lang.String r3 = ""
            r2.f = r3
            r2.h = r3
            r3 = 1
            r2.m = r3
            com.bytedance.android.live.liveinteract.multianchor.MultiAnchorLinkWidget$a r3 = new com.bytedance.android.live.liveinteract.multianchor.MultiAnchorLinkWidget$a
            r3.<init>()
            r2.p = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.MultiAnchorLinkWidget.<init>(com.bytedance.android.livesdk.chatroom.g.e, com.bytedance.android.live.linkpk.a):void");
    }

    /* renamed from: a, reason: from getter */
    public final com.bytedance.android.live.liveinteract.multianchor.ui.g getE() {
        return this.e;
    }

    /* compiled from: MultiAnchorLinkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/multianchor/MultiAnchorLinkWidget$mCallback$1", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$AnchorCallback;", "onOnlineListChanged", "", "list", "", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends b.a {
        a() {
        }

        public void a(List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "list");
            super.c(list2);
            if (!(!((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).isEmpty()) || list2.size() <= MultiAnchorLinkWidget.this.m) {
                return;
            }
            MultiAnchorLinkWidget.this.m = list2.size();
        }
    }

    public void onCreate() {
        String str;
        com.bytedance.android.livesdk.LiveDialogFragment q;
        com.bytedance.ies.sdk.widgets.e b2;
        com.bytedance.ies.sdk.widgets.e<BattleStatsMeta> a2;
        super.onCreate();
        i roomContext = getRoomContext();
        if (roomContext != null) {
            n a3 = com.bytedance.live.datacontext.DataContexts.a((Function0) ZeusTransformUtils.preCheckCast(new b(roomContext), Function0.class, "com.byted.broadcast.lite"));
            this.s = (com.bytedance.android.live.liveinteract.multianchor.pk.b) ZeusTransformUtils.preCheckCast(a3.a(), com.bytedance.android.live.liveinteract.multianchor.pk.b.class, "com.byted.broadcast.lite");
            com.bytedance.live.datacontext.h.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(a3.a(), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), com.bytedance.android.live.liveinteract.multianchor.pk.b.b.a());
            this.t = (Disposable) ZeusTransformUtils.preCheckCast(a3.b(), Disposable.class, "com.byted.broadcast.lite");
        }
        MultiAnchorLinkPresenter multiAnchorLinkPresenter = new MultiAnchorLinkPresenter();
        this.f5512a = multiAnchorLinkPresenter;
        if (multiAnchorLinkPresenter == null) {
            l.c("mPresenter");
        }
        multiAnchorLinkPresenter.a((IMultiAnchorLinkView) ZeusTransformUtils.preCheckCast(this, IMultiAnchorLinkView.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.liveinteract.plantform.a.i a4 = com.bytedance.android.live.liveinteract.plantform.a.i.f.a();
        AnchorLinkUserCenter f2 = a4 != null ? a4.f() : null;
        this.d = f2;
        if (f2 != null) {
            f2.a((b.b) ZeusTransformUtils.preCheckCast(this.p, b.b.class, "com.byted.broadcast.lite"));
        }
        AnchorLinkUserCenter anchorLinkUserCenter = this.d;
        if (anchorLinkUserCenter != null && (a2 = anchorLinkUserCenter.a()) != null) {
            a2.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite"));
        }
        View view = this.contentView;
        if (view != null) {
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view, FrameLayout.class, "com.byted.broadcast.lite");
            i roomContext2 = getRoomContext();
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            l.b(aVar, "dataCenter");
            com.bytedance.android.live.liveinteract.multianchor.ui.g gVar = new com.bytedance.android.live.liveinteract.multianchor.ui.g(frameLayout, roomContext2, aVar, this.d, k(), (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
            this.e = gVar;
            if (gVar != null) {
                gVar.o();
            }
            com.bytedance.android.live.liveinteract.multianchor.ui.g gVar2 = this.e;
            if (gVar2 != null) {
                AnchorLinkUserCenter anchorLinkUserCenter2 = this.d;
                if (anchorLinkUserCenter2 != null) {
                    anchorLinkUserCenter2.a((b.b) ZeusTransformUtils.preCheckCast(gVar2, b.b.class, "com.byted.broadcast.lite"));
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.f, CharSequence.class, "com.byted.broadcast.lite"))) {
                    gVar2.b(this.f);
                }
            }
            com.bytedance.android.live.liveinteract.multianchor.pk.b bVar = this.s;
            if (bVar != null && (b2 = bVar.b()) != null) {
                b2.observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new d(), Observer.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.live.liveinteract.multianchor.ui.g gVar3 = this.e;
            if (gVar3 != null) {
                gVar3.a((f.b) ZeusTransformUtils.preCheckCast(this, f.b.class, "com.byted.broadcast.lite"));
            }
            if (!k()) {
                AnchorLinkUserCenter anchorLinkUserCenter3 = this.d;
                if (anchorLinkUserCenter3 != null) {
                    anchorLinkUserCenter3.a(2, "multi_anchor_link_widget_create");
                }
                AnchorLinkUserCenter anchorLinkUserCenter4 = this.d;
                if (anchorLinkUserCenter4 != null) {
                    anchorLinkUserCenter4.o();
                }
                this.l = System.currentTimeMillis();
            } else {
                com.bytedance.android.live.liveinteract.multianchor.ui.g gVar4 = this.e;
                if (gVar4 != null) {
                    gVar4.a(m().b(), (SurfaceView) null);
                }
                this.i = System.currentTimeMillis();
                HashMap hashMap = new HashMap();
                i.b.a(this.dataCenter, 0L);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from", "connection_panel");
                if (com.bytedance.android.live.liveinteract.plantform.a.i.f.a() != null) {
                    com.bytedance.android.live.liveinteract.plantform.a.i a5 = com.bytedance.android.live.liveinteract.plantform.a.i.f.a();
                    if (a5 == null) {
                        l.a();
                    }
                    int o = a5.f().o() + 1;
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_connect_status", String.valueOf(o));
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_anchor_cnt", String.valueOf(o));
                }
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invitee_id", com.bytedance.android.live.linkpk.c.h().aD.toString());
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invitee_list", com.bytedance.android.live.linkpk.c.h().aE);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().f4368c));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_connection_type", com.bytedance.android.live.linkpk.c.h().bb);
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                String str2 = com.bytedance.android.live.linkpk.c.h().aZ;
                if (str2 == null || (str = str2.toString()) == null) {
                    str = "";
                }
                map.put("to_user_id", str);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_transform", "0");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("from_room_status", ILivePushWrapper.ClickTypeWrapper.LIVE);
                com.bytedance.android.livesdk.log.h a6 = com.bytedance.android.livesdk.log.h.a();
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
                l.b(h, "LinkCrossRoomDataHolder.inst()");
                a6.a("livesdk_connection_success", map2, new Object[]{h.k(), Room.class, s.class});
                com.bytedance.android.live.linkpk.c.h().Z = false;
                com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
                if (s != null && (q = s.q()) != null && q.isShowing()) {
                    q.dismiss();
                }
            }
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            if (aVar2 != null) {
                aVar2.a("cmd_update_sticker_visible", false);
            }
            o();
            return;
        }
        throw new u("null cannot be cast to non-null type android.widget.FrameLayout");
    }

    /* compiled from: MultiAnchorLinkWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<com.bytedance.android.live.liveinteract.multianchor.pk.b> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f5515a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i iVar) {
            super(0);
            this.f5515a = iVar;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.live.liveinteract.multianchor.pk.b invoke() {
            return new com.bytedance.android.live.liveinteract.multianchor.pk.b(this.f5515a);
        }
    }

    public final void b() {
        Integer valueOf;
        com.bytedance.ies.sdk.widgets.e b2;
        com.bytedance.android.livesdk.widget.CommonBottomDialog cVar;
        com.bytedance.android.livesdk.widget.CommonBottomDialog cVar2 = this.o;
        if (cVar2 != null && cVar2.isShowing() && (cVar = this.o) != null) {
            cVar.dismiss();
        }
        n();
        com.bytedance.android.live.liveinteract.multianchor.pk.b bVar = this.s;
        if (bVar == null || (b2 = bVar.b()) == null || (valueOf = (Integer) ZeusTransformUtils.preCheckCast(b2.getValue(), Integer.class, "com.byted.broadcast.lite")) == null) {
            valueOf = Integer.valueOf(com.bytedance.android.live.liveinteract.multianchor.pk.j.a());
        }
        int a2 = com.bytedance.android.live.liveinteract.multianchor.pk.j.a();
        if (valueOf == null || valueOf.intValue() != a2) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "getContext()");
            com.bytedance.android.livesdk.widget.CommonBottomDialog cVar3 = (com.bytedance.android.livesdk.widget.CommonBottomDialog) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.liveinteract.multianchor.pk.c(context), com.bytedance.android.livesdk.widget.CommonBottomDialog.class, "com.byted.broadcast.lite");
            this.o = cVar3;
            if (cVar3 != null) {
                cVar3.show();
                return;
            }
            return;
        }
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context2, "getContext()");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        com.bytedance.android.livesdk.widget.CommonBottomDialog cVar4 = (com.bytedance.android.livesdk.widget.CommonBottomDialog) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.liveinteract.multianchor.pk.e(context2, aVar), com.bytedance.android.livesdk.widget.CommonBottomDialog.class, "com.byted.broadcast.lite");
        this.o = cVar4;
        if (cVar4 != null) {
            cVar4.show();
        }
    }

    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        com.bytedance.android.live.liveinteract.multianchor.ui.g gVar = this.e;
        if (gVar != null) {
            gVar.q();
        }
    }

    private final void n() {
        Integer valueOf;
        List<com.bytedance.android.live.liveinteract.multianchor.g.e> f2;
        com.bytedance.ies.sdk.widgets.e b2;
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().f4368c));
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.multianchor.pk.b bVar = this.s;
        if (bVar == null || (b2 = bVar.b()) == null || (valueOf = (Integer) ZeusTransformUtils.preCheckCast(b2.getValue(), Integer.class, "com.byted.broadcast.lite")) == null) {
            valueOf = Integer.valueOf(com.bytedance.android.live.liveinteract.multianchor.pk.j.a());
        }
        map.put("room_status", (valueOf != null && valueOf.intValue() == com.bytedance.android.live.liveinteract.multianchor.pk.j.a()) ? "connection" : "npk");
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        AnchorLinkUserCenter anchorLinkUserCenter = this.d;
        map2.put("anchor_cnt", String.valueOf((anchorLinkUserCenter == null || (f2 = anchorLinkUserCenter.f()) == null) ? 0 : f2.size()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_interact_icon_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{i()});
    }

    public void onPause() {
        if (k() && !this.n) {
            com.bytedance.android.live.liveinteract.plantform.d.d j = j();
            if (j != null) {
                j.f();
            }
            com.bytedance.android.live.liveinteract.plantform.a.b c2 = c();
            if (c2 != null) {
                c2.h();
            }
        }
        super.onPause();
    }

    public void onDestroy() {
        AnchorLinkUserCenter anchorLinkUserCenter;
        String str;
        super.onDestroy();
        Disposable disposable = this.t;
        if (disposable != null) {
            disposable.dispose();
        }
        if (!this.n) {
            com.bytedance.android.live.liveinteract.plantform.d.d j = j();
            if (j != null && j.h()) {
                j.d();
            }
            if (!l()) {
                b("unusual_leave");
            }
        }
        if (m().e() > 0 && k()) {
            HashMap hashMap = new HashMap();
            i.b.a(this.dataCenter, 0L);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from", "connection_panel");
            long currentTimeMillis = (System.currentTimeMillis() - this.i) / 1000;
            if (com.bytedance.android.live.liveinteract.plantform.a.i.f.a() != null) {
                com.bytedance.android.live.liveinteract.plantform.a.i a2 = com.bytedance.android.live.liveinteract.plantform.a.i.f.a();
                if (a2 == null) {
                    l.a();
                }
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_connect_status", String.valueOf(a2.f().o()));
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("diamond", String.valueOf(com.bytedance.android.live.linkpk.c.h().bc));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_time", String.valueOf(currentTimeMillis));
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eC;
            l.b(cVar, "LivePluginProperties.ANC…PPORT_SEND_GIFT_TO_LINKER");
            Object value = cVar.getValue();
            l.b(value, "LivePluginProperties.ANC…SEND_GIFT_TO_LINKER.value");
            map.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("end_type", "room_close");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().d));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("end_reason", com.bytedance.android.live.linkpk.c.h().Z ? "active" : "passive");
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String str2 = com.bytedance.android.live.linkpk.c.h().aZ;
            if (str2 == null || (str = str2.toString()) == null) {
                str = "";
            }
            map2.put("to_user_id", str);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_anchor_cnt", String.valueOf(this.m));
            com.bytedance.android.livesdk.log.h a3 = com.bytedance.android.livesdk.log.h.a();
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            l.b(h, "LinkCrossRoomDataHolder.inst()");
            a3.a("connection_over", map3, new Object[]{new s().b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("other"), h.k(), Room.class});
        }
        MultiAnchorLinkPresenter multiAnchorLinkPresenter = this.f5512a;
        if (multiAnchorLinkPresenter == null) {
            l.c("mPresenter");
        }
        multiAnchorLinkPresenter.detachView();
        if (!k()) {
            if (this.l != 0) {
                HashMap hashMap2 = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("watch_connection_duration", String.valueOf((System.currentTimeMillis() - this.l) / 1000));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("connection_type", "anchor");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("anchor_cnt", String.valueOf(this.m));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("anchor_connect_status", String.valueOf(this.m));
                com.bytedance.android.livesdk.log.h a4 = com.bytedance.android.livesdk.log.h.a();
                Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
                com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
                l.b(h2, "LinkCrossRoomDataHolder.inst()");
                a4.a("livesdk_connection_watch_duration", map4, new Object[]{h2.l(), Room.class});
            }
            com.bytedance.android.live.linkpk.c.h().g();
        }
        if (m().e() == 0 && (anchorLinkUserCenter = this.d) != null) {
            anchorLinkUserCenter.g();
        }
        AnchorLinkUserCenter anchorLinkUserCenter2 = this.d;
        if (anchorLinkUserCenter2 != null) {
            anchorLinkUserCenter2.b((b.b) ZeusTransformUtils.preCheckCast(this.p, b.b.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.liveinteract.multianchor.ui.g gVar = this.e;
        if (gVar != null) {
            gVar.a(this.n);
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a("cmd_update_sticker_visible", true);
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_interact_multi_anchor, "layout", "ttlive_interact_multi_anchor");
    }

    public final void a(String str) {
        this.f = str;
        com.bytedance.android.live.liveinteract.multianchor.ui.g gVar = this.e;
        if (gVar != null) {
            gVar.b(str);
        }
    }

    public com.bytedance.android.live.liveinteract.plantform.a.b c() {
        return (com.bytedance.android.live.liveinteract.plantform.a.b) ZeusTransformUtils.preCheckCast(this.d, com.bytedance.android.live.liveinteract.plantform.a.b.class, "com.byted.broadcast.lite");
    }

    /* renamed from: d, reason: from getter */
    public com.bytedance.android.livesdk.chatroom.g.e getU() {
        return this.u;
    }

    public void updateConfig(com.ss.avframework.livestreamv2.c.b.e.b bVar) {
        com.ss.avframework.livestreamv2.c.b.e.a a2;
        com.ss.avframework.livestreamv2.c.b.e.a a3;
        com.bytedance.android.live.liveinteract.multianchor.d dVar = new com.bytedance.android.live.liveinteract.multianchor.d((com.ss.avframework.livestreamv2.c.b.e.a) ZeusTransformUtils.preCheckCast(bVar, com.ss.avframework.livestreamv2.c.b.e.a.class, "com.byted.broadcast.lite"));
        this.f5513c = dVar;
        if (bVar != null) {
            bVar.a((b.g) ZeusTransformUtils.preCheckCast(dVar, b.g.class, "com.byted.broadcast.lite"));
        }
        if (bVar != null) {
            bVar.i("#1F212C");
        }
        if (bVar != null) {
            StreamUrl streamUrl = i().getStreamUrl();
            l.b(streamUrl, "room.streamUrl");
            bVar.h(streamUrl.getRtmpPushUrl());
        }
        if (bVar != null) {
            bVar.a(e());
        }
        if (bVar != null) {
            bVar.a(a.d.a);
        }
        if (bVar != null) {
            bVar.a(a.e.f);
        }
        if (bVar != null) {
            bVar.d(6);
        }
        if (bVar != null) {
            bVar.a(a.h.b);
        }
        if (bVar != null) {
            bVar.a(a.e.f);
        }
        Object value = LiveConfigSettingKeys.ANCHOR_SEI_UPDATE_ENABLE.getValue();
        l.b(value, "LiveConfigSettingKeys.AN…_UPDATE_ENABLE.getValue()");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() || bVar == null || (a2 = bVar.a(1000)) == null || (a3 = a2.a(true)) == null) {
            return;
        }
        a3.b(1000);
    }

    public final a.l e() {
        return new a.l(272, 480, 15, 500);
    }

    public void onStartSuccess() {
        super.onStartSuccess();
    }

    public void onFirstRemoteVideoFrame(String linkId, SurfaceView surfaceView, int width, int height) {
        com.bytedance.android.live.liveinteract.multianchor.ui.g gVar;
        super.onFirstRemoteVideoFrame(linkId, surfaceView, width, height);
        if (surfaceView == null || linkId == null || (gVar = this.e) == null) {
            return;
        }
        gVar.a(linkId, surfaceView);
    }

    public void onUserLeaved(String linkInd, long reason) {
        com.bytedance.android.livesdk.widget.CommonBottomDialog cVar;
        com.bytedance.android.live.liveinteract.multianchor.g.e a2;
        com.bytedance.android.live.liveinteract.plantform.a.i a3;
        t e2;
        super.onUserLeaved(linkInd, reason);
        try {
            String str = reason == 0 ? "rtc_offline_callback_0" : "rtc_offline_callback_1";
            com.bytedance.android.live.liveinteract.multianchor.ui.g gVar = this.e;
            if (gVar != null) {
                gVar.a(linkInd);
            }
            AnchorLinkUserCenter anchorLinkUserCenter = this.d;
            if (anchorLinkUserCenter != null && (a2 = anchorLinkUserCenter.a((String) null, linkInd)) != null && (a3 = com.bytedance.android.live.liveinteract.plantform.a.i.f.a()) != null && (e2 = a3.e()) != null) {
                long e3 = m().e();
                User a4 = a2.a();
                l.b(a4, "it.user");
                String id = a4.getId();
                l.b(id, "it.user.id");
                User a5 = a2.a();
                l.b(a5, "it.user");
                e2.a(e3, id, a5.getSecUid(), str);
            }
        } catch (Exception e4) {
            com.bytedance.android.livesdk.log.j.b().a("ttlive_anchor", (Throwable) ZeusTransformUtils.preCheckCast(e4, Throwable.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.livesdk.widget.CommonBottomDialog cVar2 = this.o;
        if (cVar2 == null || !cVar2.isShowing() || (cVar = this.o) == null) {
            return;
        }
        cVar.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.presenter.IMultiAnchorLinkView
    public void a(Runnable runnable, String str) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        l.d(str, "reqSrc");
        if (k() && m().e() > 0) {
            this.k = runnable2;
            b(str);
            this.g = m().e();
            String str2 = com.bytedance.android.live.linkpk.c.h().aE;
            l.b(str2, "LinkCrossRoomDataHolder.inst().inviteeList");
            this.h = str2;
            return;
        }
        com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
        if (s != null) {
            s.c(64);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.presenter.IMultiAnchorLinkView
    public void a(String str, boolean z) {
        com.bytedance.android.live.liveinteract.plantform.d.d j = j();
        if (j != null && j.h()) {
            com.bytedance.android.live.liveinteract.multianchor.d dVar = this.f5513c;
            if (dVar != null) {
                dVar.a(str, Boolean.valueOf(z));
            }
            j.g();
        }
        com.bytedance.android.live.liveinteract.multianchor.ui.g gVar = this.e;
        if (gVar != null) {
            gVar.a(str, z);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.presenter.IMultiAnchorLinkView
    public ViewGroup f() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        Room i = i();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        l.b(aVar, "dataCenter");
        return (ViewGroup) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.liveinteract.multianchor.ui.d(context, i, aVar), ViewGroup.class, "com.byted.broadcast.lite");
    }

    public void g() {
        com.bytedance.android.livesdk.widget.j jVar = this.j;
        if (jVar != null && jVar.isShowing()) {
            jVar.dismiss();
        }
        com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
        if (s != null) {
            s.c(64);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.presenter.IMultiAnchorLinkView
    public void a(BattleSetting battleSetting) {
        l.d(battleSetting, "battleSetting");
        if (this.q != null || this.e == null || this.s == null || battleSetting.duration <= 0) {
            return;
        }
        com.bytedance.android.live.liveinteract.multianchor.ui.g gVar = this.e;
        if (gVar == null) {
            l.a();
        }
        com.bytedance.android.live.liveinteract.multianchor.pk.b bVar = this.s;
        if (bVar == null) {
            l.a();
        }
        this.q = new MultiAnchorPkWidget(gVar, bVar, false);
        enableSubWidgetManager();
        this.subWidgetManager.a(this.containerView, (Widget) ZeusTransformUtils.preCheckCast(this.q, Widget.class, "com.byted.broadcast.lite"), false);
    }

    private final void o() {
        com.bytedance.android.live.liveinteract.multianchor.ui.g gVar;
        com.bytedance.android.live.liveinteract.multianchor.pk.b bVar = this.s;
        if (bVar == null || (gVar = this.e) == null) {
            return;
        }
        this.r = new MultiPKLastResultWidget(bVar, this.d, gVar);
        enableSubWidgetManager();
        this.subWidgetManager.a((Widget) ZeusTransformUtils.preCheckCast(this.r, Widget.class, "com.byted.broadcast.lite"));
    }

    public final void h() {
        MultiAnchorLinkPresenter multiAnchorLinkPresenter = this.f5512a;
        if (multiAnchorLinkPresenter == null) {
            l.c("mPresenter");
        }
        if (multiAnchorLinkPresenter != null) {
            multiAnchorLinkPresenter.a();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.presenter.IMultiAnchorLinkView
    public void a(String str, String str2) {
        List<com.bytedance.android.live.liveinteract.multianchor.g.e> f2;
        this.n = true;
        AnchorLinkUserCenter anchorLinkUserCenter = this.d;
        if (anchorLinkUserCenter != null && (f2 = anchorLinkUserCenter.f()) != null) {
            Iterator<com.bytedance.android.live.liveinteract.multianchor.g.e> it = f2.iterator();
            while (it.hasNext()) {
                com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                l.b(eVar.a(), "anchorInfo.user");
                if (!l.a(r3.getId(), i().getOwnerUserId())) {
                    if (com.bytedance.android.live.linkpk.c.h().ad.contains(eVar.f5658c)) {
                        com.bytedance.android.live.linkpk.c.h().aA = true;
                    }
                    com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
                    com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.bj;
                    l.b(cVar, "LivePluginProperties.LIVE_INTERACT_PK_DURATION");
                    Object value = cVar.getValue();
                    l.b(value, "LivePluginProperties.LIV…NTERACT_PK_DURATION.value");
                    h.j = ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue();
                    com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
                    User a2 = eVar.a();
                    l.b(a2, "anchorInfo.user");
                    h2.e = a2.getId();
                    com.bytedance.android.live.linkpk.c.h().av = eVar.f5656a;
                    com.bytedance.android.live.linkpk.c.h().h = eVar.b();
                }
            }
        }
        com.bytedance.android.live.liveinteract.plantform.d.d j = j();
        if (j != null) {
            j.a(str2);
        }
        com.bytedance.android.live.liveinteract.plantform.d.d j2 = j();
        if (j2 != null) {
            j2.b(str);
        }
        g();
        com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
        if (s != null) {
            s.b(4);
        }
    }

    public void onLeaveSuccess() {
        String str;
        com.bytedance.ies.sdk.widgets.e b2;
        super.onLeaveSuccess();
        long currentTimeMillis = (System.currentTimeMillis() - this.i) / 1000;
        HashMap hashMap = new HashMap();
        i.b.a(this.dataCenter, 0L);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from", "connection_panel");
        if (com.bytedance.android.live.liveinteract.plantform.a.i.f.a() != null) {
            com.bytedance.android.live.liveinteract.plantform.a.i a2 = com.bytedance.android.live.liveinteract.plantform.a.i.f.a();
            if (a2 == null) {
                l.a();
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_connect_status", String.valueOf(a2.f().o()));
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(this.g));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_time", String.valueOf(currentTimeMillis));
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eC;
        l.b(cVar, "LivePluginProperties.ANC…PPORT_SEND_GIFT_TO_LINKER");
        Object value = cVar.getValue();
        l.b(value, "LivePluginProperties.ANC…SEND_GIFT_TO_LINKER.value");
        map.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("diamond", String.valueOf(com.bytedance.android.live.linkpk.c.h().bc));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("end_type", "disconnect");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invitee_list", this.h);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("end_reason", com.bytedance.android.live.linkpk.c.h().Z ? "active" : "passive");
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String str2 = com.bytedance.android.live.linkpk.c.h().aZ;
        if (str2 == null || (str = str2.toString()) == null) {
            str = "";
        }
        map2.put("to_user_id", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_anchor_cnt", String.valueOf(this.m));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_npk", this.q != null ? "1" : "0");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_cnt", "0");
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.multianchor.pk.b bVar = this.s;
        map3.put("pk_n_cnt", String.valueOf(bVar != null ? bVar.j() : 0));
        Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.multianchor.pk.b bVar2 = this.s;
        Integer num = (bVar2 == null || (b2 = bVar2.b()) == null) ? null : (Integer) ZeusTransformUtils.preCheckCast(b2.getValue(), Integer.class, "com.byted.broadcast.lite");
        map4.put("room_status", (num != null && num.intValue() == com.bytedance.android.live.liveinteract.multianchor.pk.j.a()) ? "connection" : "npk");
        com.bytedance.android.livesdk.log.h a3 = com.bytedance.android.livesdk.log.h.a();
        Map map5 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        l.b(h, "LinkCrossRoomDataHolder.inst()");
        a3.a("livesdk_connection_over", map5, new Object[]{h.k(), Room.class});
        m().g();
        Runnable runnable = this.k;
        if (runnable != null) {
            runnable.run();
        }
        this.k = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
    }

    public void a(String str, boolean z, String str2) {
        l.d(str, "interactId");
        if (com.bytedance.android.live.linkpk.c.h().ad.contains(str) && !z) {
            com.bytedance.android.live.linkpk.c.h().ad.remove(str);
        } else if (!com.bytedance.android.live.linkpk.c.h().ad.contains(str) && z) {
            com.bytedance.android.live.linkpk.c.h().ad.add(str);
        }
        com.bytedance.android.live.liveinteract.plantform.d.d j = j();
        if (j != null) {
            j.a(str, z);
        }
        if (z) {
            ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).mute(i().getId(), 7, str2, m().e()).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(e.f5518a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(f.f5519a, Consumer.class, "com.byted.broadcast.lite"));
        }
    }
}
