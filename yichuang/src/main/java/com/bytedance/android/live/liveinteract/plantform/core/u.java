package com.bytedance.android.live.liveinteract.plantform.core;

import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.model.i;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.message.f;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.cd;
import com.bytedance.android.livesdk.message.model.cg;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.a;
import com.ss.ugc.live.b.a.a_.b;
import com.ss.ugc.live.b.a.c_.d;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: LinkUserInfoCenter.java */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class u implements g {
    private d a;
    private boolean b;
    private boolean c;
    private boolean d;
    private Room e;
    private boolean f;
    private a h;
    private boolean n;
    private List<h.b<com.bytedance.android.live.liveinteract.plantform.model.d>> g = new ArrayList();
    private final CompositeDisposable i = new CompositeDisposable();
    private CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> j = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> k = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> l = new CopyOnWriteArrayList<>();
    private Map<String, Boolean> m = new HashMap();
    private Observer<com.bytedance.ies.sdk.widgets.d> o = new Observer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$4MwY-vlHLNx_cnFyLpPFPsIc-_w
        public final void onChanged(Object obj) {
            u.this.a((com.bytedance.ies.sdk.widgets.d) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(com.bytedance.android.live.network.response.d dVar) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(com.bytedance.android.live.network.response.d dVar) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Throwable th) throws Exception {
    }

    public u(Room room, a aVar) {
        this.e = room;
        this.h = aVar;
        this.n = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.a = (d) ZeusTransformUtils.preCheckCast(aVar.e("data_message_manager"), d.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        a((v) ZeusTransformUtils.preCheckCast(dVar.b(), v.class, "com.byted.broadcast.lite"));
    }

    public void a() {
        d dVar = this.a;
        if (dVar != null) {
            dVar.a(MessageType.LINK_MIC.getIntType(), this);
            this.a.a(MessageType.LINK_MIC_SIGNAL.getIntType(), this);
            this.a.a(MessageType.LINKER_CONTRIBUTE_MESSAGE.getIntType(), this);
        }
        this.h.b("cmd_interact_state_change", this.o);
        this.f = true;
        a(true);
        b(true);
    }

    public void b() {
        this.f = false;
        this.h.c("cmd_interact_state_change", this.o);
        this.i.clear();
        CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> copyOnWriteArrayList = this.j;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        d dVar = this.a;
        if (dVar != null) {
            dVar.a(this);
        }
    }

    public void a(h.b<com.bytedance.android.live.liveinteract.plantform.model.d> bVar) {
        this.g.add((h.b) ZeusTransformUtils.wrapperContextForParams(bVar, h.b.class, "com.byted.broadcast.lite"));
    }

    public void b(h.b<com.bytedance.android.live.liveinteract.plantform.model.d> bVar) {
        this.g.remove((h.b) ZeusTransformUtils.wrapperContextForParams(bVar, h.b.class, "com.byted.broadcast.lite"));
    }

    public void onMessage(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (this.f) {
            if (ZeusTransformUtils.instanceOf(bVar2, ca.class)) {
                int type = ((ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite")).getType();
                if (type == 5) {
                    b(false);
                    return;
                }
                if (type == 6) {
                    a(false);
                    return;
                }
                if (type == 7) {
                    b(false);
                    a(false);
                    return;
                } else if (type == 10) {
                    a(false);
                    return;
                } else {
                    if (type != 11) {
                        return;
                    }
                    a(false);
                    return;
                }
            }
            if (ZeusTransformUtils.instanceOf(bVar2, cd.class)) {
                cd cdVar = (cd) ZeusTransformUtils.preCheckCast(bVar2, cd.class, "com.byted.broadcast.lite");
                if (cdVar.b() == null) {
                    return;
                }
                f b = cdVar.b();
                try {
                    String str = b.f;
                    if (!TextUtils.isEmpty(b.g)) {
                        str = b.g;
                    }
                    switch (b.i) {
                        case 100101:
                        case 100102:
                            boolean z = b.i == 100102;
                            this.m.put(str, Boolean.valueOf(z));
                            Iterator<h.b<com.bytedance.android.live.liveinteract.plantform.model.d>> it = this.g.iterator();
                            while (it.hasNext()) {
                                ((h.b) ZeusTransformUtils.preCheckCast(it.next(), h.b.class, "com.byted.broadcast.lite")).onUserStateChanged(b.e, str, z);
                            }
                            return;
                        case 101002:
                            Iterator<h.b<com.bytedance.android.live.liveinteract.plantform.model.d>> it2 = this.g.iterator();
                            while (it2.hasNext()) {
                                ((h.b) ZeusTransformUtils.preCheckCast(it2.next(), h.b.class, "com.byted.broadcast.lite")).onUserLeaved(b.e, str);
                            }
                            a(str);
                            c(b.e, str);
                            return;
                        default:
                            return;
                    }
                } catch (NumberFormatException e) {
                    Logger.e(e.toString());
                    return;
                }
            }
            if (ZeusTransformUtils.instanceOf(bVar2, cg.class)) {
                cg cgVar = (cg) ZeusTransformUtils.preCheckCast(bVar2, cg.class, "com.byted.broadcast.lite");
                Iterator<h.b<com.bytedance.android.live.liveinteract.plantform.model.d>> it3 = this.g.iterator();
                while (it3.hasNext()) {
                    ((h.b) ZeusTransformUtils.preCheckCast(it3.next(), h.b.class, "com.byted.broadcast.lite")).onTicketUpdated(cgVar.a, cgVar.c);
                }
                com.bytedance.android.live.liveinteract.plantform.model.d a = a(cgVar.a, "");
                if (a != null) {
                    a.a(cgVar.c);
                }
                if (this.e.getOwner() == null || !TextUtils.equals(cgVar.a, this.e.getOwner().getId())) {
                    return;
                }
                a(cgVar.a, Long.valueOf(cgVar.c));
            }
        }
    }

    private void a(String str, Long l) {
        List list = (List) ZeusTransformUtils.preCheckCast(this.h.b("data_online_changed_list", new ArrayList()), List.class, "com.byted.broadcast.lite");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar.a() != null && TextUtils.equals(dVar.a().getId(), str)) {
                dVar.a(l.longValue());
            }
        }
        this.h.a("data_online_changed_list", new ArrayList(list));
    }

    private void a(v vVar) {
        if (this.f && 6 == vVar.a && ZeusTransformUtils.instanceOf(vVar.b, Long.class) && !this.d) {
            this.d = true;
            this.i.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).contributorRank(this.e.getId(), (String) ZeusTransformUtils.preCheckCast(vVar.b, String.class, "com.byted.broadcast.lite"), 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$cZIzUQHgle1U77Qk_4hjXx_JPiI
                public final void accept(Object obj) {
                    u.this.d((com.bytedance.android.live.network.response.d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$Xg7atk5qV7jbImp0EAye2Qko9g8
                public final void accept(Object obj) {
                    u.this.a((Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.d = false;
    }

    private void b(final boolean z) {
        if (this.b) {
            return;
        }
        this.b = true;
        this.i.add(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getPageList(this.e.getId(), this.e.getOwnerUserId(), 1, 0, 0L, false, "", 0L, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$w6uVPo_XxVrc6oyWBaLlGzzvYGA
            public final void accept(Object obj) {
                u.this.b(z, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$z9sps8eFi5JV-rm5Ribl67pf-X8
            public final void accept(Object obj) {
                u.this.f((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z, com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.b = false;
        List<com.bytedance.android.live.liveinteract.plantform.model.d> list = ((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite")).a;
        if (Lists.isEmpty(list)) {
            this.k.clear();
        } else {
            this.k.clear();
            this.k.addAll(list);
        }
        if (z) {
            a(this.k);
        }
        Iterator<h.b<com.bytedance.android.live.liveinteract.plantform.model.d>> it = this.g.iterator();
        while (it.hasNext()) {
            h.b bVar = (h.b) ZeusTransformUtils.preCheckCast(it.next(), h.b.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.d.h().p = this.k.size();
            bVar.onWaitingListChanged(this.k, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(Throwable th) throws Exception {
        a(th);
        this.b = false;
    }

    public void a(final boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        this.i.add(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).getPageList(this.e.getId(), this.e.getOwnerUserId(), 2, 0, 0L, false, "", 0L, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$g5DpxRZo7Ih2TC8f8WnniHK2Pl8
            public final void accept(Object obj) {
                u.this.a(z, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$hNcWT62C9rRffwuDlxEVP2OX-zo
            public final void accept(Object obj) {
                u.this.e((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.c = false;
        List<com.bytedance.android.live.liveinteract.plantform.model.d> list = ((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite")).a;
        if (Lists.isEmpty(list)) {
            return;
        }
        if (z) {
            a(list);
        }
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(this.j.get(i), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            dVar2.w = true;
            Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    com.bytedance.android.live.liveinteract.plantform.model.d dVar3 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                    if (a(dVar2, dVar3)) {
                        this.j.set(i, dVar3);
                        it.remove();
                        break;
                    }
                }
            }
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it2 = this.j.iterator();
        while (it2.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar4 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar4.w) {
                this.j.remove(dVar4);
                a(dVar4);
            }
        }
        this.j.addAll(list);
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it3 = this.j.iterator();
        while (it3.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar5 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            this.m.put(dVar5.d(), Boolean.valueOf(dVar5.i() == 0));
        }
        Iterator<h.b<com.bytedance.android.live.liveinteract.plantform.model.d>> it4 = this.g.iterator();
        while (it4.hasNext()) {
            ((h.b) ZeusTransformUtils.preCheckCast(it4.next(), h.b.class, "com.byted.broadcast.lite")).onOnlineListChanged(this.j);
        }
        if (this.j != null) {
            com.bytedance.android.live.linkpk.d.h().q = f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Throwable th) throws Exception {
        a(th);
        this.c = false;
    }

    private void a(List<com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (this.n) {
            return;
        }
        String b = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        com.bytedance.android.live.liveinteract.plantform.model.d dVar = null;
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar2 != null && dVar2.a() != null && TextUtils.equals(b, dVar2.a().getId())) {
                dVar = dVar2;
                break;
            }
        }
        if (dVar != null) {
            this.i.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).leave(this.e.getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$rK8IbMQZ97mZLqw9GAxVQpSi25w
                public final void accept(Object obj) {
                    u.c((com.bytedance.android.live.network.response.d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$xJVBUqxMaXkZVchCNnK-ci0ZMCQ
                public final void accept(Object obj) {
                    u.d((Throwable) obj);
                }
            }));
            list2.remove(dVar);
        }
    }

    public List<com.bytedance.android.live.liveinteract.plantform.model.d> c() {
        return this.j;
    }

    public com.bytedance.android.live.liveinteract.plantform.model.d a(String str, String str2) {
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = this.j.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (a(str, str2, dVar)) {
                return dVar;
            }
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it2 = this.k.iterator();
        while (it2.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar2 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (a(str, str2, dVar2)) {
                return dVar2;
            }
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it3 = this.l.iterator();
        while (it3.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar3 = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it3.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (a(str, str2, dVar3)) {
                return dVar3;
            }
        }
        return null;
    }

    public com.bytedance.android.live.liveinteract.plantform.model.d b(String str, String str2) {
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = this.j.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (a(str, str2, dVar)) {
                return dVar;
            }
        }
        return null;
    }

    private void c(String str, String str2) {
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(this.j.get(i), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar != null && ((!TextUtils.isEmpty(str2) && TextUtils.equals(dVar.d(), str2)) || !(TextUtils.isEmpty(str) || dVar.a() == null || !TextUtils.equals(dVar.a().getId(), str)))) {
                this.j.remove(i);
                a(dVar);
                return;
            }
        }
    }

    public void a(String str) {
        this.m.remove(str);
    }

    public int d() {
        return this.k.size();
    }

    public List<com.bytedance.android.live.liveinteract.plantform.model.d> e() {
        return this.k;
    }

    public int f() {
        int i = 0;
        if (Lists.isEmpty(this.j)) {
            return 0;
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = this.j.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar != null && dVar.h() != 1) {
                i++;
            }
        }
        return i;
    }

    public String b(String str) {
        com.bytedance.android.live.liveinteract.plantform.model.d a = a("", str);
        return (a == null || a.a() == null) ? "" : a.a().getId();
    }

    public String c(String str) {
        com.bytedance.android.live.liveinteract.plantform.model.d a = a(str, "");
        return (a == null || a.a() == null) ? "" : a.d();
    }

    public User d(String str) {
        com.bytedance.android.live.liveinteract.plantform.model.d a = a("", str);
        if (a != null) {
            return a.a();
        }
        return null;
    }

    public void g() {
        f fVar = new f();
        fVar.i = 100101;
        fVar.e = String.valueOf(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        fVar.f = String.valueOf(com.bytedance.android.live.linkpk.d.h().e);
        fVar.g = com.bytedance.android.live.linkpk.d.h().d;
        fVar.b = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        fVar.c = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        fVar.d = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).sendSignalV1(this.e.getId(), GsonHelper.get().toJson(fVar), null).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$ynhiI67PGTEzSML0EDhoufFQjSU
            public final void accept(Object obj) {
                u.b((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$D-15Xby7Ivo2mNwyXrClQvlukLQ
            public final void accept(Object obj) {
                u.c((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Throwable th) throws Exception {
        com.bytedance.android.live.core.b_.a.a(6, "LinkUserInfoCenter", th.getStackTrace());
    }

    public void h() {
        f fVar = new f();
        fVar.i = 100102;
        fVar.e = String.valueOf(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        fVar.f = String.valueOf(com.bytedance.android.live.linkpk.d.h().e);
        fVar.g = com.bytedance.android.live.linkpk.d.h().d;
        fVar.b = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        fVar.c = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        fVar.d = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).sendSignalV1(this.e.getId(), GsonHelper.get().toJson(fVar), null).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$RJtkUpg1vfZNwL4BT6wkpxTyCo8
            public final void accept(Object obj) {
                u.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.plantform.d.-$$Lambda$u$Qry3U-ahglPWPvrPN1zBBhnfi5M
            public final void accept(Object obj) {
                u.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
        com.bytedance.android.live.core.b_.a.a(6, "LinkUserInfoCenter", th.getStackTrace());
    }

    private void a(com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        if (this.l.size() >= 5) {
            this.l.remove(0);
        }
        this.l.add(dVar);
    }

    private boolean a(String str, String str2, com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        if ((TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || dVar == null || dVar.a() == null) {
            return false;
        }
        return TextUtils.equals(dVar.a().getId(), str) || (!TextUtils.isEmpty(str2) && TextUtils.equals(dVar.d(), str2));
    }

    private boolean a(com.bytedance.android.live.liveinteract.plantform.model.d dVar, com.bytedance.android.live.liveinteract.plantform.model.d dVar2) {
        if (dVar == null || dVar.a() == null || dVar2 == null || dVar2.a() == null) {
            return false;
        }
        return (!TextUtils.isEmpty(dVar.d()) && TextUtils.equals(dVar.d(), dVar2.d())) || (!TextUtils.isEmpty(dVar.a().getId()) && TextUtils.equals(dVar.a().getId(), dVar2.a().getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, "LinkUserInfoCenter", th.getStackTrace());
    }
}
