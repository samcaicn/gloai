package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.action.ActionManager;
import com.bytedance.android.livesdk.chatroom.event.DoSendGiftEvent;
import com.bytedance.android.livesdk.chatroom.event.am;
import com.bytedance.android.livesdk.chatroom.event.ao;
import com.bytedance.android.livesdk.chatroom.event.bf;
import com.bytedance.android.livesdk.chatroom.event.bh;
import com.bytedance.android.livesdk.chatroom.presenter.k;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.cm;
import com.bytedance.android.livesdk.message.model.eb;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.open.utils.ImmersedStatusBarUtils;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.r;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RoomPushWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, k.a {
    private com.bytedance.android.livesdk.chatroom.presenter.k a;
    private boolean b;
    private TextView c;
    private Room d;
    private ImageView e;
    private View f;
    private boolean g;
    private User h;
    private Disposable i;
    private Animation j;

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
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_room_push, "layout", "ttlive_view_room_push");
    }

    public void a(Object... objArr) {
        this.a = new com.bytedance.android.livesdk.chatroom.presenter.k();
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.push_content, "id", "push_content")), TextView.class, "com.byted.broadcast.lite");
        this.e = (ImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.right_icon, "id", "right_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.f = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.push_message_container, "id", "push_message_container"));
    }

    public void b(Object... objArr) {
        this.d = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.g = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.dataCenter.b("data_user_in_room", this);
        this.a.a2((k.a) this);
    }

    public void a_() {
        this.a.detachView();
        this.dataCenter.a(this);
        this.f.setVisibility(8);
        this.b = false;
        this.h = null;
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        Animation animation = this.j;
        if (animation != null) {
            animation.cancel();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.k.a
    public boolean b() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.k.a
    public void a(final eb ebVar) {
        if (!isViewValid() || this.b) {
            return;
        }
        this.e.setVisibility(0);
        if (ebVar != null) {
            b(ebVar.h(), ebVar.d());
            if (ebVar.f() != null) {
                a(this.f, ebVar.f());
            } else if (!TextUtils.isEmpty(ebVar.b())) {
                if (ZeusTransformUtils.instanceOf(this.f.getBackground(), GradientDrawable.class)) {
                    try {
                        ((GradientDrawable) ZeusTransformUtils.preCheckCast(this.f.getBackground(), GradientDrawable.class, "com.byted.broadcast.lite")).setColor(Color.parseColor(ebVar.b()));
                    } catch (Exception e) {
                        e.printStackTrace();
                        com.bytedance.android.livesdk.log.j.b().c("ttlive_msg", "RoomPushWidget load bg color error, color is " + ebVar.b() + "/n error is " + e.getMessage());
                    }
                } else {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    try {
                        gradientDrawable.setShape(0);
                        gradientDrawable.setCornerRadius(an.a(12.0f));
                        gradientDrawable.setColor(Color.parseColor(ebVar.b()));
                        this.f.setBackground(gradientDrawable);
                    } catch (Exception e2) {
                        com.bytedance.android.livesdk.log.j.b().c("ttlive_msg", "RoomPushWidget load bg color error, color is " + ebVar.b() + "/n error is " + e2.getMessage());
                    }
                }
            } else {
                this.f.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_room_push_notify_message_v3, "drawable", "ttlive_bg_room_push_notify_message_v3"));
            }
            if (!TextUtils.isEmpty(ebVar.j())) {
                try {
                    this.c.setTextColor(Color.parseColor(ebVar.j()));
                } catch (Exception e3) {
                    com.bytedance.android.livesdk.log.j.b().c("ttlive_msg", "RoomPushWidget load text color error, color is " + ebVar.j() + "/n error is " + e3.getMessage());
                    this.c.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_s5, "color", "ttlive_core_hs_s5")));
                }
            }
            if (ebVar.g() != null) {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.e, ebVar.g());
            } else if (ebVar.i() != 0) {
                this.e.setImageDrawable(an.c(ebVar.i()));
            }
            final String d = ebVar.d();
            if (IHostAction.IBeautyValueChangeService.GENDER_MALE.equals(d)) {
                this.e.setVisibility(8);
            }
            if ("7".equals(d) && !TextUtils.isEmpty(ebVar.c()) && com.bytedance.android.live.m.e.a(IGiftService.class) != null) {
                try {
                    JsonObject asJsonObject = new JsonParser().parse(ebVar.c()).getAsJsonObject();
                    String str = null;
                    if (asJsonObject != null && asJsonObject.entrySet().size() > 0) {
                        long asLong = asJsonObject.get("gift_id").getAsLong();
                        int asInt = asJsonObject.get("count").getAsInt();
                        com.bytedance.android.livesdk.gift.model.c findGiftById = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).findGiftById(asLong);
                        if (findGiftById != null) {
                            str = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_fans_club_send_gift_tips, "string", "ttlive_live_fans_club_send_gift_tips"), new Object[]{Integer.valueOf(asInt), findGiftById.a()});
                        }
                    }
                    if (str != null) {
                        this.c.setText(str);
                    } else {
                        this.c.setText(ebVar.a());
                    }
                } catch (Exception unused) {
                    this.c.setText(ebVar.a());
                }
            } else if (ebVar.supportDisplayText()) {
                Text text = ebVar.getBaseMessage().displayText;
                String defaultPattern = text.getDefaultPattern();
                if (!TextUtils.isEmpty(defaultPattern) && com.bytedance.android.livesdk.chatroom.textmessage.e.a(defaultPattern, text) != com.bytedance.android.livesdk.chatroom.textmessage.e.a) {
                    this.c.setText(com.bytedance.android.livesdk.chatroom.textmessage.e.a(defaultPattern, text));
                } else {
                    Logger.e("I18N_MESSAGE", "pattern:" + defaultPattern + "default_pattern:" + text.getDefaultPattern());
                    StringBuilder sb = new StringBuilder();
                    sb.append("spannable:");
                    sb.append(com.bytedance.android.livesdk.chatroom.textmessage.e.a(defaultPattern, text).toString());
                    Logger.e("I18N_MESSAGE", sb.toString());
                    this.c.setText(ebVar.a());
                }
            } else {
                this.c.setText(ebVar.a());
            }
            if (!TextUtils.isEmpty(d)) {
                this.f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$RoomPushWidget$oVc3Fc5fmkSj_gVfkcONOs4r6xM
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RoomPushWidget.this.a(ebVar, d, view);
                    }
                });
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
            translateAnimation.setDuration(200L);
            this.f.startAnimation(translateAnimation);
            this.f.setVisibility(0);
            this.i = Observable.timer(ebVar.e(), TimeUnit.SECONDS).compose(getAutoUnbindTransformer()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$RoomPushWidget$ed8_cUyjQOAGJDzFKOWFfsSG4Dk
                public final void accept(Object obj) {
                    RoomPushWidget.this.a((Long) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$JpQE7oW6X7v5IMkeudRiHS4gKE0
                public final void accept(Object obj) {
                    RoomPushWidget.this.a((Throwable) obj);
                }
            });
            this.b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(eb ebVar, String str, View view) {
        if (isViewValid()) {
            a(ebVar.h());
            a(str, ebVar.c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        c();
    }

    private void c() {
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(this.context, ZeusTransformUtils.mapRes(R.anim.ttlive_alpha_out, "anim", "ttlive_alpha_out"));
        this.j = loadAnimation;
        loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.RoomPushWidget.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                UIUtils.setViewVisibility(RoomPushWidget.this.f, 8);
                if (RoomPushWidget.this.a != null) {
                    RoomPushWidget.this.a.a();
                }
            }
        });
        this.f.startAnimation(this.j);
        this.b = false;
    }

    private void b(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", this.d.getOwnerUserId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.d.getId()));
        hashMap.put("message_type", str);
        hashMap.put("action_type", str2);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_bottom_message_show", new Object[]{Room.class, s.class, hashMap});
    }

    private void a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", this.d.getOwnerUserId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.d.getId()));
        hashMap.put("message_type", str);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_bottom_message_click", hashMap, new Object[0]);
    }

    public void a(String str, String str2) {
        String str3;
        c();
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -2082923311:
                if (str.equals("cmd_show_steal_tower_info")) {
                    c = 0;
                    break;
                }
                break;
            case 49:
                if (str.equals(IHostAction.IBeautyValueChangeService.GENDER_FEMALE)) {
                    c = 1;
                    break;
                }
                break;
            case 50:
                if (str.equals(IHostAction.IBeautyValueChangeService.GENDER_ALL)) {
                    c = 2;
                    break;
                }
                break;
            case ImmersedStatusBarUtils.STATUS_BAR_ALPHA_20 /* 51 */:
                if (str.equals("3")) {
                    c = 3;
                    break;
                }
                break;
            case 52:
                if (str.equals("4")) {
                    c = 4;
                    break;
                }
                break;
            case 53:
                if (str.equals("5")) {
                    c = 5;
                    break;
                }
                break;
            case 55:
                if (str.equals("7")) {
                    c = 6;
                    break;
                }
                break;
            case 57:
                if (str.equals("9")) {
                    c = 7;
                    break;
                }
                break;
            case 1568:
                if (str.equals("11")) {
                    c = '\b';
                    break;
                }
                break;
            case 1569:
                if (str.equals("12")) {
                    c = '\t';
                    break;
                }
                break;
            case 1572:
                if (str.equals("15")) {
                    c = '\n';
                    break;
                }
                break;
            case 1507424:
                if (str.equals("1001")) {
                    c = 11;
                    break;
                }
                break;
            case 855900630:
                if (str.equals("cmd_show_gift_task_info")) {
                    c = '\f';
                    break;
                }
                break;
            case 1619041129:
                if (str.equals("cmd_pk_mvp_show_list")) {
                    c = '\r';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                com.bytedance.android.live.linkpk.c.h().a("cmd_show_steal_tower_info", new com.bytedance.android.livesdk.chatroom.model.j());
                return;
            case 1:
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                com.bytedance.android.livesdk.al.h.k().i().handle(this.context, str2);
                return;
            case 2:
                bh bhVar = new bh();
                com.bytedance.android.livesdk.ak.a.a().a(bhVar);
                this.dataCenter.a("cmd_wanna_send_message", bhVar);
                return;
            case 3:
                this.dataCenter.a("cmd_wanna_share_live", new Object());
                return;
            case 4:
                if (this.g || this.d.getOwner().isFollowing()) {
                    return;
                }
                this.dataCenter.a("cmd_wanna_follow_anchor", new bf());
                return;
            case 5:
                if (com.bytedance.android.live.m.e.a(IGiftCoreService.class) != null) {
                    ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).openGiftDialog(1, this.d.getOwner());
                    return;
                }
                return;
            case 6:
                if (!this.g && !TextUtils.isEmpty(str2) && str2.contains("gift_id") && str2.contains("count")) {
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        long j = jSONObject.getLong("gift_id");
                        int i = jSONObject.getInt("count");
                        if (j <= 0 || i <= 0) {
                            return;
                        }
                        DoSendGiftEvent doSendGiftEvent = new DoSendGiftEvent(j, i);
                        doSendGiftEvent.a("fans_club_msg");
                        this.dataCenter.a("cmd_do_send_gift", doSendGiftEvent);
                        return;
                    } catch (JSONException e) {
                        com.bytedance.android.live.core.b_.a.e("RoomPushWidget", "fans club send enableGift error:" + e.getMessage());
                        return;
                    }
                }
                String str4 = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_enter_live_source"), String.class, "com.byted.broadcast.lite");
                boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_portrait"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                User user = this.h;
                boolean z = (user == null || user.getFansClub() == null || this.h.getFansClub().getData() == null || !TextUtils.equals(this.h.getFansClub().getData().anchorId, this.d.getOwnerUserId())) ? false : true;
                if (this.g) {
                    str3 = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_fans_club_anchor_url", LiveSettingKeys.LIVE_FANS_GROUP_ANCHOR_URL.getValue()), String.class, "com.byted.broadcast.lite");
                } else {
                    str3 = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_fans_club_audience_url", LiveSettingKeys.LIVE_FANS_GROUP_URL.getValue()), String.class, "com.byted.broadcast.lite");
                }
                ((com.bytedance.android.live.c_.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.c_.a.class), com.bytedance.android.live.c_.a.class, "com.byted.broadcast.lite")).showFansEntranceDialogForDH(this.context, str3, this.d.getId(), this.d.getOwnerUserId(), z, booleanValue, "", str4, "bottom", r.f(this.dataCenter));
                return;
            case 7:
                com.bytedance.android.livesdk.ak.a.a().a(new am("https://hotsoon.snssdk.com/falcon/live_inroom/page/fans_intro/index.html?show_rule=true", "", 17, 300, 360, 12));
                return;
            case '\b':
                if (com.bytedance.android.live.m.e.a(com.bytedance.android.live.c_.a.class) != null) {
                    ((com.bytedance.android.live.c_.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.c_.a.class), com.bytedance.android.live.c_.a.class, "com.byted.broadcast.lite")).showJoinFansDialog((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.d, (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_action_type"), String.class, "com.byted.broadcast.lite"), "metoo", ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (Map) null);
                    HashMap hashMap = new HashMap();
                    Room room = this.d;
                    hashMap.put("anchor_id", room != null ? room.getOwnerUserId() : "");
                    Room room2 = this.d;
                    hashMap.put(DefaultLivePlayerActivity.ROOM_ID, room2 != null ? String.valueOf(room2.getId()) : IHostAction.IBeautyValueChangeService.GENDER_MALE);
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_fans_club_metoo_show", hashMap, new Object[0]);
                    return;
                }
                return;
            case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                ao aoVar = new ao(1);
                cm cmVar = new cm();
                cmVar.b = Long.valueOf(str2).longValue();
                aoVar.b = cmVar;
                com.bytedance.android.livesdk.ak.a.a().a(aoVar);
                return;
            case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                ActionManager.getInstance().action(str2);
                return;
            case 11:
                if (com.bytedance.android.live.m.e.a(IGiftCoreService.class) != null) {
                    ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).openGiftDialog("prop");
                    return;
                }
                return;
            case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                com.bytedance.android.live.linkpk.c.h().a("cmd_show_gift_task_info", new com.bytedance.android.livesdk.chatroom.model.j());
                return;
            case '\r':
                com.bytedance.android.live.linkpk.c.h().a("cmd_pk_mvp_show_list", new com.bytedance.android.livesdk.chatroom.model.j());
                return;
            default:
                return;
        }
    }

    private void a(View view, ImageModel imageModel) {
        ((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).loadNinePatchDrawable(imageModel, view, com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), null);
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("data_user_in_room")) {
            Object b = dVar.b();
            if (ZeusTransformUtils.instanceOf(b, User.class)) {
                this.h = (User) ZeusTransformUtils.preCheckCast(b, User.class, "com.byted.broadcast.lite");
            }
        }
    }
}
