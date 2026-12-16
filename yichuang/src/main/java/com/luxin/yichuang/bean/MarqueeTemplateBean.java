package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MarqueeTemplateBean {
    private boolean isFixed;
    private String templateName;
    private boolean isSel = false;
    public List<String> marqueeTextList = null;
    private String marqueeTextColor = "";
    private int marqueeTextSizeNum = -1;
    private int textSpeedNum = -1;
    private boolean isMarqueeBgAlpha = false;
    private String marqueeBgColor = "";
    private int marqueeBgAlphaNum = -1;

    public int getMarqueeBgAlphaNum() {
        return this.marqueeBgAlphaNum;
    }

    public String getMarqueeBgColor() {
        return this.marqueeBgColor;
    }

    public String getMarqueeTextColor() {
        return this.marqueeTextColor;
    }

    public List<String> getMarqueeTextList() {
        return this.marqueeTextList;
    }

    public int getMarqueeTextSizeNum() {
        return this.marqueeTextSizeNum;
    }

    public String getTemplateName() {
        return this.templateName;
    }

    public int getTextSpeedNum() {
        return this.textSpeedNum;
    }

    public boolean isFixed() {
        return this.isFixed;
    }

    public boolean isMarqueeBgAlpha() {
        return this.isMarqueeBgAlpha;
    }

    public boolean isSel() {
        return this.isSel;
    }

    public void setFixed(boolean z) {
        this.isFixed = z;
    }

    public void setMarqueeBgAlpha(boolean z) {
        this.isMarqueeBgAlpha = z;
    }

    public void setMarqueeBgAlphaNum(int i2) {
        this.marqueeBgAlphaNum = i2;
    }

    public void setMarqueeBgColor(String str) {
        this.marqueeBgColor = str;
    }

    public void setMarqueeTextColor(String str) {
        this.marqueeTextColor = str;
    }

    public void setMarqueeTextList(List<String> list) {
        this.marqueeTextList = list;
    }

    public void setMarqueeTextSizeNum(int i2) {
        this.marqueeTextSizeNum = i2;
    }

    public void setSel(boolean z) {
        this.isSel = z;
    }

    public void setTemplateName(String str) {
        this.templateName = str;
    }

    public void setTextSpeedNum(int i2) {
        this.textSpeedNum = i2;
    }
}
