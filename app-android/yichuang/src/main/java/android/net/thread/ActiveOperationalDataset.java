package android.net.thread;

import android.annotation.SystemApi;
import android.net.IpPrefix;
import android.net.connectivity.com.android.internal.util.Preconditions;
import android.net.connectivity.com.android.net.module.util.HexDump;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.io.ByteArrayOutputStream;
import java.net.Inet6Address;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class ActiveOperationalDataset implements Parcelable {
    public static final int CHANNEL_MAX_24_GHZ = 26;
    public static final int CHANNEL_MIN_24_GHZ = 11;
    public static final int CHANNEL_PAGE_24_GHZ = 0;
    public static final Parcelable.Creator<ActiveOperationalDataset> CREATOR = new Parcelable.Creator<ActiveOperationalDataset>() { // from class: android.net.thread.ActiveOperationalDataset.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ActiveOperationalDataset createFromParcel(Parcel in) {
            return ActiveOperationalDataset.fromThreadTlvs(in.createByteArray());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ActiveOperationalDataset[] newArray(int size) {
            return new ActiveOperationalDataset[size];
        }
    };
    private static final int LENGTH_CHANNEL = 3;
    public static final int LENGTH_EXTENDED_PAN_ID = 8;
    public static final int LENGTH_MAX_DATASET_TLVS = 254;
    public static final int LENGTH_MAX_NETWORK_NAME_BYTES = 16;
    public static final int LENGTH_MESH_LOCAL_PREFIX_BITS = 64;
    public static final int LENGTH_MIN_NETWORK_NAME_BYTES = 1;
    public static final int LENGTH_NETWORK_KEY = 16;
    private static final int LENGTH_PAN_ID = 2;
    public static final int LENGTH_PSKC = 16;
    public static final byte MESH_LOCAL_PREFIX_FIRST_BYTE = -3;
    public static final int TYPE_ACTIVE_TIMESTAMP = 14;
    public static final int TYPE_CHANNEL = 0;
    public static final int TYPE_CHANNEL_MASK = 53;
    public static final int TYPE_EXTENDED_PAN_ID = 2;
    public static final int TYPE_MESH_LOCAL_PREFIX = 7;
    public static final int TYPE_NETWORK_KEY = 5;
    public static final int TYPE_NETWORK_NAME = 3;
    public static final int TYPE_PAN_ID = 1;
    public static final int TYPE_PSKC = 4;
    public static final int TYPE_SECURITY_POLICY = 12;
    private final OperationalDatasetTimestamp mActiveTimestamp;
    private final int mChannel;
    private final SparseArray<byte[]> mChannelMask;
    private final int mChannelPage;
    private final byte[] mExtendedPanId;
    private final IpPrefix mMeshLocalPrefix;
    private final byte[] mNetworkKey;
    private final String mNetworkName;
    private final int mPanId;
    private final byte[] mPskc;
    private final SecurityPolicy mSecurityPolicy;
    private final SparseArray<byte[]> mUnknownTlvs;

    private ActiveOperationalDataset(Builder builder) {
        this((OperationalDatasetTimestamp) Objects.requireNonNull(builder.mActiveTimestamp), (String) Objects.requireNonNull(builder.mNetworkName), (byte[]) Objects.requireNonNull(builder.mExtendedPanId), ((Integer) Objects.requireNonNull(builder.mPanId)).intValue(), ((Integer) Objects.requireNonNull(builder.mChannelPage)).intValue(), ((Integer) Objects.requireNonNull(builder.mChannel)).intValue(), (SparseArray) Objects.requireNonNull(builder.mChannelMask), (byte[]) Objects.requireNonNull(builder.mPskc), (byte[]) Objects.requireNonNull(builder.mNetworkKey), (IpPrefix) Objects.requireNonNull(builder.mMeshLocalPrefix), (SecurityPolicy) Objects.requireNonNull(builder.mSecurityPolicy), (SparseArray) Objects.requireNonNull(builder.mUnknownTlvs));
    }

    private ActiveOperationalDataset(OperationalDatasetTimestamp activeTimestamp, String networkName, byte[] extendedPanId, int panId, int channelPage, int channel, SparseArray<byte[]> channelMask, byte[] pskc, byte[] networkKey, IpPrefix meshLocalPrefix, SecurityPolicy securityPolicy, SparseArray<byte[]> unknownTlvs) {
        this.mActiveTimestamp = activeTimestamp;
        this.mNetworkName = networkName;
        this.mExtendedPanId = (byte[]) extendedPanId.clone();
        this.mPanId = panId;
        this.mChannel = channel;
        this.mChannelPage = channelPage;
        this.mChannelMask = deepCloneSparseArray(channelMask);
        this.mPskc = (byte[]) pskc.clone();
        this.mNetworkKey = (byte[]) networkKey.clone();
        this.mMeshLocalPrefix = meshLocalPrefix;
        this.mSecurityPolicy = securityPolicy;
        this.mUnknownTlvs = deepCloneSparseArray(unknownTlvs);
    }

    public static ActiveOperationalDataset fromThreadTlvs(byte[] tlvs) {
        Objects.requireNonNull(tlvs, "tlvs cannot be null");
        if (tlvs.length > 254) {
            throw new IllegalArgumentException(String.format("tlvs length exceeds max length %d (actual is %d)", Integer.valueOf(LENGTH_MAX_DATASET_TLVS), Integer.valueOf(tlvs.length)));
        }
        Builder builder = new Builder();
        int type = 0;
        while (type < tlvs.length) {
            int i = type + 1;
            int type2 = tlvs[type] & 255;
            if (i >= tlvs.length) {
                throw new IllegalArgumentException(String.format("Found TLV type %d at end of operational dataset with length %d", Integer.valueOf(type2), Integer.valueOf(tlvs.length)));
            }
            int i2 = i + 1;
            int length = tlvs[i] & 255;
            if (i2 + length > tlvs.length) {
                throw new IllegalArgumentException(String.format("Found TLV type %d with length %d which exceeds the remaining data in the operational dataset with length %d", Integer.valueOf(type2), Integer.valueOf(length), Integer.valueOf(tlvs.length)));
            }
            initWithTlv(builder, type2, Arrays.copyOfRange(tlvs, i2, i2 + length));
            type = i2 + length;
        }
        try {
            return builder.build();
        } catch (IllegalStateException e) {
            throw new IllegalArgumentException("Failed to build the ActiveOperationalDataset object", e);
        }
    }

    private static void initWithTlv(Builder builder, int type, byte[] value) {
        if (value.length > 252) {
            throw new IllegalArgumentException(String.format("Length of TLV %d exceeds %d (actualLength = %d)", Integer.valueOf(type & 255), 252, Integer.valueOf(value.length)));
        }
        switch (type) {
            case 0:
                Preconditions.checkArgument(value.length == 3, "Invalid channel (length = %d, expectedLength = %d)", new Object[]{Integer.valueOf(value.length), 3});
                builder.setChannel(value[0] & 255, (value[2] & 255) | ((value[1] & 255) << 8));
                return;
            case 1:
                Preconditions.checkArgument(value.length == 2, "Invalid PAN ID (length = %d, expectedLength = %d)", new Object[]{Integer.valueOf(value.length), 2});
                builder.setPanId(((value[0] & 255) << 8) | (value[1] & 255));
                return;
            case 2:
                builder.setExtendedPanId(value);
                return;
            case 3:
                builder.setNetworkName(new String(value, StandardCharsets.UTF_8));
                return;
            case 4:
                builder.setPskc(value);
                return;
            case 5:
                builder.setNetworkKey(value);
                return;
            case 7:
                builder.setMeshLocalPrefix(value);
                return;
            case 12:
                builder.setSecurityPolicy(SecurityPolicy.fromTlvValue(value));
                return;
            case 14:
                builder.setActiveTimestamp(OperationalDatasetTimestamp.fromTlvValue(value));
                return;
            case TYPE_CHANNEL_MASK /* 53 */:
                builder.setChannelMask(decodeChannelMask(value));
                return;
            default:
                builder.addUnknownTlv(type & 255, value);
                return;
        }
    }

    private static SparseArray<byte[]> decodeChannelMask(byte[] tlvValue) {
        SparseArray<byte[]> channelMask = new SparseArray<>();
        int channelPage = 0;
        while (channelPage < tlvValue.length) {
            int i = channelPage + 1;
            int channelPage2 = tlvValue[channelPage] & 255;
            if (i >= tlvValue.length) {
                throw new IllegalArgumentException("Invalid channel mask - channel mask length is missing");
            }
            int i2 = i + 1;
            int maskLength = tlvValue[i] & 255;
            if (i2 + maskLength > tlvValue.length) {
                throw new IllegalArgumentException(String.format("Invalid channel mask - channel mask is incomplete (offset = %d, length = %d, totalLength = %d)", Integer.valueOf(i2), Integer.valueOf(maskLength), Integer.valueOf(tlvValue.length)));
            }
            channelMask.put(channelPage2, Arrays.copyOfRange(tlvValue, i2, i2 + maskLength));
            channelPage = i2 + maskLength;
        }
        return channelMask;
    }

    private static void encodeChannelMask(SparseArray<byte[]> channelMask, ByteArrayOutputStream outputStream) {
        ByteArrayOutputStream entryStream = new ByteArrayOutputStream();
        for (int i = 0; i < channelMask.size(); i++) {
            int key = channelMask.keyAt(i);
            byte[] value = channelMask.get(key);
            entryStream.write(key);
            entryStream.write(value.length);
            entryStream.write(value, 0, value.length);
        }
        byte[] entries = entryStream.toByteArray();
        outputStream.write(53);
        outputStream.write(entries.length);
        outputStream.write(entries, 0, entries.length);
    }

    private static boolean areByteSparseArraysEqual(SparseArray<byte[]> first, SparseArray<byte[]> second) {
        if (first == second) {
            return true;
        }
        if (first == null || second == null || first.size() != second.size()) {
            return false;
        }
        for (int i = 0; i < first.size(); i++) {
            int firstKey = first.keyAt(i);
            int secondKey = second.keyAt(i);
            if (firstKey != secondKey) {
                return false;
            }
            byte[] firstValue = first.valueAt(i);
            byte[] secondValue = second.valueAt(i);
            if (!Arrays.equals(firstValue, secondValue)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int deepHashCode(Object... values) {
        return Arrays.deepHashCode(values);
    }

    public byte[] toThreadTlvs() {
        ByteArrayOutputStream dataset = new ByteArrayOutputStream();
        dataset.write(14);
        byte[] activeTimestampBytes = this.mActiveTimestamp.toTlvValue();
        dataset.write(activeTimestampBytes.length);
        dataset.write(activeTimestampBytes, 0, activeTimestampBytes.length);
        dataset.write(3);
        byte[] networkNameBytes = this.mNetworkName.getBytes(StandardCharsets.UTF_8);
        dataset.write(networkNameBytes.length);
        dataset.write(networkNameBytes, 0, networkNameBytes.length);
        dataset.write(2);
        dataset.write(this.mExtendedPanId.length);
        dataset.write(this.mExtendedPanId, 0, this.mExtendedPanId.length);
        dataset.write(1);
        dataset.write(2);
        dataset.write(this.mPanId >> 8);
        dataset.write(this.mPanId);
        dataset.write(0);
        dataset.write(3);
        dataset.write(this.mChannelPage);
        dataset.write(this.mChannel >> 8);
        dataset.write(this.mChannel);
        encodeChannelMask(this.mChannelMask, dataset);
        dataset.write(4);
        dataset.write(this.mPskc.length);
        dataset.write(this.mPskc, 0, this.mPskc.length);
        dataset.write(5);
        dataset.write(this.mNetworkKey.length);
        dataset.write(this.mNetworkKey, 0, this.mNetworkKey.length);
        dataset.write(7);
        dataset.write(this.mMeshLocalPrefix.getPrefixLength() / 8);
        dataset.write(this.mMeshLocalPrefix.getRawAddress(), 0, this.mMeshLocalPrefix.getPrefixLength() / 8);
        dataset.write(12);
        byte[] securityPolicyBytes = this.mSecurityPolicy.toTlvValue();
        dataset.write(securityPolicyBytes.length);
        dataset.write(securityPolicyBytes, 0, securityPolicyBytes.length);
        for (int i = 0; i < this.mUnknownTlvs.size(); i++) {
            byte[] value = this.mUnknownTlvs.valueAt(i);
            dataset.write(this.mUnknownTlvs.keyAt(i));
            dataset.write(value.length);
            dataset.write(value, 0, value.length);
        }
        return dataset.toByteArray();
    }

    public OperationalDatasetTimestamp getActiveTimestamp() {
        return this.mActiveTimestamp;
    }

    public String getNetworkName() {
        return this.mNetworkName;
    }

    public byte[] getExtendedPanId() {
        return (byte[]) this.mExtendedPanId.clone();
    }

    public int getPanId() {
        return this.mPanId;
    }

    public int getChannel() {
        return this.mChannel;
    }

    public int getChannelPage() {
        return this.mChannelPage;
    }

    public SparseArray<byte[]> getChannelMask() {
        return deepCloneSparseArray(this.mChannelMask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SparseArray<byte[]> deepCloneSparseArray(SparseArray<byte[]> src) {
        SparseArray<byte[]> dst = new SparseArray<>(src.size());
        for (int i = 0; i < src.size(); i++) {
            dst.put(src.keyAt(i), (byte[]) src.valueAt(i).clone());
        }
        return dst;
    }

    public byte[] getPskc() {
        return (byte[]) this.mPskc.clone();
    }

    public byte[] getNetworkKey() {
        return (byte[]) this.mNetworkKey.clone();
    }

    public IpPrefix getMeshLocalPrefix() {
        return this.mMeshLocalPrefix;
    }

    public SecurityPolicy getSecurityPolicy() {
        return this.mSecurityPolicy;
    }

    public SparseArray<byte[]> getUnknownTlvs() {
        return deepCloneSparseArray(this.mUnknownTlvs);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeByteArray(toThreadTlvs());
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ActiveOperationalDataset)) {
            return false;
        }
        ActiveOperationalDataset otherDataset = (ActiveOperationalDataset) other;
        return this.mActiveTimestamp.equals(otherDataset.mActiveTimestamp) && this.mNetworkName.equals(otherDataset.mNetworkName) && Arrays.equals(this.mExtendedPanId, otherDataset.mExtendedPanId) && this.mPanId == otherDataset.mPanId && this.mChannelPage == otherDataset.mChannelPage && this.mChannel == otherDataset.mChannel && areByteSparseArraysEqual(this.mChannelMask, otherDataset.mChannelMask) && Arrays.equals(this.mPskc, otherDataset.mPskc) && Arrays.equals(this.mNetworkKey, otherDataset.mNetworkKey) && this.mMeshLocalPrefix.equals(otherDataset.mMeshLocalPrefix) && this.mSecurityPolicy.equals(otherDataset.mSecurityPolicy) && areByteSparseArraysEqual(this.mUnknownTlvs, otherDataset.mUnknownTlvs);
    }

    public int hashCode() {
        return deepHashCode(this.mActiveTimestamp, this.mNetworkName, this.mExtendedPanId, Integer.valueOf(this.mPanId), Integer.valueOf(this.mChannel), Integer.valueOf(this.mChannelPage), this.mChannelMask, this.mPskc, this.mNetworkKey, this.mMeshLocalPrefix, this.mSecurityPolicy);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{networkName=").append(getNetworkName()).append(", extendedPanId=").append(HexDump.toHexString(getExtendedPanId())).append(", panId=").append(getPanId()).append(", channel=").append(getChannel()).append(", activeTimestamp=").append(getActiveTimestamp()).append("}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String checkNetworkName(String networkName) {
        Objects.requireNonNull(networkName, "networkName cannot be null");
        int nameLength = networkName.getBytes(StandardCharsets.UTF_8).length;
        Preconditions.checkArgument(nameLength >= 1 && nameLength <= 16, "Invalid network name (length = %d, expectedLengthRange = [%d, %d])", new Object[]{Integer.valueOf(nameLength), 1, 16});
        return networkName;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private OperationalDatasetTimestamp mActiveTimestamp;
        private Integer mChannel;
        private SparseArray<byte[]> mChannelMask;
        private Integer mChannelPage;
        private byte[] mExtendedPanId;
        private IpPrefix mMeshLocalPrefix;
        private byte[] mNetworkKey;
        private String mNetworkName;
        private Integer mPanId;
        private byte[] mPskc;
        private SecurityPolicy mSecurityPolicy;
        private SparseArray<byte[]> mUnknownTlvs;

        public Builder(ActiveOperationalDataset activeOpDataset) {
            Objects.requireNonNull(activeOpDataset, "activeOpDataset cannot be null");
            this.mActiveTimestamp = activeOpDataset.mActiveTimestamp;
            this.mNetworkName = activeOpDataset.mNetworkName;
            this.mExtendedPanId = (byte[]) activeOpDataset.mExtendedPanId.clone();
            this.mPanId = Integer.valueOf(activeOpDataset.mPanId);
            this.mChannel = Integer.valueOf(activeOpDataset.mChannel);
            this.mChannelPage = Integer.valueOf(activeOpDataset.mChannelPage);
            this.mChannelMask = ActiveOperationalDataset.deepCloneSparseArray(activeOpDataset.mChannelMask);
            this.mPskc = (byte[]) activeOpDataset.mPskc.clone();
            this.mNetworkKey = (byte[]) activeOpDataset.mNetworkKey.clone();
            this.mMeshLocalPrefix = activeOpDataset.mMeshLocalPrefix;
            this.mSecurityPolicy = activeOpDataset.mSecurityPolicy;
            this.mUnknownTlvs = ActiveOperationalDataset.deepCloneSparseArray(activeOpDataset.mUnknownTlvs);
        }

        public Builder() {
            this.mChannelMask = new SparseArray<>();
            this.mUnknownTlvs = new SparseArray<>();
        }

        public Builder setActiveTimestamp(OperationalDatasetTimestamp activeTimestamp) {
            Objects.requireNonNull(activeTimestamp, "activeTimestamp cannot be null");
            this.mActiveTimestamp = activeTimestamp;
            return this;
        }

        public Builder setNetworkName(String networkName) {
            this.mNetworkName = ActiveOperationalDataset.checkNetworkName(networkName);
            return this;
        }

        public Builder setExtendedPanId(byte[] extendedPanId) {
            Objects.requireNonNull(extendedPanId, "extendedPanId cannot be null");
            Preconditions.checkArgument(extendedPanId.length == 8, "Invalid extended PAN ID (length = %d, expectedLength = %d)", new Object[]{Integer.valueOf(extendedPanId.length), 8});
            this.mExtendedPanId = (byte[]) extendedPanId.clone();
            return this;
        }

        public Builder setPanId(int panId) {
            Preconditions.checkArgument(panId >= 0 && panId <= 65534, "PAN ID exceeds allowed range (panid = %d, allowedRange = [0x0, 0xffff])", new Object[]{Integer.valueOf(panId)});
            this.mPanId = Integer.valueOf(panId);
            return this;
        }

        public Builder setChannel(int page, int channel) {
            Preconditions.checkArgument(page >= 0 && page <= 255, "Invalid channel page (page = %d, allowedRange = [0, 255])", new Object[]{Integer.valueOf(page)});
            if (page == 0) {
                Preconditions.checkArgument(channel >= 11 && channel <= 26, "Invalid channel %d in page %d (allowedChannelRange = [%d, %d])", new Object[]{Integer.valueOf(channel), Integer.valueOf(page), 11, 26});
            } else {
                Preconditions.checkArgument(channel >= 0 && channel <= 65535, "Invalid channel %d in page %d (channel = %d, allowedChannelRange = [0, 65535])", new Object[]{Integer.valueOf(channel), Integer.valueOf(page), Integer.valueOf(channel)});
            }
            this.mChannelPage = Integer.valueOf(page);
            this.mChannel = Integer.valueOf(channel);
            return this;
        }

        public Builder setChannelMask(SparseArray<byte[]> channelMask) {
            Objects.requireNonNull(channelMask, "channelMask cannot be null");
            Preconditions.checkArgument(channelMask.size() > 0, "channelMask is empty");
            this.mChannelMask = ActiveOperationalDataset.deepCloneSparseArray(channelMask);
            return this;
        }

        public Builder setPskc(byte[] pskc) {
            Objects.requireNonNull(pskc, "pskc cannot be null");
            Preconditions.checkArgument(pskc.length == 16, "Invalid PSKc length (length = %d, expectedLength = %d)", new Object[]{Integer.valueOf(pskc.length), 16});
            this.mPskc = (byte[]) pskc.clone();
            return this;
        }

        public Builder setNetworkKey(byte[] networkKey) {
            Objects.requireNonNull(networkKey, "networkKey cannot be null");
            Preconditions.checkArgument(networkKey.length == 16, "Invalid network key length (length = %d, expectedLength = %d)", new Object[]{Integer.valueOf(networkKey.length), 16});
            this.mNetworkKey = (byte[]) networkKey.clone();
            return this;
        }

        public Builder setMeshLocalPrefix(IpPrefix meshLocalPrefix) {
            Objects.requireNonNull(meshLocalPrefix, "meshLocalPrefix cannot be null");
            Preconditions.checkArgument(meshLocalPrefix.getPrefixLength() == 64, "Invalid mesh-local prefix length (length = %d, expectedLength = %d)", new Object[]{Integer.valueOf(meshLocalPrefix.getPrefixLength()), 64});
            Preconditions.checkArgument(meshLocalPrefix.getRawAddress()[0] == -3, "Mesh-local prefix must start with 0xfd: " + meshLocalPrefix);
            this.mMeshLocalPrefix = meshLocalPrefix;
            return this;
        }

        public Builder setMeshLocalPrefix(byte[] meshLocalPrefix) {
            int prefixLength = meshLocalPrefix.length * 8;
            Preconditions.checkArgument(prefixLength == 64, "Invalid mesh-local prefix length (length = %d, expectedLength = %d)", new Object[]{Integer.valueOf(prefixLength), 64});
            byte[] ip6RawAddress = new byte[16];
            System.arraycopy(meshLocalPrefix, 0, ip6RawAddress, 0, meshLocalPrefix.length);
            try {
                return setMeshLocalPrefix(new IpPrefix(Inet6Address.getByAddress(ip6RawAddress), prefixLength));
            } catch (UnknownHostException e) {
                throw new AssertionError(e);
            }
        }

        public Builder setSecurityPolicy(SecurityPolicy securityPolicy) {
            Objects.requireNonNull(securityPolicy, "securityPolicy cannot be null");
            this.mSecurityPolicy = securityPolicy;
            return this;
        }

        public Builder setUnknownTlvs(SparseArray<byte[]> unknownTlvs) {
            Objects.requireNonNull(unknownTlvs, "unknownTlvs cannot be null");
            this.mUnknownTlvs = ActiveOperationalDataset.deepCloneSparseArray(unknownTlvs);
            return this;
        }

        public Builder addUnknownTlv(int type, byte[] value) {
            this.mUnknownTlvs.put(type, value);
            return this;
        }

        public ActiveOperationalDataset build() {
            Preconditions.checkState(this.mActiveTimestamp != null, "Active Timestamp is missing");
            Preconditions.checkState(this.mNetworkName != null, "Network Name is missing");
            Preconditions.checkState(this.mExtendedPanId != null, "Extended PAN ID is missing");
            Preconditions.checkState(this.mPanId != null, "PAN ID is missing");
            Preconditions.checkState(this.mChannel != null, "Channel is missing");
            Preconditions.checkState(this.mChannelPage != null, "Channel Page is missing");
            Preconditions.checkState(this.mChannelMask.size() != 0, "Channel Mask is missing");
            Preconditions.checkState(this.mPskc != null, "PSKc is missing");
            Preconditions.checkState(this.mNetworkKey != null, "Network Key is missing");
            Preconditions.checkState(this.mMeshLocalPrefix != null, "Mesh Local Prefix is missing");
            Preconditions.checkState(this.mSecurityPolicy != null, "Security Policy is missing");
            int length = getTotalDatasetLength();
            if (length > 254) {
                throw new IllegalStateException(String.format("Total dataset length exceeds max length %d (actual is %d)", Integer.valueOf(ActiveOperationalDataset.LENGTH_MAX_DATASET_TLVS), Integer.valueOf(length)));
            }
            return new ActiveOperationalDataset(this);
        }

        private int getTotalDatasetLength() {
            int length = this.mNetworkName.getBytes(StandardCharsets.UTF_8).length + 26 + 8 + 2 + 3 + 16 + 16 + 8 + this.mSecurityPolicy.toTlvValue().length;
            for (int i = 0; i < this.mChannelMask.size(); i++) {
                length += this.mChannelMask.valueAt(i).length + 2;
            }
            int length2 = length + 2;
            for (int i2 = 0; i2 < this.mUnknownTlvs.size(); i2++) {
                length2 += this.mUnknownTlvs.valueAt(i2).length + 2;
            }
            return length2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class SecurityPolicy {
        public static final int DEFAULT_ROTATION_TIME_HOURS = 672;
        public static final int LENGTH_MIN_SECURITY_POLICY_FLAGS = 1;
        private static final int LENGTH_SECURITY_POLICY_ROTATION_TIME = 2;
        private final byte[] mFlags;
        private final int mRotationTimeHours;

        public SecurityPolicy(int rotationTimeHours, byte[] flags) {
            Objects.requireNonNull(flags, "flags cannot be null");
            Preconditions.checkArgument(rotationTimeHours >= 1 && rotationTimeHours <= 65535, "Rotation time exceeds allowed range (rotationTimeHours = %d, allowedRange = [0x1, 0xffff])", new Object[]{Integer.valueOf(rotationTimeHours)});
            Preconditions.checkArgument(flags.length >= 1, "Invalid security policy flags length (length = %d, minimumLength = %d)", new Object[]{Integer.valueOf(flags.length), 1});
            this.mRotationTimeHours = rotationTimeHours;
            this.mFlags = (byte[]) flags.clone();
        }

        public static SecurityPolicy fromTlvValue(byte[] encodedSecurityPolicy) {
            Preconditions.checkArgument(encodedSecurityPolicy.length >= 3, "Invalid Security Policy TLV length (length = %d, minimumLength = %d)", new Object[]{Integer.valueOf(encodedSecurityPolicy.length), 3});
            return new SecurityPolicy((encodedSecurityPolicy[1] & 255) | ((encodedSecurityPolicy[0] & 255) << 8), Arrays.copyOfRange(encodedSecurityPolicy, 2, encodedSecurityPolicy.length));
        }

        public byte[] toTlvValue() {
            ByteArrayOutputStream result = new ByteArrayOutputStream();
            result.write(this.mRotationTimeHours >> 8);
            result.write(this.mRotationTimeHours);
            result.write(this.mFlags, 0, this.mFlags.length);
            return result.toByteArray();
        }

        public int getRotationTimeHours() {
            return this.mRotationTimeHours;
        }

        public byte[] getFlags() {
            return (byte[]) this.mFlags.clone();
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecurityPolicy)) {
                return false;
            }
            SecurityPolicy otherSecurityPolicy = (SecurityPolicy) other;
            return this.mRotationTimeHours == otherSecurityPolicy.mRotationTimeHours && Arrays.equals(this.mFlags, otherSecurityPolicy.mFlags);
        }

        public int hashCode() {
            return ActiveOperationalDataset.deepHashCode(Integer.valueOf(this.mRotationTimeHours), this.mFlags);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("{rotation=").append(this.mRotationTimeHours).append(", flags=").append(HexDump.toHexString(this.mFlags)).append("}");
            return sb.toString();
        }
    }
}
