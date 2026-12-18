package com.bytedance.android.live.network.impl.utils;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.network.a_.c;
import com.bytedance.android.live.network.a_.e;
import com.bytedance.android.live.network.response.b;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: NetworkGson.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/network/impl/utils/NetworkGson;", "", "()V", "instance", "Lcom/google/gson/Gson;", "getInstance", "()Lcom/google/gson/Gson;", "instance$delegate", "Lkotlin/Lazy;", "livecore_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.network.impl.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NetworkGson {
    public static final NetworkGson a = new NetworkGson();
    private static final g b = h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, "com.byted.broadcast.lite"));

    public final Gson a() {
        return (Gson) ZeusTransformUtils.preCheckCast(b.a(), Gson.class, "com.byted.broadcast.lite");
    }

    private NetworkGson() {
    }

    /* compiled from: NetworkGson.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.network.impl.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<Gson> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Gson invoke() {
            Gson gson = GsonHelper.get();
            return GsonHelper.builder().registerTypeAdapter((Type) ZeusTransformUtils.preCheckCast(b.class, Type.class, "com.byted.broadcast.lite"), new c(gson)).registerTypeAdapter((Type) ZeusTransformUtils.preCheckCast(d.class, Type.class, "com.byted.broadcast.lite"), new e(gson)).registerTypeAdapter((Type) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.response.a_.class, Type.class, "com.byted.broadcast.lite"), new com.bytedance.android.live.network.a_.b(gson)).registerTypeAdapter((Type) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.response.c.class, Type.class, "com.byted.broadcast.lite"), new com.bytedance.android.live.network.a_.d(gson)).create();
        }
    }
}
