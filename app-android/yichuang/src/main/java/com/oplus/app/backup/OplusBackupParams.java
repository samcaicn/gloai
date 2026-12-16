package com.oplus.app.backup;

import android.content.pm.StringParceledListSlice;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusBackupParams implements Parcelable {
    public static final Parcelable.Creator<OplusBackupParams> CREATOR = new Parcelable.Creator<OplusBackupParams>() { // from class: com.oplus.app.backup.OplusBackupParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusBackupParams createFromParcel(Parcel source) {
            return new Builder().setUserId(source.readInt()).setBackupToDir(source.readString()).setIncludeApks(source.readBoolean()).setPkg(source.readString()).setBackupScheme(((StringParceledListSlice) StringParceledListSlice.CREATOR.createFromParcel(source)).getList()).setFlags(source.readInt()).build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusBackupParams[] newArray(int size) {
            return new OplusBackupParams[size];
        }
    };
    private static final int MAX_NUM_OF_SCHEME_PRINT = 100;
    final StringParceledListSlice backupScheme;
    final String backupToDir;
    final int flags;
    final boolean includeApks;
    final String pkg;
    final int userId;

    private OplusBackupParams(Builder builder) {
        this.userId = builder.userId;
        this.backupToDir = builder.backupToDir;
        this.includeApks = builder.includeApks;
        this.pkg = builder.pkg;
        this.backupScheme = builder.backupScheme;
        this.flags = builder.flags;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Builder {
        private StringParceledListSlice backupScheme = StringParceledListSlice.emptyList();
        private String backupToDir;
        private int flags;
        private boolean includeApks;
        private String pkg;
        private int userId;

        public Builder setUserId(int userId) {
            this.userId = userId;
            return this;
        }

        public Builder setBackupToDir(String backupToDir) {
            this.backupToDir = backupToDir;
            return this;
        }

        public Builder setIncludeApks(boolean includeApks) {
            this.includeApks = includeApks;
            return this;
        }

        public Builder setPkg(String pkg) {
            this.pkg = pkg;
            return this;
        }

        public Builder setBackupScheme(List<String> backupScheme) {
            if (backupScheme != null) {
                this.backupScheme = new StringParceledListSlice(backupScheme);
            }
            return this;
        }

        public Builder setFlags(int flags) {
            this.flags = flags;
            return this;
        }

        public OplusBackupParams build() {
            if (this.backupToDir == null || this.pkg == null) {
                throw new IllegalStateException("backupToDir or pkg could not be null");
            }
            return new OplusBackupParams(this);
        }
    }

    public int getUserId() {
        return this.userId;
    }

    public String getBackupToDir() {
        return this.backupToDir;
    }

    public boolean isIncludeApks() {
        return this.includeApks;
    }

    public String getPkg() {
        return this.pkg;
    }

    public List<String> getBackupScheme() {
        return this.backupScheme.getList();
    }

    public StringParceledListSlice getBackupSchemeParcel() {
        return this.backupScheme;
    }

    public int getFlags() {
        return this.flags;
    }

    public String toString() {
        List<String> schemeList = this.backupScheme.getList();
        String backupSchemeStr = schemeList.size() > 100 ? String.valueOf(schemeList.size()) : schemeList.toString();
        return "OplusBackupParams { userId=" + this.userId + " backupToDir=" + this.backupToDir + " includeApks=" + this.includeApks + " pkg=" + this.pkg + " backupScheme=" + backupSchemeStr + " flags=" + this.flags + '}';
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.userId);
        dest.writeString(this.backupToDir);
        dest.writeBoolean(this.includeApks);
        dest.writeString(this.pkg);
        this.backupScheme.writeToParcel(dest, flags);
        dest.writeInt(this.flags);
    }
}
