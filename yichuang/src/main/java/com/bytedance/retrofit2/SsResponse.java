package com.bytedance.retrofit2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedInput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SsResponse<T> {
    private final T body;
    private final TypedInput errorBody;
    private final Response rawResponse;
    private RetrofitMetrics retrofitMetrics;

    public static <T> SsResponse<T> success(T t, Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (!response.isSuccessful()) {
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        return new SsResponse<>(response, t, null);
    }

    public static <T> SsResponse<T> error(TypedInput typedInput, Response response) {
        TypedInput typedInput2 = (TypedInput) ZeusTransformUtils.wrapperContextForParams(typedInput, TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Objects.requireNonNull(typedInput2, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new SsResponse<>(response, null, typedInput2);
    }

    private SsResponse(Response response, T t, TypedInput typedInput) {
        TypedInput typedInput2 = (TypedInput) ZeusTransformUtils.wrapperContextForParams(typedInput, TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.rawResponse = response;
        this.body = t;
        this.errorBody = typedInput2;
    }

    public RetrofitMetrics getRetrofitMetrics() {
        return this.retrofitMetrics;
    }

    public void setRetrofitMetrics(RetrofitMetrics retrofitMetrics) {
        this.retrofitMetrics = retrofitMetrics;
    }

    public Response raw() {
        return this.rawResponse;
    }

    public int code() {
        return this.rawResponse.getStatus();
    }

    public List<Header> headers() {
        return this.rawResponse.getHeaders();
    }

    public boolean isSuccessful() {
        return this.rawResponse.isSuccessful();
    }

    public T body() {
        return this.body;
    }

    public TypedInput errorBody() {
        return this.errorBody;
    }
}
