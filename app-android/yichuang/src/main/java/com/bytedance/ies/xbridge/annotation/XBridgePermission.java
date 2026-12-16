package com.bytedance.ies.xbridge.annotation;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.a;
import kotlin.annotation.b;

/* compiled from: XBridgePermission.kt */
@Target({ElementType.FIELD})
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001B\n\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003R\u000f\u0010\u0002\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/ies/xbridge/annotation/XBridgePermission;", "", "permission", "Lcom/bytedance/ies/xbridge/IDLXBridgeMethod$Access;", "()Lcom/bytedance/ies/xbridge/IDLXBridgeMethod$Access;", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
@kotlin.annotation.Target(allowedTargets = {b.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@kotlin.annotation.Retention(a.RUNTIME)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public @interface XBridgePermission {
    IDLXBridgeMethod.a permission() default IDLXBridgeMethod.a.PRIVATE;
}
