package com.bytedance.android.live.liveinteract.multianchor.transfer;

import android.view.View;
import com.bytedance.android.live.liveinteract.multianchor.IMultiPlayerProxy;
import com.bytedance.android.live.liveinteract.multianchor.StreamTransferParam;
import com.bytedance.android.live.liveinteract.multianchor.data.CorePlayerLayoutData;
import com.bytedance.android.live.liveinteract.multianchor.utils.g;
import com.bytedance.android.live.liveinteract.utils.MultiFeedUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MultiPlayerProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\u0018\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0005H\u0002R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/transfer/MultiPlayerProxy;", "Lcom/bytedance/android/live/liveinteract/multianchor/IMultiPlayerProxy;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "isPreview", "", "smoothEnter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;ZLjava/lang/Boolean;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "inEffect", "()Z", "multiHandler", "Lcom/bytedance/android/live/liveinteract/multianchor/transfer/MultiPlayerHandler;", "getSmoothEnter", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "adjustStream", "", "transferParam", "Lcom/bytedance/android/live/liveinteract/multianchor/StreamTransferParam;", "getCoreLayout", "Lcom/bytedance/android/live/liveinteract/multianchor/data/CorePlayerLayoutData;", "reset", "playerView", "Landroid/view/View;", "support", "liveMode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "isPortrait", "updateBackground", "multiTrans", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.i.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MultiPlayerProxy implements IMultiPlayerProxy {

    /* renamed from: a, reason: collision with root package name */
    private final MultiPlayerHandler f5704a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5705b;

    /* renamed from: c, reason: collision with root package name */
    private final a f5706c;
    private final boolean d;
    private final Boolean e;

    public MultiPlayerProxy(a aVar, boolean z, Boolean bool) {
        this.f5706c = aVar;
        this.d = z;
        this.e = bool;
        this.f5704a = new MultiPlayerHandler(z, bool);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.IMultiPlayerProxy
    public void a(StreamTransferParam streamTransferParam) {
        l.d(streamTransferParam, "transferParam");
        View playerView = streamTransferParam.getPlayerView();
        if (ZeusTransformUtils.instanceOf(playerView, AbsLivePlayerView.class) && g.b(streamTransferParam.getSeiRaw()) >= 2) {
            this.f5704a.a(streamTransferParam);
            a(playerView, true);
            a aVar = this.f5706c;
            if (aVar != null) {
                aVar.a("multi_anchor_sei_update", "");
            }
            this.f5705b = true;
        }
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.IMultiPlayerProxy
    public CorePlayerLayoutData a() {
        return this.f5704a.getF();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.IMultiPlayerProxy
    public boolean a(LiveMode liveMode, boolean z) {
        l.d(liveMode, "liveMode");
        return this.f5704a.a(liveMode, z);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.IMultiPlayerProxy
    /* renamed from: b, reason: from getter */
    public boolean getF5705b() {
        return this.f5705b;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.IMultiPlayerProxy
    public void a(View view) {
        l.d(view, "playerView");
        if (ZeusTransformUtils.instanceOf(view, AbsLivePlayerView.class) && this.f5705b) {
            this.f5704a.b();
            a(view, false);
            a aVar = this.f5706c;
            if (aVar != null) {
                aVar.a("multi_anchor_sei_close", "");
            }
            this.f5705b = false;
        }
    }

    private final void a(View view, boolean z) {
        if (ZeusTransformUtils.instanceOf(view, AbsLivePlayerView.class)) {
            CorePlayerLayoutData f = this.f5704a.getF();
            if (z && f != null) {
                MultiFeedUtils.f4466a.a((AbsLivePlayerView) ZeusTransformUtils.preCheckCast(view, AbsLivePlayerView.class, "com.byted.broadcast.lite"), f);
            } else {
                MultiFeedUtils.f4466a.a((AbsLivePlayerView) ZeusTransformUtils.preCheckCast(view, AbsLivePlayerView.class, "com.byted.broadcast.lite"));
            }
        }
    }
}
