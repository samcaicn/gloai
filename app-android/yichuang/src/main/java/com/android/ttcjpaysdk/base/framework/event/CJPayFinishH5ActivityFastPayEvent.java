package com.android.ttcjpaysdk.base.framework.event;

import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CJPayFinishH5ActivityFastPayEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/CJPayFinishH5ActivityFastPayEvent;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "from", "", "(Ljava/lang/String;)V", "getFrom", "()Ljava/lang/String;", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayFinishH5ActivityFastPayEvent extends BaseEvent {
    private final String from;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayFinishH5ActivityFastPayEvent() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.framework.event.CJPayFinishH5ActivityFastPayEvent.<init>():void");
    }

    public CJPayFinishH5ActivityFastPayEvent(String str) {
        l.d(str, "from");
        this.from = str;
    }

    public /* synthetic */ CJPayFinishH5ActivityFastPayEvent(String str, int i, g gVar) {
        this((i & 1) != 0 ? "" : str);
    }

    public final String getFrom() {
        return this.from;
    }
}
