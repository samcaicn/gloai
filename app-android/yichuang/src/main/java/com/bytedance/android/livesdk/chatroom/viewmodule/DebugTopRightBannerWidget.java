package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ac;
import com.bytedance.android.live.core.utils.ae;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.model.i;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bh;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.b.t;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.google.gson.JsonElement;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: DebugTopRightBannerWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 62\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u00016B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0012\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u0012\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0012\u0010#\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0012\u0010$\u001a\u00020\u00172\b\u0010%\u001a\u0004\u0018\u00010\u0004H\u0016J\u001f\u0010&\u001a\u00020\u00172\u0010\u0010'\u001a\f\u0012\u0006\b\u0001\u0012\u00020)\u0018\u00010(H\u0016¢\u0006\u0002\u0010*J\u001f\u0010+\u001a\u00020\u00172\u0010\u0010'\u001a\f\u0012\u0006\b\u0001\u0012\u00020)\u0018\u00010(H\u0016¢\u0006\u0002\u0010*J\u0012\u0010,\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\b\u0010/\u001a\u00020\u0017H\u0016J\u0018\u00100\u001a\u00020\u00172\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000202H\u0002J\u0012\u00104\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u00105\u001a\u00020\u0019H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/DebugTopRightBannerWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "isAnchor", "", "mAnimateView", "Landroid/widget/ImageView;", "mBannerAnimation", "Landroid/animation/AnimatorSet;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "staticContainer", "Landroid/widget/LinearLayout;", "webView", "Landroid/webkit/WebView;", "webViewRecord", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "endAnimator", "", "animator", "Landroid/animation/Animator;", "getLayoutId", "", "isBroadcastAudio", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "isBroadcastVideo", "loadBanners", "bannerCollection", "Lcom/bytedance/android/livesdk/chatroom/model/BannerInRoomCollection;", "loadDynamicBanner", "onChanged", "kvData", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "sendLog", "bannerId", "", "eventName", "showBannerAnimation", "startShowAnimation", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DebugTopRightBannerWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, com.ss.ugc.live.b.a.c.g {

    @Deprecated
    public static final a a = new a(null);
    private com.bytedance.android.live.browser.webview.e b;
    private LinearLayout c;
    private WebView d;
    private com.ss.ugc.live.b.a.c.d e;
    private Room f;
    private boolean g;
    private ImageView h;
    private AnimatorSet i;

    /* compiled from: DebugTopRightBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "data", "Lcom/bytedance/android/livesdk/banner/InRoomBannerManager$Data;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<InRoomBannerManager.Data> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((InRoomBannerManager.Data) ZeusTransformUtils.preCheckCast(obj, InRoomBannerManager.Data.class, "com.byted.broadcast.lite"));
        }

        public final void a(InRoomBannerManager.Data data) {
            DebugTopRightBannerWidget.this.c(data.getData());
        }
    }

    /* compiled from: DebugTopRightBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/DebugTopRightBannerWidget$Companion;", "", "()V", "DYNAMIC_BANNER_HEIGHT", "", "DYNAMIC_BANNER_MARGIN_DP", "DYNAMIC_BANNER_SIZE", "DYNAMIC_BANNER_WIDTH", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public Animator startShowAnimation() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 0.0f).setDuration(500L);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f).setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially((Animator) ZeusTransformUtils.preCheckCast(duration, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(duration2, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.start();
        return (Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite");
    }

    public int getLayoutId() {
        if (a(this.dataCenter) || b(this.dataCenter)) {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_top_right_banner_new_style, "layout", "ttlive_widget_top_right_banner_new_style");
        }
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_top_right_banner, "layout", "ttlive_widget_top_right_banner");
    }

    public void a(Object[] objArr) {
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.static_container, "id", "static_container"));
        kotlin.jvm.internal.l.b(findViewById, "contentView.findViewById(R.id.static_container)");
        this.c = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_animation, "id", "iv_animation"));
        kotlin.jvm.internal.l.b(findViewById2, "contentView.findViewById(R.id.iv_animation)");
        this.h = (ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        y yVar;
        Object b2 = this.dataCenter.b("data_room", new Room());
        kotlin.jvm.internal.l.b(b2, "dataCenter.get(WidgetConstant.DATA_ROOM, Room())");
        this.f = (Room) ZeusTransformUtils.preCheckCast(b2, Room.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        this.g = com.bytedance.android.live.core.utils.l.a(aVar).c();
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a(MessageType.IN_ROOM_BANNER_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
            dVar.a(MessageType.ANCHOR_TASK_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        } else {
            dVar = null;
        }
        this.e = dVar;
        InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_in_room_banner_manager", (Object) null), InRoomBannerManager.class, "com.byted.broadcast.lite");
        if (inRoomBannerManager != null) {
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            kotlin.jvm.internal.l.b(aVar2, "dataCenter");
            Room a2 = com.bytedance.android.live.core.utils.l.a(aVar2).a();
            Observable<InRoomBannerManager.Data> a3 = inRoomBannerManager.a(a2 != null ? Long.valueOf(a2.getId()) : null);
            if (a3 != null && (yVar = (y) ZeusTransformUtils.preCheckCast(a3.as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")) != null) {
                yVar.a((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
            }
        }
        this.dataCenter.b("data_keyboard_status_douyin", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.b("cmd_pk_state_change", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        com.ss.ugc.live.b.a.c.d dVar = this.e;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c.g.class, "com.byted.broadcast.lite"));
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout == null) {
            kotlin.jvm.internal.l.c("staticContainer");
        }
        linearLayout.removeView((View) ZeusTransformUtils.preCheckCast(this.d, View.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.browser.webview.e eVar = this.b;
        if (eVar != null) {
            eVar.e();
        }
        this.b = (com.bytedance.android.live.browser.webview.e) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.browser.webview.e.class, "com.byted.broadcast.lite");
        a((Animator) ZeusTransformUtils.preCheckCast(this.i, Animator.class, "com.byted.broadcast.lite"));
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        String str;
        String str2;
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, bh.class)) {
            Object json = com.bytedance.android.livesdk.al.h.k().a().toJson((JsonElement) ZeusTransformUtils.preCheckCast(((bh) ZeusTransformUtils.preCheckCast(bVar2, bh.class, "com.byted.broadcast.lite")).a(), JsonElement.class, "com.byted.broadcast.lite"));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "refresh");
            jSONObject.put("data", json);
            JSONObject jSONObject2 = new JSONObject();
            com.bytedance.android.livesdk.u.b.i a2 = com.bytedance.android.livesdk.u.h.a().a(s.class);
            str = "";
            if (ZeusTransformUtils.instanceOf(a2, t.class)) {
                String str3 = ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
                str = ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().get("source"), String.class, "com.byted.broadcast.lite") : "";
                HashMap hashMap = new HashMap();
                com.bytedance.android.livesdk.u.k.a(str3, str, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
                str = (String) ZeusTransformUtils.preCheckCast(hashMap.get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
                str2 = (String) ZeusTransformUtils.preCheckCast(hashMap.get("enter_method"), String.class, "com.byted.broadcast.lite");
            } else {
                str2 = "";
            }
            JSONObject put = jSONObject2.put("enter_from_merge", str).put("enter_method", str2).put("event_page", this.g ? "live_take_detail" : "live_detail");
            Room room = this.f;
            if (room == null) {
                kotlin.jvm.internal.l.c("room");
            }
            JSONObject put2 = put.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
            Room room2 = this.f;
            if (room2 == null) {
                kotlin.jvm.internal.l.c("room");
            }
            JSONObject put3 = put2.put("anchor_id", room2.getOwnerUserId());
            Room room3 = this.f;
            if (room3 == null) {
                kotlin.jvm.internal.l.c("room");
            }
            JSONObject put4 = put3.put("request_id", room3.getRequestId());
            Room room4 = this.f;
            if (room4 == null) {
                kotlin.jvm.internal.l.c("room");
            }
            put4.put(DefaultLivePlayerActivity.LOG_PB, room4.getLog_pb());
            jSONObject.put("position", ((bh) ZeusTransformUtils.preCheckCast(bVar2, bh.class, "com.byted.broadcast.lite")).b());
            jSONObject.put("log", jSONObject2);
            com.bytedance.android.live.browser.webview.e eVar = this.b;
            if (eVar != null) {
                eVar.a("H5_roomStatusChange", jSONObject);
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, com.bytedance.android.livesdk.message.model.b.class)) {
            HashMap hashMap2 = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("action", Integer.valueOf(((com.bytedance.android.livesdk.message.model.b) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.b.class, "com.byted.broadcast.lite")).b));
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
            List<Object> list = ((com.bytedance.android.livesdk.message.model.b) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.b.class, "com.byted.broadcast.lite")).a;
            kotlin.jvm.internal.l.b(list, "message.taskRecords");
            map.put("task_records", list);
            String str4 = com.bytedance.android.livesdk.al.h.k().a().toJson(hashMap2).toString();
            com.bytedance.android.live.browser.webview.e eVar2 = this.b;
            if (eVar2 != null) {
                eVar2.a("H5_refreshTaskInfo", str4);
            }
        }
    }

    private final void a(com.bytedance.android.livesdk.chatroom.model.i iVar) {
        if (iVar != null) {
            b(iVar);
        }
    }

    private final void b(com.bytedance.android.livesdk.chatroom.model.i iVar) {
        WebView webView;
        if (this.b == null) {
            DebugTopRightBannerWidget debugTopRightBannerWidget = (DebugTopRightBannerWidget) ZeusTransformUtils.preCheckCast(this, DebugTopRightBannerWidget.class, "com.byted.broadcast.lite");
            IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
            Context context = debugTopRightBannerWidget.context;
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
            com.bytedance.android.live.browser.webview.e createWebViewRecord = iBrowserService.createWebViewRecord((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), (IBrowserService.d) ZeusTransformUtils.preCheckCast(new b(iVar), IBrowserService.d.class, "com.byted.broadcast.lite"));
            debugTopRightBannerWidget.d = createWebViewRecord.a();
            debugTopRightBannerWidget.b = createWebViewRecord;
            ab abVar = ab.a;
        }
        if (Build.VERSION.SDK_INT <= 19 && (webView = this.d) != null) {
            webView.setLayerType(1, null);
        }
        WebView webView2 = this.d;
        if (webView2 != null) {
            webView2.setBackgroundColor(0);
        }
        WebView webView3 = this.d;
        if (webView3 != null) {
            webView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(an.a(1.0f), an.a(1.0f)), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout == null) {
            kotlin.jvm.internal.l.c("staticContainer");
        }
        linearLayout.removeAllViews();
        if (this.d != null) {
            LinearLayout linearLayout2 = this.c;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.l.c("staticContainer");
            }
            linearLayout2.addView((View) ZeusTransformUtils.preCheckCast(this.d, View.class, "com.byted.broadcast.lite"));
        }
        LinearLayout linearLayout3 = this.c;
        if (linearLayout3 == null) {
            kotlin.jvm.internal.l.c("staticContainer");
        }
        linearLayout3.setVisibility(0);
        LinearLayout linearLayout4 = this.c;
        if (linearLayout4 == null) {
            kotlin.jvm.internal.l.c("staticContainer");
        }
        ae.d((View) ZeusTransformUtils.preCheckCast(linearLayout4, View.class, "com.byted.broadcast.lite"), -10);
        LinearLayout linearLayout5 = this.c;
        if (linearLayout5 == null) {
            kotlin.jvm.internal.l.c("staticContainer");
        }
        ae.e((View) ZeusTransformUtils.preCheckCast(linearLayout5, View.class, "com.byted.broadcast.lite"), 0);
        LinearLayout linearLayout6 = this.c;
        if (linearLayout6 == null) {
            kotlin.jvm.internal.l.c("staticContainer");
        }
        ae.f((View) ZeusTransformUtils.preCheckCast(linearLayout6, View.class, "com.byted.broadcast.lite"), 0);
        LinearLayout linearLayout7 = this.c;
        if (linearLayout7 == null) {
            kotlin.jvm.internal.l.c("staticContainer");
        }
        ae.g((View) ZeusTransformUtils.preCheckCast(linearLayout7, View.class, "com.byted.broadcast.lite"), 0);
        com.bytedance.android.live.browser.webview.e eVar = this.b;
        if (eVar != null) {
            SettingKey<String> settingKey = LiveConfigSettingKeys.LIVE_DEBUG_BANNER_URL;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_DEBUG_BANNER_URL");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LIVE_DEBUG_BANNER_URL.value");
            eVar.a((String) ZeusTransformUtils.preCheckCast(value, String.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: DebugTopRightBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/DebugTopRightBannerWidget$loadDynamicBanner$1$1", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "onPageFinished", "", "webView", "Landroid/webkit/WebView;", IHostAction.BUNDLE_URL, "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements IBrowserService.d {
        final /* synthetic */ com.bytedance.android.livesdk.chatroom.model.i b;

        b(com.bytedance.android.livesdk.chatroom.model.i iVar) {
            this.b = iVar;
        }

        public void onPageFinished(WebView webView, String url) {
            i.a b;
            i.a d;
            i.a c;
            kotlin.jvm.internal.l.d(webView, "webView");
            kotlin.jvm.internal.l.d(url, IHostAction.BUNDLE_URL);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject.put("type", "init");
            jSONObject.put("position", 2);
            com.bytedance.android.livesdk.chatroom.model.i iVar = this.b;
            List<BannerInRoom> list = null;
            jSONObject.put("data", ac.a((iVar == null || (c = iVar.c()) == null) ? null : c.b()));
            jSONObject2.put("type", "init");
            jSONObject2.put("position", 5);
            com.bytedance.android.livesdk.chatroom.model.i iVar2 = this.b;
            jSONObject2.put("data", ac.a((iVar2 == null || (d = iVar2.d()) == null) ? null : d.b()));
            jSONObject3.put("type", "init");
            jSONObject3.put("position", 1);
            com.bytedance.android.livesdk.chatroom.model.i iVar3 = this.b;
            if (iVar3 != null && (b = iVar3.b()) != null) {
                list = b.b();
            }
            jSONObject3.put("data", ac.a(list));
            com.bytedance.android.live.browser.webview.e eVar = DebugTopRightBannerWidget.this.b;
            if (eVar != null) {
                eVar.a("H5_roomStatusChange", jSONObject);
            }
            com.bytedance.android.live.browser.webview.e eVar2 = DebugTopRightBannerWidget.this.b;
            if (eVar2 != null) {
                eVar2.a("H5_roomStatusChange", jSONObject2);
            }
            com.bytedance.android.live.browser.webview.e eVar3 = DebugTopRightBannerWidget.this.b;
            if (eVar3 != null) {
                eVar3.a("H5_roomStatusChange", jSONObject3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(com.bytedance.android.livesdk.chatroom.model.i iVar) {
        Room room = this.f;
        if (room == null) {
            kotlin.jvm.internal.l.c("room");
        }
        if (room.getStreamType() == LiveMode.VIDEO) {
            ImageView imageView = this.h;
            if (imageView == null) {
                kotlin.jvm.internal.l.c("mAnimateView");
            }
            imageView.setVisibility(8);
            LinearLayout linearLayout = this.c;
            if (linearLayout == null) {
                kotlin.jvm.internal.l.c("staticContainer");
            }
            linearLayout.setVisibility(8);
            a(iVar);
            return;
        }
        a(iVar);
    }

    private final void a(Animator animator) {
        if (animator != null) {
            animator.removeAllListeners();
            animator.end();
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (!isViewValid() || dVar == null) {
            return;
        }
        String a2 = dVar.a();
        int hashCode = a2.hashCode();
        if (hashCode != -1540323875) {
            if (hashCode == 294674590 && a2.equals("data_keyboard_status_douyin")) {
                UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite"), true) ? 8 : 0);
                return;
            }
            return;
        }
        if (a2.equals("cmd_pk_state_change")) {
            JSONObject jSONObject = new JSONObject();
            com.bytedance.android.livesdk.chatroom.event.u uVar = (com.bytedance.android.livesdk.chatroom.event.u) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.chatroom.event.u.class, "com.byted.broadcast.lite");
            if (uVar != null && uVar.a == 0) {
                jSONObject.put("is_pk", 1);
                com.bytedance.android.live.browser.webview.e eVar = this.b;
                if (eVar != null) {
                    eVar.a("H5_PKStatusChange", jSONObject);
                    return;
                }
                return;
            }
            if (uVar == null || uVar.a != 1) {
                return;
            }
            jSONObject.put("is_pk", 0);
            com.bytedance.android.live.browser.webview.e eVar2 = this.b;
            if (eVar2 != null) {
                eVar2.a("H5_PKStatusChange", jSONObject);
            }
        }
    }

    private final boolean a(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return false;
        }
        return com.bytedance.android.live.core.utils.l.a(aVar).c() && ((LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite")) == LiveMode.VIDEO;
    }

    private final boolean b(com.bytedance.ies.sdk.widgets.a aVar) {
        if (aVar == null) {
            return false;
        }
        return com.bytedance.android.live.core.utils.l.a(aVar).c() && ((LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite")) == LiveMode.AUDIO;
    }
}
