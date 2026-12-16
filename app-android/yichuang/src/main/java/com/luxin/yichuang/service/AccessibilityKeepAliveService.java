package com.luxin.yichuang.service;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import f.w.a.m.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AccessibilityKeepAliveService extends AccessibilityService {
    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        a.b("aatt", "无障碍服务被销毁");
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
        a.b("aatt", "无障碍服务被中断");
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onServiceConnected() {
        super.onServiceConnected();
        a.b("aatt", "无障碍服务已连接");
    }
}
