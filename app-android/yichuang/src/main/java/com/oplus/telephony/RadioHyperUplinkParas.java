package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioHyperUplinkParas implements Parcelable {
    public static final Parcelable.Creator<RadioHyperUplinkParas> CREATOR = new Parcelable.Creator<RadioHyperUplinkParas>() { // from class: com.oplus.telephony.RadioHyperUplinkParas.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioHyperUplinkParas createFromParcel(Parcel in) {
            return new RadioHyperUplinkParas(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioHyperUplinkParas[] newArray(int size) {
            return new RadioHyperUplinkParas[size];
        }
    };
    public RadioBlackBandList mRadioBlackBandList;
    public RadioCallPdcpCfg mRadioCallPdcpCfg;
    public RadioFallbackOffsetCfg mRadioFallbackOffsetCfg;
    public RadioPowerEvaluateCfg mRadioHyperCommonModeCfg;
    public RadioPowerEvaluateCfg mRadioIslandModeCfg;
    public RadioRarCfg mRadioRarCfg;
    public RadioSceneEvaluateCfg mRadioSceneEvaluateCfg;

    public RadioHyperUplinkParas(RadioPowerEvaluateCfg radioHyperCommonModeCfg, RadioPowerEvaluateCfg radioIslandModeCfg, RadioFallbackOffsetCfg radioFallbackOffsetCfg, RadioSceneEvaluateCfg radioSceneEvaluateCfg, RadioCallPdcpCfg radioCallPdcpCfg, RadioRarCfg radioRarCfg, RadioBlackBandList radioBlackBandList) {
        this.mRadioHyperCommonModeCfg = radioHyperCommonModeCfg;
        this.mRadioIslandModeCfg = radioIslandModeCfg;
        this.mRadioFallbackOffsetCfg = radioFallbackOffsetCfg;
        this.mRadioSceneEvaluateCfg = radioSceneEvaluateCfg;
        this.mRadioCallPdcpCfg = radioCallPdcpCfg;
        this.mRadioRarCfg = radioRarCfg;
        this.mRadioBlackBandList = radioBlackBandList;
    }

    protected RadioHyperUplinkParas(Parcel in) {
        this.mRadioHyperCommonModeCfg = (RadioPowerEvaluateCfg) in.readParcelable(RadioPowerEvaluateCfg.class.getClassLoader());
        this.mRadioIslandModeCfg = (RadioPowerEvaluateCfg) in.readParcelable(RadioPowerEvaluateCfg.class.getClassLoader());
        this.mRadioFallbackOffsetCfg = (RadioFallbackOffsetCfg) in.readParcelable(RadioFallbackOffsetCfg.class.getClassLoader());
        this.mRadioSceneEvaluateCfg = (RadioSceneEvaluateCfg) in.readParcelable(RadioSceneEvaluateCfg.class.getClassLoader());
        this.mRadioCallPdcpCfg = (RadioCallPdcpCfg) in.readParcelable(RadioCallPdcpCfg.class.getClassLoader());
        this.mRadioRarCfg = (RadioRarCfg) in.readParcelable(RadioRarCfg.class.getClassLoader());
        this.mRadioBlackBandList = (RadioBlackBandList) in.readParcelable(RadioBlackBandList.class.getClassLoader());
    }

    public String toString() {
        return "[" + this.mRadioHyperCommonModeCfg.toString() + " " + this.mRadioIslandModeCfg.toString() + " " + this.mRadioFallbackOffsetCfg.toString() + " " + this.mRadioSceneEvaluateCfg.toString() + " " + this.mRadioCallPdcpCfg.toString() + " " + this.mRadioRarCfg.toString() + " " + this.mRadioBlackBandList.toString() + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mRadioHyperCommonModeCfg, 0);
        parcel.writeParcelable(this.mRadioIslandModeCfg, 0);
        parcel.writeParcelable(this.mRadioFallbackOffsetCfg, 0);
        parcel.writeParcelable(this.mRadioSceneEvaluateCfg, 0);
        parcel.writeParcelable(this.mRadioCallPdcpCfg, 0);
        parcel.writeParcelable(this.mRadioRarCfg, 0);
        parcel.writeParcelable(this.mRadioBlackBandList, 0);
    }
}
