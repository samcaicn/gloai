package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.LinkRankApi;
import com.bytedance.android.live.liveinteract.api.data.a.a.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarAudioInteractBehavior;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.adapter.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.c;
import com.bytedance.android.live.liveinteract.plantform.a.h;
import com.bytedance.android.live.liveinteract.plantform.core.u;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.by;
import com.bytedance.android.livesdk.rank.IRankService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.LinkAudioGuideConfig;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.ss.avframework.livestreamv2.c.b;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: LinkInRoomAudioWindowManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements a.InterfaceC0110a, a.b, f.a, h.b<d>, g {

    /* renamed from: a, reason: collision with root package name */
    private Context f5199a;

    /* renamed from: b, reason: collision with root package name */
    private FrameLayout f5200b;

    /* renamed from: c, reason: collision with root package name */
    private RecyclerView f5201c;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.adapter.a d;
    private u e;
    private Room f;
    private boolean g;
    private com.bytedance.android.live.liveinteract.api.c.f h;
    private boolean i;
    private com.bytedance.android.livesdk.chatroom.g.f j;
    private Map<String, Boolean> k;
    private com.bytedance.ies.sdk.widgets.a l;
    private b m;
    private ToolbarAudioInteractBehavior n;
    private C0121a o;
    private boolean p;
    private Disposable q;
    private Disposable r;
    private DialogFragment s;
    private com.ss.ugc.live.b.a.c.d t;
    private Observer<com.bytedance.ies.sdk.widgets.d> u;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b v;
    private c w;
    private DynamicEmojiDialog x;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    @Override // com.bytedance.android.live.liveinteract.api.data.a.a.a.InterfaceC0110a
    public boolean isVersionSupported(int i) {
        return i == 3;
    }

    public void onLockListChanged(List<com.bytedance.android.live.liveinteract.multianchor.g.g> list) {
    }

    public void onPreOnlineListChanged(List<d> list) {
    }

    public void onUserStateChanged(String str, String str2, boolean z) {
    }

    public a(Room room, boolean z, FrameLayout frameLayout, u uVar, Context context, com.bytedance.android.livesdk.chatroom.g.f fVar, com.bytedance.ies.sdk.widgets.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.chatroom.g.f fVar2 = (com.bytedance.android.livesdk.chatroom.g.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.chatroom.g.f.class, "com.byted.broadcast.lite");
        this.k = new HashMap(9);
        this.o = new C0121a();
        this.p = true;
        this.u = new Observer<com.bytedance.ies.sdk.widgets.d>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a.1
            @Override // androidx.lifecycle.Observer
            public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
                a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.ies.sdk.widgets.d dVar) {
                if (dVar != null && "data_audio_chat_support_send_gift_to_linker".equals(dVar.a())) {
                    boolean booleanValue = dVar.b() != null ? ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : false;
                    if (a.this.d != null) {
                        Iterator<d> it = a.this.d.b().iterator();
                        while (it.hasNext()) {
                            ((d) ZeusTransformUtils.preCheckCast(it.next(), d.class, "com.byted.broadcast.lite")).B = booleanValue;
                        }
                        a.this.d.notifyDataSetChanged();
                    }
                }
            }
        };
        this.f5199a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = room;
        this.g = z;
        this.f5200b = frameLayout;
        this.e = uVar;
        this.h = new com.bytedance.android.live.liveinteract.api.c.f(this);
        this.j = fVar2;
        this.l = aVar;
        aVar.a("data_audio_chat_support_send_gift_to_linker", this.u);
    }

    public void a(ToolbarAudioInteractBehavior toolbarAudioInteractBehavior) {
        this.n = toolbarAudioInteractBehavior;
    }

    @Override // com.bytedance.android.live.liveinteract.api.data.a.a.a.InterfaceC0110a
    public void onSeiUpdated(SeiAppData seiAppData) {
        if (seiAppData == null || seiAppData.getGrids() == null || seiAppData.getGrids().isEmpty()) {
            return;
        }
        List grids = seiAppData.getGrids();
        int size = grids.size();
        String[] strArr = new String[size];
        boolean[] zArr = new boolean[size];
        for (int i = 0; i < size; i++) {
            SeiRegion seiRegion = (SeiRegion) ZeusTransformUtils.preCheckCast(grids.get(i), SeiRegion.class, "com.byted.broadcast.lite");
            strArr[i] = String.valueOf(seiRegion.getInteractId());
            zArr[i] = seiRegion.isTalking();
        }
        a(strArr, zArr);
    }

    public void a(String[] strArr, boolean[] zArr) {
        com.bytedance.android.livesdk.chatroom.g.f fVar;
        for (int i = 0; i < strArr.length; i++) {
            this.k.put(strArr[i], Boolean.valueOf(zArr[i]));
        }
        String c2 = this.e.c(this.f.getOwner().getId());
        if (this.k.containsKey(String.valueOf(c2)) && (fVar = this.j) != null) {
            fVar.a(c2, ((Boolean) ZeusTransformUtils.preCheckCast(this.k.get(String.valueOf(c2)), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }
        this.d.a(this.k);
    }

    public void onOnlineListChanged(List<d> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        IAudioTalkService a2 = IAudioTalkService.f4577a.a();
        if (a2 != null) {
            a2.l();
        }
        ArrayList arrayList = new ArrayList(8);
        if (af.a(list2)) {
            return;
        }
        if (list2.size() > 0 && list2.size() <= 9) {
            if (this.j != null && list2.get(0) != null && ((d) ZeusTransformUtils.preCheckCast(list2.get(0), d.class, "com.byted.broadcast.lite")).a() != null) {
                this.j.b(((d) ZeusTransformUtils.preCheckCast(list2.get(0), d.class, "com.byted.broadcast.lite")).a().getId(), ((d) ZeusTransformUtils.preCheckCast(list2.get(0), d.class, "com.byted.broadcast.lite")).d != 0);
            }
            for (int i = 0; i < 8; i++) {
                d dVar = new d();
                dVar.a((String) null);
                arrayList.add(dVar);
            }
            boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.l.b("data_audio_chat_support_send_gift_to_linker", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            for (int i2 = 0; i2 < list2.size(); i2++) {
                d dVar2 = (d) ZeusTransformUtils.preCheckCast(list2.get(i2), d.class, "com.byted.broadcast.lite");
                if (dVar2.c > 0 && dVar2.c < 9) {
                    if (this.p && this.l != null && dVar2.a() != null && TextUtils.equals(dVar2.a().getId(), ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b()) && dVar2.f() != 1) {
                        dVar2.f();
                    }
                    dVar2.B = booleanValue;
                    arrayList.set(dVar2.c - 1, dVar2);
                }
            }
            this.d.a(arrayList);
        }
        this.p = false;
        if (list2.size() > com.bytedance.android.live.linkpk.d.h().f4396a) {
            com.bytedance.android.live.linkpk.d.h().f4396a = list2.size();
        }
    }

    public void onWaitingListChanged(List<d> list, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.g || ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
            com.bytedance.android.livesdk.chatroom.g.f fVar = this.j;
            if (fVar != null) {
                fVar.a(list2);
            }
            if (Lists.isEmpty(list2)) {
                this.l.a("data_audio_talk_dot_with_number_show", "");
                return;
            }
            int d = this.e.d();
            IAudioTalkService a2 = IAudioTalkService.f4577a.a();
            if (a2 != null) {
                d = a2.m();
            }
            int size = list2.size() - d;
            String num = Integer.toString(size);
            if (size > 99) {
                num = "99+";
            }
            this.l.a("data_audio_talk_dot_with_number_show", size > 0 ? num : "");
        }
    }

    public void onTicketUpdated(String str, long j) {
        int a2 = this.d.a(str, j);
        if (a2 < 0) {
            return;
        }
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.f5201c.findViewHolderForAdapterPosition(a2);
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, a.C0116a.class)) {
            ((a.C0116a) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, a.C0116a.class, "com.byted.broadcast.lite")).a(j);
        }
    }

    public void onUserLeaved(String str, String str2) {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b bVar;
        if (this.g) {
            if (!TextUtils.isEmpty(str) && ((bVar = this.v) == null || str != bVar.c())) {
                d a2 = this.e.a(str, str2);
                if (a2 == null || a2.a() == null) {
                    return;
                }
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_leave_hint_to_anchor, "string", "ttlive_live_interact_guest_leave_hint_to_anchor"), d.b(a2.a().getNickName())));
                return;
            }
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b bVar2 = this.v;
            if (bVar2 != null) {
                bVar2.c("");
            }
        }
    }

    public void a() {
        com.bytedance.android.live.liveinteract.api.b.event.d dVar = new com.bytedance.android.live.liveinteract.api.b.event.d(true);
        com.bytedance.android.livesdk.ak.a.a().a(dVar);
        this.l.a("cmd_interact_audio", dVar);
        this.i = true;
        if (this.g) {
            al.a().a(ToolbarButton.INTERACTION_ROOM, this.o);
            this.o.b(0);
        }
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f5200b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_radio_interact_guest, "layout", "ttlive_view_radio_interact_guest"), this.f5200b, false, "com.byted.broadcast.lite"), RecyclerView.class, "com.byted.broadcast.lite");
        this.f5201c = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f5200b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4));
        this.f5201c.setItemAnimator(null);
        f();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 1);
        layoutParams.topMargin = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_live_interact_waiting_list_margin_top, "dimen", "ttlive_live_interact_waiting_list_margin_top"));
        this.f5200b.addView(this.f5201c, layoutParams);
        this.e.a(this);
        com.ss.ugc.live.b.a.c.d dVar2 = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.l.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        this.t = dVar2;
        if (dVar2 != null) {
            dVar2.a(MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.getIntType(), this);
        }
    }

    private void f() {
        ArrayList arrayList = new ArrayList(8);
        for (int i = 0; i < 8; i++) {
            d dVar = new d();
            dVar.a((String) null);
            arrayList.add(dVar);
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.adapter.a aVar = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.adapter.a(arrayList, this, this.g);
        this.d = aVar;
        this.f5201c.setAdapter(aVar);
    }

    public void b() {
        this.i = false;
        this.o.b(8);
        al.a().b(ToolbarButton.INTERACTION_ROOM, this.o);
        DynamicEmojiDialog dynamicEmojiDialog = this.x;
        if (dynamicEmojiDialog != null && dynamicEmojiDialog.isShowing()) {
            this.x.dismiss();
        }
        c cVar = this.w;
        if (cVar != null && cVar.isShowing()) {
            this.w.dismiss();
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b bVar = this.v;
        if (bVar != null) {
            bVar.detachView();
        }
        com.ss.ugc.live.b.a.c.d dVar = this.t;
        if (dVar != null) {
            dVar.a(this);
        }
        this.f5200b.removeAllViews();
        com.bytedance.android.live.liveinteract.api.b.event.d dVar2 = new com.bytedance.android.live.liveinteract.api.b.event.d(false);
        com.bytedance.android.livesdk.ak.a.a().a(dVar2);
        this.l.a("cmd_interact_audio", dVar2);
        this.l.c("data_audio_chat_support_send_gift_to_linker", this.u);
        Disposable disposable = this.q;
        if (disposable != null && !disposable.isDisposed()) {
            this.q.dispose();
        }
        this.q = null;
        Disposable disposable2 = this.r;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.r.dispose();
        }
        this.r = null;
        DialogFragment dialogFragment = this.s;
        if (dialogFragment != null && dialogFragment.getDialog() != null && this.s.getDialog().isShowing()) {
            this.s.dismissAllowingStateLoss();
        }
        this.s = null;
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, by.class)) {
            by byVar = (by) ZeusTransformUtils.preCheckCast(bVar2, by.class, "com.byted.broadcast.lite");
            int a2 = this.d.a(byVar.a.getId());
            if (a2 < 0) {
                return;
            }
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.f5201c.findViewHolderForAdapterPosition(a2);
            if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, a.C0116a.class)) {
                ((a.C0116a) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, a.C0116a.class, "com.byted.broadcast.lite")).a(byVar);
            }
        }
    }

    public void a(String str) {
        if (this.i) {
            this.h.a(str);
        }
    }

    public void a(b bVar) {
        this.m = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a.b
    public void a(int i, boolean z) {
        boolean z2 = this.g;
        if (!z2) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_version_no_support, "string", "ttlive_version_no_support"));
            return;
        }
        if (z2) {
            a(z, "seat");
            return;
        }
        if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
            a(z, "seat");
            return;
        }
        int i2 = com.bytedance.android.live.liveinteract.plantform.c.a.b;
        if (z) {
            i2 = com.bytedance.android.live.liveinteract.plantform.c.a.e;
        }
        a(i + 1, i2);
    }

    private void a(int i, int i2) {
        IAudioTalkService a2 = IAudioTalkService.f4577a.a();
        if (a2 != null) {
            a2.a(i, i2);
        }
    }

    private void a(boolean z, String str) {
        IAudioTalkService a2 = IAudioTalkService.f4577a.a();
        if (a2 != null) {
            a2.a(z, str);
        }
    }

    public void a(int i) {
        if (this.g) {
            return;
        }
        if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
            a(false, "bottom");
            return;
        }
        if (i == 0) {
            a(-1, com.bytedance.android.live.liveinteract.plantform.c.a.c);
            return;
        }
        if (i == 1) {
            new com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.b(this.f5199a, this.l, this.f).show();
            return;
        }
        if (i != 2) {
            return;
        }
        if (((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isEnableTalkRoomEmoji()) {
            DynamicEmojiDialog.Companion.newInstance(this.f5199a, this.l, true, "bottom").show();
            return;
        }
        this.v = g();
        d b2 = this.e.b(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b(), com.bytedance.android.live.linkpk.d.h().d);
        if (b2 != null) {
            c c2 = new c(this.f5199a, this.l, b2, this.v, this.g, this.m, this.n).c("bottom");
            this.w = c2;
            c2.show();
            return;
        }
        com.bytedance.android.live.core.b.a.e("ttlive_link", "try show dialog when user info is null");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a.b
    public void a(d dVar) {
        c(dVar);
        if (d(dVar).booleanValue() && ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isEnableTalkRoomEmoji()) {
            this.l.a("data_self_is_silenced", Boolean.valueOf(dVar.d != 0));
            DynamicEmojiDialog newInstance = DynamicEmojiDialog.Companion.newInstance(this.f5199a, this.l, true, "seat");
            this.x = newInstance;
            newInstance.show();
            return;
        }
        if (this.g || ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h() || d(dVar).booleanValue()) {
            this.v = g();
            c c2 = new c(this.f5199a, this.l, dVar, this.v, this.g, this.m, this.n).c("seat");
            this.w = c2;
            c2.show();
            return;
        }
        if (dVar == null || TextUtils.equals(dVar.a().getId(), ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            return;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(dVar.a()).setClickUserPosition("linked_audience_multiaudience").setReportSource("audience_audio").setReportType("data_card_linked_audience_mutiaudience").setShowSendGift(true));
    }

    private void c(d dVar) {
        if (dVar == null || dVar.a() == null) {
            return;
        }
        j.a(dVar.a().getId(), d(dVar).booleanValue() ? "oneself" : TextUtils.equals(dVar.a().getId(), this.f.getOwnerUserId()) ? "anchor" : "audience");
    }

    private Boolean d(d dVar) {
        return Boolean.valueOf((dVar == null || dVar.a() == null || !TextUtils.equals(dVar.a().getId(), ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b())) ? false : true);
    }

    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b g() {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b bVar = this.v;
        return bVar == null ? new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b(this.f, this.g, this.e) : bVar;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a.b
    public void a(int i, boolean z, User user) {
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.f5201c.findViewHolderForAdapterPosition(i);
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, a.C0116a.class)) {
            ((a.C0116a) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, a.C0116a.class, "com.byted.broadcast.lite")).a(z);
        }
        com.bytedance.android.livesdk.chatroom.g.f fVar = this.j;
        if (fVar != null) {
            fVar.a(user, z);
        }
    }

    public int c() {
        for (int i = 0; i < 8; i++) {
            if (ZeusTransformUtils.instanceOf(this.f5201c.findViewHolderForAdapterPosition(i), a.c.class)) {
                return i;
            }
        }
        return -1;
    }

    public void b(int i) {
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.f5201c.findViewHolderForAdapterPosition(i);
        if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, a.c.class)) {
            final a.c cVar = (a.c) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, a.c.class, "com.byted.broadcast.lite");
            cVar.a();
            this.r = Observable.timer(((LinkAudioGuideConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_AUDIO_LINK_GUIDE_CONFIG.getValue(), LinkAudioGuideConfig.class, "com.byted.broadcast.lite")).repeatCount * 1240, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.-$$Lambda$a$4zzWD9Bi4V4O6CBYZcfr_YSanio
                public final void accept(Object obj) {
                    a.c.this.b();
                }
            });
        }
    }

    public void d() {
        for (int i = 0; i < 8; i++) {
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.f5201c.findViewHolderForAdapterPosition(i);
            if (ZeusTransformUtils.instanceOf(findViewHolderForAdapterPosition, a.c.class)) {
                ((a.c) ZeusTransformUtils.preCheckCast(findViewHolderForAdapterPosition, a.c.class, "com.byted.broadcast.lite")).b();
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a.b
    public void b(final d dVar) {
        Room room;
        Disposable disposable = this.q;
        if ((disposable != null && !disposable.isDisposed()) || (room = this.f) == null || room.getOwner() == null || dVar == null || dVar.a() == null) {
            return;
        }
        this.q = ((LinkRankApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkRankApi.class), LinkRankApi.class, "com.byted.broadcast.lite")).getLinkerRankList(this.f.getId(), this.f.getOwner().getId(), dVar.a().getId(), 5L).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.-$$Lambda$a$RYiZ2FQKK4FnC1eXe567w6cPcKQ
            public final void accept(Object obj) {
                a.this.a(dVar, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.-$$Lambda$a$DBiTtzZkkcXDoqXJgaa0w-513Nk
            public final void accept(Object obj) {
                a.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar, com.bytedance.android.live.network.response.d dVar2) throws Exception {
        if (dVar2 == null || dVar2.data == null) {
            return;
        }
        DialogFragment dialogFragment = this.s;
        if (dialogFragment == null || dialogFragment.getDialog() == null || !this.s.getDialog().isShowing()) {
            DialogFragment linkerRankDialog = ((IRankService) ZeusTransformUtils.preCheckCast(e.a(IRankService.class), IRankService.class, "com.byted.broadcast.lite")).getLinkerRankDialog((FragmentActivity) ZeusTransformUtils.preCheckCast(this.f5199a, FragmentActivity.class, "com.byted.broadcast.lite"), this.l, (com.bytedance.android.livesdk.rank.model.e) ZeusTransformUtils.preCheckCast(dVar2.data, com.bytedance.android.livesdk.rank.model.e.class, "com.byted.broadcast.lite"), dVar.a());
            this.s = linkerRankDialog;
            linkerRankDialog.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.f5199a, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinerRankDialog");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a.b
    public void a(by byVar) {
        this.l.a("cmd_show_dynamic_emoji_in_comment", byVar);
    }

    public void e() {
        this.d.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LinkInRoomAudioWindowManager.java */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class C0121a implements Observer<com.bytedance.ies.sdk.widgets.d>, n.b {

        /* renamed from: b, reason: collision with root package name */
        private View f5204b;

        /* renamed from: c, reason: collision with root package name */
        private View f5205c;
        private View d;
        private TextView e;
        private com.bytedance.android.livesdk.popup.b f;
        private Disposable g;
        private int h;
        private com.bytedance.ies.sdk.widgets.a i;

        public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
            n.b.-CC.$default$a(this, aVar);
        }

        public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.d dVar) {
            n.b.-CC.$default$a(this, dVar);
        }

        public /* synthetic */ void b(boolean z) {
            n.b.-CC.$default$b(this, z);
        }

        private C0121a() {
            this.h = 0;
        }

        @Override // androidx.lifecycle.Observer
        public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
        }

        public void onClick(View view) {
            this.i.a("cmd_interact_state_change", new v(0));
        }

        public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            this.i = aVar;
            aVar.a("data_audio_talk_dot_with_number_show", this);
            this.f5204b = view;
            this.f5205c = view.findViewById(ZeusTransformUtils.mapRes(R.id.opened, "id", "opened"));
            this.d = this.f5204b.findViewById(ZeusTransformUtils.mapRes(R.id.waiting, "id", "waiting"));
            this.e = (TextView) ZeusTransformUtils.preCheckCast(this.f5204b.findViewById(ZeusTransformUtils.mapRes(R.id.number_dot, "id", "number_dot")), TextView.class, "com.byted.broadcast.lite");
            UIUtils.setViewVisibility(this.f5205c, 0);
            UIUtils.setViewVisibility(this.f5204b, 0);
            UIUtils.setViewVisibility(this.d, 8);
            UIUtils.setViewVisibility(this.e, 8);
        }

        void a(int i) {
            if (!a.this.g || this.f5204b == null) {
                return;
            }
            if (i > 0) {
                UIUtils.setViewVisibility(this.f5205c, 8);
                UIUtils.setViewVisibility(this.d, 0);
            } else {
                UIUtils.setViewVisibility(this.f5205c, 0);
                UIUtils.setViewVisibility(this.d, 8);
            }
            a();
            if (i <= 0 || i - this.h <= 0) {
                this.h = i;
                return;
            }
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            this.h = i;
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.f5199a, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_popup_interact_tip, "layout", "ttlive_view_popup_interact_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_interact_tip, "id", "tv_interact_tip")), TextView.class, "com.byted.broadcast.lite");
            View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_interact_tip_arrow, "id", "iv_interact_tip_arrow"));
            textView.setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_waiting_hint, "string", "ttlive_live_interact_waiting_hint"), Integer.valueOf(i)));
            com.bytedance.android.livesdk.popup.b c2 = ((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.this.f5199a, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).b(inflate), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).b(an.a(44.0f)), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c();
            this.f = c2;
            c2.a(this.f5204b, 1, 2, an.a(-42.0f), an.a(-3.0f));
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            if (ZeusTransformUtils.instanceOf(layoutParams, LinearLayout.LayoutParams.class)) {
                ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite")).gravity = 3;
                UIUtils.updateLayoutMargin(findViewById, an.a(8.0f), -3, -3, -3);
            }
            this.g = Observable.timer(PushUIConfigWrapper.dismissTime, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.-$$Lambda$a$a$D9iov5TshKJ0EWPHe4O5nOnvXks
                public final void accept(Object obj) {
                    a.C0121a.this.a((Long) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Long l) throws Exception {
            a();
        }

        private void a() {
            com.bytedance.android.livesdk.popup.b bVar = this.f;
            if (bVar == null || !bVar.i()) {
                return;
            }
            this.f.j();
        }

        public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            this.i.a(this);
        }

        public void b(int i) {
            if (a.this.g) {
                if (i == 8) {
                    a();
                }
                UIUtils.setViewVisibility(this.f5204b, i);
            }
        }

        public void a(com.bytedance.ies.sdk.widgets.d dVar) {
            if (dVar == null || dVar.a().isEmpty() || dVar.b() == null || !dVar.a().equals("data_audio_talk_dot_with_number_show")) {
                return;
            }
            String str = (String) ZeusTransformUtils.preCheckCast(dVar.b(), String.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(str)) {
                this.e.setVisibility(8);
            } else {
                this.e.setText(str);
                this.e.setVisibility(0);
            }
            try {
                a(Integer.parseInt(str));
            } catch (Exception unused) {
                a(0);
            }
        }
    }
}
