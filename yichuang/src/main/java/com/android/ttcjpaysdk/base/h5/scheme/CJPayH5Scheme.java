package com.android.ttcjpaysdk.base.h5.scheme;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.android.ttcjpaysdk.base.h5.CJPayH5Activity;
import com.android.ttcjpaysdk.base.h5.bean.CJWebviewInfoBean;
import com.android.ttcjpaysdk.base.h5.view.CJSchemeView;
import com.android.ttcjpaysdk.base.service.bean.H5ParamBuilder;
import com.android.ttcjpaysdk.base.statusbar.CJPayImmersedStatusBarUtils;
import com.android.ttcjpaysdk.base.utils.CJPayActivityUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayH5Scheme {
    private int callbackId = -1;
    private CJSchemeView cjSchemeView;
    private CJWebviewInfoBean cjWebviewInfoBean;
    private JSONObject hostInfo;
    private boolean isFromBanner;
    private Map<String, String> schemeParams;
    private String schemeStringUri;
    private Context srcContext;

    public void setCjWebviewInfoBean(CJWebviewInfoBean cJWebviewInfoBean) {
        this.cjWebviewInfoBean = cJWebviewInfoBean;
    }

    public void setHostInfo(JSONObject jSONObject) {
        this.hostInfo = jSONObject;
    }

    public void setCallbackId(int i) {
        this.callbackId = i;
    }

    public void setCjSchemeView(CJSchemeView cJSchemeView) {
        this.cjSchemeView = (CJSchemeView) ZeusTransformUtils.wrapperContextForParams(cJSchemeView, CJSchemeView.class, "com.byted.broadcast.lite");
    }

    public void setSrcContext(Context context) {
        this.srcContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public void setSchemeStringUri(String str) {
        this.schemeStringUri = str;
    }

    public void setSchemeParams(Map<String, String> map) {
        this.schemeParams = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public void setFromBanner(boolean z) {
        this.isFromBanner = z;
    }

    private void handleContextNotActivity(Context context, Intent intent) {
        if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), Activity.class)) {
            return;
        }
        intent.setFlags(268435456);
    }

    public void openH5ByScheme() {
        CJWebviewInfoBean cJWebviewInfoBean;
        if (!TextUtils.isEmpty(this.schemeStringUri)) {
            cJWebviewInfoBean = new CJWebviewInfoBean(Uri.parse(this.schemeStringUri), this.schemeParams);
        } else {
            cJWebviewInfoBean = this.cjWebviewInfoBean;
            if (cJWebviewInfoBean == null) {
                return;
            }
        }
        if (cJWebviewInfoBean.isModalView()) {
            cJWebviewInfoBean.url = appendParamsForModalWV(this.srcContext, cJWebviewInfoBean.url, cJWebviewInfoBean.fullPage);
        }
        cJWebviewInfoBean.isFromBanner = this.isFromBanner;
        cJWebviewInfoBean.callbackId = this.callbackId;
        Intent intent = CJPayH5Activity.getIntent(new H5ParamBuilder().setCallbackId(this.callbackId).setContext(this.srcContext).setUrl(cJWebviewInfoBean.url).setHostInfo(this.hostInfo).setHostBackUrl(cJWebviewInfoBean.hostBackUrl));
        intent.putExtra("webviewInfo", cJWebviewInfoBean);
        intent.putExtra("isScheme", true);
        if (!ZeusTransformUtils.instanceOf(this.srcContext, Activity.class)) {
            intent.setFlags(268435456);
        }
        handleContextNotActivity(this.srcContext, intent);
        ZeusTransformUtils.startActivity(this.srcContext, intent, "com.byted.broadcast.lite");
        if (cJWebviewInfoBean.isModalView()) {
            if (cJWebviewInfoBean.enableAnimation == 1 && ZeusTransformUtils.instanceOf(this.srcContext, Activity.class)) {
                int i = cJWebviewInfoBean.fullPage;
                if (i != 0) {
                    if (i == 1) {
                        CJPayActivityUtils.executeActivityAddOrRemoveAnimation((Activity) ZeusTransformUtils.preCheckCast(this.srcContext, Activity.class, "com.byted.broadcast.lite"));
                        return;
                    } else if (i != 2) {
                        return;
                    }
                }
                CJPayActivityUtils.executeActivityFadeInOrOutAnimation((Activity) ZeusTransformUtils.preCheckCast(this.srcContext, Activity.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(this.srcContext, Activity.class)) {
            CJPayActivityUtils.executeActivityAddOrRemoveAnimation((Activity) ZeusTransformUtils.preCheckCast(this.srcContext, Activity.class, "com.byted.broadcast.lite"));
        }
    }

    public boolean handleScheme(Intent intent) {
        if (intent != null && intent.getBooleanExtra("isScheme", false)) {
            CJWebviewInfoBean cJWebviewInfoBean = (CJWebviewInfoBean) ZeusTransformUtils.preCheckCast(intent.getSerializableExtra("webviewInfo"), CJWebviewInfoBean.class, "com.byted.broadcast.lite");
            if (this.cjSchemeView != null) {
                if (cJWebviewInfoBean.isModalView()) {
                    this.cjSchemeView.updateModalViewH5(cJWebviewInfoBean);
                } else {
                    this.cjSchemeView.updateNormalViewH5(cJWebviewInfoBean);
                }
            }
        }
        return false;
    }

    private String appendParamsForModalWV(Context context, String str, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder(str);
        if (!TextUtils.isEmpty(str)) {
            Set<String> queryParameterNames = Uri.parse(str).getQueryParameterNames();
            if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                if (!queryParameterNames.contains("fullpage")) {
                    sb.append(!str.contains("?") ? "?fullpage=" : "&fullpage=");
                    sb.append(i);
                }
                if (!queryParameterNames.contains("device_info")) {
                    sb.append("&device_info=");
                    sb.append(getStatusHeightWithJson(context2));
                }
            } else {
                sb = appendCommonParamsToUrl(context2, str, i);
            }
        }
        return sb.toString();
    }

    private String getStatusHeightWithJson(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("statusbar_height", (int) (CJPayImmersedStatusBarUtils.getStatusBarHeight(context2) / ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDisplayMetrics().density));
            return getSafeUrlBase64(Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private StringBuilder appendCommonParamsToUrl(Context context, String str, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder(str);
        sb.append(!str.contains("?") ? "?fullpage=" : "&fullpage=");
        sb.append(i);
        sb.append("&device_info=");
        sb.append(getStatusHeightWithJson(context2));
        return sb;
    }

    private String getSafeUrlBase64(String str) {
        return !TextUtils.isEmpty(str) ? str.replace('+', '-').replace('/', '_').replaceAll("=", "") : str;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class Builder {
        private int callbackId;
        private CJSchemeView cjSchemeView;
        private JSONObject hostInfo;
        private boolean isFromBanner;
        private Map<String, String> schemeParams;
        private String schemeStringUri;
        private Context srcContext;
        private CJWebviewInfoBean webviewInfoBean;

        public CJPayH5Scheme create() {
            CJPayH5Scheme cJPayH5Scheme = new CJPayH5Scheme();
            CJSchemeView cJSchemeView = this.cjSchemeView;
            if (cJSchemeView != null) {
                cJPayH5Scheme.setCjSchemeView(cJSchemeView);
            }
            Context context = this.srcContext;
            if (context != null) {
                cJPayH5Scheme.setSrcContext(context);
            }
            String str = this.schemeStringUri;
            if (str != null) {
                cJPayH5Scheme.setSchemeStringUri(str);
            }
            Map<String, String> map = this.schemeParams;
            if (map != null) {
                cJPayH5Scheme.setSchemeParams(map);
            }
            CJWebviewInfoBean cJWebviewInfoBean = this.webviewInfoBean;
            if (cJWebviewInfoBean != null) {
                cJPayH5Scheme.setCjWebviewInfoBean(cJWebviewInfoBean);
            }
            JSONObject jSONObject = this.hostInfo;
            if (jSONObject != null) {
                cJPayH5Scheme.setHostInfo(jSONObject);
            }
            int i = this.callbackId;
            if (i != -1) {
                cJPayH5Scheme.setCallbackId(i);
            }
            cJPayH5Scheme.setFromBanner(this.isFromBanner);
            return cJPayH5Scheme;
        }

        public Builder setWebviewInfoBean(CJWebviewInfoBean cJWebviewInfoBean) {
            this.webviewInfoBean = cJWebviewInfoBean;
            return this;
        }

        public Builder setSchemeView(CJSchemeView cJSchemeView) {
            this.cjSchemeView = (CJSchemeView) ZeusTransformUtils.wrapperContextForParams(cJSchemeView, CJSchemeView.class, "com.byted.broadcast.lite");
            return this;
        }

        public Builder setContext(Context context) {
            this.srcContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            return this;
        }

        public Builder setSchemeUri(String str) {
            this.schemeStringUri = str;
            return this;
        }

        public Builder setHostInfo(JSONObject jSONObject) {
            this.hostInfo = jSONObject;
            return this;
        }

        public Builder setSchemeParams(Map<String, String> map) {
            this.schemeParams = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            return this;
        }

        public Builder setFromBanner(boolean z) {
            this.isFromBanner = z;
            return this;
        }

        public Builder setCallbackId(int i) {
            this.callbackId = i;
            return this;
        }
    }
}
