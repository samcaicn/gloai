package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.f;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.i;
import com.bytedance.android.live.liveinteract.plantform.a.j;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.d.e;
import com.bytedance.android.live.liveinteract.plantform.d.t;
import com.bytedance.android.live.network.b;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.g.a.o;
import com.bytedance.android.livesdk.chatroom.g.a.w;
import com.bytedance.android.livesdk.chatroom.model.interact.i;
import com.bytedance.android.livesdk.chatroom.model.interact.n;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: InteractDialogPKSearchPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g extends f.c {

    /* renamed from: a, reason: collision with root package name */
    public MutableLiveData<List<String>> f5059a;

    /* renamed from: b, reason: collision with root package name */
    public MutableLiveData<List<n>> f5060b;

    /* renamed from: c, reason: collision with root package name */
    public MutableLiveData<i> f5061c;
    public MutableLiveData<w> d;
    public MutableLiveData<Boolean> e;
    public MutableLiveData<Boolean> f;
    private List<MutableLiveData> g;
    private List<String> h;
    private List<n> i;
    private String j;
    private int k;
    private Boolean l;
    private Boolean m;
    private String n;
    private int o;
    private int p;
    private boolean q;
    private t r;
    private e s;

    public g(f.e eVar) {
        super(eVar);
        this.f5059a = new MutableLiveData<>();
        this.f5060b = new MutableLiveData<>();
        this.f5061c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = "";
        this.k = 1;
        this.l = true;
        this.m = false;
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.n = "";
        this.q = false;
        this.s = new e() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.g.1
            public void a(Room room, o oVar, int i, long j) {
                ((f.e) ZeusTransformUtils.preCheckCast(g.this.mView, f.e.class, "com.byted.broadcast.lite")).a();
                g.this.q = false;
            }

            public void b(Throwable th, long j) {
                g.this.logThrowable(th);
                ((f.e) ZeusTransformUtils.preCheckCast(g.this.mView, f.e.class, "com.byted.broadcast.lite")).b(th);
                g.this.q = false;
            }
        };
        this.g.add(this.f5060b);
        this.g.add(this.f5059a);
        this.g.add(this.e);
        this.g.add(this.f5061c);
        this.g.add(this.f);
        this.g.add(this.d);
        if (j.e.a() != null) {
            this.r = j.e.a().h();
        }
        t tVar = this.r;
        if (tVar != null) {
            tVar.a(this.s);
        }
    }

    public void a(String str, int i, final int i2, String str2, boolean z) {
        if (z) {
            b(str);
            this.j = str;
            this.k = 1;
            this.o = 0;
            this.p = i2;
            this.l = true;
            this.n = "";
            this.i.clear();
        } else {
            this.f.postValue(this.l);
        }
        if (!this.l.booleanValue() || this.m.booleanValue()) {
            return;
        }
        this.m = true;
        this.e.postValue(Boolean.valueOf(z));
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).searchRivals(str, i, i2, str2).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$g$aeYFNxinm0rrrzLghD5-wX5f1Rs
            public final void accept(Object obj) {
                g.this.a(i2, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$g$7MHf6wmrQZSGrWZ4jyVCRU-hoQg
            public final void accept(Object obj) {
                g.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, d dVar) throws Exception {
        this.m = false;
        this.l = Boolean.valueOf(((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite")).b());
        this.n = ((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite")).c();
        this.k++;
        this.o += i;
        this.i.addAll(((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite")).a());
        ((f.e) ZeusTransformUtils.preCheckCast(this.mView, f.e.class, "com.byted.broadcast.lite")).a((i) ZeusTransformUtils.preCheckCast(dVar.data, i.class, "com.byted.broadcast.lite"));
        this.f5060b.postValue(this.i);
        this.f5061c.postValue(dVar.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        this.m = false;
        this.e.postValue(false);
        this.f.postValue(false);
        logThrowable(th);
        ((f.e) ZeusTransformUtils.preCheckCast(this.mView, f.e.class, "com.byted.broadcast.lite")).a(th);
        this.f5060b.postValue(null);
        this.f5061c.postValue(null);
    }

    public void a(long j, int i, n nVar) {
        if (this.q) {
            return;
        }
        this.q = true;
        this.mDataHolder.am = nVar.i();
        if (j.e.a() == null || j.e.a().h() == null || nVar.i() == null || nVar.a() == null) {
            return;
        }
        j.e.a().h().a(j, nVar.b(), i, 0, nVar.a(), nVar.i(), (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bp.getValue(), String.class, "com.byted.broadcast.lite"), ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bj.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue(), 0);
    }

    public void a(n nVar) {
        long j = c.h().f4368c;
        if (j.e.a() == null || j.e.a().h() == null || nVar.a() == null) {
            return;
        }
        j.e.a().h().a(j, nVar.b(), nVar.a(), nVar.a(), 0, "click_item_cancel");
    }

    public void a(long j, int i, com.bytedance.android.livesdk.chatroom.g.a.j jVar) {
        if (this.q) {
            return;
        }
        this.q = true;
        this.mDataHolder.am = jVar.a;
        if (j.e.a() == null || j.e.a().h() == null) {
            return;
        }
        j.e.a().h().a(j, jVar.a().getId(), i, 0, jVar.a().getOwner().getSecUid(), jVar.a, (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bp.getValue(), String.class, "com.byted.broadcast.lite"), ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bj.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue(), 0);
    }

    public void a(com.bytedance.android.livesdk.chatroom.g.a.j jVar) {
        long j = c.h().f4368c;
        if (j.e.a() == null || j.e.a().h() == null) {
            return;
        }
        j.e.a().h().a(j, jVar.a().getId(), jVar.a().getOwner().getId(), jVar.a().getOwner().getSecUid(), 0, "click_item_cancel");
    }

    public void a(int i, String str) {
        ((y) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).searchRankRecommendRivals(i, str, false, i.a.Default.ordinal()).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$g$7BVLO6yUrFOlsN3QuzPp427cBUo
            public final void accept(Object obj) {
                g.this.a((d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$g$uW2V-SxqrPxo7r8fMItIIzs1pHw
            public final void accept(Object obj) {
                g.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar) throws Exception {
        if (this.mView == 0) {
            return;
        }
        ((f.e) ZeusTransformUtils.preCheckCast(this.mView, f.e.class, "com.byted.broadcast.lite")).a((w) ZeusTransformUtils.preCheckCast(dVar.data, w.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        logThrowable(th);
        if (this.mView == 0) {
            return;
        }
        ((f.e) ZeusTransformUtils.preCheckCast(this.mView, f.e.class, "com.byted.broadcast.lite")).b();
    }

    public void a() {
        a(this.j, this.o, this.p, this.n, false);
    }

    public void b() {
        List<String> list = (List) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ej.getValue(), List.class, "com.byted.broadcast.lite");
        this.h = list;
        this.f5059a.postValue(list);
    }

    private void b(String str) {
        this.f5059a.setValue(null);
        Iterator<String> it = this.h.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (str2 != null && str2.equals(str)) {
                this.h.remove(str);
                break;
            }
        }
        this.h.add(0, str);
        if (this.h.size() > 10) {
            this.h.remove(r5.size() - 1);
        }
        com.bytedance.android.livesdk.ao.b.ej.setValue(this.h);
    }

    public void a(String str) {
        this.h.remove(str);
        com.bytedance.android.livesdk.ao.b.ej.setValue(this.h);
        this.f5059a.postValue(this.h);
    }

    public void c() {
        this.h.clear();
        com.bytedance.android.livesdk.ao.b.ej.setValue(this.h);
        this.f5059a.postValue(this.h);
    }

    public void d() {
        this.i.clear();
        this.k = 1;
        this.l = true;
        this.o = 0;
        this.n = "";
    }

    public void a(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        Iterator<MutableLiveData> it = this.g.iterator();
        while (it.hasNext()) {
            ((MutableLiveData) ZeusTransformUtils.preCheckCast(it.next(), MutableLiveData.class, "com.byted.broadcast.lite")).removeObservers(lifecycleOwner2);
        }
    }

    public void detach() {
        super.detach();
        t tVar = this.r;
        if (tVar != null) {
            tVar.b(this.s);
        }
    }
}
