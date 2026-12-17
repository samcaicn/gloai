package com.bytedance.android.livesdk.gift.platform.business.toolbar;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: ToolbarGiftAnimationBehavior.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/toolbar/ToolbarGiftAnimationBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "isAnchor", "", "isScreenPortrait", "(ZZ)V", "disposable", "Lio/reactivex/disposables/Disposable;", "enabled", "()Z", "onClick", "", v.a, "Landroid/view/View;", "onLoad", "view", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "onUnload", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarGiftAnimationBehavior implements n.b {
    private boolean a = true;
    private Disposable b;
    private final boolean c;
    private final boolean d;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public ToolbarGiftAnimationBehavior(boolean z, boolean z2) {
        this.c = z;
        this.d = z2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        HorizontalPlayEvent horizontalPlayEvent;
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        c<Boolean> cVar = b.N;
        l.b(cVar, "LivePluginProperties.GIF…NIMATION_ENABLE_LANDSCAPE");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.GIF…ON_ENABLE_LANDSCAPE.value");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.a = booleanValue;
        if (booleanValue) {
            view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_gift_animation_enabled, "drawable", "ttlive_selector_action_btn_gift_animation_enabled"));
            horizontalPlayEvent = new HorizontalPlayEvent(4);
        } else {
            view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_gift_animation_disabled, "drawable", "ttlive_selector_action_btn_gift_animation_disabled"));
            horizontalPlayEvent = new HorizontalPlayEvent(3);
        }
        com.bytedance.android.livesdk.ak.a.a().a(horizontalPlayEvent);
        GiftLogUtils.a("是否开启礼物特效: " + this.a);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Integer valueOf;
        HorizontalPlayEvent horizontalPlayEvent;
        Integer valueOf2;
        if (this.a) {
            valueOf = Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_gift_animation_disabled, "drawable", "ttlive_selector_action_btn_gift_animation_disabled"));
            horizontalPlayEvent = new HorizontalPlayEvent(3);
            valueOf2 = Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_animation_disabled, "string", "ttlive_live_gift_animation_disabled"));
        } else {
            valueOf = Integer.valueOf(ZeusTransformUtils.mapRes(R.drawable.ttlive_selector_action_btn_gift_animation_enabled, "drawable", "ttlive_selector_action_btn_gift_animation_enabled"));
            horizontalPlayEvent = new HorizontalPlayEvent(4);
            valueOf2 = Integer.valueOf(ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_animation_enabled, "string", "ttlive_live_gift_animation_enabled"));
        }
        if (v != null) {
            v.setBackgroundResource(valueOf.intValue());
        }
        com.bytedance.android.livesdk.ak.a.a().a(horizontalPlayEvent);
        au.a(valueOf2.intValue());
        this.a = !this.a;
        GiftLogUtils.a("更新礼物特效开启状态，是否开启: " + this.a);
        c<Boolean> cVar = b.N;
        l.b(cVar, "LivePluginProperties.GIF…NIMATION_ENABLE_LANDSCAPE");
        cVar.setValue(Boolean.valueOf(this.a));
        h a = h.a();
        Object[] objArr = new Object[2];
        objArr[0] = Room.class;
        objArr[1] = new s().b("live").f("click").a(this.c ? "live_take_detail" : "live_detail");
        a.a("gift_hide", objArr);
        if (this.a) {
            return;
        }
        h a2 = h.a();
        Map a3 = ak.a(t.a("room_orientation", this.d ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE));
        Object[] objArr2 = new Object[2];
        objArr2[0] = Room.class;
        objArr2[1] = new s().b("live").f("click").a(this.c ? "live_take_detail" : "live_detail");
        a2.a("livesdk_gift_effects_close", a3, objArr2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        Disposable disposable;
        l.d(view, "view");
        l.d(aVar, "dataCenter");
        n.b.CC.$default$b(this, view, aVar);
        Disposable disposable2 = this.b;
        if (disposable2 == null || disposable2.isDisposed() || (disposable = this.b) == null) {
            return;
        }
        disposable.dispose();
    }
}
