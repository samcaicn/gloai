package com.android.ttcjpaysdk.base.framework.event;

import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CJOuterPayFinishedEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/CJOuterPayFinishedEvent;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", NotificationCompat.CATEGORY_STATUS, "", "extra", "", "(ILjava/lang/String;)V", "getExtra", "()Ljava/lang/String;", "setExtra", "(Ljava/lang/String;)V", "getStatus", "()I", "setStatus", "(I)V", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJOuterPayFinishedEvent extends BaseEvent {
    private String extra;
    private int status;

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public /* synthetic */ CJOuterPayFinishedEvent(int i, String str, int i2, g gVar) {
        this(i, (i2 & 2) != 0 ? "" : str);
    }

    public final String getExtra() {
        return this.extra;
    }

    public final void setExtra(String str) {
        l.d(str, "<set-?>");
        this.extra = str;
    }

    public CJOuterPayFinishedEvent(int i, String str) {
        l.d(str, "extra");
        this.status = i;
        this.extra = str;
    }
}
