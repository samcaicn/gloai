package com.luxin.yichuang.bean;

import android.content.Context;
import glide.w_.a.m.e;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TcSetBean {
    private int tcBeanId;
    private int tcBgAlpha;
    private int tcMode;
    private String userId;
    private int tcSpeed = 30;
    private int tcTextSize = 30;
    private int tcTextLineHeight = 30;
    private String tcTextColor = "#FFFFFF";
    private String tcBgColor = "#392872";

    public int getTcBeanId() {
        return this.tcBeanId;
    }

    public int getTcBgAlpha() {
        return this.tcBgAlpha;
    }

    public String getTcBgColor() {
        return this.tcBgColor;
    }

    public int getTcMode(Context context) {
        if (e.r(context.getFilesDir().getAbsolutePath() + File.separator + "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20")) {
            return this.tcMode;
        }
        return 1;
    }

    public int getTcSpeed() {
        return this.tcSpeed;
    }

    public String getTcTextColor() {
        return this.tcTextColor;
    }

    public int getTcTextLineHeight() {
        return this.tcTextLineHeight;
    }

    public int getTcTextSize() {
        return this.tcTextSize;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setTcBeanId(int i) {
        this.tcBeanId = i;
    }

    public void setTcBgAlpha(int i) {
        this.tcBgAlpha = i;
    }

    public void setTcBgColor(String str) {
        this.tcBgColor = str;
    }

    public void setTcMode(int i) {
        this.tcMode = i;
    }

    public void setTcSpeed(int i) {
        this.tcSpeed = i;
    }

    public void setTcTextColor(String str) {
        this.tcTextColor = str;
    }

    public void setTcTextLineHeight(int i) {
        this.tcTextLineHeight = i;
    }

    public void setTcTextSize(int i) {
        this.tcTextSize = i;
    }

    public void setUserId(String str) {
        this.userId = str;
    }
}
