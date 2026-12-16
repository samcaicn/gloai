package com.bytedance.android.live.saas.middleware.fresco;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.facebook.common.internal.k;
import com.facebook.drawee.backends.pipeline.c;
import com.facebook.imagepipeline.c.q;
import com.facebook.imagepipeline.core.i;
import com.facebook.imagepipeline.e.d;
import com.facebook.imagepipeline.memory.ad;
import com.facebook.imagepipeline.memory.ae;
import com.facebook.soloader.p;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: FrescoInit2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/fresco/FrescoInit2B;", "", "()V", "initFresco", "", "applicationContext", "Landroid/app/Application;", "params", "Lcom/bytedance/android/live/saas/middleware/fresco/FrescoConfig;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FrescoInit2B {
    public static final FrescoInit2B INSTANCE = new FrescoInit2B();

    private FrescoInit2B() {
    }

    @JvmStatic
    public static final void initFresco(Application applicationContext, FrescoConfig params) {
        final Application application = (Application) ZeusTransformUtils.wrapperContextForParams(applicationContext, Application.class, "com.byted.broadcast.lite");
        l.d(application, "applicationContext");
        l.d(params, "params");
        c.a((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite"), i.a((Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite")).a((Set) ZeusTransformUtils.preCheckCast(new HashSet(), Set.class, "com.byted.broadcast.lite")).a((k) ZeusTransformUtils.preCheckCast(new k<q>(application) { // from class: com.bytedance.android.live.saas.middleware.fresco.FrescoInit2B$initFresco$config$1
            final /* synthetic */ Application $applicationContext;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$applicationContext = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
            }

            /* renamed from: get, reason: merged with bridge method [inline-methods] */
            public final q m33get() {
                return DefaultConfig2B.INSTANCE.getMemoryCache(this.$applicationContext);
            }
        }, k.class, "com.byted.broadcast.lite")).a(true).a(new ae(ad.l().a())).a(d.c().a()).a().a(true).b());
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(params.getNativeDir(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        try {
            p.a((com.facebook.soloader.q) ZeusTransformUtils.preCheckCast(new com.facebook.soloader.d(new File(params.getNativeDir()), 2), com.facebook.soloader.q.class, "com.byted.broadcast.lite"));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
