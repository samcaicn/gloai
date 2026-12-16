package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view;

import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: AirdropGiftPanelWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0016J\u001f\u0010\u0011\u001a\u00020\f2\u0010\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\f2\u0010\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010\u0015J\b\u0010\u0017\u001a\u00020\fH\u0016J\b\u0010\u0018\u001a\u00020\fH\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/AirdropGiftPanelWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroid/view/View$OnClickListener;", "viewModelManager", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;)V", "bottomBarContainer", "Landroid/view/View;", "topOperationContainer", "topViewContainer", "Landroid/widget/FrameLayout;", "adaptLandscape", "", "getLayoutId", "", "onClick", v.a, "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "prepareChildWidget", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AirdropGiftPanelWidget extends LiveRecyclableWidget implements View.OnClickListener {
    public static final a a = new a(null);
    private View b;
    private View c;
    private FrameLayout d;
    private final com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i e;

    public AirdropGiftPanelWidget(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i iVar) {
        l.d(iVar, "viewModelManager");
        this.e = iVar;
    }

    /* compiled from: AirdropGiftPanelWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/AirdropGiftPanelWidget$Companion;", "", "()V", "LANDSCAPE_HEIGHT_BASELINE", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void a(Object[] objArr) {
        this.b = findViewById(ZeusTransformUtils.mapRes(R.id.top_operation_container, "id", "top_operation_container"));
        this.c = findViewById(ZeusTransformUtils.mapRes(R.id.bottom_bar_container, "id", "bottom_bar_container"));
        this.d = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.top_view_container, "id", "top_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        b();
        c();
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    public void a_() {
        this.e.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
    }

    private final void b() {
        Object b = this.dataCenter.b("data_is_portrait", true);
        l.b(b, "dataCenter.get(WidgetCon…t.DATA_IS_PORTRAIT, true)");
        if (((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        Object systemService = this.context.getSystemService("window");
        if (systemService == null) {
            throw new u("null cannot be cast to non-null type android.view.WindowManager");
        }
        WindowManager windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(systemService, WindowManager.class, "com.byted.broadcast.lite");
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        int i = 375 - point.y;
        View view = this.b;
        if (view != null && ZeusTransformUtils.instanceOf(view.getLayoutParams(), ConstraintLayout.LayoutParams.class)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height += i / 2;
            view.setLayoutParams(layoutParams);
        }
        View view2 = this.c;
        if (view2 == null || !ZeusTransformUtils.instanceOf(view2.getLayoutParams(), ConstraintLayout.LayoutParams.class)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        layoutParams2.height += i / 2;
        view2.setLayoutParams(layoutParams2);
    }

    private final void c() {
        enableSubWidgetManager();
        com.bytedance.ies.sdk.widgets.h hVar = this.subWidgetManager;
        hVar.a(ZeusTransformUtils.mapRes(R.id.gift_list_container, "id", "gift_list_container"), (Widget) ZeusTransformUtils.preCheckCast(new AirdropGiftListWidget(this.e), Widget.class, "com.byted.broadcast.lite"));
        hVar.a(ZeusTransformUtils.mapRes(R.id.top_operation_container, "id", "top_operation_container"), (Widget) ZeusTransformUtils.preCheckCast(new AirdropGiftTopWidget(this.e), Widget.class, "com.byted.broadcast.lite"));
        hVar.a(ZeusTransformUtils.mapRes(R.id.bottom_bar_container, "id", "bottom_bar_container"), (Widget) ZeusTransformUtils.preCheckCast(new AirdropGiftBottomWidget(this.e), Widget.class, "com.byted.broadcast.lite"));
        hVar.a(ZeusTransformUtils.mapRes(R.id.first_charge_tip_container, "id", "first_charge_tip_container"), (Widget) ZeusTransformUtils.preCheckCast(new LiveAirdropGiftFirstChargeWidget(this.e), Widget.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_airdrop_gift_panel_widget, "layout", "ttlive_airdrop_gift_panel_widget");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v == null || v.getId() != ZeusTransformUtils.mapRes(R.id.top_view_container, "id", "top_view_container")) {
            return;
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout == null || frameLayout.getFocusedChild() == null) {
            this.e.b(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(1, null));
            ab abVar = ab.a;
        }
    }
}
