package android.adservices.topics;

import android.adservices.common.AdServicesResponse;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetTopicsResult extends AdServicesResponse {
    public static final Parcelable.Creator<GetTopicsResult> CREATOR = new Parcelable.Creator<GetTopicsResult>() { // from class: android.adservices.topics.GetTopicsResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetTopicsResult createFromParcel(Parcel in) {
            return new GetTopicsResult(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetTopicsResult[] newArray(int size) {
            return new GetTopicsResult[size];
        }
    };
    private final List<byte[]> mEncapsulatedKeys;
    private final List<byte[]> mEncryptedTopics;
    private final List<String> mEncryptionKeys;
    private final List<Long> mModelVersions;
    private final List<Long> mTaxonomyVersions;
    private final List<Integer> mTopics;

    private GetTopicsResult(int resultCode, String errorMessage, List<Long> taxonomyVersions, List<Long> modelVersions, List<Integer> topics, List<byte[]> encryptedTopics, List<String> encryptionKeys, List<byte[]> encapsulatedKeys) {
        super(resultCode, errorMessage);
        this.mTaxonomyVersions = taxonomyVersions;
        this.mModelVersions = modelVersions;
        this.mTopics = topics;
        this.mEncryptedTopics = encryptedTopics;
        this.mEncryptionKeys = encryptionKeys;
        this.mEncapsulatedKeys = encapsulatedKeys;
    }

    private GetTopicsResult(Parcel in) {
        super(in.readInt(), in.readString());
        this.mTaxonomyVersions = Collections.unmodifiableList(readLongList(in));
        this.mModelVersions = Collections.unmodifiableList(readLongList(in));
        this.mTopics = Collections.unmodifiableList(readIntegerList(in));
        this.mEncryptedTopics = Collections.unmodifiableList(readByteArrayList(in));
        this.mEncryptionKeys = Collections.unmodifiableList(readStringList(in));
        this.mEncapsulatedKeys = Collections.unmodifiableList(readByteArrayList(in));
    }

    @Override // android.adservices.common.AdServicesResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.adservices.common.AdServicesResponse, android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mStatusCode);
        out.writeString(this.mErrorMessage);
        writeLongList(out, this.mTaxonomyVersions);
        writeLongList(out, this.mModelVersions);
        writeIntegerList(out, this.mTopics);
        writeByteArrayList(out, this.mEncryptedTopics);
        writeStringList(out, this.mEncryptionKeys);
        writeByteArrayList(out, this.mEncapsulatedKeys);
    }

    @Override // android.adservices.common.AdServicesResponse
    public boolean isSuccess() {
        return getResultCode() == 0;
    }

    public int getResultCode() {
        return this.mStatusCode;
    }

    @Override // android.adservices.common.AdServicesResponse
    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    public List<Long> getTaxonomyVersions() {
        return this.mTaxonomyVersions;
    }

    public List<Long> getModelVersions() {
        return this.mModelVersions;
    }

    public List<Integer> getTopics() {
        return this.mTopics;
    }

    public List<byte[]> getEncryptedTopics() {
        return this.mEncryptedTopics;
    }

    public List<String> getEncryptionKeys() {
        return this.mEncryptionKeys;
    }

    public List<byte[]> getEncapsulatedKeys() {
        return this.mEncapsulatedKeys;
    }

    public String toString() {
        return "GetTopicsResult{mResultCode=" + this.mStatusCode + ", mErrorMessage='" + this.mErrorMessage + "', mTaxonomyVersions=" + this.mTaxonomyVersions + ", mModelVersions=" + this.mModelVersions + ", mTopics=" + this.mTopics + ", mEncryptedTopics=" + prettyPrint(this.mEncryptedTopics) + ", mEncryptionKeys=" + this.mEncryptionKeys + ", mEncapsulatedKeys=" + prettyPrint(this.mEncapsulatedKeys) + '}';
    }

    private String prettyPrint(List<byte[]> listOfByteArrays) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        for (int index = 0; index < listOfByteArrays.size(); index++) {
            stringBuilder.append(Arrays.toString(listOfByteArrays.get(index)));
            if (index != listOfByteArrays.size() - 1) {
                stringBuilder.append(", ");
            }
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetTopicsResult)) {
            return false;
        }
        GetTopicsResult that = (GetTopicsResult) o;
        return this.mStatusCode == that.mStatusCode && Objects.equals(this.mErrorMessage, that.mErrorMessage) && this.mTaxonomyVersions.equals(that.mTaxonomyVersions) && this.mModelVersions.equals(that.mModelVersions) && this.mTopics.equals(that.mTopics) && equals(this.mEncryptedTopics, that.mEncryptedTopics) && this.mEncryptionKeys.equals(that.mEncryptionKeys);
    }

    private static boolean equals(List<byte[]> list1, List<byte[]> list2) {
        if (list1 == null || list2 == null || list1.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list1.size(); i++) {
            if (!Arrays.equals(list1.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mStatusCode), this.mErrorMessage, this.mTaxonomyVersions, this.mModelVersions, this.mTopics, Integer.valueOf(hashCode(this.mEncryptedTopics)), this.mEncryptionKeys, Integer.valueOf(hashCode(this.mEncryptedTopics)));
    }

    private static int hashCode(List<byte[]> list) {
        int hash = 0;
        for (byte[] bytes : list) {
            hash += Arrays.hashCode(bytes);
        }
        return hash;
    }

    private static List<Long> readLongList(Parcel in) {
        List<Long> list = new ArrayList<>();
        int toReadCount = in.readInt();
        for (int i = 0; i < toReadCount; i++) {
            list.add(Long.valueOf(in.readLong()));
        }
        return list;
    }

    private static List<Integer> readIntegerList(Parcel in) {
        List<Integer> list = new ArrayList<>();
        int toReadCount = in.readInt();
        for (int i = 0; i < toReadCount; i++) {
            list.add(Integer.valueOf(in.readInt()));
        }
        return list;
    }

    private static List<String> readStringList(Parcel in) {
        List<String> list = new ArrayList<>();
        int toReadCount = in.readInt();
        for (int i = 0; i < toReadCount; i++) {
            list.add(in.readString());
        }
        return list;
    }

    private static List<byte[]> readByteArrayList(Parcel in) {
        List<byte[]> list = new ArrayList<>();
        int toReadCount = in.readInt();
        for (int i = 0; i < toReadCount; i++) {
            list.add(in.createByteArray());
        }
        return list;
    }

    private static void writeLongList(Parcel out, List<Long> val) {
        if (val == null) {
            out.writeInt(-1);
            return;
        }
        out.writeInt(val.size());
        for (Long l : val) {
            out.writeLong(l.longValue());
        }
    }

    private static void writeIntegerList(Parcel out, List<Integer> val) {
        if (val == null) {
            out.writeInt(-1);
            return;
        }
        out.writeInt(val.size());
        for (Integer integer : val) {
            out.writeInt(integer.intValue());
        }
    }

    private static void writeStringList(Parcel out, List<String> val) {
        if (val == null) {
            out.writeInt(-1);
            return;
        }
        out.writeInt(val.size());
        for (String string : val) {
            out.writeString(string);
        }
    }

    private static void writeByteArrayList(Parcel out, List<byte[]> val) {
        if (val == null) {
            out.writeInt(-1);
            return;
        }
        out.writeInt(val.size());
        for (byte[] bytes : val) {
            out.writeByteArray(bytes);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mErrorMessage;
        private int mResultCode;
        private List<Long> mTaxonomyVersions = new ArrayList();
        private List<Long> mModelVersions = new ArrayList();
        private List<Integer> mTopics = new ArrayList();
        private List<byte[]> mEncryptedTopics = new ArrayList();
        private List<String> mEncryptionKeys = new ArrayList();
        private List<byte[]> mEncapsulatedKeys = new ArrayList();

        public Builder setResultCode(int resultCode) {
            this.mResultCode = resultCode;
            return this;
        }

        public Builder setErrorMessage(String errorMessage) {
            this.mErrorMessage = errorMessage;
            return this;
        }

        public Builder setTaxonomyVersions(List<Long> taxonomyVersions) {
            this.mTaxonomyVersions = taxonomyVersions;
            return this;
        }

        public Builder setModelVersions(List<Long> modelVersions) {
            this.mModelVersions = modelVersions;
            return this;
        }

        public Builder setTopics(List<Integer> topics) {
            this.mTopics = topics;
            return this;
        }

        public Builder setEncryptedTopics(List<byte[]> encryptedTopics) {
            this.mEncryptedTopics = encryptedTopics;
            return this;
        }

        public Builder setEncryptionKeys(List<String> encryptionKeys) {
            this.mEncryptionKeys = encryptionKeys;
            return this;
        }

        public Builder setEncapsulatedKeys(List<byte[]> encapsulatedKeys) {
            this.mEncapsulatedKeys = encapsulatedKeys;
            return this;
        }

        public GetTopicsResult build() {
            if (this.mTopics == null || this.mTaxonomyVersions == null || this.mModelVersions == null || this.mEncryptedTopics == null || this.mEncryptionKeys == null) {
                throw new IllegalArgumentException("One of the mandatory params of GetTopicsResult is null");
            }
            if (this.mTopics.size() != this.mTaxonomyVersions.size() || this.mTopics.size() != this.mModelVersions.size()) {
                throw new IllegalArgumentException("Size mismatch in Topics");
            }
            if (this.mEncryptedTopics.size() != this.mEncryptionKeys.size() || this.mEncryptedTopics.size() != this.mEncapsulatedKeys.size()) {
                throw new IllegalArgumentException("Size mismatch in EncryptedTopic lists");
            }
            return new GetTopicsResult(this.mResultCode, this.mErrorMessage, this.mTaxonomyVersions, this.mModelVersions, this.mTopics, this.mEncryptedTopics, this.mEncryptionKeys, this.mEncapsulatedKeys);
        }
    }
}
