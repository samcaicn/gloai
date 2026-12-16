package com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: AvatarMarqueeView.kt */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a implements Runnable {
    private final /* synthetic */ Function0 a;

    public a(Function0 function0) {
        this.a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        l.b(this.a.invoke(), "invoke(...)");
    }
}
