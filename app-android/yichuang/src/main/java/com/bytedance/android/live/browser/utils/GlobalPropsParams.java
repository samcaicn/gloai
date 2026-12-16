package com.bytedance.android.live.browser.utils;

import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GlobalPropsParams.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b+\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b<\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\t\u0010Ý\u0001\u001a\u00020\u0004H\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001e\u0010$\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001e\u0010'\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001e\u0010*\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\u001e\u0010-\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\bR\u001e\u00100\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR\u001e\u00103\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0006\"\u0004\b5\u0010\bR\u0016\u00106\u001a\u00020\u00048\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0006R\u001e\u00108\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0006\"\u0004\b:\u0010\bR\u001e\u0010;\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0006\"\u0004\b=\u0010\bR \u0010>\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0006\"\u0004\b@\u0010\bR\u001e\u0010A\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0006\"\u0004\bC\u0010\bR\u001e\u0010D\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0006\"\u0004\bF\u0010\bR,\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010H8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001e\u0010M\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0006\"\u0004\bO\u0010\bR\u001e\u0010P\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0006\"\u0004\bR\u0010\bR\u001e\u0010S\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0006\"\u0004\bU\u0010\bR,\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010H8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010J\"\u0004\bX\u0010LR\u001e\u0010Y\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0006\"\u0004\bZ\u0010\bR\u001e\u0010[\u001a\u00020\\8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010]\"\u0004\b^\u0010_R\u001e\u0010`\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u001e\"\u0004\ba\u0010 R\u001e\u0010b\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u001e\"\u0004\bc\u0010 R\u001e\u0010d\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010\u001e\"\u0004\be\u0010 R\u001e\u0010f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010\u0006\"\u0004\bh\u0010\bR\u001e\u0010i\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010\u0006\"\u0004\bk\u0010\bR\u001e\u0010l\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010\u0006\"\u0004\bn\u0010\bR\u001e\u0010o\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010\u0006\"\u0004\bq\u0010\bR\u001e\u0010r\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010\u0006\"\u0004\bt\u0010\bR\u001e\u0010u\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010\u0006\"\u0004\bw\u0010\bR\u001e\u0010x\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010\u001e\"\u0004\bz\u0010 R\u001e\u0010{\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010\u0006\"\u0004\b}\u0010\bR\u001f\u0010~\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u0010\u001e\"\u0005\b\u0080\u0001\u0010 R\u0018\u0010\u0081\u0001\u001a\u00020\u00048\u0006X\u0087D¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010\u0006R!\u0010\u0083\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u0006\"\u0005\b\u0085\u0001\u0010\bR!\u0010\u0086\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0006\"\u0005\b\u0088\u0001\u0010\bR!\u0010\u0089\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u001e\"\u0005\b\u008b\u0001\u0010 R!\u0010\u008c\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u001e\"\u0005\b\u008e\u0001\u0010 R$\u0010\u008f\u0001\u001a\u00030\u0090\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R!\u0010\u0095\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u0006\"\u0005\b\u0097\u0001\u0010\bR!\u0010\u0098\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0006\"\u0005\b\u009a\u0001\u0010\bR!\u0010\u009b\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010\u0006\"\u0005\b\u009d\u0001\u0010\bR!\u0010\u009e\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009f\u0001\u0010\u0006\"\u0005\b \u0001\u0010\bR$\u0010¡\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R!\u0010§\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0001\u0010\u001e\"\u0005\b©\u0001\u0010 R$\u0010ª\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b«\u0001\u0010¤\u0001\"\u0006\b¬\u0001\u0010¦\u0001R!\u0010\u00ad\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b®\u0001\u0010\u001e\"\u0005\b¯\u0001\u0010 R!\u0010°\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b±\u0001\u0010\u0006\"\u0005\b²\u0001\u0010\bR!\u0010³\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b´\u0001\u0010\u0006\"\u0005\bµ\u0001\u0010\bR$\u0010¶\u0001\u001a\u00030\u0090\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b·\u0001\u0010\u0092\u0001\"\u0006\b¸\u0001\u0010\u0094\u0001R$\u0010¹\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bº\u0001\u0010¤\u0001\"\u0006\b»\u0001\u0010¦\u0001R$\u0010¼\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b½\u0001\u0010¤\u0001\"\u0006\b¾\u0001\u0010¦\u0001R!\u0010¿\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÀ\u0001\u0010\u0006\"\u0005\bÁ\u0001\u0010\bR!\u0010Â\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÃ\u0001\u0010\u0006\"\u0005\bÄ\u0001\u0010\bR!\u0010Å\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÆ\u0001\u0010\u0006\"\u0005\bÇ\u0001\u0010\bR!\u0010È\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÉ\u0001\u0010\u0006\"\u0005\bÊ\u0001\u0010\bR!\u0010Ë\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÌ\u0001\u0010\u0006\"\u0005\bÍ\u0001\u0010\bR!\u0010Î\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÏ\u0001\u0010\u0006\"\u0005\bÐ\u0001\u0010\bR!\u0010Ñ\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÒ\u0001\u0010\u0006\"\u0005\bÓ\u0001\u0010\bR!\u0010Ô\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÕ\u0001\u0010\u0006\"\u0005\bÖ\u0001\u0010\bR!\u0010×\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bØ\u0001\u0010\u0006\"\u0005\bÙ\u0001\u0010\bR!\u0010Ú\u0001\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÛ\u0001\u0010\u001e\"\u0005\bÜ\u0001\u0010 ¨\u0006Þ\u0001"}, d2 = {"Lcom/bytedance/android/live/browser/utils/GlobalPropsParams;", "", "()V", "ac", "", "getAc", "()Ljava/lang/String;", "setAc", "(Ljava/lang/String;)V", "addressBookAccess", "getAddressBookAccess", "setAddressBookAccess", "aid", "getAid", "setAid", "anchorID", "getAnchorID", "setAnchorID", CJOuterPayManager.KEY_APP_NAME, "getAppName", "setAppName", "appTheme", "getAppTheme", "setAppTheme", "appType", "getAppType", "setAppType", "bottomBarHeight", "", "getBottomBarHeight", "()I", "setBottomBarHeight", "(I)V", "cdid", "getCdid", "setCdid", "channel", "getChannel", "setChannel", "containerID", "getContainerID", "setContainerID", "cpuSupport64", "getCpuSupport64", "setCpuSupport64", "currentNetworkQualityInfo", "getCurrentNetworkQualityInfo", "setCurrentNetworkQualityInfo", "deviceBrand", "getDeviceBrand", "setDeviceBrand", "deviceId", "getDeviceId", "setDeviceId", "devicePlatform", "getDevicePlatform", "deviceType", "getDeviceType", "setDeviceType", "dpi", "getDpi", "setDpi", "ecHostAppId", "getEcHostAppId", "setEcHostAppId", "effectChannel", "getEffectChannel", "setEffectChannel", "fakeRegion", "getFakeRegion", "setFakeRegion", "feParamExtra", "", "getFeParamExtra", "()Ljava/util/Map;", "setFeParamExtra", "(Ljava/util/Map;)V", "hostAbi", "getHostAbi", "setHostAbi", "iid", "getIid", "setIid", "initTimestamp", "getInitTimestamp", "setInitTimestamp", "injectJson", "getInjectJson", "setInjectJson", "isAndroidPad", "setAndroidPad", "isLiveSaas", "", "()Z", "setLiveSaas", "(Z)V", "isNotch", "setNotch", "isPad", "setPad", "isTeenMode", "setTeenMode", "language", "getLanguage", "setLanguage", "location", "getLocation", "setLocation", "lynxVersion", "getLynxVersion", "setLynxVersion", "manifestVersionCode", "getManifestVersionCode", "setManifestVersionCode", "minorStatus", "getMinorStatus", "setMinorStatus", "oaid", "getOaid", "setOaid", "offline", "getOffline", "setOffline", "openUDid", "getOpenUDid", "setOpenUDid", "orientation", "getOrientation", "setOrientation", "os", "getOs", "osApi", "getOsApi", "setOsApi", "osVersion", "getOsVersion", "setOsVersion", "padOptType", "getPadOptType", "setPadOptType", "perf", "getPerf", "setPerf", "queryItems", "Lcom/google/gson/JsonObject;", "getQueryItems", "()Lcom/google/gson/JsonObject;", "setQueryItems", "(Lcom/google/gson/JsonObject;)V", "resolution", "getResolution", "setResolution", "roomID", "getRoomID", "setRoomID", "rticket", "getRticket", "setRticket", "saasWebcastAppId", "getSaasWebcastAppId", "setSaasWebcastAppId", "screenHeight", "", "getScreenHeight", "()F", "setScreenHeight", "(F)V", "screenHeightPx", "getScreenHeightPx", "setScreenHeightPx", "screenWidth", "getScreenWidth", "setScreenWidth", "screenWidthPx", "getScreenWidthPx", "setScreenWidthPx", "secAnchorID", "getSecAnchorID", "setSecAnchorID", "secUserID", "getSecUserID", "setSecUserID", "settings", "getSettings", "setSettings", "statusBarHeight", "getStatusBarHeight", "setStatusBarHeight", "systemFontScale", "getSystemFontScale", "setSystemFontScale", "ts", "getTs", "setTs", "updateVersionCode", "getUpdateVersionCode", "setUpdateVersionCode", "userID", "getUserID", "setUserID", "versionCode", "getVersionCode", "setVersionCode", "versionName", "getVersionName", "setVersionName", "webcastGpsAccess", "getWebcastGpsAccess", "setWebcastGpsAccess", "webcastLanguage", "getWebcastLanguage", "setWebcastLanguage", "webcastLocale", "getWebcastLocale", "setWebcastLocale", "webcastSdkVersion", "getWebcastSdkVersion", "setWebcastSdkVersion", "webcastVersion", "getWebcastVersion", "setWebcastVersion", "toString", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.g.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GlobalPropsParams {

    /* renamed from: A, reason: from toString */
    @SerializedName("screenWidth")
    private float screenWidth;

    /* renamed from: B, reason: from toString */
    @SerializedName("screenHeight")
    private float screenHeight;

    /* renamed from: C, reason: from toString */
    @SerializedName("screenWidthPx")
    private int screenWidthPx;

    /* renamed from: D, reason: from toString */
    @SerializedName("screenHeightPx")
    private int screenHeightPx;

    /* renamed from: E, reason: from toString */
    @SerializedName("status_bar_height")
    private float statusBarHeight;

    /* renamed from: F, reason: from toString */
    @SerializedName("is_notch")
    private int isNotch;

    /* renamed from: G, reason: from toString */
    @SerializedName("perf")
    private int perf;

    /* renamed from: H, reason: from toString */
    @SerializedName("is_pad")
    private int isPad;

    /* renamed from: I, reason: from toString */
    @SerializedName("pad_opt_type")
    private int padOptType;

    /* renamed from: an, reason: from toString */
    @SerializedName("ecom_host_appid")
    private String ecHostAppId;

    @SerializedName("fe_param_extra")
    private Map<String, String> ao;

    @SerializedName("bottom_bar_height")
    private int ap;

    /* renamed from: l, reason: from toString */
    @SerializedName("offline")
    private int offline;

    /* renamed from: z, reason: from toString */
    @SerializedName("orientation")
    private int orientation;

    /* renamed from: a, reason: collision with root package name and from toString */
    @SerializedName("channel")
    private String channel = "";

    /* renamed from: b, reason: collision with root package name and from toString */
    @SerializedName("aid")
    private String aid = "";

    /* renamed from: c, reason: collision with root package name and from toString */
    @SerializedName("app_name")
    private String appName = "";

    /* renamed from: d, reason: from toString */
    @SerializedName("appTheme")
    private String appTheme = "";

    /* renamed from: e, reason: from toString */
    @SerializedName("version_code")
    private String versionCode = "";

    /* renamed from: f, reason: from toString */
    @SerializedName("update_version_code")
    private String updateVersionCode = "";

    /* renamed from: g, reason: from toString */
    @SerializedName("webcast_sdk_version")
    private String webcastSdkVersion = "";

    /* renamed from: h, reason: from toString */
    @SerializedName("isTeenMode")
    private int isTeenMode = -1;

    /* renamed from: i, reason: from toString */
    @SerializedName("location")
    private String location = "";

    /* renamed from: j, reason: from toString */
    @SerializedName("containerID")
    private String containerID = "-1";

    /* renamed from: k, reason: from toString */
    @SerializedName("initTimestamp")
    private String initTimestamp = "";

    /* renamed from: m, reason: from toString */
    @SerializedName("lynx_version")
    private String lynxVersion = "";

    /* renamed from: n, reason: from toString */
    @SerializedName("user_id")
    private String userID = "0";

    @SerializedName("sec_user_id")
    private String o = "0";

    /* renamed from: p, reason: from toString */
    @SerializedName("anchor_id")
    private String anchorID = "0";

    /* renamed from: q, reason: from toString */
    @SerializedName("sec_anchor_id")
    private String secAnchorID = "0";

    /* renamed from: r, reason: from toString */
    @SerializedName("room_id")
    private String roomID = "0";

    /* renamed from: s, reason: from toString */
    @SerializedName("settings")
    private JsonObject settings = new JsonObject();

    /* renamed from: t, reason: from toString */
    @SerializedName("queryItems")
    private JsonObject queryItems = new JsonObject();

    /* renamed from: u, reason: from toString */
    @SerializedName("inject_json")
    private Map<String, ? extends Object> injectJson = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");

    /* renamed from: v, reason: from toString */
    @SerializedName("openudid")
    private String openUDid = "0";

    /* renamed from: w, reason: from toString */
    @SerializedName("device_id")
    private String deviceId = "0";

    @SerializedName("systemFontScale")
    private float x = 1.0f;

    /* renamed from: y, reason: from toString */
    @SerializedName("device_platform")
    private final String devicePlatform = "android";

    /* renamed from: J, reason: from toString */
    @SerializedName("os")
    private final String os = "Android";

    /* renamed from: K, reason: from toString */
    @SerializedName("os_version")
    private String osVersion = "";

    /* renamed from: L, reason: from toString */
    @SerializedName("ac")
    private String ac = "";

    /* renamed from: M, reason: from toString */
    @SerializedName("current_network_quality_info")
    private String currentNetworkQualityInfo = "{}";

    /* renamed from: N, reason: from toString */
    @SerializedName("webcast_locale")
    private String webcastLocale = "";

    /* renamed from: O, reason: from toString */
    @SerializedName("webcast_gps_access")
    private String webcastGpsAccess = "";

    /* renamed from: P, reason: from toString */
    @SerializedName("language")
    private String language = "";

    /* renamed from: Q, reason: from toString */
    @SerializedName("webcast_language")
    private String webcastLanguage = "";

    /* renamed from: R, reason: from toString */
    @SerializedName("device_type")
    private String deviceType = "";

    /* renamed from: S, reason: from toString */
    @SerializedName("device_brand")
    private String deviceBrand = "";

    /* renamed from: T, reason: from toString */
    @SerializedName("iid")
    private String iid = "";

    /* renamed from: U, reason: from toString */
    @SerializedName("minor_status")
    private String minorStatus = "0";

    /* renamed from: V, reason: from toString */
    @SerializedName("os_api")
    private String osApi = "";

    /* renamed from: W, reason: from toString */
    @SerializedName("fake_region")
    private String fakeRegion = "";

    /* renamed from: X, reason: from toString */
    @SerializedName("host_abi")
    private String hostAbi = "";

    @SerializedName("cpu_support64")
    private String Y = "";

    /* renamed from: Z, reason: from toString */
    @SerializedName("resolution")
    private String resolution = "";

    /* renamed from: aa, reason: from toString */
    @SerializedName("ts")
    private String ts = "";

    /* renamed from: ab, reason: from toString */
    @SerializedName("manifest_version_code")
    private String manifestVersionCode = "";

    /* renamed from: ac, reason: from kotlin metadata and from toString */
    @SerializedName("oaid")
    private String oaid = "";

    /* renamed from: ad, reason: from toString */
    @SerializedName("cdid")
    private String cdid = "";

    /* renamed from: ae, reason: from toString */
    @SerializedName("app_type")
    private String appType = "";

    /* renamed from: af, reason: from toString */
    @SerializedName("dpi")
    private String dpi = "0";

    /* renamed from: ag, reason: from toString */
    @SerializedName("effect_channel")
    private String effectChannel = "";

    /* renamed from: ah, reason: from toString */
    @SerializedName("version_name")
    private String versionName = "";

    /* renamed from: ai, reason: from toString */
    @SerializedName("address_book_access")
    private String addressBookAccess = "";

    /* renamed from: aj, reason: from toString */
    @SerializedName("_rticket")
    private String rticket = "";

    /* renamed from: ak, reason: from toString */
    @SerializedName("is_android_pad")
    private String isAndroidPad = "";

    /* renamed from: al, reason: from toString */
    @SerializedName("saas_webcast_app_id")
    private String saasWebcastAppId = "0";

    @SerializedName("is_live_saas")
    private boolean am = true;

    /* renamed from: aq, reason: from toString */
    @SerializedName("webcast_version")
    private int webcastVersion = 2114;

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.channel = str;
    }

    public final void b(String str) {
        l.d(str, "<set-?>");
        this.aid = str;
    }

    public final void c(String str) {
        l.d(str, "<set-?>");
        this.appName = str;
    }

    public final void d(String str) {
        l.d(str, "<set-?>");
        this.appTheme = str;
    }

    public final void e(String str) {
        l.d(str, "<set-?>");
        this.versionCode = str;
    }

    public final void f(String str) {
        l.d(str, "<set-?>");
        this.updateVersionCode = str;
    }

    public final void g(String str) {
        l.d(str, "<set-?>");
        this.webcastSdkVersion = str;
    }

    public final void a(int i) {
        this.isTeenMode = i;
    }

    public final void h(String str) {
        l.d(str, "<set-?>");
        this.location = str;
    }

    public final void i(String str) {
        l.d(str, "<set-?>");
        this.containerID = str;
    }

    public final void j(String str) {
        l.d(str, "<set-?>");
        this.initTimestamp = str;
    }

    public final void b(int i) {
        this.offline = i;
    }

    public final void k(String str) {
        l.d(str, "<set-?>");
        this.lynxVersion = str;
    }

    public final void l(String str) {
        l.d(str, "<set-?>");
        this.userID = str;
    }

    public final void m(String str) {
        l.d(str, "<set-?>");
        this.o = str;
    }

    public final void n(String str) {
        l.d(str, "<set-?>");
        this.anchorID = str;
    }

    public final void o(String str) {
        l.d(str, "<set-?>");
        this.secAnchorID = str;
    }

    public final void p(String str) {
        l.d(str, "<set-?>");
        this.roomID = str;
    }

    public final void a(JsonObject jsonObject) {
        l.d(jsonObject, "<set-?>");
        this.settings = jsonObject;
    }

    public final void b(JsonObject jsonObject) {
        l.d(jsonObject, "<set-?>");
        this.queryItems = jsonObject;
    }

    public final void a(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "<set-?>");
        this.injectJson = map2;
    }

    public final void q(String str) {
        l.d(str, "<set-?>");
        this.openUDid = str;
    }

    public final void r(String str) {
        l.d(str, "<set-?>");
        this.deviceId = str;
    }

    public final void a(float f) {
        this.x = f;
    }

    public final void c(int i) {
        this.orientation = i;
    }

    public final void b(float f) {
        this.screenWidth = f;
    }

    public final void c(float f) {
        this.screenHeight = f;
    }

    public final void d(int i) {
        this.screenWidthPx = i;
    }

    public final void e(int i) {
        this.screenHeightPx = i;
    }

    public final void d(float f) {
        this.statusBarHeight = f;
    }

    public final void f(int i) {
        this.isNotch = i;
    }

    public final void g(int i) {
        this.perf = i;
    }

    public final void h(int i) {
        this.isPad = i;
    }

    public final void s(String str) {
        l.d(str, "<set-?>");
        this.osVersion = str;
    }

    public final void t(String str) {
        l.d(str, "<set-?>");
        this.ac = str;
    }

    public final void u(String str) {
        l.d(str, "<set-?>");
        this.currentNetworkQualityInfo = str;
    }

    public final void v(String str) {
        l.d(str, "<set-?>");
        this.webcastLocale = str;
    }

    public final void w(String str) {
        l.d(str, "<set-?>");
        this.webcastGpsAccess = str;
    }

    public final void x(String str) {
        l.d(str, "<set-?>");
        this.language = str;
    }

    public final void y(String str) {
        l.d(str, "<set-?>");
        this.webcastLanguage = str;
    }

    public final void z(String str) {
        l.d(str, "<set-?>");
        this.deviceType = str;
    }

    public final void A(String str) {
        l.d(str, "<set-?>");
        this.deviceBrand = str;
    }

    public final void B(String str) {
        l.d(str, "<set-?>");
        this.iid = str;
    }

    public final void C(String str) {
        l.d(str, "<set-?>");
        this.minorStatus = str;
    }

    public final void D(String str) {
        l.d(str, "<set-?>");
        this.osApi = str;
    }

    public final void E(String str) {
        l.d(str, "<set-?>");
        this.fakeRegion = str;
    }

    public final void F(String str) {
        l.d(str, "<set-?>");
        this.hostAbi = str;
    }

    public final void G(String str) {
        l.d(str, "<set-?>");
        this.Y = str;
    }

    public final void H(String str) {
        l.d(str, "<set-?>");
        this.resolution = str;
    }

    public final void I(String str) {
        l.d(str, "<set-?>");
        this.ts = str;
    }

    public final void J(String str) {
        l.d(str, "<set-?>");
        this.manifestVersionCode = str;
    }

    public final void K(String str) {
        l.d(str, "<set-?>");
        this.oaid = str;
    }

    public final void L(String str) {
        l.d(str, "<set-?>");
        this.cdid = str;
    }

    public final void M(String str) {
        l.d(str, "<set-?>");
        this.appType = str;
    }

    public final void N(String str) {
        l.d(str, "<set-?>");
        this.dpi = str;
    }

    public final void O(String str) {
        l.d(str, "<set-?>");
        this.effectChannel = str;
    }

    public final void P(String str) {
        l.d(str, "<set-?>");
        this.versionName = str;
    }

    public final void Q(String str) {
        l.d(str, "<set-?>");
        this.addressBookAccess = str;
    }

    public final void R(String str) {
        l.d(str, "<set-?>");
        this.rticket = str;
    }

    public final void S(String str) {
        l.d(str, "<set-?>");
        this.isAndroidPad = str;
    }

    public final void T(String str) {
        l.d(str, "<set-?>");
        this.saasWebcastAppId = str;
    }

    public final void U(String str) {
        this.ecHostAppId = str;
    }

    public final void b(Map<String, String> map) {
        this.ao = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public final void i(int i) {
        this.ap = i;
    }

    public String toString() {
        return "GlobalPropsParams(channel='" + this.channel + "', aid='" + this.aid + "', appName='" + this.appName + "', appTheme='" + this.appTheme + "', versionCode='" + this.versionCode + "', updateVersionCode='" + this.updateVersionCode + "', webcastSdkVersion='" + this.webcastSdkVersion + "', isTeenMode=" + this.isTeenMode + ", location='" + this.location + "', containerID='" + this.containerID + "', initTimestamp='" + this.initTimestamp + "', offline=" + this.offline + ", lynxVersion='" + this.lynxVersion + "', userID='" + this.userID + "', secUserID='" + this.o + "', anchorID='" + this.anchorID + "', secAnchorID='" + this.secAnchorID + "', roomID='" + this.roomID + "', settings=" + this.settings + ", queryItems=" + this.queryItems + ", injectJson=" + this.injectJson + ", openUDid='" + this.openUDid + "', deviceId='" + this.deviceId + "', devicePlatform='" + this.devicePlatform + "', orientation=" + this.orientation + ", screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", screenWidthPx=" + this.screenWidthPx + ", screenHeightPx=" + this.screenHeightPx + ", statusBarHeight=" + this.statusBarHeight + ", isNotch=" + this.isNotch + ", perf=" + this.perf + ", isPad=" + this.isPad + ", padOptType=" + this.padOptType + ", os='" + this.os + "', osVersion='" + this.osVersion + "', ac='" + this.ac + "', currentNetworkQualityInfo='" + this.currentNetworkQualityInfo + "', webcastLocale='" + this.webcastLocale + "', webcastGpsAccess='" + this.webcastGpsAccess + "', language='" + this.language + "', webcastLanguage='" + this.webcastLanguage + "', deviceType='" + this.deviceType + "', deviceBrand='" + this.deviceBrand + "', iid='" + this.iid + "', minorStatus='" + this.minorStatus + "', osApi='" + this.osApi + "', fakeRegion='" + this.fakeRegion + "', hostAbi='" + this.hostAbi + "', cpuSupport64='" + this.Y + "', resolution='" + this.resolution + "', ts='" + this.ts + "', manifestVersionCode='" + this.manifestVersionCode + "', oaid='" + this.oaid + "', cdid='" + this.cdid + "', appType='" + this.appType + "', dpi='" + this.dpi + "', effectChannel='" + this.effectChannel + "', versionName='" + this.versionName + "', addressBookAccess='" + this.addressBookAccess + "', rticket='" + this.rticket + "', isAndroidPad='" + this.isAndroidPad + "', saasWebcastAppId='" + this.saasWebcastAppId + "', bottomBarHeight=" + this.ap + ", webcastVersion=" + this.webcastVersion + ", ecHostAppId=" + this.ecHostAppId + ')';
    }
}
