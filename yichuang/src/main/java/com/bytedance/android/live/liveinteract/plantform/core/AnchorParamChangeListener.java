package com.bytedance.android.live.liveinteract.plantform.core;

import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AnchorParamChangeListener.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorParamChangeListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "rtcManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcManager;", "(Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcManager;)V", "getRtcManager", "()Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcManager;", "setRtcManager", "onChanged", "", "t", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.d.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AnchorParamChangeListener implements Observer<d> {
    private IRtcManager a;

    public AnchorParamChangeListener(IRtcManager iRtcManager) {
        this.a = (IRtcManager) ZeusTransformUtils.wrapperContextForParams(iRtcManager, IRtcManager.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public void a(d dVar) {
        String str;
        IRtcManager iRtcManager;
        if (!l.a(dVar != null ? dVar.a() : null, "data_interact_anchor_param_change") || dVar == null || (str = (String) ZeusTransformUtils.preCheckCast(dVar.b(), String.class, "com.byted.broadcast.lite")) == null || (iRtcManager = this.a) == null) {
            return;
        }
        l.b(str, "it");
        iRtcManager.c(str);
    }
}
