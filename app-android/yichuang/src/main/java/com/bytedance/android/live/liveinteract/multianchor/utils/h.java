package com.bytedance.android.live.liveinteract.multianchor.utils;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SupportUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toLiveType", "Lcom/bytedance/android/live/liveinteract/multianchor/utils/LiveType;", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "liveinteract-api_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class h {
    public static final LiveType a(LiveMode liveMode) {
        l.d(liveMode, "$this$toLiveType");
        if (liveMode == LiveMode.THIRD_PARTY) {
            return LiveType.PC_LIVE;
        }
        if (liveMode == LiveMode.VIDEO) {
            return LiveType.VIDEO;
        }
        return LiveType.OTHERS;
    }
}
