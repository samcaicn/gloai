package com.bytedance.android.livesdk.floatview;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.service.PluginService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.u;

/* compiled from: VideoFloatWindowLiveProcessService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\"\u0010\u0018\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\fH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowLiveProcessService;", "Landroid/app/Service;", "()V", "mNotificationManager", "Landroid/app/NotificationManager;", "buildNotification", "Landroid/app/Notification;", "context", "Landroid/content/Context;", "getResString", "", "resId", "", "hideNotification", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "onDestroy", "onStartCommand", "flags", "startId", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoFloatWindowLiveProcessService extends PluginService {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String FOREGROUND_CHANNEL_ID = "VideoFloatWindowService.notification";
    public static final String TAG = "VideoFloatWindowService";
    private static boolean isStarted = false;
    private static boolean isStoped = false;
    private static final int notificationID = 1000;
    private NotificationManager mNotificationManager;

    public IBinder onBind(Intent intent) {
        kotlin.jvm.internal.l.d(intent, "intent");
        return null;
    }

    /* compiled from: VideoFloatWindowLiveProcessService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<ab> {
        public static final b a = new b();

        b() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            VideoFloatWindowManager.a.a().a();
        }
    }

    /* compiled from: VideoFloatWindowLiveProcessService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowLiveProcessService$Companion;", "", "()V", "FOREGROUND_CHANNEL_ID", "", "TAG", "isStarted", "", "isStoped", "notificationID", "", "stopService", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.VideoFloatWindowLiveProcessService$a, reason: from kotlin metadata */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void stopService() {
            VideoFloatWindowLiveProcessService.isStoped = true;
            if (VideoFloatWindowLiveProcessService.isStarted) {
                ZeusTransformUtils.stopService((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), new Intent((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (Class<?>) VideoFloatWindowLiveProcessService.class), "com.byted.broadcast.lite");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super/*android.app.Service*/.onCreate();
        Object systemService = getSystemService("notification");
        if (systemService == null) {
            throw new u("null cannot be cast to non-null type android.app.NotificationManager");
        }
        this.mNotificationManager = (NotificationManager) ZeusTransformUtils.preCheckCast(systemService, NotificationManager.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")) != null) {
            ay.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"), 7, (Object) null);
        }
        super/*android.app.Service*/.onStartCommand(intent, flags, startId);
        isStarted = true;
        if (!isStoped) {
            return 2;
        }
        INSTANCE.stopService();
        isStoped = false;
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        super/*android.app.Service*/.onDestroy();
        isStarted = false;
        isStoped = false;
        hideNotification();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConfigurationChanged(Configuration newConfig) {
        super/*android.app.Service*/.onConfigurationChanged(newConfig);
    }

    private final void hideNotification() {
        try {
            startForeground(notificationID, new NotificationCompat.Builder((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), FOREGROUND_CHANNEL_ID).build());
            stopForeground(true);
            NotificationManagerCompat.from((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite")).cancel(notificationID);
        } catch (Throwable th) {
            com.bytedance.android.live.core.b.a.e("VideoFloatWindowService", th.toString());
        }
    }

    private final Notification buildNotification(Context context) {
        NotificationCompat.Builder builder;
        int mapRes;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = this.mNotificationManager;
            if ((notificationManager != null ? notificationManager.getNotificationChannel(FOREGROUND_CHANNEL_ID) : null) == null) {
                NotificationChannel notificationChannel = new NotificationChannel(FOREGROUND_CHANNEL_ID, (CharSequence) ZeusTransformUtils.preCheckCast(getResString(ZeusTransformUtils.mapRes(R.string.ttlive_float_notifacation_name, "string", "ttlive_float_notifacation_name")), CharSequence.class, "com.byted.broadcast.lite"), 3);
                notificationChannel.enableVibration(false);
                notificationChannel.setSound(null, null);
                NotificationManager notificationManager2 = this.mNotificationManager;
                if (notificationManager2 != null) {
                    notificationManager2.createNotificationChannel(notificationChannel);
                }
            }
        }
        VideoFloatUtil videoFloatUtil = VideoFloatUtil.a;
        String packageName = context2 != null ? context2.getPackageName() : null;
        kotlin.jvm.internal.l.b(packageName, "context?.packageName");
        PendingIntent activity = PendingIntent.getActivity(context2, 0, videoFloatUtil.a(context2, packageName), 134217728);
        if (Build.VERSION.SDK_INT >= 26) {
            builder = new NotificationCompat.Builder(context2, FOREGROUND_CHANNEL_ID);
        } else {
            builder = new NotificationCompat.Builder(context2);
        }
        NotificationCompat.BigTextStyle bigTextStyle = new NotificationCompat.BigTextStyle();
        bigTextStyle.setBigContentTitle((CharSequence) ZeusTransformUtils.preCheckCast(getResString(ZeusTransformUtils.mapRes(R.string.ttlive_float_notifacation_title, "string", "ttlive_float_notifacation_title")), CharSequence.class, "com.byted.broadcast.lite"));
        bigTextStyle.bigText((CharSequence) ZeusTransformUtils.preCheckCast(getResString(ZeusTransformUtils.mapRes(R.string.ttlive_float_notifacation_text, "string", "ttlive_float_notifacation_text")), CharSequence.class, "com.byted.broadcast.lite"));
        NotificationCompat.Builder contentText = builder.setContentTitle((CharSequence) ZeusTransformUtils.preCheckCast(getResString(ZeusTransformUtils.mapRes(R.string.ttlive_float_notifacation_title, "string", "ttlive_float_notifacation_title")), CharSequence.class, "com.byted.broadcast.lite")).setContentText((CharSequence) ZeusTransformUtils.preCheckCast(getResString(ZeusTransformUtils.mapRes(R.string.ttlive_float_notifacation_text, "string", "ttlive_float_notifacation_text")), CharSequence.class, "com.byted.broadcast.lite"));
        if (com.bytedance.android.live.m.e.a(IHostContext.class) != null) {
            mapRes = ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appIcon();
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.drawable.ttlive_float_icon, "drawable", "ttlive_float_icon");
        }
        contentText.setSmallIcon(mapRes).setOngoing(true).setWhen(System.currentTimeMillis()).setContentIntent(activity).setCategory("service").setOnlyAlertOnce(true).setAutoCancel(true).setStyle((NotificationCompat.Style) ZeusTransformUtils.preCheckCast(bigTextStyle, NotificationCompat.Style.class, "com.byted.broadcast.lite")).setSound((Uri) null);
        if (Build.VERSION.SDK_INT >= 21) {
            builder.setVisibility(1);
        }
        return builder.build();
    }

    private final String getResString(int resId) {
        try {
            String string = getString(resId);
            kotlin.jvm.internal.l.b(string, "getString(resId)");
            return string;
        } catch (Resources.NotFoundException unused) {
            String string2 = ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).getString(resId);
            kotlin.jvm.internal.l.b(string2, "GlobalContext.getApplication().getString(resId)");
            return string2;
        }
    }
}
