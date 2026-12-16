package com.luxin.yichuang.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.documentfile.provider.DocumentFile;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FilePathBean implements Parcelable {
    public static final Parcelable.Creator<FilePathBean> CREATOR = new Parcelable.Creator<FilePathBean>() { // from class: com.luxin.yichuang.bean.FilePathBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FilePathBean createFromParcel(Parcel parcel) {
            return new FilePathBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FilePathBean[] newArray(int i) {
            return new FilePathBean[i];
        }
    };
    private long Size;
    private DocumentFile documentFile;
    private long duration;
    private File file;
    private String filePath;
    private String filePathName;
    private boolean isCheck;
    private boolean isPlay;
    private long time;

    public FilePathBean() {
    }

    public FilePathBean(Parcel parcel) {
        this.filePath = parcel.readString();
        this.filePathName = parcel.readString();
        this.time = parcel.readLong();
        this.Size = parcel.readLong();
        this.duration = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DocumentFile getDocumentFile() {
        return this.documentFile;
    }

    public long getDuration() {
        return this.duration;
    }

    public File getFile() {
        return this.file;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public String getFilePathName() {
        return this.filePathName;
    }

    public long getSize() {
        return this.Size;
    }

    public long getTime() {
        return this.time;
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public boolean isPlay() {
        return this.isPlay;
    }

    public void setCheck(boolean z) {
        this.isCheck = z;
    }

    public void setDocumentFile(DocumentFile documentFile) {
        this.documentFile = documentFile;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public void setFilePathName(String str) {
        this.filePathName = str;
    }

    public void setPlay(boolean z) {
        this.isPlay = z;
    }

    public void setSize(long j) {
        this.Size = j;
    }

    public void setTime(long j) {
        this.time = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.filePath);
        parcel.writeString(this.filePathName);
        parcel.writeLong(this.time);
        parcel.writeLong(this.Size);
        parcel.writeLong(this.duration);
    }
}
