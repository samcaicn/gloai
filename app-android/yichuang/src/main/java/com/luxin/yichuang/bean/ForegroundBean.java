package com.luxin.yichuang.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ForegroundBean {
    private List<ForeTypesDTO> foreTypes;
    private List<ForesDTO> fores;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ForeTypesDTO implements Parcelable {
        public static final Parcelable.Creator<ForeTypesDTO> CREATOR = new Parcelable.Creator<ForeTypesDTO>() { // from class: com.luxin.yichuang.bean.ForegroundBean.ForeTypesDTO.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ForeTypesDTO createFromParcel(Parcel parcel) {
                return new ForeTypesDTO(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ForeTypesDTO[] newArray(int i2) {
                return new ForeTypesDTO[i2];
            }
        };
        private int id;
        private String name;

        public ForeTypesDTO(Parcel parcel) {
            this.name = parcel.readString();
            this.id = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public void setId(int i2) {
            this.id = i2;
        }

        public void setName(String str) {
            this.name = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.name);
            parcel.writeInt(this.id);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ForesDTO implements Parcelable {
        public static final Parcelable.Creator<ForesDTO> CREATOR = new Parcelable.Creator<ForesDTO>() { // from class: com.luxin.yichuang.bean.ForegroundBean.ForesDTO.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ForesDTO createFromParcel(Parcel parcel) {
                return new ForesDTO(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ForesDTO[] newArray(int i2) {
                return new ForesDTO[i2];
            }
        };
        private long create_date;
        private int download_count;
        private int fore_type_id;
        private String fore_url;
        private String foregroundJson;
        private int hot_serial;
        private int id;
        private int is_hot;
        private String label;
        private String name;
        private String pic_url;
        private int pid;
        private int serial;
        private int type;
        private long update_date;
        private int vip;

        public ForesDTO(Parcel parcel) {
            this.fore_type_id = parcel.readInt();
            this.pid = parcel.readInt();
            this.label = parcel.readString();
            this.type = parcel.readInt();
            this.update_date = parcel.readLong();
            this.download_count = parcel.readInt();
            this.serial = parcel.readInt();
            this.is_hot = parcel.readInt();
            this.name = parcel.readString();
            this.hot_serial = parcel.readInt();
            this.id = parcel.readInt();
            this.pic_url = parcel.readString();
            this.fore_url = parcel.readString();
            this.vip = parcel.readInt();
            this.create_date = parcel.readLong();
            this.foregroundJson = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public long getCreate_date() {
            return this.create_date;
        }

        public int getDownload_count() {
            return this.download_count;
        }

        public int getFore_type_id() {
            return this.fore_type_id;
        }

        public String getFore_url() {
            return this.fore_url;
        }

        public String getForegroundJson() {
            return this.foregroundJson;
        }

        public int getHot_serial() {
            return this.hot_serial;
        }

        public int getId() {
            return this.id;
        }

        public int getIs_hot() {
            return this.is_hot;
        }

        public String getLabel() {
            return this.label;
        }

        public String getName() {
            return this.name;
        }

        public String getPic_url() {
            return this.pic_url;
        }

        public int getPid() {
            return this.pid;
        }

        public int getSerial() {
            return this.serial;
        }

        public int getType() {
            return this.type;
        }

        public long getUpdate_date() {
            return this.update_date;
        }

        public int getVip() {
            return this.vip;
        }

        public void setCreate_date(long j2) {
            this.create_date = j2;
        }

        public void setDownload_count(int i2) {
            this.download_count = i2;
        }

        public void setFore_type_id(int i2) {
            this.fore_type_id = i2;
        }

        public void setFore_url(String str) {
            this.fore_url = str;
        }

        public void setForegroundJson(String str) {
            this.foregroundJson = str;
        }

        public void setHot_serial(int i2) {
            this.hot_serial = i2;
        }

        public void setId(int i2) {
            this.id = i2;
        }

        public void setIs_hot(int i2) {
            this.is_hot = i2;
        }

        public void setLabel(String str) {
            this.label = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setPic_url(String str) {
            this.pic_url = str;
        }

        public void setPid(int i2) {
            this.pid = i2;
        }

        public void setSerial(int i2) {
            this.serial = i2;
        }

        public void setType(int i2) {
            this.type = i2;
        }

        public void setUpdate_date(long j2) {
            this.update_date = j2;
        }

        public void setVip(int i2) {
            this.vip = i2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.fore_type_id);
            parcel.writeInt(this.pid);
            parcel.writeString(this.label);
            parcel.writeInt(this.type);
            parcel.writeLong(this.update_date);
            parcel.writeInt(this.download_count);
            parcel.writeInt(this.serial);
            parcel.writeInt(this.is_hot);
            parcel.writeString(this.name);
            parcel.writeInt(this.hot_serial);
            parcel.writeInt(this.id);
            parcel.writeString(this.pic_url);
            parcel.writeString(this.fore_url);
            parcel.writeInt(this.vip);
            parcel.writeLong(this.create_date);
            parcel.writeString(this.foregroundJson);
        }
    }

    public List<ForeTypesDTO> getForeTypes() {
        return this.foreTypes;
    }

    public List<ForesDTO> getFores() {
        return this.fores;
    }

    public void setForeTypes(List<ForeTypesDTO> list) {
        this.foreTypes = list;
    }

    public void setFores(List<ForesDTO> list) {
        this.fores = list;
    }
}
