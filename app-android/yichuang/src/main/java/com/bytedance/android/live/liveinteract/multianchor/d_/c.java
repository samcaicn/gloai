package com.bytedance.android.live.liveinteract.multianchor.d_;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.r;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.multianchor.a.a;
import com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter;
import com.bytedance.android.live.liveinteract.multianchor.ui.AnchorLinkInfoInviteView;
import com.bytedance.android.live.liveinteract.plantform.a.b;
import com.bytedance.android.live.liveinteract.plantform.a.i;
import com.bytedance.android.live.liveinteract.plantform.core.BaseLinkOutListener;
import com.bytedance.android.live.liveinteract.plantform.core.LinkOutManager;
import com.bytedance.android.livesdk.chatroom.model.interact.g;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: AnchorLinkInviteFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends a.b implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private TextView f5598a;

    /* renamed from: b, reason: collision with root package name */
    private TextView f5599b;

    /* renamed from: c, reason: collision with root package name */
    private AnchorLinkInfoInviteView f5600c;
    private AnchorLinkInfoInviteView d;
    private AnchorLinkInfoInviteView e;
    private Animation f;
    private Animation g;
    private Animation h;
    private int i;
    private User j;
    private String k;
    private String l;
    private long n;
    private long o;
    private String p;
    private int q;
    private j r;
    private AnchorLinkUserCenter s;
    private t t;
    private List<User> m = new ArrayList();
    private e u = new e() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.c.1
        public void c(Throwable th, long j) {
        }

        public void a(g gVar, int i, long j) {
            if (c.this.mDialog == null || i == 4) {
                return;
            }
            c.this.mDialog.dismiss();
        }
    };
    private b.a v = new b.a() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.c.2
        public void c(List<com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            super.c(list2);
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                com.bytedance.android.live.liveinteract.multianchor.g.e eVar = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                if (TextUtils.equals(eVar.a().getId(), c.this.k)) {
                    c.this.j = eVar.a();
                }
            }
            c.this.m.clear();
            if (c.this.j != null) {
                c.this.m.add(c.this.j);
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                com.bytedance.android.live.liveinteract.multianchor.g.e eVar2 = (com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite");
                if (!TextUtils.equals(eVar2.a().getId(), c.this.k) && eVar2.d == 2) {
                    c.this.m.add(eVar2.a());
                }
            }
            c cVar = c.this;
            c.a(cVar, cVar.m);
        }
    };

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 224.0f;
    }

    static /* synthetic */ void a(c cVar, List list) {
        cVar.a((List<User>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static c a(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar, ch chVar) {
        m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
        c cVar = new c();
        cVar.setPresenter(new com.bytedance.android.live.liveinteract.multianchor.presenter.a(cVar, aVar));
        cVar.mDialog = bVar2;
        if (i.f.a() != null && i.f.a().f().c() != 0) {
            cVar.p = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_apply_to_join_link, "string", "ttlive_anchor_link_apply_to_join_link"));
        } else {
            cVar.p = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_invite_you_to_join_link, "string", "ttlive_anchor_link_invite_you_to_join_link"));
        }
        if (chVar.a == 3) {
            cVar.i = 1;
        } else if (chVar.a == 4) {
            cVar.i = 2;
        }
        cVar.o = bVar2.d().getId();
        cVar.n = chVar.b;
        if (chVar.a() != null) {
            cVar.q = chVar.a().inviteType;
        }
        cVar.k = chVar.d.fromUserId;
        cVar.l = chVar.d.secFromUserId;
        return cVar;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (i.f.a() != null) {
            t e = i.f.a().e();
            this.t = e;
            e.a(this.u);
            AnchorLinkUserCenter f = i.f.a().f();
            this.s = f;
            glide.a((b.b) this.v);
        }
        this.f = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_anchor_link_beinvited_avatar, "anim", "ttlive_anchor_link_beinvited_avatar"));
        this.g = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_anchor_link_beinvited_avatar_out, "anim", "ttlive_anchor_link_beinvited_avatar_out"));
        this.h = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_anchor_link_beinvited_wave, "anim", "ttlive_anchor_link_beinvited_wave"));
        this.f.setRepeatCount(-1);
        this.f.setInterpolator(new LinearInterpolator());
        this.h.setInterpolator(new LinearInterpolator());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_anchor_link_invite, "layout", "ttlive_fragment_anchor_link_invite"), viewGroup, false, "com.byted.broadcast.lite");
        this.f5598a = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse")), TextView.class, "com.byted.broadcast.lite");
        this.f5599b = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.bt_accept, "id", "bt_accept")), TextView.class, "com.byted.broadcast.lite");
        this.f5600c = (AnchorLinkInfoInviteView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.link_anchor_1, "id", "link_anchor_1")), AnchorLinkInfoInviteView.class, "com.byted.broadcast.lite");
        this.d = (AnchorLinkInfoInviteView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.link_anchor_2, "id", "link_anchor_2")), AnchorLinkInfoInviteView.class, "com.byted.broadcast.lite");
        this.e = (AnchorLinkInfoInviteView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.link_anchor_3, "id", "link_anchor_3")), AnchorLinkInfoInviteView.class, "com.byted.broadcast.lite");
        this.f5598a.setOnClickListener(this);
        this.f5599b.setOnClickListener(this);
        this.f5599b.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_anchor_link_btn, "color", "ttlive_anchor_link_btn")));
        int i = this.i;
        if (i == 1) {
            this.p = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_invite_you_to_join_link, "string", "ttlive_anchor_link_invite_you_to_join_link"));
        } else if (i == 2) {
            this.p = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_apply_to_join_link, "string", "ttlive_anchor_link_apply_to_join_link"));
        }
        AnchorLinkUserCenter anchorLinkUserCenter = this.s;
        if (anchorLinkUserCenter != null) {
            anchorLinkUserCenter.a(4, "show_be_invited_applied_dialog");
        }
        this.mDialog.a(false);
        ((a.AbstractC0124a) ZeusTransformUtils.preCheckCast(this.mPresenter, a.AbstractC0124a.class, "com.byted.broadcast.lite")).a(10);
        com.bytedance.android.live.core.b_.a.c("ttlive_anchor", "anchor link invite/apply dialog show, type: " + this.i);
        return inflate;
    }

    private void a(List<User> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        User user = this.j;
        if (user != null) {
            a(this.f5600c, user);
            if (list2.size() > 1 && this.i == 1) {
                if (list2.size() == 2) {
                    a(this.d, (User) ZeusTransformUtils.preCheckCast(list2.get(1), User.class, "com.byted.broadcast.lite"));
                } else if (list2.size() == 3) {
                    a(this.d, (User) ZeusTransformUtils.preCheckCast(list2.get(1), User.class, "com.byted.broadcast.lite"));
                    a(this.e, (User) ZeusTransformUtils.preCheckCast(list2.get(2), User.class, "com.byted.broadcast.lite"));
                }
            }
            this.f5600c.getIvAvatar().startAnimation(this.f);
            this.f5600c.getViewWave().setVisibility(0);
            this.f5600c.getAnimWave().setVisibility(0);
            this.f5600c.getAnimWave().startAnimation(this.h);
            this.f.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.c.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (c.this.f5600c.getIvAvatar() == null || c.this.g == null) {
                        return;
                    }
                    c.this.f5600c.getIvAvatar().startAnimation(c.this.g);
                }
            });
            this.g.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.c.4
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (c.this.f5600c.getIvAvatar() == null || c.this.f == null) {
                        return;
                    }
                    c.this.f5600c.getIvAvatar().startAnimation(c.this.f);
                }
            });
        }
    }

    private void a(AnchorLinkInfoInviteView anchorLinkInfoInviteView, User user) {
        l.b(anchorLinkInfoInviteView.getIvAvatar(), user.getAvatarThumb(), anchorLinkInfoInviteView.getIvAvatar().getWidth(), anchorLinkInfoInviteView.getIvAvatar().getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
        anchorLinkInfoInviteView.getTvNickname().setText(user.getNickName());
        if (user.getGender() == 1) {
            anchorLinkInfoInviteView.getIvGender().setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, "drawable", "ttlive_gender_male_icon"));
            anchorLinkInfoInviteView.getIvGender().setVisibility(0);
        } else if (user.getGender() == 2) {
            anchorLinkInfoInviteView.getIvGender().setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, "drawable", "ttlive_gender_female_icon"));
            anchorLinkInfoInviteView.getIvGender().setVisibility(0);
        } else {
            anchorLinkInfoInviteView.getIvGender().setVisibility(8);
        }
        if (user.getFollowInfo().getFollowStatus() == 2) {
            anchorLinkInfoInviteView.getTvLabelTop().setVisibility(0);
        }
        anchorLinkInfoInviteView.getIvLocation().setVisibility(8);
        anchorLinkInfoInviteView.getTvDistance().setVisibility(0);
        anchorLinkInfoInviteView.getTvDistance().setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_fans_number, "string", "ttlive_anchor_link_dialog_fans_number"), com.bytedance.android.live.uikit.c.a.a(user.getFollowInfo().getFollowerCount(), "w")));
        anchorLinkInfoInviteView.setVisibility(0);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.a.a.b
    public void a(int i) {
        if (this.mStatusViewValid) {
            this.f5598a.setText(r.a(getString(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_invite_refuse_time, "string", "ttlive_anchor_link_invite_refuse_time")), Integer.valueOf(i)));
            if (i == 0) {
                j jVar = this.r;
                if (jVar != null && jVar.isShowing()) {
                    this.r.dismiss();
                }
                int i2 = this.i;
                if (i2 == 1) {
                    com.bytedance.android.live.linkpk.c.h().bb = "invite";
                    this.t.a(this.n, this.o, 5, this.k);
                    a("reject");
                } else if (i2 == 2) {
                    com.bytedance.android.live.linkpk.c.h().bb = "permit";
                    this.t.a(com.bytedance.android.live.linkpk.c.h().f4368c, 5, this.o, this.k);
                    b("2");
                }
                this.mDialog.dismiss();
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return this.p;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int mapRes;
        final String str;
        int i;
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.bt_accept, "id", "bt_accept") || id == ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse")) {
            if (id == ZeusTransformUtils.mapRes(R.id.bt_accept, "id", "bt_accept") && ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isInDrawGuessGame()) {
                if (((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isInDrawGuessGame()) {
                    i = ZeusTransformUtils.mapRes(R.string.ttlive_draw_quit_draw_and_guess, "string", "ttlive_draw_quit_draw_and_guess");
                    mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_draw_quit_draw_game_content, "string", "ttlive_draw_quit_draw_game_content");
                    str = IInteractService.CMD_DRAW_GUESS;
                } else {
                    mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_ktv_quit_msg, "string", "ttlive_ktv_quit_msg");
                    str = IInteractService.CMD_KTV;
                    i = -1;
                }
                j.a aVar = new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4);
                if (i != -1) {
                    aVar.b(i);
                }
                this.r = aVar.a(false).c(mapRes).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.-$$Lambda$c$_r3y-9lxFt_jvIwJ4QpYHdVQ_N0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        c.this.a(dialogInterface, i2);
                    }
                }).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_live_play_close, "string", "ttlive_live_play_close"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.d_.-$$Lambda$c$ZpNDctKfUyMGAygf60M7qbbu5tE
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        c.this.a(str, dialogInterface, i2);
                    }
                }).b();
                return;
            }
            int i2 = this.i;
            if (i2 == 1) {
                com.bytedance.android.live.linkpk.c.h().bb = "invite";
                t tVar = this.t;
                if (tVar != null) {
                    tVar.a(this.n, this.o, id == ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse") ? 2 : 1, this.k);
                }
                if (id == ZeusTransformUtils.mapRes(R.id.bt_accept, "id", "bt_accept")) {
                    a("accept");
                } else if (id == ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse")) {
                    a("reject");
                }
            } else if (i2 == 2) {
                com.bytedance.android.live.linkpk.c.h().bb = "apply";
                t tVar2 = this.t;
                if (tVar2 != null) {
                    tVar2.a(com.bytedance.android.live.linkpk.c.h().f4368c, id == ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse") ? 2 : 1, this.o, this.k);
                }
                if (id == ZeusTransformUtils.mapRes(R.id.bt_accept, "id", "bt_accept")) {
                    b("1");
                } else if (id == ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse")) {
                    b("2");
                }
            }
            this.mDialog.dismiss();
            if (id == ZeusTransformUtils.mapRes(R.id.bt_refuse, "id", "bt_refuse") && this.i == 1) {
                this.mDataHolder.g();
            }
            ((a.AbstractC0124a) ZeusTransformUtils.preCheckCast(this.mPresenter, a.AbstractC0124a.class, "com.byted.broadcast.lite")).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        int i2 = this.i;
        if (i2 == 1) {
            com.bytedance.android.live.linkpk.c.h().bb = "invite";
            this.t.a(this.n, this.o, 2, this.l);
            a("reject");
        } else if (i2 == 2) {
            com.bytedance.android.live.linkpk.c.h().bb = "apply";
            this.t.a(com.bytedance.android.live.linkpk.c.h().f4368c, 2, this.o, this.k);
            b("2");
        }
        this.mDialog.dismiss();
        if (this.i == 1) {
            this.mDataHolder.g();
        }
        ((a.AbstractC0124a) ZeusTransformUtils.preCheckCast(this.mPresenter, a.AbstractC0124a.class, "com.byted.broadcast.lite")).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getPkInvitedObservable().onNext(str);
        int i2 = this.i;
        if (i2 == 1) {
            com.bytedance.android.live.linkpk.c.h().bb = "invite";
            this.t.a(this.n, this.o, 1, this.l);
            a("accept");
        } else if (i2 == 2) {
            com.bytedance.android.live.linkpk.c.h().bb = "apply";
            this.t.a(com.bytedance.android.live.linkpk.c.h().f4368c, 1, this.o, this.k);
            b("1");
        }
        this.mDialog.dismiss();
        ((a.AbstractC0124a) ZeusTransformUtils.preCheckCast(this.mPresenter, a.AbstractC0124a.class, "com.byted.broadcast.lite")).a();
    }

    public void a() {
        int i = this.i;
        if (i == 1) {
            com.bytedance.android.live.linkpk.c.h().bb = "invite";
            this.t.a(this.n, this.o, 2, this.l);
            a("reject");
        } else if (i == 2) {
            com.bytedance.android.live.linkpk.c.h().bb = "apply";
            this.t.a(com.bytedance.android.live.linkpk.c.h().f4368c, 2, this.o, this.k);
            b("2");
        }
        this.mDialog.dismiss();
        if (this.i == 1) {
            this.mDataHolder.g();
        }
        ((a.AbstractC0124a) ZeusTransformUtils.preCheckCast(this.mPresenter, a.AbstractC0124a.class, "com.byted.broadcast.lite")).a();
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ((a.AbstractC0124a) ZeusTransformUtils.preCheckCast(this.mPresenter, a.AbstractC0124a.class, "com.byted.broadcast.lite")).a();
        this.f.cancel();
        this.g.cancel();
        this.h.cancel();
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mDialog.a(true);
        t tVar = this.t;
        if (tVar != null) {
            tVar.b(this.u);
        }
        AnchorLinkUserCenter anchorLinkUserCenter = this.s;
        if (anchorLinkUserCenter != null) {
            anchorLinkUserCenter.b((b.b) this.v);
        }
    }

    private void a(String str) {
        HashMap hashMap = new HashMap();
        if (i.f.a() != null) {
            hashMap.put("anchor_connect_status", String.valueOf(i.f.a().f().o()));
        }
        hashMap.put("connection_type", "anchor");
        hashMap.put("inviter_id", this.k);
        hashMap.put("selection", str);
        int i = this.q;
        if (i == 1) {
            hashMap.put("invitee_list", "mutual_follow");
        } else if (i == 2) {
            hashMap.put("invitee_list", "recommend");
        }
        hashMap.put("channel_id", String.valueOf(this.n));
        h.a().a("livesdk_connection_invited", hashMap, new Object[]{com.bytedance.android.live.linkpk.c.h().k(), Room.class});
    }

    private void b(String str) {
        HashMap hashMap = new HashMap();
        if (i.f.a() != null) {
            hashMap.put("anchor_connect_status", String.valueOf(i.f.a().f().o()));
        }
        hashMap.put("connection_type", "anchor");
        hashMap.put("applicant_id", this.k);
        hashMap.put("connectapplieddecision", str);
        int i = this.q;
        if (i == 1) {
            hashMap.put("invitee_list", "mutual_follow");
        } else if (i == 2) {
            hashMap.put("invitee_list", "recommend");
        }
        hashMap.put("channel_id", String.valueOf(this.n));
        h.a().a("livesdk_connectapplied_click", hashMap, new Object[]{com.bytedance.android.live.linkpk.c.h().k(), Room.class});
    }
}
