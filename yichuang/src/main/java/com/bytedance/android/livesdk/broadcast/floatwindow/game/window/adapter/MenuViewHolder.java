package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.broadcast.dialog.BaseGameBroadcastDialog;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.adapter.MenuItemType;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveGameControlMenuListAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/MenuViewHolder;", "Lcom/bytedance/android/livesdk/widget/recyclerview/LiveOuterRecyclerView$ViewHolder;", "controlMenu", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/widget/ControlButton;", "(Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/widget/ControlButton;)V", "menuItem", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/FloatWindowMenuItem;", "bindMenuViewItem", "", "floatWindowMenuItem", "menuBtnClickListener", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/adapter/OnMenuBtnListener;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MenuViewHolder extends LiveOuterRecyclerView.v {
    private FloatWindowMenuItem q;
    private final com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a r;

    /* compiled from: BaseGameBroadcastDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/broadcast/dialog/BaseGameBroadcastDialog$Companion$throttleClick$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<Object> {
        final /* synthetic */ View a;
        final /* synthetic */ MenuViewHolder b;
        final /* synthetic */ OnMenuBtnListener c;
        final /* synthetic */ MenuItemType d;

        public a(View view, MenuViewHolder menuViewHolder, OnMenuBtnListener onMenuBtnListener, MenuItemType menuItemType) {
            OnMenuBtnListener onMenuBtnListener2 = (OnMenuBtnListener) ZeusTransformUtils.wrapperContextForParams(onMenuBtnListener, OnMenuBtnListener.class, "com.byted.broadcast.lite");
            this.a = view;
            this.b = menuViewHolder;
            this.c = onMenuBtnListener2;
            this.d = menuItemType;
        }

        public final void accept(Object obj) {
            boolean a = this.b.r.a();
            if (this.c.b(this.d, a)) {
                this.b.r.setChecked(!a);
                FloatWindowMenuItem floatWindowMenuItem = this.b.q;
                if (floatWindowMenuItem != null) {
                    floatWindowMenuItem.a(!a);
                }
            }
            this.d.a(false);
            this.b.r.a(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuViewHolder(com.bytedance.android.livesdk.broadcast.floatwindow.game.window.d.a aVar) {
        super((View) ZeusTransformUtils.preCheckCast(aVar, View.class, "com.byted.broadcast.lite"));
        l.d(aVar, "controlMenu");
        this.r = aVar;
    }

    public final void a(FloatWindowMenuItem floatWindowMenuItem, OnMenuBtnListener onMenuBtnListener) {
        OnMenuBtnListener onMenuBtnListener2 = (OnMenuBtnListener) ZeusTransformUtils.wrapperContextForParams(onMenuBtnListener, OnMenuBtnListener.class, "com.byted.broadcast.lite");
        l.d(floatWindowMenuItem, "floatWindowMenuItem");
        l.d(onMenuBtnListener2, "menuBtnClickListener");
        MenuItemType a2 = floatWindowMenuItem.getA();
        FloatWindowMenuItem floatWindowMenuItem2 = this.q;
        MenuItemType a3 = floatWindowMenuItem2 != null ? floatWindowMenuItem2.getA() : null;
        this.q = floatWindowMenuItem;
        if (a3 == a2) {
            this.r.setChecked(floatWindowMenuItem.getB());
            return;
        }
        this.r.a(a2.getC(), a2.getE(), ZeusTransformUtils.mapRes(R.color.ttlive_game_control_btn_color, "color", "ttlive_game_control_btn_color"), ZeusTransformUtils.mapRes(R.color.ttlive_game_control_btn_color, "color", "ttlive_game_control_btn_color"), a2.getD(), a2.getF(), floatWindowMenuItem.getB());
        this.r.setVisibility(0);
        this.r.setDescVisibility(0);
        this.r.a(a2.getA());
        BaseGameBroadcastDialog.a aVar = BaseGameBroadcastDialog.a;
        View view = (View) ZeusTransformUtils.preCheckCast(this.r, View.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.rxutils.a.a.a(view).throttleFirst(500, TimeUnit.MILLISECONDS).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(view, this, onMenuBtnListener2, a2), Consumer.class, "com.byted.broadcast.lite"));
        if (a2 == MenuItemType.c.a) {
            MenuItemType.c.a.a(this.r);
        }
    }
}
