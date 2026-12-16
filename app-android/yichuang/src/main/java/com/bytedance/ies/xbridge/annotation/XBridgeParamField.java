package com.bytedance.ies.xbridge.annotation;

import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.a;
import kotlin.annotation.b;

/* compiled from: XBridgeParamField.kt */
@Target({ElementType.METHOD})
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0087\u0002\u0018\u00002\u00020\u0001BL\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003R\u000f\u0010\u000b\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rR\u000f\u0010\f\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000f\u0010\u0004\u001a\u00020\u0005¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u000eR\u0017\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000fR\u0017\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0007¢\u0006\u0006\u001a\u0004\b\t\u0010\u000fR\u000f\u0010\u0002\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/bytedance/ies/xbridge/annotation/XBridgeParamField;", "", "required", "", "keyPath", "", "nestedClassType", "Lkotlin/reflect/KClass;", "Lcom/bytedance/ies/xbridge/model/idl/XBaseModel;", "primitiveClassType", "", "isEnum", "isGetter", "()Z", "()Ljava/lang/String;", "()Ljava/lang/Class;", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
@kotlin.annotation.Target(allowedTargets = {b.PROPERTY_GETTER, b.PROPERTY_SETTER})
@Retention(RetentionPolicy.RUNTIME)
@kotlin.annotation.Retention(a.RUNTIME)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public @interface XBridgeParamField {
    boolean isEnum() default false;

    boolean isGetter() default true;

    String keyPath() default "";

    Class<? extends XBaseModel> nestedClassType() default XBaseModel.a.class;

    Class<? extends Object> primitiveClassType() default Object.class;

    boolean required() default false;
}
