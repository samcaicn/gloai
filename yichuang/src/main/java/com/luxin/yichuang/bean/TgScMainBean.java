package com.luxin.yichuang.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.oplus.flexiblewindow.FlexibleTaskView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgScMainBean {
    private int count;
    private String cover;
    private String head_image;

    @SerializedName(alternate = {"sucai_id"}, value = "id")
    private long id;
    private boolean isEdit;
    private String json;

    @SerializedName(alternate = {"sucai_name"}, value = "name")
    private String name;
    private double price;
    private String reason;
    private int status1;
    private int type;
    private String url;

    @SerializedName(alternate = {"user_id"}, value = FlexibleTaskView.KEY_USER_ID)
    private String userId;
    private String userName;

    public int getCount() {
        return this.count;
    }

    public String getCover() {
        return this.cover;
    }

    public String getHead_image() {
        return this.head_image;
    }

    public long getId() {
        return this.id;
    }

    public String getJson() {
        return this.json;
    }

    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public String getReason() {
        return this.reason;
    }

    public int getStatus1() {
        return this.status1;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getUserName() {
        return this.userName;
    }

    public boolean isEdit() {
        return this.isEdit;
    }

    public boolean isSvga() {
        if (TextUtils.isEmpty(this.url)) {
            return false;
        }
        return this.url.toLowerCase().endsWith(".svga");
    }

    public void setCount(int i2) {
        this.count = i2;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setEdit(boolean z) {
        this.isEdit = z;
    }

    public void setHead_image(String str) {
        this.head_image = str;
    }

    public void setId(long j2) {
        this.id = j2;
    }

    public void setJson(String str) {
        this.json = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPrice(double d2) {
        this.price = d2;
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public void setStatus1(int i2) {
        this.status1 = i2;
    }

    public void setType(int i2) {
        this.type = i2;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }
}
