package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.event.a;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.br;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.JsonObject;
import com.ss.ugc.live.b.a.a_.b;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: LinkPkTaskPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class u extends n<a> implements g {

    /* renamed from: a, reason: collision with root package name */
    private Set<MessageType> f5112a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    private c f5113b = c.h();

    /* compiled from: LinkPkTaskPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends j {
        void a();

        void a(int i);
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
            this.d.a(MessageType.LINK_MIC_BATTLE.getIntType(), this);
            this.d.a(MessageType.LINK_MIC_BATTLE_TASK.getIntType(), this);
        }
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.browser.jsbridge.event.a.class).as(q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$enqorSZX4Pl1kh3G3H2qOGszLgs
            public final void accept(Object obj) {
                u.this.a((a) obj);
            }
        });
    }

    public void onMessage(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, br.class)) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a();
            this.f5112a.clear();
        } else {
            a(bVar2);
        }
    }

    public void a(com.bytedance.android.live.browser.jsbridge.event.a aVar) {
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a(aVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        List list = (List) ZeusTransformUtils.preCheckCast(this.f5113b.e("data_banner_pending_data"), List.class, "com.byted.broadcast.lite");
        if (list == null) {
            list = new ArrayList();
        }
        list.add(str);
        this.f5113b.a("data_banner_pending_data", list);
    }

    private void a(b bVar) {
        ((y) ZeusTransformUtils.preCheckCast(Observable.just((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.computation()).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$u$kHwvWJ8qBhrf_7ooeRapyvMBTvs
            public final Object apply(Object obj) {
                String b2;
                b2 = u.b((b) obj);
                return b2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).as(q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$u$ubluCmGFktDl66r3jLEyykmK0No
            public final void accept(Object obj) {
                u.this.a((String) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.-$$Lambda$378B8guEsgmQyzBPF8Rx5OBKGIE
            public final void accept(Object obj) {
                u.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String b(b bVar) throws Exception {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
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
}
