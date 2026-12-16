package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: STIDebugHelper.kt */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class f implements View.OnClickListener {
    private final /* synthetic */ Function1 a;

    public f(Function1 function1) {
        this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
    }

    @Override // android.view.View.OnClickListener
    public final /* synthetic */ void onClick(View view) {
        l.b(this.a.invoke(view), "invoke(...)");
    }
}
