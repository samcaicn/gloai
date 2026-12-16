package com.bytedance.android.livesdk.koi;

import com.bytedance.android.live.core.c.f;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.es;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: KoiEntrancePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends n<InterfaceC0169a> implements g {
    private InterfaceC0169a a;

    /* compiled from: KoiEntrancePresenter.java */
    /* renamed from: com.bytedance.android.livesdk.koi.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0169a extends j {
        void a(b bVar);

        void a(es esVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(InterfaceC0169a interfaceC0169a) {
        a2((InterfaceC0169a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(interfaceC0169a, j.class, "com.byted.broadcast.lite"), InterfaceC0169a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((InterfaceC0169a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), InterfaceC0169a.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(InterfaceC0169a interfaceC0169a) {
        InterfaceC0169a interfaceC0169a2 = (InterfaceC0169a) ZeusTransformUtils.wrapperContextForParams(interfaceC0169a, InterfaceC0169a.class, "com.byted.broadcast.lite");
        super.a((a) interfaceC0169a2);
        this.a = interfaceC0169a2;
        if (this.d != null) {
            this.d.a(MessageType.UPDATE_KOI_ROOM_STATUS_MESSAGE.getIntType(), this);
        }
        a();
    }

    private void a() {
        if (this.c != null) {
            ((EntranceApi) ZeusTransformUtils.preCheckCast(h.k().b().a(EntranceApi.class), EntranceApi.class, "com.byted.broadcast.lite")).getKoiEntranceStatus("https://webcast-i.amemv.com/webcast/koi/status/", String.valueOf(((Long) ZeusTransformUtils.preCheckCast(this.c.b("data_room_id", 0L), Long.class, "com.byted.broadcast.lite")).longValue())).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.koi.-$$Lambda$a$rla1WsWJ0GUhg7B7MD1pq1rbl3E
                public final void accept(Object obj) {
                    a.this.a((com.bytedance.android.live.network.response.b) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.koi.-$$Lambda$a$srRHHsMX0KNhEHf0hmY6QYXiLcQ
                public final void accept(Object obj) {
                    a.this.b((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.b bVar) throws Exception {
        InterfaceC0169a interfaceC0169a;
        if (!ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.live.network.response.b.class) || (interfaceC0169a = this.a) == null) {
            return;
        }
        interfaceC0169a.a((b) ZeusTransformUtils.preCheckCast(bVar.data, b.class, "com.byted.broadcast.lite"));
        try {
            a(bVar.data != 0 ? ((b) ZeusTransformUtils.preCheckCast(bVar.data, b.class, "com.byted.broadcast.lite")).toString() : "null", 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        th.printStackTrace();
        try {
            a(th.getMessage(), 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(String str, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("content", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        f.a("ttlive_koi_director_api", i, jSONObject);
        com.bytedance.android.live.core.b.a.e("KOI_INDICATOR_API", str);
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (this.a == null || bVar2.getIntType() != MessageType.UPDATE_KOI_ROOM_STATUS_MESSAGE.getIntType()) {
            return;
        }
        this.a.a((es) ZeusTransformUtils.preCheckCast(bVar2, es.class, "com.byted.broadcast.lite"));
    }
}
