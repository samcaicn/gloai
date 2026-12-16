package com.bytedance.android.logsdk.collect;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Build;
import android.provider.MediaStore;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ScreenCaptureObserver.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0011J\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0011R\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00108\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/logsdk/collect/ScreenCaptureHelper;", "", "()V", "KEYWORDS", "", "", "getKEYWORDS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "hasRegisterScreenObserver", "", "getHasRegisterScreenObserver", "()Z", "setHasRegisterScreenObserver", "(Z)V", "observers", "Ljava/util/WeakHashMap;", "Landroid/content/Context;", "Lcom/bytedance/android/logsdk/collect/OnScreenCaptureListener;", "screenCaptureObserver", "Lcom/bytedance/android/logsdk/collect/ScreenCaptureObserver;", "getScreenCaptureObserver", "()Lcom/bytedance/android/logsdk/collect/ScreenCaptureObserver;", "registerScreenCaptureObserver", "", "context", "unRegisterScreenCaptureObserver", "logsdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.logsdk.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ScreenCaptureHelper {
    private static boolean e;
    public static final ScreenCaptureHelper b = new ScreenCaptureHelper();
    private static final ScreenCaptureObserver c = new ScreenCaptureObserver(null);
    public static final WeakHashMap<Context, OnScreenCaptureListener> a = new WeakHashMap<>();
    private static final String[] d = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap"};

    private ScreenCaptureHelper() {
    }

    public final String[] a() {
        return d;
    }

    public final void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        if (e) {
            return;
        }
        ScreenCaptureObserver screenCaptureObserver = c;
        screenCaptureObserver.a(context2);
        try {
            Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(context3, "context.applicationContext");
            ZeusProviderTransform.registerContentObserver(context3.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Build.VERSION.SDK_INT > 28, (ContentObserver) ZeusTransformUtils.preCheckCast(screenCaptureObserver, ContentObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            e = true;
        } catch (Exception unused) {
        }
    }

    public final void b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        if (e) {
            e = false;
            ScreenCaptureObserver screenCaptureObserver = c;
            screenCaptureObserver.a((Context) null);
            try {
                Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.b(context3, "context.applicationContext");
                ZeusProviderTransform.unregisterContentObserver(context3.getContentResolver(), (ContentObserver) ZeusTransformUtils.preCheckCast(screenCaptureObserver, ContentObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Exception unused) {
            }
        }
    }
}
