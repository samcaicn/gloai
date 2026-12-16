package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.content.Context;
import android.widget.Toast;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.jsbridge.base.AbsOpenGalleryMethod;
import com.bytedance.android.live.browser.jsbridge.base.OpenGalleryParamModel;
import com.bytedance.android.livesdk.widget.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: OpenGalleryMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class as extends AbsOpenGalleryMethod<OpenGalleryParamModel, Object> {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.android.livesdk.widget.d f2895a;

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((OpenGalleryParamModel) ZeusTransformUtils.preCheckCast(obj, OpenGalleryParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(OpenGalleryParamModel openGalleryParamModel, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        List<String> a2 = openGalleryParamModel.a();
        Integer f = openGalleryParamModel.getF();
        if (f == null) {
            a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), new IllegalArgumentException());
            return;
        }
        int intValue = f.intValue();
        if (intValue >= a2.size()) {
            a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), new IndexOutOfBoundsException());
            return;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(a2.get(intValue), String.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.widget.d dVar = new com.bytedance.android.livesdk.widget.d((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.f2895a = dVar;
        dVar.a(str, new d.a() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.as.1
            public void a() {
                as.this.finishWithSuccess();
            }

            public void b() {
                as.this.finishWithFailure();
            }
        });
        this.f2895a.show();
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.AbsOpenGalleryMethod
    public void onTerminate() {
        com.bytedance.android.livesdk.widget.d dVar = this.f2895a;
        if (dVar == null) {
            return;
        }
        dVar.dismiss();
        this.f2895a = null;
    }

    private void a(Context context, Throwable th) {
        Toast makeText = Toast.makeText((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_preview_image_load_failed, "string", "ttlive_preview_image_load_failed"), 0);
        makeText.setGravity(17, 0, 0);
        makeText.show();
        finishWithFailure(th);
    }
}
