package com.android.ttcjpaysdk.base.network.okhttp;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayHSHttpService {
    public static RequestBuilder newHttpRequest() {
        return new RequestBuilder();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class RequestBuilder {
        private Map<String, String> mData;
        private Map<String, String> mGetParams;
        private Map<String, String> mHeaderParams;
        private boolean mIsBatchRun = false;
        private JSONObject mJsonData;
        private CJPayHSINetCallback mResponse;
        private String mUrl;

        public RequestBuilder setUrl(String str) {
            this.mUrl = str;
            return this;
        }

        public RequestBuilder batchRun(boolean z) {
            this.mIsBatchRun = z;
            return this;
        }

        public RequestBuilder setResponse(CJPayHSINetCallback cJPayHSINetCallback) {
            this.mResponse = cJPayHSINetCallback;
            return this;
        }

        public RequestBuilder setData(Map<String, String> map) {
            this.mData = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            return this;
        }

        public RequestBuilder setJsonData(JSONObject jSONObject) {
            this.mJsonData = jSONObject;
            return this;
        }

        public RequestBuilder setHeaderParams(Map<String, String> map) {
            this.mHeaderParams = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            return this;
        }

        public RequestBuilder setGetParams(Map<String, String> map) {
            this.mGetParams = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            return this;
        }

        public CJPayHSINetRequest buildRequest(String str, Map<String, String> map, CJPayHSINetCallback cJPayHSINetCallback, Map<String, String> map2) {
            Map<String, String> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            Map<String, String> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
            CJPayHSINetRequest createRequest = createRequest();
            createRequest.setUrl(str);
            createRequest.setData(map3);
            createRequest.setResponse(cJPayHSINetCallback);
            createRequest.setHeaderParams(map4);
            return createRequest;
        }

        public CJPayHSINetRequest buildRequest(String str, JSONObject jSONObject, CJPayHSINetCallback cJPayHSINetCallback, Map<String, String> map) {
            Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            CJPayHSINetRequest createRequest = createRequest();
            createRequest.setUrl(str);
            createRequest.setJSONData(jSONObject);
            createRequest.setResponse(cJPayHSINetCallback);
            createRequest.setHeaderParams(map2);
            return createRequest;
        }

        public CJPayHSINetRequest createRequest() {
            return new CJPayHSHttpRequest();
        }

        public CJPayHSINetRequest build() {
            JSONObject jSONObject = this.mJsonData;
            if (jSONObject != null) {
                return buildRequest(this.mUrl, jSONObject, this.mResponse, this.mHeaderParams);
            }
            return buildRequest(this.mUrl, this.mData, this.mResponse, this.mHeaderParams);
        }

        public CJPayHSINetRequest buildGetRequest() {
            CJPayHSINetRequest createRequest = createRequest();
            createRequest.setUrl(this.mUrl);
            createRequest.setGetParams(this.mGetParams);
            createRequest.setResponse(this.mResponse);
            createRequest.setHeaderParams(this.mHeaderParams);
            return createRequest;
        }
    }
}
