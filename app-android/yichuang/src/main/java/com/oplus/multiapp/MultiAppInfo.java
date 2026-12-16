package com.oplus.multiapp;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MultiAppInfo implements Parcelable {
    public static final int ACCESS_DEFAULT = 0;
    public static final int ACCESS_MAIN_APP = 1;
    public static final int ACCESS_MULTI_APP = 2;
    public static final Parcelable.Creator<MultiAppInfo> CREATOR = new Parcelable.Creator<MultiAppInfo>() { // from class: com.oplus.multiapp.MultiAppInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MultiAppInfo createFromParcel(Parcel source) {
            return new MultiAppInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MultiAppInfo[] newArray(int size) {
            return new MultiAppInfo[size];
        }
    };
    public static final int STATUS_CREATED = 1;
    public static final int STATUS_DEFAULT = 0;
    public static final int STATUS_DISABLED = 4;
    public static final int STATUS_ENABLED = 2;
    private int mAccessMode;
    private String mAlias;
    private int mLabelMatchedEndIndex;
    private int mLabelMatchedStartIndex;
    private String mPackageName;
    private int mStatus;
    private String mTitle;

    public MultiAppInfo() {
    }

    public MultiAppInfo(Parcel in) {
        this.mPackageName = in.readString();
        this.mTitle = in.readString();
        this.mAlias = in.readString();
        this.mStatus = in.readInt();
        this.mAccessMode = in.readInt();
        this.mLabelMatchedStartIndex = in.readInt();
        this.mLabelMatchedEndIndex = in.readInt();
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public void setPackageName(String packageName) {
        this.mPackageName = packageName;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public void setTitle(String title) {
        this.mTitle = title;
    }

    public String getAlias() {
        return this.mAlias;
    }

    public void setAlias(String alias) {
        this.mAlias = alias;
    }

    public int getStatus() {
        return this.mStatus;
    }

    public void setStatus(int status) {
        this.mStatus = status;
    }

    public int getAccessMode() {
        return this.mAccessMode;
    }

    public void setAccessMode(int accessMode) {
        this.mAccessMode = accessMode;
    }

    public int getStartIndex() {
        return this.mLabelMatchedStartIndex;
    }

    public void setStartIndex(int index) {
        this.mLabelMatchedStartIndex = index;
    }

    public int getEndIndex() {
        return this.mLabelMatchedEndIndex;
    }

    public void setEndIndex(int index) {
        this.mLabelMatchedEndIndex = index;
    }

    public boolean isCreated() {
        return 1 == (getStatus() & 1);
    }

    public boolean isEnabled() {
        return 2 == (getStatus() & 2);
    }

    public boolean isDisabled() {
        return 4 == (getStatus() & 4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mPackageName);
        dest.writeString(this.mTitle);
        dest.writeString(this.mAlias);
        dest.writeInt(this.mStatus);
        dest.writeInt(this.mAccessMode);
        dest.writeInt(this.mLabelMatchedStartIndex);
        dest.writeInt(this.mLabelMatchedEndIndex);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MultiAppInfo)) {
            return false;
        }
        MultiAppInfo that = (MultiAppInfo) o;
        return this.mStatus == that.mStatus && this.mAccessMode == that.mAccessMode && Objects.equals(this.mPackageName, that.mPackageName) && Objects.equals(this.mAlias, that.mAlias) && Objects.equals(this.mTitle, that.mTitle);
    }

    public int hashCode() {
        return Objects.hash(this.mPackageName, Integer.valueOf(this.mStatus), this.mAlias, this.mTitle, Integer.valueOf(this.mAccessMode));
    }

    public String toString() {
        return "MultiAppInfo{status=" + this.mStatus + ", packageName='" + this.mPackageName + "', alias='" + this.mAlias + "', title='" + this.mTitle + "', accessMode=" + this.mAccessMode + ", mLabelMatchedStartIndex=" + this.mLabelMatchedStartIndex + ", mLabelMatchedEndIndex=" + this.mLabelMatchedEndIndex + ", isCreated=" + isCreated() + ", isDisabled()=" + isDisabled() + ", isEnabled=" + isEnabled() + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class MultiAppInfoComparator implements Comparator<MultiAppInfo> {
        private static final int TYPE_CHINESE = 3;
        private static final char TYPE_CHINESE_MAX = 40869;
        private static final char TYPE_CHINESE_MIN = 19968;
        private static final int TYPE_LETTER = 2;
        private static final char TYPE_LETTER_MAX_1 = 'Z';
        private static final char TYPE_LETTER_MAX_2 = 'z';
        private static final char TYPE_LETTER_MIN_1 = 'A';
        private static final char TYPE_LETTER_MIN_2 = 'a';
        private static final int TYPE_NUMBER = 1;
        private static final int TYPE_NUMBER_BIT_MAX = 8;
        private static final char TYPE_NUM_MAX = '9';
        private static final char TYPE_NUM_MIN = '0';
        private static final int TYPE_OTHER = 4;
        private final Collator mCollator = Collator.getInstance(Locale.CHINA);

        @Override // java.util.Comparator
        public int compare(MultiAppInfo info1, MultiAppInfo info2) {
            String title1 = info1.getTitle();
            String title2 = info2.getTitle();
            if (TextUtils.isEmpty(title1) || TextUtils.isEmpty(title2)) {
                return TextUtils.isEmpty(title1) ? TextUtils.isEmpty(title2) ? 0 : -1 : TextUtils.isEmpty(title2) ? 1 : 0;
            }
            return compare1(title1, title2);
        }

        private int compare1(String s1, String s2) {
            int len1 = s1.length();
            int len2 = s2.length();
            int limit = Math.min(len1, len2);
            for (int i = 0; i < limit; i++) {
                char c1 = s1.charAt(i);
                char c2 = s2.charAt(i);
                int type1 = getLetterType(c1);
                int type2 = getLetterType(c2);
                if (type1 == type2) {
                    switch (type1) {
                        case 1:
                            int n1 = getNumber(s1.substring(i));
                            int n2 = getNumber(s2.substring(i));
                            if (n1 != n2) {
                                return Integer.compare(n1, n2);
                            }
                            break;
                        case 2:
                            char c11 = Character.toLowerCase(c1);
                            char c22 = Character.toLowerCase(c2);
                            if (c11 != c22) {
                                return Character.compare(c11, c22);
                            }
                            break;
                        case 3:
                            if (c1 != c2) {
                                return this.mCollator.compare(s1.substring(i), s2.substring(i));
                            }
                            break;
                        default:
                            if (c1 != c2) {
                                return Character.compare(c1, c2);
                            }
                            break;
                    }
                } else {
                    return Integer.compare(type1, type2);
                }
            }
            int i2 = Integer.compare(len1, len2);
            return i2;
        }

        private int getLetterType(char c) {
            if (c >= 19968 && c <= 40869) {
                return 3;
            }
            if (isNum(c)) {
                return 1;
            }
            if (isLetter(c)) {
                return 2;
            }
            return 4;
        }

        private int getNumber(String str) {
            int bits = 0;
            for (int i = 0; i < str.length() && str.charAt(i) >= '0' && str.charAt(i) <= '9'; i++) {
                bits++;
            }
            if (bits > 8) {
                return -3;
            }
            if (bits <= 0) {
                return Integer.MAX_VALUE;
            }
            int num = Integer.parseInt(str.substring(0, bits));
            return num;
        }

        private boolean isNum(char c) {
            return c >= '0' && c <= '9';
        }

        private boolean isLetter(char c) {
            return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
        }
    }
}
