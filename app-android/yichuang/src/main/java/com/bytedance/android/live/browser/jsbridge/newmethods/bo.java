package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: ToastMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class bo extends com.bytedance.ies.web.jsbridge2.f<a, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        Bitmap a2;
        if (TextUtils.isEmpty(aVar.f2950c)) {
            aVar.f2950c = "prompt";
        }
        if (TextUtils.equals("icon", aVar.f2950c)) {
            HashMap hashMap = new HashMap();
            hashMap.put(NotificationCompat.CATEGORY_STATUS, aVar.d);
            hashMap.put("text", aVar.f2948a);
            ((IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).centerIconToast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), hashMap);
            return null;
        }
        if (TextUtils.equals("prompt", aVar.f2950c)) {
            if (aVar.f2949b == 1) {
                com.bytedance.android.live.core.utils.au.a(aVar.f2948a);
                return null;
            }
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), aVar.f2948a);
            return null;
        }
        if (!TextUtils.equals("image", aVar.f2950c) || (a2 = a(aVar.e)) == null) {
            return null;
        }
        com.bytedance.android.uicomponent.c.b.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), aVar.f2948a, new BitmapDrawable(a2), 0, false);
        return null;
    }

    private Bitmap a(String str) {
        try {
            byte[] decode = Base64.decode(str.split(",")[1], 0);
            return BitmapFactory.decodeByteArray(decode, 0, decode.length);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToastMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("text")
        String f2948a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("position")
        int f2949b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("type")
        String f2950c;

        @SerializedName(NotificationCompat.CATEGORY_STATUS)
        String d;

        @SerializedName("image")
        String e;

        a() {
        }
    }
}
