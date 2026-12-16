package com.bytedance.android.live.player.api;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LivePlayer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0007\u001a\u0002H\b\"\u0004\b\u0000\u0010\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0002\u0010\u000bJ\b\u0010\u0005\u001a\u00020\u0006H\u0007J\u001d\u0010\f\u001a\u0004\u0018\u0001H\b\"\u0004\b\u0000\u0010\b2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/player/api/LivePlayer;", "", "()V", "CLASS_LivePlayerService", "", "playerService", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerService;", "newEmptyInstanceOrThrow", "T", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "safeNewEmptyInstance", "className", "(Ljava/lang/String;)Ljava/lang/Object;", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LivePlayer {
    private static final String CLASS_LivePlayerService = "com.bytedance.android.livesdk.player.LivePlayerService";
    public static final LivePlayer INSTANCE = new LivePlayer();
    private static ILivePlayerService playerService;

    private LivePlayer() {
    }

    @JvmStatic
    public static final ILivePlayerService playerService() {
        if (playerService == null) {
            playerService = (ILivePlayerService) ZeusTransformUtils.preCheckCast(INSTANCE.safeNewEmptyInstance(CLASS_LivePlayerService), ILivePlayerService.class, "com.byted.broadcast.lite");
        }
        ILivePlayerService iLivePlayerService = playerService;
        l.a(iLivePlayerService);
        return iLivePlayerService;
    }

    private final <T> T safeNewEmptyInstance(String className) {
        try {
            Class<?> forName = ZeusTransformUtils.forName(className, "com.byted.broadcast.lite");
            l.c(forName, "clazz");
            return (T) newEmptyInstanceOrThrow(forName);
        } catch (Exception unused) {
            return null;
        }
    }

    private final <T> T newEmptyInstanceOrThrow(Class<?> clazz) throws IllegalAccessException, InvocationTargetException, InstantiationException, ClassNotFoundException {
        Constructor<?>[] declaredConstructors = clazz.getDeclaredConstructors();
        if (!((declaredConstructors == null || declaredConstructors.length == 0) ? false : true)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException(("Can't get even one available constructor for " + clazz).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        Constructor<?> constructor = declaredConstructors[0];
        l.c(constructor, "constructor");
        constructor.setAccessible(true);
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        if (parameterTypes == null || parameterTypes.length == 0) {
            return (T) constructor.newInstance(new Object[0]);
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new ClassNotFoundException("not found " + clazz.getSimpleName()), Throwable.class, "com.byted.broadcast.lite"));
    }
}
