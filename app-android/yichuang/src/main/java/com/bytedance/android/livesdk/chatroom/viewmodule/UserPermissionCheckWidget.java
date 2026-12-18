package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class UserPermissionCheckWidget extends LiveRecyclableWidget {
    private Room a;
    private String b = null;
    private String c = null;
    private String d = null;
    private com.bytedance.android.livesdk.chatroom.detail.d e;
    private Disposable f;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.bytedance.android.live.network.response.b bVar) throws Exception {
    }

    public void a(Object[] objArr) {
    }

    public void b(Object[] objArr) {
        this.a = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.chatroom.detail.d dVar = (com.bytedance.android.livesdk.chatroom.detail.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room_logger"), com.bytedance.android.livesdk.chatroom.detail.d.class, "com.byted.broadcast.lite");
        this.e = dVar;
        if (dVar != null) {
            this.b = dVar.e();
            this.c = this.e.g();
            this.d = this.e.h();
        }
        this.f = TTLiveSDKContext.getHostService().g().i().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$UserPermissionCheckWidget$JoShmoDLgWtUcQvYPVzkT0EP-C8
            public final void accept(Object obj) {
                UserPermissionCheckWidget.this.a((com.bytedance.android.live.base.model.user.l) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.base.model.user.l lVar) throws Exception {
        if (lVar == null || lVar.c() != h.a.a) {
            return;
        }
        b();
    }

    private void b() {
        Room room = this.a;
        if (room == null || room.getId() <= 0) {
            return;
        }
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.chatroom.bl.e.a().a(this.a.getId(), this.a.getRequestId(), this.b, this.c, this.d).compose(com.bytedance.android.live.core.rxutils.j.a()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$UserPermissionCheckWidget$E1aigz2IP0mEHZudc_L-eV7IZao
            public final void accept(Object obj) {
                UserPermissionCheckWidget.a((com.bytedance.android.live.network.response.b) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$UserPermissionCheckWidget$fldYtRvyjD4yT7sJzrbvYzChryE
            public final void accept(Object obj) {
                UserPermissionCheckWidget.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(Throwable th) {
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            int b = ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b();
            String c = ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c();
            if (b >= 30001 && b <= 30006) {
                if (!TextUtils.isEmpty(c)) {
                    au.a(c, 1);
                }
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.y(35));
                return;
            }
        }
        com.bytedance.android.livesdk.log.j.b().a(6, th.getStackTrace());
    }

    public void a_() {
        Disposable disposable = this.f;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.f.dispose();
    }
}
