package com.luxin.yichuang.template.db.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ActivityNotifyEntity implements Parcelable {
    public static final Parcelable.Creator<ActivityNotifyEntity> CREATOR = new Parcelable.Creator<ActivityNotifyEntity>() { // from class: com.luxin.yichuang.template.db.entity.ActivityNotifyEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ActivityNotifyEntity createFromParcel(Parcel parcel) {
            return new ActivityNotifyEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ActivityNotifyEntity[] newArray(int i) {
            return new ActivityNotifyEntity[i];
        }
    };
    private Long id;
    private int interval;
    private int push_count;
    private int push_count_type;
    private Long show_Moment;
    private int show_count;

    public ActivityNotifyEntity(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.push_count = parcel.readInt();
        this.push_count_type = parcel.readInt();
        this.interval = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.show_Moment = null;
        } else {
            this.show_Moment = Long.valueOf(parcel.readLong());
        }
        this.show_count = parcel.readInt();
    }

    public static Parcelable.Creator<ActivityNotifyEntity> getCREATOR() {
        return CREATOR;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Long getId() {
        return this.id;
    }

    public int getInterval() {
        return this.interval;
    }

    public int getPush_count() {
        return this.push_count;
    }

    public int getPush_count_type() {
        return this.push_count_type;
    }

    public Long getShow_Moment() {
        return this.show_Moment;
    }

    public int getShow_count() {
        return this.show_count;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setInterval(int i) {
        this.interval = i;
    }

    public void setPush_count(int i) {
        this.push_count = i;
    }

    public void setPush_count_type(int i) {
        this.push_count_type = i;
    }

    public void setShow_Moment(Long l) {
        this.show_Moment = l;
    }

    public void setShow_count(int i) {
        this.show_count = i;
    }

    public String toString() {
        return "ActivityNotifyEntity{id=" + this.id + ", push_count=" + this.push_count + ", push_count_type=" + this.push_count_type + ", interval=" + this.interval + ", show_Moment=" + this.show_Moment + ", show_count=" + this.show_count + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeInt(this.push_count);
        parcel.writeInt(this.push_count_type);
        parcel.writeInt(this.interval);
        if (this.show_Moment == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.show_Moment.longValue());
        }
        parcel.writeInt(this.show_count);
    }

    public ActivityNotifyEntity(Long l, int i, int i2, int i3, Long l2, int i4) {
        this.id = l;
        this.push_count = i;
        this.push_count_type = i2;
        this.interval = i3;
        this.show_Moment = l2;
        this.show_count = i4;
    }

    public ActivityNotifyEntity() {
    }
}
