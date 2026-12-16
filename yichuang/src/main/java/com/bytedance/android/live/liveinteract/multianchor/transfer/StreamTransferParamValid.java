package com.bytedance.android.live.liveinteract.multianchor.transfer;

import com.bytedance.android.live.liveinteract.multianchor.ComponentsOption;
import com.bytedance.android.live.liveinteract.multianchor.StatusBarOption;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MultiPlayerHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0011HÆ\u0003Je\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010+\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\rHÖ\u0001R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/transfer/StreamTransferParamValid;", "", "containerWidth", "", "containerHeight", "isFullScreen", "", "playerView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "isPortrait", "liveMode", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "sei", "", "statusBarOption", "Lcom/bytedance/android/live/liveinteract/multianchor/StatusBarOption;", "componentsOption", "Lcom/bytedance/android/live/liveinteract/multianchor/ComponentsOption;", "(IIZLcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;ZLcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;Ljava/lang/String;Lcom/bytedance/android/live/liveinteract/multianchor/StatusBarOption;Lcom/bytedance/android/live/liveinteract/multianchor/ComponentsOption;)V", "getComponentsOption", "()Lcom/bytedance/android/live/liveinteract/multianchor/ComponentsOption;", "getContainerHeight", "()I", "getContainerWidth", "()Z", "getLiveMode", "()Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "getPlayerView", "()Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "getSei", "()Ljava/lang/String;", "getStatusBarOption", "()Lcom/bytedance/android/live/liveinteract/multianchor/StatusBarOption;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.i.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class StreamTransferParamValid {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final int containerWidth;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final int containerHeight;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final boolean isFullScreen;

    /* renamed from: d, reason: from toString */
    private final AbsLivePlayerView playerView;

    /* renamed from: e, reason: from toString */
    private final boolean isPortrait;

    /* renamed from: f, reason: from toString */
    private final LiveMode liveMode;

    /* renamed from: g, reason: from toString */
    private final String sei;

    /* renamed from: h, reason: from toString */
    private final StatusBarOption statusBarOption;

    /* renamed from: i, reason: from toString */
    private final ComponentsOption componentsOption;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, StreamTransferParamValid.class)) {
            return false;
        }
        StreamTransferParamValid streamTransferParamValid = (StreamTransferParamValid) ZeusTransformUtils.preCheckCast(other, StreamTransferParamValid.class, "com.byted.broadcast.lite");
        return this.containerWidth == streamTransferParamValid.containerWidth && this.containerHeight == streamTransferParamValid.containerHeight && this.isFullScreen == streamTransferParamValid.isFullScreen && l.a(this.playerView, streamTransferParamValid.playerView) && this.isPortrait == streamTransferParamValid.isPortrait && l.a(this.liveMode, streamTransferParamValid.liveMode) && l.a(this.sei, streamTransferParamValid.sei) && l.a(this.statusBarOption, streamTransferParamValid.statusBarOption) && l.a(this.componentsOption, streamTransferParamValid.componentsOption);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = ((this.containerWidth * 31) + this.containerHeight) * 31;
        boolean z = this.isFullScreen;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        AbsLivePlayerView absLivePlayerView = this.playerView;
        int hashCode = (i3 + (absLivePlayerView != null ? absLivePlayerView.hashCode() : 0)) * 31;
        boolean z2 = this.isPortrait;
        int i4 = (hashCode + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        LiveMode liveMode = this.liveMode;
        int hashCode2 = (i4 + (liveMode != null ? liveMode.hashCode() : 0)) * 31;
        String str = this.sei;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        StatusBarOption statusBarOption = this.statusBarOption;
        int hashCode4 = (hashCode3 + (statusBarOption != null ? statusBarOption.hashCode() : 0)) * 31;
        ComponentsOption componentsOption = this.componentsOption;
        return hashCode4 + (componentsOption != null ? componentsOption.hashCode() : 0);
    }

    public String toString() {
        return "StreamTransferParamValid(containerWidth=" + this.containerWidth + ", containerHeight=" + this.containerHeight + ", isFullScreen=" + this.isFullScreen + ", playerView=" + this.playerView + ", isPortrait=" + this.isPortrait + ", liveMode=" + this.liveMode + ", sei=" + this.sei + ", statusBarOption=" + this.statusBarOption + ", componentsOption=" + this.componentsOption + ")";
    }

    public StreamTransferParamValid(int i, int i2, boolean z, AbsLivePlayerView absLivePlayerView, boolean z2, LiveMode liveMode, String str, StatusBarOption statusBarOption, ComponentsOption componentsOption) {
        l.d(absLivePlayerView, "playerView");
        l.d(liveMode, "liveMode");
        l.d(str, "sei");
        l.d(statusBarOption, "statusBarOption");
        this.containerWidth = i;
        this.containerHeight = i2;
        this.isFullScreen = z;
        this.playerView = absLivePlayerView;
        this.isPortrait = z2;
        this.liveMode = liveMode;
        this.sei = str;
        this.statusBarOption = statusBarOption;
        this.componentsOption = componentsOption;
    }

    /* renamed from: a, reason: from getter */
    public final int getContainerWidth() {
        return this.containerWidth;
    }

    /* renamed from: b, reason: from getter */
    public final int getContainerHeight() {
        return this.containerHeight;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsFullScreen() {
        return this.isFullScreen;
    }

    /* renamed from: d, reason: from getter */
    public final AbsLivePlayerView getPlayerView() {
        return this.playerView;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsPortrait() {
        return this.isPortrait;
    }

    /* renamed from: f, reason: from getter */
    public final LiveMode getLiveMode() {
        return this.liveMode;
    }

    /* renamed from: g, reason: from getter */
    public final String getSei() {
        return this.sei;
    }

    /* renamed from: h, reason: from getter */
    public final StatusBarOption getStatusBarOption() {
        return this.statusBarOption;
    }

    /* renamed from: i, reason: from getter */
    public final ComponentsOption getComponentsOption() {
        return this.componentsOption;
    }
}
