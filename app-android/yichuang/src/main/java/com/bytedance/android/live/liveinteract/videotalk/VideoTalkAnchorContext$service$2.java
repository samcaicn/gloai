package com.bytedance.android.live.liveinteract.videotalk;

import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.c.a.c;
import com.bytedance.c.a.p;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: VideoTalkAnchorContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/bytedance/live/datacontext/ConstantMemberConfig;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkAnchorService;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
final class VideoTalkAnchorContext$service$2 extends m implements Function1<c<IVideoTalkAnchorService>, ab> {
    public static final VideoTalkAnchorContext$service$2 INSTANCE = new VideoTalkAnchorContext$service$2();

    VideoTalkAnchorContext$service$2() {
        super(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoTalkAnchorContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/live/datacontext/IConstantMember;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkAnchorService;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.videotalk.VideoTalkAnchorContext$service$2$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class AnonymousClass1 extends m implements Function1<p<IVideoTalkAnchorService>, ab> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1);
        }

        public final void invoke(p<IVideoTalkAnchorService> pVar) {
            l.d((p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, "com.byted.broadcast.lite"), "it");
        }

        public /* synthetic */ Object invoke(Object obj) {
            invoke((p<IVideoTalkAnchorService>) ZeusTransformUtils.preCheckCast(obj, p.class, "com.byted.broadcast.lite"));
            return ab.a;
        }
    }

    public /* synthetic */ Object invoke(Object obj) {
        invoke((c<IVideoTalkAnchorService>) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite"));
        return ab.a;
    }

    public final void invoke(c<IVideoTalkAnchorService> cVar) {
        l.d(cVar, "$receiver");
        cVar.a((Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.INSTANCE, Function1.class, "com.byted.broadcast.lite"));
    }
}
