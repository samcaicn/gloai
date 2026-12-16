package com.bytedance.android.live.liveinteract.interact.audience.c.v2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.utils.SettingRuleLogUtil;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.bf;
import com.bytedance.android.livesdk.f;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.utils.n;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InteractAudienceSettingFragmentV2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g extends b.AbstractC0119b<b.a> {

    /* renamed from: a, reason: collision with root package name */
    private Room f5471a;

    /* renamed from: b, reason: collision with root package name */
    private ViewGroup f5472b;

    /* renamed from: c, reason: collision with root package name */
    private ViewGroup f5473c;
    private Switch d;
    private Switch e;
    private Switch f;
    private Switch g;
    private Switch h;
    private View i;
    private Switch j;
    private View k;
    private View l;
    private TextView m;
    private CompositeDisposable n = new CompositeDisposable();
    private boolean o;
    private a p;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 432.0f;
    }

    public static g a(m.b bVar, a aVar) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        g gVar = new g();
        gVar.mDialog = bVar2;
        gVar.p = aVar;
        gVar.f5471a = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        gVar.o = true;
        return gVar;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.n.add(com.bytedance.android.livesdk.ak.a.a().a(v.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$g$ER8DgHoUesdzUn0zL6V2fRITcN8
            public final void accept(Object obj) {
                g.this.a((v) obj);
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_audience_setting_v2, "layout", "ttlive_fragment_interact_audience_setting_v2"), viewGroup, false, "com.byted.broadcast.lite");
        this.f5472b = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.link_setting_container, "id", "link_setting_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.d = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.audience_link_function_switch, "id", "audience_link_function_switch")), Switch.class, "com.byted.broadcast.lite");
        this.f5473c = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.audience_link_function_switch_container, "id", "audience_link_function_switch_container")), ViewGroup.class, "com.byted.broadcast.lite");
        this.e = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_need_verify, "id", "switch_need_verify")), Switch.class, "com.byted.broadcast.lite");
        this.f = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_only_accept_follower, "id", "switch_only_accept_follower")), Switch.class, "com.byted.broadcast.lite");
        this.g = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_need_invite, "id", "switch_need_invite")), Switch.class, "com.byted.broadcast.lite");
        this.h = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_send_gift, "id", "switch_send_gift")), Switch.class, "com.byted.broadcast.lite");
        this.i = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.allow_send_gift, "id", "allow_send_gift"));
        this.j = (Switch) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.switch_support_admin_operate, "id", "switch_support_admin_operate")), Switch.class, "com.byted.broadcast.lite");
        this.k = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.support_admin_operate, "id", "support_admin_operate"));
        this.l = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.alert_container, "id", "alert_container"));
        this.m = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.alert_state, "id", "alert_state")), TextView.class, "com.byted.broadcast.lite");
        this.g.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eG.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.e.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eH.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.f.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eF.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.h.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ez.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.j.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ev.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.l.setVisibility(0);
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$g$sL6PAJoaaoSbdYJaQ9-NsZFaL50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.this.c(view);
            }
        });
        this.m.setText(com.bytedance.android.live.liveinteract.interact.audience.c.a.a());
        this.d.setClickable(false);
        this.f5473c.setOnClickListener(new n(new Function1() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$g$qEAr-cYPMCEFhLDUsbW-jPDwogk
            public final Object invoke(Object obj) {
                ab a2;
                a2 = g.this.a((View) obj);
                return a2;
            }
        }, 1000L));
        this.f.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.g.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, final boolean z) {
                HashMap hashMap = new HashMap();
                hashMap.put("scene", 2);
                hashMap.put(com.bytedance.android.livesdk.ao.b.eF.getName(), Boolean.valueOf(z));
                hashMap.put(com.bytedance.android.livesdk.ao.b.eH.getName(), com.bytedance.android.livesdk.ao.b.eH.getValue());
                hashMap.put(com.bytedance.android.livesdk.ao.b.eG.getName(), com.bytedance.android.livesdk.ao.b.eG.getValue());
                if (g.this.f5471a != null) {
                    g.this.n.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).updateSetting(g.this.f5471a.getId(), hashMap).compose(j.a()).subscribe(new Consumer<d<Void>>() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.g.1.1
                        public /* synthetic */ void accept(Object obj) throws Exception {
                            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
                        }

                        public void a(d<Void> dVar) throws Exception {
                            com.bytedance.android.livesdk.ao.b.eF.setValue(Boolean.valueOf(z));
                        }
                    }));
                }
            }
        });
        this.e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.g.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, final boolean z) {
                HashMap hashMap = new HashMap();
                hashMap.put("scene", 2);
                hashMap.put(com.bytedance.android.livesdk.ao.b.eF.getName(), com.bytedance.android.livesdk.ao.b.eF.getValue());
                hashMap.put(com.bytedance.android.livesdk.ao.b.eH.getName(), Boolean.valueOf(z));
                hashMap.put(com.bytedance.android.livesdk.ao.b.eG.getName(), com.bytedance.android.livesdk.ao.b.eG.getValue());
                if (g.this.f5471a != null) {
                    g.this.n.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).updateSetting(g.this.f5471a.getId(), hashMap).compose(j.a()).subscribe(new Consumer<d<Void>>() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.g.2.1
                        public /* synthetic */ void accept(Object obj) throws Exception {
                            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
                        }

                        public void a(d<Void> dVar) throws Exception {
                            com.bytedance.android.livesdk.ao.b.eH.setValue(Boolean.valueOf(z));
                        }
                    }));
                }
            }
        });
        this.g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.g.3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, final boolean z) {
                HashMap hashMap = new HashMap();
                hashMap.put("scene", 2);
                hashMap.put(com.bytedance.android.livesdk.ao.b.eF.getName(), com.bytedance.android.livesdk.ao.b.eF.getValue());
                hashMap.put(com.bytedance.android.livesdk.ao.b.eH.getName(), com.bytedance.android.livesdk.ao.b.eH.getValue());
                hashMap.put(com.bytedance.android.livesdk.ao.b.eG.getName(), Boolean.valueOf(z));
                if (g.this.f5471a != null) {
                    g.this.n.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).updateSetting(g.this.f5471a.getId(), hashMap).compose(j.a()).subscribe(new Consumer<d<Void>>() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.g.3.1
                        public /* synthetic */ void accept(Object obj) throws Exception {
                            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
                        }

                        public void a(d<Void> dVar) throws Exception {
                            com.bytedance.android.livesdk.ao.b.eG.setValue(Boolean.valueOf(z));
                        }
                    }));
                }
            }
        });
        if (((bf) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SEND_GIFT_TO_LINKER_SETTING.getValue(), bf.class, "com.byted.broadcast.lite")).a && ((bf) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.SEND_GIFT_TO_LINKER_SETTING.getValue(), bf.class, "com.byted.broadcast.lite")).b) {
            this.i.setVisibility(0);
            i iVar = (i) ZeusTransformUtils.preCheckCast(com.bytedance.c.a.j.a(i.class), i.class, "com.byted.broadcast.lite");
            if (iVar != null ? ((Boolean) ZeusTransformUtils.preCheckCast(iVar.h().c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : false) {
                View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.allow_send_gift_rule_img, "id", "allow_send_gift_rule_img"));
                findViewById.setVisibility(0);
                final Map<String, String> a2 = SettingRuleLogUtil.f4467a.a(((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getLinkMode(), "gift");
                h.a().a("livesdk_anchor_audience_connection_profit_info_show", a2, new Object[]{Room.class});
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$g$Weg3kKc2wwjNXXetArYO-Dc2vlI
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        g.this.a(a2, view);
                    }
                });
            }
            this.h.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$g$Sb7A5iNx1A5wlWTo2ygwgKcKeuQ
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    g.this.b(compoundButton, z);
                }
            });
        } else {
            this.i.setVisibility(8);
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_TALK_ROOM_SUPPORT_ADMIN_OPERATE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ALLOW_ADMIN_OPERATE_AUDIENCE_FOR_ANCHOR.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.k.setVisibility(0);
            this.j.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$g$Xd4iNNK4nGXHOGgDvop9w3GuBEg
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    g.this.a(compoundButton, z);
                }
            });
        } else {
            this.k.setVisibility(8);
        }
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        new com.bytedance.android.live.liveinteract.interact.audience.c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.f5471a).show();
        this.mDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Map map, View view) {
        h.a().a("livesdk_anchor_audience_connection_profit_info_click", (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
        ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_GUEST_SEND_GIFT_RULE.getValue(), String.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(CompoundButton compoundButton, final boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("scene", 4);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", 13);
            jSONObject.put("value", z ? 1 : 2);
            jSONArray.put(jSONObject);
            hashMap.put("incremental_update", jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.n.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).updateSetting(this.f5471a.getId(), hashMap).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$g$6w66ahCTqF9ZKN7SztXfijFiDaE
            public final void accept(Object obj) {
                g.this.b(z, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$g$TDLDlZMu44TjZKTYajNTEfskebQ
            public final void accept(Object obj) {
                g.b((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.ez.setValue(Boolean.valueOf(z));
        HashMap hashMap = new HashMap();
        Room room = this.f5471a;
        if (room != null) {
            hashMap.put("anchor_id", String.valueOf(room.getOwnerUserId()));
            hashMap.put("room_id", String.valueOf(this.f5471a.getId()));
        }
        hashMap.put("send_gift_scene", ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(2));
        hashMap.put("room_orientation", this.o ? "0" : "1");
        hashMap.put("gift_guest_switch_type", z ? "on" : "off");
        h.a().a("gift_guest_switch", hashMap, new Object[]{s.class, Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(CompoundButton compoundButton, final boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("scene", 4);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", 24);
            jSONObject.put("value", z ? 1 : 2);
            jSONArray.put(jSONObject);
            hashMap.put("incremental_update", jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.n.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).updateSetting(this.f5471a.getId(), hashMap).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$g$1USYJCrWM9c1nmpgZP_fs6dvHDY
            public final void accept(Object obj) {
                g.a(z, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$g$ko4rgihQrIWQKd6YKvLX7YrDGDg
            public final void accept(Object obj) {
                g.a((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(boolean z, d dVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.ev.setValue(Boolean.valueOf(z));
        com.bytedance.android.live.liveinteract.plantform.g.j.a(z, "interact_chat");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ab a(View view) {
        boolean isChecked = this.d.isChecked();
        boolean c2 = c();
        if (isChecked) {
            com.bytedance.android.live.core.b.a.d("ttlive_link", "try close interact, function is " + c2);
            if (c2) {
                b();
            } else {
                this.d.setChecked(false);
                this.f5472b.setVisibility(4);
            }
        } else {
            com.bytedance.android.live.core.b.a.d("ttlive_link", "try open interact, function is " + c2);
            if (c2) {
                this.d.setChecked(true);
                this.f5472b.setVisibility(0);
            } else {
                a();
            }
        }
        return ab.a;
    }

    private void a() {
        com.bytedance.android.live.liveinteract.plantform.a.g s = g.-CC.s();
        if (s != null) {
            s.b("setting");
        }
    }

    private void b() {
        com.bytedance.android.live.liveinteract.plantform.a.d a2 = com.bytedance.android.live.liveinteract.plantform.a.d.a.a();
        if (a2 != null) {
            a2.d("stop_normally");
        }
    }

    private boolean c() {
        return g.-CC.s() != null && g.-CC.s().f(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(v vVar) {
        if (vVar.a == 14) {
            this.d.setChecked(true);
            this.f5472b.setVisibility(0);
        } else if (vVar.a == 15) {
            this.d.setChecked(false);
            this.f5472b.setVisibility(4);
        }
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.n.dispose();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_setting_title_new, "string", "ttlive_interact_audience_setting_title_new"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public View getLeftButtonView() {
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        autoRTLImageView.setLayoutParams(new RelativeLayout.LayoutParams(an.a(32.0f), an.a(32.0f)));
        autoRTLImageView.setImageDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_pk_back, "drawable", "ttlive_ic_pk_back")));
        autoRTLImageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.a.-$$Lambda$g$wlxBuDGZb3FWOeNjrsW6f0VWXXs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.this.b(view);
            }
        });
        f.a(autoRTLImageView, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_label_back, "string", "ttlive_label_back")), true);
        return autoRTLImageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        this.mDialog.a();
    }
}
