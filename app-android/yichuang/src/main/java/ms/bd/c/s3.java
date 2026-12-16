package ms.bd.c;

import android.app.Application;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.view.Display;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class s3 {
    private static s3 a;
    private final HandlerThread b;
    private Context c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1789d;

    /* renamed from: e, reason: collision with root package name */
    private DisplayManager f1790e;

    /* renamed from: f, reason: collision with root package name */
    private q3 f1791f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (Build.VERSION.SDK_INT < 17 || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(s3.this.c, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                s3.this.b.start();
                Handler handler = new Handler(s3.this.b.getLooper());
                s3 s3Var = s3.this;
                s3Var.f1790e = (DisplayManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(s3Var.c, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "a464e5", new byte[]{116, 63, 86, 80, 86, 35, 123}), String.class, "com.byted.broadcast.lite")), DisplayManager.class, "com.byted.broadcast.lite");
                if (s3.this.f1790e != null) {
                    Display[] displays = s3.this.f1790e.getDisplays();
                    int length = displays.length;
                    if (length > 1) {
                        r3 a = r3.a();
                        String a2 = a.a(displays);
                        a.a(length);
                        a.a(true);
                        if (!TextUtils.isEmpty(a2)) {
                            a.a(a2);
                        }
                    }
                    s3 s3Var2 = s3.this;
                    s3Var2.f1791f = new q3(s3Var2.f1790e);
                    s3.this.f1790e.registerDisplayListener(s3.this.f1791f, handler);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private s3(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f1789d = false;
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        this.c = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context3, Application.class)) {
            Object obj = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
            this.c = ZeusTransformUtils.wrapperContext(obj == null ? this.c : obj, "com.byted.broadcast.lite");
        }
        this.b = new HandlerThread((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "7b5cd9", new byte[]{11, 83, 117, 37}), String.class, "com.byted.broadcast.lite"));
    }

    public static s3 a(Context context) {
        s3 s3Var;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        synchronized (s3.class) {
            if (a == null) {
                a = new s3(context2);
            }
            s3Var = a;
        }
        return s3Var;
    }

    private Application b() {
        try {
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "81a933", new byte[]{40, 61, 22, 95, 3, 45, 63, 94, 49, 121, 57, 125, 51, 78, 24, 45, 45, 25, 36, 112, 29, 59, 0, 72, 13, 32}), String.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getMethod((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "2ce2e7", new byte[]{32, 116, 4, 84, 95, 46, 37, 99, 36, 114, 47, 104, 21, 71, 78, 41, 62, 76}), String.class, "com.byted.broadcast.lite"), new Class[0]).invoke(null, null), Application.class, "com.byted.broadcast.lite");
        } catch (Throwable unused) {
            return null;
        }
    }

    public synchronized void a() {
        if (this.f1789d) {
            return;
        }
        this.f1789d = true;
        new Thread(new a()).start();
    }

    public void finalize() throws Throwable {
        DisplayManager displayManager;
        q3 q3Var;
        synchronized (this) {
            try {
                if (Build.VERSION.SDK_INT >= 17 && (displayManager = this.f1790e) != null && (q3Var = this.f1791f) != null) {
                    displayManager.unregisterDisplayListener(q3Var);
                }
            } catch (Throwable unused) {
            }
            HandlerThread handlerThread = this.b;
            if (handlerThread != null) {
                try {
                    if (Build.VERSION.SDK_INT >= 18) {
                        handlerThread.quitSafely();
                    } else {
                        handlerThread.quit();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        super.finalize();
    }
}
