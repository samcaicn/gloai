package com.bytedance.android.livesdk.message.b;

import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdk.log.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: MsgTypeALogInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class c implements com.ss.ugc.live.b.a.c_.a {
    private boolean b;
    private final List<i> a = new ArrayList();
    private final Disposable c = com.bytedance.android.livesdk.utils.c.b.a(3000, 3000, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() { // from class: com.bytedance.android.livesdk.message.b.c.1
        public /* synthetic */ void accept(Object obj) throws Exception {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public void a(Long l) {
            if (!c.this.a.isEmpty()) {
                c.a(c.this, new ArrayList(c.this.a));
                c.this.a.clear();
            }
            if (!c.this.b || c.this.c == null || c.this.c.isDisposed()) {
                return;
            }
            c.this.c.dispose();
        }
    });

    public boolean a(com.ss.ugc.live.b.a.a_.b bVar) {
        return false;
    }

    static /* synthetic */ void a(c cVar, List list) {
        cVar.a((List<i>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    private void a(List<i> list) {
        final List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.message.b.-$$Lambda$c$ycZqawNVK04V09fK4Flt1eEMjcw
            public final void subscribe(ObservableEmitter observableEmitter) {
                c.a(list2, observableEmitter);
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(List list, ObservableEmitter observableEmitter) throws Exception {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            i iVar = (i) ZeusTransformUtils.preCheckCast(it.next(), i.class, "com.byted.broadcast.lite");
            if (iVar != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("msg_id", iVar.getMessageId());
                jSONObject.put("msg_type", iVar.getMessageType() != null ? iVar.getMessageType().name() : "");
                jSONObject.put("msg_time", iVar.timestamp);
                j.b().a("ttlive_msgtype", jSONObject);
            }
        }
    }

    public void a() {
        this.b = true;
    }
}
