package android.os.storage;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class StorageHealthInfoItem {
    private final String mDescription;
    private final boolean mHighFirst;
    private final int mLength;
    private final String mName;
    private final int mOffset;
    private int mValue;

    public StorageHealthInfoItem(String name, int offset, int length, boolean highFirst, String description) {
        this.mName = name;
        this.mOffset = offset;
        this.mLength = length;
        this.mHighFirst = highFirst;
        this.mDescription = description;
    }

    public String getName() {
        return this.mName;
    }

    public int getOffset() {
        return this.mOffset;
    }

    public int getLength() {
        return this.mLength;
    }

    public boolean getHighFirst() {
        return this.mHighFirst;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public void setValue(int value) {
        this.mValue = value;
    }

    public int getValue() {
        return this.mValue;
    }
}
