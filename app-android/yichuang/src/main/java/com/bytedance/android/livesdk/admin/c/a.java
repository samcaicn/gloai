package com.bytedance.android.livesdk.admin.c;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.admin.api.AdminApi2;
import com.bytedance.android.livesdk.admin.b.b;
import com.bytedance.android.livesdk.admin.b.c;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.List;

/* compiled from: AdminPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private com.bytedance.android.livesdk.admin.e.a a;
    private AdminApi2 b = (AdminApi2) ZeusTransformUtils.preCheckCast(h.k().b().a(AdminApi2.class), AdminApi2.class, "com.byted.broadcast.lite");

    public a(com.bytedance.android.livesdk.admin.e.a aVar) {
        this.a = (com.bytedance.android.livesdk.admin.e.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.admin.e.a.class, "com.byted.broadcast.lite");
    }

    public void a(final boolean z, final String str, String str2, String str3, long j) {
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        this.b.updateAdmin(z ? 3 : 2, str, str2, str3, (currentRoom == null || currentRoom.getOwner() == null) ? null : currentRoom.getOwnerUnionId(), j).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.admin.c.-$$Lambda$a$yXceZYGqxl-2i_9J8PmXoisXwJI
            public final void accept(Object obj) {
                a.this.a(str, z, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.admin.c.-$$Lambda$a$c5qdP0P-O8fCqxHuDlk-yl3Mnfs
            public final void accept(Object obj) {
                a.this.a(z, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, boolean z, d dVar) throws Exception {
        User user = new User();
        user.setId(str);
        this.a.a(z, user);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, Throwable th) throws Exception {
        com.bytedance.android.livesdk.admin.e.a aVar = this.a;
        if (aVar != null) {
            aVar.a(z, (Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
        }
    }

    public void a(String str, long j) {
        this.b.fetchAdministrators(str, TTLiveSDKContext.getHostService().g().a(str), j).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.admin.c.-$$Lambda$a$c9M_maaAHvT8CD_p8GZ6-KBXadM
            public final void accept(Object obj) {
                a.this.a((com.bytedance.android.live.network.response.a) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.admin.c.-$$Lambda$a$koVuNy8PIwXcC0EXrLUsGEsrwRg
            public final void accept(Object obj) {
                a.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.a aVar) throws Exception {
        c cVar = new c();
        cVar.a((List<b>) aVar.b);
        cVar.a((aVar.c == 0 || ((com.bytedance.android.livesdk.admin.b.a) ZeusTransformUtils.preCheckCast(aVar.c, com.bytedance.android.livesdk.admin.b.a.class, "com.byted.broadcast.lite")).a() <= 0) ? 10 : ((com.bytedance.android.livesdk.admin.b.a) ZeusTransformUtils.preCheckCast(aVar.c, com.bytedance.android.livesdk.admin.b.a.class, "com.byted.broadcast.lite")).a());
        cVar.b(aVar.b != null ? aVar.b.size() : 0);
        this.a.a(cVar, (Exception) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        this.a.a((c) null, (Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite"));
    }
}
