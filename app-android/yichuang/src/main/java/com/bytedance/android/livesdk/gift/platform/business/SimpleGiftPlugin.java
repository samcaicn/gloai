package com.bytedance.android.livesdk.gift.platform.business;

import android.content.Context;
import android.view.LayoutInflater;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.topview.PanelTopViewController;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SimpleGiftPlugin.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096\u0001J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0004J\u001d\u0010\u0011\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0096\u0001J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0001J\u0017\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0096\u0001J\u0017\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0096\u0001J\u0017\u0010\u001e\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0096\u0001J\b\u0010\u001f\u001a\u00020\rH\u0017J\t\u0010 \u001a\u00020\u001cH\u0096\u0001J\t\u0010!\u001a\u00020\rH\u0096\u0001J\u0017\u0010\"\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0096\u0001J\u0011\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020%H\u0096\u0001J\u0011\u0010&\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0096\u0001J\t\u0010'\u001a\u00020\rH\u0096\u0001J\u0017\u0010(\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0096\u0001J\u0017\u0010)\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0096\u0001J'\u0010*\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00132\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010,H\u0096\u0001J\u0013\u0010-\u001a\u00020\u001c2\b\u0010.\u001a\u0004\u0018\u00010/H\u0096\u0001J\u000f\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u000101H\u0096\u0001R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/SimpleGiftPlugin;", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftPlugin;", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftDialogInterceptor;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "context", "Landroid/content/Context;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Landroid/content/Context;)V", "contextRef", "Ljava/lang/ref/WeakReference;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "filterGift", "", "page", "Lcom/bytedance/android/livesdk/gift/model/GiftPage;", "getContext", "getPluginGiftViewHolder", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/BaseLiveGiftViewHolder;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "layoutInflater", "Landroid/view/LayoutInflater;", "getPluginView", "Lcom/bytedance/android/livesdk/gift/platform/core/GiftPluginView;", "getWrappedGiftPanel", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "needSendGiftAsync", "", "panel", "onComboFinish", "onDestroy", "onGiftPanelHide", "onGiftPanelShow", "onGiftSelected", "onGiftSendSucceed", "result", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "onGiftWidgetLoad", "onGiftWidgetUnload", "onGroupSelected", "onSendGift", "onSendGiftAsync", "callback", "Lcom/bytedance/android/live/core/utils/functional/Consumer;", "onToUserChanged", "toUser", "Lcom/bytedance/android/live/base/model/user/User;", "provideTopViewController", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/topview/PanelTopViewController;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class SimpleGiftPlugin implements IGiftDialogInterceptor, IGiftPlugin {
    private final WeakReference<Context> a;
    private final com.bytedance.ies.sdk.widgets.a b;
    private final /* synthetic */ NoOpGiftPlugin c;
    private final /* synthetic */ NoOpGiftPlugin d;

    public com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> a(com.bytedance.android.livesdk.gift.model.c cVar) {
        l.d(cVar, "gift");
        return this.c.a(cVar);
    }

    public com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> a(LayoutInflater layoutInflater) {
        l.d(layoutInflater, "layoutInflater");
        return this.c.a(layoutInflater);
    }

    public void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.c.a(context2);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin
    public void a(GiftPage giftPage) {
        l.d(giftPage, "page");
        this.c.a(giftPage);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar, com.bytedance.android.live.core.utils.a.a<Boolean> aVar) {
        this.d.a(bVar, (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a() {
        return this.d.a();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a(User user) {
        return this.d.a(user);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a(com.bytedance.android.livesdk.gift.model.j jVar) {
        l.d(jVar, "result");
        return this.d.a(jVar);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        return this.d.a(bVar);
    }

    public com.bytedance.android.livesdk.gift.platform.core.d b() {
        return this.c.b();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        return this.d.b(bVar);
    }

    public PanelTopViewController<?> c() {
        return this.c.c();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean c(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        return this.d.c(bVar);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean d(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        return this.d.d(bVar);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public boolean e(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        return this.d.e(bVar);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor
    public void h() {
        this.d.h();
    }

    public SimpleGiftPlugin(com.bytedance.ies.sdk.widgets.a aVar, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(aVar, "dataCenter");
        l.d(context2, "context");
        this.c = NoOpGiftPlugin.a;
        this.d = NoOpGiftPlugin.a;
        this.b = aVar;
        this.a = new WeakReference<>(context2);
    }

    /* renamed from: i, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getB() {
        return this.b;
    }

    public final Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(this.a.get(), Context.class, "com.byted.broadcast.lite");
    }

    public void d() {
        this.a.clear();
    }
}
