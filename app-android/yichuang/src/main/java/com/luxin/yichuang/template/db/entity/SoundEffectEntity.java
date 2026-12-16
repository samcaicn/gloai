package com.luxin.yichuang.template.db.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SoundEffectEntity implements Parcelable {
    public static final Parcelable.Creator<SoundEffectEntity> CREATOR = new Parcelable.Creator<SoundEffectEntity>() { // from class: com.luxin.yichuang.template.db.entity.SoundEffectEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SoundEffectEntity createFromParcel(Parcel parcel) {
            return new SoundEffectEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SoundEffectEntity[] newArray(int i2) {
            return new SoundEffectEntity[i2];
        }
    };
    private long createTime;
    private Long id;
    private boolean isPlay;
    private long orderTime;
    private long soundEffectDuration;
    private String soundEffectLyricPath;
    private String soundEffectName;
    private String soundEffectPath;
    private int soundEffectType;

    public SoundEffectEntity() {
    }

    public SoundEffectEntity(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.soundEffectName = parcel.readString();
        this.soundEffectPath = parcel.readString();
        this.soundEffectLyricPath = parcel.readString();
        this.createTime = parcel.readLong();
        this.orderTime = parcel.readLong();
        this.soundEffectDuration = parcel.readLong();
        this.soundEffectType = parcel.readInt();
        this.isPlay = parcel.readByte() != 0;
    }

    public SoundEffectEntity(Long l2, String str, String str2, long j2, long j3, long j4, String str3, int i2) {
        this.id = l2;
        this.soundEffectName = str;
        this.soundEffectPath = str2;
        this.createTime = j2;
        this.orderTime = j3;
        this.soundEffectDuration = j4;
        this.soundEffectLyricPath = str3;
        this.soundEffectType = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public Long getId() {
        return this.id;
    }

    public long getOrderTime() {
        return this.orderTime;
    }

    public long getSoundEffectDuration() {
        return this.soundEffectDuration;
    }

    public String getSoundEffectLyricPath() {
        if (TextUtils.isEmpty(this.soundEffectLyricPath)) {
            this.soundEffectLyricPath = "";
        }
        return this.soundEffectLyricPath;
    }

    public String getSoundEffectName() {
        return this.soundEffectName;
    }

    public String getSoundEffectPath() {
        if (!TextUtils.isEmpty(this.soundEffectPath) && this.soundEffectPath.contains("material_sound_effect/template_material") && !this.soundEffectPath.endsWith(".mp3")) {
            this.soundEffectPath += ".mp3";
        }
        return this.soundEffectPath;
    }

    public int getSoundEffectType() {
        return this.soundEffectType;
    }

    public boolean isPlay() {
        return this.isPlay;
    }

    public void setCreateTime(long j2) {
        this.createTime = j2;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setOrderTime(long j2) {
        this.orderTime = j2;
    }

    public void setPlay(boolean z) {
        this.isPlay = z;
    }

    public void setSoundEffectDuration(long j2) {
        this.soundEffectDuration = j2;
    }

    public void setSoundEffectLyricPath(String str) {
        this.soundEffectLyricPath = str;
    }

    public void setSoundEffectName(String str) {
        this.soundEffectName = str;
    }

    public void setSoundEffectPath(String str) {
        this.soundEffectPath = str;
    }

    public void setSoundEffectType(int i2) {
        this.soundEffectType = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeString(this.soundEffectName);
        parcel.writeString(this.soundEffectPath);
        parcel.writeString(this.soundEffectLyricPath);
        parcel.writeLong(this.createTime);
        parcel.writeLong(this.orderTime);
        parcel.writeLong(this.soundEffectDuration);
        parcel.writeInt(this.soundEffectType);
        parcel.writeByte(this.isPlay ? (byte) 1 : (byte) 0);
    }
}
