package com.luxin.yichuang.event;

import com.luxin.yichuang.template.db.entity.BgBean;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControlThemeInfoEvent {
    private List<String> bgNames;
    private int bgSaveLocationType;
    private String currentBgName;
    private int currentForeground;
    private String currentThemeName;
    private boolean isThemeLoop = false;
    private int nextThemeBgNum;
    private String nextThemeName;
    private List<BgBean.RelevancePendantBean> pendantBeanList;
    private int prevThemeBgNum;
    private String prevThemeName;
    private Map<String, Integer> templateMap;
    private long videoTime;

    public List<String> getBgNames() {
        return this.bgNames;
    }

    public int getBgSaveLocationType() {
        return this.bgSaveLocationType;
    }

    public String getCurrentBgName() {
        return this.currentBgName;
    }

    public int getCurrentForeground() {
        return this.currentForeground;
    }

    public String getCurrentThemeName() {
        return this.currentThemeName;
    }

    public int getNextThemeBgNum() {
        return this.nextThemeBgNum;
    }

    public String getNextThemeName() {
        return this.nextThemeName;
    }

    public List<BgBean.RelevancePendantBean> getPendantBeanList() {
        return this.pendantBeanList;
    }

    public int getPrevThemeBgNum() {
        return this.prevThemeBgNum;
    }

    public String getPrevThemeName() {
        return this.prevThemeName;
    }

    public Map<String, Integer> getTemplateMap() {
        return this.templateMap;
    }

    public long getVideoTime() {
        return this.videoTime;
    }

    public boolean isThemeLoop() {
        return this.isThemeLoop;
    }

    public void setBgNames(List<String> list) {
        this.bgNames = list;
    }

    public void setBgSaveLocationType(int i) {
        this.bgSaveLocationType = i;
    }

    public void setCurrentBgName(String str) {
        this.currentBgName = str;
    }

    public void setCurrentForeground(int i) {
        this.currentForeground = i;
    }

    public void setCurrentThemeName(String str) {
        this.currentThemeName = str;
    }

    public void setNextThemeBgNum(int i) {
        this.nextThemeBgNum = i;
    }

    public void setNextThemeName(String str) {
        this.nextThemeName = str;
    }

    public void setPendantBeanList(List<BgBean.RelevancePendantBean> list) {
        this.pendantBeanList = list;
    }

    public void setPrevThemeBgNum(int i) {
        this.prevThemeBgNum = i;
    }

    public void setPrevThemeName(String str) {
        this.prevThemeName = str;
    }

    public void setTemplateMap(Map<String, Integer> map) {
        this.templateMap = map;
    }

    public void setThemeLoop(boolean z) {
        this.isThemeLoop = z;
    }

    public void setVideoTime(long j) {
        this.videoTime = j;
    }
}
