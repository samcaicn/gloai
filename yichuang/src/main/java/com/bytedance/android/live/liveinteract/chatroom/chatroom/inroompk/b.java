package com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.JsonObject;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: LinkInRoomPkPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends n<a> implements g {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.android.live.linkpk.c f4818a = com.bytedance.android.live.linkpk.c.h();

    /* compiled from: LinkInRoomPkPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends j {
    }

    public /* synthetic */ void a(j jVar) {
        a((a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), a.class, "com.byted.broadcast.lite"));
    }

    public void a(a aVar) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.LINK_MIC.getIntType(), this);
        }
    }

    public void detachView() {
        super.detachView();
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() != null && ZeusTransformUtils.instanceOf(bVar2, ca.class)) {
            a(bVar2);
        }
    }

    private void a(com.ss.ugc.live.b.a.a_.b bVar) {
        ((y) ZeusTransformUtils.preCheckCast(Observable.just((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.computation()).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.-$$Lambda$b$7KEKFpaEpo4J6dI_HfFTdlSgrEQ
            public final Object apply(Object obj) {
                String b2;
                b2 = b.b((com.ss.ugc.live.b.a.a_.b) obj);
                return b2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).as(q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.-$$Lambda$b$ZoAFDibFS55KO3EFktrdGoKkLfQ
            public final void accept(Object obj) {
                b.this.a((String) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.-$$Lambda$UakxGvvoFCUtILmFLtMt5eyU_Fo
            public final void accept(Object obj) {
                b.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String b(com.ss.ugc.live.b.a.a_.b bVar) throws Exception {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, ca.class)) {
            ca caVar = (ca) ZeusTransformUtils.preCheckCast(bVar2, ca.class, "com.byted.broadcast.lite");
            JsonObject jsonObject = new JsonObject();
            jsonObject.add("extra", GsonHelper.get().toJsonTree(caVar));
            if (caVar.getBaseMessage() != null) {
                jsonObject.add("common", GsonHelper.get().toJsonTree(caVar.getBaseMessage()));
            }
            return jsonObject.toString();
        }
        return GsonHelper.get().toJson(bVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("message", str);
        com.bytedance.android.livesdk.log.j.b().a("ttlive_pk", hashMap);
        List list = (List) ZeusTransformUtils.preCheckCast(this.f4818a.e("data_inroom_banner_pending_data"), List.class, "com.byted.broadcast.lite");
        if (list == null) {
            list = new ArrayList();
        }
        list.add(str);
        this.f4818a.a("data_inroom_banner_pending_data", list);
    }
}
