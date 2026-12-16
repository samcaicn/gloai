package com.bytedance.android.annie.bridge.method;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.view.toast.UIToastUtil;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ToastMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ai extends com.bytedance.ies.web.jsbridge2.f<a, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        Bitmap a2;
        if (TextUtils.isEmpty(aVar.f1119c)) {
            aVar.f1119c = "prompt";
        }
        if (aVar.f.booleanValue()) {
            Toast makeText = Toast.makeText((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), aVar.f1117a, 0);
            if (aVar.f1118b == 1) {
                makeText.setGravity(17, 0, 0);
            } else {
                makeText.setGravity(48, 0, 0);
            }
            makeText.show();
            return null;
        }
        if (TextUtils.equals("icon", aVar.f1119c)) {
            UIToastUtil.f1920a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), aVar.f1117a, 0, false);
        } else if (TextUtils.equals("prompt", aVar.f1119c)) {
            if (aVar.f1118b == 1) {
                com.bytedance.android.annie.util.a.a(aVar.f1117a);
            } else {
                UIToastUtil.f1920a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), aVar.f1117a, 0, false);
            }
        } else if (TextUtils.equals("image", aVar.f1119c) && (a2 = a(aVar.e)) != null) {
            UIToastUtil.f1920a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), aVar.f1117a, new BitmapDrawable(a2), 0, false);
        }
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
        String f1117a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("position")
        int f1118b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("type")
        String f1119c;

        @SerializedName(NotificationCompat.CATEGORY_STATUS)
        String d;

        @SerializedName("image")
        String e;

        @SerializedName("useOriginalToast")
        Boolean f = false;

        a() {
        }
    }
}
