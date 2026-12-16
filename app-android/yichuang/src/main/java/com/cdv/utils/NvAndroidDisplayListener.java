package com.cdv.utils;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import cn.sharesdk.onekeyshare.BuildConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NvAndroidDisplayListener implements DisplayManager.DisplayListener {
    private int m_id;

    private NvAndroidDisplayListener(int i) {
        this.m_id = 0;
        this.m_id = i;
    }

    private static native void notifyDisplayChanged(int i, int i2);

    public boolean Register(Context context) {
        Object systemService;
        if (context == null || (systemService = context.getSystemService("display")) == null) {
            return false;
        }
        try {
            ((DisplayManager) systemService).registerDisplayListener(this, new Handler(Looper.getMainLooper()));
            return true;
        } catch (Exception e2) {
            Log.e("NvAndroidDisplayListener", BuildConfig.FLAVOR + e2.getMessage());
            return false;
        }
    }

    public void Unregister(Context context) {
        Object systemService;
        if (context == null || (systemService = context.getSystemService("display")) == null) {
            return;
        }
        ((DisplayManager) systemService).unregisterDisplayListener(this);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i) {
        notifyDisplayChanged(this.m_id, i);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i) {
    }
}
