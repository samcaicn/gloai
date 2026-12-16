package com.bytedance.android.live.effect.cukaie;

import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;

/* compiled from: IBeautyPanelHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0017J\b\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\tH&J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/effect/cukaie/IBeautyPanelHelper;", "", "panelShowListener", "Lcom/bytedance/android/live/effect/cukaie/IBeautyPanelHelper$OnPanelShowListener;", "getPanelShowListener", "()Lcom/bytedance/android/live/effect/cukaie/IBeautyPanelHelper$OnPanelShowListener;", "setPanelShowListener", "(Lcom/bytedance/android/live/effect/cukaie/IBeautyPanelHelper$OnPanelShowListener;)V", "hide", "", "init", "activity", "Landroidx/fragment/app/FragmentActivity;", "isPreview", "", "release", "setLiveCamera", "camera", "Lcom/bytedance/android/live/effect/api/ILiveCamera;", "setStartLiveParamsListener", "listener", "Lcom/bytedance/android/live/effect/view/IEffectPreviewListener;", "showPanel", "OnPanelShowListener", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.e.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IBeautyPanelHelper {

    /* compiled from: IBeautyPanelHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/effect/cukaie/IBeautyPanelHelper$OnPanelShowListener;", "", "onDismiss", "", "onShow", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.e.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
    }

    void a();

    void a(FragmentActivity fragmentActivity);

    void a(a aVar);

    void a(boolean z);
}
