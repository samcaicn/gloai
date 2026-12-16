package com.oplus.app.backup;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusHashDetectResult implements Parcelable {
    public static final Parcelable.Creator<OplusHashDetectResult> CREATOR = new Parcelable.Creator<OplusHashDetectResult>() { // from class: com.oplus.app.backup.OplusHashDetectResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusHashDetectResult createFromParcel(Parcel source) {
            return new OplusHashDetectResult(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusHashDetectResult[] newArray(int size) {
            return new OplusHashDetectResult[size];
        }
    };
    private static final int INDEX_FILE_HASH = 1;
    private static final int INDEX_FILE_PATH = 0;
    private static final int RESULT_ITEM_LENGTH = 2;
    private static final String TAG = "OplusHashDetectResult";
    private final List<HashItem> mHashList;
    private final int mResult;

    private OplusHashDetectResult(Builder builder) {
        this.mHashList = new ArrayList();
        this.mResult = builder.mResult;
        if (this.mResult == 1 && builder.mFile != null) {
            try {
                BufferedReader in = new BufferedReader(new FileReader(builder.mFile));
                try {
                    ((Stream) in.lines().parallel()).forEach(new Consumer() { // from class: com.oplus.app.backup.OplusHashDetectResult$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            OplusHashDetectResult.this.lambda$new$0((String) obj);
                        }
                    });
                    in.close();
                } finally {
                }
            } catch (IOException e) {
                Log.e(TAG, "parse detect result failed");
            }
        }
        if (this.mResult == 1 && builder.mArray != null) {
            for (String line : builder.mArray) {
                HashItem hashItem = processResultItem(line);
                if (hashItem != null) {
                    synchronized (this.mHashList) {
                        this.mHashList.add(hashItem);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(String line) {
        HashItem fileItem = processResultItem(line);
        if (fileItem != null) {
            synchronized (this.mHashList) {
                this.mHashList.add(fileItem);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Builder {
        private int mResult = 0;
        private File mFile = null;
        private String[] mArray = null;

        public Builder setResult(int result) {
            this.mResult = result;
            return this;
        }

        public Builder setResultFile(File file) {
            this.mFile = file;
            return this;
        }

        public Builder setResultArray(String[] array) {
            this.mArray = array;
            return this;
        }

        public OplusHashDetectResult build() {
            return new OplusHashDetectResult(this);
        }
    }

    public int getResult() {
        return this.mResult;
    }

    public List<HashItem> getHashList() {
        ArrayList arrayList;
        synchronized (this.mHashList) {
            arrayList = new ArrayList(this.mHashList);
        }
        return arrayList;
    }

    public OplusHashDetectResult(Parcel source) {
        this.mHashList = new ArrayList();
        this.mResult = source.readInt();
        synchronized (this.mHashList) {
            source.readTypedList(this.mHashList, HashItem.CREATOR);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mResult);
        synchronized (this.mHashList) {
            dest.writeTypedList(this.mHashList);
        }
    }

    private HashItem processResultItem(String line) {
        String[] data = line.split("\t");
        if (data.length == 2) {
            return new HashItem(data[0], data[1]);
        }
        return null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class HashItem implements Parcelable {
        public static final Parcelable.Creator<HashItem> CREATOR = new Parcelable.Creator<HashItem>() { // from class: com.oplus.app.backup.OplusHashDetectResult.HashItem.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public HashItem createFromParcel(Parcel source) {
                return new HashItem(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public HashItem[] newArray(int size) {
                return new HashItem[size];
            }
        };
        public String mHash;
        public String mPath;

        private HashItem(String path, String hash) {
            this.mPath = path;
            this.mHash = hash;
        }

        private HashItem(Parcel source) {
            this.mPath = source.readString();
            this.mHash = source.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.mPath);
            dest.writeString(this.mHash);
        }

        public String toString() {
            return "FileItem {path=" + this.mPath + " hash=" + this.mHash + '}';
        }
    }
}
