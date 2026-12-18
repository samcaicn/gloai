package com.bytedance.android.livesdk.chatroom.detail;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

/* compiled from: BaseRoomFetcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a {
    private Disposable a;
    private final InterfaceC0059a b;
    private boolean c;
    private Room d;

    /* compiled from: BaseRoomFetcher.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.detail.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0059a {
        void a(int i, String str);

        void a(Room room);
    }

    abstract Observable<com.bytedance.android.live.network.response.d<Room>> c();

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(InterfaceC0059a interfaceC0059a) {
        InterfaceC0059a interfaceC0059a2 = (InterfaceC0059a) ZeusTransformUtils.wrapperContextForParams(interfaceC0059a, InterfaceC0059a.class, "com.byted.broadcast.lite");
        this.a = null;
        this.c = false;
        this.d = null;
        this.b = interfaceC0059a2;
    }

    public void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a = c().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.detail.-$$Lambda$a$Xvu3V-RzBHqcIax8stNlkRq6FFo
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.detail.-$$Lambda$a$RyNc-QH0Ybm32UKARpZwkbwnxaQ
            public final void accept(Object obj) {
                a.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (this.c) {
            if (dVar == null) {
                a(0, "invalid room data _ response is null");
            } else {
                com.bytedance.android.live.core.c.h.a().a(dVar.data, dVar.logId);
                a((Room) ZeusTransformUtils.preCheckCast(dVar.data, Room.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        if (this.c) {
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
                com.bytedance.android.live.base.c_.b bVar = (com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite");
                a(bVar.b(), bVar.a());
            } else {
                a(0, th.toString());
            }
        }
    }

    public void b() {
        this.c = false;
        Disposable disposable = this.a;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.a.dispose();
    }

    void a(int i, String str) {
        this.c = false;
        this.b.a(i, str);
    }

    void a(Room room) {
        this.d = room;
        this.c = false;
        this.b.a(room);
    }
}
