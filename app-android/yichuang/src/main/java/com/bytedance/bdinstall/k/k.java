package com.bytedance.bdinstall.k;

import android.accounts.Account;
import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.ai;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: StorageSettings.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k {
    private String a;
    private SharedPreferences b;
    private boolean c;
    private boolean d;
    private Account e;
    private String f;
    private boolean g = false;
    private ai h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }

    public SharedPreferences b() {
        return this.b;
    }

    public void a(SharedPreferences sharedPreferences) {
        this.b = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return this.c;
    }

    public void a(boolean z) {
        this.c = z;
    }

    public boolean d() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z) {
        this.d = z;
    }

    public Account e() {
        return this.e;
    }

    public void a(Account account, String str) {
        this.e = account;
        this.f = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String f() {
        return this.f;
    }

    public boolean g() {
        return this.g;
    }

    public void c(boolean z) {
        this.g = z;
    }

    public void a(ai aiVar) {
        this.h = aiVar;
    }

    public ai h() {
        return this.h;
    }
}
