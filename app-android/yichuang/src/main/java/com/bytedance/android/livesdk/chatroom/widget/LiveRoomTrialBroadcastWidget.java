package com.bytedance.android.livesdk.chatroom.widget;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveRoomTrialBroadcastWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u0000 (2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002()B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0003H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0016J\u0012\u0010\u001d\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0016J\u001f\u0010\u001e\u001a\u00020\u00112\u0010\u0010\u001f\u001a\f\u0012\u0006\b\u0001\u0012\u00020!\u0018\u00010 H\u0016¢\u0006\u0002\u0010\"J\u001f\u0010#\u001a\u00020\u00112\u0010\u0010\u001f\u001a\f\u0012\u0006\b\u0001\u0012\u00020!\u0018\u00010 H\u0016¢\u0006\u0002\u0010\"J\b\u0010$\u001a\u00020\u0011H\u0016J\u000e\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\bJ\b\u0010'\u001a\u00020\u0011H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomTrialBroadcastWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "mLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mTrialArrow", "Landroid/widget/ImageView;", "mTrialBroadcasting", "Landroid/widget/TextView;", "mTrialText", "mWholeView", "Landroid/view/View;", "changeAnimation", "", "json", "", "changeColor", "color", "", "changeStatus", "status", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomTrialBroadcastWidget$VerifyStatus;", "changeVisibility", "t", "getLayoutId", "onChanged", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "setRoom", "room", "trackVerifyEntranceClick", "Companion", "VerifyStatus", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRoomTrialBroadcastWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    public static final a a = new a(null);
    private TextView b;
    private TextView c;
    private ImageView d;
    private View e;
    private LottieAnimationView f;

    public void a_() {
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(Object[] objArr) {
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.trial_broadcast_text, "id", "trial_broadcast_text"));
        kotlin.jvm.internal.l.b(findViewById, "contentView.findViewById….id.trial_broadcast_text)");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        View findViewById2 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.trial_broadcasting, "id", "trial_broadcasting"));
        kotlin.jvm.internal.l.b(findViewById2, "contentView.findViewById(R.id.trial_broadcasting)");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.trial_broadcast_arrow, "id", "trial_broadcast_arrow"));
        kotlin.jvm.internal.l.b(findViewById3, "contentView.findViewById…id.trial_broadcast_arrow)");
        this.d = (ImageView) ZeusTransformUtils.preCheckCast(findViewById3, ImageView.class, "com.byted.broadcast.lite");
        View findViewById4 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.trial_broadcast_whole, "id", "trial_broadcast_whole"));
        kotlin.jvm.internal.l.b(findViewById4, "contentView.findViewById…id.trial_broadcast_whole)");
        this.e = findViewById4;
        View findViewById5 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.trial_broadcast_lv, "id", "trial_broadcast_lv"));
        kotlin.jvm.internal.l.b(findViewById5, "contentView.findViewById(R.id.trial_broadcast_lv)");
        this.f = (LottieAnimationView) ZeusTransformUtils.preCheckCast(findViewById5, LottieAnimationView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        this.dataCenter.b("data_keyboard_status", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).b("data_keyboard_status_douyin", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_module_live_room_trial_broadcast, "layout", "ttlive_module_live_room_trial_broadcast");
    }

    /* compiled from: LiveRoomTrialBroadcastWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomTrialBroadcastWidget$Companion;", "", "()V", "DEFAULT_SCHEMA", "", "getSchema", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (!isViewValid() || dVar == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.a(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        String a2 = dVar.a();
        int hashCode = a2.hashCode();
        if (hashCode != 294674590) {
            if (hashCode == 1060055221 && a2.equals("data_keyboard_status")) {
                b(dVar);
                return;
            }
            return;
        }
        if (a2.equals("data_keyboard_status_douyin")) {
            b(dVar);
        }
    }

    private final void b(com.bytedance.ies.sdk.widgets.d dVar) {
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite");
        if (bool != null) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), bool.booleanValue() ? 8 : 0);
        }
    }
}
