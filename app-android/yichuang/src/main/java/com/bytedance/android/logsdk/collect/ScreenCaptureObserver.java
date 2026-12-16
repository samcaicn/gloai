package com.bytedance.android.logsdk.collect;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.android.logsdk.collect.observer.LifecycleLogObserver;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.android.logsdk.format.a;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.ICustomToast;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: ScreenCaptureObserver.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/logsdk/collect/ScreenCaptureObserver;", "Landroid/database/ContentObserver;", "handler", "Landroid/os/Handler;", "(Landroid/os/Handler;)V", "TAG_SUFFIX", "", "imageNum", "", "weakReference", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "matchAddTime", "", "addTime", "", "matchPath", "filePath", "onChange", "", "selfChange", "onchange", "setContext", "context", "logsdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.logsdk.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ScreenCaptureObserver extends ContentObserver {
    private final String a;
    private WeakReference<Context> b;
    private int c;

    public ScreenCaptureObserver(Handler handler) {
        super(handler);
        this.a = "dump";
    }

    public final void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null) {
            this.b = new WeakReference<>(context2);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean selfChange) {
        super.onChange(selfChange);
        try {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LifecycleLogObserver.a.a(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                ITrackData iTrackData = (ITrackData) ZeusTransformUtils.preCheckCast(it.next(), ITrackData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (iTrackData != null) {
                    iTrackData.getEnvData();
                }
            }
            a.a(Spm.INSTANCE.a("a100.b6000").addArg("selfChange", Boolean.valueOf(selfChange)), this.a);
        } catch (Exception e) {
            Spm result = Spm.INSTANCE.a("a100.b1000").result(101);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            a.a(result.reason(message).addArg("tag", "ScreenCaptureObserver_onChange"), "crash");
        }
        a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f7, code lost:
    
        if (r6 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f9, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fa, code lost:
    
        com.bytedance.android.logsdk.format.a.a(r0.reason(r5).addArg("tag", "ScreenCaptureObserver_onChange"), "crash");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0153, code lost:
    
        if (r6 == null) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a() {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.logsdk.collect.ScreenCaptureObserver.a():void");
    }

    private final boolean a(long j) {
        return System.currentTimeMillis() - (j * ((long) 1000)) < ((long) ICustomToast.LENGTH_WITH_ICON);
    }

    private final boolean a(String str) {
        Locale locale = Locale.ROOT;
        l.b(locale, "Locale.ROOT");
        if (str == null) {
            throw new u("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = str.toLowerCase(locale);
        l.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        for (String str2 : ScreenCaptureHelper.b.a()) {
            if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(lowerCase, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
