package com.bytedance.android.livesdk.gift.platform.business;

import android.content.Context;
import android.view.LayoutInflater;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.PanelTopViewController;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: NoOpPlugin.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0016J\u0016\u0010\u0015\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\u0016\u0010\u0019\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0005H\u0016J\u0016\u0010!\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0016J\u0016\u0010\"\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0016J&\u0010#\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010%H\u0016J\u0012\u0010&\u001a\u00020\u00132\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u000e\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010*H\u0016¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/NoOpGiftPlugin;", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftPlugin;", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftDialogInterceptor;", "()V", "filterGift", "", "page", "Lcom/bytedance/android/livesdk/gift/model/GiftPage;", "getPluginGiftViewHolder", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/BaseLiveGiftViewHolder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "layoutInflater", "Landroid/view/LayoutInflater;", "getPluginView", "Lcom/bytedance/android/livesdk/gift/platform/core/GiftPluginView;", "getWrappedGiftPanel", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "needSendGiftAsync", "", "panel", "onComboFinish", "onDestroy", "onGiftPanelHide", "onGiftPanelShow", "onGiftSelected", "onGiftSendSucceed", "result", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "onGiftWidgetLoad", "context", "Landroid/content/Context;", "onGiftWidgetUnload", "onGroupSelected", "onSendGift", "onSendGiftAsync", "callback", "Lcom/bytedance/android/live/core/utils/functional/Consumer;", "onToUserChanged", "toUser", "Lcom/bytedance/android/live/base/model/user/User;", "provideTopViewController", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopViewController;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NoOpGiftPlugin implements IGiftDialogInterceptor, IGiftPlugin {
    public static final NoOpGiftPlugin a = new NoOpGiftPlugin();

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a(com.bytedance.android.livesdk.gift.model.c cVar) {
        l.d(cVar, "gift");
        return null;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a(LayoutInflater layoutInflater) {
        l.d(layoutInflater, "layoutInflater");
        return null;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public void a(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public void a(GiftPage giftPage) {
        l.d(giftPage, "page");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a(User user) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a(com.bytedance.android.livesdk.gift.model.j jVar) {
        l.d(jVar, "result");
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public com.bytedance.android.livesdk.gift.platform.core.d b() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public PanelTopViewController<?> c() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean c(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public void d() {
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean d(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean e(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public void h() {
    }

    private NoOpGiftPlugin() {
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, com.bytedance.android.live.core.utils.a.a<Boolean> aVar) {
        com.bytedance.android.live.core.utils.a.a aVar2 = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        if (aVar2 != null) {
            aVar2.accept(false);
        }
    }
}
