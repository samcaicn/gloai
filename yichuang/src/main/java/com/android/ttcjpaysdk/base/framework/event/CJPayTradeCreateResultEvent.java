package com.android.ttcjpaysdk.base.framework.event;

import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CJPayTradeCreateResultEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/CJPayTradeCreateResultEvent;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "result", "", "errCode", "", "errMsg", "(ZLjava/lang/String;Ljava/lang/String;)V", "getErrCode", "()Ljava/lang/String;", "setErrCode", "(Ljava/lang/String;)V", "getErrMsg", "setErrMsg", "getResult", "()Z", "setResult", "(Z)V", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayTradeCreateResultEvent extends BaseEvent {
    private String errCode;
    private String errMsg;
    private boolean result;

    public final boolean getResult() {
        return this.result;
    }

    public final void setResult(boolean z) {
        this.result = z;
    }

    public final String getErrCode() {
        return this.errCode;
    }

    public final void setErrCode(String str) {
        l.d(str, "<set-?>");
        this.errCode = str;
    }

    public CJPayTradeCreateResultEvent(boolean z, String str, String str2) {
        l.d(str, "errCode");
        l.d(str2, "errMsg");
        this.result = z;
        this.errCode = str;
        this.errMsg = str2;
    }

    public /* synthetic */ CJPayTradeCreateResultEvent(boolean z, String str, String str2, int i, g gVar) {
        this(z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2);
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final void setErrMsg(String str) {
        l.d(str, "<set-?>");
        this.errMsg = str;
    }
}
