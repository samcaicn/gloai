package com.android.ttcjpaysdk.base.framework.event;

import android.text.TextUtils;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CJPayUntiedBankCardSucceedEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0002\u001a\u00020\u0007R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/CJPayUntiedBankCardSucceedEvent;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "showToast", "", "toastMsg", "", "(ILjava/lang/String;)V", "", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayUntiedBankCardSucceedEvent extends BaseEvent {
    public int showToast;
    public String toastMsg;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayUntiedBankCardSucceedEvent() {
        /*
            r3 = this;
            r0 = 0
            r1 = 0
            r2 = 3
            r3.<init>(r0, r1, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.framework.event.CJPayUntiedBankCardSucceedEvent.<init>():void");
    }

    public /* synthetic */ CJPayUntiedBankCardSucceedEvent(int i, String str, int i2, g gVar) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str);
    }

    public CJPayUntiedBankCardSucceedEvent(int i, String str) {
        l.d(str, "toastMsg");
        this.showToast = i;
        this.toastMsg = str;
    }

    public final boolean showToast() {
        return this.showToast == 1 && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.toastMsg, CharSequence.class, "com.byted.broadcast.lite"));
    }
}
