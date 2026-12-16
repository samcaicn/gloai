package com.iflytek.sparkchain.plugins.music;

import android.accessibilityservice.AccessibilityService;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.ss.android.socialbase.downloader.utils.DownloadExpSwitchCode;
import j.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class MusicService extends AccessibilityService {
    private final String a = "SparkChain";

    public static boolean a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return false;
        }
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.performAction(16);
            return true;
        }
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
        if (parent == null) {
            return false;
        }
        boolean a = a(parent);
        parent.recycle();
        return a;
    }

    public void b(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null) {
            text = "";
        }
        Bundle bundle = new Bundle();
        bundle.putInt("ACTION_ARGUMENT_SELECTION_START_INT", 0);
        bundle.putInt("ACTION_ARGUMENT_SELECTION_END_INT", text.length());
        accessibilityNodeInfo.performAction(1);
        accessibilityNodeInfo.performAction(131072, bundle);
        accessibilityNodeInfo.performAction(DownloadExpSwitchCode.BUGFIX_FIX_ADD_LISTENER);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence packageName = accessibilityEvent.getPackageName();
        if (32 == accessibilityEvent.getEventType() && !TextUtils.isEmpty(packageName)) {
            Log.d("SparkChain", ((Object) packageName) + " ");
            if ("com.netease.cloudmusic".equals(packageName.toString())) {
                Log.d("SparkChain", accessibilityEvent.toString());
                AccessibilityNodeInfo a = a.a(this, "com.netease.cloudmusic:id/searchBar", "", "");
                if (a != null) {
                    a(a);
                    a.recycle();
                } else {
                    Log.d("SparkChain", "searchBar not found");
                }
                AccessibilityNodeInfo a2 = a.a(this, "com.netease.cloudmusic:id/search_src_text", "", "");
                if (a2 == null) {
                    Log.d("SparkChain", "searchSrcText not found");
                    return;
                }
                b(a2);
                AccessibilityNodeInfo a3 = a.a(this, "com.netease.cloudmusic:id/toSearch", "", "");
                if (a3 != null) {
                    if (a(a3)) {
                        try {
                            Thread.sleep(3000L);
                            AccessibilityNodeInfo a4 = a.a(this, "com.netease.cloudmusic:id/actionView", "", "");
                            if (a4 != null) {
                                a(a4);
                                a4.recycle();
                            } else {
                                Log.d("SparkChain", "playAll not found");
                            }
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    a3.recycle();
                } else {
                    Log.d("SparkChain", "toSearch not found");
                }
                a2.recycle();
            }
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
        Log.e("SparkChain", "MusicService Interrupted");
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onServiceConnected() {
        super.onServiceConnected();
        Log.e("SparkChain", "MusicService Connected");
    }
}
