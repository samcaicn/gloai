package com.bytedance.android.live.core.setting.v2.strategy;

import com.bytedance.android.live.core.setting.v2.vo.CacheSettingVo;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ContextStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J*\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/strategy/ContextStrategy;", "", "updateStrategy", "Lcom/bytedance/android/live/core/setting/v2/strategy/IUpdateStrategy;", "(Lcom/bytedance/android/live/core/setting/v2/strategy/IUpdateStrategy;)V", "mUpdateStrategy", "update", "", "settings", "Lcom/google/gson/JsonObject;", "extra", "cacheSettingVo", "Lcom/bytedance/android/live/core/setting/v2/vo/CacheSettingVo;", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.a.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ContextStrategy {

    /* renamed from: a, reason: collision with root package name */
    private IUpdateStrategy f3542a;

    public ContextStrategy(IUpdateStrategy iUpdateStrategy) {
        IUpdateStrategy iUpdateStrategy2 = (IUpdateStrategy) ZeusTransformUtils.wrapperContextForParams(iUpdateStrategy, IUpdateStrategy.class, "com.byted.broadcast.lite");
        l.d(iUpdateStrategy2, "updateStrategy");
        this.f3542a = iUpdateStrategy2;
    }

    public static /* synthetic */ boolean a(ContextStrategy contextStrategy, JsonObject jsonObject, JsonObject jsonObject2, CacheSettingVo cacheSettingVo, int i, Object obj) {
        if ((i & 1) != 0) {
            jsonObject = (JsonObject) ZeusTransformUtils.preCheckCast((Object) null, JsonObject.class, "com.byted.broadcast.lite");
        }
        if ((i & 2) != 0) {
            jsonObject2 = (JsonObject) ZeusTransformUtils.preCheckCast((Object) null, JsonObject.class, "com.byted.broadcast.lite");
        }
        if ((i & 4) != 0) {
            cacheSettingVo = (CacheSettingVo) ZeusTransformUtils.preCheckCast((Object) null, CacheSettingVo.class, "com.byted.broadcast.lite");
        }
        return contextStrategy.update(jsonObject, jsonObject2, cacheSettingVo);
    }

    public final boolean update(JsonObject jsonObject, JsonObject jsonObject2, CacheSettingVo cacheSettingVo) {
        return this.f3542a.update(jsonObject, jsonObject2, cacheSettingVo);
    }
}
