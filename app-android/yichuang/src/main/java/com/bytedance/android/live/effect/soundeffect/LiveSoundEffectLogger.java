package com.bytedance.android.live.effect.soundeffect;

import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: LiveSoundEffectLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J>\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00052$\b\u0002\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0015j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0006\u0010\u0019\u001a\u00020\tJ\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/LiveSoundEffectLogger;", "", "()V", "downloadTimeMap", "", "", "", "usingTimeMap", "auditionLogger", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "clickLogger", "effectUse", "endUsing", "mHandler", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "finishDownLoad", "sendLog", NotificationCompat.CATEGORY_EVENT, "extraMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "startDownLoad", "startUsing", "toolBarClickLogger", "voiceIconShow", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.soundeffect.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSoundEffectLogger {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveSoundEffectLogger f4074a = new LiveSoundEffectLogger();

    /* renamed from: b, reason: collision with root package name */
    private static final Map<String, Long> f4075b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    /* renamed from: c, reason: collision with root package name */
    private static final Map<String, Long> f4076c = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    private LiveSoundEffectLogger() {
    }

    @JvmStatic
    public static final void a(Sticker sticker) {
        l.d(sticker, "sticker");
        f4075b.put(sticker.getEffectId(), Long.valueOf(System.currentTimeMillis()));
    }

    @JvmStatic
    public static final void b(Sticker sticker) {
        l.d(sticker, "sticker");
        long currentTimeMillis = System.currentTimeMillis();
        Map<String, Long> map = f4075b;
        Long l = (Long) ZeusTransformUtils.preCheckCast(map.get(sticker.getEffectId()), Long.class, "com.byted.broadcast.lite");
        f4074a.a(sticker, "live_voice_resource_download", ak.c(new n[]{t.a("duration_ms", String.valueOf(((float) (currentTimeMillis - (l != null ? l.longValue() : 0L))) * 1.0f))}));
        map.put(sticker.getEffectId(), 0L);
    }

    @JvmStatic
    public static final void c(Sticker sticker) {
        l.d(sticker, "sticker");
        a(f4074a, sticker, "live_take_voice_select", null, 4, null);
    }

    @JvmStatic
    public static final void d(Sticker sticker) {
        l.d(sticker, "sticker");
        a(f4074a, sticker, "live_take_voice_try", null, 4, null);
    }

    @JvmStatic
    public static final void a(Sticker sticker, WeakHandler weakHandler) {
        l.d(sticker, "sticker");
        l.d(weakHandler, "mHandler");
        f4076c.put(sticker.getEffectId(), Long.valueOf(System.currentTimeMillis()));
        Message message = new Message();
        message.obj = sticker;
        message.what = 0;
        weakHandler.sendMessageDelayed(message, 30000L);
    }

    @JvmStatic
    public static final void b(Sticker sticker, WeakHandler weakHandler) {
        l.d(sticker, "sticker");
        l.d(weakHandler, "mHandler");
        weakHandler.removeMessages(0);
        long currentTimeMillis = System.currentTimeMillis();
        Map<String, Long> map = f4076c;
        Long l = (Long) ZeusTransformUtils.preCheckCast(map.get(sticker.getEffectId()), Long.class, "com.byted.broadcast.lite");
        f4074a.a(sticker, "live_voice_use_time", ak.c(new n[]{t.a("use_time", String.valueOf((currentTimeMillis - (l != null ? l.longValue() : 0L)) / 1000))}));
        map.put(sticker.getEffectId(), 0L);
    }

    public final void e(Sticker sticker) {
        l.d(sticker, "sticker");
        a(this, sticker, "livesdk_live_take_voice_effective_use", null, 4, null);
    }

    @JvmStatic
    public static final void f(Sticker sticker) {
        l.d(sticker, "sticker");
        a(f4074a, sticker, "live_take_voice_show", null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void a(LiveSoundEffectLogger liveSoundEffectLogger, Sticker sticker, String str, HashMap hashMap, int i, Object obj) {
        if ((i & 4) != 0) {
            hashMap = new HashMap();
        }
        liveSoundEffectLogger.a(sticker, str, hashMap);
    }

    private final void a(Sticker sticker, String str, HashMap<String, String> hashMap) {
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("effect_id", sticker.getEffectId());
        String name = sticker.getName();
        if (name != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("effect_name", name);
        }
        LiveEffectContext.f3807a.a().b().a(str, hashMap);
    }
}
