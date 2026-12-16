package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.JsDoubleTypeAdapter;
import com.bytedance.android.live.browser.jsbridge.JsFloatTypeAdapter;
import com.bytedance.android.live.browser.jsbridge.JsIntTypeAdapter;
import com.bytedance.android.live.browser.jsbridge.JsLongTypeAdapter;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import java.lang.reflect.Type;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: HybridBaseModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/browser/di/HybridBaseModule;", "", "()V", "provideGson", "Lcom/google/gson/Gson;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
@Module
/* renamed from: com.bytedance.android.live.browser.di.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridBaseModule {
    @Provides
    @Singleton
    public final Gson a() {
        Gson create = GsonHelper.builder().registerTypeAdapter((Type) ZeusTransformUtils.preCheckCast(Long.TYPE, Type.class, "com.byted.broadcast.lite"), new JsLongTypeAdapter()).registerTypeAdapter((Type) ZeusTransformUtils.preCheckCast(Long.class, Type.class, "com.byted.broadcast.lite"), new JsLongTypeAdapter()).registerTypeAdapter((Type) ZeusTransformUtils.preCheckCast(Integer.TYPE, Type.class, "com.byted.broadcast.lite"), new JsIntTypeAdapter()).registerTypeAdapter((Type) ZeusTransformUtils.preCheckCast(Integer.class, Type.class, "com.byted.broadcast.lite"), new JsIntTypeAdapter()).registerTypeAdapter((Type) ZeusTransformUtils.preCheckCast(Float.TYPE, Type.class, "com.byted.broadcast.lite"), new JsFloatTypeAdapter()).registerTypeAdapter((Type) ZeusTransformUtils.preCheckCast(Float.class, Type.class, "com.byted.broadcast.lite"), new JsFloatTypeAdapter()).registerTypeAdapter((Type) ZeusTransformUtils.preCheckCast(Double.TYPE, Type.class, "com.byted.broadcast.lite"), new JsDoubleTypeAdapter()).registerTypeAdapter((Type) ZeusTransformUtils.preCheckCast(Double.class, Type.class, "com.byted.broadcast.lite"), new JsDoubleTypeAdapter()).create();
        l.b(create, "GsonHelper.builder()\n   …pter())\n        .create()");
        return create;
    }
}
