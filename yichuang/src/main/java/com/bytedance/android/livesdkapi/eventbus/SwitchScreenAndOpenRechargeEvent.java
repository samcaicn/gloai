package com.bytedance.android.livesdkapi.eventbus;

import kotlin.Metadata;

/* compiled from: SwitchScreenAndOpenRechargeEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdkapi/eventbus/SwitchScreenAndOpenRechargeEvent;", "", "showGiftPanel", "", "(Z)V", "getShowGiftPanel", "()Z", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SwitchScreenAndOpenRechargeEvent {
    private final boolean showGiftPanel;

    public SwitchScreenAndOpenRechargeEvent(boolean z) {
        this.showGiftPanel = z;
    }

    public final boolean getShowGiftPanel() {
        return this.showGiftPanel;
    }
}
