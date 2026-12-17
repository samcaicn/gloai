package com.bytedance.android.live.liveinteract.videotalk;

import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.a;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.live.datacontext.MemberDelegate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;

/* compiled from: VideoTalkAnchorContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/VideoTalkAnchorContext;", "Lcom/bytedance/live/datacontext/DataContext;", "()V", "service", "Lcom/bytedance/live/datacontext/IConstantNullable;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IVideoTalkAnchorService;", "getService", "()Lcom/bytedance/live/datacontext/IConstantNullable;", "service$delegate", "Lcom/bytedance/live/datacontext/MemberDelegate;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkAnchorContext extends g {
    static final /* synthetic */ h[] $$delegatedProperties = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(VideoTalkAnchorContext.class), "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;")), h.class, "com.byted.broadcast.lite")};
    private final z service$delegate = a.a(this, (Function1) ZeusTransformUtils.preCheckCast(VideoTalkAnchorContext$service$2.INSTANCE, Function1.class, "com.byted.broadcast.lite"));

    public final r<IVideoTalkAnchorService> getService() {
        return (r) ZeusTransformUtils.preCheckCast(this.service$delegate.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"), $$delegatedProperties[0]), r.class, "com.byted.broadcast.lite");
    }
}
