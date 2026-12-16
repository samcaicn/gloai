package com.android.ttcjpaysdk.base.framework.event;

import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CJPayBindCardPayEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/CJPayBindCardPayEvent;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "code", "", "params", "Lorg/json/JSONObject;", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "getCode", "()Ljava/lang/String;", "getParams", "()Lorg/json/JSONObject;", "setParams", "(Lorg/json/JSONObject;)V", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayBindCardPayEvent extends BaseEvent {
    private final String code;
    private JSONObject params;

    public CJPayBindCardPayEvent(String str, JSONObject jSONObject) {
        l.d(str, "code");
        this.code = str;
        this.params = jSONObject;
    }

    public /* synthetic */ CJPayBindCardPayEvent(String str, JSONObject jSONObject, int i, g gVar) {
        this(str, (i & 2) != 0 ? (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, "com.byted.broadcast.lite") : jSONObject);
    }

    public final String getCode() {
        return this.code;
    }

    public final JSONObject getParams() {
        return this.params;
    }

    public final void setParams(JSONObject jSONObject) {
        this.params = jSONObject;
    }
}
