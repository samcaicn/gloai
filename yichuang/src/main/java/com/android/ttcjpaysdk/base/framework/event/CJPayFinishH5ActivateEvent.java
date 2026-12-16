package com.android.ttcjpaysdk.base.framework.event;

import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJPayFinishH5ActivateEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/CJPayFinishH5ActivateEvent;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "code", "", "amount", "successDesc", "activateFailDesc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActivateFailDesc", "()Ljava/lang/String;", "setActivateFailDesc", "(Ljava/lang/String;)V", "getAmount", "setAmount", "getCode", "setCode", "getSuccessDesc", "setSuccessDesc", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayFinishH5ActivateEvent extends BaseEvent {
    private String activateFailDesc;
    private String amount;
    private String code;
    private String successDesc;

    public CJPayFinishH5ActivateEvent(String str, String str2, String str3, String str4) {
        l.d(str, "code");
        l.d(str2, "amount");
        l.d(str3, "successDesc");
        l.d(str4, "activateFailDesc");
        this.code = str;
        this.amount = str2;
        this.successDesc = str3;
        this.activateFailDesc = str4;
    }

    public final String getActivateFailDesc() {
        return this.activateFailDesc;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getSuccessDesc() {
        return this.successDesc;
    }

    public final void setActivateFailDesc(String str) {
        l.d(str, "<set-?>");
        this.activateFailDesc = str;
    }

    public final void setAmount(String str) {
        l.d(str, "<set-?>");
        this.amount = str;
    }

    public final void setCode(String str) {
        l.d(str, "<set-?>");
        this.code = str;
    }

    public final void setSuccessDesc(String str) {
        l.d(str, "<set-?>");
        this.successDesc = str;
    }
}
