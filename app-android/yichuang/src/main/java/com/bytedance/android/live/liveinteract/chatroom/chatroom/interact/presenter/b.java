package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.u;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

/* compiled from: AudioGuestManagerPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends com.bytedance.ies.a.b<a> {

    /* renamed from: b, reason: collision with root package name */
    private boolean f5043b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5044c;
    private boolean d;
    private Room e;
    private boolean f;
    private u g;

    /* renamed from: a, reason: collision with root package name */
    private final CompositeDisposable f5042a = new CompositeDisposable();
    private String h = "";

    /* compiled from: AudioGuestManagerPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends com.bytedance.ies.a.a {
        void a(String str);

        void a(String str, Throwable th);

        void b(String str);

        void b(String str, Throwable th);
    }

    public b(Room room, boolean z, u uVar) {
        this.e = room;
        this.f = z;
        this.g = uVar;
    }

    public void detachView() {
        this.f5042a.clear();
        super.detachView();
    }

    public boolean a(boolean z) {
        d b2 = this.g.b(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b(), com.bytedance.android.live.linkpk.d.h().d);
        if (!this.f && z) {
            return (b2 == null || b2.d == 2) ? false : true;
        }
        return true;
    }

    public boolean a() {
        return this.f && this.g.f() != 0;
    }

    public int b() {
        d b2 = this.g.b(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b(), com.bytedance.android.live.linkpk.d.h().d);
        if (b2 != null) {
            return b2.d;
        }
        return -1;
    }

    public void a(final String str) {
        if (this.f5044c) {
            return;
        }
        this.f5044c = true;
        this.f5042a.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).silence(this.e.getId(), str, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$b$_SOUhfk5AitQvhev9LwOozvLwhA
            public final void accept(Object obj) {
                b.this.b(str, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$b$fdeSr4wRVHQ2MeZpgKJciWijwZQ
            public final void accept(Object obj) {
                b.this.b(str, (Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str, com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.f5044c = false;
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str, Throwable th) throws Exception {
        a(th);
        this.f5044c = false;
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(str, th);
        }
    }

    public void b(final String str) {
        if (this.d) {
            return;
        }
        this.d = true;
        this.f5042a.add(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).unSilence(this.e.getId(), str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$b$h62yih6LRnCihE2lBSUmloWG-9w
            public final void accept(Object obj) {
                b.this.a(str, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$b$JHBO3pneK14HRlacfJU4sPnaL1Y
            public final void accept(Object obj) {
                b.this.a(str, (Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.d = false;
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Throwable th) throws Exception {
        a(th);
        this.d = false;
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).b(str, th);
        }
    }

    public void a(String str, String str2) {
        if (this.f5043b) {
            return;
        }
        this.f5043b = true;
        j.a(str, this.f ? "anchor" : "administrator", false, (List) null);
    }

    private void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, "AudioGuestManagerPresenter", th.getStackTrace());
    }

    public String c() {
        return this.h;
    }

    public void c(String str) {
        this.h = str;
    }
}
