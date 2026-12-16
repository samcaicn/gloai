package com.bytedance.android.live.browser.jsbridge.base;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import kotlin.Metadata;

/* compiled from: IResultModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/base/ResultCodeEnumSerializer;", "Lcom/google/gson/JsonSerializer;", "Lcom/bytedance/android/live/browser/jsbridge/base/IResultCode;", "()V", "serialize", "Lcom/google/gson/JsonElement;", "src", "typeOfSrc", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonSerializationContext;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.b.q, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ResultCodeEnumSerializer implements JsonSerializer<IResultCode> {
    public /* synthetic */ JsonElement serialize(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
        return a((IResultCode) ZeusTransformUtils.preCheckCast(obj, IResultCode.class, "com.byted.broadcast.lite"), (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), (JsonSerializationContext) ZeusTransformUtils.wrapperContextForParams(jsonSerializationContext, JsonSerializationContext.class, "com.byted.broadcast.lite"));
    }

    public JsonElement a(IResultCode iResultCode, Type type, JsonSerializationContext jsonSerializationContext) {
        IResultCode iResultCode2 = (IResultCode) ZeusTransformUtils.wrapperContextForParams(iResultCode, IResultCode.class, "com.byted.broadcast.lite");
        return (JsonElement) ZeusTransformUtils.preCheckCast(new JsonPrimitive((Number) ZeusTransformUtils.preCheckCast(iResultCode2 != null ? Integer.valueOf(iResultCode2.a()) : null, Number.class, "com.byted.broadcast.lite")), JsonElement.class, "com.byted.broadcast.lite");
    }
}
