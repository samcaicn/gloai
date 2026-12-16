package ms.bd.c;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c3 {
    private static volatile int b = -1;
    private static volatile String c = "";

    /* renamed from: d, reason: collision with root package name */
    private static HashMap<Integer, MSManagerUtils.ScenePageNameCallback> f1761d = new HashMap<>(3);
    static boolean a = false;

    /* renamed from: e, reason: collision with root package name */
    private static HandlerThread f1762e = new HandlerThread((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0, "414020", new byte[]{40, 32, 84, 64, 6}), String.class, "com.byted.broadcast.lite"));

    /* renamed from: f, reason: collision with root package name */
    private static AtomicBoolean f1763f = new AtomicBoolean(true);

    /* renamed from: g, reason: collision with root package name */
    private static Handler f1764g = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static class a implements Runnable {

        /* renamed from: ms.bd.c.c3$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        class C0078a implements Application.ActivityLifecycleCallbacks {

            /* renamed from: ms.bd.c.c3$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
            class RunnableC0079a implements Runnable {
                final /* synthetic */ Activity a;

                RunnableC0079a(C0078a c0078a, Activity activity) {
                    this.a = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
                }

                @Override // java.lang.Runnable
                public void run() {
                    Activity activity = this.a;
                    boolean z = c3.a;
                    if (Build.VERSION.SDK_INT >= 22) {
                        try {
                            Field declaredField = ZeusTransformUtils.forName((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "e624c9", new byte[]{117, 58, 69, 82, 83, 39, 98, 89, 98, 116, 100, 122, 96, 67, 72, 39, 112, 30, 119, 125}), String.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDeclaredField((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "827d6a", new byte[]{36, 2, 65, 22, 12, 100, 41, 22, 116}), String.class, "com.byted.broadcast.lite"));
                            declaredField.setAccessible(true);
                            String obj = declaredField.get(activity).toString();
                            String className = activity.getComponentName().getClassName();
                            if (!className.contains(obj)) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(className);
                                sb.append((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "0fc0d6", new byte[]{122}), String.class, "com.byted.broadcast.lite"));
                                sb.append(obj);
                                ms.bd.c.b.a(16777222, sb.toString());
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    c3.a(1);
                }
            }

            /* renamed from: ms.bd.c.c3$a$a$b */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
            class b implements Runnable {

                /* renamed from: ms.bd.c.c3$a$a$b$a, reason: collision with other inner class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
                class RunnableC0080a implements Runnable {
                    RunnableC0080a() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        C0078a.this.a();
                    }
                }

                b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (C0078a.this.a()) {
                        return;
                    }
                    c3.f1764g.postDelayed(new RunnableC0080a(), 1000L);
                }
            }

            C0078a(a aVar) {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean a() {
                if (c3.c() != 0) {
                    return false;
                }
                c3.a(0);
                c3.a = false;
                return true;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                if (c3.a) {
                    return;
                }
                c3.a = true;
                c3.f1764g.post(new RunnableC0079a(this, activity2));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                if (c3.a) {
                    c3.f1764g.post(new b());
                }
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c3.f1763f.getAndSet(false)) {
                try {
                    c3.f1762e.start();
                    Handler unused = c3.f1764g = new Handler(c3.f1762e.getLooper());
                } catch (Exception unused2) {
                }
                try {
                    ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c3.b(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).registerActivityLifecycleCallbacks(new C0078a(this));
                } catch (Throwable unused3) {
                }
            }
        }
    }

    static int a(int i) {
        String str;
        HashMap<Integer, MSManagerUtils.ScenePageNameCallback> hashMap = f1761d;
        if (hashMap == null || hashMap.size() <= 0) {
            str = null;
        } else {
            Iterator<Map.Entry<Integer, MSManagerUtils.ScenePageNameCallback>> it = f1761d.entrySet().iterator();
            str = "";
            int i2 = 0;
            while (it.hasNext()) {
                int scenePageName = ((MSManagerUtils.ScenePageNameCallback) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), MSManagerUtils.ScenePageNameCallback.class, "com.byted.broadcast.lite")).getScenePageName();
                if (scenePageName != 0) {
                    if (i2 > 0) {
                        str = str + ((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "2d3b63", new byte[]{28}), String.class, "com.byted.broadcast.lite"));
                    }
                    str = str + scenePageName;
                    i2++;
                }
            }
        }
        String str2 = str;
        if (!TextUtils.isEmpty(str2)) {
            long currentTimeMillis = System.currentTimeMillis();
            int i3 = b.a;
            l.a(16777223, i, currentTimeMillis, str2, null);
        }
        return 0;
    }

    public static int a(int i, MSManagerUtils.ScenePageNameCallback scenePageNameCallback) {
        MSManagerUtils.ScenePageNameCallback scenePageNameCallback2 = (MSManagerUtils.ScenePageNameCallback) ZeusTransformUtils.wrapperContextForParams(scenePageNameCallback, MSManagerUtils.ScenePageNameCallback.class, "com.byted.broadcast.lite");
        if (scenePageNameCallback2 == null) {
            return -1;
        }
        f1761d.put(Integer.valueOf(i), scenePageNameCallback2);
        return 0;
    }

    public static int a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (b <= 0) {
            try {
                b = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
            } catch (Throwable unused) {
            }
        }
        return b;
    }

    public static Activity a() {
        try {
            Class forName = ZeusTransformUtils.forName((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "393bc9", new byte[]{35, 53, 68, 4, 83, 39, 52, 86, 99, 34, 50, 117, 97, 21, 72, 39, 38, 17, 118, 43, 22, 51, 82, 19, 93, 42}), String.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            Object invoke = forName.getMethod((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "ab5910", new byte[]{115, 117, 84, 95, 11, 41, 118, 98, 103, 125, 121, 118, 79, 89, 23, 19, 106, 81, 97, 104, 116}), String.class, "com.byted.broadcast.lite"), new Class[0]).invoke(null, new Object[0]);
            if (invoke == null) {
                int i = Build.VERSION.SDK_INT;
            }
            Field declaredField = forName.getDeclaredField((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "61c0e9", new byte[]{42, 18, 19, 80, 83, 56, 60, 4, 59, 101, 52}), String.class, "com.byted.broadcast.lite"));
            declaredField.setAccessible(true);
            Map map = Build.VERSION.SDK_INT < 19 ? (HashMap) ZeusTransformUtils.preCheckCast(declaredField.get(invoke), HashMap.class, "com.byted.broadcast.lite") : (ArrayMap) ZeusTransformUtils.preCheckCast(declaredField.get(invoke), ArrayMap.class, "com.byted.broadcast.lite");
            if (map.size() < 1) {
                return null;
            }
            for (Object obj : map.values()) {
                Class<?> cls = obj.getClass();
                Field declaredField2 = cls.getDeclaredField((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "0c8d67", new byte[]{50, 117, 68, 0, 25, 37, 55}), String.class, "com.byted.broadcast.lite"));
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls.getDeclaredField((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "c4408c", new byte[]{115, 53, 83, 77, 17, 125, 116, 12}), String.class, "com.byted.broadcast.lite"));
                    declaredField3.setAccessible(true);
                    return (Activity) ZeusTransformUtils.preCheckCast(declaredField3.get(obj), Activity.class, "com.byted.broadcast.lite");
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Application b() {
        try {
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "a59dbb", new byte[]{113, 57, 78, 2, 82, 124, 102, 90, 105, 36, 96, 121, 107, 19, 73, 124, 116, 29, 124, 45, 68, 63, 88, 21, 92, 113}), String.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getMethod((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "f947f0", new byte[]{116, 46, 85, 81, 92, 41, 113, 57, 117, 119, 123, 50, 68, 66, 77, 46, 106, 22}), String.class, "com.byted.broadcast.lite"), new Class[0]).invoke(null, null), Application.class, "com.byted.broadcast.lite");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            if (c == "") {
                c = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
            }
        } catch (Throwable unused) {
        }
        return c;
    }

    public static int c() {
        try {
            return ((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) != null ? 1 : 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            if (c == "") {
                c = context2.getPackageManager().getApplicationInfo(context2.getPackageName(), MainDexIgnore.IGNORE_METHODS_STATIC).metaData.getString((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "530ef4", new byte[]{23, 2, 124, 39, 124, 17, 5, 59, 78, 27, 27, 31, 98, 60, 124}), String.class, "com.byted.broadcast.lite"));
            }
        } catch (Throwable unused) {
        }
        return c;
    }

    public static void d() {
        new Thread(new a()).start();
    }
}
