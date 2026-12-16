package com.bytedance.android.annie.bridge.method.abs;

import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: AbsGetAppInfoMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0004\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001:\u0001VB\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR \u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR \u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR \u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR \u0010!\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR \u0010$\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR \u0010'\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR \u0010*\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\"\u0010-\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b-\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R \u00105\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0006\"\u0004\b7\u0010\bR \u00108\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0006\"\u0004\b:\u0010\bR \u0010;\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0006\"\u0004\b=\u0010\bR \u0010>\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0006\"\u0004\b@\u0010\bR \u0010A\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR \u0010G\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u001b\"\u0004\bI\u0010\u001dR \u0010J\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0006\"\u0004\bL\u0010\bR \u0010M\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u001b\"\u0004\bO\u0010\u001dR \u0010P\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u001b\"\u0004\bR\u0010\u001dR \u0010S\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0006\"\u0004\bU\u0010\b¨\u0006W"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/abs/GetAppInfoResultModel;", "Lcom/bytedance/android/annie/bridge/method/abs/IResultModel;", "()V", "appID", "", "getAppID", "()Ljava/lang/String;", "setAppID", "(Ljava/lang/String;)V", CJOuterPayManager.KEY_APP_NAME, "getAppName", "setAppName", "appTheme", "getAppTheme", "setAppTheme", "appVersion", "getAppVersion", "setAppVersion", "carrier", "getCarrier", "setCarrier", "channel", "getChannel", "setChannel", "code", "", "getCode", "()Ljava/lang/Number;", "setCode", "(Ljava/lang/Number;)V", "deviceID", "getDeviceID", "setDeviceID", "deviceModel", "getDeviceModel", "setDeviceModel", "devicePlatform", "getDevicePlatform", "setDevicePlatform", "idfa", "getIdfa", "setIdfa", "installID", "getInstallID", "setInstallID", "is32Bit", "", "()Ljava/lang/Boolean;", "set32Bit", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "isTeenMode", "setTeenMode", "language", "getLanguage", "setLanguage", NotificationCompat.CATEGORY_MESSAGE, "getMsg", "setMsg", "networkType", "getNetworkType", "setNetworkType", "osVersion", "getOsVersion", "setOsVersion", "safeArea", "Lcom/bytedance/android/annie/bridge/method/abs/GetAppInfoResultModel$GetAppInfoSafeArea;", "getSafeArea", "()Lcom/bytedance/android/annie/bridge/method/abs/GetAppInfoResultModel$GetAppInfoSafeArea;", "setSafeArea", "(Lcom/bytedance/android/annie/bridge/method/abs/GetAppInfoResultModel$GetAppInfoSafeArea;)V", "screenHeight", "getScreenHeight", "setScreenHeight", "screenOrientation", "getScreenOrientation", "setScreenOrientation", "screenWidth", "getScreenWidth", "setScreenWidth", "statusBarHeight", "getStatusBarHeight", "setStatusBarHeight", "updateVersionCode", "getUpdateVersionCode", "setUpdateVersionCode", "GetAppInfoSafeArea", "annie_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GetAppInfoResultModel implements IResultModel {

    @SerializedName("appID")
    private String appID;

    @SerializedName(CJOuterPayManager.KEY_APP_NAME)
    private String appName;

    @SerializedName("appTheme")
    private String appTheme;

    @SerializedName("appVersion")
    private String appVersion;

    @SerializedName("carrier")
    private String carrier;

    @SerializedName("channel")
    private String channel;

    @SerializedName("code")
    private Number code;

    @SerializedName("deviceID")
    private String deviceID;

    @SerializedName("deviceModel")
    private String deviceModel;

    @SerializedName("devicePlatform")
    private String devicePlatform;

    @SerializedName("idfa")
    private String idfa;

    @SerializedName("installID")
    private String installID;

    @SerializedName("is32Bit")
    private Boolean is32Bit;

    @SerializedName("isTeenMode")
    private Boolean isTeenMode;

    @SerializedName("language")
    private String language;

    @SerializedName(NotificationCompat.CATEGORY_MESSAGE)
    private String msg;

    @SerializedName("networkType")
    private String networkType;

    @SerializedName("osVersion")
    private String osVersion;

    @SerializedName("safeArea")
    private GetAppInfoSafeArea safeArea;

    @SerializedName("screenHeight")
    private Number screenHeight;

    @SerializedName("screenOrientation")
    private String screenOrientation;

    @SerializedName("screenWidth")
    private Number screenWidth;

    @SerializedName("statusBarHeight")
    private Number statusBarHeight;

    @SerializedName("updateVersionCode")
    private String updateVersionCode;

    public String empty() {
        return IResultModel.a.a(this);
    }

    public final Number getCode() {
        return this.code;
    }

    public final void setCode(Number number) {
        this.code = number;
    }

    public final String getAppID() {
        return this.appID;
    }

    public final void setAppID(String str) {
        this.appID = str;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public final String getUpdateVersionCode() {
        return this.updateVersionCode;
    }

    public final void setUpdateVersionCode(String str) {
        this.updateVersionCode = str;
    }

    public final String getNetworkType() {
        return this.networkType;
    }

    public final void setNetworkType(String str) {
        this.networkType = str;
    }

    public final String getDeviceID() {
        return this.deviceID;
    }

    public final void setDeviceID(String str) {
        this.deviceID = str;
    }

    public final String getScreenOrientation() {
        return this.screenOrientation;
    }

    public final void setScreenOrientation(String str) {
        this.screenOrientation = str;
    }

    public final Number getScreenHeight() {
        return this.screenHeight;
    }

    public final void setScreenHeight(Number number) {
        this.screenHeight = number;
    }

    public final Number getScreenWidth() {
        return this.screenWidth;
    }

    public final void setScreenWidth(Number number) {
        this.screenWidth = number;
    }

    public final String getIdfa() {
        return this.idfa;
    }

    public final void setIdfa(String str) {
        this.idfa = str;
    }

    public final GetAppInfoSafeArea getSafeArea() {
        return this.safeArea;
    }

    public final void setSafeArea(GetAppInfoSafeArea getAppInfoSafeArea) {
        this.safeArea = getAppInfoSafeArea;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final void setChannel(String str) {
        this.channel = str;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final void setLanguage(String str) {
        this.language = str;
    }

    public final String getAppTheme() {
        return this.appTheme;
    }

    public final void setAppTheme(String str) {
        this.appTheme = str;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final void setOsVersion(String str) {
        this.osVersion = str;
    }

    public final Number getStatusBarHeight() {
        return this.statusBarHeight;
    }

    public final void setStatusBarHeight(Number number) {
        this.statusBarHeight = number;
    }

    public final String getDevicePlatform() {
        return this.devicePlatform;
    }

    public final void setDevicePlatform(String str) {
        this.devicePlatform = str;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public final String getCarrier() {
        return this.carrier;
    }

    public final void setCarrier(String str) {
        this.carrier = str;
    }

    /* renamed from: is32Bit, reason: from getter */
    public final Boolean getIs32Bit() {
        return this.is32Bit;
    }

    public final void set32Bit(Boolean bool) {
        this.is32Bit = bool;
    }

    public final String getInstallID() {
        return this.installID;
    }

    public final void setInstallID(String str) {
        this.installID = str;
    }

    /* renamed from: isTeenMode, reason: from getter */
    public final Boolean getIsTeenMode() {
        return this.isTeenMode;
    }

    public final void setTeenMode(Boolean bool) {
        this.isTeenMode = bool;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    /* compiled from: AbsGetAppInfoMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/abs/GetAppInfoResultModel$GetAppInfoSafeArea;", "", "()V", "marginBottom", "", "getMarginBottom", "()Ljava/lang/Number;", "setMarginBottom", "(Ljava/lang/Number;)V", "marginLeft", "getMarginLeft", "setMarginLeft", "marginRight", "getMarginRight", "setMarginRight", "marginTop", "getMarginTop", "setMarginTop", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class GetAppInfoSafeArea {

        @SerializedName("marginBottom")
        private Number marginBottom;

        @SerializedName("marginLeft")
        private Number marginLeft;

        @SerializedName("marginRight")
        private Number marginRight;

        @SerializedName("marginTop")
        private Number marginTop;

        public final Number getMarginTop() {
            return this.marginTop;
        }

        public final void setMarginTop(Number number) {
            this.marginTop = number;
        }

        public final Number getMarginBottom() {
            return this.marginBottom;
        }

        public final void setMarginBottom(Number number) {
            this.marginBottom = number;
        }

        public final Number getMarginLeft() {
            return this.marginLeft;
        }

        public final void setMarginLeft(Number number) {
            this.marginLeft = number;
        }

        public final Number getMarginRight() {
            return this.marginRight;
        }

        public final void setMarginRight(Number number) {
            this.marginRight = number;
        }
    }
}
