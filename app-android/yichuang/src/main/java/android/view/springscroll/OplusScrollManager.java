package android.view.springscroll;

import android.content.pm.ApplicationInfo;
import android.content.pm.IApplicationInfoExt;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusScrollManager implements IOplusScrollManager {
    private String mWebConfigBlackHost;
    private String mWebConfigBlackList;
    private String mWebConfigContainerName;
    private String mWebConfigViewName;
    private String mWebConfigWhiteList;
    private WebViewScrollHelper mWebViewScrollHelper;
    private boolean mOverScrollerEnableSpringScroll = false;
    private boolean mWebViewEnableSpringScroll = false;
    private String mHighLevelScrollConfig = "";
    private int mWebConfigLevel = -1;
    private int mWebConfigType = -1;

    @Override // android.view.springscroll.IOplusScrollManager
    public void hookHandleBindApplication(ApplicationInfo appInfo) {
        Bundle bundle;
        IApplicationInfoExt appInfoExt = appInfo == null ? null : appInfo.mApplicationInfoExt;
        if (appInfoExt != null && (bundle = appInfoExt.getScrollExtraBundle()) != null && !bundle.isEmpty()) {
            int mode = bundle.getInt(IOplusScrollManager.MODE, -1);
            this.mOverScrollerEnableSpringScroll = (mode & 1) != 0;
            this.mWebViewEnableSpringScroll = (mode & 2) != 0;
            this.mHighLevelScrollConfig = bundle.getString(IOplusScrollManager.HIGH_LEVEL_CONFIG, "");
            this.mWebConfigLevel = bundle.getInt(IOplusScrollManager.LEVEL, -1);
            this.mWebConfigType = bundle.getInt(IOplusScrollManager.TYPE, -1);
            this.mWebConfigViewName = bundle.getString(IOplusScrollManager.VIEW, "");
            this.mWebConfigContainerName = bundle.getString(IOplusScrollManager.CONTAINER, "");
            this.mWebConfigBlackList = bundle.getString(IOplusScrollManager.BLACK_LIST, "");
            this.mWebConfigWhiteList = bundle.getString(IOplusScrollManager.WHITE_LIST, "");
            this.mWebConfigBlackHost = bundle.getString(IOplusScrollManager.BLACK_HOST, "");
            Log.d(TAG, "SpringScroll Config: mOverScrollerEnable:" + this.mOverScrollerEnableSpringScroll + ",mWebViewEnableSpringScroll:" + this.mWebViewEnableSpringScroll + ",mHighLevelScrollConfig:" + this.mHighLevelScrollConfig + ",WebConfig:[level:" + this.mWebConfigLevel + ",type:" + this.mWebConfigType + ",viewName:" + this.mWebConfigViewName + ",containerName:" + this.mWebConfigContainerName + ",blacklist:" + this.mWebConfigBlackList + ",whitelist:" + this.mWebConfigWhiteList + ",blackhost:" + this.mWebConfigBlackHost + "]");
            if (this.mWebViewEnableSpringScroll) {
                this.mWebViewScrollHelper = new WebViewScrollHelper();
                this.mWebViewScrollHelper.init(this);
            }
        }
    }

    @Override // android.view.springscroll.IOplusScrollManager
    public boolean isOverScrollerEnableSpringScroll() {
        return this.mOverScrollerEnableSpringScroll;
    }

    @Override // android.view.springscroll.IOplusScrollManager
    public boolean isWebViewEnableSpringScroll() {
        return this.mWebViewEnableSpringScroll;
    }

    @Override // android.view.springscroll.IOplusScrollManager
    public String getHighLevelScrollConfig() {
        return this.mHighLevelScrollConfig;
    }

    @Override // android.view.springscroll.IOplusScrollManager
    public int getWebConfigLevel() {
        return this.mWebConfigLevel;
    }

    @Override // android.view.springscroll.IOplusScrollManager
    public int getWebConfigType() {
        return this.mWebConfigType;
    }

    @Override // android.view.springscroll.IOplusScrollManager
    public String getWebConfigViewName() {
        return this.mWebConfigViewName;
    }

    @Override // android.view.springscroll.IOplusScrollManager
    public String getWebConfigContainerName() {
        return this.mWebConfigContainerName;
    }

    @Override // android.view.springscroll.IOplusScrollManager
    public String getWebConfigBlackList() {
        return this.mWebConfigBlackList;
    }

    @Override // android.view.springscroll.IOplusScrollManager
    public String getWebConfigWhiteList() {
        return this.mWebConfigWhiteList;
    }

    @Override // android.view.springscroll.IOplusScrollManager
    public String getWebConfigBlackHost() {
        return this.mWebConfigBlackHost;
    }

    @Override // android.view.springscroll.IOplusScrollManager
    public void markOnAddView(View view) {
        if (this.mWebViewScrollHelper != null) {
            this.mWebViewScrollHelper.addView(view);
        }
    }

    @Override // android.view.springscroll.IOplusScrollManager
    public boolean onInterceptTouchEvent(ViewGroup viewGroup, MotionEvent ev) {
        if (this.mWebViewScrollHelper != null) {
            return this.mWebViewScrollHelper.onInterceptTouchEvent(viewGroup, ev);
        }
        return false;
    }
}
