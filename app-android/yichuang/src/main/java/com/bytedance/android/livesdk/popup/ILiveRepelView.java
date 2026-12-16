package com.bytedance.android.livesdk.popup;

import com.bytedance.android.livesdk.popup.ILiveRepelView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ILiveRepelView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\u00020\u0002:\u0001\u001fJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\b\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u0004H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00028\u0000H\u0002J\u0012\u0010\u001d\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u001e\u001a\u00020\u0010H\u0016R\u0018\u0010\u0003\u001a\u00020\u0004X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR&\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/popup/ILiveRepelView;", "T", "", "isRepelViewShowing", "", "()Z", "setRepelViewShowing", "(Z)V", "listener", "Lcom/bytedance/android/livesdk/popup/ILiveRepelView$OnDismissListener;", "getListener", "()Lcom/bytedance/android/livesdk/popup/ILiveRepelView$OnDismissListener;", "setListener", "(Lcom/bytedance/android/livesdk/popup/ILiveRepelView$OnDismissListener;)V", "showPopup", "Lkotlin/Function1;", "", "getShowPopup", "()Lkotlin/jvm/functions/Function1;", "setShowPopup", "(Lkotlin/jvm/functions/Function1;)V", "autoDismissDuration", "", "dismiss", "getRegion", "", "isCoexist", "isHighPriorityType", "self", "setDismissRepelViewListener", "show", "OnDismissListener", "liveui_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.popup.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveRepelView<T extends ILiveRepelView<T>> {

    /* compiled from: ILiveRepelView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/popup/ILiveRepelView$OnDismissListener;", "", "onDismiss", "", "view", "Lcom/bytedance/android/livesdk/popup/ILiveRepelView;", "liveui_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.popup.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(ILiveRepelView<?> iLiveRepelView);
    }

    b a();

    void a(boolean z);

    /* compiled from: ILiveRepelView.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.popup.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        public static <T extends ILiveRepelView<T>> void a(ILiveRepelView<T> iLiveRepelView) {
            ILiveRepelView<?> iLiveRepelView2 = (ILiveRepelView) ZeusTransformUtils.wrapperContextForParams(iLiveRepelView, ILiveRepelView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            b a = iLiveRepelView2.a();
            if (a != null) {
                a.a(iLiveRepelView2);
            }
            iLiveRepelView2.a(false);
        }
    }
}
