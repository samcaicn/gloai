package com.oplus.internal;

import android.os.IBinder;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class SubsysServiceInfo {
    private boolean mDeathRecipientRegister;
    private ArrayList mServiceDownList;
    private ArrayList mServiceUpList;
    private IBinder mSeviceBinder;
    private boolean mSeviceReady;
    private boolean mUpRecipientRegister;

    public SubsysServiceInfo(IBinder seviceBinder, ArrayList serviceDownList, ArrayList serviceUpList, boolean deathRecipientRegister, boolean upRecipientRegister, boolean seviceReady) {
        this.mSeviceBinder = null;
        this.mServiceDownList = new ArrayList();
        this.mServiceUpList = new ArrayList();
        this.mDeathRecipientRegister = false;
        this.mUpRecipientRegister = false;
        this.mSeviceReady = false;
        this.mSeviceBinder = seviceBinder;
        this.mServiceDownList = serviceDownList;
        this.mServiceUpList = serviceUpList;
        this.mDeathRecipientRegister = deathRecipientRegister;
        this.mUpRecipientRegister = upRecipientRegister;
        this.mSeviceReady = seviceReady;
    }

    public IBinder getSeviceBinder() {
        return this.mSeviceBinder;
    }

    public void setSeviceBinder(IBinder seviceBinder) {
        this.mSeviceBinder = seviceBinder;
    }

    public ArrayList getServiceDownList() {
        return this.mServiceDownList;
    }

    public void setServiceDownList(ArrayList serviceDownList) {
        this.mServiceDownList = serviceDownList;
    }

    public ArrayList getServiceUpList() {
        return this.mServiceUpList;
    }

    public void setServiceUpList(ArrayList serviceUpList) {
        this.mServiceUpList = serviceUpList;
    }

    public boolean isDeathRecipientRegister() {
        return this.mDeathRecipientRegister;
    }

    public void setDeathRecipientRegister(boolean deathRecipientRegister) {
        this.mDeathRecipientRegister = deathRecipientRegister;
    }

    public boolean isUpRecipientRegister() {
        return this.mUpRecipientRegister;
    }

    public void setUpRecipientRegister(boolean upRecipientRegister) {
        this.mUpRecipientRegister = upRecipientRegister;
    }

    public boolean isSeviceReady() {
        return this.mSeviceReady;
    }

    public void setSeviceReady(boolean seviceReady) {
        this.mSeviceReady = seviceReady;
    }

    public void copyInfo(SubsysServiceInfo subsysServiceInfo) {
        this.mSeviceBinder = subsysServiceInfo.mSeviceBinder;
        this.mServiceDownList = subsysServiceInfo.mServiceDownList;
        this.mServiceUpList = subsysServiceInfo.mServiceUpList;
        this.mDeathRecipientRegister = subsysServiceInfo.mDeathRecipientRegister;
        this.mUpRecipientRegister = subsysServiceInfo.mUpRecipientRegister;
        this.mSeviceReady = subsysServiceInfo.mSeviceReady;
    }

    public String toString() {
        return "SubsysServiceInfo{mSeviceBinder=" + this.mSeviceBinder + ", mServiceDownList=" + String.valueOf(this.mServiceDownList) + ", mServiceUpList=" + String.valueOf(this.mServiceUpList) + ", mDeathRecipientRegister=" + this.mDeathRecipientRegister + ", mUpRecipientRegister=" + this.mUpRecipientRegister + ", mSeviceReady=" + this.mSeviceReady + '}';
    }
}
