package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.LynxCallback;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.core.rxutils.autodispose.v;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.lynx.api.ILiveLynxComponent;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.event.be;
import com.bytedance.android.livesdk.chatroom.presenter.a;
import com.bytedance.android.livesdk.chatroom.ui.BannerFrameLayout;
import com.bytedance.android.livesdk.chatroom.utils.u;
import com.bytedance.android.livesdk.message.model.bh;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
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
import kotlin.ab;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ActivityTopRightBannerWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, a.InterfaceC0065a {
    private com.bytedance.android.livesdk.chatroom.presenter.a a;
    private com.bytedance.android.live.hybrid.IHybridComponent b;
    private Room c;
    private boolean d;
    private com.bytedance.android.livesdk.chatroom.model.i e;
    private boolean f;
    private CompositeDisposable g = new CompositeDisposable();
    private BannerFrameLayout h;
    private boolean i;
    private View j;
    private TextView k;
    private boolean l;
    private String m;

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

    public Animator startShowAnimation() {
        return null;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_multi_top_right_banner, "layout", "ttlive_widget_multi_top_right_banner");
    }

    public void a(Object... objArr) {
        this.h = (BannerFrameLayout) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.bottom_right_banner_container, "id", "bottom_right_banner_container")), BannerFrameLayout.class, "com.byted.broadcast.lite");
    }

    public void b(Object... objArr) {
        this.containerView.setVisibility(4);
        d(objArr);
        if (this.dataCenter.b("data_room", (Object) null) == null) {
            return;
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.c = room;
        com.bytedance.android.livesdk.chatroom.presenter.a aVar = new com.bytedance.android.livesdk.chatroom.presenter.a(room, this.d);
        this.a = aVar;
        aVar.a2((a.InterfaceC0065a) this);
        InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_in_room_banner_manager", (Object) null), InRoomBannerManager.class, "com.byted.broadcast.lite");
        if (inRoomBannerManager != null) {
            ((y) ZeusTransformUtils.preCheckCast(inRoomBannerManager.a(Long.valueOf(this.c.getId())).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$ActivityTopRightBannerWidget$eLIytgIyonlsirXFUm0bNF--kCI
                public final void accept(Object obj) {
                    ActivityTopRightBannerWidget.this.a((InRoomBannerManager.Data) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$6zWGo9Zszv4BFhSaDW8kfTMlGq0
                public final void accept(Object obj) {
                    ActivityTopRightBannerWidget.this.a((Throwable) obj);
                }
            });
        }
        this.dataCenter.a("data_pre_show_keyboard", this).a("data_keyboard_status", this);
        ((v) ZeusTransformUtils.preCheckCast(TTLiveSDKContext.getHostService().g().i().onBackpressureLatest().filter(new Predicate() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$ActivityTopRightBannerWidget$XeUtfSsl7nN8ONSQrpiENK5STNk
            public final boolean test(Object obj) {
                boolean b;
                b = ActivityTopRightBannerWidget.b((com.bytedance.android.live.base.model.user.l) obj);
                return b;
            }
        }).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), v.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$ActivityTopRightBannerWidget$iUDmGQHMvbpUj0l64_9Rx8EmROI
            public final void accept(Object obj) {
                ActivityTopRightBannerWidget.this.a((com.bytedance.android.live.base.model.user.l) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InRoomBannerManager.Data data) throws Exception {
        a(data.getData(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(com.bytedance.android.live.base.model.user.l lVar) throws Exception {
        return lVar.c() == h.a.a;
    }

    public void a_() {
        this.a.detachView();
        this.dataCenter.a(this);
        this.g.clear();
        this.f = false;
        this.i = false;
        this.k = null;
        this.j = null;
        e();
    }

    private void a(String str, JSONObject jSONObject) {
        if (this.b == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.b.a(str, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.live.base.model.user.l lVar) {
        if (lVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        int i = AnonymousClass2.a[lVar.c().ordinal()];
        try {
            jSONObject2.put("code", i != 1 ? i != 2 ? i != 3 ? IHostAction.IBeautyValueChangeService.GENDER_MALE : "3" : IHostAction.IBeautyValueChangeService.GENDER_ALL : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            jSONObject.put("args", jSONObject2);
            a("H5_loginStatus", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.ActivityTopRightBannerWidget$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass2 {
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

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("data_pre_show_keyboard") || a.equals("data_keyboard_status")) {
            boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            UIUtils.setViewVisibility(this.contentView, booleanValue ? 4 : 0);
            a(booleanValue);
            com.bytedance.android.live.hybrid.IHybridComponent aVar = this.b;
            if (aVar != null) {
                aVar.c();
                if (booleanValue) {
                    this.b.c().setFocusable(false);
                } else {
                    this.b.c().setFocusable(true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.livesdk.chatroom.model.i iVar, boolean z) {
        String a;
        String a2;
        if (!isViewValid() || iVar == null || iVar.d() == null || Lists.isEmpty(iVar.d().b()) || TextUtils.isEmpty(iVar.d().a())) {
            this.f = false;
            if (this.dataCenter != null) {
                this.dataCenter.a("data_activity_top_right_banner_show", new be(1, false));
            }
            UIUtils.setViewVisibility(this.containerView, 8);
            u.a(this.j, this.k, this.d, m());
            return;
        }
        e();
        boolean z2 = (!iVar.d().d() || z || TextUtils.isEmpty(iVar.d().b)) ? false : true;
        if (z2) {
            a = iVar.d().b;
        } else {
            a = iVar.d().a();
        }
        a(iVar, z2, a);
        this.f = true;
        if (this.dataCenter != null) {
            this.dataCenter.a("data_activity_top_right_banner_show", new be(1, true));
        }
        UIUtils.setViewVisibility(this.containerView, 0);
        if (!w() && (((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_hiding_landscape_buttons", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.du.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue())) {
            UIUtils.setViewVisibility(this.containerView, 4);
        }
        com.bytedance.android.live.hybrid.IHybridComponent aVar = this.b;
        if (aVar != null) {
            aVar.c().setVisibility(4);
            this.containerView.setVisibility(4);
        }
        this.e = iVar;
        if (ZeusTransformUtils.instanceOf(this.b, ILiveLynxComponent.class)) {
            a2 = this.a.a(iVar.d().b);
        } else {
            a2 = this.a.a(iVar.d().a());
        }
        Uri.Builder appendQueryParameter = Uri.parse(a2).buildUpon().appendQueryParameter("request_page", "top").appendQueryParameter(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.c.getId())).appendQueryParameter("anchor_id", this.c.getOwner().getId()).appendQueryParameter("user_id", TTLiveSDKContext.getHostService().g().b());
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null && iMicRoomService.isMicRoom(this.c)) {
            appendQueryParameter.appendQueryParameter("room_type", "carousel");
        }
        String builder = appendQueryParameter.toString();
        this.m = builder;
        this.b.a(builder);
    }

    private void a(final com.bytedance.android.livesdk.chatroom.model.i iVar, boolean z, String str) {
        if (z) {
            this.b = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).createLynxComponent((Activity) ZeusTransformUtils.preCheckCast(this.context, Activity.class, "com.byted.broadcast.lite"), -1, str, x.a, "", new w() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.ActivityTopRightBannerWidget.1
                public void a() {
                    ActivityTopRightBannerWidget.this.a(iVar, true);
                }

                public void c(View view) {
                    ActivityTopRightBannerWidget.this.a(view);
                }
            });
            this.i = true;
        } else {
            this.i = false;
        }
        if (this.b == null) {
            this.b = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).createWebViewRecord((Activity) ZeusTransformUtils.preCheckCast(this.context, Activity.class, "com.byted.broadcast.lite"), new IBrowserService.d() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$ActivityTopRightBannerWidget$Rthx1yBXi0nUT6pYEXUZEgvKYFo
                public final void onPageFinished(WebView webView, String str2) {
                    ActivityTopRightBannerWidget.this.a(webView, str2);
                }
            }, new IBrowserService.c() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$ActivityTopRightBannerWidget$sW9NOYBCukrUzCkmKxxAd2nsvoI
                public final void onReceiveError(WebView webView, String str2, String str3) {
                    ActivityTopRightBannerWidget.this.a(webView, str2, str3);
                }
            });
        }
        if (ZeusTransformUtils.instanceOf(this.b.c(), WebView.class)) {
            if (Build.VERSION.SDK_INT <= 19) {
                this.b.c().setLayerType(1, null);
            }
            this.b.c().setBackgroundColor(0);
            this.b.c().setVisibility(4);
        }
        this.b.c().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        ((ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView, ViewGroup.class, "com.byted.broadcast.lite")).addView(this.b.c(), 0);
        f();
        if (com.bytedance.android.livesdk.utils.k.a()) {
            c();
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

    private void c() {
        TextView textView = new TextView(this.context);
        textView.setText(ZeusTransformUtils.instanceOf(this.b, ILiveLynxComponent.class) ? "lynx" : "h5");
        textView.setBackgroundColor(-16711936);
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        ((FrameLayout) ZeusTransformUtils.preCheckCast(this.contentView, FrameLayout.class, "com.byted.broadcast.lite")).addView(textView, layoutParams);
        d();
    }

    private void d() {
        View view = new View((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((FrameLayout) ZeusTransformUtils.preCheckCast(this.contentView, FrameLayout.class, "com.byted.broadcast.lite")).addView(view);
        this.contentView.setFocusable(true);
        this.contentView.setFocusableInTouchMode(true);
        view.setBackground(new ColorDrawable(0));
        LiveAccessibilityHelper.a(this.contentView, "活动入口");
    }

    private void e() {
        ((ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView, ViewGroup.class, "com.byted.broadcast.lite")).removeAllViews();
        com.bytedance.android.live.hybrid.IHybridComponent aVar = this.b;
        if (aVar != null) {
            aVar.e();
        }
        this.b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ab a(View view) {
        JSONObject jSONObject;
        com.bytedance.android.livesdk.chatroom.model.i iVar;
        if (!isViewValid() || view == null) {
            return ab.a;
        }
        view.setVisibility(0);
        this.containerView.setVisibility(0);
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.du.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !w()) {
            UIUtils.setViewVisibility(this.containerView, 4);
        }
        try {
            jSONObject = new JSONObject();
            iVar = this.e;
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (iVar == null) {
            return ab.a;
        }
        jSONObject.put("data", ac.a(iVar.d().b()));
        jSONObject.put("type", "init");
        jSONObject.put("log", n());
        a("H5_roomStatusChange", jSONObject);
        a(u.a(this.d));
        return ab.a;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.a.InterfaceC0065a
    public void a(bh bhVar) {
        if (!isViewValid() || bhVar == null || this.b == null) {
            return;
        }
        ((com.bytedance.android.live.core.rxutils.autodispose.ac) ZeusTransformUtils.preCheckCast(Single.just(bhVar.a()).observeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$ActivityTopRightBannerWidget$luJ8qr9Y0TZSPJf-y5pd6OaGg0I
            public final Object apply(Object obj) {
                String a;
                a = ActivityTopRightBannerWidget.a((JsonObject) obj);
                return a;
            }
        }).map(new Function() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$ActivityTopRightBannerWidget$MYxU8GuHz_fots_NJxuKRvPGPcM
            public final Object apply(Object obj) {
                JSONObject a;
                a = ActivityTopRightBannerWidget.this.a((String) obj);
                return a;
            }
        }).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), com.bytedance.android.live.core.rxutils.autodispose.ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$ActivityTopRightBannerWidget$9p_xGYS8KrP37-OIxoyq2ekrU5k
            public final void accept(Object obj) {
                ActivityTopRightBannerWidget.this.a((JSONObject) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(JsonObject jsonObject) throws Exception {
        return com.bytedance.android.livesdk.al.h.k().a().toJson(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ JSONObject a(String str) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "refresh");
        jSONObject.put("data", str);
        jSONObject.put("log", n());
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(JSONObject jSONObject) throws Exception {
        this.b.a("H5_roomStatusChange", jSONObject);
    }

    public boolean b() {
        return this.i;
    }

    public void onResume() {
        super.onResume();
        if (this.b != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("foreground", true);
                jSONObject.put("type", "app");
                jSONObject.put("args", jSONObject2);
                this.b.a("H5_appStateChange", jSONObject);
            } catch (Exception unused) {
            }
        }
    }

    public void onPause() {
        super.onPause();
        if (this.b != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("foreground", false);
                jSONObject.put("type", "app");
                jSONObject.put("args", jSONObject2);
                this.b.a("H5_appStateChange", jSONObject);
            } catch (Exception unused) {
            }
        }
    }

    private void a(int i) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("status", i);
            jSONObject.put("args", jSONObject2);
            jSONObject.put("code", 0);
            a("top_right_banner_status", jSONObject);
        } catch (JSONException e) {
            com.bytedance.android.live.core.b_.a.b("ActivityTopRightBannerWidget", e);
        }
    }

    private void f() {
        if (!u.a() || b()) {
            return;
        }
        j();
        UIUtils.setLayoutParams(this.h, an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_room_top_right_banner_width, "dimen", "ttlive_room_top_right_banner_width")), an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_multi_top_right_banner_height, "dimen", "ttlive_multi_top_right_banner_height")));
    }

    private void j() {
        int m = m();
        if (m == 0) {
            k();
        } else {
            if (m != 1) {
                return;
            }
            l();
        }
    }

    private void k() {
        u.a(this.j, this, this.d);
    }

    private void l() {
        u.a(this.j, this, this.k, this.d);
    }

    private void d(Object... objArr) {
        this.d = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.l = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (objArr == null || objArr.length != 0) {
            int m = m();
            if (m == 0) {
                if (ZeusTransformUtils.instanceOf(objArr[0], View.class)) {
                    this.j = (View) ZeusTransformUtils.preCheckCast(objArr[0], View.class, "com.byted.broadcast.lite");
                }
            } else {
                if (m != 1) {
                    return;
                }
                this.j = this.containerView;
                if (ZeusTransformUtils.instanceOf(objArr[0], TextView.class)) {
                    this.k = (TextView) ZeusTransformUtils.preCheckCast(objArr[0], TextView.class, "com.byted.broadcast.lite");
                }
            }
        }
    }

    private int m() {
        return !this.l ? 1 : 0;
    }

    private void a(boolean z) {
        View view = this.j;
        if (view == null) {
            return;
        }
        if (this.k == null) {
            this.k = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.activity_indicator_banner_name_tv, "id", "activity_indicator_banner_name_tv")), TextView.class, "com.byted.broadcast.lite");
        }
        if (z) {
            UIUtils.setViewVisibility(this.k, 8);
        } else {
            UIUtils.setViewVisibility(this.k, u.b(this.d) ? 0 : 8);
        }
    }

    private JSONObject n() throws JSONException {
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(s.class);
        String str3 = "";
        if (ZeusTransformUtils.instanceOf(a, t.class)) {
            t tVar = (t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite");
            String str4 = (tVar.a() == null || !tVar.a().containsKey("enter_from_merge")) ? "" : (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
            str2 = (tVar.a() == null || !tVar.a().containsKey("enter_method")) ? "" : (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_method"), String.class, "com.byted.broadcast.lite");
            if (tVar.a() != null && tVar.a().containsKey("action_type")) {
                str3 = (String) ZeusTransformUtils.preCheckCast(tVar.a().get("action_type"), String.class, "com.byted.broadcast.lite");
            }
            str = str3;
            str3 = str4;
        } else {
            str = "";
            str2 = str;
        }
        jSONObject.put("enter_from_merge", str3).put("enter_method", str2).put("event_page", this.d ? "live_take_detail" : "live_detail").put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.c.getId())).put("anchor_id", this.c.getOwnerUserId()).put("request_id", this.c.getRequestId()).put("banner_url", this.m).put("action_type", str).put(DefaultLivePlayerActivity.LOG_PB, this.c.getLog_pb());
        return jSONObject;
    }
}
