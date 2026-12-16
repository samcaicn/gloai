package com.oplus.scrolloptim;

import android.app.ActivityThread;
import android.app.Application;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import com.oplus.performance.IOplusPerfService;
import com.oplus.performance.OplusPerfUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ConfigManager {
    private static final String SYSTEM_SERVER_PACKAGE_NAME = "android";
    private static final String TAG = ConfigManager.class.getSimpleName();
    private boolean mAnimAheadEnable;
    private Map<String, Integer> mFrameInsertEnableList;
    private int mInsertDefaultNum = 0;
    private boolean mIsScrollOptEnable = OplusDebugUtil.DEBUG_ENABLE_OPT;
    private IOplusPerfService mOplusPerfService;
    private boolean mOptEnable;
    private Set<String> mSCEnableList;

    public ConfigManager() {
        initOptConfig();
    }

    private void initOptConfig() {
        this.mFrameInsertEnableList = new HashMap();
        this.mSCEnableList = new HashSet();
        this.mOplusPerfService = getOplusPerfService();
        if (this.mOplusPerfService != null) {
            Bundle bundle = new Bundle();
            try {
                String pkgName = getPackageName();
                if ("android".equals(pkgName)) {
                    this.mOptEnable = false;
                } else {
                    this.mOptEnable = this.mIsScrollOptEnable ? this.mOplusPerfService.isScrollOptimEnable(pkgName, bundle) : false;
                }
                this.mAnimAheadEnable = bundle.getBoolean(OplusPerfUtils.KEY_PRE_ANIM_ENABLE);
                this.mInsertDefaultNum = bundle.getInt(OplusPerfUtils.KEY_INSERT_DEFAULT_NUM);
                Bundle insertListBundle = bundle.getBundle(OplusPerfUtils.KEY_FRAME_INSERT_LIST);
                if (insertListBundle != null) {
                    if (insertListBundle.isEmpty()) {
                        this.mInsertDefaultNum = 0;
                    }
                    for (String s : insertListBundle.keySet()) {
                        if (s.equals("*")) {
                            this.mInsertDefaultNum = insertListBundle.getInt(s);
                        } else {
                            this.mFrameInsertEnableList.put(s, Integer.valueOf(insertListBundle.getInt(s)));
                        }
                    }
                }
                String[] array = bundle.getStringArray(OplusPerfUtils.KEY_SCROLL_CHANGED_ENABLE_LIST);
                if (array != null) {
                    for (String str : array) {
                        this.mSCEnableList.add(str);
                    }
                }
            } catch (RemoteException e) {
                OplusDebugUtil.e(TAG, "Got execption when initOptConfig.", e);
            }
            OplusDebugUtil.d(TAG, "initOptConfig: pkg= " + getPackageName() + ", mOptEnable= " + this.mOptEnable + ", mAnimAheadEnable= " + this.mAnimAheadEnable + ", mInsertDefaultNum= " + this.mInsertDefaultNum + ", mFrameInsertEnableList= " + this.mFrameInsertEnableList + ", mSCEnableList= " + this.mSCEnableList);
        }
    }

    private IOplusPerfService getOplusPerfService() {
        IOplusPerfService ret = null;
        try {
            IBinder b = ServiceManager.getService(OplusPerfUtils.OPLUS_PERF_SERVICE_NAME);
            if (b == null) {
                OplusDebugUtil.e(TAG, "getOplusPerfService: can't get service binder: IOplusPerfService");
            }
            ret = IOplusPerfService.Stub.asInterface(b);
            if (ret == null) {
                OplusDebugUtil.e(TAG, "getOplusPerfService: can't get service interface: IOplusPerfService");
            }
        } catch (Exception e) {
            OplusDebugUtil.e(TAG, "getOplusPerfService: can't get service interface: IOplusPerfService, exception info: " + e.getMessage());
        }
        return ret;
    }

    private String getPackageName() {
        Application app = ActivityThread.currentApplication();
        if (app != null && app.getApplicationContext() != null) {
            return app.getApplicationContext().getPackageName();
        }
        return "";
    }

    public boolean isScrollOptEnabled() {
        return this.mOptEnable;
    }

    public boolean isAnimAheadEnabled() {
        return this.mAnimAheadEnable;
    }

    public boolean isFrameInsertEnabled() {
        return this.mInsertDefaultNum == 1;
    }

    public boolean isScrollChangedEnabled(String activityName) {
        return this.mSCEnableList.contains(activityName);
    }

    public int getInsertNum(String activityName) {
        return this.mFrameInsertEnableList.getOrDefault(activityName, Integer.valueOf(this.mInsertDefaultNum)).intValue();
    }
}
