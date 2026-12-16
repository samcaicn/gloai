package com.bytedance.android.livesdk.utils.ntp;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;

/* compiled from: LiveNtpUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static volatile a a;
    private b b;
    private Disposable c;

    private a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str = (String) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_NTP_SERVER_URL.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.b = b.a(context2, str, 500L);
        this.c = com.bytedance.android.livesdk.utils.c.b.a(60L, TimeUnit.MINUTES).take(2147483647L).subscribeOn(Schedulers.computation()).map(new Function() { // from class: com.bytedance.android.livesdk.utils.ntp.-$$Lambda$a$wmTD8JrwvT3saz-a_yYP4VEB-w0
            public final Object apply(Object obj) {
                Boolean a2;
                a2 = a.a((Long) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.utils.ntp.-$$Lambda$a$GMlU1sSA_2ifo-A5PPcD9yDNkc8
            public final void accept(Object obj) {
                a.a((Boolean) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.utils.ntp.-$$Lambda$a$KtsxXNaYPnS2T9Dtfj5V3Z1pAL4
            public final void accept(Object obj) {
                a.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(Long l) throws Exception {
        if (a != null && a.b != null) {
            return Boolean.valueOf(a.b.a());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Boolean bool) throws Exception {
        com.bytedance.android.live.core.b.a.c("LiveNtpUtil", "NTP time update result: " + bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        com.bytedance.android.live.core.b.a.a(6, "LiveNtpUtil", th.getStackTrace());
    }

    public static void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a(context2);
                }
            }
        }
    }

    public static long a() {
        if (a == null || a.b == null || !a.b.b()) {
            return br.a();
        }
        return a.b.d();
    }
}
