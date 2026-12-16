package com.bytedance.android.livesdk.chatroom.viewmodule;

import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.aj;
import com.bytedance.android.livesdk.chatroom.widget.RoomWidget;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ToolbarButtonSortWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0002J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0006\u0010\u000e\u001a\u00020\bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/ToolbarButtonSortWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/RoomWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "mToolbarUserFirstRechargeBehavior", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/ToolbarUserFirstRechargeBehavior;", "onChanged", "", "t", "onCreate", "replaceFirstChargeIcon", "firstChargeCheck", "Lcom/bytedance/android/livesdkapi/depend/model/FirstChargeCheck;", "update", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarButtonSortWidget extends RoomWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private aj a;

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void onCreate() {
        super.onCreate();
        this.dataCenter.a("cmd_douyin_commerce_ready", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("data_link_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("data_live_mini_app_show", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("cmd_commerce_ad_show", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("show_user_first_charge_icon", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("show_cash_exchange_icon", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        update();
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        update();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void update() {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.ToolbarButtonSortWidget.update():void");
    }

    private final void a() {
        FirstChargeCheck firstChargeCheck;
        if (this.dataCenter != null) {
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_has_air_drop_gift", false), Boolean.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(bool, "hasAirDrop");
            if (bool.booleanValue() || (firstChargeCheck = (FirstChargeCheck) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_first_charge_in_room"), FirstChargeCheck.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            a(firstChargeCheck);
        }
    }

    private final void a(FirstChargeCheck firstChargeCheck) {
        if (firstChargeCheck == null || !firstChargeCheck.isFirstCharge()) {
            return;
        }
        ak a = al.a();
        kotlin.jvm.internal.l.b(a, "ToolbarManagerProvider.unfolded()");
        a.a(ToolbarButton.FAST_GIFT, 8);
        if (this.a == null) {
            this.a = new aj(this.context, this.dataCenter);
            ToolbarButton toolbarButton = ToolbarButton.USER_FIRST_RECHARGE;
            aj ajVar = this.a;
            if (ajVar == null) {
                kotlin.jvm.internal.l.a();
            }
            a.a(toolbarButton, (n.b) ZeusTransformUtils.preCheckCast(ajVar, n.b.class, "com.byted.broadcast.lite"));
            return;
        }
        a.a(ToolbarButton.USER_FIRST_RECHARGE, 0);
    }
}
