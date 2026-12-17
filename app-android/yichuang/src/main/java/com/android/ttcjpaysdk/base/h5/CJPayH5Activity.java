package com.android.ttcjpaysdk.base.h5;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.NotificationCompat;
import androidx.core.provider.FontsContractCompat;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.CJPayPerformance;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.framework.CJPayActivityManager;
import com.android.ttcjpaysdk.base.framework.event.CJPayCloseFrontCounterActivityEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayConfirmAfterGetFaceDataEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishAllH5Event;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishH5ActivateEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishH5ActivityEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishH5ActivityFastPayEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayLoginEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayQuickBindCardCallbackEvent;
import com.android.ttcjpaysdk.base.h5.bean.CJWebviewInfoBean;
import com.android.ttcjpaysdk.base.h5.event.CJPayHostAppCallBackEvent;
import com.android.ttcjpaysdk.base.h5.event.CJPayWebViewNotificationEvent;
import com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule;
import com.android.ttcjpaysdk.base.h5.jsb.OnActivityResultCallback;
import com.android.ttcjpaysdk.base.h5.scheme.CJPayH5Scheme;
import com.android.ttcjpaysdk.base.h5.utils.CJPayH5ConfigUtils;
import com.android.ttcjpaysdk.base.h5.utils.CJPayPreFetchDataManager;
import com.android.ttcjpaysdk.base.h5.utils.CallbackUtils;
import com.android.ttcjpaysdk.base.h5.utils.ReportUtils;
import com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView;
import com.android.ttcjpaysdk.base.h5.view.CJSchemeView;
import com.android.ttcjpaysdk.base.h5.widget.CJPayNetworkErrorView;
import com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity;
import com.android.ttcjpaysdk.base.mvp.mvp.MvpModel;
import com.android.ttcjpaysdk.base.network.ICJPayRequest;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayGeckoService;
import com.android.ttcjpaysdk.base.service.bean.H5ParamBuilder;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.statusbar.CJPayImmersedStatusBarUtils;
import com.android.ttcjpaysdk.base.theme.CJPayThemeManager;
import com.android.ttcjpaysdk.base.theme.CJPayThemeUtils;
import com.android.ttcjpaysdk.base.ui.CJPayInputKeyboardHelper;
import com.android.ttcjpaysdk.base.ui.SwipeToFinishView;
import com.android.ttcjpaysdk.base.ui.Utils.CJPayDyBrandLoadingUtils;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog;
import com.android.ttcjpaysdk.base.ui.widget.CJPayTextLoadingView;
import com.android.ttcjpaysdk.base.utils.CJPayActivityUtils;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.android.ttcjpaysdk.base.utils.CJPaySharedPrefUtils;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.js.c.a;
import com.bytedance.sdk.bridge.js.spec.JsbridgeEventHelper;
import com.volcengine.zeus.activity.GeneratePluginActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayH5Activity extends MvpBaseActivity implements CJJSBModuleView, CJSchemeView {
    public static final String CJ_PAY_DEFAULT_REFERER_URL = "https://tp-pay.snssdk.com";
    public static final String CJ_PAY_ENTER_FROM = "cj_pay_enter_from";
    public static final String CJ_PAY_ENTER_FROM_BIND_CARD = "cj_pay_enter_from_bind_card";
    public static final String CJ_PAY_REFERER_SUFFIX_FOR_JSB = "/ttcjpay/wxh5pay/result";
    public static final String CJ_PAY_REQUEST_FORM_DATA = "post_form_data";
    public static final String CJ_PAY_REQUEST_TYPE = "request_type";
    public static final String DISABLE_H5_HISTORY = "DisableH5History";
    public static final String POST_URL = "post_url";
    public static final String TT_CJ_QUICK_BIND_CARD_CALL_BACK = "https://onekeysigncard/cardbind/quickbind/notify";
    public static final String TT_CJ_WEBVIEW_SCHEME = "sslocal://cjpay/webview";
    private static long goH5Time = 0;
    private static boolean isFirstGoH5 = true;
    private JSONObject extendParams;
    private String hostBackUrl;
    private boolean isFromDouPlus;
    private CountDownTimer killTransH5Timer;
    private CJPayH5BackBlockDialogButtonInfo mBackBlockCancelInfo;
    private CJPayH5BackBlockDialogButtonInfo mBackBlockConfirmInfo;
    private CJPayCommonDialog mBackBlockDialog;
    private String mBackBlockTipStr;
    private String mBackBlockTitleStr;
    private ImageView mBackView;
    private CJPayNetworkErrorView mCJPayNetworkErrorView;
    private CJPayJsBridgeWebChromeClient mChromeClient;
    private ICJPayRequest mCreateRequest;
    private CJPayJsBridgeWebView mCustomWebView;
    public String mEnterFrom;
    private boolean mIsBackBlogDialogShow;
    private volatile boolean mIsFirstJsResourceIntercept;
    private volatile boolean mIsWxH5Pay;
    private CJJSBModule mJsbModule;
    private CJPayTextLoadingView mLoadingView;
    private int mPolicyStr;
    private String mPrefetchDataKey;
    private ViewGroup mRootView;
    private SwipeToFinishView mSwipeToFinishView;
    private RelativeLayout mTitleBar;
    private TextView mTitleView;
    private View mWebViewParentView;
    private String onCloseCallbackService;
    private String originUrl;
    private PageLoadMonitor pageLoadMonitor;
    public String postFormData;
    public String postUrl;
    private String referer;
    public String requestType;
    private String startH5ActivityToken;
    private long startTime;
    private String statusBarColor;
    private String statusBarTextStyle;
    private String title;
    private String titleBarBgColor;
    private String titleFromBridge;
    private String titleTextColor;
    private String url;
    public static final Map<String, CJPayHostInfo> hosts = new HashMap();
    private static HashSet<String> hintOfflineResourceUrl = new HashSet<>();
    private String backButtonColor = "";
    private String transparentColor = "#01000000";
    private String navigationBarColor = "";
    private boolean isShowTitle = true;
    private boolean isShowTitleBar = true;
    private String isTransTitleBar = "0";
    private boolean isNeedTransparentActivity = false;
    private boolean isFromWxIndependentSign = false;
    private boolean isCallWxIndependentSignSucceed = false;
    private boolean isHideWebView = false;
    private boolean showLoading = false;
    private boolean isSupportMultipleTheme = false;
    private int disableClose = 0;
    private int timeout = -1;
    private int canvasMode = 0;
    private boolean isRegisterJSB = false;
    private boolean isAllowCapture = true;
    private boolean mNotifyH5Visibility = false;
    private boolean isFaceCallback = false;
    private boolean isH5LoadFinished = false;
    private boolean isDisableH5History = false;
    private String mPageId = "";
    private boolean isDisableAnimation = false;
    private String backButtonIcon = "arrow";
    private int mWebOfflineDataStatus = CJPaySharedPrefUtils.getInt(CJPayConstant.CJ_PAY_WEB_OFFLINE_DATA_STATUS, 1);
    private boolean mFirstVisitWXH5PayUrl = true;
    private long mStartTime = -1;
    private d mHostAppCallbackContext = null;
    private d mLoginStatusCallbackContext = null;
    public d mReqWxPayCallbackContext = null;
    private int h5PayScreenType = 0;
    private boolean isCallWXH5PaySucceed = false;
    private boolean isBlockNativeBack = false;
    private boolean isFromBanner = false;
    private int callbackId = -1;
    private boolean mIsReceiveFinishBroadCast = true;
    private boolean showDouyinBrandLoading = false;
    private boolean isActivateDOU = false;
    private boolean isLoadError = false;
    private SparseArray<OnActivityResultCallback> onActivityResultCallbackMap = null;

    private void setHideStatusBar() {
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void adjustViews() {
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public MvpModel getModel() {
        return null;
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity
    public boolean isActivityPortrait() {
        return false;
    }

    static /* synthetic */ boolean access$000(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isH5LoadFinished;
    }

    static /* synthetic */ boolean access$002(CJPayH5Activity cJPayH5Activity, boolean z) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isH5LoadFinished = z;
        return z;
    }

    static /* synthetic */ ViewGroup access$100(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).mRootView;
    }

    static /* synthetic */ boolean access$1000(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isLoadError;
    }

    static /* synthetic */ boolean access$1002(CJPayH5Activity cJPayH5Activity, boolean z) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isLoadError = z;
        return z;
    }

    static /* synthetic */ boolean access$1100(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isShowTitle;
    }

    static /* synthetic */ String access$1200(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).title;
    }

    static /* synthetic */ TextView access$1300(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).mTitleView;
    }

    static /* synthetic */ String access$1400(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).titleFromBridge;
    }

    static /* synthetic */ void access$1500(CJPayH5Activity cJPayH5Activity, String str) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).finishLoadingTime(str);
    }

    static /* synthetic */ void access$1600(CJPayH5Activity cJPayH5Activity, int i, String str) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).showEmptyView(i, str);
    }

    static /* synthetic */ PageLoadMonitor access$1700(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).pageLoadMonitor;
    }

    static /* synthetic */ CJPayTextLoadingView access$200(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).mLoadingView;
    }

    static /* synthetic */ void access$2000(CJPayH5Activity cJPayH5Activity, String str) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).handleJsbWhiteList(str);
    }

    static /* synthetic */ boolean access$2100(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).mIsWxH5Pay;
    }

    static /* synthetic */ boolean access$2102(CJPayH5Activity cJPayH5Activity, boolean z) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).mIsWxH5Pay = z;
        return z;
    }

    static /* synthetic */ boolean access$2200(CJPayH5Activity cJPayH5Activity, String str) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isReturnUrlCallback(str);
    }

    static /* synthetic */ boolean access$2300(CJPayH5Activity cJPayH5Activity, String str) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isFacePlusCallback(str);
    }

    static /* synthetic */ void access$2400(CJPayH5Activity cJPayH5Activity) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).handleFacePlusCallback();
    }

    static /* synthetic */ boolean access$2500(CJPayH5Activity cJPayH5Activity, String str) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isQuickBindCardCallback(str);
    }

    static /* synthetic */ boolean access$2600(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isFromWxIndependentSign;
    }

    static /* synthetic */ boolean access$2702(CJPayH5Activity cJPayH5Activity, boolean z) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isCallWxIndependentSignSucceed = z;
        return z;
    }

    static /* synthetic */ boolean access$2800(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isCallWXH5PaySucceed;
    }

    static /* synthetic */ boolean access$2802(CJPayH5Activity cJPayH5Activity, boolean z) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isCallWXH5PaySucceed = z;
        return z;
    }

    static /* synthetic */ String access$2900(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).referer;
    }

    static /* synthetic */ void access$300(CJPayH5Activity cJPayH5Activity) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).initWebView();
    }

    static /* synthetic */ void access$3000(CJPayH5Activity cJPayH5Activity) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).updateScreenOrientation();
    }

    static /* synthetic */ boolean access$3100(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isDisableH5History;
    }

    static /* synthetic */ String access$3200(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).startH5ActivityToken;
    }

    static /* synthetic */ boolean access$400(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isActivateDOU;
    }

    static /* synthetic */ CJPayNetworkErrorView access$500(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).mCJPayNetworkErrorView;
    }

    static /* synthetic */ void access$600(CJPayH5Activity cJPayH5Activity) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).showNoNetView();
    }

    static /* synthetic */ CJPayJsBridgeWebView access$700(CJPayH5Activity cJPayH5Activity) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).mCustomWebView;
    }

    static /* synthetic */ boolean access$800(CJPayH5Activity cJPayH5Activity, String str) {
        return ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).isAutoDismissAllAbnormalViews(str);
    }

    static /* synthetic */ void access$900(CJPayH5Activity cJPayH5Activity) {
        ((CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(cJPayH5Activity, CJPayH5Activity.class, "com.byted.broadcast.lite")).dismissAllAbnormalViews();
    }

    public void startActivityForResultWithCallback(Intent intent, int i, OnActivityResultCallback onActivityResultCallback) {
        OnActivityResultCallback onActivityResultCallback2 = (OnActivityResultCallback) ZeusTransformUtils.wrapperContextForParams(onActivityResultCallback, OnActivityResultCallback.class, "com.byted.broadcast.lite");
        if (this.onActivityResultCallbackMap == null) {
            this.onActivityResultCallbackMap = new SparseArray<>();
        }
        this.onActivityResultCallbackMap.put(i, onActivityResultCallback2);
        ZeusTransformUtils.startActivityForResult(this, intent, i, "com.byted.broadcast.lite");
    }

    public void setPrefetchDataKey(String str) {
        this.mPrefetchDataKey = str;
    }

    public String getUrl() {
        CJPayJsBridgeWebView cJPayJsBridgeWebView = this.mCustomWebView;
        return cJPayJsBridgeWebView != null ? cJPayJsBridgeWebView.getUrl() : "";
    }

    public void setIsReceiveFinishBroadCast(boolean z) {
        this.mIsReceiveFinishBroadCast = z;
    }

    public void setHostAppCallbackContext(d dVar) {
        this.mHostAppCallbackContext = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
    }

    private static String buildAddThemeUrl(String str, Intent intent) {
        String str2 = CJPayHostInfo.inheritTheme;
        if (CJPayThemeManager.isSupportMultipleThemeForH5(str)) {
            if (!TextUtils.isEmpty(str2)) {
                if ("dark".equals(str2)) {
                    return str + "&tp_theme=dark&sdk_theme=dark";
                }
                return str + "&tp_theme=light&sdk_theme=light";
            }
            if (CJPayHostInfo.isFollowSystemTheme) {
                if (AppCompatDelegate.getDefaultNightMode() == 2) {
                    return str + "&tp_theme=dark&sdk_theme=dark";
                }
                return str + "&tp_theme=light&sdk_theme=light";
            }
            if (CJPayThemeManager.getInstance().getThemeInfo() != null && !CJPayThemeManager.getInstance().getThemeInfo().themeType.isEmpty()) {
                String str3 = CJPayThemeManager.getInstance().getThemeInfo().themeType;
                return str + "&tp_theme=" + str3 + "&sdk_theme=" + str3;
            }
            return str + "&tp_theme=light&sdk_theme=light";
        }
        return str + "&tp_theme=light&sdk_theme=light";
    }

    public static Intent getIntent(H5ParamBuilder h5ParamBuilder) {
        if (h5ParamBuilder == null) {
            return null;
        }
        String url = h5ParamBuilder.getUrl();
        Intent intent = new Intent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (Class<?>) CJPayH5Activity.class);
        intent.putExtra(CJPayH5CommonConfig.KEY_LINK_ORIGIN, url);
        if (h5ParamBuilder.getHostInfo() != null) {
            hosts.put(url + h5ParamBuilder.getCallbackId(), CJPayHostInfo.toBean(h5ParamBuilder.getHostInfo()));
        }
        if ("post".equals(h5ParamBuilder.getRequestType())) {
            intent.putExtra(POST_URL, url);
        }
        intent.putExtra(DISABLE_H5_HISTORY, h5ParamBuilder.isDisableH5History());
        if (!TextUtils.isEmpty(url)) {
            if (h5ParamBuilder.isPreFetchData()) {
                CJPayPreFetchDataManager.prefetchData(CJPayPreFetchDataManager.TYPE_WEB, url);
            }
            Uri parse = Uri.parse(url);
            CJWebviewInfoBean cJWebviewInfoBean = new CJWebviewInfoBean(parse);
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            if (CJPayThemeManager.isSupportMultipleThemeForH5(url)) {
                intent.putExtra("key_is_support_multiple_theme", true);
            }
            if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                if (!queryParameterNames.contains("tp_aid")) {
                    url = url + "&tp_aid=" + CJPayHostInfo.aid;
                }
                if (!queryParameterNames.contains("tp_lang")) {
                    url = url + "&tp_lang=" + CJPayHostInfo.languageTypeStr;
                }
                if (!queryParameterNames.contains("tp_theme")) {
                    url = buildAddThemeUrl(url, intent);
                }
            } else {
                url = buildAddThemeUrl(url + "?tp_aid=" + CJPayHostInfo.aid + "&tp_lang=" + CJPayHostInfo.languageTypeStr, intent);
            }
            if (cJWebviewInfoBean.disableClose != 0) {
                intent.putExtra("key_disable_close", cJWebviewInfoBean.disableClose);
            }
            if (cJWebviewInfoBean.timeout != -1) {
                intent.putExtra("key_timeout", cJWebviewInfoBean.timeout);
            }
            if (cJWebviewInfoBean.canvasMode != 0) {
                intent.putExtra("key_canvas_mode", cJWebviewInfoBean.canvasMode);
            }
            if (!TextUtils.isEmpty(cJWebviewInfoBean.statusBarTextStyle)) {
                intent.putExtra("key_status_bar_text_style", cJWebviewInfoBean.statusBarTextStyle);
            }
        }
        if (h5ParamBuilder.getCanvasMode() != 0) {
            intent.putExtra("key_canvas_mode", h5ParamBuilder.getCanvasMode());
        }
        intent.putExtra("link", url);
        if (!TextUtils.isEmpty(h5ParamBuilder.getTitle())) {
            intent.putExtra("title", h5ParamBuilder.getTitle());
        }
        if (!intent.hasExtra("key_status_bar_text_style")) {
            intent.putExtra("key_status_bar_text_style", h5ParamBuilder.getStatusBarTextStyle());
        }
        intent.putExtra("show_title", h5ParamBuilder.isShowTitle());
        intent.putExtra("key_is_show_title_bar", h5ParamBuilder.isShowTitleBar());
        intent.putExtra("key_is_trans_title_bar", h5ParamBuilder.getIsTransTitleBar());
        intent.putExtra("key_background_color", h5ParamBuilder.getStatusBarColor());
        intent.putExtra("key_back_button_color", h5ParamBuilder.getBackButtonColor());
        intent.putExtra("key_is_need_transparent", h5ParamBuilder.isNeedTransparentActivity());
        intent.putExtra("key_show_loading", h5ParamBuilder.isShowLoading());
        intent.putExtra("key_screen_type", h5ParamBuilder.getScreenType());
        intent.putExtra("key_navigation_bar_color", h5ParamBuilder.getNavigationBarColor());
        intent.putExtra("key_from_dou_plus", h5ParamBuilder.isFromDouPlus());
        intent.putExtra("key_from_wx_independent_sign", h5ParamBuilder.isFromWxIndependentSign());
        intent.putExtra("key_wx_pay_is_hide_webview", h5ParamBuilder.getHideWebView());
        intent.putExtra("key_back_button_icon", h5ParamBuilder.getBackButtonIcon());
        intent.putExtra("key_title_text_color", h5ParamBuilder.getTitleTextColor());
        intent.putExtra("key_title_bar_bg_color", h5ParamBuilder.getTitleBarBgColor());
        intent.putExtra(CJ_PAY_REQUEST_TYPE, h5ParamBuilder.getRequestType());
        intent.putExtra(CJ_PAY_REQUEST_FORM_DATA, h5ParamBuilder.getFormData());
        intent.putExtra(CJPayH5CommonConfig.KEY_IS_FROM_BANNER, h5ParamBuilder.isFromBanner());
        intent.putExtra(CJPayH5CommonConfig.KEY_CALLBACK_ID, h5ParamBuilder.getCallbackId());
        intent.putExtra(CJ_PAY_ENTER_FROM, h5ParamBuilder.getEnterFrom());
        intent.putExtra(CJPayH5CommonConfig.KEY_EXTEND_PARAMS, h5ParamBuilder.getExtendParams());
        intent.putExtra(CJPayH5CommonConfig.KEY_PARAMS_HOST_BACK_URL, h5ParamBuilder.getHostBackUrl());
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            intent.putExtra("key_open_h5_context", ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).toString());
        }
        if (!TextUtils.isEmpty(h5ParamBuilder.getReferer())) {
            intent.putExtra("key_wx_pay_refer", h5ParamBuilder.getReferer());
        }
        goH5Time = System.currentTimeMillis();
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity, com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.core.app.ComponentActivity
    public void onCreate(Bundle bundle) {
        H5FixSwitchLanguage.doFix();
        this.pageLoadMonitor = new PageLoadMonitor();
        new CJPayH5Scheme.Builder().setSchemeView(this).create().handleScheme(getIntent());
        if (getIntent() != null) {
            paramCommonParams();
        }
        this.isFromBanner = getBooleanParam(CJPayH5CommonConfig.KEY_IS_FROM_BANNER, false);
        this.callbackId = getIntParam(CJPayH5CommonConfig.KEY_CALLBACK_ID, -1);
        boolean booleanParam = getBooleanParam("key_is_support_multiple_theme", false);
        this.isSupportMultipleTheme = booleanParam;
        if (booleanParam) {
            supportMultipleTheme();
        }
        setSwipeThemeType();
        updateScreenOrientation();
        super.onCreate(bundle);
        CJPayH5ActivityStack.addActivity(this);
        CJPayImmersedStatusBarUtils.adjustMaterialTheme(this);
        if (this.isNeedTransparentActivity) {
            if (this.h5PayScreenType != 1) {
                setHideStatusBar();
            }
            if (this.h5PayScreenType == 2) {
                setRequestedOrientation(0);
            }
        }
        this.mJsbModule = new CJJSBModule(this, this);
        if (this.mCustomWebView != null && CJPayJsDomainUtils.isWhiteUrl(this.url)) {
            b.a.a(this.mJsbModule, this.mCustomWebView.getWebView());
            ReportUtils.uploadLogJSBRegister(this.url, "0", getMerchantId(), getAppId());
            this.isRegisterJSB = true;
        } else {
            ReportUtils.uploadLogJSBRegister(this.url, "1", getMerchantId(), getAppId());
            uploadMonitorIllegalDomain(this.url);
        }
        initViewsH5();
        SwipeToFinishView swipeToFinishView = this.mSwipeToFinishView;
        if (swipeToFinishView != null && (this.disableClose == 1 || this.isFromWxIndependentSign)) {
            swipeToFinishView.setEnableSwipe(false);
        }
        if (this.timeout > 0) {
            this.mRootView.postDelayed(new Runnable(this) { // from class: com.android.ttcjpaysdk.base.h5.CJPayH5Activity.1
                final /* synthetic */ CJPayH5Activity this$0;

                {
                    this.this$0 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(this, CJPayH5Activity.class, "com.byted.broadcast.lite");
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (CJPayH5Activity.access$000(this.this$0) || this.this$0.isFinishing()) {
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put(NotificationCompat.CATEGORY_SERVICE, "web");
                    hashMap.put("action", "timeout");
                    CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_CALLBACK).setCallBackInfo(hashMap).notifyPayResult();
                    this.this$0.finish();
                }
            }, this.timeout * 1000);
        }
        initAllowCaptureScreen(this.url);
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity, com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        this.pageLoadMonitor.release();
        hideLoadingView();
        if (this.mCustomWebView != null && this.mJsbModule != null) {
            b.a.b(this.mJsbModule, this.mCustomWebView.getWebView());
            this.mJsbModule.release();
            this.mCustomWebView.releaseWebView();
            this.isRegisterJSB = false;
            this.mCustomWebView.saveDataToLocalStorage("ab_settings", "");
        }
        CallbackUtils.releaseAll();
        Map<String, CJPayHostInfo> map = hosts;
        if (map != null) {
            map.remove(this.originUrl + this.callbackId);
        }
    }

    private void paramCommonParams() {
        this.url = getStringParam("link");
        String stringParam = getStringParam(CJPayH5CommonConfig.KEY_LINK_ORIGIN);
        this.originUrl = stringParam;
        willMonitorEmptyUrl(stringParam);
        this.title = getStringParam("title");
        this.isShowTitle = getBooleanParam("show_title", true);
        this.isShowTitleBar = getBooleanParam("key_is_show_title_bar", true);
        this.isTransTitleBar = getStringParam("key_is_trans_title_bar");
        this.statusBarColor = getStringParam("key_background_color");
        this.statusBarTextStyle = getStringParam("key_status_bar_text_style");
        this.backButtonColor = getStringParam("key_back_button_color");
        this.backButtonIcon = getStringParam("key_back_button_icon");
        this.titleTextColor = getStringParam("key_title_text_color");
        this.titleBarBgColor = getStringParam("key_title_bar_bg_color");
        this.navigationBarColor = getStringParam("key_navigation_bar_color");
        this.isNeedTransparentActivity = getBooleanParam("key_is_need_transparent", false);
        this.isFromDouPlus = getBooleanParam("key_from_dou_plus", false);
        this.isFromWxIndependentSign = getBooleanParam("key_from_wx_independent_sign", false);
        this.showLoading = getBooleanParam("key_show_loading", true);
        this.h5PayScreenType = getIntParam("key_screen_type", 0);
        this.referer = getStringParam("key_wx_pay_refer");
        this.isHideWebView = getBooleanParam("key_wx_pay_is_hide_webview", false);
        this.mEnterFrom = getStringParam(CJ_PAY_ENTER_FROM);
        this.requestType = getStringParam(CJ_PAY_REQUEST_TYPE);
        this.postFormData = getStringParam(CJ_PAY_REQUEST_FORM_DATA);
        this.postUrl = getStringParam(POST_URL);
        this.isDisableH5History = getBooleanParam(DISABLE_H5_HISTORY, false);
        this.disableClose = getIntParam("key_disable_close", 0);
        this.timeout = getIntParam("key_timeout", -1);
        this.canvasMode = getIntParam("key_canvas_mode", 0);
        this.startH5ActivityToken = getStringParam("key_open_h5_context");
        setExtendParams(getStringParam(CJPayH5CommonConfig.KEY_EXTEND_PARAMS));
        this.hostBackUrl = getStringParam(CJPayH5CommonConfig.KEY_PARAMS_HOST_BACK_URL);
    }

    private void doReportEmptyUrl(String str) {
        try {
            JSONObject commonLogParams = CJPayParamsUtils.getCommonLogParams(getMerchantId(), getAppId());
            commonLogParams.put("url", str);
            CJPayCallBackCenter.getInstance().onEvent("wallet_rd_webview_url_empty", commonLogParams);
            CJPayCallBackCenter.getInstance().onMonitor("wallet_rd_webview_url_empty", commonLogParams);
        } catch (Throwable unused) {
        }
    }

    private void willMonitorEmptyUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            doReportEmptyUrl(str);
            return;
        }
        try {
            if (TextUtils.isEmpty(Uri.parse(str).getScheme()) || TextUtils.isEmpty(Uri.parse(str).getHost())) {
                doReportEmptyUrl(str);
            }
        } catch (Throwable unused) {
            doReportEmptyUrl(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void bindViews() {
        SwipeToFinishView swipeToFinishView = new SwipeToFinishView(this);
        this.mSwipeToFinishView = swipeToFinishView;
        setCJPaySwipeToFinishView(swipeToFinishView);
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_h5_root_view, "id", "cj_pay_h5_root_view")), ViewGroup.class, "com.byted.broadcast.lite");
        this.mRootView = viewGroup;
        setStatusBar(viewGroup);
        this.mTitleBar = (RelativeLayout) ZeusTransformUtils.preCheckCast(this.mRootView.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_titlebar_layout, "id", "cj_pay_titlebar_layout")), RelativeLayout.class, "com.byted.broadcast.lite");
        this.mWebViewParentView = this.mRootView.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_webview_layout, "id", "cj_pay_webview_layout"));
        CJPayJsBridgeWebView cJPayJsBridgeWebView = (CJPayJsBridgeWebView) ZeusTransformUtils.preCheckCast(this.mRootView.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_webview, "id", "cj_pay_webview")), CJPayJsBridgeWebView.class, "com.byted.broadcast.lite");
        this.mCustomWebView = cJPayJsBridgeWebView;
        cJPayJsBridgeWebView.setUserAgent(this.callbackId);
        this.mCustomWebView.setBackgroundColor(CJPayThemeUtils.getColor(this, ZeusTransformUtils.mapRes(R.attr.cj_pay_page_bg_color, "attr", "cj_pay_page_bg_color")));
        this.mWebViewParentView.setBackgroundColor(CJPayThemeUtils.getColor(this, ZeusTransformUtils.mapRes(R.attr.cj_pay_page_bg_color, "attr", "cj_pay_page_bg_color")));
        this.mCustomWebView.getWebView().setBackgroundColor(CJPayThemeUtils.getColor(this, ZeusTransformUtils.mapRes(R.attr.cj_pay_page_bg_color, "attr", "cj_pay_page_bg_color")));
        if ("0".equals(this.isTransTitleBar)) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, ZeusTransformUtils.mapRes(R.id.cj_pay_titlebar_layout, "id", "cj_pay_titlebar_layout"));
            this.mCustomWebView.setLayoutParams(layoutParams);
        } else {
            this.mTitleBar.setBackgroundColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_trans, "color", "cj_pay_color_trans")));
        }
        if (this.isShowTitleBar) {
            setTitleBarShow(true);
        } else {
            setTitleBarShow(false);
        }
        if (this.isNeedTransparentActivity) {
            if (this.h5PayScreenType == 1) {
                setAllBgColor(CJPayThemeUtils.getColor(this, ZeusTransformUtils.mapRes(R.attr.cj_pay_page_bg_color, "attr", "cj_pay_page_bg_color")));
            } else {
                setTitleBarShow(false);
                setAllBgColor(this.transparentColor);
            }
            this.mRootView.post(new Runnable(this) { // from class: com.android.ttcjpaysdk.base.h5.CJPayH5Activity.2
                final /* synthetic */ CJPayH5Activity this$0;

                {
                    this.this$0 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(this, CJPayH5Activity.class, "com.byted.broadcast.lite");
                }

                @Override // java.lang.Runnable
                public void run() {
                    CJPayH5Activity.access$100(this.this$0).setPadding(0, 0, 0, 0);
                    CJPayH5Activity.access$100(this.this$0).setFitsSystemWindows(false);
                    CJPayH5Activity.access$200(this.this$0).setPadding(0, CJPayImmersedStatusBarUtils.getStatusBarHeight(this.this$0), 0, 0);
                }
            });
        }
        if (!TextUtils.isEmpty(this.navigationBarColor) && Build.VERSION.SDK_INT >= 21) {
            getWindow().setNavigationBarColor(Color.parseColor(this.navigationBarColor));
        }
        this.mBackView = (ImageView) ZeusTransformUtils.preCheckCast(this.mRootView.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_back_view, "id", "cj_pay_back_view")), ImageView.class, "com.byted.broadcast.lite");
        this.mTitleView = (TextView) ZeusTransformUtils.preCheckCast(this.mRootView.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_title_view, "id", "cj_pay_title_view")), TextView.class, "com.byted.broadcast.lite");
        setTitleBarFromScheme();
        this.mLoadingView = (CJPayTextLoadingView) ZeusTransformUtils.preCheckCast(this.mRootView.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_text_loading_view, "id", "cj_pay_text_loading_view")), CJPayTextLoadingView.class, "com.byted.broadcast.lite");
        CJPayNetworkErrorView cJPayNetworkErrorView = (CJPayNetworkErrorView) ZeusTransformUtils.preCheckCast(this.mRootView.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_view_network_error_view, "id", "cj_pay_view_network_error_view")), CJPayNetworkErrorView.class, "com.byted.broadcast.lite");
        this.mCJPayNetworkErrorView = cJPayNetworkErrorView;
        cJPayNetworkErrorView.setOnRefreshBenClickListener(new CJPayNetworkErrorView.OnRefreshBenClickListener(this) { // from class: com.android.ttcjpaysdk.base.h5.CJPayH5Activity.3
            final /* synthetic */ CJPayH5Activity this$0;

            {
                this.this$0 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(this, CJPayH5Activity.class, "com.byted.broadcast.lite");
            }

            @Override // com.android.ttcjpaysdk.base.h5.widget.CJPayNetworkErrorView.OnRefreshBenClickListener
            public void onRefreshClick() {
                if (CJPayBasicUtils.isNetworkAvailable(this.this$0)) {
                    CJPayH5Activity.access$300(this.this$0);
                    if (CJPayH5Activity.access$400(this.this$0)) {
                        CJPayH5Activity.access$500(this.this$0).setVisibility(0);
                        return;
                    }
                    return;
                }
                CJPayH5Activity.access$600(this.this$0);
            }
        });
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.mCJPayNetworkErrorView.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams2.topMargin = CJPayBasicUtils.dipToPX(this, 44.0f);
        this.mCJPayNetworkErrorView.setLayoutParams(layoutParams2);
        this.mBackView.setOnClickListener(new View.OnClickListener(this) { // from class: com.android.ttcjpaysdk.base.h5.CJPayH5Activity.4
            final /* synthetic */ CJPayH5Activity this$0;

            {
                this.this$0 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(this, CJPayH5Activity.class, "com.byted.broadcast.lite");
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.this$0.onBackPressed();
            }
        });
        initTitleBarDoubleTap();
        if (CJPayCallBackCenter.getInstance().getObserver() != null) {
            CJPayCallBackCenter.getInstance().getObserver().onWebViewInit(new WeakReference<>(this.mCustomWebView.getWebView()));
        }
        setBackgroundColor();
        setCanvasMode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setBackgroundColor() {
        if (TextUtils.isEmpty(this.statusBarColor) || !"1".equals(this.isTransTitleBar) || this.mRootView == null) {
            return;
        }
        try {
            CJPayThemeManager.getInstance().setStatusBar(this, this.mRootView, this.isSupportMultipleTheme);
            this.mRootView.setBackgroundColor(Color.parseColor(this.statusBarColor));
        } catch (Exception unused) {
        }
    }

    private void setCanvasMode() {
        if (this.canvasMode == 1) {
            setTitleBarShow(false);
            this.mRootView.post(new Runnable(this) { // from class: com.android.ttcjpaysdk.base.h5.CJPayH5Activity.5
                final /* synthetic */ CJPayH5Activity this$0;

                {
                    this.this$0 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(this, CJPayH5Activity.class, "com.byted.broadcast.lite");
                }

                @Override // java.lang.Runnable
                public void run() {
                    CJPayH5Activity.access$100(this.this$0).setPadding(0, 0, 0, 0);
                    CJPayH5Activity.access$100(this.this$0).setFitsSystemWindows(false);
                    CJPayH5Activity.access$200(this.this$0).setPadding(0, CJPayImmersedStatusBarUtils.getStatusBarHeight(this.this$0), 0, 0);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setTitleBarFromScheme() {
        Bitmap drawTitleBarLeftIcon;
        if (ILivePushWrapper.ClickTypeWrapper.CLOSE.equals(this.backButtonIcon)) {
            this.mBackView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_titlebar_left_close, "drawable", "cj_pay_icon_titlebar_left_close"));
        }
        if (!TextUtils.isEmpty(this.backButtonColor) && (drawTitleBarLeftIcon = CJPayH5ConfigUtils.drawTitleBarLeftIcon(this, this.backButtonIcon, this.backButtonColor, CJPayBasicUtils.dipToPX(this, 24.0f), CJPayBasicUtils.dipToPX(this, 24.0f))) != null) {
            this.mBackView.setImageBitmap(drawTitleBarLeftIcon);
        }
        if (!TextUtils.isEmpty(this.titleTextColor)) {
            try {
                this.mTitleView.setTextColor(Color.parseColor(this.titleTextColor));
            } catch (Exception unused) {
            }
        }
        if (!TextUtils.isEmpty(this.titleBarBgColor)) {
            try {
                this.mTitleBar.setBackgroundColor(Color.parseColor(this.titleBarBgColor));
            } catch (Exception unused2) {
            }
        }
        if ("dark".equals(this.statusBarTextStyle)) {
            CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(this, this.mRootView, false);
        }
    }

    private void setAllBgColor(int i) {
        try {
            this.mSwipeToFinishView.setBackgroundColor(this.transparentColor);
            this.mRootView.setBackgroundColor(i);
            this.mWebViewParentView.setBackgroundColor(i);
            this.mCustomWebView.setBackgroundColor(i);
            this.mCustomWebView.getWebView().setBackgroundColor(i);
        } catch (Exception unused) {
        }
    }

    private void setAllBgColor(String str) {
        try {
            setAllBgColor(Color.parseColor(str));
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initTitleBarDoubleTap() {
        new GestureDetector((Context) this, (GestureDetector.OnGestureListener) new GestureDetector.SimpleOnGestureListener(this) { // from class: com.android.ttcjpaysdk.base.h5.CJPayH5Activity.6
            final /* synthetic */ CJPayH5Activity this$0;

            {
                this.this$0 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(this, CJPayH5Activity.class, "com.byted.broadcast.lite");
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                CJPayH5Activity.access$700(this.this$0).scrollTop();
                return super.onDoubleTap(motionEvent);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initViewsH5() {
        if (this.isShowTitle) {
            this.mTitleView.setText(TextUtils.isEmpty(this.title) ? "" : this.title);
        } else {
            this.mTitleView.setText("");
        }
        if (this.isHideWebView && this.mWebViewParentView.getLayoutParams() != null) {
            this.mWebViewParentView.getLayoutParams().height = 1;
            this.mWebViewParentView.getLayoutParams().width = 1;
        }
        if (CJPayBasicUtils.isNetworkAvailable(this)) {
            initWebView();
        } else {
            showNoNetView();
        }
    }

    private void startLoadingTime(String str) {
        this.startTime = System.currentTimeMillis();
    }

    private void finishLoadingTime(String str) {
        long currentTimeMillis = System.currentTimeMillis() - this.startTime;
        Uri parse = Uri.parse(str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", parse.getScheme() + "://" + parse.getHost() + parse.getPath());
            jSONObject.put("load_time", currentTimeMillis);
            CJPayCallBackCenter.getInstance().onMonitor("wallet_rd_webview_loading_time", jSONObject);
        } catch (Exception unused) {
        }
    }

    private void uploadMonitorIllegalDomain(String str) {
        try {
            Uri parse = Uri.parse(str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", parse.getScheme() + "://" + parse.getHost() + parse.getPath());
            CJPayCallBackCenter.getInstance().onMonitor("wallet_rd_webview_illegal_domain", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initWebView() {
        CJPayTextLoadingView cJPayTextLoadingView;
        startLoadingTime(this.url);
        dismissAllAbnormalViews();
        if (this.showLoading) {
            this.isActivateDOU = false;
            Iterator<String> it = CJPaySettingsManager.getInstance().getBrandPromotion().douyin_loading_url.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (this.url.contains((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))) {
                    this.showDouyinBrandLoading = true;
                    this.isActivateDOU = true;
                    break;
                }
            }
            if (this.showDouyinBrandLoading) {
                if (!CJPayDyBrandLoadingUtils.INSTANCE.showLoading(this, "") && (cJPayTextLoadingView = this.mLoadingView) != null) {
                    cJPayTextLoadingView.show();
                }
            } else {
                showLoadingView();
            }
        } else {
            hideLoadingView();
        }
        registerBridgeEvent();
        b.a.a(this.mCustomWebView.getWebView(), new WebViewClient(this) { // from class: com.android.ttcjpaysdk.base.h5.CJPayH5Activity.7
            final /* synthetic */ CJPayH5Activity this$0;

            {
                this.this$0 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(this, CJPayH5Activity.class, "com.byted.broadcast.lite");
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
            /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
            @Override // android.webkit.WebViewClient
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onPageFinished(android.webkit.WebView r7, java.lang.String r8) {
                /*
                    Method dump skipped, instructions count: 364
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.h5.CJPayH5Activity.AnonymousClass7.onPageFinished(android.webkit.WebView, java.lang.String):void");
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                try {
                    JSONObject commonLogParams = CJPayParamsUtils.getCommonLogParams(this.this$0.getMerchantId(), this.this$0.getAppId());
                    commonLogParams.put("error_code", i);
                    commonLogParams.put("error_desc", str);
                    commonLogParams.put("url", str2);
                    CJPayCallBackCenter.getInstance().onEvent("wallet_rd_h5_webview_error", commonLogParams);
                } catch (Exception unused) {
                }
                CJPayH5Activity.access$1002(this.this$0, true);
                if (CJPayBasicUtils.isNetworkAvailable(this.this$0)) {
                    if (Build.VERSION.SDK_INT >= 23) {
                        return;
                    }
                    if (i == -10 && "bytedance://dispatch_message/".equals(str2)) {
                        return;
                    }
                    CJPayH5Activity.access$1600(this.this$0, i, webView.getUrl());
                    return;
                }
                CJPayH5Activity.access$600(this.this$0);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, "com.byted.broadcast.lite");
                super.onReceivedError(webView, webResourceRequest2, webResourceError);
                try {
                    JSONObject commonLogParams = CJPayParamsUtils.getCommonLogParams(this.this$0.getMerchantId(), this.this$0.getAppId());
                    commonLogParams.put("error_code", webResourceError.getErrorCode());
                    commonLogParams.put("error_desc", webResourceError.getDescription().toString());
                    commonLogParams.put("url", webResourceRequest2.getUrl().toString());
                    CJPayCallBackCenter.getInstance().onEvent("wallet_rd_h5_webview_error", commonLogParams);
                } catch (Exception unused) {
                }
                if (webResourceRequest2.isForMainFrame()) {
                    CJPayH5Activity.access$1002(this.this$0, true);
                    if (CJPayBasicUtils.isNetworkAvailable(this.this$0)) {
                        CJPayH5Activity.access$1600(this.this$0, webResourceError == null ? -1 : webResourceError.getErrorCode(), webView.getUrl());
                    } else {
                        CJPayH5Activity.access$600(this.this$0);
                    }
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, "com.byted.broadcast.lite");
                try {
                    JSONObject commonLogParams = CJPayParamsUtils.getCommonLogParams(this.this$0.getMerchantId(), this.this$0.getAppId());
                    commonLogParams.put("error_code", webResourceResponse.getStatusCode() + "");
                    commonLogParams.put("url", webResourceRequest2.getUrl().toString());
                    CJPayCallBackCenter.getInstance().onEvent("wallet_rd_h5_resources_load_error", commonLogParams);
                    CJPayCallBackCenter.getInstance().onMonitor("wallet_rd_h5_resources_load_error", commonLogParams);
                } catch (Exception unused) {
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                CJPayH5Activity.access$1700(this.this$0).start(str, this.this$0.getAppId(), this.this$0.getMerchantId());
                if (CJPayH5Activity.isFirstGoH5) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        long currentTimeMillis = System.currentTimeMillis() - CJPayH5Activity.goH5Time;
                        jSONObject.put("time", currentTimeMillis);
                        CJPayCallBackCenter.getInstance().onMonitor("wallet_rd_webview_first_init_time", jSONObject);
                        JSONObject commonLogParams = CJPayParamsUtils.getCommonLogParams(this.this$0.getMerchantId(), this.this$0.getAppId());
                        commonLogParams.put("time", String.valueOf(currentTimeMillis));
                        CJPayCallBackCenter.getInstance().onEvent("wallet_rd_webview_first_init_time", commonLogParams);
                    } catch (Exception unused) {
                    }
                    boolean unused2 = CJPayH5Activity.isFirstGoH5 = false;
                }
                CJPayH5Activity.access$1002(this.this$0, false);
                super.onPageStarted(webView, str, bitmap);
                CJPayH5Activity.access$2000(this.this$0, str);
                if (str.contains("wx.tenpay.com")) {
                    CJPayH5Activity.access$2102(this.this$0, true);
                    try {
                        CJPayCallBackCenter.getInstance().onEvent("wallet_rd_wx_h5pay_webview_start", CJPayParamsUtils.getCommonLogParams(this.this$0.getMerchantId(), this.this$0.getAppId()));
                    } catch (Exception unused3) {
                    }
                }
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                WebResourceResponse shouldInterceptRequestByUrl;
                if (str.contains("..")) {
                    return super.shouldInterceptRequest(webView, str);
                }
                if (CJPayH5Activity.access$2200(this.this$0, str) && CJPayH5Activity.access$2300(this.this$0, str)) {
                    CJPayH5Activity.access$2400(this.this$0);
                    return super.shouldInterceptRequest(webView, str);
                }
                ICJPayGeckoService iCJPayGeckoService = (ICJPayGeckoService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayGeckoService.class), ICJPayGeckoService.class, "com.byted.broadcast.lite");
                if (iCJPayGeckoService != null && (shouldInterceptRequestByUrl = iCJPayGeckoService.shouldInterceptRequestByUrl(webView, str, this.this$0)) != null) {
                    this.this$0.uploadIsHintOfflineResource(1, str);
                    return shouldInterceptRequestByUrl;
                }
                this.this$0.uploadIsHintOfflineResource(0, str);
                return super.shouldInterceptRequest(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (str != null && b.a.a(str)) {
                    return b.a.a(webView, str);
                }
                if (CJPayH5Activity.access$2500(this.this$0, str)) {
                    EventManager.INSTANCE.notify(new CJPayQuickBindCardCallbackEvent());
                    this.this$0.finish();
                    return true;
                }
                if (this.this$0.isSupportScheme(str)) {
                    try {
                        new CJPayH5Scheme.Builder().setContext(this.this$0).setSchemeUri(str).setHostInfo(CJPayHostInfo.toJson(this.this$0.getHostInfo())).create().openH5ByScheme();
                        return true;
                    } catch (Exception unused) {
                    }
                }
                if (str.startsWith("tel:") && CJPayH5Activity.access$700(this.this$0) != null && CJPayH5Activity.access$700(this.this$0).getWebView() != null && CJPayJsDomainUtils.isWhiteUrl(CJPayH5Activity.access$700(this.this$0).getWebView().getUrl())) {
                    try {
                        ZeusTransformUtils.startActivity(this.this$0, new Intent("android.intent.action.VIEW", Uri.parse(str)), "com.byted.broadcast.lite");
                    } catch (Exception unused2) {
                    }
                    return true;
                }
                if (str.startsWith("weixin://")) {
                    if (CJPayH5Activity.access$2600(this.this$0)) {
                        CJPayH5Activity.access$2702(this.this$0, true);
                    } else {
                        CJPayH5Activity.access$2802(this.this$0, true);
                    }
                    try {
                        CJPayCallBackCenter.getInstance().onEvent("wallet_rd_wx_h5pay_open_wx", CJPayParamsUtils.getCommonLogParams(this.this$0.getMerchantId(), this.this$0.getAppId()));
                    } catch (Exception unused3) {
                    }
                    try {
                        ZeusTransformUtils.startActivity(this.this$0, new Intent("android.intent.action.VIEW", Uri.parse(str)), "com.byted.broadcast.lite");
                        return true;
                    } catch (Exception unused4) {
                        GeneratePluginActivity generatePluginActivity = this.this$0;
                        CJPayBasicUtils.displayToast((Context) generatePluginActivity, ZeusTransformUtils.getResources(generatePluginActivity, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_wx_un_install, "string", "cj_pay_wx_un_install")));
                        return true;
                    }
                }
                if (str.startsWith("alipays://") || str.startsWith("alipay")) {
                    try {
                        ZeusTransformUtils.startActivity(this.this$0, new Intent("android.intent.action.VIEW", Uri.parse(str)), "com.byted.broadcast.lite");
                    } catch (Exception unused5) {
                    }
                    return true;
                }
                if (("4.4.3".equals(Build.VERSION.RELEASE) || "4.4.4".equals(Build.VERSION.RELEASE)) && str.contains("wx.tenpay.com")) {
                    return false;
                }
                if (!TextUtils.isEmpty(CJPayH5Activity.access$2900(this.this$0))) {
                    if (str.contains(CJPayH5Activity.access$2900(this.this$0) + CJPayH5Activity.CJ_PAY_REFERER_SUFFIX_FOR_JSB)) {
                        if (this.this$0.mReqWxPayCallbackContext != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("code", 1);
                                this.this$0.mReqWxPayCallbackContext.a(com.bytedance.sdk.bridge.model.BridgeResult.a.a(jSONObject));
                                this.this$0.finish();
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                            return true;
                        }
                        CJPayH5Activity.access$3000(this.this$0);
                        if (CJPayH5Activity.access$2100(this.this$0)) {
                            CJPayH5Activity.access$2102(this.this$0, false);
                            CJPayCallBackCenter.getInstance().setResultCode(0);
                            this.this$0.finish();
                        }
                        return true;
                    }
                }
                if (CJPayH5Activity.access$700(this.this$0) != null && CJPayH5Activity.access$700(this.this$0).getWebView() != null) {
                    CJPayH5Activity cJPayH5Activity = this.this$0;
                    CJPayH5Activity.access$2000(cJPayH5Activity, CJPayH5Activity.access$700(cJPayH5Activity).getWebView().getUrl());
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
        CJPayJsBridgeWebChromeClient cJPayJsBridgeWebChromeClient = new CJPayJsBridgeWebChromeClient(this);
        this.mChromeClient = cJPayJsBridgeWebChromeClient;
        this.mCustomWebView.setWebChromeClient(cJPayJsBridgeWebChromeClient);
        this.mCustomWebView.setHeaderParams(CJPayWebViewUtils.getHeaderParams(this, this.referer));
        if ("post".equals(this.requestType)) {
            this.mCustomWebView.postUrl(this.postUrl, this.postFormData);
            return;
        }
        if (this.url.contains("wx.tenpay.com") && (("4.4.3".equals(Build.VERSION.RELEASE) || "4.4.4".equals(Build.VERSION.RELEASE)) && this.mFirstVisitWXH5PayUrl)) {
            WebView webView = this.mCustomWebView.getWebView();
            webView.loadDataWithBaseURL(TextUtils.isEmpty(this.referer) ? "https://tp-pay.snssdk.com" : this.referer, "<script>window.location.href=\"" + this.url + "\";</script>", "text/html", "utf-8", null);
            this.mFirstVisitWXH5PayUrl = false;
        } else {
            Uri parse = Uri.parse(this.url);
            if ("file".equals(parse.getScheme())) {
                finish();
                return;
            }
            if ("http".equals(parse.getScheme()) && CJPayHostInfo.serverType == 1) {
                this.url = this.url.replaceFirst("http", "https");
            }
            String replaceWebViewUrlDomain = CJPayParamsUtils.replaceWebViewUrlDomain(this.url);
            this.url = replaceWebViewUrlDomain;
            this.pageLoadMonitor.start(replaceWebViewUrlDomain, getAppId(), getMerchantId());
            this.mCustomWebView.loadUrl(this.url);
        }
        this.killTransH5Timer = new CountDownTimer(this, this.isFromWxIndependentSign ? 10000L : PushUIConfigWrapper.dismissTime, 1000L) { // from class: com.android.ttcjpaysdk.base.h5.CJPayH5Activity.8
            final /* synthetic */ CJPayH5Activity this$0;

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }

            {
                this.this$0 = (CJPayH5Activity) ZeusTransformUtils.wrapperContextForParams(this, CJPayH5Activity.class, "com.byted.broadcast.lite");
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (!CJPayH5Activity.access$2800(this.this$0)) {
                    this.this$0.finish();
                }
                if (CJPayH5Activity.access$2600(this.this$0)) {
                    this.this$0.finish();
                }
            }
        };
        if (!TextUtils.isEmpty(this.referer) || this.isFromWxIndependentSign) {
            this.killTransH5Timer.start();
        }
    }

    private void handleJsbWhiteList(String str) {
        CJPayJsBridgeWebView cJPayJsBridgeWebView = this.mCustomWebView;
        if (cJPayJsBridgeWebView == null || cJPayJsBridgeWebView.getWebView() == null) {
            return;
        }
        if (CJPayJsDomainUtils.isWhiteUrl(str)) {
            if (this.isRegisterJSB) {
                return;
            }
            b.a.a(this.mJsbModule, this.mCustomWebView.getWebView());
            this.isRegisterJSB = true;
            return;
        }
        b.a.b(this.mJsbModule, this.mCustomWebView.getWebView());
        this.isRegisterJSB = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return executeOnKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void onBackPressed() {
        boolean executeOnBackPressed = executeOnBackPressed();
        EventManager.INSTANCE.notify(new CJPayFinishH5ActivityEvent(this.mEnterFrom));
        EventManager.INSTANCE.notifyNow(new CJPayCloseFrontCounterActivityEvent(this.startH5ActivityToken));
        if (this.isActivateDOU) {
            this.isActivateDOU = false;
            EventManager.INSTANCE.notify(new CJPayFinishH5ActivateEvent("-2", "", "", ""));
        }
        if (executeOnBackPressed) {
            return;
        }
        EventManager.INSTANCE.notifyNow(new CJPayFinishH5ActivityFastPayEvent(this.mEnterFrom));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean executeOnKeyDown(int i, KeyEvent keyEvent) {
        int i2;
        if (i == 4) {
            CJPayInputKeyboardHelper.hideSystemKeyboard(this);
            if (!TextUtils.isEmpty(this.url) && this.url.contains("wx.tenpay.com")) {
                updateScreenOrientation();
            }
            if (this.mIsWxH5Pay) {
                this.mIsWxH5Pay = false;
                CJPayCallBackCenter.getInstance().setResultCode(0);
                finish();
                return true;
            }
            CJPayJsBridgeWebView cJPayJsBridgeWebView = this.mCustomWebView;
            if (cJPayJsBridgeWebView != null) {
                cJPayJsBridgeWebView.sendNotification("", "click.backbutton");
            }
            if (!canSwipeBack()) {
                return true;
            }
            if ((!TextUtils.isEmpty(this.mBackBlockTipStr) || !TextUtils.isEmpty(this.mBackBlockTitleStr)) && (((i2 = this.mPolicyStr) == 1 && !this.mIsBackBlogDialogShow) || (i2 != 1 && i2 != 2))) {
                if (i2 == 1) {
                    this.mIsBackBlogDialogShow = true;
                }
                showBackBlockDialog(this.mBackBlockTitleStr, this.mBackBlockTipStr);
                return true;
            }
            CJPayJsBridgeWebView cJPayJsBridgeWebView2 = this.mCustomWebView;
            if (cJPayJsBridgeWebView2 != null && cJPayJsBridgeWebView2.canGoBack() && !this.isDisableH5History) {
                this.mCustomWebView.goBack();
                return true;
            }
            return super.onKeyDown(i, keyEvent);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean executeOnBackPressed() {
        int i;
        CJPayInputKeyboardHelper.hideSystemKeyboard(this);
        if (!TextUtils.isEmpty(this.url) && this.url.contains("wx.tenpay.com")) {
            updateScreenOrientation();
        }
        if (this.mIsWxH5Pay) {
            this.mIsWxH5Pay = false;
            CJPayCallBackCenter.getInstance().setResultCode(0);
            finish();
            return false;
        }
        CJPayJsBridgeWebView cJPayJsBridgeWebView = this.mCustomWebView;
        if (cJPayJsBridgeWebView != null) {
            cJPayJsBridgeWebView.sendNotification("", "click.backbutton");
        }
        if (this.isBlockNativeBack || !canSwipeBack()) {
            return false;
        }
        if ((!TextUtils.isEmpty(this.mBackBlockTipStr) || !TextUtils.isEmpty(this.mBackBlockTitleStr)) && (((i = this.mPolicyStr) == 1 && !this.mIsBackBlogDialogShow) || (i != 1 && i != 2))) {
            if (i == 1) {
                this.mIsBackBlogDialogShow = true;
            }
            showBackBlockDialog(this.mBackBlockTitleStr, this.mBackBlockTipStr);
            return true;
        }
        CJPayJsBridgeWebView cJPayJsBridgeWebView2 = this.mCustomWebView;
        if (cJPayJsBridgeWebView2 != null && cJPayJsBridgeWebView2.canGoBack() && !this.isDisableH5History) {
            this.mCustomWebView.goBack();
            return false;
        }
        if (isExecuteNotify()) {
            CJPayCallBackCenter.getInstance().notifyPayResult();
        }
        finish();
        return false;
    }

    private boolean canSwipeBack() {
        if (this.isNeedTransparentActivity) {
            return (this.isFromDouPlus || this.isFromWxIndependentSign) ? false : true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity, com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        super.onResume();
        CJPayJsBridgeWebView cJPayJsBridgeWebView = this.mCustomWebView;
        if (cJPayJsBridgeWebView != null) {
            cJPayJsBridgeWebView.onResume();
            this.mCustomWebView.resumeTimers();
        }
        if (this.mIsWxH5Pay) {
            this.mIsWxH5Pay = false;
            CJPayCallBackCenter.getInstance().setResultCode(0);
            finish();
        }
        try {
            Uri parse = Uri.parse(this.url);
            CJPayPerformance.getInstance().startKeepPage(parse.getHost() + parse.getPath());
        } catch (Exception unused) {
        }
        if (this.isAllowCapture) {
            CJPayActivityManager.allowCaptureScreen(this);
        } else {
            CJPayActivityManager.disallowCaptureScreen(this);
        }
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void onVisible() {
        super.onVisible();
        if (this.mCustomWebView != null && this.isH5LoadFinished && this.mNotifyH5Visibility) {
            e.a.a("ttcjpay.visible", (JSONObject) null, this.mCustomWebView.getWebView());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onPause() {
        if (this.mCustomWebView != null) {
            if (this.mNotifyH5Visibility) {
                e.a.a("ttcjpay.invisible", (JSONObject) null, this.mCustomWebView.getWebView());
            }
            this.mCustomWebView.onPause();
        }
        super.onPause();
        try {
            Uri parse = Uri.parse(this.url);
            CJPayPerformance.getInstance().endKeepPage(parse.getHost() + parse.getPath());
        } catch (Exception unused) {
        }
        if (this.isAllowCapture) {
            return;
        }
        CJPayActivityManager.allowCaptureScreen(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.isNeedTransparentActivity && this.h5PayScreenType == 2 && this.isH5LoadFinished) {
            CJPayJsBridgeWebView cJPayJsBridgeWebView = this.mCustomWebView;
            cJPayJsBridgeWebView.setVisibility(cJPayJsBridgeWebView.getVisibility() == 0 ? 8 : 0);
            CJPayImmersedStatusBarUtils.adjustMaterialTheme(this);
            setHideStatusBar();
        }
    }

    private void setTitleBarShow(boolean z) {
        RelativeLayout relativeLayout = this.mTitleBar;
        if (relativeLayout != null) {
            if (z) {
                relativeLayout.setVisibility(0);
            } else {
                relativeLayout.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String getStringParam(java.lang.String r3) {
        /*
            r2 = this;
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r1 = ""
            if (r0 != 0) goto La
        L8:
            r3 = r1
            goto L33
        La:
            android.content.Intent r0 = r2.getIntent()
            boolean r0 = r0.hasExtra(r3)
            if (r0 == 0) goto L1d
            android.content.Intent r0 = r2.getIntent()
            java.lang.String r3 = r0.getStringExtra(r3)
            goto L33
        L1d:
            android.content.Intent r0 = r2.getIntent()
            android.net.Uri r0 = r0.getData()
            if (r0 == 0) goto L8
            android.content.Intent r0 = r2.getIntent()
            android.net.Uri r0 = r0.getData()
            java.lang.String r3 = r0.getQueryParameter(r3)
        L33:
            if (r3 != 0) goto L36
            goto L37
        L36:
            r1 = r3
        L37:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.h5.CJPayH5Activity.getStringParam(java.lang.String):java.lang.String");
    }

    private int getIntParam(String str, int i) {
        if (getIntent() == null) {
            return i;
        }
        if (getIntent().hasExtra(str)) {
            return getIntent().getIntExtra(str, i);
        }
        if (getIntent().getData() != null) {
            try {
                return Integer.parseInt(getIntent().getData().getQueryParameter(str));
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public boolean getBooleanParam(String str, boolean z) {
        if (getIntent() == null) {
            return z;
        }
        if (getIntent().hasExtra(str)) {
            return getIntent().getBooleanExtra(str, z);
        }
        if (getIntent().getData() != null) {
            String queryParameter = getIntent().getData().getQueryParameter(str);
            try {
                if (!TextUtils.isEmpty(queryParameter)) {
                    return Boolean.parseBoolean(queryParameter);
                }
            } catch (Exception unused) {
            }
        }
        return z;
    }

    private void dismissAllAbnormalViews() {
        hideLoadingView();
        CJPayNetworkErrorView cJPayNetworkErrorView = this.mCJPayNetworkErrorView;
        if (cJPayNetworkErrorView != null) {
            cJPayNetworkErrorView.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showEmptyView(int i, String str) {
        if (this.isFaceCallback) {
            return;
        }
        hideLoadingView();
        CJPayNetworkErrorView cJPayNetworkErrorView = this.mCJPayNetworkErrorView;
        if (cJPayNetworkErrorView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(cJPayNetworkErrorView.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams.topMargin = CJPayBasicUtils.dipToPX(this, 0.0f);
            this.mCJPayNetworkErrorView.setLayoutParams(layoutParams);
            this.mCJPayNetworkErrorView.setVisibility(0);
        }
        if (TextUtils.isEmpty(this.statusBarColor) || !"1".equals(this.isTransTitleBar) || this.mRootView == null) {
            return;
        }
        CJPayThemeManager.getInstance().setStatusBar(this, this.mRootView, this.isSupportMultipleTheme);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showNoNetView() {
        hideLoadingView();
        CJPayNetworkErrorView cJPayNetworkErrorView = this.mCJPayNetworkErrorView;
        if (cJPayNetworkErrorView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(cJPayNetworkErrorView.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams.topMargin = CJPayBasicUtils.dipToPX(this, 0.0f);
            this.mCJPayNetworkErrorView.setLayoutParams(layoutParams);
            this.mCJPayNetworkErrorView.setVisibility(0);
        }
        if (TextUtils.isEmpty(this.statusBarColor) || !"1".equals(this.isTransTitleBar) || this.mRootView == null) {
            return;
        }
        CJPayThemeManager.getInstance().setStatusBar(this, this.mRootView, this.isSupportMultipleTheme);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void showBackBlockDialog(java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.h5.CJPayH5Activity.showBackBlockDialog(java.lang.String, java.lang.String):void");
    }

    private boolean isAutoDismissAllAbnormalViews(String str) {
        String settingsInfo = CJPaySettingsManager.getInstance().getSettingsInfo("cjpay_loading_path");
        ArrayList arrayList = new ArrayList();
        if (settingsInfo != null && !settingsInfo.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray(settingsInfo);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
            } catch (Exception unused) {
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.isEmpty()) {
            arrayList2.addAll(Arrays.asList("/usercenter", "/cashdesk_withdraw", "/withdraw/faq", "/feoffline/cpay/apply/router", "/cardbind", "/finance_union_passport"));
        }
        arrayList2.addAll(arrayList);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (str.contains((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))) {
                return false;
            }
        }
        return true;
    }

    private void initAllowCaptureScreen(String str) {
        String settingsInfo = CJPaySettingsManager.getInstance().getSettingsInfo("cjpay_disallow_capture_screen_path");
        String path = Uri.parse(str).getPath();
        if (path != null && settingsInfo != null && !settingsInfo.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray(settingsInfo);
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (jSONArray.getString(i).equals(path)) {
                        setAllowCapture(false);
                        return;
                    }
                }
            } catch (Exception unused) {
            }
        }
        setAllowCapture(true);
    }

    public void setAllowCapture(boolean z) {
        this.isAllowCapture = z;
    }

    public String getPageId() {
        return this.mPageId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void finish() {
        super.finish();
        if (!this.isDisableAnimation) {
            if (this.url.contains("wx.tenpay.com") || (this.isNeedTransparentActivity && this.h5PayScreenType != 1)) {
                CJPayActivityUtils.executeActivityFadeInOrOutAnimation(this);
                return;
            } else {
                CJPayActivityUtils.executeActivityAddOrRemoveAnimation(this);
                return;
            }
        }
        overridePendingTransition(0, 0);
    }

    private void updateScreenOrientation() {
        setRequestedOrientation(3);
    }

    public void setIsFirstJsResourceIntercept(boolean z) {
        this.mIsFirstJsResourceIntercept = z;
    }

    public boolean getIsFirstJsResourceIntercept() {
        return this.mIsFirstJsResourceIntercept;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        CJPayJsBridgeWebChromeClient cJPayJsBridgeWebChromeClient = this.mChromeClient;
        if (cJPayJsBridgeWebChromeClient != null) {
            cJPayJsBridgeWebChromeClient.onRequestPermissionsResult(i, strArr, iArr);
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        OnActivityResultCallback onActivityResultCallback;
        super.onActivityResult(i, i2, intent);
        SparseArray<OnActivityResultCallback> sparseArray = this.onActivityResultCallbackMap;
        if (sparseArray != null && (onActivityResultCallback = (OnActivityResultCallback) ZeusTransformUtils.preCheckCast(sparseArray.get(i), OnActivityResultCallback.class, "com.byted.broadcast.lite")) != null) {
            onActivityResultCallback.onActivityResult(i, i2, intent);
            this.onActivityResultCallbackMap.remove(i);
        }
        CJPayJsBridgeWebChromeClient cJPayJsBridgeWebChromeClient = this.mChromeClient;
        if (cJPayJsBridgeWebChromeClient != null) {
            cJPayJsBridgeWebChromeClient.onActivityResult(i, i2, intent);
        }
    }

    private boolean isExecuteNotify() {
        if (CJPayCallBackCenter.getInstance().getPayResult() == null || this.isFromBanner) {
            return false;
        }
        int code = CJPayCallBackCenter.getInstance().getPayResult().getCode();
        return code == 202 || code == 201 || code == 200;
    }

    public void setCallBackInfo(Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (CJPayCallBackCenter.getInstance() != null) {
            CJPayCallBackCenter.getInstance().setCallBackInfo(map2);
        }
    }

    public void setDisableH5History(boolean z) {
        this.isDisableH5History = z;
    }

    private void registerBridgeEvent() {
        if (this.mCustomWebView != null) {
            b.a.a("ttcjpay.receiveSDKNotification", "public");
            b.a.a("ttcjpay.visible", "public");
            b.a.a("ttcjpay.invisible", "public");
        }
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public Map<String, String> updateWebviewTitle(String str, String str2) {
        String str3;
        RelativeLayout relativeLayout = this.mTitleBar;
        int i = 1;
        if (relativeLayout == null) {
            str3 = "mTitleBar is null";
        } else if (str != null) {
            relativeLayout.setVisibility(0);
            this.mTitleView.setText(str);
            this.titleFromBridge = str;
            str3 = "";
            i = 0;
        } else {
            str3 = "title is null";
        }
        HashMap hashMap = new HashMap();
        hashMap.put("code", i + "");
        hashMap.put("message", str3);
        return hashMap;
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void updateWebviewInfo(String str) {
        if (a.a(str)) {
            str = "";
        }
        this.mPageId = str;
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void upateSwitchDragback(int i) {
        boolean z = (i == 1 || this.disableClose != 0 || this.isFromWxIndependentSign) ? false : true;
        SwipeToFinishView swipeToFinishView = this.mSwipeToFinishView;
        if (swipeToFinishView != null) {
            swipeToFinishView.setEnableSwipe(z);
        }
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void executeBackBlock(String str, String str2, int i, String str3, String str4, String str5) {
        if ("0".equals(str5)) {
            this.isDisableAnimation = true;
        } else {
            this.isDisableAnimation = false;
        }
        if (a.a(str)) {
            str = "";
        }
        this.mBackBlockTitleStr = str;
        if (a.a(str2)) {
            str2 = "";
        }
        this.mBackBlockTipStr = str2;
        this.mPolicyStr = i;
        if (str3 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str3);
                if (this.mBackBlockConfirmInfo == null) {
                    this.mBackBlockConfirmInfo = new CJPayH5BackBlockDialogButtonInfo();
                }
                if (jSONObject.has("title")) {
                    this.mBackBlockConfirmInfo.title = jSONObject.getString("title");
                } else {
                    this.mBackBlockConfirmInfo.title = "";
                }
                if (jSONObject.has("color")) {
                    this.mBackBlockConfirmInfo.color = jSONObject.getString("color");
                } else {
                    this.mBackBlockConfirmInfo.color = "";
                }
                if (jSONObject.has(FontsContractCompat.Columns.WEIGHT)) {
                    this.mBackBlockConfirmInfo.font_weight = jSONObject.getInt(FontsContractCompat.Columns.WEIGHT);
                } else {
                    this.mBackBlockConfirmInfo.font_weight = 0;
                }
                if (jSONObject.has("action")) {
                    this.mBackBlockConfirmInfo.action = jSONObject.getInt("action");
                } else {
                    this.mBackBlockConfirmInfo.action = 0;
                }
            } catch (Exception unused) {
                this.mBackBlockConfirmInfo = null;
            }
        } else {
            this.mBackBlockConfirmInfo = null;
        }
        if (str4 != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str4);
                if (this.mBackBlockCancelInfo == null) {
                    this.mBackBlockCancelInfo = new CJPayH5BackBlockDialogButtonInfo();
                }
                if (jSONObject2.has("title")) {
                    this.mBackBlockCancelInfo.title = jSONObject2.getString("title");
                } else {
                    this.mBackBlockCancelInfo.title = "";
                }
                if (jSONObject2.has("color")) {
                    this.mBackBlockCancelInfo.color = jSONObject2.getString("color");
                } else {
                    this.mBackBlockCancelInfo.color = "";
                }
                if (jSONObject2.has(FontsContractCompat.Columns.WEIGHT)) {
                    this.mBackBlockCancelInfo.font_weight = jSONObject2.getInt(FontsContractCompat.Columns.WEIGHT);
                } else {
                    this.mBackBlockCancelInfo.font_weight = 0;
                }
                if (jSONObject2.has("action")) {
                    this.mBackBlockCancelInfo.action = jSONObject2.getInt("action");
                    return;
                } else {
                    this.mBackBlockCancelInfo.action = 0;
                    return;
                }
            } catch (Exception unused2) {
                this.mBackBlockCancelInfo = null;
                return;
            }
        }
        this.mBackBlockCancelInfo = null;
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void updateWebViewVisibility() {
        this.mNotifyH5Visibility = true;
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void closeWebView(int i) {
        if (isFinishing()) {
            return;
        }
        this.isDisableAnimation = 1 == i;
        finish();
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void hideLoadingView() {
        if (this.showDouyinBrandLoading) {
            CJPayDyBrandLoadingUtils.INSTANCE.hideLoading();
        }
        CJPayTextLoadingView cJPayTextLoadingView = this.mLoadingView;
        if (cJPayTextLoadingView != null) {
            cJPayTextLoadingView.hide();
        }
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void disableHistory() {
        this.isDisableH5History = true;
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void loginFailure(d dVar) {
        this.mLoginStatusCallbackContext = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public boolean isSupportScheme(String str) {
        return str.startsWith(TT_CJ_WEBVIEW_SCHEME);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void openPageByscheme(CJWebviewInfoBean cJWebviewInfoBean) {
        new CJPayH5Scheme.Builder().setContext(this).setWebviewInfoBean(cJWebviewInfoBean).setHostInfo(CJPayHostInfo.toJson(getHostInfo())).setFromBanner(this.isFromBanner).create().openH5ByScheme();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public Intent getViewOpenIntent(CJWebviewInfoBean cJWebviewInfoBean, CJPayHostInfo cJPayHostInfo) {
        String str = a.a(cJWebviewInfoBean.hideStatusBar) ? "0" : cJWebviewInfoBean.hideStatusBar;
        boolean equals = "0".equals(str);
        if (cJWebviewInfoBean.isModalView()) {
            int i = cJWebviewInfoBean.showLoading;
        } else {
            int i2 = cJWebviewInfoBean.showLoading;
        }
        Intent intent = getIntent(new H5ParamBuilder().setContext(this).setUrl(cJWebviewInfoBean.url).setTitle(cJWebviewInfoBean.title).setShowTitle(equals).setShowTitleBar(!"0".equals(cJWebviewInfoBean.hideTitleBar)).setIsTransTitleBar(str).setStatusBarColor(cJWebviewInfoBean.backgroundColor).setBackButtonColor(cJWebviewInfoBean.backButtonColor).setNavigationBarColor("").setNeedTransparentActivity(cJWebviewInfoBean.isNeedTransparant).setScreenType(cJWebviewInfoBean.fullPage).setHideWebView(false).setShowLoading(cJWebviewInfoBean.showLoading == 1).setBackButtonIcon(cJWebviewInfoBean.backButtonIcon).setTitleTextColor(cJWebviewInfoBean.titleTextColor).setTitleBarBgColor(cJWebviewInfoBean.titleBarBgColor).setRequestType("").setFormData("").setCanvasMode(cJWebviewInfoBean.canvasMode).setStatusBarTextStyle(cJWebviewInfoBean.statusBarTextStyle).setHostInfo(CJPayHostInfo.toJson(cJPayHostInfo)));
        intent.putExtra(CJPayH5CommonConfig.KEY_IS_FROM_BANNER, this.isFromBanner);
        return intent;
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void closeWebviews(List<String> list) {
        CJPayH5ActivityStack.batchRemoveActivity((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void onExecuteCloseCallback(String str) {
        this.onCloseCallbackService = str;
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public CJPayHostInfo getHostInfo() {
        return (CJPayHostInfo) ZeusTransformUtils.preCheckCast(hosts.get(this.originUrl + this.callbackId), CJPayHostInfo.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public String getAppId() {
        CJPayHostInfo hostInfo = getHostInfo();
        return hostInfo != null ? hostInfo.appId : "";
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public String getMerchantId() {
        CJPayHostInfo hostInfo = getHostInfo();
        return hostInfo != null ? hostInfo.merchantId : "";
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void showLoadingView() {
        CJPayTextLoadingView cJPayTextLoadingView = this.mLoadingView;
        if (cJPayTextLoadingView != null) {
            cJPayTextLoadingView.show();
        }
        CJPayNetworkErrorView cJPayNetworkErrorView = this.mCJPayNetworkErrorView;
        if (cJPayNetworkErrorView != null) {
            cJPayNetworkErrorView.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.h5.view.CJSchemeView
    public void updateModalViewH5(CJWebviewInfoBean cJWebviewInfoBean) {
        Intent intent = getIntent(new H5ParamBuilder().setContext(this).setUrl(cJWebviewInfoBean.url).setNeedTransparentActivity(true).setScreenType(cJWebviewInfoBean.fullPage).setHideWebView(false).setNavigationBarColor("").setModalViewBgcolor(cJWebviewInfoBean.backgroundColor).setShowLoading(cJWebviewInfoBean.showLoading == 1).setPreFetchData(false).setHostBackUrl(cJWebviewInfoBean.hostBackUrl));
        if (cJWebviewInfoBean.disableClose != 0) {
            intent.putExtra("key_disable_close", cJWebviewInfoBean.disableClose);
        }
        if (cJWebviewInfoBean.timeout != -1) {
            intent.putExtra("key_timeout", cJWebviewInfoBean.timeout);
        }
        if (cJWebviewInfoBean.canvasMode != 0) {
            intent.putExtra("key_canvas_mode", cJWebviewInfoBean.canvasMode);
        }
        if (cJWebviewInfoBean.isFromBanner) {
            intent.putExtra(CJPayH5CommonConfig.KEY_IS_FROM_BANNER, true);
        }
        if (cJWebviewInfoBean.callbackId != -1) {
            intent.putExtra(CJPayH5CommonConfig.KEY_CALLBACK_ID, cJWebviewInfoBean.callbackId);
        }
        setIntent(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.h5.view.CJSchemeView
    public void updateNormalViewH5(CJWebviewInfoBean cJWebviewInfoBean) {
        String str = a.a(cJWebviewInfoBean.hideStatusBar) ? "0" : cJWebviewInfoBean.hideStatusBar;
        setIntent(getIntent(new H5ParamBuilder().setContext(this).setUrl(cJWebviewInfoBean.url).setTitle(cJWebviewInfoBean.title).setShowTitle("0".equals(str)).setIsTransTitleBar(str).setStatusBarColor(cJWebviewInfoBean.backgroundColor).setStatusBarTextStyle(cJWebviewInfoBean.statusBarTextStyle).setBackButtonIcon(cJWebviewInfoBean.backButtonIcon).setBackButtonColor(cJWebviewInfoBean.backButtonColor).setTitleTextColor(cJWebviewInfoBean.titleTextColor).setTitleBarBgColor(cJWebviewInfoBean.titleBarBgColor).setShowTitleBar("0".equals(cJWebviewInfoBean.hideTitleBar)).setCanvasMode(cJWebviewInfoBean.canvasMode).setDisableClose(cJWebviewInfoBean.disableClose).setFromBanner(cJWebviewInfoBean.isFromBanner).setCallbackId(cJWebviewInfoBean.callbackId).setTimeout(cJWebviewInfoBean.timeout).setPreFetchData(false).setHostBackUrl(cJWebviewInfoBean.hostBackUrl)));
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.cj_pay_activity_h5_normal_layout, "layout", "cj_pay_activity_h5_normal_layout");
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public Class<? extends BaseEvent>[] observerableEvents() {
        return new Class[]{CJPayLoginEvent.class, CJPayFinishAllH5Event.class, CJPayWebViewNotificationEvent.class, CJPayHostAppCallBackEvent.class};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void onEvent(BaseEvent baseEvent) {
        HashMap<String, String> map;
        if (ZeusTransformUtils.instanceOf(baseEvent, CJPayLoginEvent.class)) {
            int status = ((CJPayLoginEvent) ZeusTransformUtils.preCheckCast(baseEvent, CJPayLoginEvent.class, "com.byted.broadcast.lite")).getStatus();
            if (status != 0 && status != 1) {
                if (status != 2) {
                    return;
                }
                CJPayActivityManager.INSTANCE.finishAll(this);
                return;
            } else {
                if (this.mLoginStatusCallbackContext != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("code", status);
                        this.mLoginStatusCallbackContext.a(com.bytedance.sdk.bridge.model.BridgeResult.a.a(jSONObject));
                        return;
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(baseEvent, CJPayFinishAllH5Event.class)) {
            if (!isFinishing() && this.mIsReceiveFinishBroadCast) {
                finish();
                overridePendingTransition(0, 0);
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(baseEvent, CJPayWebViewNotificationEvent.class)) {
            if (this.mCustomWebView != null) {
                this.mCustomWebView.sendNotification(((CJPayWebViewNotificationEvent) ZeusTransformUtils.preCheckCast(baseEvent, CJPayWebViewNotificationEvent.class, "com.byted.broadcast.lite")).getData(), ((CJPayWebViewNotificationEvent) ZeusTransformUtils.preCheckCast(baseEvent, CJPayWebViewNotificationEvent.class, "com.byted.broadcast.lite")).getType());
            }
        } else {
            if (!ZeusTransformUtils.instanceOf(baseEvent, CJPayHostAppCallBackEvent.class) || this.mHostAppCallbackContext == null || (map = ((CJPayHostAppCallBackEvent) ZeusTransformUtils.preCheckCast(baseEvent, CJPayHostAppCallBackEvent.class, "com.byted.broadcast.lite")).getMap()) == null || map.size() <= 0) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    jSONObject2.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
                }
                this.mHostAppCallbackContext.a(com.bytedance.sdk.bridge.model.BridgeResult.a.a(jSONObject2));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    private boolean isQuickBindCardCallback(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith(TT_CJ_QUICK_BIND_CARD_CALL_BACK);
    }

    private boolean isFacePlusCallback(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith(CJPayConstant.FACE_LITE_RETURN_URL);
    }

    private boolean isReturnUrlCallback(String str) {
        if (this.extendParams == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String optString = this.extendParams.optString("return_url");
        return !TextUtils.isEmpty(optString) && str.startsWith(optString);
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void setBlockNativeBack() {
        this.isBlockNativeBack = true;
    }

    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
    public void sendPageStatus(int i, String str, String str2) {
        this.pageLoadMonitor.stop(str);
        this.pageLoadMonitor.reportPageStatus(i, str, str2, getMerchantId(), getAppId());
    }

    public void uploadIsHintOfflineResource(int i, String str) {
        HashSet<String> hashSet = hintOfflineResourceUrl;
        if (hashSet == null || str == null || hashSet.contains(str)) {
            return;
        }
        hintOfflineResourceUrl.add(str);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("hint", i);
            jSONObject.put("loadurl", str);
            CJPayCallBackCenter.getInstance().onEvent("wallet_rd_hint_offline_resource", jSONObject);
        } catch (Exception unused) {
        }
    }

    private void setExtendParams(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                this.extendParams = new JSONObject(str);
                return;
            } catch (JSONException e) {
                e.printStackTrace();
                this.extendParams = new JSONObject();
                return;
            }
        }
        this.extendParams = new JSONObject();
    }

    private void handleFacePlusCallback() {
        this.isFaceCallback = true;
        CJPayConfirmAfterGetFaceDataEvent cJPayConfirmAfterGetFaceDataEvent = new CJPayConfirmAfterGetFaceDataEvent();
        try {
            cJPayConfirmAfterGetFaceDataEvent.source = Integer.parseInt(this.extendParams.optString("clientSource"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        EventManager.INSTANCE.notify(cJPayConfirmAfterGetFaceDataEvent);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    private void isJumpToBackUrl() {
        if (TextUtils.isEmpty(this.hostBackUrl) || CJPayCallBackCenter.getInstance().getOpenSchemeWithContextInterface() == null) {
            return;
        }
        CJPayCallBackCenter.getInstance().getOpenSchemeWithContextInterface().openScheme(this, this.hostBackUrl);
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        super.onStop();
        if (this.isCallWxIndependentSignSucceed) {
            finish();
        }
    }
}
