package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.content.Context;
import android.content.DialogInterface;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.livesdk.widget.j;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TransformWidgetOperationMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class bp extends com.bytedance.ies.web.jsbridge2.e<a, Object> {

    /* renamed from: a, reason: collision with root package name */
    @Inject
    IJsBridgeService f2951a;

    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public bp() {
        BrowserServiceImpl.INSTANCE.a().d().a(this);
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.q.m(aVar.f2952a));
        if (aVar.f2952a == 4) {
            a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TransformWidgetOperationMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @SerializedName("type")
        int f2952a;

        /* renamed from: b, reason: collision with root package name */
        @SerializedName("card_id")
        String f2953b;

        /* renamed from: c, reason: collision with root package name */
        @SerializedName("room_id")
        String f2954c;

        a() {
        }
    }

    private void a(Context context) {
        new j.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), 4).b(ZeusTransformUtils.mapRes(R.string.ttlive_sure_to_remove, "string", "ttlive_sure_to_remove")).c(ZeusTransformUtils.mapRes(R.string.ttlive_not_show_after_remove, "string", "ttlive_not_show_after_remove")).a(0, com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_remove, "string", "ttlive_remove")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.-$$Lambda$bp$rjOa3d5K-7keoLQz4N6-3AhO4IM
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                bp.this.b(dialogInterface, i);
            }
        }).a(1, com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_text_cancel, "string", "ttlive_text_cancel")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.-$$Lambda$bp$RtL9X94VMWweAg0khlqJDOEq_i0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                bp.this.a(dialogInterface, i);
            }
        }).a().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        a(1);
        dialogInterface2.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        a(0);
        dialogInterface2.dismiss();
    }

    private void a(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("action_type", Integer.valueOf(i));
            this.f2951a.a("H5_commercialComponentAlertAction", (String) jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
