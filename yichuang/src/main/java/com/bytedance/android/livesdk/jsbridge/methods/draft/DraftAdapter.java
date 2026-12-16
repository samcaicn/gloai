package com.bytedance.android.livesdk.jsbridge.methods.draft;

import android.graphics.RectF;
import com.bytedance.android.live.base.model.g.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: DraftAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/draft/DraftAdapter;", "", "draft", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/Draft;", "(Lcom/bytedance/android/livesdk/jsbridge/methods/draft/Draft;)V", "adapt", "Lcom/bytedance/android/live/base/model/video/LivePublishModel;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DraftAdapter {
    public static final a a = new a(null);
    private final Draft b;

    private DraftAdapter(Draft draft) {
        this.b = (Draft) ZeusTransformUtils.wrapperContextForParams(draft, Draft.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ DraftAdapter(Draft draft, g gVar) {
        this((Draft) ZeusTransformUtils.wrapperContextForParams(draft, Draft.class, "com.byted.broadcast.lite"));
    }

    public final c a() {
        c cVar = new c();
        String a2 = this.b.getA();
        if (a2 == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Required value was null.".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        cVar.a(a2);
        cVar.a(this.b.getP());
        cVar.a(2);
        cVar.a(new RectF());
        cVar.a(this.b.getO());
        cVar.a(true);
        cVar.a(this.b.getG());
        cVar.b(this.b.getH());
        cVar.c(4);
        cVar.b(360000);
        String a3 = m.a(this.b.getQ());
        if (a3 == null && (a3 = m.a(new Object())) == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Required value was null.".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        cVar.b(a3);
        cVar.c(this.b.getC());
        cVar.a(ak.a(new n[]{t.a("anchor_id", this.b.getR().getAnchorId()), t.a("draft_item_id", this.b.getB()), t.a("draft_from_source", "live_replay"), t.a("is_ecom", this.b.getR().getIsEcom()), t.a(DefaultLivePlayerActivity.ROOM_ID, this.b.getE()), t.a("enter_from", this.b.getR().getSourcePage()), t.a("shoot_way", "live_replay"), t.a("content_type", "live_replay"), t.a("content_source", "live_replay_draft")}));
        return cVar;
    }

    /* compiled from: DraftAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/draft/DraftAdapter$Companion;", "", "()V", "create", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/DraftAdapter;", "draft", "Lcom/bytedance/android/livesdk/jsbridge/methods/draft/Draft;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.methods.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final DraftAdapter a(Draft draft) {
            Draft draft2 = (Draft) ZeusTransformUtils.wrapperContextForParams(draft, Draft.class, "com.byted.broadcast.lite");
            l.d(draft2, "draft");
            return new DraftAdapter(draft2, null);
        }
    }
}
