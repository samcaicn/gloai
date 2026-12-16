package com.bytedance.android.openlive.utils;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.google.gson.GsonBuilder;
import com.lynx.tasm.provider.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxTemplateProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J&\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/openlive/utils/LynxTemplateProvider;", "Lcom/lynx/tasm/provider/AbsTemplateProvider;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "loadTemplate", "", "url", "", "callback", "Lcom/lynx/tasm/provider/AbsTemplateProvider$Callback;", "loadTemplateFromUrl", "needCallback", "", "toByteArray", "", "bufferedInputStream", "Ljava/io/BufferedInputStream;", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxTemplateProvider extends a {
    private final Context context;

    public final void loadTemplateFromUrl(String str) {
        loadTemplateFromUrl$default(this, str, null, false, 6, null);
    }

    public final void loadTemplateFromUrl(String str, a.a aVar) {
        loadTemplateFromUrl$default(this, str, (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 4, null);
    }

    public LynxTemplateProvider(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        this.context = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Context getContext() {
        return this.context;
    }

    public void loadTemplate(String str, a.a aVar) {
        a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "url");
        loadTemplateFromUrl$default(this, str, aVar2, false, 4, null);
    }

    public final byte[] toByteArray(BufferedInputStream bufferedInputStream) {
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

    public static /* synthetic */ void loadTemplateFromUrl$default(LynxTemplateProvider lynxTemplateProvider, String str, a.a aVar, boolean z, int i, Object obj) {
        a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            aVar2 = (a.a) ZeusTransformUtils.preCheckCast((Object) null, a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if ((i & 4) != 0) {
            z = true;
        }
        lynxTemplateProvider.loadTemplateFromUrl(str, aVar2, z);
    }

    public final void loadTemplateFromUrl(String str, a.a aVar, final boolean z) {
        final a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "url");
        ((TemplateApi) ZeusTransformUtils.preCheckCast(RetrofitUtils.createOkRetrofit(str, null, (Converter.Factory) ZeusTransformUtils.preCheckCast(GsonConverterFactory.create(new GsonBuilder().setLenient().create()), Converter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null).create(TemplateApi.class), TemplateApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTemplate(str).enqueue((Callback) ZeusTransformUtils.preCheckCast(new Callback<TypedInput>(this, z, aVar2) { // from class: com.bytedance.android.openlive.utils.LynxTemplateProvider$loadTemplateFromUrl$1
            final /* synthetic */ a.a $callback;
            final /* synthetic */ boolean $needCallback;
            final /* synthetic */ LynxTemplateProvider this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                a.a aVar3 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar2, a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.$callback = aVar3;
            }

            @Override // com.bytedance.retrofit2.Callback
            public void onFailure(Call<TypedInput> call, Throwable t) {
                a.a aVar3;
                l.d(t, "t");
                if (!this.$needCallback || (aVar3 = this.$callback) == null) {
                    return;
                }
                aVar3.a(t.getMessage());
            }

            @Override // com.bytedance.retrofit2.Callback
            public void onResponse(Call<TypedInput> call, SsResponse<TypedInput> response) {
                a.a aVar3;
                l.d(response, "response");
                byte[] byteArray = this.this$0.toByteArray(new BufferedInputStream(((TypedInput) ZeusTransformUtils.preCheckCast(response.body(), TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).in()));
                if (!this.$needCallback || (aVar3 = this.$callback) == null) {
                    return;
                }
                aVar3.a(byteArray);
            }
        }, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
