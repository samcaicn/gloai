package com.luxin.yichuang.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbReservationBean implements Parcelable {
    public static final Parcelable.Creator<ZbReservationBean> CREATOR = new Parcelable.Creator<ZbReservationBean>() { // from class: com.luxin.yichuang.bean.ZbReservationBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ZbReservationBean createFromParcel(Parcel parcel) {
            return new ZbReservationBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ZbReservationBean[] newArray(int i) {
            return new ZbReservationBean[i];
        }
    };
    private int aSwitch;
    private String aSwitchText;
    private String anniuText;
    private int bSwitch;
    private String biejingtu;
    private String content;
    private Long createDate;
    private String date;
    private Integer id;
    private String jiangshi;
    private String luqunErweima;
    private String luqunWenan;
    private String luqunWenan1;
    private String name;
    private String shipinZhiliao1;
    private String shipinZhiliao2;
    private String shipinZhiliao3;
    private String suoluetu;
    private String timeEnd;
    private String timeStart;
    private String tingkeUrl;
    private String title;
    private String touxiang;
    private Integer userId;
    private String weixinUrl;
    private String xiangqingPic;

    public ZbReservationBean(Parcel parcel) {
        this.biejingtu = parcel.readString();
        if (parcel.readByte() == 0) {
            this.createDate = null;
        } else {
            this.createDate = Long.valueOf(parcel.readLong());
        }
        this.date = parcel.readString();
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Integer.valueOf(parcel.readInt());
        }
        this.shipinZhiliao1 = parcel.readString();
        this.shipinZhiliao2 = parcel.readString();
        this.shipinZhiliao3 = parcel.readString();
        this.suoluetu = parcel.readString();
        this.timeEnd = parcel.readString();
        this.timeStart = parcel.readString();
        this.tingkeUrl = parcel.readString();
        this.title = parcel.readString();
        this.jiangshi = parcel.readString();
        this.content = parcel.readString();
        this.name = parcel.readString();
        if (parcel.readByte() == 0) {
            this.userId = null;
        } else {
            this.userId = Integer.valueOf(parcel.readInt());
        }
        this.aSwitch = parcel.readInt();
        this.bSwitch = parcel.readInt();
        this.weixinUrl = parcel.readString();
        this.aSwitchText = parcel.readString();
        this.xiangqingPic = parcel.readString();
        this.touxiang = parcel.readString();
        this.luqunErweima = parcel.readString();
        this.luqunWenan = parcel.readString();
        this.luqunWenan1 = parcel.readString();
        this.anniuText = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAnniuText() {
        return this.anniuText;
    }

    public String getBiejingtu() {
        return this.biejingtu;
    }

    public String getContent() {
        return this.content;
    }

    public Long getCreateDate() {
        return this.createDate;
    }

    public String getDate() {
        return this.date;
    }

    public Integer getId() {
        return this.id;
    }

    public String getJiangshi() {
        return this.jiangshi;
    }

    public String getLuqunErweima() {
        return this.luqunErweima;
    }

    public String getLuqunWenan() {
        return this.luqunWenan;
    }

    public String getLuqunWenan1() {
        return this.luqunWenan1;
    }

    public String getName() {
        return this.name;
    }

    public String getShipinZhiliao1() {
        return this.shipinZhiliao1;
    }

    public String getShipinZhiliao2() {
        return this.shipinZhiliao2;
    }

    public String getShipinZhiliao3() {
        return this.shipinZhiliao3;
    }

    public String getSuoluetu() {
        return this.suoluetu;
    }

    public String getTimeEnd() {
        return this.timeEnd;
    }

    public String getTimeStart() {
        return this.timeStart;
    }

    public String getTingkeUrl() {
        return this.tingkeUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTouxiang() {
        return this.touxiang;
    }

    public Integer getUserId() {
        return this.userId;
    }

    public String getWeixinUrl() {
        return this.weixinUrl;
    }

    public String getXiangqingPic() {
        return this.xiangqingPic;
    }

    public int getaSwitch() {
        return this.aSwitch;
    }

    public String getaSwitchText() {
        return this.aSwitchText;
    }

    public int getbSwitch() {
        return this.bSwitch;
    }

    public void setAnniuText(String str) {
        this.anniuText = str;
    }

    public void setBiejingtu(String str) {
        this.biejingtu = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreateDate(Long l) {
        this.createDate = l;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setId(Integer num) {
        this.id = num;
    }

    public void setJiangshi(String str) {
        this.jiangshi = str;
    }

    public void setLuqunErweima(String str) {
        this.luqunErweima = str;
    }

    public void setLuqunWenan(String str) {
        this.luqunWenan = str;
    }

    public void setLuqunWenan1(String str) {
        this.luqunWenan1 = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setShipinZhiliao1(String str) {
        this.shipinZhiliao1 = str;
    }

    public void setShipinZhiliao2(String str) {
        this.shipinZhiliao2 = str;
    }

    public void setShipinZhiliao3(String str) {
        this.shipinZhiliao3 = str;
    }

    public void setSuoluetu(String str) {
        this.suoluetu = str;
    }

    public void setTimeEnd(String str) {
        this.timeEnd = str;
    }

    public void setTimeStart(String str) {
        this.timeStart = str;
    }

    public void setTingkeUrl(String str) {
        this.tingkeUrl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTouxiang(String str) {
        this.touxiang = str;
    }

    public void setUserId(Integer num) {
        this.userId = num;
    }

    public void setWeixinUrl(String str) {
        this.weixinUrl = str;
    }

    public void setXiangqingPic(String str) {
        this.xiangqingPic = str;
    }

    public void setaSwitch(int i) {
        this.aSwitch = i;
    }

    public void setaSwitchText(String str) {
        this.aSwitchText = str;
    }

    public void setbSwitch(int i) {
        this.bSwitch = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.biejingtu);
        if (this.createDate == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.createDate.longValue());
        }
        parcel.writeString(this.date);
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.id.intValue());
        }
        parcel.writeString(this.shipinZhiliao1);
        parcel.writeString(this.shipinZhiliao2);
        parcel.writeString(this.shipinZhiliao3);
        parcel.writeString(this.suoluetu);
        parcel.writeString(this.timeEnd);
        parcel.writeString(this.timeStart);
        parcel.writeString(this.tingkeUrl);
        parcel.writeString(this.title);
        parcel.writeString(this.jiangshi);
        parcel.writeString(this.content);
        parcel.writeString(this.name);
        if (this.userId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.userId.intValue());
        }
        parcel.writeInt(this.aSwitch);
        parcel.writeInt(this.bSwitch);
        parcel.writeString(this.weixinUrl);
        parcel.writeString(this.aSwitchText);
        parcel.writeString(this.xiangqingPic);
        parcel.writeString(this.touxiang);
        parcel.writeString(this.luqunErweima);
        parcel.writeString(this.luqunWenan);
        parcel.writeString(this.luqunWenan1);
        parcel.writeString(this.anniuText);
    }
}
