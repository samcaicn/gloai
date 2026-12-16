package com.bytedance.android.annie.bridge.method;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.bridge.method.abs.AbsShowToastMethod;
import com.bytedance.android.annie.bridge.method.abs.ShowToastParamModel;
import com.bytedance.android.annie.view.toast.UIToastUtil;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import kotlin.Metadata;

/* compiled from: ShowToastMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0094\u0002J\b\u0010\n\u001a\u00020\u0006H\u0014J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/ShowToastMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/AbsShowToastMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/ShowToastParamModel;", "Lcom/google/gson/JsonObject;", "()V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "stringToBitmap", "Landroid/graphics/Bitmap;", "str", "", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.ae, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ShowToastMethod extends AbsShowToastMethod<ShowToastParamModel, JsonObject> {
    @Override // com.bytedance.android.annie.bridge.method.abs.AbsShowToastMethod
    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((ShowToastParamModel) ZeusTransformUtils.preCheckCast(obj, ShowToastParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(ShowToastParamModel showToastParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
        String f1045a;
        kotlin.jvm.internal.l.d(showToastParamModel, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(showToastParamModel.getF1045a(), CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            finishWithFailure();
            return;
        }
        if (showToastParamModel.getF1046b() != null && (!kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(r0, CharSequence.class, "com.byted.broadcast.lite")))) {
            String f1046b = showToastParamModel.getF1046b();
            if (f1046b == null) {
                kotlin.jvm.internal.l.a();
            }
            Bitmap a2 = a(f1046b);
            if (a2 != null && (f1045a = showToastParamModel.getF1045a()) != null) {
                UIToastUtil.f1920a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), f1045a, (Drawable) ZeusTransformUtils.preCheckCast(new BitmapDrawable(a2), Drawable.class, "com.byted.broadcast.lite"), 0, false);
            }
        } else {
            String f1045a2 = showToastParamModel.getF1045a();
            if (f1045a2 != null) {
                UIToastUtil.f1920a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), f1045a2, 0, false);
            }
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("code", (Number) ZeusTransformUtils.preCheckCast(1, Number.class, "com.byted.broadcast.lite"));
        jsonObject.addProperty(NotificationCompat.CATEGORY_MESSAGE, "SUCCESS");
        finishWithResult(jsonObject);
    }

    private final Bitmap a(String str) {
        try {
            Object[] array = ((Collection) ZeusTransformUtils.preCheckCast(new kotlin.e.k(",").c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), 0), Collection.class, "com.byted.broadcast.lite")).toArray(new String[0]);
            if (array != null) {
                byte[] decode = Base64.decode(((String[]) array)[1], 0);
                return BitmapFactory.decodeByteArray(decode, 0, decode.length);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (Exception unused) {
            return (Bitmap) ZeusTransformUtils.preCheckCast((Object) null, Bitmap.class, "com.byted.broadcast.lite");
        }
    }
}
