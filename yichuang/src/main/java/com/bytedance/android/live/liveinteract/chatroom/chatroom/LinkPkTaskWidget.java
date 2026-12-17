package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.lifecycle.Observer;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.IWebViewRecord;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.api.BasePkTaskWidget;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.data.LinkAutoMatchModel;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkChijiWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.u;
import com.bytedance.android.livesdk.chatroom.event.be;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.i.a.a.a;
import com.bytedance.android.livesdk.i.a.a.b;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LinkPkTaskWidget extends BasePkTaskWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, u.a, a.b, b.b {

    /* renamed from: a, reason: collision with root package name */
    private boolean f4513a;

    /* renamed from: b, reason: collision with root package name */
    private ViewGroup f4514b;

    /* renamed from: c, reason: collision with root package name */
    private IWebViewRecord f4515c;
    private u d;
    private boolean e;
    private String f;
    private Room g;
    private a h;
    private com.bytedance.android.live.linkpk.c i;
    private com.bytedance.android.livesdk.chatroom.viewmodule.h j;
    private LinkChijiWidget.a k;
    private JSONObject l;
    private b.a m;

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public LinkPkTaskWidget(boolean z) {
        this.f4513a = z;
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || dVar.b() == null || this.dataCenter == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c2 = 65535;
        switch (a2.hashCode()) {
            case -1931352685:
                if (a2.equals("data_pk_chiji_stage")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1357019912:
                if (a2.equals("data_pre_show_keyboard")) {
                    c2 = 1;
                    break;
                }
                break;
            case 851234989:
                if (a2.equals("cmd_chiji_match_status")) {
                    c2 = 2;
                    break;
                }
                break;
            case 1060055221:
                if (a2.equals("data_keyboard_status")) {
                    c2 = 3;
                    break;
                }
                break;
            case 1446063636:
                if (a2.equals("data_right_bottom_banner_show")) {
                    c2 = 4;
                    break;
                }
                break;
            case 1505611330:
                if (a2.equals("data_pk_state")) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue();
                if (intValue == 5 || intValue == 4) {
                    return;
                }
                if (ZeusTransformUtils.instanceOf(this.dataCenter.e("data_right_bottom_banner_show"), be.class)) {
                    a((be) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_right_bottom_banner_show"), be.class, "com.byted.broadcast.lite"));
                } else {
                    UIUtils.updateLayoutMargin(this.f4514b, -3, -3, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 86.0f));
                }
                this.e = false;
                a();
                return;
            case 1:
            case 3:
                boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                IWebViewRecord iWebViewRecord = this.f4515c;
                if (iWebViewRecord != null) {
                    if (booleanValue) {
                        iWebViewRecord.a().setFocusable(false);
                    } else {
                        iWebViewRecord.a().setFocusable(true);
                    }
                }
                if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_PACKUP_BANNER.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
                    this.f4514b.setVisibility(booleanValue ? 8 : 0);
                    return;
                }
                return;
            case 2:
                if (this.f4513a) {
                    return;
                }
                int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue();
                com.bytedance.android.live.linkpk.c.h().X = false;
                if (intValue2 == 0) {
                    try {
                        this.l.put("match_result", 0);
                    } catch (JSONException unused) {
                    }
                    this.f4515c.a("H5_chijiMatchResult", (String) this.l);
                    return;
                } else {
                    if (intValue2 == 1) {
                        try {
                            this.l.put("match_result", 1);
                        } catch (JSONException unused2) {
                        }
                        this.f4515c.a("H5_chijiMatchResult", (String) this.l);
                        return;
                    }
                    return;
                }
            case 4:
                if (ZeusTransformUtils.instanceOf(dVar.b(), be.class)) {
                    a((be) ZeusTransformUtils.preCheckCast(dVar.b(), be.class, "com.byted.broadcast.lite"));
                    return;
                } else {
                    UIUtils.updateLayoutMargin(this.f4514b, -3, -3, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 86.0f));
                    return;
                }
            case 5:
                if (dVar.b().equals(c.f.PENAL)) {
                    d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_pk_task, "layout", "ttlive_widget_pk_task");
    }

    public void onCreate() {
        super.onCreate();
        this.l = new JSONObject();
        this.i = com.bytedance.android.live.linkpk.c.h();
        this.g = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.f = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
        this.f4514b = (ViewGroup) ZeusTransformUtils.preCheckCast(this.contentView, ViewGroup.class, "com.byted.broadcast.lite");
        this.dataCenter.a("data_pre_show_keyboard", this).a("data_keyboard_status", this);
        if (!this.f4513a) {
            this.dataCenter.a("data_right_bottom_banner_show", this, true).a("data_pk_chiji_stage", this).a("cmd_chiji_match_status", this);
            if (ZeusTransformUtils.instanceOf(this.dataCenter.e("data_right_bottom_banner_show"), be.class)) {
                a((be) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_right_bottom_banner_show"), be.class, "com.byted.broadcast.lite"));
            }
        } else {
            u uVar = new u();
            this.d = uVar;
            uVar.a((u.a) this);
            this.i.b("data_pk_state", this);
        }
        a();
        final JSONObject jSONObject = new JSONObject();
        this.m = new b.a() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkPkTaskWidget.1
            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
            public boolean a() {
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
            public boolean a(LinkAutoMatchModel linkAutoMatchModel, boolean z, boolean z2) {
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
            public boolean a(boolean z) {
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
            public boolean a(LinkAutoMatchModel linkAutoMatchModel) {
                if (!LinkPkTaskWidget.this.i.X || LinkPkTaskWidget.this.k == null) {
                    return false;
                }
                LinkPkTaskWidget.this.k.a(linkAutoMatchModel);
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
            public boolean a(boolean z, boolean z2) {
                if (LinkPkTaskWidget.this.i.X && LinkPkTaskWidget.this.k != null) {
                    LinkPkTaskWidget.this.k.a();
                    try {
                        jSONObject.put("match_result", 0);
                    } catch (JSONException unused) {
                    }
                    LinkPkTaskWidget.this.f4515c.a("H5_chijiMatchResult", (String) jSONObject);
                }
                return false;
            }

            @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.b.a
            public boolean a(com.bytedance.android.live.base.c.b bVar, boolean z) {
                a(z, true);
                return false;
            }
        };
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().a(this.m);
    }

    public void onDestroy() {
        super.onDestroy();
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b(this.m);
        IWebViewRecord iWebViewRecord = this.f4515c;
        if (iWebViewRecord != null) {
            iWebViewRecord.e();
        }
        u uVar = this.d;
        if (uVar != null) {
            uVar.detachView();
        }
        a aVar = this.h;
        if (aVar != null) {
            aVar.a();
            this.h = null;
        }
        com.bytedance.android.live.linkpk.c cVar = this.i;
        if (cVar != null) {
            cVar.a(this);
        }
        if (this.dataCenter != null) {
            this.dataCenter.a(this);
        }
    }

    private void c() {
        if (this.e) {
            return;
        }
        this.e = true;
        a aVar = this.h;
        if (aVar != null) {
            aVar.a();
        }
        this.h = new a();
        this.f4515c = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).createWebViewRecord((Activity) ZeusTransformUtils.preCheckCast(this.context, Activity.class, "com.byted.broadcast.lite"), this.h);
        if (Build.VERSION.SDK_INT <= 19) {
            this.f4515c.a().setLayerType(1, null);
        }
        this.f4515c.a().setBackgroundColor(0);
        this.f4515c.a().setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (!this.f4513a) {
            ViewGroup.LayoutParams layoutParams = this.f4514b.getLayoutParams();
            layoutParams.height = an.a(e());
            this.f4514b.setLayoutParams(layoutParams);
        }
        this.f4514b.removeAllViews();
        this.f4514b.addView(this.f4515c.a());
        this.f4515c.a().setVisibility(4);
        com.bytedance.android.livesdk.chatroom.viewmodule.h hVar = this.j;
        if (hVar != null) {
            hVar.m();
        }
        if (this.f4513a) {
            return;
        }
        this.f4515c.a("sendInRoomPkStatus", (com.bytedance.ies.web.jsbridge2.f) new com.bytedance.android.livesdk.i.a.a.b(this));
        this.f4515c.a("chijiPkAction", (com.bytedance.ies.web.jsbridge2.f) new com.bytedance.android.livesdk.i.a.a.a(this));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.u.a
    public void a() {
        String str;
        if (this.dataCenter == null) {
            return;
        }
        if (this.f4513a) {
            ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).unloadChijiBanner();
        }
        c();
        if (this.f4513a) {
            str = (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PKTASK_BANNER_URL.getValue(), String.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(str)) {
                str = "https://webcast.amemv.com/falcon/webcast_douyin/page/pk_task/banner/index.html";
            }
        } else {
            str = this.i.aw;
        }
        if (TextUtils.isEmpty(str) || str == null) {
            return;
        }
        this.f4515c.a(Uri.parse(str).buildUpon().appendQueryParameter("channel_id", String.valueOf(this.i.f4368c)).appendQueryParameter("battle_id", String.valueOf(this.i.d)).appendQueryParameter("anchor_id", this.g.getOwner().getId()).appendQueryParameter("user_id", String.valueOf(this.f)).toString());
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.u.a
    public void a(int i) {
        if (i == 0) {
            this.f4515c.a().setVisibility(4);
            com.bytedance.android.livesdk.chatroom.viewmodule.h hVar = this.j;
            if (hVar != null) {
                hVar.m();
                return;
            }
            return;
        }
        this.f4515c.a().setVisibility(0);
        com.bytedance.android.livesdk.chatroom.viewmodule.h hVar2 = this.j;
        if (hVar2 != null) {
            hVar2.l();
        }
    }

    public void b() {
        com.bytedance.android.livesdk.chatroom.viewmodule.h hVar = this.j;
        if (hVar != null) {
            hVar.n();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.api.BasePkTaskWidget
    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.h hVar) {
        this.j = (com.bytedance.android.livesdk.chatroom.viewmodule.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.livesdk.chatroom.viewmodule.h.class, "com.byted.broadcast.lite");
    }

    private void d() {
        if (this.dataCenter == null) {
            return;
        }
        this.f4514b.removeAllViews();
        IWebViewRecord iWebViewRecord = this.f4515c;
        if (iWebViewRecord != null) {
            iWebViewRecord.e();
            this.f4515c = null;
        }
        this.e = false;
        com.bytedance.android.livesdk.chatroom.viewmodule.h hVar = this.j;
        if (hVar != null) {
            hVar.m();
        }
        ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).reloadChijiBanner();
    }

    private void a(be beVar) {
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_PACKUP_BANNER.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 1 && beVar.b == 0) {
            if (beVar.a) {
                UIUtils.updateLayoutMargin(this.containerView, -3, -3, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 132.0f));
            } else {
                UIUtils.updateLayoutMargin(this.containerView, -3, -3, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 86.0f));
            }
        }
    }

    private int e() {
        String str = this.i.aw;
        if (str != null) {
            try {
                return Integer.parseInt(Uri.parse(str).getQueryParameter("banner_height"));
            } catch (Exception unused) {
                com.bytedance.android.live.core.b.a.c("webview height translate", "translate wrong");
            }
        }
        return TTCJPayResult.TT_CJ_PAY_CHECKOUT_COUNTER_TRIGGER_FAILED;
    }

    public void a(b.a aVar) {
        if (aVar == null || aVar.a == 0 || this.dataCenter == null) {
            return;
        }
        if (!((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e.b();
        } else if (com.bytedance.android.live.linkpk.c.h().N == 2) {
            HashMap hashMap = new HashMap();
            hashMap.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eC.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
            com.bytedance.android.livesdk.log.h.a().a("connection_over", hashMap, new Object[]{new com.bytedance.android.livesdk.log.model.i().a(String.valueOf((System.currentTimeMillis() - com.bytedance.android.live.linkpk.c.h().U) / 1000)), com.bytedance.android.live.linkpk.c.h().l(), Room.class});
        }
        if (aVar.a == 1) {
            this.dataCenter.a("cmd_inroompk_state_change", new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b(2));
            this.i.g();
        } else if (aVar.a == 2) {
            this.dataCenter.a("cmd_inroompk_state_change", new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b(3));
        }
    }

    public void a(a.a aVar) {
        this.dataCenter.a("cmd_chiji_pkaction", aVar);
    }

    public void a(Boolean bool, LinkChijiWidget.a aVar) {
        this.k = (LinkChijiWidget.a) ZeusTransformUtils.wrapperContextForParams(aVar, LinkChijiWidget.a.class, "com.byted.broadcast.lite");
        if (bool.booleanValue()) {
            try {
                Uri parse = Uri.parse("https://webcast.huoshan.com/falcon/webcast_huoshan/page/chiji_pk/banner/index.html");
                Room room = this.g;
                if (room != null && room.getOwner() != null && this.g.getOwner().getAvatarThumb() != null && this.g.getOwner().getAvatarThumb().getUrls() != null && this.g.getOwner().getAvatarThumb().getUrls().size() > 0) {
                    ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().a();
                    this.i.aw = parse.buildUpon().appendQueryParameter("is_auto_match", String.valueOf(1)).appendQueryParameter("avatar_url", (String) ZeusTransformUtils.preCheckCast(this.g.getOwner().getAvatarThumb().getUrls().get(0), String.class, "com.byted.broadcast.lite")).appendQueryParameter("nickname", this.g.getOwner().getNickName()).toString();
                }
            } catch (Exception unused) {
            }
            this.e = false;
            a();
        }
        if (this.g != null) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().a(this.g.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class a implements Observer<com.bytedance.ies.sdk.widgets.d>, IBrowserService.d {
        private a() {
        }

        @Override // androidx.lifecycle.Observer
        public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.live.browser.IBrowserService.d
        public void onPageFinished(WebView webView, String str) {
            if (LinkPkTaskWidget.this.f4513a) {
                LinkPkTaskWidget.this.i.b("data_banner_pending_data", this, true);
            } else {
                LinkPkTaskWidget.this.i.b("data_inroom_banner_pending_data", this, true);
                if (LinkPkTaskWidget.this.f4515c != null && LinkPkTaskWidget.this.f4515c.a() != null) {
                    LinkPkTaskWidget.this.f4515c.a().setVisibility(0);
                }
            }
            if (LinkPkTaskWidget.this.j != null) {
                LinkPkTaskWidget.this.j.l();
            }
        }

        public void a(com.bytedance.ies.sdk.widgets.d dVar) {
            if (dVar == null || dVar.b() == null) {
                return;
            }
            List list = (List) ZeusTransformUtils.preCheckCast(dVar.b(), List.class, "com.byted.broadcast.lite");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                a((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
            }
            list.clear();
        }

        private void a(String str) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", str);
                jSONObject.put("type", "json");
            } catch (JSONException e) {
                LinkPkTaskWidget.this.a(e);
            }
            HashMap hashMap = new HashMap();
            hashMap.put("content", str);
            com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", hashMap);
            LinkPkTaskWidget.this.f4515c.a("H5_commonMessage", (String) jSONObject);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            LinkPkTaskWidget.this.i.a(this);
        }
    }
}
