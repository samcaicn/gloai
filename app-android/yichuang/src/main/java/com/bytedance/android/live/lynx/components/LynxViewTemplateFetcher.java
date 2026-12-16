package com.bytedance.android.live.lynx.components;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.live.lynx.monitor.hostmonitor.HostLynxMonitorHelper;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.lynx.tasm.component.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LynxViewTemplateFetcher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u001c\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/lynx/components/LynxViewTemplateFetcher;", "Lcom/lynx/tasm/component/DynamicComponentFetcher;", "()V", "downloadTemplate", "", "templateUrl", "", "handler", "Lcom/lynx/tasm/component/DynamicComponentFetcher$LoadedHandler;", "loadDynamicComponent", IHostAction.BUNDLE_URL, "reportDynamicDownloadError", "toByteArray", "", "bufferedInputStream", "Ljava/io/BufferedInputStream;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.components.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LynxViewTemplateFetcher implements com.lynx.tasm.component.a {
    public void a(String str, a.a aVar) {
        ab abVar;
        InputStream data;
        a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite");
        if (str != null) {
            WebResourceResponse a2 = com.bytedance.android.livesdk.r.b.a.a((WebView) null, str);
            byte[] a3 = (a2 == null || (data = a2.getData()) == null) ? null : kotlin.io.b.a(data);
            if (a3 == null) {
                b(str, aVar2);
                abVar = ab.a;
            } else if (aVar2 != null) {
                aVar2.a(a3, (Throwable) null);
                abVar = ab.a;
            } else {
                abVar = null;
            }
            if (abVar != null) {
                return;
            }
        }
        if (aVar2 != null) {
            aVar2.a((byte[]) null, (Throwable) ZeusTransformUtils.preCheckCast(new Exception("Url is null"), Throwable.class, "com.byted.broadcast.lite"));
            ab abVar2 = ab.a;
        }
    }

    private final void b(String str, a.a aVar) {
        ((TemplateApi) ZeusTransformUtils.preCheckCast(RetrofitUtils.createOkRetrofit(str, (List) null, (Converter.Factory) null, (CallAdapter.Factory) null).create(TemplateApi.class), TemplateApi.class, "com.byted.broadcast.lite")).getTemplate(str).enqueue((Callback) ZeusTransformUtils.preCheckCast(new a(this, (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite"), str), Callback.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LynxViewTemplateFetcher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J&\u0010\t\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/lynx/components/LynxViewTemplateFetcher$downloadTemplate$1", "Lcom/bytedance/retrofit2/Callback;", "Lcom/bytedance/retrofit2/mime/TypedInput;", "onFailure", "", "call", "Lcom/bytedance/retrofit2/Call;", "t", "", "onResponse", "response", "Lcom/bytedance/retrofit2/SsResponse;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.components.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Callback<TypedInput> {
        final /* synthetic */ LynxViewTemplateFetcher a;
        final /* synthetic */ a.a b;
        final /* synthetic */ String c;

        a(LynxViewTemplateFetcher lynxViewTemplateFetcher, a.a aVar, String str) {
            a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite");
            this.a = lynxViewTemplateFetcher;
            this.b = aVar2;
            this.c = str;
        }

        public void onFailure(Call<TypedInput> call, Throwable t) {
            l.d(t, "t");
            a.a aVar = this.b;
            if (aVar != null) {
                aVar.a((byte[]) null, t);
            }
            this.a.a(this.c);
        }

        public void onResponse(Call<TypedInput> call, SsResponse<TypedInput> response) {
            l.d(response, "response");
            byte[] a = this.a.a(new BufferedInputStream(((TypedInput) ZeusTransformUtils.preCheckCast(response.body(), TypedInput.class, "com.byted.broadcast.lite")).in()));
            a.a aVar = this.b;
            if (aVar != null) {
                aVar.a(a, (Throwable) null);
            }
        }
    }

    public final byte[] a(BufferedInputStream bufferedInputStream) {
        l.d(bufferedInputStream, "bufferedInputStream");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                byte[] bArr = new byte[4096];
                int read = bufferedInputStream.read(bArr);
                while (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                    read = bufferedInputStream.read(bArr);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                l.b(byteArray, "out.toByteArray()");
                return byteArray;
            } catch (Exception e) {
                e.printStackTrace();
                bufferedInputStream.close();
                byteArrayOutputStream.close();
                return new byte[0];
            }
        } finally {
            bufferedInputStream.close();
            byteArrayOutputStream.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("path", str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("virtual_aid", "88888");
        HostLynxMonitorHelper.a.a().a(null, "lynx_dynamic_fetch_error", str, null, null, jSONObject, jSONObject2, false);
    }
}
