package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.ProgressDialog;
import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: ProgressDialogMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ay extends com.bytedance.ies.web.jsbridge2.e<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private ProgressDialog f2910a;

    /* renamed from: b, reason: collision with root package name */
    private Disposable f2911b;

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        String string = jSONObject.getString("type");
        JSONObject jSONObject2 = jSONObject.getJSONObject("args");
        string.hashCode();
        if (string.equals("show")) {
            ProgressDialog progressDialog = this.f2910a;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            ProgressDialog a2 = com.bytedance.android.livesdk.utils.bh.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), jSONObject2.getString("message"));
            this.f2910a = a2;
            a2.setCancelable(false);
            this.f2910a.show();
            this.f2911b = Single.timer(8L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.-$$Lambda$ay$htXZyiRj2pYSEKU5t-OSrrA_bJE
                public final void accept(Object obj) {
                    ay.this.a((Long) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.-$$Lambda$ay$GzTDjksgqFhLwDO0ulyLI178ehM
                public final void accept(Object obj) {
                    com.bytedance.android.live.core.b.a.b("ProgressDialogMethod", (Throwable) obj);
                }
            });
        } else if (string.equals("dismiss")) {
            Disposable disposable = this.f2911b;
            if (disposable != null) {
                disposable.dispose();
            }
            ProgressDialog progressDialog2 = this.f2910a;
            if (progressDialog2 != null) {
                progressDialog2.dismiss();
            }
            this.f2911b = null;
            this.f2910a = null;
        }
        finishWithSuccess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        ProgressDialog progressDialog = this.f2910a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    public void onTerminate() {
        Disposable disposable = this.f2911b;
        if (disposable != null) {
            disposable.dispose();
        }
        ProgressDialog progressDialog = this.f2910a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
