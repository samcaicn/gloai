package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.model.i;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.bh;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.google.gson.JsonElement;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: TopLeftActivityBannerWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 22\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u00012B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0007H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u00162\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0002J\u0012\u0010 \u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u0004H\u0016J\u001f\u0010\"\u001a\u00020\u00162\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020%\u0018\u00010$H\u0016¢\u0006\u0002\u0010&J\u001f\u0010'\u001a\u00020\u00162\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020%\u0018\u00010$H\u0016¢\u0006\u0002\u0010&J\u0012\u0010(\u001a\u00020\u00162\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020\u0016H\u0016J\u0018\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u001bH\u0002J\u0012\u0010/\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\n\u00100\u001a\u0004\u0018\u000101H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/TopLeftActivityBannerWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "isAnchor", "", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "staticContainer", "Landroid/widget/LinearLayout;", "webView", "Landroid/webkit/WebView;", "webViewRecord", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "canShow", "getLayoutId", "", "loadBanners", "", "bannerInfo", "Lcom/bytedance/android/livesdk/chatroom/model/BannerInRoomCollection$BannerInfo;", "loadDynamicBanner", IHostAction.BUNDLE_URL, "", "loadStaticBanners", "banners", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/BannerInRoom;", "onChanged", "kvData", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "sendLog", "bannerId", "eventName", "showBannerAnimation", "startShowAnimation", "Landroid/animation/Animator;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TopLeftActivityBannerWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, com.ss.ugc.live.b.a.c_.g {

    @Deprecated
    public static final a a = new a(null);
    private com.bytedance.android.live.browser.webview.e b;
    private LinearLayout c;
    private WebView d;
    private com.ss.ugc.live.b.a.c_.d e;
    private Room f;
    private boolean g;

    public Animator startShowAnimation() {
        return null;
    }

    /* compiled from: TopLeftActivityBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "data", "Lcom/bytedance/android/livesdk/banner/InRoomBannerManager$Data;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<InRoomBannerManager.Data> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((InRoomBannerManager.Data) ZeusTransformUtils.preCheckCast(obj, InRoomBannerManager.Data.class, "com.byted.broadcast.lite"));
        }

        public final void a(InRoomBannerManager.Data data) {
            com.bytedance.android.livesdk.chatroom.model.i data2 = data.getData();
            if (data2.f() == null && TopLeftActivityBannerWidget.this.c()) {
                TopLeftActivityBannerWidget.this.b(data2.e());
            }
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: TopLeftActivityBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/TopLeftActivityBannerWidget$Companion;", "", "()V", "DEFAULT_IMAGE_HEIGHT", "", "getDEFAULT_IMAGE_HEIGHT", "()I", "DYNAMIC_BANNER_SIZE_DP", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int a() {
            return an.a(22.0f);
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_top_left_activity_banner, "layout", "ttlive_widget_top_left_activity_banner");
    }

    public void a(Object[] objArr) {
        this.c = (LinearLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.static_container, "id", "static_container")), LinearLayout.class, "com.byted.broadcast.lite");
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_animation, "id", "iv_animation")), HSImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(hSImageView, "contentView.iv_animation");
        hSImageView.setVisibility(8);
        View view2 = this.contentView;
        kotlin.jvm.internal.l.b(view2, "contentView");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.common_banner_hint_view, "id", "common_banner_hint_view")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "contentView.common_banner_hint_view");
        textView.setVisibility(8);
    }

    public void b(Object[] objArr) {
        y yVar;
        this.f = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", new Room()), Room.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        this.g = com.bytedance.android.live.core.utils.l.a(aVar).c();
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.e = dVar;
        if (dVar != null) {
            dVar.a(MessageType.IN_ROOM_BANNER_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        this.dataCenter.a("data_pre_show_keyboard", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_xt_landscape_tab_change", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_keyboard_status", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_in_room_banner_manager", (Object) null), InRoomBannerManager.class, "com.byted.broadcast.lite");
        if (inRoomBannerManager != null) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            Observable<InRoomBannerManager.Data> a2 = inRoomBannerManager.a(room != null ? Long.valueOf(room.getId()) : null);
            if (a2 == null || (yVar = (y) ZeusTransformUtils.preCheckCast(a2.as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            yVar.a((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean c() {
        Object b2 = this.dataCenter.b("data_live_scene_shown", false);
        kotlin.jvm.internal.l.b(b2, "dataCenter.get(WidgetCon…_LIVE_SCENE_SHOWN, false)");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.dataCenter.b("cmd_update_live_challenge", (Object) null) == null) {
            Object b3 = this.dataCenter.b("cmd_update_live_hotspot_show", false);
            kotlin.jvm.internal.l.b(b3, "dataCenter.get(WidgetCon…LIVE_HOTSPOT_SHOW, false)");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(b3, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (this.f == null || com.bytedance.android.live.m.e.a(IMicRoomService.class) == null || !((IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite")).isMicRoom(this.f))) {
                return true;
            }
        }
        return false;
    }

    public void a_() {
        com.ss.ugc.live.b.a.c_.d dVar = this.e;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.removeView((View) ZeusTransformUtils.preCheckCast(this.d, View.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.browser.webview.e eVar = this.b;
        if (eVar != null) {
            eVar.e();
        }
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String log_pb;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, bh.class) && ((bh) ZeusTransformUtils.preCheckCast(bVar2, bh.class, "com.byted.broadcast.lite")).b() == 2) {
            String json = com.bytedance.android.livesdk.al.h.k().a().toJson((JsonElement) ZeusTransformUtils.preCheckCast(((bh) ZeusTransformUtils.preCheckCast(bVar2, bh.class, "com.byted.broadcast.lite")).a(), JsonElement.class, "com.byted.broadcast.lite"));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "refresh");
            jSONObject.put("data", json);
            JSONObject jSONObject2 = new JSONObject();
            com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
            String str6 = "";
            if (ZeusTransformUtils.instanceOf(a2, t.class)) {
                String str7 = ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
                String str8 = ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().get("source"), String.class, "com.byted.broadcast.lite") : "";
                HashMap hashMap = new HashMap();
                com.bytedance.android.livesdk.log.k.a(str7, str8, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
                str2 = (String) ZeusTransformUtils.preCheckCast(hashMap.get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
                str = (String) ZeusTransformUtils.preCheckCast(hashMap.get("enter_method"), String.class, "com.byted.broadcast.lite");
            } else {
                str = "";
                str2 = str;
            }
            JSONObject put = jSONObject2.put("enter_from_merge", str2).put("enter_method", str).put("event_page", this.g ? "live_take_detail" : "live_detail");
            Room room = this.f;
            if (room == null || (str3 = String.valueOf(room.getId())) == null) {
                str3 = "";
            }
            JSONObject put2 = put.put(DefaultLivePlayerActivity.ROOM_ID, str3);
            Room room2 = this.f;
            if (room2 == null || (str4 = room2.getOwnerUserId()) == null) {
                str4 = "";
            }
            JSONObject put3 = put2.put("anchor_id", str4);
            Room room3 = this.f;
            if (room3 == null || (str5 = room3.getRequestId()) == null) {
                str5 = "";
            }
            JSONObject put4 = put3.put("request_id", str5);
            Room room4 = this.f;
            if (room4 != null && (log_pb = room4.getLog_pb()) != null) {
                str6 = log_pb;
            }
            put4.put(DefaultLivePlayerActivity.LOG_PB, str6);
            jSONObject.put("log", jSONObject2);
            com.bytedance.android.live.browser.webview.e eVar = this.b;
            if (eVar != null) {
                eVar.a("H5_roomStatusChange", jSONObject);
            }
        }
    }

    private final void a(i.a aVar) {
        if (aVar != null) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(aVar.a(), CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                a(aVar.b());
                return;
            }
            String a2 = aVar.a();
            kotlin.jvm.internal.l.b(a2, "bannerInfo.url");
            a(a2);
        }
    }

    private final void a(List<BannerInRoom> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null) {
            LinearLayout linearLayout = this.c;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                BannerInRoom bannerInRoom = (BannerInRoom) ZeusTransformUtils.preCheckCast(it.next(), BannerInRoom.class, "com.byted.broadcast.lite");
                View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_item_top_left_activity_banner, "layout", "ttlive_item_top_left_activity_banner"), (ViewGroup) ZeusTransformUtils.preCheckCast(this.c, ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
                if (inflate == null) {
                    throw new u("null cannot be cast to non-null type android.widget.ImageView");
                }
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(inflate, ImageView.class, "com.byted.broadcast.lite");
                ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(bannerInRoom.getImage(), (IHostFrescoHelper.GetBitmapCallBack) ZeusTransformUtils.preCheckCast(new e(imageView), IHostFrescoHelper.GetBitmapCallBack.class, "com.byted.broadcast.lite"));
                LinearLayout linearLayout2 = this.c;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                LinearLayout linearLayout3 = this.c;
                if (linearLayout3 != null) {
                    linearLayout3.addView((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"));
                }
                imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(bannerInRoom, this), View.OnClickListener.class, "com.byted.broadcast.lite"));
                a(String.valueOf(bannerInRoom.getId()), "live_banner_show");
            }
        }
    }

    /* compiled from: TopLeftActivityBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/TopLeftActivityBannerWidget$loadStaticBanners$1$1", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$GetBitmapCallBack;", "fail", "", "failObject", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$BitmapDataSource;", "onNewResultImpl", "bitmap", "Landroid/graphics/Bitmap;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements IHostFrescoHelper.GetBitmapCallBack {
        final /* synthetic */ ImageView a;

        e(ImageView imageView) {
            this.a = imageView;
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void onNewResultImpl(Bitmap bitmap) {
            Bitmap b;
            if (bitmap == null || (b = com.bytedance.android.livesdk.gift.effect.c.a.a.b(bitmap)) == null || b.isRecycled() || b.getWidth() == 0 || b.getHeight() == 0) {
                return;
            }
            int a = TopLeftActivityBannerWidget.a.a();
            int width = (b.getWidth() * a) / b.getHeight();
            this.a.getLayoutParams().width = width;
            this.a.getLayoutParams().height = a;
            Log.d("mukaikai", String.valueOf(width));
            this.a.setImageBitmap(b);
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void fail(IHostFrescoHelper.BitmapDataSource failObject) {
            Log.d("mukaikai", "fail");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TopLeftActivityBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/chatroom/viewmodule/TopLeftActivityBannerWidget$loadStaticBanners$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements View.OnClickListener {
        final /* synthetic */ BannerInRoom a;
        final /* synthetic */ TopLeftActivityBannerWidget b;

        d(BannerInRoom bannerInRoom, TopLeftActivityBannerWidget topLeftActivityBannerWidget) {
            this.a = bannerInRoom;
            this.b = topLeftActivityBannerWidget;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.livesdk.chatroom.helper.b.a(this.b.context, this.a);
            this.b.a(String.valueOf(this.a.getId()), "live_banner_click");
            View view2 = this.b.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            UIUtils.setViewVisibility((TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.common_banner_hint_view, "id", "common_banner_hint_view")), TextView.class, "com.byted.broadcast.lite"), 8);
        }
    }

    /* compiled from: TopLeftActivityBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/TopLeftActivityBannerWidget$loadDynamicBanner$1", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "onReceiveError", "", "webView", "Landroid/webkit/WebView;", IHostAction.BUNDLE_URL, "", "msg", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements IBrowserService.c {
        b() {
        }

        public void onReceiveError(WebView webView, String url, String msg) {
            kotlin.jvm.internal.l.d(webView, "webView");
            kotlin.jvm.internal.l.d(url, IHostAction.BUNDLE_URL);
            kotlin.jvm.internal.l.d(msg, "msg");
            View view = TopLeftActivityBannerWidget.this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            view.setVisibility(4);
        }
    }

    private final void a(String str) {
        WebView webView;
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        Context context = this.context;
        if (context == null) {
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
        com.bytedance.android.live.browser.webview.e createWebViewRecord = iBrowserService.createWebViewRecord((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), (IBrowserService.d) null, (IBrowserService.c) ZeusTransformUtils.preCheckCast(new b(), IBrowserService.c.class, "com.byted.broadcast.lite"));
        this.d = createWebViewRecord.a();
        this.b = createWebViewRecord;
        if (Build.VERSION.SDK_INT <= 19 && (webView = this.d) != null) {
            webView.setLayerType(1, null);
        }
        WebView webView2 = this.d;
        if (webView2 != null) {
            webView2.setBackgroundColor(0);
        }
        WebView webView3 = this.d;
        if (webView3 != null) {
            webView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(an.a(64.0f), an.a(64.0f)), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        LinearLayout linearLayout2 = this.c;
        if (linearLayout2 != null) {
            linearLayout2.addView((View) ZeusTransformUtils.preCheckCast(this.d, View.class, "com.byted.broadcast.lite"));
        }
        LinearLayout linearLayout3 = this.c;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        WebView webView4 = this.d;
        if (webView4 != null) {
            webView4.setOnTouchListener((View.OnTouchListener) ZeusTransformUtils.preCheckCast(new c(str), View.OnTouchListener.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.browser.webview.e eVar = this.b;
        if (eVar != null) {
            eVar.a(str);
        }
        a(str, "live_banner_show");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TopLeftActivityBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "event", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements View.OnTouchListener {
        final /* synthetic */ String b;

        c(String str) {
            this.b = str;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            TopLeftActivityBannerWidget.this.a(this.b, "live_banner_click");
            kotlin.jvm.internal.l.b(motionEvent, "event");
            if (motionEvent.getAction() != 0) {
                return false;
            }
            View view2 = TopLeftActivityBannerWidget.this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            UIUtils.setViewVisibility((TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.common_banner_hint_view, "id", "common_banner_hint_view")), TextView.class, "com.byted.broadcast.lite"), 8);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("banner_id", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "topleft");
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Object[] objArr = new Object[3];
        objArr[0] = Room.class;
        objArr[1] = new s().b("live_function").a(this.g ? "live_take_detail" : "live_detail");
        objArr[2] = new v();
        a2.a(str2, map, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(i.a aVar) {
        if (aVar == null) {
            LinearLayout linearLayout = this.c;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.c;
            if (linearLayout2 != null) {
                linearLayout2.removeAllViews();
                return;
            }
            return;
        }
        a(aVar);
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.a(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        String a2 = dVar.a();
        int hashCode = a2.hashCode();
        if (hashCode != -1357019912) {
            if (hashCode != 1060055221 || !a2.equals("data_keyboard_status")) {
                return;
            }
        } else if (!a2.equals("data_pre_show_keyboard")) {
            return;
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite");
        if (bool == null) {
            kotlin.jvm.internal.l.a();
        }
        if (bool.booleanValue()) {
            View view = this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            view.setVisibility(8);
        } else {
            View view2 = this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            view2.setVisibility(0);
        }
    }
}
