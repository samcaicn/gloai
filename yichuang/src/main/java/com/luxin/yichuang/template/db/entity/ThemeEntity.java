package com.luxin.yichuang.template.db.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemeEntity implements Parcelable {
    public static final Parcelable.Creator<ThemeEntity> CREATOR = new Parcelable.Creator<ThemeEntity>() { // from class: com.luxin.yichuang.template.db.entity.ThemeEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ThemeEntity createFromParcel(Parcel parcel) {
            return new ThemeEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ThemeEntity[] newArray(int i2) {
            return new ThemeEntity[i2];
        }
    };
    private Long id;
    private String themeBeanJson;
    private int themeId;
    private String themeName;

    public ThemeEntity() {
    }

    public ThemeEntity(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.themeId = parcel.readInt();
        this.themeName = parcel.readString();
        this.themeBeanJson = parcel.readString();
    }

    public ThemeEntity(Long l2, int i2, String str, String str2) {
        this.id = l2;
        this.themeId = i2;
        this.themeName = str;
        this.themeBeanJson = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Long getId() {
        return this.id;
    }

    public String getThemeBeanJson() {
        return this.themeBeanJson;
    }

    public int getThemeId() {
        return this.themeId;
    }

    public String getThemeName() {
        return this.themeName;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setThemeBeanJson(String str) {
        this.themeBeanJson = str;
    }

    public void setThemeId(int i2) {
        this.themeId = i2;
    }

    public void setThemeName(String str) {
        this.themeName = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeInt(this.themeId);
        parcel.writeString(this.themeName);
        parcel.writeString(this.themeBeanJson);
    }
}
