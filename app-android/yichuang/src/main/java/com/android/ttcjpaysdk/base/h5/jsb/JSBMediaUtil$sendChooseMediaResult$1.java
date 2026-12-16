package com.android.ttcjpaysdk.base.h5.jsb;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.bytedance.sdk.bridge.a.b;
import com.bytedance.sdk.bridge.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JSBMediaUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class JSBMediaUtil$sendChooseMediaResult$1 extends m implements Function0<ab> {
    final /* synthetic */ d $bridgeContext;
    final /* synthetic */ File $file;
    final /* synthetic */ String $path;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSBMediaUtil$sendChooseMediaResult$1(String str, File file, d dVar) {
        super(0);
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        this.$path = str;
        this.$file = file;
        this.$bridgeContext = dVar2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m13invoke();
        return ab.a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m13invoke() {
        new Thread((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.base.h5.jsb.JSBMediaUtil$sendChooseMediaResult$1.1
            @Override // java.lang.Runnable
            public final void run() {
                String str;
                byte[] zoomAndCompress$default;
                Bitmap decodeFile = BitmapFactory.decodeFile(JSBMediaUtil$sendChooseMediaResult$1.this.$path);
                if (decodeFile == null || (zoomAndCompress$default = ImageCompressUtil.zoomAndCompress$default(ImageCompressUtil.INSTANCE, decodeFile, 0, 0, 6, null)) == null || (str = Base64.encodeToString(zoomAndCompress$default, 2)) == null) {
                    str = "";
                }
                if (decodeFile != null) {
                    decodeFile.recycle();
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(s.b(new n[]{t.a("media_type", "image"), t.a("size", Long.valueOf(JSBMediaUtil$sendChooseMediaResult$1.this.$file.length())), t.a("file_path", AES256Util.INSTANCE.encode(JSBMediaUtil$sendChooseMediaResult$1.this.$path)), t.a("meta_file", str)}), Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        n nVar = (n) ZeusTransformUtils.preCheckCast(it.next(), n.class, "com.byted.broadcast.lite");
                        jSONObject.put((String) ZeusTransformUtils.preCheckCast(nVar.c(), String.class, "com.byted.broadcast.lite"), nVar.d());
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                d dVar = JSBMediaUtil$sendChooseMediaResult$1.this.$bridgeContext;
                b a2 = b.a.a(jSONObject, "");
                a2.a(0);
                dVar.a(a2);
            }
        }, Runnable.class, "com.byted.broadcast.lite")).start();
    }
}
