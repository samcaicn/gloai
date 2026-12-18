package com.bytedance.android.livesdk.gift.doodle;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.at;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager;
import com.bytedance.android.livesdk.gift.platform.core.utils.SendGiftUtils;
import com.bytedance.android.livesdk.message.model.af;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.HorizontalPlayEvent;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DoodleWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, com.bytedance.android.live.gift.f, com.ss.ugc.live.b.a.c_.g {
    private com.bytedance.android.livesdk.gift.doodle.view.a a;
    private View b;
    private View c;
    private Room d;
    private boolean e;
    private boolean f;
    private boolean g;
    private com.ss.ugc.live.b.a.c_.d h;
    private c i;
    private CompositeDisposable j = new CompositeDisposable();

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(Object... objArr) {
        com.bytedance.android.livesdk.gift.doodle.view.a aVar = new com.bytedance.android.livesdk.gift.doodle.view.a(this.context);
        this.a = aVar;
        aVar.setUserEventListener(this);
    }

    public void b(Object... objArr) {
        this.a.setPortrait(w());
        this.containerView.addView(this.a);
        View view = new View(this.context);
        this.b = view;
        view.setBackgroundColor(ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_doodle_gift_tip_grey, "color", "ttlive_doodle_gift_tip_grey")));
        this.b.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.b.setVisibility(8);
        this.containerView.addView(this.b);
        if (d.e()) {
            View view2 = new View(this.context);
            this.c = view2;
            view2.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_doodle_guide_bg, "drawable", "ttlive_doodle_guide_bg"));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(an.a(200.0f), an.a(180.0f), 8388693);
            layoutParams.setMargins(0, 0, 0, an.a(320.0f));
            this.c.setLayoutParams(layoutParams);
            this.c.setVisibility(8);
            this.c.setAlpha(0.7f);
            this.containerView.addView(this.c);
        }
        this.d = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.f = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.g = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.dataCenter.a("cmd_clear_gift_message", this).a("data_hiboard_showing", this);
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.h = dVar;
        if (dVar != null) {
            dVar.a(MessageType.DOODLE_GIFT.getIntType(), this);
        }
        a(HorizontalPlayEvent.class);
        a(com.bytedance.android.livesdk.gift.a_.b.class);
        a(at.class);
    }

    private <T> void a(Class<T> cls) {
        this.j.add(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).subscribe(new Consumer<T>() { // from class: com.bytedance.android.livesdk.gift.doodle.DoodleWidget.1
            public void accept(T t) throws Exception {
                if (ZeusTransformUtils.instanceOf(t, HorizontalPlayEvent.class)) {
                    DoodleWidget.this.a((HorizontalPlayEvent) ZeusTransformUtils.preCheckCast(t, HorizontalPlayEvent.class, "com.byted.broadcast.lite"));
                } else if (ZeusTransformUtils.instanceOf(t, com.bytedance.android.livesdk.gift.a_.b.class)) {
                    DoodleWidget.this.b((com.bytedance.android.livesdk.gift.a_.b) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.livesdk.gift.a_.b.class, "com.byted.broadcast.lite"));
                } else if (ZeusTransformUtils.instanceOf(t, at.class)) {
                    DoodleWidget.this.a((at) ZeusTransformUtils.preCheckCast(t, at.class, "com.byted.broadcast.lite"));
                }
            }
        }));
    }

    public void a_() {
        b();
        this.containerView.removeView(this.a);
        c cVar = this.i;
        if (cVar != null && cVar.getIsViewValid()) {
            this.i.dismiss();
        }
        CompositeDisposable compositeDisposable = this.j;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.dataCenter.a(this);
        com.ss.ugc.live.b.a.c_.d dVar = this.h;
        if (dVar != null) {
            dVar.a(this);
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Room room = this.d;
        if (room != null && room.isStar()) {
            Logger.d("DoodleWidget", "skip user profile event in star room.");
            return;
        }
        Room room2 = this.d;
        if (room2 == null || !room2.isKoiRoom()) {
            this.dataCenter.a("cmd_show_user_profile", new UserProfileEvent(str));
        }
    }

    public void b() {
        com.bytedance.android.livesdk.gift.doodle.view.a aVar = this.a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void a(HorizontalPlayEvent horizontalPlayEvent) {
        if (horizontalPlayEvent.what == 3) {
            this.e = true;
        } else if (horizontalPlayEvent.what == 4) {
            this.e = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.bytedance.android.livesdk.gift.a_.b bVar) {
        a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(at atVar) {
        a(atVar.a() ? 0 : 8);
    }

    public void a(int i) {
        UIUtils.setViewVisibility(this.b, i);
    }

    public void b(int i) {
        UIUtils.setViewVisibility(this.c, i);
    }

    public void a(com.bytedance.android.livesdk.gift.a_.b bVar) {
        c cVar = this.i;
        if (cVar != null && cVar.isShowing()) {
            this.i.dismiss();
            this.i = null;
        }
        this.i = c.a((Activity) ZeusTransformUtils.preCheckCast(this.context, Activity.class, "com.byted.broadcast.lite"), bVar.b(), this.g, this.f, this.dataCenter, this.d, bVar.a(), bVar.c());
        if (ZeusTransformUtils.instanceOf(this.context, FragmentActivity.class)) {
            this.i.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "DoodleGiftDialogFragment");
        }
    }

    private void a(af afVar) {
        Room room = this.d;
        if (room == null || room.getOwner() == null || !isViewValid() || afVar == null || this.a == null || !w()) {
            return;
        }
        if (afVar.k() == null || TextUtils.isEmpty(afVar.k().getId()) || TextUtils.equals(afVar.k().getId(), this.d.getOwner().getId())) {
            this.dataCenter.a("data_anchor_ticket_count", Long.valueOf(afVar.g()));
            this.dataCenter.a("data_current_room_ticket_count", Long.valueOf(afVar.h()));
        }
        if (this.f || !this.e) {
            this.a.a(afVar);
        } else if (afVar.f() != null && TextUtils.equals(afVar.f().getId(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            this.a.a(afVar);
        }
        SendGiftUtils.a.a(this.h, afVar.f(), this.d, this.g);
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("data_hiboard_showing")) {
            if (dVar.b() != null) {
                UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
            }
        } else if (a.equals("cmd_clear_gift_message")) {
            b();
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (!GiftEffectManager.a(bVar2, (Room) null) && ZeusTransformUtils.instanceOf(bVar2, af.class)) {
            a((af) ZeusTransformUtils.preCheckCast(bVar2, af.class, "com.byted.broadcast.lite"));
        }
    }
}
