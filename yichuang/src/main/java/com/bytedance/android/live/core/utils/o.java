package com.bytedance.android.live.core.utils;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.uikit.dialog.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ExceptionUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class o {
    public static void a(Context context, Throwable th) {
        b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), th, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_ss_error_unknown, "string", "ttlive_core_ss_error_unknown")));
    }

    public static void a(Context context, Throwable th, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (i <= 0) {
            i = ZeusTransformUtils.mapRes(R.string.ttlive_core_ss_error_unknown, "string", "ttlive_core_ss_error_unknown");
        }
        b(context2, th, an.a(i));
    }

    public static void b(Context context, Throwable th) {
        b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), th, 0);
    }

    public static void b(Context context, Throwable th, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (i <= 0) {
            i = ZeusTransformUtils.mapRes(R.string.ttlive_core_ss_error_unknown, "string", "ttlive_core_ss_error_unknown");
        }
        a(context2, th, an.a(i));
    }

    public static void a(Context context, Throwable th, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class) && ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() != 20006) {
            String c2 = ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c();
            String d = ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).d();
            if (((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).f()) {
                return;
            }
            if (!TextUtils.isEmpty(d)) {
                a(context2, d, ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_core_i_have_known, "string", "ttlive_core_i_have_known")));
                return;
            } else if (!TextUtils.isEmpty(c2)) {
                com.bytedance.android.live.uikit.c.a.a(context2, c2);
                return;
            } else {
                au.a(str);
                return;
            }
        }
        au.a(str);
    }

    public static void b(Context context, Throwable th, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (th == null || context2 == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            String c2 = ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c();
            String d = ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).d();
            if (((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).f()) {
                return;
            }
            if (!TextUtils.isEmpty(d)) {
                a(context2, d, ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_core_i_have_known, "string", "ttlive_core_i_have_known")));
                return;
            } else if (!TextUtils.isEmpty(c2)) {
                com.bytedance.android.live.uikit.c.a.a(context2, c2);
                return;
            } else {
                com.bytedance.android.live.uikit.c.a.a(context2, str);
                return;
            }
        }
        com.bytedance.android.live.uikit.c.a.a(context2, str);
    }

    public static void a(Context context, String str, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return;
        }
        b.a aVar = new b.a(context2);
        aVar.a(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_core_tip, "string", "ttlive_core_tip")));
        aVar.b(str);
        aVar.a(str2, (DialogInterface.OnClickListener) null);
        aVar.a().show();
    }

    public static void a(int i, RequestError requestError, Extra extra, String str) throws Exception {
        a(i, requestError, GsonHelper.get().toJson(extra), str);
    }

    public static void a(int i, RequestError requestError, String str, String str2) throws Exception {
        if (requestError == null) {
            requestError = new RequestError();
            requestError.prompts = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_ss_error_unknown, "string", "ttlive_core_ss_error_unknown"));
        }
        throw new com.bytedance.android.live.core.d.a(i, requestError.url, str2).a(requestError.message).b(requestError.prompts).c(requestError.alert).a(requestError.isBlockNotice()).d(str);
    }

    public static boolean a(Exception exc) {
        return ZeusTransformUtils.instanceOf(exc, com.bytedance.android.live.base.c_.b.class) && a((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(exc, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite"));
    }

    public static boolean a(com.bytedance.android.live.base.c_.b bVar) {
        return bVar.b() == 20047;
    }
}
