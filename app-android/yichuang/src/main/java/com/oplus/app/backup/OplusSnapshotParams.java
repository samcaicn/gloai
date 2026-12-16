package com.oplus.app.backup;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSnapshotParams implements Parcelable {
    public static final Parcelable.Creator<OplusSnapshotParams> CREATOR = new Parcelable.Creator<OplusSnapshotParams>() { // from class: com.oplus.app.backup.OplusSnapshotParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusSnapshotParams createFromParcel(Parcel source) {
            return new Builder().setPackageName(source.readString()).setTargetPath(source.readString()).setUserId(source.readInt()).setOperationType(source.readInt()).setFlags(source.readInt()).build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusSnapshotParams[] newArray(int size) {
            return new OplusSnapshotParams[size];
        }
    };
    public static final int TYPE_CREATE_SNAPSHOT = 1;
    public static final int TYPE_DELETE_SNAPSHOT = 3;
    public static final int TYPE_PRE_CREATE_SNAPSHOT = 2;
    final int flags;
    final int operationType;
    final String packageName;
    final String targetPath;
    final int userId;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private @interface OplusSnapshotType {
    }

    private OplusSnapshotParams(Builder builder) {
        this.packageName = builder.packageName;
        this.targetPath = builder.targetPath;
        this.userId = builder.userId;
        this.operationType = builder.operationType;
        this.flags = builder.flags;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Builder {
        private int flags;
        private int operationType;
        private String packageName;
        private String targetPath;
        private int userId;

        public Builder setPackageName(String packageName) {
            this.packageName = packageName;
            return this;
        }

        public Builder setTargetPath(String targetPath) {
            this.targetPath = targetPath;
            return this;
        }

        public Builder setUserId(int userId) {
            this.userId = userId;
            return this;
        }

        public Builder setOperationType(int operationType) {
            this.operationType = operationType;
            return this;
        }

        public Builder setFlags(int flags) {
            this.flags = flags;
            return this;
        }

        public OplusSnapshotParams build() {
            return new OplusSnapshotParams(this);
        }
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getTargetPath() {
        return this.targetPath;
    }

    public int getUserId() {
        return this.userId;
    }

    public int getOperationType() {
        return this.operationType;
    }

    public int getFlags() {
        return this.flags;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.packageName);
        dest.writeString(this.targetPath);
        dest.writeInt(this.userId);
        dest.writeInt(this.operationType);
        dest.writeInt(this.flags);
    }

    public String toString() {
        return "OplusSnapshotParams { packageName=" + this.packageName + " targetPath=" + this.targetPath + " userId=" + this.userId + " operationType=" + this.operationType + " flags=" + this.flags + '}';
    }
}
