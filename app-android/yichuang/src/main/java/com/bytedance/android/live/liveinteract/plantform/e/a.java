package com.bytedance.android.live.liveinteract.plantform.e;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.linkpk.d;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.m;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApis;
import com.bytedance.android.live.liveinteract.plantform.base.IInteractAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.g;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.widget.f;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.c.a.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* compiled from: AudienceTypeFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends b.b<b.a> {
    private com.bytedance.ies.sdk.widgets.a a;
    private boolean c;
    private boolean d;
    private Room b = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
    private Observer<Integer> e = new Observer<Integer>() { // from class: com.bytedance.android.live.liveinteract.plantform.e.a.3
        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public void a(Integer num) {
            if (num.intValue() == 0) {
                com.bytedance.android.live.core.b.a.e("ttlive_link", "close video interact and open video talk");
                a.this.a.a("data_need_restore_video_interact", true);
                com.bytedance.android.live.liveinteract.api.a.a.a.a().a(a.this.e);
                a.this.c();
            }
        }
    };

    public float getHeight() {
        return 152.0f;
    }

    public static a a(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        a aVar2 = new a();
        aVar2.a = aVar;
        aVar2.mDialog = bVar2;
        return aVar2;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_audience_type_v2, "layout", "ttlive_dialog_interact_audience_type_v2"), viewGroup, false, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_interact, "id", "tv_interact")), TextView.class, "com.byted.broadcast.lite");
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_interact_desc, "id", "tv_interact_desc")), TextView.class, "com.byted.broadcast.lite");
        textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_title_audience_new, "string", "ttlive_live_interact_title_audience_new"));
        textView2.setText(ZeusTransformUtils.mapRes(R.string.ttlive_double_talk_tips_new, "string", "ttlive_double_talk_tips_new"));
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_video_talk_title, "id", "tv_video_talk_title")), TextView.class, "com.byted.broadcast.lite");
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_video_talk_tips, "id", "tv_video_talk_tips")), TextView.class, "com.byted.broadcast.lite");
        textView3.setText(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_room_panel, "string", "ttlive_video_talk_room_panel"));
        textView4.setText(ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_room_tips_new, "string", "ttlive_video_talk_room_tips_new"));
        inflate.findViewById(ZeusTransformUtils.mapRes(R.id.double_talk, "id", "double_talk")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.plantform.e.-$$Lambda$a$UKeLRkgoasC1FSDRNn4wga4MDvA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.b(view);
            }
        });
        inflate.findViewById(ZeusTransformUtils.mapRes(R.id.video_talk_room, "id", "video_talk_room")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.plantform.e.-$$Lambda$a$VVW-FiXgpVyr7yMtYDO7-vsSIxA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.a(view);
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        String str;
        if (!com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.e()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_function_not_supported, "string", "ttlive_function_not_supported"));
            return;
        }
        if (this.c) {
            return;
        }
        h.a().a("livesdk_anchor_double_click", new HashMap(), new Object[]{s.class, Room.class});
        if (((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isMatching()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_cannot_interact_while_pking, "string", "ttlive_live_interact_cannot_interact_while_pking"));
            return;
        }
        if (!((Boolean) ZeusTransformUtils.preCheckCast(d.h().q(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.mDialog.a(com.bytedance.android.live.liveinteract.interact.audience.c.a.b.a(this.mDialog, this.a));
            str = "right_away";
        } else {
            this.mDialog.a(com.bytedance.android.live.liveinteract.interact.audience.c.a.b.a(this.mDialog, this.a));
            str = "live_room";
        }
        com.bytedance.android.live.liveinteract.interact.audience.b.a.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (!com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.f()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_function_not_supported, "string", "ttlive_function_not_supported"));
            return;
        }
        if (this.c) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("live_type", "video_live");
        hashMap.put("function_type", "radio");
        h.a().a("anchor_audience_connection_open", hashMap, new Object[]{new s().a("live_detail").b("live").f("click"), Room.class});
        if (a()) {
            return;
        }
        b();
    }

    public void onDestroy() {
        super.onDestroy();
        com.bytedance.android.live.liveinteract.api.a.a.a.a().a(this.e);
    }

    private boolean a() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.a.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        int i = (IInteractAnchorService.a.a() == null || IInteractAnchorService.a.a().getLinkUserCenter() == null) ? 0 : IInteractAnchorService.a.a().getLinkUserCenter().i();
        if (!l.b(intValue, 2) || i <= 0) {
            return false;
        }
        new f.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).d(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_will_intercept_video_talk_hint, "string", "ttlive_interact_audience_will_intercept_video_talk_hint"))).a(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_will_intercept_video_talk_cancel, "string", "ttlive_interact_audience_will_intercept_video_talk_cancel")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.plantform.e.a.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            }
        }).b(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_will_intercept_video_talk_ok, "string", "ttlive_interact_audience_will_intercept_video_talk_ok")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.plantform.e.a.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
                a.this.b();
            }
        }).f();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (g.CC.s() != null && g.CC.s().f(2)) {
            this.a.a("cmd_force_close_linkin_before_videotalk", true);
            com.bytedance.android.live.liveinteract.api.a.a.a.a().b(this.e);
        } else {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        final long currentTimeMillis = System.currentTimeMillis();
        if (this.b == null) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.a.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            this.b = room;
            if (room == null) {
                return;
            }
        }
        if (this.d) {
            return;
        }
        this.d = true;
        final int intValue = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gg.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        ((ac) ZeusTransformUtils.preCheckCast(((LinkApis) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApis.class), LinkApis.class, "com.byted.broadcast.lite")).initV2(this.b.getId(), 4, false, intValue).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.e.-$$Lambda$a$5IzDnjYokNW1HlozkZcx1VN3mf0
            public final void accept(Object obj) {
                a.this.a(currentTimeMillis, intValue, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.e.-$$Lambda$a$yg7EeUPamHzR0ObHfWr-9j-bxjY
            public final void accept(Object obj) {
                a.this.a(currentTimeMillis, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, int i, com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.d = false;
        d h = d.h();
        if (dVar == null || dVar.data == 0) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_turn_on_error, "string", "ttlive_live_interact_turn_on_error"));
            LinkSlardarMonitor.d(new Exception("response invalid"), System.currentTimeMillis() - j);
            return;
        }
        d.h().a(((com.bytedance.android.livesdk.chatroom.model.interact.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.e.class, "com.byted.broadcast.lite")).k);
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext != null && roomContext.r().c() != null) {
            ((IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(roomContext.r().c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")).a(new SwitchSceneWithPlayModeEvent(i, ((com.bytedance.android.livesdk.chatroom.model.interact.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.e.class, "com.byted.broadcast.lite")).l));
        }
        LinkSlardarMonitor.f(System.currentTimeMillis() - j);
        com.bytedance.android.livesdk.chatroom.model.interact.e eVar = (com.bytedance.android.livesdk.chatroom.model.interact.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.e.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(eVar.f)) {
            h.d = String.valueOf(eVar.b);
            h.d(String.valueOf(eVar.b));
        } else {
            h.d(eVar.f);
            h.d = eVar.f;
        }
        h.h = eVar.c;
        h.c(eVar.i);
        if (g.CC.s() != null) {
            g.CC.s().b(32);
        }
        this.mDialog.dismiss();
        com.bytedance.android.live.liveinteract.api.a.a.a.a().a(2);
        ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().j().subscribe(new com.bytedance.android.livesdk.user.g());
        HashMap hashMap = new HashMap();
        hashMap.put("live_type", "video_live");
        hashMap.put("function_type", "radio");
        if (((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene() == 12) {
            hashMap.put("function_type", "party");
        }
        if (((com.bytedance.android.livesdk.chatroom.model.interact.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.e.class, "com.byted.broadcast.lite")).l != null && ((com.bytedance.android.livesdk.chatroom.model.interact.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.e.class, "com.byted.broadcast.lite")).l.contains(1)) {
            hashMap.put("play_type", "video_friend");
        }
        hashMap.put("is_camera_allow", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gf.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        hashMap.put("shoot_way", "null");
        h.a().a("anchor_audience_connection_open_success", hashMap, new Object[]{Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, Throwable th) throws Exception {
        this.d = false;
        LinkSlardarMonitor.d(th, System.currentTimeMillis() - j);
        a(th);
        this.c = false;
    }

    public void a(Throwable th) {
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class) && ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b() == 31011) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_inroom_video_ban_title, "string", "ttlive_inroom_video_ban_title"));
        } else {
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_turn_on_error, "string", "ttlive_live_interact_turn_on_error"));
        }
    }

    public String getTitle() {
        return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_title_type_new, "string", "ttlive_live_interact_title_type_new"));
    }
}
