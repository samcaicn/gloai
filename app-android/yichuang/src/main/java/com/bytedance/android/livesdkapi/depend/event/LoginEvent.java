package com.bytedance.android.livesdkapi.depend.event;

import android.os.Bundle;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LoginEvent {
    private boolean mCheckFirstAuth;
    private Bundle mExtra;
    private int mFromType;
    private boolean mHasBanned;
    private int mLoginDialogTextId;
    private String mSource;
    private HashMap<String, String> mV3Args;

    public Bundle getExtra() {
        return this.mExtra;
    }

    public void setExtra(Bundle bundle) {
        this.mExtra = bundle;
    }

    public int getFromType() {
        return this.mFromType;
    }

    public void setFromType(int i) {
        this.mFromType = i;
    }

    public LoginEvent(boolean z, boolean z2) {
        this(z, z2, -1);
    }

    public LoginEvent(boolean z, boolean z2, int i) {
        this.mCheckFirstAuth = z;
        this.mHasBanned = z2;
        this.mLoginDialogTextId = i;
    }

    public LoginEvent(boolean z, boolean z2, int i, int i2) {
        this(z, z2, i);
        this.mFromType = i2;
    }

    public LoginEvent(boolean z, boolean z2, int i, int i2, String str) {
        this(z, z2, i, i2);
        this.mSource = str;
    }

    public LoginEvent(boolean z, boolean z2, int i, int i2, String str, HashMap<String, String> hashMap) {
        this(z, z2, i, i2);
        this.mSource = str;
        this.mV3Args = hashMap;
    }

    public void setSource(String str) {
        this.mSource = str;
    }

    public String getSource() {
        return this.mSource;
    }

    public boolean isCheckFirstAuth() {
        return this.mCheckFirstAuth;
    }

    public void setCheckFirstAuth(boolean z) {
        this.mCheckFirstAuth = z;
    }

    public boolean isHasBanned() {
        return this.mHasBanned;
    }

    public void setHasBanned(boolean z) {
        this.mHasBanned = z;
    }

    public int getLoginDialogTextId() {
        return this.mLoginDialogTextId;
    }

    public HashMap<String, String> getV3Args() {
        return this.mV3Args;
    }

    public void setV3Args(HashMap<String, String> hashMap) {
        this.mV3Args = hashMap;
    }
}
