package com.luxin.yichuang.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveTaibenBean implements Parcelable {
    public static final Parcelable.Creator<LiveTaibenBean> CREATOR = new Parcelable.Creator<LiveTaibenBean>() { // from class: com.luxin.yichuang.bean.LiveTaibenBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveTaibenBean createFromParcel(Parcel parcel) {
            return new LiveTaibenBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveTaibenBean[] newArray(int i2) {
            return new LiveTaibenBean[i2];
        }
    };
    private long createDate;
    private int id;
    private boolean isSelect;
    private List<WordsBean> scriptList;
    private int status;
    private String title;
    private int type;
    private long updateDate;
    private int userId;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class WordsBean implements Parcelable {
        public static final Parcelable.Creator<WordsBean> CREATOR = new Parcelable.Creator<WordsBean>() { // from class: com.luxin.yichuang.bean.LiveTaibenBean.WordsBean.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public WordsBean createFromParcel(Parcel parcel) {
                return new WordsBean(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public WordsBean[] newArray(int i2) {
                return new WordsBean[i2];
            }
        };
        private String content;
        private int id;
        private int scriptId;
        private String wordsName;
        private int wordsTypeId;

        public WordsBean() {
        }

        public WordsBean(Parcel parcel) {
            this.id = parcel.readInt();
            this.wordsTypeId = parcel.readInt();
            this.wordsName = parcel.readString();
            this.content = parcel.readString();
            this.scriptId = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getContent() {
            return this.content;
        }

        public int getId() {
            return this.id;
        }

        public int getScriptId() {
            return this.scriptId;
        }

        public String getWordsName() {
            return this.wordsName;
        }

        public int getWordsTypeId() {
            return this.wordsTypeId;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setId(int i2) {
            this.id = i2;
        }

        public void setScriptId(int i2) {
            this.scriptId = i2;
        }

        public void setWordsName(String str) {
            this.wordsName = str;
        }

        public void setWordsTypeId(int i2) {
            this.wordsTypeId = i2;
        }

        public String toString() {
            return "WordsBean{id=" + this.id + ", wordsTypeId=" + this.wordsTypeId + ", wordsName='" + this.wordsName + "', content='" + this.content + "', scriptId=" + this.scriptId + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.id);
            parcel.writeInt(this.wordsTypeId);
            parcel.writeString(this.wordsName);
            parcel.writeString(this.content);
            parcel.writeInt(this.scriptId);
        }
    }

    public LiveTaibenBean() {
    }

    public LiveTaibenBean(Parcel parcel) {
        this.id = parcel.readInt();
        this.userId = parcel.readInt();
        this.title = parcel.readString();
        this.status = parcel.readInt();
        this.type = parcel.readInt();
        this.createDate = parcel.readLong();
        this.updateDate = parcel.readLong();
        ArrayList arrayList = new ArrayList();
        parcel.readTypedList(arrayList, WordsBean.CREATOR);
        this.scriptList = arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCreateDate() {
        return this.createDate;
    }

    public int getId() {
        return this.id;
    }

    public List<WordsBean> getScriptList() {
        return this.scriptList;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public long getUpdateDate() {
        return this.updateDate;
    }

    public int getUserId() {
        return this.userId;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setCreateDate(long j2) {
        this.createDate = j2;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setScriptList(List<WordsBean> list) {
        this.scriptList = list;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public void setStatus(int i2) {
        this.status = i2;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i2) {
        this.type = i2;
    }

    public void setUpdateDate(long j2) {
        this.updateDate = j2;
    }

    public void setUserId(int i2) {
        this.userId = i2;
    }

    public String toString() {
        return "LiveTaibenBean{id=" + this.id + ", userId=" + this.userId + ", title='" + this.title + "', status=" + this.status + ", status=" + this.type + ", createDate=" + this.createDate + ", updateDate=" + this.updateDate + ", scriptList=" + ((Object) this.scriptList) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.id);
        parcel.writeInt(this.userId);
        parcel.writeString(this.title);
        parcel.writeInt(this.status);
        parcel.writeInt(this.type);
        parcel.writeLong(this.createDate);
        parcel.writeLong(this.updateDate);
        parcel.writeTypedList(this.scriptList);
    }
}
