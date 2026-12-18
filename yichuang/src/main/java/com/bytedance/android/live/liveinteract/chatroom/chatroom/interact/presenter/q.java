package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.model.interact.l;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.bm;
import com.bytedance.android.livesdk.message.model.br;
import com.bytedance.android.livesdk.message.model.bu;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.MvpListInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.ugc.live.b.a.a_.b;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: LinkPkMvpPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class q extends n<a> implements Observer<d>, g {

    /* renamed from: a, reason: collision with root package name */
    private Room f5103a;

    /* renamed from: b, reason: collision with root package name */
    private c f5104b = c.h();
    private List<MvpListInfo> e;

    /* compiled from: LinkPkMvpPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends j {
        void a(User user, User user2, l lVar);

        void a(boolean z, boolean z2);
    }

    public /* synthetic */ void a(j jVar) {
        a((a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(d dVar) {
        a((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"));
    }

    public q(com.bytedance.ies.sdk.widgets.a aVar) {
        this.f5103a = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
    }

    public void a(a aVar) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.LINK_MIC_ARMIES.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE_PUNISH.getIntType(), this);
        }
        if (this.f5104b != c.f4366a) {
            this.f5104b.b("data_pk_current_room_interact_info", this).b("data_pk_time_left", this).b("data_pk_state", this);
        }
    }

    public void detachView() {
        this.f5104b.a(this);
        super.detachView();
    }

    public void a(d dVar) {
        if (dVar == null || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c2 = 65535;
        switch (a2.hashCode()) {
            case -1692693464:
                if (a2.equals("data_pk_current_room_interact_info")) {
                    c2 = 0;
                    break;
                }
                break;
            case 208701290:
                if (a2.equals("data_pk_time_left")) {
                    c2 = 1;
                    break;
                }
                break;
            case 1505611330:
                if (a2.equals("data_pk_state")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                com.bytedance.android.live.network.response.d dVar2 = (com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite");
                if (dVar2.data != null) {
                    a((RoomLinkInfo) ZeusTransformUtils.preCheckCast(dVar2.data, RoomLinkInfo.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            case 1:
                if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_MESSAGE_UPDATE_OPT.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    a(this.e);
                    return;
                }
                return;
            case 2:
                if (dVar.b().equals(c.f.PENAL)) {
                    a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public void onMessage(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, br.class)) {
            this.e = null;
            this.f5104b.a("data_pk_mvp_list_anchor", new ArrayList());
            this.f5104b.a("data_pk_mvp_list_guest", new ArrayList());
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(true, true);
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bm.class)) {
            bm bmVar = (bm) ZeusTransformUtils.preCheckCast(bVar2, bm.class, "com.byted.broadcast.lite");
            if (bmVar.a == null) {
                bmVar.a = new ArrayList();
            }
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_MESSAGE_UPDATE_OPT.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.e = bmVar.a;
                return;
            } else {
                a(bmVar.a);
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar2, bu.class)) {
            a((bu) ZeusTransformUtils.preCheckCast(bVar2, bu.class, "com.byted.broadcast.lite"));
        }
    }

    private void a() {
        List list;
        String a2;
        c.e eVar = (c.e) ZeusTransformUtils.preCheckCast(this.f5104b.b("data_pk_result", c.e.EVEN), c.e.class, "com.byted.broadcast.lite");
        if (eVar == c.e.LEFT_WON) {
            list = (List) ZeusTransformUtils.preCheckCast(this.f5104b.e("data_pk_mvp_list_anchor"), List.class, "com.byted.broadcast.lite");
        } else if (eVar != c.e.RIGHT_WON) {
            return;
        } else {
            list = (List) ZeusTransformUtils.preCheckCast(this.f5104b.e("data_pk_mvp_list_guest"), List.class, "com.byted.broadcast.lite");
        }
        if (Lists.isEmpty(list)) {
            return;
        }
        String str = ((MvpListInfo.MvpExtra) ZeusTransformUtils.preCheckCast(list.get(0), MvpListInfo.MvpExtra.class, "com.byted.broadcast.lite")).nickname;
        if (((MvpListInfo.MvpExtra) ZeusTransformUtils.preCheckCast(list.get(0), MvpListInfo.MvpExtra.class, "com.byted.broadcast.lite")).userId == ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b()) {
            a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_mvp_self_message, "string", "ttlive_live_interact_pk_mvp_self_message"));
        } else {
            a2 = eVar == c.e.LEFT_WON ? an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_mvp_others_message, "string", "ttlive_live_interact_pk_mvp_others_message"), str) : null;
        }
        if (a2 != null) {
            dy a3 = com.bytedance.android.livesdk.chatroom.bl.b.a(this.f5103a.getId(), a2);
            if (this.d != null) {
                this.d.a(a3, true);
            }
        }
    }

    private void a(List<MvpListInfo> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2)) {
            this.f5104b.a("data_pk_mvp_list_anchor", new ArrayList());
            this.f5104b.a("data_pk_mvp_list_guest", new ArrayList());
            return;
        }
        if (list2.get(0) != null) {
            this.f5104b.a("data_pk_mvp_list_anchor", ((MvpListInfo) ZeusTransformUtils.preCheckCast(list2.get(0), MvpListInfo.class, "com.byted.broadcast.lite")).rankList);
        }
        if (list2.size() < 2 || list2.get(1) == null) {
            return;
        }
        this.f5104b.a("data_pk_mvp_list_guest", ((MvpListInfo) ZeusTransformUtils.preCheckCast(list2.get(1), MvpListInfo.class, "com.byted.broadcast.lite")).rankList);
    }

    private void a(RoomLinkInfo roomLinkInfo) {
        if (roomLinkInfo.mvpListInfoList != null) {
            bm bmVar = new bm();
            ArrayList arrayList = new ArrayList();
            Iterator it = roomLinkInfo.mvpListInfoList.iterator();
            MvpListInfo mvpListInfo = null;
            MvpListInfo mvpListInfo2 = null;
            while (it.hasNext()) {
                MvpListInfo mvpListInfo3 = (MvpListInfo) ZeusTransformUtils.preCheckCast(it.next(), MvpListInfo.class, "com.byted.broadcast.lite");
                if (TextUtils.equals(mvpListInfo3.anchorId, this.f5103a.getOwnerUserId())) {
                    mvpListInfo = mvpListInfo3;
                } else {
                    mvpListInfo2 = mvpListInfo3;
                }
            }
            arrayList.add(mvpListInfo);
            arrayList.add(mvpListInfo2);
            bmVar.a = arrayList;
            if (this.d != null) {
                this.d.a(bmVar, true);
            }
            a(arrayList);
        }
    }

    private void a(bu buVar) {
        if (buVar.a != 101 || buVar.d == null || buVar.h == null || buVar.f == null) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(buVar.d, buVar.h, buVar.f);
    }
}
