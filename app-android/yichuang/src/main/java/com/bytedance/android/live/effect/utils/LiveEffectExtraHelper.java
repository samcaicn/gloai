package com.bytedance.android.live.effect.utils;

import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import kotlin.Metadata;

/* compiled from: LiveEffectExtraHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/effect/utils/LiveEffectExtraHelper;", "", "()V", "AB_GROUP", "", "BEAUTY_CONFIG", "ITEMS", "MAKEUPS_TYPE", "handleSmallItemBeautyEffect", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "effect", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "stickerBean", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.j.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveEffectExtraHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveEffectExtraHelper f4033a = new LiveEffectExtraHelper();

    private LiveEffectExtraHelper() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (r3.intValue() != r2) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.depend.model.Sticker a(com.ss.android.ugc.effectmanager.effect.model.Effect r7, com.bytedance.android.livesdkapi.depend.model.Sticker r8) {
        /*
            r6 = this;
            java.lang.String r0 = "beautyConfig"
            java.lang.String r1 = "MakeupType"
            java.lang.String r2 = "ab_group"
            java.lang.String r3 = "effect"
            kotlin.jvm.internal.l.d(r7, r3)
            java.lang.String r3 = "stickerBean"
            kotlin.jvm.internal.l.d(r8, r3)
            com.google.gson.JsonParser r3 = new com.google.gson.JsonParser     // Catch: java.lang.Throwable -> Led
            r3.<init>()     // Catch: java.lang.Throwable -> Led
            java.lang.String r7 = r7.getExtra()     // Catch: java.lang.Throwable -> Led
            com.google.gson.JsonElement r7 = r3.parse(r7)     // Catch: java.lang.Throwable -> Led
            java.lang.String r3 = "JsonParser().parse(effect.extra)"
            kotlin.jvm.internal.l.b(r7, r3)     // Catch: java.lang.Throwable -> Led
            com.google.gson.JsonObject r7 = r7.getAsJsonObject()     // Catch: java.lang.Throwable -> Led
            boolean r3 = r7.has(r2)     // Catch: java.lang.Throwable -> Led
            java.lang.String r4 = "com.byted.broadcast.lite"
            if (r3 == 0) goto L59
            com.bytedance.android.live.effect.base.setting.HookSettingKey<java.lang.Integer> r3 = com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys.LIVE_SMALL_BEAUTY_AB_GROUP     // Catch: java.lang.Throwable -> Led
            java.lang.String r5 = "LiveEffectSettingKeys.LIVE_SMALL_BEAUTY_AB_GROUP"
            kotlin.jvm.internal.l.b(r3, r5)     // Catch: java.lang.Throwable -> Led
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> Led
            java.lang.Class<java.lang.Integer> r5 = java.lang.Integer.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r4)     // Catch: java.lang.Throwable -> Led
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> Led
            com.google.gson.JsonElement r2 = r7.get(r2)     // Catch: java.lang.Throwable -> Led
            java.lang.String r5 = "jsonObject.get(AB_GROUP)"
            kotlin.jvm.internal.l.b(r2, r5)     // Catch: java.lang.Throwable -> Led
            int r2 = r2.getAsInt()     // Catch: java.lang.Throwable -> Led
            if (r3 != 0) goto L52
            goto L58
        L52:
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> Led
            if (r3 == r2) goto L59
        L58:
            return r8
        L59:
            boolean r2 = r7.has(r1)     // Catch: java.lang.Throwable -> Led
            if (r2 == 0) goto L6f
            com.google.gson.JsonElement r1 = r7.get(r1)     // Catch: java.lang.Throwable -> Led
            java.lang.String r2 = "jsonObject.get(MAKEUPS_TYPE)"
            kotlin.jvm.internal.l.b(r1, r2)     // Catch: java.lang.Throwable -> Led
            int r1 = r1.getAsInt()     // Catch: java.lang.Throwable -> Led
            r8.setStickerFeature(r1)     // Catch: java.lang.Throwable -> Led
        L6f:
            boolean r1 = r7.has(r0)     // Catch: java.lang.Throwable -> Led
            if (r1 == 0) goto Lf3
            com.google.gson.JsonElement r7 = r7.get(r0)     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "jsonObject.get(BEAUTY_CONFIG)"
            kotlin.jvm.internal.l.b(r7, r0)     // Catch: java.lang.Throwable -> Led
            java.lang.String r7 = r7.getAsString()     // Catch: java.lang.Throwable -> Led
            com.google.gson.JsonParser r0 = new com.google.gson.JsonParser     // Catch: java.lang.Throwable -> Led
            r0.<init>()     // Catch: java.lang.Throwable -> Led
            com.google.gson.JsonElement r7 = r0.parse(r7)     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "JsonParser().parse(beautyConfig)"
            kotlin.jvm.internal.l.b(r7, r0)     // Catch: java.lang.Throwable -> Led
            com.google.gson.JsonObject r7 = r7.getAsJsonObject()     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "items"
            com.google.gson.JsonArray r7 = r7.getAsJsonArray(r0)     // Catch: java.lang.Throwable -> Led
            com.bytedance.android.live.effect.j.e$a r0 = new com.bytedance.android.live.effect.j.e$a     // Catch: java.lang.Throwable -> Led
            r0.<init>()     // Catch: java.lang.Throwable -> Led
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Throwable -> Led
            com.google.gson.Gson r1 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Throwable -> Led
            java.lang.Class<com.google.gson.JsonElement> r2 = com.google.gson.JsonElement.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r2, r4)     // Catch: java.lang.Throwable -> Led
            com.google.gson.JsonElement r7 = (com.google.gson.JsonElement) r7     // Catch: java.lang.Throwable -> Led
            java.lang.Object r7 = r1.fromJson(r7, r0)     // Catch: java.lang.Throwable -> Led
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r4)     // Catch: java.lang.Throwable -> Led
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = "configList"
            kotlin.jvm.internal.l.b(r7, r0)     // Catch: java.lang.Throwable -> Led
            r8.setComposerConfigList(r7)     // Catch: java.lang.Throwable -> Led
            java.lang.Class<java.lang.Iterable> r0 = java.lang.Iterable.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r4)     // Catch: java.lang.Throwable -> Led
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: java.lang.Throwable -> Led
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> Led
        Lcf:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Throwable -> Led
            if (r0 == 0) goto Lf3
            java.lang.Object r0 = r7.next()     // Catch: java.lang.Throwable -> Led
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.Sticker$ComposerConfig> r1 = com.bytedance.android.livesdkapi.depend.model.Sticker.ComposerConfig.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r4)     // Catch: java.lang.Throwable -> Led
            com.bytedance.android.livesdkapi.depend.model.Sticker$ComposerConfig r0 = (com.bytedance.android.livesdkapi.depend.model.Sticker.ComposerConfig) r0     // Catch: java.lang.Throwable -> Led
            java.util.ArrayList r1 = r8.getUpdateKeys()     // Catch: java.lang.Throwable -> Led
            java.lang.String r0 = r0.getTag()     // Catch: java.lang.Throwable -> Led
            r1.add(r0)     // Catch: java.lang.Throwable -> Led
            goto Lcf
        Led:
            r7 = move-exception
            java.lang.String r0 = "LiveSmallItemBeautyDialogFragment"
            com.bytedance.android.live.core.b.a.b(r0, r7)
        Lf3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.utils.LiveEffectExtraHelper.a(com.ss.android.ugc.effectmanager.effect.model.Effect, com.bytedance.android.livesdkapi.depend.model.Sticker):com.bytedance.android.livesdkapi.depend.model.Sticker");
    }

    /* compiled from: LiveEffectExtraHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/effect/utils/LiveEffectExtraHelper$handleSmallItemBeautyEffect$type$1", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.j.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends TypeToken<List<? extends Sticker.ComposerConfig>> {
        a() {
        }
    }
}
