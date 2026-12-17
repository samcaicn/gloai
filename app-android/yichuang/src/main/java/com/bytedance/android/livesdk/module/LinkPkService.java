package com.bytedance.android.livesdk.module;

import androidx.lifecycle.Observer;
import com.bytedance.android.live.linkpk.b;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.log.model.h;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LinkPkService implements b {
    private final PublishSubject<c.f> pkStateSubject = PublishSubject.create();
    private Observer<d> pkStateObserver = new Observer<d>() { // from class: com.bytedance.android.livesdk.module.LinkPkService.1
        public /* synthetic */ void onChanged(Object obj) {
            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
        }

        public void a(d dVar) {
            if (dVar == null || dVar.b() == null) {
                return;
            }
            LinkPkService.this.pkStateSubject.onNext(dVar.b());
        }
    };

    public LinkPkService() {
        e.a((Class<LinkPkService>) b.class, this);
    }

    public void registerObserve() {
        if (c.h() != c.a) {
            c.h().a("data_pk_state", this.pkStateObserver);
        }
    }

    public void removeObserve() {
        if (c.h() != c.a) {
            c.h().a(this.pkStateObserver);
        }
    }

    public Observable<c.f> observePkState() {
        return this.pkStateSubject.observeOn(AndroidSchedulers.mainThread());
    }

    public c.f getCurrentPkState() {
        return (c.f) ZeusTransformUtils.preCheckCast(c.h().b("data_pk_state", c.f.a), c.f.class, "com.byted.broadcast.lite");
    }

    public h getLinkCrossRoomLog() {
        return c.h().l();
    }
}
