package com.android.ttcjpaysdk.base.service.bean;

import android.content.Context;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class H5ParamBuilder {
    private String cashdeskScene;
    private JSONObject channelInfo;
    private Context context;
    private boolean disableH5History;
    private boolean enableAnim;
    private String enterFrom;
    private String formData;
    private JSONObject hostInfo;
    private boolean isFromBanner;
    private boolean isFromDouPlus;
    private boolean isFromWxIndependentSign;
    private Boolean isHideWebView;
    private boolean isNeedTransparentActivity;
    private String modalViewBgcolor;
    private String navigationBarColor;
    private JSONObject orderInfo;
    private String referer;
    private String requestType;
    private JSONObject riskInfo;
    private String statusBarTextStyle;
    private String titleBarBgColor;
    private String titleTextColor;
    private String url;
    private String title = "";
    private boolean isShowTitle = true;
    private boolean isShowTitleBar = true;
    private String isTransTitleBar = "0";
    private String statusBarColor = "";
    private String backButtonColor = "";
    private String backButtonIcon = "arrow";
    private int screenType = 0;
    private boolean showLoading = true;
    private int disableClose = 0;
    private int timeout = -1;
    private int canvasMode = 0;
    private String hideLoading = "";
    private boolean isPreFetchData = true;
    private String hostBackUrl = "";
    private Map<String, String> extendParams = new HashMap();
    private int callbackId = -1;

    public boolean isPreFetchData() {
        return this.isPreFetchData;
    }

    public H5ParamBuilder setPreFetchData(boolean z) {
        this.isPreFetchData = z;
        return this;
    }

    public boolean isFromBanner() {
        return this.isFromBanner;
    }

    public H5ParamBuilder setFromBanner(boolean z) {
        this.isFromBanner = z;
        return this;
    }

    public int getCallbackId() {
        return this.callbackId;
    }

    public H5ParamBuilder setCallbackId(int i) {
        this.callbackId = i;
        return this;
    }

    public boolean isDisableH5History() {
        return this.disableH5History;
    }

    public H5ParamBuilder setDisableH5History(boolean z) {
        this.disableH5History = z;
        return this;
    }

    public String getEnterFrom() {
        return this.enterFrom;
    }

    public H5ParamBuilder setEnterFrom(String str) {
        this.enterFrom = str;
        return this;
    }

    public JSONObject getOrderInfo() {
        return this.orderInfo;
    }

    public H5ParamBuilder setOrderInfo(JSONObject jSONObject) {
        this.orderInfo = jSONObject;
        return this;
    }

    public JSONObject getChannelInfo() {
        return this.channelInfo;
    }

    public H5ParamBuilder setChannelInfo(JSONObject jSONObject) {
        this.channelInfo = jSONObject;
        return this;
    }

    public JSONObject getRiskInfo() {
        return this.riskInfo;
    }

    public H5ParamBuilder setRiskInfo(JSONObject jSONObject) {
        this.riskInfo = jSONObject;
        return this;
    }

    public String getCashdeskScene() {
        return this.cashdeskScene;
    }

    public H5ParamBuilder setCashDeskScene(String str) {
        this.cashdeskScene = str;
        return this;
    }

    public boolean isEnableAnim() {
        return this.enableAnim;
    }

    public H5ParamBuilder setEnableAnim(boolean z) {
        this.enableAnim = z;
        return this;
    }

    public String getFormData() {
        return this.formData;
    }

    public H5ParamBuilder setFormData(String str) {
        this.formData = str;
        return this;
    }

    public H5ParamBuilder setContext(Context context) {
        this.context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        return this;
    }

    public String getExtendParams() {
        if (!this.extendParams.isEmpty()) {
            try {
                return new JSONObject(this.extendParams).toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    public H5ParamBuilder setExtendParams(Map<String, String> map) {
        this.extendParams = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        return this;
    }

    public H5ParamBuilder setUrl(String str) {
        this.url = str;
        return this;
    }

    public H5ParamBuilder setTitle(String str) {
        this.title = str;
        return this;
    }

    public H5ParamBuilder setShowTitle(boolean z) {
        this.isShowTitle = z;
        return this;
    }

    public H5ParamBuilder setShowTitleBar(boolean z) {
        this.isShowTitleBar = z;
        return this;
    }

    public H5ParamBuilder setIsTransTitleBar(String str) {
        this.isTransTitleBar = str;
        return this;
    }

    public H5ParamBuilder setStatusBarColor(String str) {
        this.statusBarColor = str;
        return this;
    }

    public H5ParamBuilder setStatusBarTextStyle(String str) {
        this.statusBarTextStyle = str;
        return this;
    }

    public H5ParamBuilder setBackButtonColor(String str) {
        this.backButtonColor = str;
        return this;
    }

    public H5ParamBuilder setBackButtonIcon(String str) {
        this.backButtonIcon = str;
        return this;
    }

    public H5ParamBuilder setTitleTextColor(String str) {
        this.titleTextColor = str;
        return this;
    }

    public H5ParamBuilder setTitleBarBgColor(String str) {
        this.titleBarBgColor = str;
        return this;
    }

    public H5ParamBuilder setNavigationBarColor(String str) {
        this.navigationBarColor = str;
        return this;
    }

    public H5ParamBuilder setNeedTransparentActivity(boolean z) {
        this.isNeedTransparentActivity = z;
        return this;
    }

    public H5ParamBuilder setModalViewBgcolor(String str) {
        this.modalViewBgcolor = str;
        return this;
    }

    public H5ParamBuilder setScreenType(int i) {
        this.screenType = i;
        return this;
    }

    public H5ParamBuilder setHideWebView(Boolean bool) {
        this.isHideWebView = bool;
        return this;
    }

    public H5ParamBuilder setReferer(String str) {
        this.referer = str;
        return this;
    }

    public H5ParamBuilder setFromDouPlus(boolean z) {
        this.isFromDouPlus = z;
        return this;
    }

    public H5ParamBuilder setFromWxIndependentSign(boolean z) {
        this.isFromWxIndependentSign = z;
        return this;
    }

    public H5ParamBuilder setShowLoading(boolean z) {
        this.showLoading = z;
        return this;
    }

    public H5ParamBuilder setDisableClose(int i) {
        this.disableClose = i;
        return this;
    }

    public H5ParamBuilder setTimeout(int i) {
        this.timeout = i;
        return this;
    }

    public H5ParamBuilder setCanvasMode(int i) {
        this.canvasMode = i;
        return this;
    }

    public H5ParamBuilder setHideLoading(String str) {
        this.hideLoading = str;
        return this;
    }

    public H5ParamBuilder setHostInfo(JSONObject jSONObject) {
        this.hostInfo = jSONObject;
        return this;
    }

    public Context getContext() {
        return this.context;
    }

    public String getUrl() {
        return this.url;
    }

    public String getTitle() {
        return "0".equals(this.isTransTitleBar) ? this.title : "";
    }

    public boolean isShowTitle() {
        return "0".equals(this.isTransTitleBar);
    }

    public boolean isShowTitleBar() {
        return this.isShowTitleBar;
    }

    public String isTransTitleBar() {
        return this.isTransTitleBar;
    }

    public String getStatusBarColor() {
        return TextUtils.isEmpty(this.statusBarColor) ? "#ffffff" : this.statusBarColor;
    }

    public String getStatusBarTextStyle() {
        return this.statusBarTextStyle;
    }

    public String getBackButtonColor() {
        return this.backButtonColor;
    }

    public String getBackButtonIcon() {
        return this.backButtonIcon;
    }

    public String getTitleTextColor() {
        return this.titleTextColor;
    }

    public String getTitleBarBgColor() {
        return this.titleBarBgColor;
    }

    public String getNavigationBarColor() {
        return this.navigationBarColor;
    }

    public boolean isNeedTransparentActivity() {
        return this.isNeedTransparentActivity;
    }

    public String getModalViewBgcolor() {
        return this.modalViewBgcolor;
    }

    public int getScreenType() {
        return this.screenType;
    }

    public Boolean getHideWebView() {
        return this.isHideWebView;
    }

    public String getReferer() {
        return this.referer;
    }

    public boolean isFromDouPlus() {
        return this.isFromDouPlus;
    }

    public boolean isFromWxIndependentSign() {
        return this.isFromWxIndependentSign;
    }

    public boolean isShowLoading() {
        return this.showLoading;
    }

    public int getDisableClose() {
        return this.disableClose;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public int getCanvasMode() {
        return this.canvasMode;
    }

    public String getHideLoading() {
        return this.hideLoading;
    }

    public JSONObject getHostInfo() {
        return this.hostInfo;
    }

    public String getIsTransTitleBar() {
        return this.isTransTitleBar;
    }

    public String getRequestType() {
        return this.requestType;
    }

    public H5ParamBuilder setRequestType(String str) {
        this.requestType = str;
        return this;
    }

    public String getHostBackUrl() {
        return this.hostBackUrl;
    }

    public H5ParamBuilder setHostBackUrl(String str) {
        this.hostBackUrl = str;
        return this;
    }
}
