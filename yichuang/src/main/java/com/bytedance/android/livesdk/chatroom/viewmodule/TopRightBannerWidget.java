package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.event.TopRightBannerAdjustEvent;
import com.bytedance.android.livesdk.chatroom.model.i;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.af;
import com.bytedance.android.livesdk.message.model.ag;
import com.bytedance.android.livesdk.message.model.ah;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.bh;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: TopRightBannerWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 72\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u000278B\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0012\u0010\u001c\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u001a\u0010\u001f\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010\"\u001a\u00020\u00172\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$H\u0002J\u0012\u0010&\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010\u0004H\u0016J\u001f\u0010(\u001a\u00020\u00172\u0010\u0010)\u001a\f\u0012\u0006\b\u0001\u0012\u00020+\u0018\u00010*H\u0016¢\u0006\u0002\u0010,J\u001f\u0010-\u001a\u00020\u00172\u0010\u0010)\u001a\f\u0012\u0006\b\u0001\u0012\u00020+\u0018\u00010*H\u0016¢\u0006\u0002\u0010,J\u0012\u0010.\u001a\u00020\u00172\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00101\u001a\u00020\u0017H\u0016J\u0018\u00102\u001a\u00020\u00172\u0006\u00103\u001a\u00020!2\u0006\u00104\u001a\u00020!H\u0002J\b\u00105\u001a\u00020\u0017H\u0002J\u0012\u00105\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\n\u00106\u001a\u0004\u0018\u00010\u0019H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/TopRightBannerWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "isAnchor", "", "mAnimateView", "Landroid/widget/ImageView;", "mBannerAnimation", "Landroid/animation/AnimatorSet;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "staticContainer", "Landroid/widget/LinearLayout;", "webView", "Landroid/webkit/WebView;", "webViewRecord", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "endAnimator", "", "animator", "Landroid/animation/Animator;", "getLayoutId", "", "loadBanners", "bannerInfo", "Lcom/bytedance/android/livesdk/chatroom/model/BannerInRoomCollection$BannerInfo;", "loadDynamicBanner", IHostAction.BUNDLE_URL, "", "loadStaticBanners", "banners", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/BannerInRoom;", "onChanged", "kvData", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "sendLog", "bannerId", "eventName", "showBannerAnimation", "startShowAnimation", "Companion", "SendGiftData", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TopRightBannerWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, com.ss.ugc.live.b.a.c_.g {

    @Deprecated
    public static final a a = new a(null);
    private com.bytedance.android.live.browser.webview.e b;
    private LinearLayout c;
    private WebView d;
    private com.ss.ugc.live.b.a.c_.d e;
    private Room f;
    private boolean g;
    private ImageView h;
    private AnimatorSet i;

    public Animator startShowAnimation() {
        return null;
    }

    /* compiled from: TopRightBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "data", "Lcom/bytedance/android/livesdk/banner/InRoomBannerManager$Data;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<InRoomBannerManager.Data> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((InRoomBannerManager.Data) ZeusTransformUtils.preCheckCast(obj, InRoomBannerManager.Data.class, "com.byted.broadcast.lite"));
        }

        public final void a(InRoomBannerManager.Data data) {
            TopRightBannerWidget.this.b(data.getData().c());
        }
    }

    /* compiled from: TopRightBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/TopRightBannerAdjustEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<TopRightBannerAdjustEvent> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((TopRightBannerAdjustEvent) ZeusTransformUtils.preCheckCast(obj, TopRightBannerAdjustEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(TopRightBannerAdjustEvent topRightBannerAdjustEvent) {
            UIUtils.updateLayout((View) ZeusTransformUtils.preCheckCast(TopRightBannerWidget.this.d, View.class, "com.byted.broadcast.lite"), an.a(topRightBannerAdjustEvent.getNewWidth()), -3);
        }
    }

    /* compiled from: TopRightBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/TopRightBannerWidget$Companion;", "", "()V", "DYNAMIC_BANNER_HEIGHT", "", "DYNAMIC_BANNER_MARGIN_DP", "DYNAMIC_BANNER_SIZE", "DYNAMIC_BANNER_WIDTH", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public static final /* synthetic */ LinearLayout d(TopRightBannerWidget topRightBannerWidget) {
        LinearLayout linearLayout = topRightBannerWidget.c;
        if (linearLayout == null) {
            kotlin.jvm.internal.l.c("staticContainer");
        }
        return linearLayout;
    }

    public static final /* synthetic */ ImageView e(TopRightBannerWidget topRightBannerWidget) {
        ImageView imageView = topRightBannerWidget.h;
        if (imageView == null) {
            kotlin.jvm.internal.l.c("mAnimateView");
        }
        return imageView;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        if (com.bytedance.android.live.core.utils.l.c(this.dataCenter) || com.bytedance.android.live.core.utils.l.d(this.dataCenter)) {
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

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0055, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.lang.Object[] r6) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.TopRightBannerWidget.b(java.lang.Object[]):void");
    }

    public void a_() {
        com.ss.ugc.live.b.a.c_.d dVar = this.e;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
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

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.bytedance.android.livesdk.user.f user;
        com.bytedance.android.livesdk.user.f user2;
        IGiftService iGiftService;
        com.bytedance.android.livesdk.gift.model.c findGiftById;
        String str;
        String str2;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, bh.class) && ((bh) ZeusTransformUtils.preCheckCast(bVar2, bh.class, "com.byted.broadcast.lite")).b() == 2) {
            Object json = com.bytedance.android.livesdk.al.h.k().a().toJson((JsonElement) ZeusTransformUtils.preCheckCast(((bh) ZeusTransformUtils.preCheckCast(bVar2, bh.class, "com.byted.broadcast.lite")).a(), JsonElement.class, "com.byted.broadcast.lite"));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "refresh");
            jSONObject.put("data", json);
            JSONObject jSONObject2 = new JSONObject();
            com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
            str = "";
            if (ZeusTransformUtils.instanceOf(a2, t.class)) {
                String str3 = ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
                str = ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).a().get("source"), String.class, "com.byted.broadcast.lite") : "";
                HashMap hashMap = new HashMap();
                com.bytedance.android.livesdk.log.k.a(str3, str, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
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
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bb.class)) {
            if (((bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite")).i() == null || com.bytedance.android.live.m.e.a(IUserService.class) == null || (user2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user()) == null) {
                return;
            }
            String b = user2.b();
            kotlin.jvm.internal.l.b(((bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite")).i(), "message.fromUser");
            if ((!kotlin.jvm.internal.l.a(b, r6.getId())) || (iGiftService = (IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")) == null || (findGiftById = iGiftService.findGiftById(((bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite")).g())) == null) {
                return;
            }
            if (!(findGiftById.getType() == 1 && ((bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite")).l() == 1) && findGiftById.getType() == 1) {
                return;
            }
            HashMap hashMap3 = new HashMap();
            List list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            list2.add(new SendGiftData(((bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite")).g(), ((bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite")).h()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite")).put("gift_list", list2);
            ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).sendEventToAllJsBridges("H5_sendGiftStatusChange", com.bytedance.android.livesdk.al.h.k().a().toJson(hashMap3).toString());
            return;
        }
        if (!ZeusTransformUtils.instanceOf(bVar2, af.class) || ((af) ZeusTransformUtils.preCheckCast(bVar2, af.class, "com.byted.broadcast.lite")).f() == null || com.bytedance.android.live.m.e.a(IUserService.class) == null || (user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user()) == null) {
            return;
        }
        String b2 = user.b();
        kotlin.jvm.internal.l.b(((af) ZeusTransformUtils.preCheckCast(bVar2, af.class, "com.byted.broadcast.lite")).f(), "message.fromUser");
        if (!kotlin.jvm.internal.l.a(b2, r6.getId())) {
            return;
        }
        HashMap hashMap4 = new HashMap();
        HashMap hashMap5 = new HashMap();
        List list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        ag j = ((af) ZeusTransformUtils.preCheckCast(bVar2, af.class, "com.byted.broadcast.lite")).j();
        List<ah> a3 = j != null ? j.a() : null;
        if (a3 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a3, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ah ahVar = (ah) ZeusTransformUtils.preCheckCast(it.next(), ah.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(ahVar, "it");
                if (hashMap5.containsKey(String.valueOf(ahVar.c()))) {
                    Integer num = (Integer) ZeusTransformUtils.preCheckCast(hashMap5.get(String.valueOf(ahVar.c())), Integer.class, "com.byted.broadcast.lite");
                    hashMap5.put(String.valueOf(ahVar.c()), Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                } else {
                    hashMap5.put(String.valueOf(ahVar.c()), 1);
                }
            }
        }
        Iterator it2 = ((Map) ZeusTransformUtils.preCheckCast(hashMap5, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
            list3.add(new SendGiftData(Long.parseLong((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")), ((Number) ZeusTransformUtils.preCheckCast(entry.getValue(), Number.class, "com.byted.broadcast.lite")).intValue()));
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap4, Map.class, "com.byted.broadcast.lite")).put("gift_list", list3);
        ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).sendEventToAllJsBridges("H5_sendGiftStatusChange", com.bytedance.android.livesdk.al.h.k().a().toJson(hashMap4).toString());
    }

    /* compiled from: TopRightBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/TopRightBannerWidget$SendGiftData;", "", "gift_id", "", "count", "", "(JI)V", "getCount", "()I", "setCount", "(I)V", "getGift_id", "()J", "setGift_id", "(J)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.TopRightBannerWidget$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class SendGiftData {

        /* renamed from: a, reason: from toString */
        @SerializedName("gift_id")
        private long gift_id;

        /* renamed from: b, reason: from toString */
        @SerializedName("count")
        private int count;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, SendGiftData.class)) {
                return false;
            }
            SendGiftData sendGiftData = (SendGiftData) ZeusTransformUtils.preCheckCast(other, SendGiftData.class, "com.byted.broadcast.lite");
            return this.gift_id == sendGiftData.gift_id && this.count == sendGiftData.count;
        }

        public int hashCode() {
            return (hashCode.hashCode(this.gift_id) * 31) + this.count;
        }

        public String toString() {
            return "SendGiftData(gift_id=" + this.gift_id + ", count=" + this.count + ")";
        }

        public SendGiftData(long j, int i) {
            this.gift_id = j;
            this.count = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x004e, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(com.bytedance.android.livesdk.chatroom.model.i.a r6) {
        /*
            r5 = this;
            boolean r0 = r5.w()
            r1 = 0
            java.lang.String r2 = "com.byted.broadcast.lite"
            if (r0 != 0) goto L5f
            boolean r0 = r5.w()
            boolean r0 = com.bytedance.android.livesdk.utils.b.a.a(r0)
            if (r0 == 0) goto L50
            com.bytedance.ies.sdk.widgets.a r0 = r5.dataCenter
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            java.lang.String r4 = "data_is_hiding_landscape_buttons"
            java.lang.Object r0 = r0.b(r4, r3)
            java.lang.String r3 = "dataCenter.get(WidgetCon…LANDSCAPE_BUTTONS, false)"
            kotlin.jvm.internal.l.b(r0, r3)
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L50
            com.bytedance.android.livesdk.ao.c<java.lang.Boolean> r0 = com.bytedance.android.livesdk.ao.b.du
            java.lang.String r3 = "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE"
            kotlin.jvm.internal.l.b(r0, r3)
            java.lang.Object r0 = r0.getValue()
            java.lang.String r3 = "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE.value"
            kotlin.jvm.internal.l.b(r0, r3)
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5f
        L50:
            android.view.ViewGroup r0 = r5.containerView
            java.lang.Class<android.view.View> r3 = android.view.View.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
            android.view.View r0 = (android.view.View) r0
            r3 = 8
            com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r3)
        L5f:
            if (r6 == 0) goto L8c
            java.lang.String r0 = r6.a()
            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L75
            int r0 = r0.length()
            if (r0 != 0) goto L76
        L75:
            r1 = 1
        L76:
            if (r1 == 0) goto L80
            java.util.List r6 = r6.b()
            r5.a(r6)
            goto L8c
        L80:
            java.lang.String r0 = r6.a()
            java.lang.String r1 = "bannerInfo.url"
            kotlin.jvm.internal.l.b(r0, r1)
            r5.a(r6, r0)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.TopRightBannerWidget.a(com.bytedance.android.livesdk.chatroom.model.i$a):void");
    }

    private final void a(List<BannerInRoom> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 != null) {
            LinearLayout linearLayout = this.c;
            if (linearLayout == null) {
                kotlin.jvm.internal.l.c("staticContainer");
            }
            linearLayout.removeAllViews();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                BannerInRoom bannerInRoom = (BannerInRoom) ZeusTransformUtils.preCheckCast(it.next(), BannerInRoom.class, "com.byted.broadcast.lite");
                LayoutInflater from = LayoutInflater.from(this.context);
                int mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_item_top_right_banner, "layout", "ttlive_item_top_right_banner");
                LinearLayout linearLayout2 = this.c;
                if (linearLayout2 == null) {
                    kotlin.jvm.internal.l.c("staticContainer");
                }
                View inflate = ZeusTransformUtils.inflate(from, mapRes, (ViewGroup) ZeusTransformUtils.preCheckCast(linearLayout2, ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon")), ImageView.class, "com.byted.broadcast.lite"), bannerInRoom.getImage());
                LinearLayout linearLayout3 = this.c;
                if (linearLayout3 == null) {
                    kotlin.jvm.internal.l.c("staticContainer");
                }
                linearLayout3.setVisibility(0);
                LinearLayout linearLayout4 = this.c;
                if (linearLayout4 == null) {
                    kotlin.jvm.internal.l.c("staticContainer");
                }
                linearLayout4.addView(inflate);
                inflate.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(bannerInRoom, this), View.OnClickListener.class, "com.byted.broadcast.lite"));
                a(String.valueOf(bannerInRoom.getId()), "live_banner_show");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TopRightBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/chatroom/viewmodule/TopRightBannerWidget$loadStaticBanners$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements View.OnClickListener {
        final /* synthetic */ BannerInRoom a;
        final /* synthetic */ TopRightBannerWidget b;

        e(BannerInRoom bannerInRoom, TopRightBannerWidget topRightBannerWidget) {
            this.a = bannerInRoom;
            this.b = topRightBannerWidget;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.livesdk.chatroom.helper.b.a(this.b.context, this.a);
            this.b.a(String.valueOf(this.a.getId()), "live_banner_click");
        }
    }

    private final void a(i.a aVar, String str) {
        WebView webView;
        if (this.b == null) {
            TopRightBannerWidget topRightBannerWidget = (TopRightBannerWidget) ZeusTransformUtils.preCheckCast(this, TopRightBannerWidget.class, "com.byted.broadcast.lite");
            IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
            Context context = topRightBannerWidget.context;
            if (context != null) {
                com.bytedance.android.live.browser.webview.e createWebViewRecord = iBrowserService.createWebViewRecord((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), (IBrowserService.d) ZeusTransformUtils.preCheckCast(new c(aVar), IBrowserService.d.class, "com.byted.broadcast.lite"), (IBrowserService.c) ZeusTransformUtils.preCheckCast(new d(), IBrowserService.c.class, "com.byted.broadcast.lite"));
                topRightBannerWidget.d = createWebViewRecord.a();
                topRightBannerWidget.b = createWebViewRecord;
                ab abVar = ab.a;
            } else {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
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
            webView3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(an.a(112.0f), an.a(36.0f)), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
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
        com.bytedance.android.live.browser.webview.e eVar = this.b;
        if (eVar != null) {
            eVar.a(str);
        }
    }

    /* compiled from: TopRightBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/TopRightBannerWidget$loadDynamicBanner$1$1", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "onPageFinished", "", "webView", "Landroid/webkit/WebView;", IHostAction.BUNDLE_URL, "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements IBrowserService.d {
        final /* synthetic */ i.a b;

        c(i.a aVar) {
            this.b = aVar;
        }

        public void onPageFinished(WebView webView, String url) {
            kotlin.jvm.internal.l.d(webView, "webView");
            kotlin.jvm.internal.l.d(url, IHostAction.BUNDLE_URL);
            JSONObject jSONObject = new JSONObject();
            i.a aVar = this.b;
            jSONObject.put("data", ac.a(aVar != null ? aVar.b() : null));
            jSONObject.put("type", "init");
            com.bytedance.android.live.browser.webview.e eVar = TopRightBannerWidget.this.b;
            if (eVar != null) {
                eVar.a("H5_roomStatusChange", jSONObject);
            }
        }
    }

    /* compiled from: TopRightBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/TopRightBannerWidget$loadDynamicBanner$1$2", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "onReceiveError", "", "webView", "Landroid/webkit/WebView;", IHostAction.BUNDLE_URL, "", "msg", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements IBrowserService.c {
        d() {
        }

        public void onReceiveError(WebView webView, String url, String msg) {
            kotlin.jvm.internal.l.d(webView, "webView");
            kotlin.jvm.internal.l.d(url, IHostAction.BUNDLE_URL);
            kotlin.jvm.internal.l.d(msg, "msg");
            View view = TopRightBannerWidget.this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            view.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("banner_id", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "topright");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("room_orientation", w() ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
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
        Log.d("TopRightBanner", "showBannerAnimation: enter");
        if (aVar == null) {
            Log.d("TopRightBanner", "showBannerAnimation: empty data");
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
            LinearLayout linearLayout2 = this.c;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.l.c("staticContainer");
            }
            linearLayout2.removeAllViews();
            if (w()) {
                return;
            }
            if (com.bytedance.android.livesdk.utils.b.a.a(w())) {
                Object b = this.dataCenter.b("data_is_hiding_landscape_buttons", false);
                kotlin.jvm.internal.l.b(b, "dataCenter.get(WidgetCon…LANDSCAPE_BUTTONS, false)");
                if (!((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.du;
                    kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE");
                    Boolean value = cVar.getValue();
                    kotlin.jvm.internal.l.b(value, "LivePluginProperties.LANDSCAPE_BLOCK_ENABLE.value");
                    if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        return;
                    }
                }
            }
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), 8);
            return;
        }
        if (aVar.c() != null) {
            Room room = this.f;
            if (room == null) {
                kotlin.jvm.internal.l.c("room");
            }
            if (room.getStreamType() == LiveMode.VIDEO) {
                ImageView imageView2 = this.h;
                if (imageView2 == null) {
                    kotlin.jvm.internal.l.c("mAnimateView");
                }
                imageView2.setVisibility(0);
                LinearLayout linearLayout3 = this.c;
                if (linearLayout3 == null) {
                    kotlin.jvm.internal.l.c("staticContainer");
                }
                linearLayout3.setVisibility(8);
                a(aVar);
                ImageView imageView3 = this.h;
                if (imageView3 == null) {
                    kotlin.jvm.internal.l.c("mAnimateView");
                }
                com.bytedance.android.livesdk.chatroom.utils.l.a(imageView3, aVar.c(), (z.a) ZeusTransformUtils.preCheckCast(new h(), z.a.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        Log.d("TopRightBanner", "showBannerAnimation: load data");
        a(aVar);
    }

    /* compiled from: TopRightBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/TopRightBannerWidget$showBannerAnimation$1", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements z.a {
        public void a(ImageModel imageModel) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
        }

        h() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
            TopRightBannerWidget.this.b();
        }

        public void a(ImageModel imageModel, Exception exc) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
            kotlin.jvm.internal.l.d(exc, "e");
            TopRightBannerWidget.d(TopRightBannerWidget.this).setVisibility(0);
            TopRightBannerWidget.e(TopRightBannerWidget.this).setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        ImageView imageView = this.h;
        if (imageView == null) {
            kotlin.jvm.internal.l.c("mAnimateView");
        }
        ViewParent parent = imageView.getParent();
        if (parent == null) {
            throw new u("null cannot be cast to non-null type android.view.View");
        }
        int width = ((View) ZeusTransformUtils.preCheckCast(parent, View.class, "com.byted.broadcast.lite")).getWidth();
        if (this.h == null) {
            kotlin.jvm.internal.l.c("mAnimateView");
        }
        float width2 = ((width - r3.getWidth()) * 0.5f) + an.a(10.0f);
        if (this.h == null) {
            kotlin.jvm.internal.l.c("mAnimateView");
        }
        float height = (r5.getHeight() * 0.8f) + an.a(10.0f);
        ImageView imageView2 = this.h;
        if (imageView2 == null) {
            kotlin.jvm.internal.l.c("mAnimateView");
        }
        if (imageView2.getParent() == null) {
            throw new u("null cannot be cast to non-null type android.view.View");
        }
        float height2 = height - ((View) ZeusTransformUtils.preCheckCast(r3, View.class, "com.byted.broadcast.lite")).getHeight();
        a((Animator) ZeusTransformUtils.preCheckCast(this.i, Animator.class, "com.byted.broadcast.lite"));
        ImageView imageView3 = this.h;
        if (imageView3 == null) {
            kotlin.jvm.internal.l.c("mAnimateView");
        }
        AnimatorSet a2 = com.bytedance.android.livesdk.utils.h.a((View) ZeusTransformUtils.preCheckCast(imageView3, View.class, "com.byted.broadcast.lite"), width2, height2, (Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new i(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        this.i = a2;
        if (a2 != null) {
            a2.start();
        }
    }

    /* compiled from: TopRightBannerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/TopRightBannerWidget$showBannerAnimation$2", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        i() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            TopRightBannerWidget.e(TopRightBannerWidget.this).setVisibility(8);
            TopRightBannerWidget.d(TopRightBannerWidget.this).setVisibility(0);
        }
    }

    private final void a(Animator animator) {
        if (animator != null) {
            animator.removeAllListeners();
            animator.end();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x009f, code lost:
    
        if (com.bytedance.android.livesdk.utils.b.a.a(w()) != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.bytedance.ies.sdk.widgets.d r7) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.TopRightBannerWidget.a(com.bytedance.ies.sdk.widgets.d):void");
    }
}
