package com.bytedance.android.livesdk.effect.model;

import android.graphics.Bitmap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;

/* compiled from: LiveEffectInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B?\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006J\u0016\u0010&\u001a\u00020'2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006R\u0014\u0010\r\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/effect/model/LiveEffectInfo;", "", "action", "", "effectType", "effectValue", "", "", "lutBitmap", "Landroid/graphics/Bitmap;", "isUseEffect", "", "(IILjava/util/List;Ljava/util/List;Z)V", "ACTION_CHANGE_EFFECT_TYPE", "getACTION_CHANGE_EFFECT_TYPE", "()I", "ACTION_CHANGE_EFFECT_VALUE", "getACTION_CHANGE_EFFECT_VALUE", "ACTION_INIT_EFFECT", "getACTION_INIT_EFFECT", "ACTION_OPEN_OR_CLOSE_EFFECT", "getACTION_OPEN_OR_CLOSE_EFFECT", "TYPE_EFFECT_LOOK_UP_TABLE_FILTER", "getTYPE_EFFECT_LOOK_UP_TABLE_FILTER", "getAction", "setAction", "(I)V", "getEffectType", "setEffectType", "effectValues", "()Z", "setUseEffect", "(Z)V", "getLutBitmap", "()Ljava/util/List;", "setLutBitmap", "(Ljava/util/List;)V", "getEffectValue", "setEffectValues", "", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveEffectInfo {
    private final int ACTION_CHANGE_EFFECT_TYPE;
    private final int ACTION_CHANGE_EFFECT_VALUE;
    private final int ACTION_INIT_EFFECT;
    private final int ACTION_OPEN_OR_CLOSE_EFFECT;
    private final int TYPE_EFFECT_LOOK_UP_TABLE_FILTER;
    private int action;
    private int effectType;
    private List<Float> effectValues;
    private boolean isUseEffect;
    private List<Bitmap> lutBitmap;

    public final int getACTION_INIT_EFFECT() {
        return this.ACTION_INIT_EFFECT;
    }

    public final int getACTION_OPEN_OR_CLOSE_EFFECT() {
        return this.ACTION_OPEN_OR_CLOSE_EFFECT;
    }

    public final int getACTION_CHANGE_EFFECT_VALUE() {
        return this.ACTION_CHANGE_EFFECT_VALUE;
    }

    public final int getACTION_CHANGE_EFFECT_TYPE() {
        return this.ACTION_CHANGE_EFFECT_TYPE;
    }

    public final int getTYPE_EFFECT_LOOK_UP_TABLE_FILTER() {
        return this.TYPE_EFFECT_LOOK_UP_TABLE_FILTER;
    }

    public final int getAction() {
        return this.action;
    }

    public final void setAction(int i) {
        this.action = i;
    }

    public final int getEffectType() {
        return this.effectType;
    }

    public final void setEffectType(int i) {
        this.effectType = i;
    }

    public final List<Bitmap> getLutBitmap() {
        return this.lutBitmap;
    }

    public final void setLutBitmap(List<Bitmap> list) {
        this.lutBitmap = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    /* renamed from: isUseEffect, reason: from getter */
    public final boolean getIsUseEffect() {
        return this.isUseEffect;
    }

    public final void setUseEffect(boolean z) {
        this.isUseEffect = z;
    }

    public LiveEffectInfo(int i, int i2, List<Float> list, List<Bitmap> list2, boolean z) {
        List<Float> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<Bitmap> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        this.ACTION_INIT_EFFECT = 1;
        this.ACTION_OPEN_OR_CLOSE_EFFECT = 2;
        this.ACTION_CHANGE_EFFECT_VALUE = 3;
        this.ACTION_CHANGE_EFFECT_TYPE = 4;
        this.TYPE_EFFECT_LOOK_UP_TABLE_FILTER = 1;
        this.effectType = 1;
        this.action = i;
        this.effectType = i2;
        this.effectValues = list3;
        this.lutBitmap = list4;
        this.isUseEffect = z;
    }

    public final List<Float> getEffectValue() {
        return this.effectValues;
    }

    public final void setEffectValues(List<Float> effectValues) {
        List<Float> list = (List) ZeusTransformUtils.wrapperContextForParams(effectValues, List.class, "com.byted.broadcast.lite");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.effectValues = list;
    }
}
