package com.bytedance.android.livesdk.chatroom.presenter;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.api.DecorationApi;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.DecorationTextAuditResult;
import com.bytedance.android.livesdk.chatroom.model.RoomDecorationList;
import com.bytedance.android.livesdk.chatroom.presenter.l;
import com.bytedance.android.livesdk.chatroom.widget.DecorationView;
import com.bytedance.android.livesdk.config.ak;
import com.bytedance.android.livesdk.message.model.dp;
import com.bytedance.android.livesdk.utils.x;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: AnchorStickerPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends l implements WeakHandler.IHandler, com.ss.ugc.live.b.a.c_.g {
    private long f;
    private String g;
    private String h;
    private String i;
    private RoomDecorationList o;
    private int k = 0;
    private boolean l = false;
    private boolean m = true;
    private CompositeDisposable p = new CompositeDisposable();
    private Disposable q = null;
    private boolean r = false;
    private boolean s = false;
    private WeakHandler e = new WeakHandler(this);
    private int j = ((Integer) ZeusTransformUtils.preCheckCast(ak.L.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
    private com.bytedance.android.livesdk.chatroom.d n = new com.bytedance.android.livesdk.chatroom.d();

    /* compiled from: AnchorStickerPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a extends l.a {
        void a();

        void a(RoomDecorationList roomDecorationList);

        void a(String str);

        void b();

        void b(String str);

        void c();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(l.a aVar) {
        a2((l.a) ZeusTransformUtils.preCheckCast((com.bytedance.android.livesdk.chatroom.viewmodule.j) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.j.class, "com.byted.broadcast.lite"), l.a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((l.a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), l.a.class, "com.byted.broadcast.lite"));
    }

    public b(long j, String str) {
        this.f = j;
        this.g = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.l
    /* renamed from: a, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a k() {
        return (a) ZeusTransformUtils.preCheckCast(super.k(), a.class, "com.byted.broadcast.lite");
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(l.a aVar) {
        super.a((b) ZeusTransformUtils.wrapperContextForParams(aVar, l.a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.REMIND.getIntType(), this);
        }
        l();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.l, com.bytedance.android.livesdk.chatroom.presenter.n
    public void detachView() {
        super.detachView();
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public boolean c() {
        return !this.m || this.k < this.j;
    }

    public boolean d() {
        RoomDecorationList roomDecorationList = this.o;
        return roomDecorationList == null || roomDecorationList.getD();
    }

    public String e() {
        RoomDecorationList roomDecorationList = this.o;
        if (roomDecorationList == null) {
            return a(ZeusTransformUtils.mapRes(R.string.ttlive_decoration_can_not_edit_text, "string", "ttlive_decoration_can_not_edit_text"));
        }
        if (TextUtils.isEmpty(roomDecorationList.getE())) {
            return a(ZeusTransformUtils.mapRes(R.string.ttlive_decoration_can_not_edit_text, "string", "ttlive_decoration_can_not_edit_text"));
        }
        return this.o.getE();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.l
    public void a(RoomDecoration roomDecoration) {
        super.a(roomDecoration);
        if (roomDecoration.isTimeDecoration()) {
            this.r = true;
            this.h = "";
            if (this.b != null && !TextUtils.isEmpty(this.b.g())) {
                this.h = this.b.g();
            }
            if (!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bc.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                com.bytedance.android.livesdk.ao.b.bc.setValue(true);
            }
            if (this.b == null || this.b.a()) {
                return;
            }
            q a2 = q.a(this.b);
            a2.a(true);
            this.p.add(((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).updateForenoticeInfo(a2).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$b$YGU0OD0mK9--b0Eb2rZX0rb4iN8
                public final void accept(Object obj) {
                    b.this.c((String) obj);
                }
            }, com.bytedance.android.live.core.rxutils.j.b()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str) throws Exception {
        this.b.a(true);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.l
    public void f() {
        if (this.r) {
            com.bytedance.android.livesdk.ao.b.bc.setValue(false);
            this.h = "";
        }
        this.r = false;
    }

    public boolean g() {
        return this.l;
    }

    public void a(String str) {
        if (!c() || TextUtils.isEmpty(str) || this.l) {
            return;
        }
        this.i = str;
        this.l = true;
        this.s = this.r;
        getViewInterface().b(str);
        com.bytedance.android.livesdk.chatroom.bl.e.a().a((Handler) this.e, this.f, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(), str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.l
    public void h() {
        com.bytedance.android.livesdk.ao.b.aX.setValue("");
        com.bytedance.android.livesdk.ao.b.aY.setValue(31);
    }

    public void b(String str) {
        com.bytedance.android.live.core.b_.a.e(a, "setDecoration to server decorations : " + str + ", mIsAnchor: true");
        com.bytedance.android.live.core.monitor.f.a("ttlive_anchor_decoration_send_all", 0, new JSONObject());
        HashMap<String, String> a2 = new x().a("deco_list", String.valueOf(str)).a();
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
        this.q = ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).setDecoration(this.f, a2).compose(com.bytedance.android.live.core.rxutils.j.a()).delay(300L, TimeUnit.MILLISECONDS).subscribe(com.bytedance.android.live.core.rxutils.j.c(), new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$b$hrV85pkznkPhvarIZfBi3QoSrRY
            public final void accept(Object obj) {
                b.this.c((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Throwable th) throws Exception {
        if (ZeusTransformUtils.instanceOf(th, Exception.class)) {
            String c = ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) ? ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c() : null;
            if (TextUtils.isEmpty(c)) {
                c = a(ZeusTransformUtils.mapRes(R.string.ttlive_decoration_update_failed, "string", "ttlive_decoration_update_failed"));
            }
            if (getViewInterface() != null) {
                getViewInterface().a(c);
            }
        }
    }

    public void handleMsg(Message message) {
        if (message == null || getViewInterface() == null) {
            return;
        }
        if (26 == message.what) {
            this.l = false;
        }
        if (26 == message.what) {
            if (ZeusTransformUtils.instanceOf(message.obj, DecorationTextAuditResult.class)) {
                a((DecorationTextAuditResult) ZeusTransformUtils.preCheckCast(message.obj, DecorationTextAuditResult.class, "com.byted.broadcast.lite"));
            } else if (ZeusTransformUtils.instanceOf(message.obj, com.bytedance.android.live.base.c_.b.class)) {
                getViewInterface().a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(message.obj, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
            } else {
                getViewInterface().a(a(ZeusTransformUtils.mapRes(R.string.ttlive_decoration_update_text_failed, "string", "ttlive_decoration_update_text_failed")));
            }
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (((com.bytedance.android.livesdk.message.model.i) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.message.model.i.class, "com.byted.broadcast.lite")).getMessageType() == MessageType.REMIND && ((dp) ZeusTransformUtils.preCheckCast(bVar2, dp.class, "com.byted.broadcast.lite")).a() == 1 && getViewInterface() != null) {
            this.h = "";
            com.bytedance.android.livesdk.ao.b.aY.setValue(31);
            com.bytedance.android.livesdk.ao.b.aX.setValue("");
            getViewInterface().b();
        }
    }

    private void a(DecorationTextAuditResult decorationTextAuditResult) {
        if (getViewInterface() == null || decorationTextAuditResult == null) {
            return;
        }
        if (31 == decorationTextAuditResult.getAuditStatus()) {
            this.h = "";
            com.bytedance.android.livesdk.ao.b.aY.setValue(31);
            com.bytedance.android.livesdk.ao.b.aX.setValue("");
            getViewInterface().b();
            getViewInterface().c();
            String auditNotPassWarnText = decorationTextAuditResult.getAuditNotPassWarnText();
            if (TextUtils.isEmpty(auditNotPassWarnText)) {
                auditNotPassWarnText = a(ZeusTransformUtils.mapRes(R.string.ttlive_decoration_update_failed_illegal, "string", "ttlive_decoration_update_failed_illegal"));
            }
            getViewInterface().a(auditNotPassWarnText);
        } else {
            if (this.m) {
                if (!this.s) {
                    this.k++;
                }
                this.h = this.i;
                getViewInterface().b(this.h);
                getViewInterface().a();
            }
            if (!this.s) {
                com.bytedance.android.livesdk.ao.b.aY.setValue(Integer.valueOf(decorationTextAuditResult.getAuditStatus()));
                com.bytedance.android.livesdk.ao.b.aX.setValue(this.h);
            }
        }
        this.m = true;
        this.i = "";
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.bytedance.android.livesdk.chatroom.presenter.b$1] */
    public List<RoomDecoration> i() {
        String str = (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aZ.getValue(), String.class, "com.byted.broadcast.lite");
        if (!TextUtils.equals(str, this.g) || TextUtils.isEmpty(str)) {
            com.bytedance.android.livesdk.ao.b.aZ.setValue("");
            com.bytedance.android.livesdk.ao.b.ba.setValue("");
            com.bytedance.android.livesdk.ao.b.aX.setValue("");
            com.bytedance.android.livesdk.ao.b.aY.setValue(31);
            return null;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ba.getValue(), String.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            List<RoomDecoration> list = (List) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().a().fromJson(str2, new TypeToken<List<RoomDecoration>>() { // from class: com.bytedance.android.livesdk.chatroom.presenter.b.1
            }.getType()), List.class, "com.byted.broadcast.lite");
            if (!Lists.isEmpty(list)) {
                int[] d = getViewInterface().d();
                Iterator<RoomDecoration> it = list.iterator();
                while (it.hasNext()) {
                    RoomDecoration roomDecoration = (RoomDecoration) ZeusTransformUtils.preCheckCast(it.next(), RoomDecoration.class, "com.byted.broadcast.lite");
                    if (roomDecoration.getScreenWidth() != d[0] || roomDecoration.getScreenHeight() != d[1]) {
                        it.remove();
                    }
                }
            }
            return list;
        } catch (Exception e) {
            Logger.e(a, e.toString());
            com.bytedance.android.livesdk.ao.b.ba.setValue("");
            return null;
        }
    }

    private void l() {
        this.n.a();
        ((DecorationApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(DecorationApi.class), DecorationApi.class, "com.byted.broadcast.lite")).getRoomDecorationList(this.f).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$b$maMAqlZYFPx-IUEGUQGrfWE9-mo
            public final void accept(Object obj) {
                b.this.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$b$dXTA01oD0aVa1QYMLxfOwTvvAoY
            public final void accept(Object obj) {
                b.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.n.c();
        a((RoomDecorationList) ZeusTransformUtils.preCheckCast(dVar.data, RoomDecorationList.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        Logger.d(a, "exception " + th.toString());
        this.n.a(1, th.getMessage());
        a((RoomDecorationList) null);
    }

    private void a(RoomDecorationList roomDecorationList) {
        if (getViewInterface() == null) {
            return;
        }
        this.o = roomDecorationList;
        getViewInterface().a(roomDecorationList);
        b(roomDecorationList);
    }

    private void b(RoomDecorationList roomDecorationList) {
        this.h = (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aX.getValue(), String.class, "com.byted.broadcast.lite");
        c(roomDecorationList);
        if (m()) {
            this.m = false;
            a(this.h);
        }
    }

    private boolean m() {
        return !TextUtils.isEmpty(this.h) && (this.r || ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.aY.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() != 33);
    }

    private void c(RoomDecorationList roomDecorationList) {
        List<RoomDecoration> d = d(roomDecorationList);
        if (roomDecorationList != null) {
            RoomDecoration b = b(roomDecorationList.a());
            RoomDecoration b2 = b(roomDecorationList.b());
            if (b != null || b2 != null) {
                if (d == null) {
                    d = new ArrayList<>();
                }
                if (b != null && !a(d, b)) {
                    d.add(b);
                }
                if (b2 != null && !a(d, b2)) {
                    d.add(b2);
                }
            }
            RoomDecoration c = c(roomDecorationList.b());
            if (c != null && n()) {
                if (d == null) {
                    d = new ArrayList<>();
                }
                if (!(c(d) != null)) {
                    d.add(c);
                }
                if (this.b != null) {
                    this.h = this.b.g();
                }
                this.r = true;
            }
        }
        if (d == null || d.size() < 1) {
            return;
        }
        getViewInterface().b(d);
    }

    private List<RoomDecoration> d(RoomDecorationList roomDecorationList) {
        List<RoomDecoration> i = i();
        if (i != null && i.size() > 0 && roomDecorationList != null) {
            ArrayList arrayList = new ArrayList();
            List<RoomDecoration> b = roomDecorationList.b();
            if (b != null && roomDecorationList.c() != null) {
                b.addAll(roomDecorationList.c());
            }
            List<RoomDecoration> a2 = roomDecorationList.a();
            Iterator<RoomDecoration> it = i.iterator();
            while (it.hasNext()) {
                RoomDecoration roomDecoration = (RoomDecoration) ZeusTransformUtils.preCheckCast(it.next(), RoomDecoration.class, "com.byted.broadcast.lite");
                if (!a(roomDecoration.getType() == 1 ? b : a2, roomDecoration)) {
                    arrayList.add(roomDecoration);
                } else if (roomDecoration.isTimeDecoration() && !n()) {
                    arrayList.add(roomDecoration);
                }
            }
            if (arrayList.size() > 0) {
                i.removeAll(arrayList);
            }
        }
        return i;
    }

    private boolean n() {
        return this.b != null && this.b.a() && !TextUtils.isEmpty(this.b.g()) && ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bc.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    private boolean a(List<RoomDecoration> list, RoomDecoration roomDecoration) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (roomDecoration == null || list2 == null || list2.size() <= 0) {
            return false;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (roomDecoration.getId() == ((RoomDecoration) ZeusTransformUtils.preCheckCast(it.next(), RoomDecoration.class, "com.byted.broadcast.lite")).getId()) {
                return true;
            }
        }
        return false;
    }

    private RoomDecoration b(List<RoomDecoration> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || list2.size() <= 0) {
            return null;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            RoomDecoration roomDecoration = (RoomDecoration) ZeusTransformUtils.preCheckCast(it.next(), RoomDecoration.class, "com.byted.broadcast.lite");
            if (roomDecoration.getKind() == 1) {
                return roomDecoration;
            }
        }
        return null;
    }

    private RoomDecoration c(List<RoomDecoration> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || list2.size() <= 0) {
            return null;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            RoomDecoration roomDecoration = (RoomDecoration) ZeusTransformUtils.preCheckCast(it.next(), RoomDecoration.class, "com.byted.broadcast.lite");
            if (roomDecoration.isTimeDecoration()) {
                return roomDecoration;
            }
        }
        return null;
    }

    public boolean a(boolean z) {
        this.m = z;
        return z;
    }

    public RoomDecoration a(List<DecorationView> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return null;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            DecorationView decorationView = (DecorationView) ZeusTransformUtils.preCheckCast(it.next(), DecorationView.class, "com.byted.broadcast.lite");
            if (decorationView.getRoomDecoration().isTextSticker()) {
                return decorationView.getRoomDecoration();
            }
        }
        return null;
    }

    public String b(RoomDecoration roomDecoration) {
        RoomDecoration.TextComposeOption textComposeOption;
        if (roomDecoration != null && (textComposeOption = roomDecoration.selectedComposeOption) != null) {
            if (!textComposeOption.isCustomEdit() && !textComposeOption.isTimeText() && !TextUtils.isEmpty(roomDecoration.getContent())) {
                return roomDecoration.getContent();
            }
            if ((textComposeOption.isCustomEdit() || textComposeOption.isTimeText()) && !TextUtils.isEmpty(this.i)) {
                return this.i;
            }
        }
        if (TextUtils.isEmpty(this.h)) {
            return roomDecoration != null ? roomDecoration.getContent() : "";
        }
        return this.h;
    }

    public void j() {
        this.h = "";
    }

    public static int c(RoomDecoration roomDecoration) {
        if (roomDecoration == null || roomDecoration.getMaxLength() <= 0) {
            return 8;
        }
        return roomDecoration.getMaxLength();
    }
}
