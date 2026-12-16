package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DyZbBean {
    private String dyHead = "";
    private String dyName = "";
    private String tlUrl = "";
    private String tlRoomId = "";
    private int zbDip = 720;
    private int zbFps = 25;
    private boolean isOpenMic = true;

    public String getDyHead() {
        return this.dyHead;
    }

    public String getDyName() {
        return this.dyName;
    }

    public String getTlRoomId() {
        return this.tlRoomId;
    }

    public String getTlUrl() {
        return this.tlUrl;
    }

    public int getZbDip() {
        return this.zbDip;
    }

    public int getZbFps() {
        return this.zbFps;
    }

    public boolean isOpenMic() {
        return this.isOpenMic;
    }

    public void setDyHead(String str) {
        this.dyHead = str;
    }

    public void setDyName(String str) {
        this.dyName = str;
    }

    public void setOpenMic(boolean z) {
        this.isOpenMic = z;
    }

    public void setTlRoomId(String str) {
        this.tlRoomId = str;
    }

    public void setTlUrl(String str) {
        this.tlUrl = str;
    }

    public void setZbDip(int i2) {
        this.zbDip = i2;
    }

    public void setZbFps(int i2) {
        this.zbFps = i2;
    }
}
