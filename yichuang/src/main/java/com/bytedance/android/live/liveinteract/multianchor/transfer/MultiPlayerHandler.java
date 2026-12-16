package com.bytedance.android.live.liveinteract.multianchor.transfer;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.multianchor.StreamTransferParam;
import com.bytedance.android.live.liveinteract.multianchor.data.CorePlayerLayoutData;
import com.bytedance.android.live.liveinteract.multianchor.data.PlayerLayoutData;
import com.bytedance.android.live.liveinteract.multianchor.data.TransferParam;
import com.bytedance.android.live.liveinteract.multianchor.transfer.impl.Transfer4FoldFull;
import com.bytedance.android.live.liveinteract.multianchor.transfer.impl.Transfer4Mobile;
import com.bytedance.android.live.liveinteract.multianchor.transfer.impl.Transfer4PadH;
import com.bytedance.android.live.liveinteract.multianchor.transfer.impl.Transfer4PadV;
import com.bytedance.android.live.liveinteract.multianchor.utils.DeviceType;
import com.bytedance.android.live.liveinteract.multianchor.utils.NewLayoutSupport;
import com.bytedance.android.live.liveinteract.multianchor.utils.PreviewHelper;
import com.bytedance.android.live.liveinteract.multianchor.utils.h;
import com.bytedance.android.live.liveinteract.multianchor.utils.i;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.bytedance.android.livesdkapi.model.StrictMeasureData;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MultiPlayerHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001aH\u0002J\u0006\u0010\u001f\u001a\u00020\u0016J\u0016\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0003J\b\u0010$\u001a\u00020\u0016H\u0002J\u0018\u0010%\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001aH\u0002J\u0018\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001aH\u0002J\u0018\u0010%\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/transfer/MultiPlayerHandler;", "", "isPreview", "", "smoothEnter", "(ZLjava/lang/Boolean;)V", "coreLayout", "Lcom/bytedance/android/live/liveinteract/multianchor/data/CorePlayerLayoutData;", "()Z", "previewLayoutHelper", "Lcom/bytedance/android/live/liveinteract/multianchor/utils/PreviewHelper;", "getSmoothEnter", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "switchDispose", "Lio/reactivex/disposables/Disposable;", "transfer4FoldFull", "Lcom/bytedance/android/live/liveinteract/multianchor/transfer/Transfer;", "transfer4Mobile", "transfer4PadH", "transfer4PadV", "adjustStream", "", "transferParam", "Lcom/bytedance/android/live/liveinteract/multianchor/StreamTransferParam;", "params", "Lcom/bytedance/android/live/liveinteract/multianchor/transfer/StreamTransferParamValid;", "getCoreLayout", "getTransfer", "layoutAsPreview", "param", "reset", "support", "liveMode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "isPortrait", "switchToPortrait", "updateLayout", "transfer", "playerView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "layoutData", "Lcom/bytedance/android/live/liveinteract/multianchor/data/PlayerLayoutData;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.i.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MultiPlayerHandler {

    /* renamed from: a, reason: collision with root package name */
    private final Transfer f5693a = (Transfer) ZeusTransformUtils.preCheckCast(new Transfer4Mobile(), Transfer.class, "com.byted.broadcast.lite");

    /* renamed from: b, reason: collision with root package name */
    private final Transfer f5694b = (Transfer) ZeusTransformUtils.preCheckCast(new Transfer4FoldFull(), Transfer.class, "com.byted.broadcast.lite");

    /* renamed from: c, reason: collision with root package name */
    private final Transfer f5695c = (Transfer) ZeusTransformUtils.preCheckCast(new Transfer4PadV(), Transfer.class, "com.byted.broadcast.lite");
    private final Transfer d = (Transfer) ZeusTransformUtils.preCheckCast(new Transfer4PadH(), Transfer.class, "com.byted.broadcast.lite");
    private final PreviewHelper e = new PreviewHelper();
    private CorePlayerLayoutData f;
    private Disposable g;
    private final boolean h;
    private final Boolean i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiPlayerHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.i.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements Consumer<Integer> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f5698a = new a();

        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            com.bytedance.android.livesdk.ak.a.a().a(new HorizontalPlayEvent(1));
        }
    }

    public MultiPlayerHandler(boolean z, Boolean bool) {
        this.h = z;
        this.i = bool;
    }

    public final void a(StreamTransferParam streamTransferParam) {
        l.d(streamTransferParam, "transferParam");
        View playerView = streamTransferParam.getPlayerView();
        if (!ZeusTransformUtils.instanceOf(playerView, AbsLivePlayerView.class)) {
            playerView = null;
        }
        AbsLivePlayerView absLivePlayerView = (AbsLivePlayerView) ZeusTransformUtils.preCheckCast(playerView, AbsLivePlayerView.class, "com.byted.broadcast.lite");
        if (absLivePlayerView == null || streamTransferParam.getContainerWidth() == 0 || streamTransferParam.getContainerHeight() == 0) {
            return;
        }
        a(new StreamTransferParamValid(streamTransferParam.getContainerWidth(), streamTransferParam.getContainerHeight(), streamTransferParam.getIsFullScreen(), absLivePlayerView, streamTransferParam.getIsPortrait(), streamTransferParam.getLiveMode(), streamTransferParam.getSeiRaw(), streamTransferParam.getStatusBarOption(), streamTransferParam.getComponentsOption()));
    }

    /* renamed from: a, reason: from getter */
    public final CorePlayerLayoutData getF() {
        return this.f;
    }

    private final void a(StreamTransferParamValid streamTransferParamValid) {
        Transfer c2 = c(streamTransferParamValid);
        if (c2 != null) {
            if (!streamTransferParamValid.getIsPortrait() && !c2.a() && !this.h) {
                b(streamTransferParamValid);
                c();
            } else {
                a(c2, streamTransferParamValid);
            }
        }
    }

    private final void a(Transfer transfer, StreamTransferParamValid streamTransferParamValid) {
        CorePlayerLayoutData a2 = ((Transfer) ZeusTransformUtils.wrapperContextForParams(transfer, Transfer.class, "com.byted.broadcast.lite")).a(new TransferParam(streamTransferParamValid.getContainerWidth(), streamTransferParamValid.getContainerHeight(), streamTransferParamValid.getIsFullScreen(), streamTransferParamValid.getSei(), streamTransferParamValid.getStatusBarOption(), streamTransferParamValid.getComponentsOption()), this.h, this.i);
        if (a2 != null) {
            a(a2, streamTransferParamValid);
        }
    }

    private final void a(CorePlayerLayoutData corePlayerLayoutData, StreamTransferParamValid streamTransferParamValid) {
        this.f = corePlayerLayoutData;
        PlayerLayoutData a2 = corePlayerLayoutData.a(streamTransferParamValid.getSei());
        if (a2 != null) {
            a(streamTransferParamValid.getPlayerView(), a2);
        }
    }

    private final void b(StreamTransferParamValid streamTransferParamValid) {
        CorePlayerLayoutData a2 = this.e.a(new TransferParam(streamTransferParamValid.getContainerWidth(), streamTransferParamValid.getContainerHeight(), streamTransferParamValid.getIsFullScreen(), streamTransferParamValid.getSei(), streamTransferParamValid.getStatusBarOption(), streamTransferParamValid.getComponentsOption()));
        if (a2 != null) {
            a(a2, streamTransferParamValid);
        }
    }

    private final void c() {
        Disposable disposable = this.g;
        if (disposable == null || disposable.isDisposed()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_landscape_crossroom_switch_tip, "string", "ttlive_interact_landscape_crossroom_switch_tip"));
            this.g = Observable.just(1).delay(2L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(a.f5698a, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(AbsLivePlayerView absLivePlayerView, PlayerLayoutData playerLayoutData) {
        absLivePlayerView.getRenderView().setScaleType(4);
        absLivePlayerView.getRenderView().setStrictMeasureData(new StrictMeasureData(playerLayoutData.getWidth(), playerLayoutData.getHeight()));
        ViewGroup.LayoutParams layoutParams = absLivePlayerView.getRenderView().getLayoutParams();
        if (!ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
            layoutParams = null;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        if (layoutParams2 != null) {
            layoutParams2.width = playerLayoutData.getWidth();
            layoutParams2.height = playerLayoutData.getHeight();
            layoutParams2.gravity = playerLayoutData.getGravity();
            layoutParams2.topMargin = playerLayoutData.getTopMargin();
            layoutParams2.leftMargin = playerLayoutData.getLeftMargin();
            absLivePlayerView.getRenderView().setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
    }

    private final Transfer c(StreamTransferParamValid streamTransferParamValid) {
        DeviceType a2 = i.a();
        if (!NewLayoutSupport.f5716a.a(h.a(streamTransferParamValid.getLiveMode()), a2, streamTransferParamValid.getIsPortrait())) {
            return null;
        }
        if (a2 == DeviceType.NORMAL_MOBILE) {
            return this.f5693a;
        }
        if (a2 == DeviceType.FOLD_FULL) {
            return this.f5694b;
        }
        if (a2 == DeviceType.PAD && streamTransferParamValid.getIsPortrait()) {
            return this.f5695c;
        }
        if (a2 != DeviceType.PAD || streamTransferParamValid.getIsPortrait()) {
            return null;
        }
        return this.d;
    }

    public final boolean a(LiveMode liveMode, boolean z) {
        l.d(liveMode, "liveMode");
        return NewLayoutSupport.f5716a.a(h.a(liveMode), i.a(), z);
    }

    public final void b() {
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
    }
}
