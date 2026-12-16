package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.ui.al;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.model.LiveShowSyncDouyinConfig;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: LiveSettingPermissionView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\"\u0010j\u001a\u00020\t2\b\u0010k\u001a\u0004\u0018\u00010l2\u0006\u0010m\u001a\u00020\u00072\u0006\u0010n\u001a\u00020\tH\u0002J\u000e\u0010o\u001a\u00020\u00112\u0006\u0010p\u001a\u00020\tJ\u000e\u0010q\u001a\u00020\u00112\u0006\u0010r\u001a\u00020\tJ\u0016\u0010s\u001a\u00020\u00112\u0006\u0010r\u001a\u00020\t2\u0006\u0010t\u001a\u00020uJ\u000e\u0010v\u001a\u00020\u00112\u0006\u0010r\u001a\u00020\tJ\u000e\u0010w\u001a\u00020\u00112\u0006\u0010p\u001a\u00020\tJ\u000e\u0010x\u001a\u00020\u00112\u0006\u0010r\u001a\u00020\tJ\u000e\u0010y\u001a\u00020\u00112\u0006\u0010p\u001a\u00020\tJ\u000e\u0010z\u001a\u00020\u00112\u0006\u0010r\u001a\u00020\tJ\u000e\u0010{\u001a\u00020\u00112\u0006\u0010p\u001a\u00020\tJ\u000e\u0010|\u001a\u00020\u00112\u0006\u0010}\u001a\u00020\tJ\u0006\u0010~\u001a\u00020\u0011RJ\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015RJ\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u000e\u0010\u0019\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u001a\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR#\u0010!\u001a\n \u001c*\u0004\u0018\u00010\"0\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b#\u0010$R#\u0010&\u001a\n \u001c*\u0004\u0018\u00010'0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b(\u0010)R#\u0010+\u001a\n \u001c*\u0004\u0018\u00010,0,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b-\u0010.R#\u00100\u001a\n \u001c*\u0004\u0018\u000101018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010 \u001a\u0004\b2\u00103R\u000e\u00105\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R#\u00106\u001a\n \u001c*\u0004\u0018\u00010,0,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010 \u001a\u0004\b7\u0010.R#\u00109\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010 \u001a\u0004\b:\u0010\u001eR#\u0010<\u001a\n \u001c*\u0004\u0018\u00010\"0\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010 \u001a\u0004\b=\u0010$R#\u0010?\u001a\n \u001c*\u0004\u0018\u00010\"0\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010 \u001a\u0004\b@\u0010$R#\u0010B\u001a\n \u001c*\u0004\u0018\u00010'0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010 \u001a\u0004\bC\u0010)R#\u0010E\u001a\n \u001c*\u0004\u0018\u00010\u00010\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010 \u001a\u0004\bF\u0010GR#\u0010I\u001a\n \u001c*\u0004\u0018\u00010'0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010 \u001a\u0004\bJ\u0010)R \u0010L\u001a\b\u0012\u0004\u0012\u00020\u00110MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QRJ\u0010R\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00110\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0013\"\u0004\bT\u0010\u0015R(\u0010U\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0011\u0018\u00010VX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZRJ\u0010[\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0013\"\u0004\b]\u0010\u0015RJ\u0010^\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0013\"\u0004\b`\u0010\u0015R#\u0010a\u001a\n \u001c*\u0004\u0018\u00010\u00010\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010 \u001a\u0004\bb\u0010GR#\u0010d\u001a\n \u001c*\u0004\u0018\u00010'0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010 \u001a\u0004\be\u0010)R \u0010g\u001a\b\u0012\u0004\u0012\u00020\u00110MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010O\"\u0004\bi\u0010Q¨\u0006\u007f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LiveSettingPermissionView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defaultDarkMode", "", "(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V", "backtrackAction", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "isChecked", "isFromLivRoom", "", "getBacktrackAction", "()Lkotlin/jvm/functions/Function2;", "setBacktrackAction", "(Lkotlin/jvm/functions/Function2;)V", "giftAction", "getGiftAction", "setGiftAction", "isFromLiveRoom", "mBacktrackDot", "Landroid/view/View;", "kotlin.jvm.PlatformType", "getMBacktrackDot", "()Landroid/view/View;", "mBacktrackDot$delegate", "Lkotlin/Lazy;", "mBacktrackLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getMBacktrackLayout", "()Landroid/support/constraint/ConstraintLayout;", "mBacktrackLayout$delegate", "mBacktrackSwitch", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "getMBacktrackSwitch", "()Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "mBacktrackSwitch$delegate", "mBacktrackTipsView", "Landroid/widget/TextView;", "getMBacktrackTipsView", "()Landroid/widget/TextView;", "mBacktrackTipsView$delegate", "mConfirmDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/RoomCenterDialog;", "getMConfirmDialog", "()Lcom/bytedance/android/livesdk/chatroom/ui/RoomCenterDialog;", "mConfirmDialog$delegate", "mDarkMode", "mPaidDescLayout", "getMPaidDescLayout", "mPaidDescLayout$delegate", "mPaidDot", "getMPaidDot", "mPaidDot$delegate", "mPaidSettingLayout", "getMPaidSettingLayout", "mPaidSettingLayout$delegate", "mRecordLayout", "getMRecordLayout", "mRecordLayout$delegate", "mRecordSwitch", "getMRecordSwitch", "mRecordSwitch$delegate", "mReplayLayout", "getMReplayLayout", "()Landroid/widget/LinearLayout;", "mReplayLayout$delegate", "mReplaySwitch", "getMReplaySwitch", "mReplaySwitch$delegate", "paidAction", "Lkotlin/Function0;", "getPaidAction", "()Lkotlin/jvm/functions/Function0;", "setPaidAction", "(Lkotlin/jvm/functions/Function0;)V", "playAction", "getPlayAction", "setPlayAction", "playToggleAction", "Lkotlin/Function1;", "getPlayToggleAction", "()Lkotlin/jvm/functions/Function1;", "setPlayToggleAction", "(Lkotlin/jvm/functions/Function1;)V", "recordAction", "getRecordAction", "setRecordAction", "syncLiveAction", "getSyncLiveAction", "setSyncLiveAction", "syncLiveLayout", "getSyncLiveLayout", "syncLiveLayout$delegate", "syncLiveSwitch", "getSyncLiveSwitch", "syncLiveSwitch$delegate", "toast", "getToast", "setToast", "optBoolean", "typedArray", "Landroid/content/res/TypedArray;", "index", "def", "setBacktrackChecked", "checked", "setBacktrackSwitchDotShowable", "boolean", "setBacktrackSwitchShowable", "time", "", "setFromLiveRoom", "setRecordChecked", "setRecordSwitchShowable", "setReplayChecked", "setReplaySwitchShowable", "setSyncLiveChecked", "setSyncLiveSwitchShow", "show", "toggleReplaySwitch", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveSettingPermissionView extends LinearLayout {
    private Function0<kotlin.ab> a;
    private Function1<? super LiveSwitchButton, kotlin.ab> b;
    private Function2<? super Boolean, ? super Boolean, kotlin.ab> c;
    private Function2<? super Boolean, ? super Boolean, kotlin.ab> d;
    private Function2<? super Boolean, ? super Boolean, kotlin.ab> e;
    private Function2<? super Boolean, ? super Boolean, kotlin.ab> f;
    private Function2<? super Boolean, ? super Boolean, kotlin.ab> g;
    private Function0<kotlin.ab> h;
    private final kotlin.g i;
    private final kotlin.g j;
    private final kotlin.g k;
    private final kotlin.g l;
    private final kotlin.g m;
    private final kotlin.g n;
    private final kotlin.g o;
    private final kotlin.g p;
    private final kotlin.g q;
    private final kotlin.g r;
    private final kotlin.g s;
    private final kotlin.g t;
    private final kotlin.g u;
    private boolean v;
    private boolean w;
    private final kotlin.g x;

    private final View getMBacktrackDot() {
        return (View) ZeusTransformUtils.preCheckCast(this.o.a(), View.class, "com.byted.broadcast.lite");
    }

    private final ConstraintLayout getMBacktrackLayout() {
        return (ConstraintLayout) ZeusTransformUtils.preCheckCast(this.m.a(), ConstraintLayout.class, "com.byted.broadcast.lite");
    }

    private final LiveSwitchButton getMBacktrackSwitch() {
        return (LiveSwitchButton) ZeusTransformUtils.preCheckCast(this.p.a(), LiveSwitchButton.class, "com.byted.broadcast.lite");
    }

    private final TextView getMBacktrackTipsView() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.n.a(), TextView.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final al getMConfirmDialog() {
        return (al) ZeusTransformUtils.preCheckCast(this.x.a(), al.class, "com.byted.broadcast.lite");
    }

    private final TextView getMPaidDescLayout() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.t.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final View getMPaidDot() {
        return (View) ZeusTransformUtils.preCheckCast(this.u.a(), View.class, "com.byted.broadcast.lite");
    }

    private final ConstraintLayout getMPaidSettingLayout() {
        return (ConstraintLayout) ZeusTransformUtils.preCheckCast(this.s.a(), ConstraintLayout.class, "com.byted.broadcast.lite");
    }

    private final ConstraintLayout getMRecordLayout() {
        return (ConstraintLayout) ZeusTransformUtils.preCheckCast(this.k.a(), ConstraintLayout.class, "com.byted.broadcast.lite");
    }

    private final LiveSwitchButton getMRecordSwitch() {
        return (LiveSwitchButton) ZeusTransformUtils.preCheckCast(this.l.a(), LiveSwitchButton.class, "com.byted.broadcast.lite");
    }

    private final LinearLayout getMReplayLayout() {
        return (LinearLayout) ZeusTransformUtils.preCheckCast(this.i.a(), LinearLayout.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveSwitchButton getMReplaySwitch() {
        return (LiveSwitchButton) ZeusTransformUtils.preCheckCast(this.j.a(), LiveSwitchButton.class, "com.byted.broadcast.lite");
    }

    private final LinearLayout getSyncLiveLayout() {
        return (LinearLayout) ZeusTransformUtils.preCheckCast(this.q.a(), LinearLayout.class, "com.byted.broadcast.lite");
    }

    private final LiveSwitchButton getSyncLiveSwitch() {
        return (LiveSwitchButton) ZeusTransformUtils.preCheckCast(this.r.a(), LiveSwitchButton.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function2<Boolean, Boolean, kotlin.ab> {
        public static final a a = new a();

        a() {
            super(2);
        }

        public final void a(boolean z, boolean z2) {
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), ((Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return kotlin.ab.a;
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function2<Boolean, Boolean, kotlin.ab> {
        public static final b a = new b();

        b() {
            super(2);
        }

        public final void a(boolean z, boolean z2) {
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), ((Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return kotlin.ab.a;
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class o extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        public static final o a = new o();

        o() {
            super(0);
        }

        public final void a() {
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class p extends kotlin.jvm.internal.m implements Function2<Boolean, Boolean, kotlin.ab> {
        public static final p a = new p();

        p() {
            super(2);
        }

        public final void a(boolean z, boolean z2) {
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), ((Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return kotlin.ab.a;
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class q extends kotlin.jvm.internal.m implements Function2<Boolean, Boolean, kotlin.ab> {
        public static final q a = new q();

        q() {
            super(2);
        }

        public final void a(boolean z, boolean z2) {
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), ((Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return kotlin.ab.a;
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class s extends kotlin.jvm.internal.m implements Function2<Boolean, Boolean, kotlin.ab> {
        public static final s a = new s();

        s() {
            super(2);
        }

        public final void a(boolean z, boolean z2) {
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), ((Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return kotlin.ab.a;
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class v extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        public static final v a = new v();

        v() {
            super(0);
        }

        public final void a() {
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }
    }

    public /* synthetic */ LiveSettingPermissionView(Context context, AttributeSet attributeSet, int i2, boolean z, int i3, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i3 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? false : z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveSettingPermissionView(android.content.Context r6, android.util.AttributeSet r7, int r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LiveSettingPermissionView.<init>(android.content.Context, android.util.AttributeSet, int, boolean):void");
    }

    public final Function0<kotlin.ab> getToast() {
        return this.a;
    }

    public final void setToast(Function0<kotlin.ab> function0) {
        Function0<kotlin.ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function02, "<set-?>");
        this.a = function02;
    }

    public final Function1<LiveSwitchButton, kotlin.ab> getPlayToggleAction() {
        return this.b;
    }

    public final void setPlayToggleAction(Function1<? super LiveSwitchButton, kotlin.ab> function1) {
        this.b = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
    }

    public final Function2<Boolean, Boolean, kotlin.ab> getPlayAction() {
        return this.c;
    }

    public final void setPlayAction(Function2<? super Boolean, ? super Boolean, kotlin.ab> function2) {
        Function2<? super Boolean, ? super Boolean, kotlin.ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function22, "<set-?>");
        this.c = function22;
    }

    public final Function2<Boolean, Boolean, kotlin.ab> getRecordAction() {
        return this.d;
    }

    public final void setRecordAction(Function2<? super Boolean, ? super Boolean, kotlin.ab> function2) {
        Function2<? super Boolean, ? super Boolean, kotlin.ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function22, "<set-?>");
        this.d = function22;
    }

    public final Function2<Boolean, Boolean, kotlin.ab> getBacktrackAction() {
        return this.e;
    }

    public final void setBacktrackAction(Function2<? super Boolean, ? super Boolean, kotlin.ab> function2) {
        Function2<? super Boolean, ? super Boolean, kotlin.ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function22, "<set-?>");
        this.e = function22;
    }

    public final Function2<Boolean, Boolean, kotlin.ab> getGiftAction() {
        return this.f;
    }

    public final void setGiftAction(Function2<? super Boolean, ? super Boolean, kotlin.ab> function2) {
        Function2<? super Boolean, ? super Boolean, kotlin.ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function22, "<set-?>");
        this.f = function22;
    }

    public final Function2<Boolean, Boolean, kotlin.ab> getSyncLiveAction() {
        return this.g;
    }

    public final void setSyncLiveAction(Function2<? super Boolean, ? super Boolean, kotlin.ab> function2) {
        Function2<? super Boolean, ? super Boolean, kotlin.ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function22, "<set-?>");
        this.g = function22;
    }

    public final Function0<kotlin.ab> getPaidAction() {
        return this.h;
    }

    public final void setPaidAction(Function0<kotlin.ab> function0) {
        Function0<kotlin.ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function02, "<set-?>");
        this.h = function02;
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m extends kotlin.jvm.internal.m implements Function0<LinearLayout> {
        m() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinearLayout invoke() {
            return (LinearLayout) ZeusTransformUtils.preCheckCast(LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.record_setting_replay_layout, "id", "record_setting_replay_layout")), LinearLayout.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class n extends kotlin.jvm.internal.m implements Function0<LiveSwitchButton> {
        n() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveSwitchButton invoke() {
            return (LiveSwitchButton) ZeusTransformUtils.preCheckCast(LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.replay_setting_switch, "id", "replay_setting_switch")), LiveSwitchButton.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k extends kotlin.jvm.internal.m implements Function0<ConstraintLayout> {
        k() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConstraintLayout invoke() {
            return (ConstraintLayout) ZeusTransformUtils.preCheckCast(LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.record_setting_record_layout, "id", "record_setting_record_layout")), ConstraintLayout.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l extends kotlin.jvm.internal.m implements Function0<LiveSwitchButton> {
        l() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveSwitchButton invoke() {
            return (LiveSwitchButton) ZeusTransformUtils.preCheckCast(LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.record_setting_switch, "id", "record_setting_switch")), LiveSwitchButton.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<ConstraintLayout> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConstraintLayout invoke() {
            return (ConstraintLayout) ZeusTransformUtils.preCheckCast(LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_backtrack_setting_layout, "id", "anchor_backtrack_setting_layout")), ConstraintLayout.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function0<TextView> {
        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_backtrack_setting_tips_tv, "id", "anchor_backtrack_setting_tips_tv")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<View> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            return LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_backtrack_setting_dot_view, "id", "anchor_backtrack_setting_dot_view"));
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends kotlin.jvm.internal.m implements Function0<LiveSwitchButton> {
        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveSwitchButton invoke() {
            return (LiveSwitchButton) ZeusTransformUtils.preCheckCast(LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_backtrack_setting_switch, "id", "anchor_backtrack_setting_switch")), LiveSwitchButton.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class t extends kotlin.jvm.internal.m implements Function0<LinearLayout> {
        t() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinearLayout invoke() {
            return (LinearLayout) ZeusTransformUtils.preCheckCast(LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.prelive_synchronize_layout, "id", "prelive_synchronize_layout")), LinearLayout.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class u extends kotlin.jvm.internal.m implements Function0<LiveSwitchButton> {
        u() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveSwitchButton invoke() {
            return (LiveSwitchButton) ZeusTransformUtils.preCheckCast(LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.prelive_synchronize_switch, "id", "prelive_synchronize_switch")), LiveSwitchButton.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j extends kotlin.jvm.internal.m implements Function0<ConstraintLayout> {
        j() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConstraintLayout invoke() {
            return (ConstraintLayout) ZeusTransformUtils.preCheckCast(LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.preview_setting_paid_layout, "id", "preview_setting_paid_layout")), ConstraintLayout.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends kotlin.jvm.internal.m implements Function0<TextView> {
        h() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.live_paid_desc, "id", "live_paid_desc")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends kotlin.jvm.internal.m implements Function0<View> {
        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            return LiveSettingPermissionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.live_paid_dot, "id", "live_paid_dot"));
        }
    }

    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/ui/RoomCenterDialog;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends kotlin.jvm.internal.m implements Function0<al> {
        final /* synthetic */ LiveSettingPermissionView a;
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(LiveSettingPermissionView liveSettingPermissionView, Context context) {
            super(0);
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = liveSettingPermissionView;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final al invoke() {
            return new al.a(this.b, 2).c(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_room_permission_confirm_layout, "layout", "ttlive_dialog_room_permission_confirm_layout")).e(ZeusTransformUtils.mapRes(R.string.ttlive_waiting_exit_confirm_text, "string", "ttlive_waiting_exit_confirm_text")).f(17).a(true).b(true).a(ZeusTransformUtils.mapRes(R.style.ttlive_live_notice_dialog_confirm_button, "style", "ttlive_live_notice_dialog_confirm_button")).a(ZeusTransformUtils.mapRes(R.string.ttlive_confirm, "string", "ttlive_confirm"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.ad.g.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.d(dialogInterface2, "dialog");
                    if (g.this.a.getPlayToggleAction() == null) {
                        g.this.a.getMReplaySwitch().toggle();
                    } else {
                        Function1<LiveSwitchButton, kotlin.ab> playToggleAction = g.this.a.getPlayToggleAction();
                        if (playToggleAction != null) {
                            LiveSwitchButton mReplaySwitch = g.this.a.getMReplaySwitch();
                            kotlin.jvm.internal.l.b(mReplaySwitch, "mReplaySwitch");
                        }
                    }
                    dialogInterface2.dismiss();
                }
            }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b(ZeusTransformUtils.mapRes(R.string.ttlive_live_pre_record_confirm, "string", "ttlive_live_pre_record_confirm"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.ad.g.2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.d(dialogInterface2, "dialog");
                    dialogInterface2.dismiss();
                }
            }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a();
        }
    }

    public final void setRecordChecked(boolean checked) {
        LiveSwitchButton mRecordSwitch = getMRecordSwitch();
        kotlin.jvm.internal.l.b(mRecordSwitch, "mRecordSwitch");
        mRecordSwitch.setChecked(checked);
    }

    public final void setReplayChecked(boolean checked) {
        LiveSwitchButton mReplaySwitch = getMReplaySwitch();
        kotlin.jvm.internal.l.b(mReplaySwitch, "mReplaySwitch");
        mReplaySwitch.setChecked(checked);
    }

    public final void setBacktrackChecked(boolean checked) {
        LiveSwitchButton mBacktrackSwitch = getMBacktrackSwitch();
        kotlin.jvm.internal.l.b(mBacktrackSwitch, "mBacktrackSwitch");
        mBacktrackSwitch.setChecked(checked);
    }

    public final void a() {
        getMReplaySwitch().toggle();
    }

    public final void setFromLiveRoom(boolean r4) {
        this.w = r4;
        if (r4) {
            getMReplaySwitch().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new r(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            ConstraintLayout mPaidSettingLayout = getMPaidSettingLayout();
            kotlin.jvm.internal.l.b(mPaidSettingLayout, "mPaidSettingLayout");
            mPaidSettingLayout.setVisibility(8);
            return;
        }
        getMReplaySwitch().setOnClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSettingPermissionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.ad$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class r implements View.OnClickListener {
        r() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveSwitchButton mReplaySwitch = LiveSettingPermissionView.this.getMReplaySwitch();
            kotlin.jvm.internal.l.b(mReplaySwitch, "mReplaySwitch");
            if (mReplaySwitch.isChecked()) {
                LiveSettingPermissionView.this.getMConfirmDialog().show();
                return;
            }
            LiveSettingPermissionView.this.getToast().invoke();
            Function1<LiveSwitchButton, kotlin.ab> playToggleAction = LiveSettingPermissionView.this.getPlayToggleAction();
            if (playToggleAction != null) {
                if (view == null) {
                    throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton");
                }
            }
        }
    }

    public final void setReplaySwitchShowable(boolean r4) {
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(getMReplayLayout(), View.class, "com.byted.broadcast.lite"), r4 ? 0 : 8);
    }

    public final void setRecordSwitchShowable(boolean r3) {
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(getMRecordLayout(), View.class, "com.byted.broadcast.lite"), 8);
    }

    public final void a(boolean z, String str) {
        kotlin.jvm.internal.l.d(str, "time");
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(getMBacktrackLayout(), View.class, "com.byted.broadcast.lite"), z ? 0 : 8);
        TextView mBacktrackTipsView = getMBacktrackTipsView();
        kotlin.jvm.internal.l.b(mBacktrackTipsView, "mBacktrackTipsView");
        mBacktrackTipsView.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_pre_setting_tips, "string", "ttlive_anchor_backtrack_pre_setting_tips"), str), CharSequence.class, "com.byted.broadcast.lite"));
    }

    public final void setBacktrackSwitchDotShowable(boolean r2) {
        UIUtils.setViewVisibility(getMBacktrackDot(), r2 ? 0 : 8);
    }

    public final void setSyncLiveSwitchShow(boolean show) {
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(getSyncLiveLayout(), View.class, "com.byted.broadcast.lite"), show ? 0 : 8);
        if (show) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(getSyncLiveLayout().findViewById(ZeusTransformUtils.mapRes(R.id.prelive_synchronize_tv, "id", "prelive_synchronize_tv")), TextView.class, "com.byted.broadcast.lite");
            LiveSwitchButton liveSwitchButton = (LiveSwitchButton) ZeusTransformUtils.preCheckCast(getSyncLiveLayout().findViewById(ZeusTransformUtils.mapRes(R.id.prelive_synchronize_switch, "id", "prelive_synchronize_switch")), LiveSwitchButton.class, "com.byted.broadcast.lite");
            SettingKey<LiveShowSyncDouyinConfig> settingKey = LiveConfigSettingKeys.LIVE_SHOW_SYNC_CONFIG;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_SHOW_SYNC_CONFIG");
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((LiveShowSyncDouyinConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveShowSyncDouyinConfig.class, "com.byted.broadcast.lite")).getB(), CharSequence.class, "com.byted.broadcast.lite"))) {
                SettingKey<LiveShowSyncDouyinConfig> settingKey2 = LiveConfigSettingKeys.LIVE_SHOW_SYNC_CONFIG;
                kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LIVE_SHOW_SYNC_CONFIG");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(((LiveShowSyncDouyinConfig) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), LiveShowSyncDouyinConfig.class, "com.byted.broadcast.lite")).getB(), CharSequence.class, "com.byted.broadcast.lite"));
            }
            SettingKey<LiveShowSyncDouyinConfig> settingKey3 = LiveConfigSettingKeys.LIVE_SHOW_SYNC_CONFIG;
            kotlin.jvm.internal.l.b(settingKey3, "LiveConfigSettingKeys.LIVE_SHOW_SYNC_CONFIG");
            liveSwitchButton.setChecked(((LiveShowSyncDouyinConfig) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), LiveShowSyncDouyinConfig.class, "com.byted.broadcast.lite")).getA());
        }
    }

    public final void setSyncLiveChecked(boolean checked) {
        LiveSwitchButton syncLiveSwitch = getSyncLiveSwitch();
        kotlin.jvm.internal.l.b(syncLiveSwitch, "syncLiveSwitch");
        syncLiveSwitch.setChecked(checked);
    }

    private final boolean a(TypedArray typedArray, int i2, boolean z) {
        return typedArray != null ? typedArray.getBoolean(i2, z) : z;
    }
}
