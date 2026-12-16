package com.oplus.app.backup;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.oplus.app.backup.OplusFileDetectResult;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusFileDetectResult implements Parcelable {
    public static final Parcelable.Creator<OplusFileDetectResult> CREATOR = new Parcelable.Creator<OplusFileDetectResult>() { // from class: com.oplus.app.backup.OplusFileDetectResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusFileDetectResult createFromParcel(Parcel source) {
            return new OplusFileDetectResult(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusFileDetectResult[] newArray(int size) {
            return new OplusFileDetectResult[size];
        }
    };
    private static final int INDEX_FILE_MTIME = 3;
    private static final int INDEX_FILE_PATH = 0;
    private static final int INDEX_FILE_SIZE = 1;
    private static final int INDEX_FILE_TYPE = 2;
    private static final int RESULT_ITEM_LENGTH = 4;
    private static final String TAG = "OplusFileDetectResult";
    private static final int TYPE_DIRECTION = 4;
    private static final int TYPE_REGULAR_FILE = 8;
    private final List<FileItem> mFileList;
    private final int mResult;

    public OplusFileDetectResult(int result, File file) {
        this.mFileList = new ArrayList();
        this.mResult = result;
        if (result == 1 && file != null) {
            try {
                BufferedReader in = new BufferedReader(new FileReader(file));
                try {
                    ((Stream) in.lines().parallel()).forEach(new Consumer() { // from class: com.oplus.app.backup.OplusFileDetectResult$$ExternalSyntheticLambda2
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            OplusFileDetectResult.this.lambda$new$0((String) obj);
                        }
                    });
                    in.close();
                } finally {
                }
            } catch (IOException e) {
                Log.e(TAG, "parse detect result failed");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(String line) {
        FileItem fileItem = processResultItem(line);
        if (fileItem != null) {
            synchronized (this.mFileList) {
                this.mFileList.add(fileItem);
            }
        }
    }

    public OplusFileDetectResult(int result, File file, int flags) {
        this(result, file);
        sortList(flags);
    }

    public OplusFileDetectResult(String[] resultArray, int flags) {
        this.mFileList = new ArrayList();
        this.mResult = 1;
        for (String line : resultArray) {
            FileItem fileItem = processResultItem(line);
            if (fileItem != null) {
                this.mFileList.add(fileItem);
            }
        }
        sortList(flags);
    }

    public OplusFileDetectResult(Parcel source) {
        this.mFileList = new ArrayList();
        this.mResult = source.readInt();
        source.readTypedList(this.mFileList, FileItem.CREATOR);
    }

    public int getResult() {
        return this.mResult;
    }

    public List<FileItem> getFileList() {
        return this.mFileList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mResult);
        dest.writeTypedList(this.mFileList);
    }

    private FileItem processResultItem(String line) {
        String[] data = line.split("\t");
        if (data.length == 4) {
            long length = Long.parseLong(data[1]);
            boolean isDir = Integer.parseInt(data[2]) == 4;
            return new FileItem(data[0], isDir ? 0L : length, isDir, Long.parseLong(data[3]));
        }
        return null;
    }

    private void sortList(int flags) {
        if ((flags & 1) != 0) {
            this.mFileList.sort(new Comparator() { // from class: com.oplus.app.backup.OplusFileDetectResult$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return OplusFileDetectResult.lambda$sortList$1((OplusFileDetectResult.FileItem) obj, (OplusFileDetectResult.FileItem) obj2);
                }
            });
        } else if ((flags & 2) != 0) {
            this.mFileList.sort(new Comparator() { // from class: com.oplus.app.backup.OplusFileDetectResult$$ExternalSyntheticLambda1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return OplusFileDetectResult.lambda$sortList$2((OplusFileDetectResult.FileItem) obj, (OplusFileDetectResult.FileItem) obj2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int lambda$sortList$1(FileItem o1, FileItem o2) {
        return (int) (o1.mLastModified - o2.mLastModified);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int lambda$sortList$2(FileItem o1, FileItem o2) {
        return (int) (o2.mLastModified - o1.mLastModified);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class FileItem implements Parcelable {
        public static final Parcelable.Creator<FileItem> CREATOR = new Parcelable.Creator<FileItem>() { // from class: com.oplus.app.backup.OplusFileDetectResult.FileItem.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FileItem createFromParcel(Parcel source) {
                return new FileItem(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FileItem[] newArray(int size) {
                return new FileItem[size];
            }
        };
        public final boolean mIsDir;
        public final long mLastModified;
        public final long mLength;
        public final String mPath;

        private FileItem(String path, long length, boolean isDir, long lastModified) {
            this.mPath = path;
            this.mLength = length;
            this.mIsDir = isDir;
            this.mLastModified = lastModified;
        }

        private FileItem(Parcel source) {
            this.mPath = source.readString();
            this.mLength = source.readLong();
            this.mIsDir = source.readBoolean();
            this.mLastModified = source.readLong();
        }

        public String toString() {
            return "FileItem {path=" + this.mPath + " length=" + this.mLength + " isDir=" + this.mIsDir + " lastModified=" + this.mLastModified + '}';
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.mPath);
            dest.writeLong(this.mLength);
            dest.writeBoolean(this.mIsDir);
            dest.writeLong(this.mLastModified);
        }
    }
}
