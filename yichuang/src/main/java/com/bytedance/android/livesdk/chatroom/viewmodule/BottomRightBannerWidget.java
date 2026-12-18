package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.autodispose.v;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.event.be;
import com.bytedance.android.livesdk.chatroom.presenter.d;
import com.bytedance.android.livesdk.message.model.bh;
import com.bytedance.android.livesdk.message.model.de;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BottomRightBannerWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, d.a {
    private com.bytedance.android.livesdk.chatroom.presenter.d b;
    private com.bytedance.android.live.browser.webview.e c;
    private Room d;
    private boolean e;
    private com.bytedance.android.livesdk.chatroom.model.i f;
    private boolean g;
    private IBannerController h;
    public boolean a = false;
    private CompositeDisposable i = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_bottom_right_banner, "layout", "ttlive_widget_bottom_right_banner");
    }

    public void a(Object... objArr) {
        try {
            this.c = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).createWebViewRecord((Activity) ZeusTransformUtils.preCheckCast(this.context, Activity.class, "com.byted.broadcast.lite"), new IBrowserService.d() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BottomRightBannerWidget$wicOYeou4MSgAA2Tz1Smkjna9I8
                public final void onPageFinished(WebView webView, String str) {
                    BottomRightBannerWidget.this.a(webView, str);
                }
            }, new IBrowserService.c() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BottomRightBannerWidget$3Z8vyWWfDOW-xlJ5xt2rlROyXzo
                public final void onReceiveError(WebView webView, String str, String str2) {
                    BottomRightBannerWidget.this.a(webView, str, str2);
                }
            });
        } catch (Throwable th) {
            com.bytedance.android.live.core.b_.a.b("BottomRightBannerWidget", th);
        }
        if (this.c != null) {
            if (Build.VERSION.SDK_INT <= 19) {
                this.c.a().setLayerType(1, null);
            }
            this.c.a().setBackgroundColor(0);
            this.c.a().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            ((ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView, ViewGroup.class, "com.byted.broadcast.lite")).addView(this.c.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(WebView webView, String str) {
        a(webView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(WebView webView, String str, String str2) {
        this.contentView.setVisibility(4);
    }

    public void b(Object... objArr) {
        ViewGroup.LayoutParams layoutParams = this.contentView.getLayoutParams();
        if (this.a) {
            layoutParams.width = -1;
            layoutParams.height = -1;
        } else {
            layoutParams.width = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_top_left_large_banner_width, "dimen", "ttlive_top_left_large_banner_width"));
            layoutParams.height = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_top_left_large_banner_height, "dimen", "ttlive_top_left_large_banner_height"));
        }
        this.contentView.setLayoutParams(layoutParams);
        com.bytedance.android.live.browser.webview.e eVar = this.c;
        if (eVar != null) {
            eVar.a().setVisibility(4);
        }
        this.containerView.setVisibility(4);
        if (this.dataCenter.e("data_is_anchor") != null) {
            this.e = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        if (this.dataCenter.e("data_room") == null) {
            return;
        }
        this.d = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        CompositeDisposable compositeDisposable = this.i;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        com.bytedance.android.livesdk.chatroom.presenter.d dVar = new com.bytedance.android.livesdk.chatroom.presenter.d(this.d, this.e);
        this.b = dVar;
        dVar.a2((d.a) this);
        InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_in_room_banner_manager", (Object) null), InRoomBannerManager.class, "com.byted.broadcast.lite");
        if (inRoomBannerManager != null) {
            ((y) ZeusTransformUtils.preCheckCast(inRoomBannerManager.a(Long.valueOf(this.d.getId())).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BottomRightBannerWidget$j-B2t5jWV43Eyrnj_gM5iNxT8CE
                public final void accept(Object obj) {
                    BottomRightBannerWidget.this.a((InRoomBannerManager.Data) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$v452Wtfz1yf6_LHEcB96NCz87mY
                public final void accept(Object obj) {
                    BottomRightBannerWidget.this.a((Throwable) obj);
                }
            });
        }
        this.dataCenter.a("data_pre_show_keyboard", this).a("data_xt_landscape_tab_change", this).a("data_keyboard_status", this);
        a(com.bytedance.android.livesdk.TobGoldBoxHelper.b.class);
        ((v) ZeusTransformUtils.preCheckCast(TTLiveSDKContext.getHostService().g().i().onBackpressureLatest().filter(new Predicate() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BottomRightBannerWidget$8oxNiOhq_HM7-_rsGAFkAXTlIm4
            public final boolean test(Object obj) {
                boolean b;
                b = BottomRightBannerWidget.b((com.bytedance.android.live.base.model.user.l) obj);
                return b;
            }
        }).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), v.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BottomRightBannerWidget$eqp1c1g8TRuh9TgTEc92qFQKCIM
            public final void accept(Object obj) {
                BottomRightBannerWidget.this.a((com.bytedance.android.live.base.model.user.l) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InRoomBannerManager.Data data) throws Exception {
        a(data.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(com.bytedance.android.live.base.model.user.l lVar) throws Exception {
        return lVar.c() == h.a.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.live.base.model.user.l lVar) {
        if (lVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        int i = AnonymousClass1.a[lVar.c().ordinal()];
        try {
            jSONObject2.put("code", i != 1 ? i != 2 ? i != 3 ? IHostAction.IBeautyValueChangeService.GENDER_MALE : "3" : IHostAction.IBeautyValueChangeService.GENDER_ALL : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            jSONObject.put("args", jSONObject2);
            com.bytedance.android.live.browser.webview.e eVar = this.c;
            if (eVar != null) {
                eVar.a("H5_loginStatus", jSONObject);
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[h.a.values().length];
            a = iArr;
            try {
                iArr[h.a.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[h.a.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[h.a.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void a_() {
        this.b.detachView();
        this.dataCenter.a(this);
        CompositeDisposable compositeDisposable = this.i;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.g = false;
        this.h = null;
    }

    public void q_() {
        super.q_();
        com.bytedance.android.live.browser.webview.e eVar = this.c;
        if (eVar != null) {
            eVar.e();
        }
        this.c = null;
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        char c = 65535;
        switch (a.hashCode()) {
            case -2104158356:
                if (a.equals("data_xt_landscape_tab_change")) {
                    c = 0;
                    break;
                }
                break;
            case -1357019912:
                if (a.equals("data_pre_show_keyboard")) {
                    c = 1;
                    break;
                }
                break;
            case 1060055221:
                if (a.equals("data_keyboard_status")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (dVar.b() == null) {
                    return;
                }
                if (((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue() != 0) {
                    this.contentView.setVisibility(8);
                    return;
                } else {
                    this.contentView.setVisibility(0);
                    return;
                }
            case 1:
            case 2:
                boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                com.bytedance.android.live.browser.webview.e eVar = this.c;
                if (eVar != null) {
                    eVar.a();
                    if (booleanValue) {
                        this.c.a().setFocusable(false);
                        return;
                    } else {
                        this.c.a().setFocusable(true);
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.d.a
    public void a(com.bytedance.android.livesdk.chatroom.model.i iVar) {
        if (!isViewValid() || iVar == null || iVar.b() == null || Lists.isEmpty(iVar.b().b())) {
            this.g = false;
            if (this.dataCenter != null) {
                this.dataCenter.a("data_right_bottom_banner_show", new be(0, false));
            }
            UIUtils.setViewVisibility(this.containerView, 8);
            return;
        }
        this.g = true;
        if (this.dataCenter != null) {
            this.dataCenter.a("data_right_bottom_banner_show", new be(0, true));
        }
        com.bytedance.android.live.browser.webview.e eVar = this.c;
        if (eVar != null) {
            eVar.a().setVisibility(4);
            this.containerView.setVisibility(4);
        }
        this.f = iVar;
        this.c.a(Uri.parse(this.b.a(iVar.b().a())).buildUpon().appendQueryParameter("request_page", "bottomright").appendQueryParameter(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.d.getId())).appendQueryParameter("anchor_id", this.d.getOwner().getId()).appendQueryParameter("user_id", TTLiveSDKContext.getHostService().g().b()).toString());
        IBannerController iBannerController = this.h;
        if (iBannerController != null) {
            iBannerController.m();
        }
        d();
    }

    private void a(WebView webView) {
        JSONObject jSONObject;
        com.bytedance.android.livesdk.chatroom.model.i iVar;
        if (!isViewValid() || webView == null) {
            return;
        }
        webView.setVisibility(0);
        d();
        try {
            jSONObject = new JSONObject();
            iVar = this.f;
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (iVar == null) {
            return;
        }
        jSONObject.put("data", ac.a(iVar.b().b()));
        jSONObject.put("type", "init");
        this.c.a("H5_roomStatusChange", jSONObject);
        HashMap hashMap = new HashMap();
        Iterator<BannerInRoom> it = this.f.b().b().iterator();
        while (it.hasNext()) {
            hashMap.put("banner_id", String.valueOf(((BannerInRoom) ZeusTransformUtils.preCheckCast(it.next(), BannerInRoom.class, "com.byted.broadcast.lite")).getId()));
            hashMap.put("request_page", "bottomright");
            hashMap.put("room_orientation", w() ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            com.bytedance.android.livesdk.log.h a = com.bytedance.android.livesdk.log.h.a();
            Object[] objArr = new Object[2];
            objArr[0] = new s().a(this.e ? "live_take_detail" : "live_detail");
            objArr[1] = Room.class;
            a.a("livesdk_live_banner_show", hashMap, objArr);
        }
        IBannerController iBannerController = this.h;
        if (iBannerController != null) {
            iBannerController.l();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.d.a
    public void a(bh bhVar) {
        if (!isViewValid() || bhVar == null || this.c == null) {
            return;
        }
        ((com.bytedance.android.live.core.rxutils.autodispose.ac) ZeusTransformUtils.preCheckCast(Single.just(bhVar.a()).observeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BottomRightBannerWidget$wFiQ5JAHQyCOGhwc1PbxsWaLKb8
            public final Object apply(Object obj) {
                String a;
                a = BottomRightBannerWidget.a((JsonObject) obj);
                return a;
            }
        }).map(new Function() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BottomRightBannerWidget$9E8AeJFPZKMlycfUpTnf-K1vmPo
            public final Object apply(Object obj) {
                JSONObject a;
                a = BottomRightBannerWidget.this.a((String) obj);
                return a;
            }
        }).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), com.bytedance.android.live.core.rxutils.autodispose.ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BottomRightBannerWidget$loRtLOWq5AIVLgAh5lUvkSsoCLQ
            public final void accept(Object obj) {
                BottomRightBannerWidget.this.a((JSONObject) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(JsonObject jsonObject) throws Exception {
        return com.bytedance.android.livesdk.al.h.k().a().toJson(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ JSONObject a(String str) throws Exception {
        String str2;
        String str3;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "refresh");
        jSONObject.put("data", str);
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(s.class);
        str2 = "";
        if (ZeusTransformUtils.instanceOf(a, t.class)) {
            t tVar = (t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite");
            String str4 = tVar.a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
            str2 = tVar.a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("source"), String.class, "com.byted.broadcast.lite") : "";
            HashMap hashMap = new HashMap();
            com.bytedance.android.livesdk.log.k.a(str4, str2, hashMap);
            str2 = (String) ZeusTransformUtils.preCheckCast(hashMap.get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
            str3 = (String) ZeusTransformUtils.preCheckCast(hashMap.get("enter_method"), String.class, "com.byted.broadcast.lite");
        } else {
            str3 = "";
        }
        jSONObject2.put("enter_from_merge", str2).put("enter_method", str3).put("event_page", this.e ? "live_take_detail" : "live_detail").put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.d.getId())).put("anchor_id", this.d.getOwnerUserId()).put("request_id", this.d.getRequestId()).put(DefaultLivePlayerActivity.LOG_PB, this.d.getLog_pb());
        jSONObject.put("log", jSONObject2);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(JSONObject jSONObject) throws Exception {
        this.c.a("H5_roomStatusChange", jSONObject);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.d.a
    public void a(de deVar) {
        if (!c()) {
            d();
            if (this.dataCenter != null) {
                this.dataCenter.a("data_right_bottom_banner_show", new be(0, true));
            }
            com.bytedance.android.live.browser.webview.e eVar = this.c;
            if (eVar != null) {
                eVar.a().setVisibility(4);
                this.containerView.setVisibility(4);
                IBannerController iBannerController = this.h;
                if (iBannerController != null) {
                    iBannerController.m();
                }
            }
            this.g = true;
        }
        Uri parse = Uri.parse(deVar.b);
        if (this.c == null || parse == null) {
            return;
        }
        this.c.a(parse.buildUpon().appendQueryParameter("request_page", "bottomright").appendQueryParameter(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.d.getId())).appendQueryParameter("anchor_id", this.d.getOwner().getId()).appendQueryParameter("user_id", TTLiveSDKContext.getHostService().g().b()).toString());
    }

    public boolean c() {
        return this.g;
    }

    public void a(IBannerController iBannerController) {
        this.h = (IBannerController) ZeusTransformUtils.wrapperContextForParams(iBannerController, IBannerController.class, "com.byted.broadcast.lite");
    }

    public void onResume() {
        super.onResume();
        if (this.c != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("foreground", true);
                jSONObject.put("type", "app");
                jSONObject.put("args", jSONObject2);
                this.c.a("H5_appStateChange", jSONObject);
            } catch (Exception unused) {
            }
        }
    }

    public void onPause() {
        super.onPause();
        if (this.c != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("foreground", false);
                jSONObject.put("type", "app");
                jSONObject.put("args", jSONObject2);
                this.c.a("H5_appStateChange", jSONObject);
            } catch (Exception unused) {
            }
        }
    }

    private <T> void a(Class<T> cls) {
        this.i.add(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$BottomRightBannerWidget$PxCv8TLlKn6mzl5f3v62npPBPys
            public final void accept(Object obj) {
                BottomRightBannerWidget.this.a(obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Object obj) throws Exception {
        if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.livesdk.TobGoldBoxHelper.b.class)) {
            a((com.bytedance.android.livesdk.TobGoldBoxHelper.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.TobGoldBoxHelper.b.class, "com.byted.broadcast.lite"));
        }
    }

    private void a(com.bytedance.android.livesdk.TobGoldBoxHelper.b bVar) {
        if (bVar != null && bVar.a() == 1) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", bVar.getType());
                jSONObject.put("data", bVar.b().toString());
                this.c.a("H5_roomStatusChange", jSONObject);
            } catch (JSONException unused) {
            }
        }
    }

    private void d() {
        if (this.d.mRoomAuthStatus == null || this.d.mRoomAuthStatus.enableBanner != 2) {
            UIUtils.setViewVisibility(this.containerView, 0);
        } else {
            UIUtils.setViewVisibility(this.containerView, 8);
        }
    }
}
