package com.bytedance.android.live.liveinteract.multianchor.l;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.linkpk.UserListInviteType;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.liveinteract.multianchor.a.b;
import com.bytedance.android.live.liveinteract.multianchor.dialog.LinkAlertDialog;
import com.bytedance.android.live.liveinteract.multianchor.ui.AnchorLinkInfoView;
import com.bytedance.android.live.liveinteract.plantform.a.i;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.g.a.p;
import com.bytedance.android.livesdk.chatroom.g.a.u;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;

/* compiled from: AnchorLinkUserViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private final VHeadView f5732a;

    /* renamed from: b, reason: collision with root package name */
    private final VHeadView f5733b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f5734c;
    private final ImageView d;
    private final TextView e;
    private final AnchorLinkInfoView f;
    private final Button g;
    private final b.a h;
    private com.bytedance.ies.sdk.widgets.a i;
    private com.bytedance.android.live.linkpk.c j;
    private int k;
    private Context l;
    private i m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View view, b.a aVar, com.bytedance.ies.sdk.widgets.a aVar2) {
        super(view);
        b.a aVar3 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        this.j = com.bytedance.android.live.linkpk.c.h();
        this.m = i.f.a();
        this.f5732a = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), VHeadView.class, "com.byted.broadcast.lite");
        this.f5733b = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_gender, "id", "iv_gender")), VHeadView.class, "com.byted.broadcast.lite");
        this.f5734c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nick_name, "id", "tv_nick_name")), TextView.class, "com.byted.broadcast.lite");
        this.d = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_location, "id", "iv_location")), ImageView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_distance, "id", "tv_distance")), TextView.class, "com.byted.broadcast.lite");
        this.f = (AnchorLinkInfoView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.view_link_info, "id", "view_link_info")), AnchorLinkInfoView.class, "com.byted.broadcast.lite");
        this.g = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.bt_invite_or_apply, "id", "bt_invite_or_apply")), Button.class, "com.byted.broadcast.lite");
        this.h = aVar3;
        this.i = aVar2;
        this.l = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(final com.bytedance.android.livesdkapi.depend.model.live.Room r19, java.util.HashMap<java.lang.Long, com.bytedance.android.livesdk.chatroom.g.a.u> r20, int r21) {
        /*
            Method dump skipped, instructions count: 1689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.l.e.a(com.bytedance.android.livesdkapi.depend.model.live.Room, java.util.HashMap, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, u uVar, int i, View view) {
        a(room, uVar, i);
    }

    private void a(Room room, int i) {
        if (((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom() != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("right_user_id", String.valueOf(room.getOwnerUserId()));
            hashMap.put("right_room_id", room.getIdStr());
            hashMap.put("connection_type", "anchor");
            hashMap.put("list_type", UserListInviteType.f4399a.b(this.k));
            if (room.getLinkMicInfo() != null || room.linkMap.containsKey(String.valueOf(8))) {
                hashMap.put("right_user_status", "1");
            } else {
                hashMap.put("right_user_status", "2");
            }
            hashMap.put("anchor_connect_status", String.valueOf(i));
            if (this.j.j() != null && this.j.j().containsKey(Integer.valueOf(this.k))) {
                hashMap.put("request_id", this.j.j().get(Integer.valueOf(this.k)));
            }
            h.a().a("livesdk_connectioninvite_anchoricon_show", hashMap, new Object[]{Room.class});
        }
    }

    private boolean a(User user) {
        i iVar = this.m;
        if (iVar == null) {
            return false;
        }
        Iterator<User> it = iVar.f().j().iterator();
        while (it.hasNext()) {
            if (((User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite")).getId() == user.getId()) {
                return true;
            }
        }
        return false;
    }

    private boolean b(User user) {
        i iVar = this.m;
        if (iVar == null) {
            return false;
        }
        Iterator<User> it = iVar.f().m().iterator();
        while (it.hasNext()) {
            if (((User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite")).getId() == user.getId()) {
                return true;
            }
        }
        return false;
    }

    private boolean a(String str) {
        i iVar = this.m;
        return iVar != null && iVar.f().l().contains(str);
    }

    private void a(final Room room, final u uVar, final int i) {
        this.j.as.a(true);
        if (this.j.j() != null && this.j.j().get(Integer.valueOf(this.k)) != null) {
            com.bytedance.android.live.linkpk.c cVar = this.j;
            cVar.d((String) ZeusTransformUtils.preCheckCast(cVar.j().get(Integer.valueOf(this.k)), String.class, "com.byted.broadcast.lite"));
        }
        if (room.getOwner() == null || this.m == null) {
            return;
        }
        if (l.b(((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getLinkMode(), 2) && ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService().a()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_audience_reject, "string", "ttlive_interact_pk_audience_reject"));
            return;
        }
        if (room.getLinkMicInfo() == null && uVar != null && uVar.f != null && uVar.f.a) {
            if (this.m.f().n().size() <= 1 || a(room.getOwner()) || uVar.f.b) {
                if (room.linkMap.containsKey(String.valueOf(7)) && uVar.e != null && uVar.e.a.size() < 4) {
                    if (b(room.getOwner())) {
                        this.h.a(room, 1);
                        return;
                    }
                    if (((Long) ZeusTransformUtils.preCheckCast(room.linkMap.get(String.valueOf(7)), Long.class, "com.byted.broadcast.lite")).longValue() != this.j.f4368c) {
                        if (!this.m.f().j().isEmpty()) {
                            new LinkAlertDialog.a(this.l).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_apply_link_confirm_title, "string", "ttlive_anchor_link_dialog_apply_link_confirm_title"))).b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_apply_link_confirm_message, "string", "ttlive_anchor_link_dialog_apply_link_confirm_message"))).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_confirm_negative_button, "string", "ttlive_anchor_link_dialog_confirm_negative_button")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.l.-$$Lambda$e$cHuGVRozn639Gs0jsLqTZVdA_4g
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i2) {
                                    e.c(dialogInterface, i2);
                                }
                            }).b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_confirm_positive_button, "string", "ttlive_anchor_link_dialog_confirm_positive_button")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.l.-$$Lambda$e$3pTCNnjQ-oAO3AAst36dDRcBx-0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i2) {
                                    e.this.c(room, uVar, i, dialogInterface, i2);
                                }
                            }).g();
                        } else if (!this.m.f().f().isEmpty() && this.m.f().m().isEmpty()) {
                            new LinkAlertDialog.a(this.l).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_apply_link_confirm_title, "string", "ttlive_anchor_link_dialog_apply_link_confirm_title"))).b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_apply_link_confirm_quit_message, "string", "ttlive_anchor_link_dialog_apply_link_confirm_quit_message"))).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_confirm_negative_button, "string", "ttlive_anchor_link_dialog_confirm_negative_button")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.l.-$$Lambda$e$4Vy-n1h9ny2f5w2Vu3m8FbW9t9s
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i2) {
                                    e.b(dialogInterface, i2);
                                }
                            }).b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_confirm_positive_button, "string", "ttlive_anchor_link_dialog_confirm_positive_button")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.l.-$$Lambda$e$_7vJWTRm-0u-UheTbWsaC42XQDc
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i2) {
                                    e.this.b(room, uVar, i, dialogInterface, i2);
                                }
                            }).g();
                        } else if (this.m.f().m().isEmpty()) {
                            this.h.b(room, this.k, uVar, i);
                        } else {
                            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_can_not_apply_two_link, "string", "ttlive_anchor_link_can_not_apply_two_link")));
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("anchor_connect_status", String.valueOf(uVar.e.a.size()));
                        JSONArray jSONArray = new JSONArray();
                        if (uVar.e != null && uVar.e.a != null) {
                            Iterator it = uVar.e.a.iterator();
                            while (it.hasNext()) {
                                p pVar = (p) ZeusTransformUtils.preCheckCast(it.next(), p.class, "com.byted.broadcast.lite");
                                if (pVar.a() != this.j.aD) {
                                    jSONArray.put(pVar.a());
                                }
                            }
                        }
                        hashMap.put("connecting_list", jSONArray.toString());
                        hashMap.put("right_user_id", String.valueOf(this.j.aD));
                        Long l = 0L;
                        if (room.linkMap != null && room.linkMap.containsKey(String.valueOf(7))) {
                            l = (Long) ZeusTransformUtils.preCheckCast(room.linkMap.get(String.valueOf(7)), Long.class, "com.byted.broadcast.lite");
                        }
                        com.bytedance.android.livesdk.u.c.b k = this.j.k();
                        if (l != null) {
                            k.a(l.longValue());
                        }
                        h.a().a("livesdk_apply_icon_click", hashMap, new Object[]{Room.class, k});
                        return;
                    }
                    return;
                }
                if (a(room.getOwner())) {
                    this.h.a(room, 0);
                    return;
                }
                if (!this.m.f().m().isEmpty()) {
                    new LinkAlertDialog.a(this.l).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_invite_link_confirm_title, "string", "ttlive_anchor_link_dialog_invite_link_confirm_title"))).b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_invite_link_confirm_message, "string", "ttlive_anchor_link_dialog_invite_link_confirm_message"))).a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_confirm_negative_button, "string", "ttlive_anchor_link_dialog_confirm_negative_button")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.l.-$$Lambda$e$1FMKuefRKht4AaNqOKhCi0tubgk
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            e.a(dialogInterface, i2);
                        }
                    }).b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_dialog_confirm_positive_button, "string", "ttlive_anchor_link_dialog_confirm_positive_button")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.l.-$$Lambda$e$bYL7pdFvdMSEUZ8oXDW4o1yAlCw
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            e.this.a(room, uVar, i, dialogInterface, i2);
                        }
                    }).g();
                    return;
                }
                if (this.m.f().f().size() == 4) {
                    com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_has_already_full_can_not_invite, "string", "ttlive_anchor_link_has_already_full_can_not_invite")));
                } else if (this.m.f().n().size() < 4) {
                    this.h.a(room, this.k, uVar, i);
                } else {
                    com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_link_sup_four_anchor_link_at_most, "string", "ttlive_anchor_link_sup_four_anchor_link_at_most")));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Room room, u uVar, int i, DialogInterface dialogInterface, int i2) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        Iterator<User> it = this.m.f().j().iterator();
        while (it.hasNext()) {
            User user = (User) ZeusTransformUtils.preCheckCast(it.next(), User.class, "com.byted.broadcast.lite");
            if (currentRoom != null) {
                this.m.e().a(com.bytedance.android.live.linkpk.c.h().f4368c, user.getLiveRoomId(), user.getId(), user.getSecUid(), 0, "cancel_for_apply");
            }
        }
        this.h.b(room, this.k, uVar, i);
        dialogInterface2.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Room room, u uVar, int i) {
        this.h.b(room, this.k, uVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(final Room room, final u uVar, final int i, DialogInterface dialogInterface, int i2) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        this.m.a(new Runnable() { // from class: com.bytedance.android.live.liveinteract.multianchor.l.-$$Lambda$e$4luIkHKkHdkr2aXbfc_EyCTQtto
            @Override // java.lang.Runnable
            public final void run() {
                e.this.b(room, uVar, i);
            }
        }, false, "leave_for_apply");
        dialogInterface2.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, u uVar, int i, DialogInterface dialogInterface, int i2) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (!this.m.f().m().isEmpty()) {
            User user = (User) ZeusTransformUtils.preCheckCast(this.m.f().m().get(0), User.class, "com.byted.broadcast.lite");
            if (currentRoom != null) {
                this.m.e().a(com.bytedance.android.live.linkpk.c.h().f4368c, user.getLiveRoomId(), user.getId(), user.getSecUid(), 1, "cancel_for_invite");
            }
        }
        this.h.a(room, this.k, uVar, i);
        dialogInterface2.dismiss();
    }

    private boolean a(u uVar) {
        return uVar != null && (uVar.b == u.a.d.ordinal() || uVar.b == u.a.e.ordinal()) && uVar.a != null && uVar.a.length() > 0;
    }

    private String a(String str, int i) {
        if (str.length() <= i) {
            return str;
        }
        return str.substring(0, i - 1) + "...";
    }
}
