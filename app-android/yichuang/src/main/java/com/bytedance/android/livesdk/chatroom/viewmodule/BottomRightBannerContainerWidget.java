package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.liveinteract.api.BasePkTaskWidget;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.event.az;
import com.bytedance.android.livesdk.chatroom.event.bc;
import com.bytedance.android.livesdk.chatroom.event.be;
import com.bytedance.android.livesdk.chatroom.model.i;
import com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;

/* compiled from: BottomRightBannerContainerWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004:\u00016B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001b\u001a\u00020\u0014H\u0016J\u0006\u0010\u001c\u001a\u00020\u0010J\u001a\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010 J\u0012\u0010\"\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0016J \u0010$\u001a\u00020\u001e2\u000e\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020'0&2\u0006\u0010(\u001a\u00020\u0010H\u0016J\u001f\u0010)\u001a\u00020\u001e2\u0010\u0010*\u001a\f\u0012\u0006\b\u0001\u0012\u00020,\u0018\u00010+H\u0016¢\u0006\u0002\u0010-J\u001f\u0010.\u001a\u00020\u001e2\u0010\u0010*\u001a\f\u0012\u0006\b\u0001\u0012\u00020,\u0018\u00010+H\u0016¢\u0006\u0002\u0010-J\u0012\u0010/\u001a\u00020\u001e2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\b\u00102\u001a\u00020\u001eH\u0016J\f\u00103\u001a\u00020\u001e*\u000204H\u0002J\f\u00105\u001a\u00020\u001e*\u000204H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerContainerWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/BannerHolder$StateChangeListener;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "bannerManager", "Lcom/bytedance/android/livesdk/banner/InRoomBannerManager;", "bottomRightBannerHolder", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerHolder;", "brBannerContainer", "Landroid/view/ViewGroup;", "contentViewHideController", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerContainerWidget$ContentViewHideController;", "isPortrait", "", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "originMarginBottom", "", "pkBannerContainer", "pkBannerShowCallback", "com/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerContainerWidget$pkBannerShowCallback$1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerContainerWidget$pkBannerShowCallback$1;", "pkTaskBannerHolder", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/PkTaskBannerHolder;", "getLayoutId", "isBannerLoaded", "logTextMessageWidgetAdjust", "", "status", "", "params", "onChanged", "kvData", "onHolderStateChanged", "holder", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/BannerHolder;", "Lcom/bytedance/ies/sdk/widgets/Widget;", "collapsed", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "lock", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerContainerWidget$ContentViewHideController$HideLock;", "unlock", "ContentViewHideController", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BottomRightBannerContainerWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, BannerHolder.f, com.ss.ugc.live.b.a.c_.g {
    private BottomRightBannerHolder a;
    private PkTaskBannerHolder b;
    private InRoomBannerManager c;
    private com.ss.ugc.live.b.a.c_.d d;
    private boolean e;
    private ViewGroup f;
    private ViewGroup g;
    private final a h = new a();
    private final d i = new d();

    /* compiled from: BottomRightBannerContainerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/banner/InRoomBannerManager$Data;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerContainerWidget$onLoad$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<InRoomBannerManager.Data> {
        final /* synthetic */ InRoomBannerManager a;
        final /* synthetic */ BottomRightBannerContainerWidget b;

        b(InRoomBannerManager inRoomBannerManager, BottomRightBannerContainerWidget bottomRightBannerContainerWidget) {
            this.a = inRoomBannerManager;
            this.b = bottomRightBannerContainerWidget;
        }

        public /* synthetic */ void accept(Object obj) {
            a((InRoomBannerManager.Data) ZeusTransformUtils.preCheckCast(obj, InRoomBannerManager.Data.class, "com.byted.broadcast.lite"));
        }

        public final void a(InRoomBannerManager.Data data) {
            i.a b = data.getData().b();
            if (b != null) {
                BottomRightBannerContainerWidget.a(this.b).a(b);
            } else {
                BottomRightBannerContainerWidget.a(this.b).m();
            }
        }
    }

    /* compiled from: BottomRightBannerContainerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/liveinteract/api/chatroom/viewmodule/LoadPkTaskWidgetEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.liveinteract.api.b.d.a> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.liveinteract.api.b.d.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.api.b.d.a_.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.liveinteract.api.b.d.a aVar) {
            if (BottomRightBannerContainerWidget.this.subWidgetManager != null) {
                BasePkTaskWidget a = aVar.a();
                if (a != null) {
                    PkTaskBannerHolder b = BottomRightBannerContainerWidget.b(BottomRightBannerContainerWidget.this);
                    Widget widget = (Widget) ZeusTransformUtils.preCheckCast(a, Widget.class, "com.byted.broadcast.lite");
                    com.bytedance.ies.sdk.widgets.h hVar = BottomRightBannerContainerWidget.this.subWidgetManager;
                    kotlin.jvm.internal.l.b(hVar, "this@BottomRightBannerCo…erWidget.subWidgetManager");
                    b.a(widget, hVar);
                    if (a != null) {
                        return;
                    }
                }
                BottomRightBannerContainerWidget.b(BottomRightBannerContainerWidget.this).k();
                ab abVar = ab.a;
            }
        }
    }

    public static final /* synthetic */ BottomRightBannerHolder a(BottomRightBannerContainerWidget bottomRightBannerContainerWidget) {
        BottomRightBannerHolder bottomRightBannerHolder = bottomRightBannerContainerWidget.a;
        if (bottomRightBannerHolder == null) {
            kotlin.jvm.internal.l.c("bottomRightBannerHolder");
        }
        return bottomRightBannerHolder;
    }

    public static final /* synthetic */ PkTaskBannerHolder b(BottomRightBannerContainerWidget bottomRightBannerContainerWidget) {
        PkTaskBannerHolder pkTaskBannerHolder = bottomRightBannerContainerWidget.b;
        if (pkTaskBannerHolder == null) {
            kotlin.jvm.internal.l.c("pkTaskBannerHolder");
        }
        return pkTaskBannerHolder;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_bottom_right_banner_container, "layout", "ttlive_widget_bottom_right_banner_container");
    }

    public void a(Object[] objArr) {
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.regular_banner_container, "id", "regular_banner_container"));
        kotlin.jvm.internal.l.b(findViewById, "contentView.findViewById…regular_banner_container)");
        this.f = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById, ViewGroup.class, "com.byted.broadcast.lite");
        View findViewById2 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.pk_banner_container, "id", "pk_banner_container"));
        kotlin.jvm.internal.l.b(findViewById2, "contentView.findViewById(R.id.pk_banner_container)");
        this.g = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById2, ViewGroup.class, "com.byted.broadcast.lite");
        ViewGroup viewGroup = this.f;
        if (viewGroup == null) {
            kotlin.jvm.internal.l.c("brBannerContainer");
        }
        this.a = new BottomRightBannerHolder(viewGroup, (BannerHolder.f) ZeusTransformUtils.preCheckCast(this, BannerHolder.f.class, "com.byted.broadcast.lite"));
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.l.c("pkBannerContainer");
        }
        PkTaskBannerHolder pkTaskBannerHolder = new PkTaskBannerHolder(viewGroup2, (BannerHolder.f) ZeusTransformUtils.preCheckCast(this, BannerHolder.f.class, "com.byted.broadcast.lite"));
        this.b = pkTaskBannerHolder;
        if (pkTaskBannerHolder == null) {
            kotlin.jvm.internal.l.c("pkTaskBannerHolder");
        }
        pkTaskBannerHolder.a((IBannerShowCallback) ZeusTransformUtils.preCheckCast(this.i, IBannerShowCallback.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: BottomRightBannerContainerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerContainerWidget$pkBannerShowCallback$1", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/IBannerShowCallback;", "onHide", "", "onShow", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements IBannerShowCallback {
        d() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IBannerShowCallback
        public void a() {
            com.bytedance.ies.sdk.widgets.a aVar = BottomRightBannerContainerWidget.this.dataCenter;
            if (aVar != null) {
                aVar.a("data_bottom_right_banner_container_state", 1);
            }
            BottomRightBannerContainerWidget.this.a("bc_container_extend_banner_change", "state: 1");
            com.bytedance.ies.sdk.widgets.a aVar2 = BottomRightBannerContainerWidget.this.dataCenter;
            if (aVar2 != null) {
                aVar2.a("data_right_bottom_banner_container_show", true);
            }
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IBannerShowCallback
        public void b() {
            if (BottomRightBannerContainerWidget.a(BottomRightBannerContainerWidget.this).b() != null) {
                BottomRightBannerWidget b = BottomRightBannerContainerWidget.a(BottomRightBannerContainerWidget.this).b();
                if (b == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (((BottomRightBannerWidget) ZeusTransformUtils.preCheckCast(b, BottomRightBannerWidget.class, "com.byted.broadcast.lite")).c()) {
                    return;
                }
                com.bytedance.ies.sdk.widgets.a aVar = BottomRightBannerContainerWidget.this.dataCenter;
                if (aVar != null) {
                    aVar.a("data_bottom_right_banner_container_state", 2);
                }
                BottomRightBannerContainerWidget.this.a("bc_container_extend_banner_change", "state: 2");
                com.bytedance.ies.sdk.widgets.a aVar2 = BottomRightBannerContainerWidget.this.dataCenter;
                if (aVar2 != null) {
                    aVar2.a("data_right_bottom_banner_container_show", false);
                }
            }
        }
    }

    public void b(Object[] objArr) {
        this.h.a(this.contentView);
        com.ss.ugc.live.b.a.c_.d dVar = null;
        InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_in_room_banner_manager", (Object) null), InRoomBannerManager.class, "com.byted.broadcast.lite");
        if (inRoomBannerManager != null) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar, "dataCenter");
            Room a2 = com.bytedance.android.live.core.utils.l.a(aVar).a();
            ((y) ZeusTransformUtils.preCheckCast(inRoomBannerManager.a(Long.valueOf(a2 != null ? a2.getId() : 0L)).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new b(inRoomBannerManager, this), Consumer.class, "com.byted.broadcast.lite"));
        } else {
            inRoomBannerManager = null;
        }
        if (inRoomBannerManager != null) {
            this.c = inRoomBannerManager;
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar2, "dataCenter");
            boolean b2 = com.bytedance.android.live.core.utils.l.a(aVar2).b();
            this.e = b2;
            if (b2) {
                this.dataCenter.b("cmd_gift_dialog_switch", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_pre_show_keyboard", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_keyboard_status", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_right_bottom_banner_show", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
            }
            this.dataCenter.a("data_bottom_right_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("cmd_video_talkroom_state_change", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_hiboard_showing", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("cmd_show_draw_dialog", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_is_blind_box_banner_present", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
            enableSubWidgetManager();
            BottomRightBannerHolder bottomRightBannerHolder = this.a;
            if (bottomRightBannerHolder == null) {
                kotlin.jvm.internal.l.c("bottomRightBannerHolder");
            }
            BottomRightBannerWidget bottomRightBannerWidget = new BottomRightBannerWidget();
            bottomRightBannerWidget.a = true;
            Widget widget = (Widget) ZeusTransformUtils.preCheckCast(bottomRightBannerWidget, Widget.class, "com.byted.broadcast.lite");
            com.bytedance.ies.sdk.widgets.h hVar = this.subWidgetManager;
            kotlin.jvm.internal.l.b(hVar, "subWidgetManager");
            bottomRightBannerHolder.a(widget, hVar);
            ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.liveinteract.api.b.d.a_.class).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
            com.ss.ugc.live.b.a.c_.d dVar2 = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
            if (dVar2 != null) {
                dVar2.a(MessageType.BANNER_UPDATE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
                dVar = dVar2;
            }
            this.d = dVar;
            return;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Required value was null.".toString()), Throwable.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        this.h.a((View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite"));
        BottomRightBannerHolder bottomRightBannerHolder = this.a;
        if (bottomRightBannerHolder == null) {
            kotlin.jvm.internal.l.c("bottomRightBannerHolder");
        }
        bottomRightBannerHolder.k();
        PkTaskBannerHolder pkTaskBannerHolder = this.b;
        if (pkTaskBannerHolder == null) {
            kotlin.jvm.internal.l.c("pkTaskBannerHolder");
        }
        pkTaskBannerHolder.k();
        com.ss.ugc.live.b.a.c_.d dVar = this.d;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.c = (InRoomBannerManager) ZeusTransformUtils.preCheckCast((Object) null, InRoomBannerManager.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder.f
    public void a(BannerHolder<? extends Widget> bannerHolder, boolean z) {
        kotlin.jvm.internal.l.d(bannerHolder, "holder");
        if (ZeusTransformUtils.instanceOf(bannerHolder, BottomRightBannerHolder.class) || !ZeusTransformUtils.instanceOf(bannerHolder, PkTaskBannerHolder.class) || z) {
            return;
        }
        BottomRightBannerHolder bottomRightBannerHolder = this.a;
        if (bottomRightBannerHolder == null) {
            kotlin.jvm.internal.l.c("bottomRightBannerHolder");
        }
        bottomRightBannerHolder.p();
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.bytedance.android.livesdk.chatroom.model.i iVar;
        i.a b2;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(bVar2, com.bytedance.android.livesdk.message.model.h.class) || (iVar = ((com.bytedance.android.livesdk.message.model.h) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.h.class, "com.byted.broadcast.lite")).a) == null || (b2 = iVar.b()) == null) {
            return;
        }
        BottomRightBannerHolder bottomRightBannerHolder = this.a;
        if (bottomRightBannerHolder == null) {
            kotlin.jvm.internal.l.c("bottomRightBannerHolder");
        }
        bottomRightBannerHolder.a(b2);
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        Object b2;
        be beVar;
        if (dVar == null || (b2 = dVar.b()) == null) {
            return;
        }
        kotlin.jvm.internal.l.b(b2, "kvData?.getData<Any>() ?: return");
        String a2 = dVar.a();
        switch (a2.hashCode()) {
            case -1349952138:
                if (!a2.equals("data_hiboard_showing") || dVar.b() == null) {
                    return;
                }
                Object b3 = dVar.b();
                if (b3 == null) {
                    kotlin.jvm.internal.l.a();
                }
                kotlin.jvm.internal.l.b(b3, "kvData.getData<Boolean>()!!");
                UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), ((Boolean) ZeusTransformUtils.preCheckCast(b3, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
                return;
            case -261927283:
                if (a2.equals("cmd_video_talkroom_state_change")) {
                    if (!ZeusTransformUtils.instanceOf(b2, bc.class)) {
                        b2 = null;
                    }
                    bc bcVar = (bc) ZeusTransformUtils.preCheckCast(b2, bc.class, "com.byted.broadcast.lite");
                    if (bcVar != null && bcVar.c == 0) {
                        a(a.EnumC0076a.TalkRoom);
                        return;
                    } else {
                        b(a.EnumC0076a.TalkRoom);
                        return;
                    }
                }
                return;
            case 394132166:
                if (a2.equals("cmd_show_draw_dialog")) {
                    if (!ZeusTransformUtils.instanceOf(b2, Boolean.class)) {
                        b2 = null;
                    }
                    if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite"), true)) {
                        a(a.EnumC0076a.DrawDialog);
                        return;
                    } else {
                        b(a.EnumC0076a.DrawDialog);
                        return;
                    }
                }
                return;
            case 985679695:
                if (a2.equals("data_bottom_right_state")) {
                    if (!ZeusTransformUtils.instanceOf(b2, az.class)) {
                        b2 = null;
                    }
                    az azVar = (az) ZeusTransformUtils.preCheckCast(b2, az.class, "com.byted.broadcast.lite");
                    if (azVar != null && azVar.a()) {
                        a(a.EnumC0076a.MiniApp);
                        return;
                    } else {
                        b(a.EnumC0076a.MiniApp);
                        return;
                    }
                }
                return;
            case 1324747558:
                if (a2.equals("data_is_blind_box_banner_present")) {
                    if (!ZeusTransformUtils.instanceOf(b2, Boolean.class)) {
                        b2 = null;
                    }
                    if (kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite"), true)) {
                        a(a.EnumC0076a.BlindBox);
                        return;
                    } else {
                        b(a.EnumC0076a.BlindBox);
                        return;
                    }
                }
                return;
            case 1446063636:
                if (a2.equals("data_right_bottom_banner_show") && ZeusTransformUtils.instanceOf(dVar.b(), be.class) && (beVar = (be) ZeusTransformUtils.preCheckCast(dVar.b(), be.class, "com.byted.broadcast.lite")) != null) {
                    boolean z = beVar.a;
                    if (z) {
                        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
                        if (aVar != null) {
                            aVar.a("data_bottom_right_banner_container_state", 1);
                        }
                        a("bc_container_extend_banner_change", "state: 1");
                        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
                        if (aVar2 != null) {
                            aVar2.a("data_right_bottom_banner_container_show", true);
                            return;
                        }
                        return;
                    }
                    if (z) {
                        return;
                    }
                    ViewGroup viewGroup = this.g;
                    if (viewGroup == null) {
                        kotlin.jvm.internal.l.c("pkBannerContainer");
                    }
                    if (viewGroup.getVisibility() != 0) {
                        com.bytedance.ies.sdk.widgets.a aVar3 = this.dataCenter;
                        if (aVar3 != null) {
                            aVar3.a("data_bottom_right_banner_container_state", 2);
                        }
                        a("bc_container_extend_banner_change", "state: 2");
                        com.bytedance.ies.sdk.widgets.a aVar4 = this.dataCenter;
                        if (aVar4 != null) {
                            aVar4.a("data_right_bottom_banner_container_show", false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void a(String str, String str2) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("event_name", "on_adjust_text_message_widget");
        if (str != null) {
            map.put("adjust_reason", str);
        }
        if (str2 != null) {
            map.put("adjust_param", str2);
        }
        com.bytedance.android.livesdk.log.j.b().a("ttlive_room", map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BottomRightBannerContainerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\rJ\b\u0010\u0011\u001a\u00020\rH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerContainerWidget$ContentViewHideController;", "", "()V", "contentView", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "locks", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerContainerWidget$ContentViewHideController$HideLock;", "lock", "", "type", "unlock", "unlockAll", "updateVisibility", "HideLock", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private View a;
        private final Set<EnumC0076a> b = (Set) ZeusTransformUtils.preCheckCast(new LinkedHashSet(), Set.class, "com.byted.broadcast.lite");

        /* compiled from: BottomRightBannerContainerWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomRightBannerContainerWidget$ContentViewHideController$HideLock;", "", "(Ljava/lang/String;I)V", "MiniApp", "TalkRoom", "DrawDialog", "BlindBox", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerContainerWidget$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public enum EnumC0076a {
            MiniApp,
            TalkRoom,
            DrawDialog,
            BlindBox;

            public static EnumC0076a valueOf(String str) {
                return (EnumC0076a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0076a.class, str), EnumC0076a.class, "com.byted.broadcast.lite");
            }
        }

        public final void a(View view) {
            this.a = view;
        }

        private final void a() {
            boolean isEmpty = this.b.isEmpty();
            View view = this.a;
            if (view != null) {
                view.setVisibility(isEmpty ? 0 : 8);
            }
        }

        public final void a(EnumC0076a enumC0076a) {
            kotlin.jvm.internal.l.d(enumC0076a, "type");
            this.b.add(enumC0076a);
            a();
        }

        public final void b(EnumC0076a enumC0076a) {
            kotlin.jvm.internal.l.d(enumC0076a, "type");
            this.b.remove(enumC0076a);
            a();
        }
    }

    private final void a(a.EnumC0076a enumC0076a) {
        this.h.a(enumC0076a);
    }

    private final void b(a.EnumC0076a enumC0076a) {
        this.h.b(enumC0076a);
    }
}
