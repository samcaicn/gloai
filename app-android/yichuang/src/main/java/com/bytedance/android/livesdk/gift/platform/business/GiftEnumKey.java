package com.bytedance.android.livesdk.gift.platform.business;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import dagger.MapKey;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;

/* compiled from: IGiftPlugin.kt */
@MapKey
@Target({ElementType.METHOD})
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001B\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003R\u000f\u0010\u0002\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/GiftEnumKey;", "", "value", "Lcom/bytedance/android/livesdk/gift/platform/business/GiftPluginType;", "()Lcom/bytedance/android/livesdk/gift/platform/business/GiftPluginType;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@kotlin.annotation.Target(allowedTargets = {kotlin.annotation.b.FUNCTION})
@Retention(RetentionPolicy.RUNTIME)
@kotlin.annotation.Retention(kotlin.annotation.a.RUNTIME)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public @interface GiftEnumKey {
    GiftPluginType value();
}
