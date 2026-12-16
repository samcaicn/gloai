package com.bytedance.android.livesdkapi.model;

import android.text.TextUtils;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SeiRegion {
    public static final int STATE_CONNECTION_LOST = 1;
    public static final int STATE_NORMAL = 0;
    public static final int TYPE_AUDIO = 2;
    public static final int TYPE_PLACEHOLDER = 0;
    public static final int TYPE_VIDEO = 1;

    @SerializedName("account")
    private String account;

    @SerializedName("alpha")
    private int alpha;

    @SerializedName("h")
    private double height;

    @SerializedName("mute_audio")
    public int muteAudio;

    @SerializedName("p")
    public int position;

    @SerializedName("stat")
    private int status;

    @SerializedName("talk")
    public int talk;

    @SerializedName("type")
    private int type;

    @SerializedName(Api.KEY_UID)
    private long uid;

    @SerializedName("uid_str")
    public String uidStr;

    @SerializedName("w")
    private double width;

    @SerializedName("x")
    private double x;

    @SerializedName("y")
    private double y;

    @SerializedName("zorder")
    private int zOrder;

    public int getType() {
        return this.type;
    }

    public SeiRegion setType(int i) {
        this.type = i;
        return this;
    }

    public String getAccount() {
        return this.account;
    }

    public SeiRegion setAccount(String str) {
        this.account = str;
        return this;
    }

    public int getAlpha() {
        return this.alpha;
    }

    public SeiRegion setAlpha(int i) {
        this.alpha = i;
        return this;
    }

    public double getWidth() {
        return this.width;
    }

    public SeiRegion setWidth(double d) {
        this.width = d;
        return this;
    }

    public double getHeight() {
        return this.height;
    }

    public SeiRegion setHeight(double d) {
        this.height = d;
        return this;
    }

    public double getX() {
        return this.x;
    }

    public SeiRegion setX(double d) {
        this.x = d;
        return this;
    }

    public double getY() {
        return this.y;
    }

    public SeiRegion setY(double d) {
        this.y = d;
        return this;
    }

    public int getzOrder() {
        return this.zOrder;
    }

    public SeiRegion setzOrder(int i) {
        this.zOrder = i;
        return this;
    }

    public int getStatus() {
        return this.status;
    }

    public SeiRegion setStatus(int i) {
        this.status = i;
        return this;
    }

    public long getUid() {
        return this.uid;
    }

    public SeiRegion setUid(long j) {
        this.uid = j;
        return this;
    }

    public SeiRegion setUidStr(String str) {
        this.uidStr = str;
        return this;
    }

    public boolean isTalking() {
        return this.talk > 0;
    }

    public int getTalk() {
        return this.talk;
    }

    public SeiRegion setTalk(int i) {
        this.talk = i;
        return this;
    }

    public boolean isMuteAudio() {
        return this.muteAudio == 1;
    }

    public void setMuteAudio(int i) {
        this.muteAudio = i;
    }

    public String getInteractId() {
        if (TextUtils.isEmpty(this.uidStr) || isExceptionData(this.uidStr)) {
            return String.valueOf(this.uid);
        }
        return this.uidStr;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    private boolean isExceptionData(String str) {
        return "null".equals(str) || "nil".equals(str);
    }
}
