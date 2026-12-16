package com.bytedance.android.livesdk.chatroom.widget.landscape;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.event.aa;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.n;

/* compiled from: LandscapePositionSizeControllerWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001f2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u001f\u0010\u0011\u001a\u00020\f2\u0010\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\f2\u0010\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0014\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010\u0015J\b\u0010\u0017\u001a\u00020\fH\u0016J\b\u0010\u0018\u001a\u00020\fH\u0016J,\u0010\u0019\u001a\u00020\f\"\u0004\b\u0000\u0010\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u0002H\u001a\u0018\u00010\u001eH\u0003R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/landscape/LandscapePositionSizeControllerWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "rootView", "Landroid/view/View;", "(Landroid/view/View;)V", "isAnchor", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "onChanged", "", "t", "onEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/event/LiveInputEvent;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onPause", "onUnload", "registerRxBus", "T", "clazz", "Ljava/lang/Class;", "consumer", "Lio/reactivex/functions/Consumer;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapePositionSizeControllerWidget extends LiveRecyclableWidget implements Observer<d> {
    public static final a a = new a(null);
    private Room b;
    private boolean c;
    private final View d;

    public void a(Object[] objArr) {
    }

    /* compiled from: LandscapePositionSizeControllerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/LiveInputEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<aa> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((aa) ZeusTransformUtils.preCheckCast(obj, aa.class, "com.byted.broadcast.lite"));
        }

        public final void a(aa aaVar) {
            LandscapePositionSizeControllerWidget landscapePositionSizeControllerWidget = LandscapePositionSizeControllerWidget.this;
            l.b(aaVar, "it");
            landscapePositionSizeControllerWidget.a(aaVar);
        }
    }

    /* compiled from: LandscapePositionSizeControllerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/landscape/LandscapePositionSizeControllerWidget$Companion;", "", "()V", "INPUT_DIALOG_HEIGHT", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public LandscapePositionSizeControllerWidget(View view) {
        l.d(view, "rootView");
        this.d = view;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public void b(Object[] objArr) {
        Room room;
        Boolean bool;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.b = room;
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        this.c = (aVar2 == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar2.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")) == null) ? false : bool.booleanValue();
        if (!com.bytedance.android.livesdk.utils.b.b.a()) {
            UIUtils.updateLayoutMargin(this.d.findViewById(ZeusTransformUtils.mapRes(R.id.ll_landscape_rank_info_container, "id", "ll_landscape_rank_info_container")), -3, ay.b(-8), -3, -3);
        }
        a(aa.class, (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    public void onPause() {
        super.onPause();
    }

    public void a(d dVar) {
        if (isViewValid()) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(dVar != null ? dVar.a() : null, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
            }
        }
    }

    private final <T> void a(Class<T> cls, Consumer<T> consumer) {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(aa aaVar) {
        boolean z = this.c;
        Room room = this.b;
        if (room == null) {
            l.c("room");
        }
        if (com.bytedance.android.livesdk.utils.b.b.a(z, room.isMediaRoom())) {
            if (!aaVar.b) {
                UIUtils.updateLayout(this.d.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_public_screen_layout, "id", "spilt_public_screen_layout")), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_landscape_spilt_public_screen_area_width, "dimen", "ttlive_landscape_spilt_public_screen_area_width")), -1);
                View findViewById = this.d.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_message_view_container, "id", "spilt_message_view_container"));
                ViewGroup.LayoutParams layoutParams = findViewById != null ? findViewById.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams, LinearLayout.LayoutParams.class) ? layoutParams : null, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (layoutParams2 != null) {
                    layoutParams2.height = 0;
                    layoutParams2.weight = 1.0f;
                    findViewById.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                }
                View findViewById2 = this.d.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_gift_tray_container, "id", "spilt_gift_tray_container"));
                if (findViewById2 != null) {
                    ay.c(findViewById2);
                    return;
                }
                return;
            }
            int a2 = an.a() - (aaVar.a + an.a(48.0f));
            n nVar = (n) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_video_size_pair", new n(0, 0)), n.class, "com.byted.broadcast.lite");
            if (((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, "com.byted.broadcast.lite")).intValue() <= 0 || ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, "com.byted.broadcast.lite")).intValue() <= 0) {
                UIUtils.updateLayout(this.d.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_public_screen_layout, "id", "spilt_public_screen_layout")), an.a(498.0f), -1);
            } else {
                int b2 = an.b() - ((int) (a2 * (((Number) ZeusTransformUtils.preCheckCast(nVar.a(), Number.class, "com.byted.broadcast.lite")).intValue() / ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, "com.byted.broadcast.lite")).intValue())));
                if (com.bytedance.android.live.core.utils.n.a(this.context)) {
                    b2 -= an.c();
                }
                UIUtils.updateLayout(this.d.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_public_screen_layout, "id", "spilt_public_screen_layout")), b2, -1);
            }
            View findViewById3 = this.d.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_message_view_container, "id", "spilt_message_view_container"));
            ViewGroup.LayoutParams layoutParams3 = findViewById3 != null ? findViewById3.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(layoutParams3, LinearLayout.LayoutParams.class) ? layoutParams3 : null, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (layoutParams4 != null) {
                layoutParams4.height = a2 - ay.b(24);
                layoutParams4.weight = 0.0f;
                findViewById3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            View findViewById4 = this.d.findViewById(ZeusTransformUtils.mapRes(R.id.spilt_gift_tray_container, "id", "spilt_gift_tray_container"));
            if (findViewById4 != null) {
                ay.a(findViewById4);
            }
        }
    }
}
