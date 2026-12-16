package com.android.ttcjpaysdk.base.framework.event;

import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CJPayConfirmAgainEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/CJPayConfirmAgainEvent;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "params", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", NotificationCompat.CATEGORY_SERVICE, "", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "getParams", "()Lorg/json/JSONObject;", "getService", "()Ljava/lang/String;", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayConfirmAgainEvent extends BaseEvent {
    private final JSONObject params;
    private final String service;

    public CJPayConfirmAgainEvent(JSONObject jSONObject, String str) {
        l.d(jSONObject, "params");
        this.params = jSONObject;
        this.service = str;
    }

    public final JSONObject getParams() {
        return this.params;
    }

    public final String getService() {
        return this.service;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CJPayConfirmAgainEvent(JSONObject jSONObject) {
        this(jSONObject, null);
        l.d(jSONObject, "params");
    }
}
