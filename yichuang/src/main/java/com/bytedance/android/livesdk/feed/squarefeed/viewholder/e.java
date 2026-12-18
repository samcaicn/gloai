package com.bytedance.android.livesdk.feed.squarefeed.viewholder;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.g.a;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.k_.c;
import com.bytedance.android.livesdk.feed.openui.view.SimpleLiveView;
import com.bytedance.android.livesdk.feed.squarefeed.IFeedActionCallback;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;

/* compiled from: SimpleRankViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends a<com.bytedance.android.live.base.model.rank.a> {
    private SimpleLiveView a;
    private IFeedActionCallback b;
    private IFeedLiveParams c;
    private final PublishSubject<Boolean> d;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    public /* synthetic */ void a(Object obj, int i) {
        a((com.bytedance.android.live.base.model.rank.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.rank.a.class, "com.byted.broadcast.lite"), i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View view, c cVar, PublishSubject<Boolean> publishSubject, IFeedLiveParams iFeedLiveParams, IFeedActionCallback iFeedActionCallback) {
        super(view);
        IFeedLiveParams iFeedLiveParams2 = (IFeedLiveParams) ZeusTransformUtils.wrapperContextForParams(iFeedLiveParams, IFeedLiveParams.class, "com.byted.broadcast.lite");
        IFeedActionCallback iFeedActionCallback2 = (IFeedActionCallback) ZeusTransformUtils.wrapperContextForParams(iFeedActionCallback, IFeedActionCallback.class, "com.byted.broadcast.lite");
        this.a = (SimpleLiveView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_card, "id", "live_card")), SimpleLiveView.class, "com.byted.broadcast.lite");
        this.b = iFeedActionCallback2;
        this.d = publishSubject;
        this.c = iFeedLiveParams2;
    }

    private String f() {
        return this.c.g() == FeedType.FOLLOW_FEED ? "homepage_follow" : this.c.g() == FeedType.HOT_FEED ? "live_search_section" : "homepage_hot";
    }

    public void a(com.bytedance.android.live.base.model.rank.a aVar, int i) {
        this.a.a(aVar, this.c.l(), f(), this.c.h(), Integer.valueOf(i));
        PublishSubject<Boolean> publishSubject = this.d;
        if (publishSubject != null) {
            a(publishSubject.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$e$CDoJWDPFZEHaqTQrpfWyoVlPgVU
                public final void accept(Object obj) {
                    e.this.a((Boolean) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.c.-$$Lambda$e$62hpWLiGAxhFtryxDIgErPDqcJk
                public final void accept(Object obj) {
                    e.a((Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) throws Exception {
        if (bool.booleanValue() && e()) {
            g();
        }
    }

    public void c() {
        super.c();
        g();
    }

    private void g() {
        this.a.a();
    }
}
