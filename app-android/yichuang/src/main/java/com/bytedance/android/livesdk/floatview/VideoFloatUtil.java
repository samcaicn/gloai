package com.bytedance.android.livesdk.floatview;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: VideoFloatUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatUtil;", "", "()V", "getAppOpenIntentByPackageName", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "packageName", "", "getPackageContext", "moveLastTaskToFront", "", "openPackage", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.floatview.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoFloatUtil {
    public static final VideoFloatUtil a = new VideoFloatUtil();

    private VideoFloatUtil() {
    }

    public final Intent a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(str, "packageName");
        return com.bytedance.android.live.core.utils.a.b.a(context2, str);
    }

    public final Context b(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(str, "packageName");
        Context context3 = (Context) ZeusTransformUtils.preCheckCast((Object) null, Context.class, "com.byted.broadcast.lite");
        if (kotlin.jvm.internal.l.a(context2.getPackageName(), str)) {
            return context2;
        }
        try {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.createPackageContext(str, 3), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return context3;
        }
    }

    public final boolean c(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(str, "packageName");
        if (!com.bytedance.android.livesdk.floatwindow.h.d(context2)) {
            new j.a(context2, 4).b(ZeusTransformUtils.mapRes(R.string.ttlive_verify_label, "string", "ttlive_verify_label")).c(ZeusTransformUtils.mapRes(R.string.ttlive_float_tip_content, "string", "ttlive_float_tip_content")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(a.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).c(true);
            return false;
        }
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b(context2, str), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        Intent a2 = a(context2, str);
        if (context3 == null || a2 == null) {
            return false;
        }
        ZeusTransformUtils.startActivity(context3, a2, "com.byted.broadcast.lite");
        return true;
    }

    /* compiled from: VideoFloatUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements DialogInterface.OnClickListener {
        public static final a a = new a();

        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        }
    }
}
