package android.net.nsd;

import android.net.Network;
import android.net.connectivity.com.android.net.module.util.HexDump;
import android.net.connectivity.com.android.net.module.util.InetAddressUtils;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class NsdServiceInfo implements Parcelable {
    public static final Parcelable.Creator<NsdServiceInfo> CREATOR = new Parcelable.Creator<NsdServiceInfo>() { // from class: android.net.nsd.NsdServiceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NsdServiceInfo createFromParcel(Parcel in) {
            NsdServiceInfo info = new NsdServiceInfo();
            info.mServiceName = in.readString();
            info.mServiceType = in.readString();
            info.setSubtypes(new ArraySet(in.createStringArrayList()));
            info.mPort = in.readInt();
            int recordCount = in.readInt();
            for (int i = 0; i < recordCount; i++) {
                byte[] valueArray = null;
                if (in.readInt() == 1) {
                    int valueLength = in.readInt();
                    valueArray = new byte[valueLength];
                    in.readByteArray(valueArray);
                }
                info.mTxtRecord.put(in.readString(), valueArray);
            }
            info.mNetwork = (Network) in.readParcelable(null, Network.class);
            info.mInterfaceIndex = in.readInt();
            int size = in.readInt();
            for (int i2 = 0; i2 < size; i2++) {
                info.mHostAddresses.add(InetAddressUtils.unparcelInetAddress(in));
            }
            info.mHostname = in.readString();
            long seconds = in.readLong();
            info.setExpirationTime(seconds >= 0 ? Instant.ofEpochSecond(seconds) : null);
            info.mPublicKey = in.createByteArray();
            return info;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NsdServiceInfo[] newArray(int size) {
            return new NsdServiceInfo[size];
        }
    };
    private static final String TAG = "NsdServiceInfo";
    private Instant mExpirationTime;
    private final List<InetAddress> mHostAddresses;
    private String mHostname;
    private int mInterfaceIndex;
    private Network mNetwork;
    private int mPort;
    private byte[] mPublicKey;
    private String mServiceName;
    private String mServiceType;
    private final Set<String> mSubtypes;
    private final ArrayMap<String, byte[]> mTxtRecord;

    public NsdServiceInfo() {
        this.mSubtypes = new ArraySet();
        this.mTxtRecord = new ArrayMap<>();
        this.mHostAddresses = new ArrayList();
    }

    public NsdServiceInfo(String sn, String rt) {
        this();
        this.mServiceName = sn;
        this.mServiceType = rt;
    }

    public NsdServiceInfo(NsdServiceInfo other) {
        this.mServiceName = other.getServiceName();
        this.mServiceType = other.getServiceType();
        this.mSubtypes = new ArraySet(other.getSubtypes());
        this.mTxtRecord = new ArrayMap<>(other.mTxtRecord);
        this.mHostAddresses = new ArrayList(other.getHostAddresses());
        this.mHostname = other.getHostname();
        this.mPort = other.getPort();
        this.mNetwork = other.getNetwork();
        this.mInterfaceIndex = other.getInterfaceIndex();
        this.mExpirationTime = other.getExpirationTime();
    }

    public String getServiceName() {
        return this.mServiceName;
    }

    public void setServiceName(String s) {
        this.mServiceName = s;
    }

    public String getServiceType() {
        return this.mServiceType;
    }

    public void setServiceType(String s) {
        this.mServiceType = s;
    }

    @Deprecated
    public InetAddress getHost() {
        if (this.mHostAddresses.size() == 0) {
            return null;
        }
        return this.mHostAddresses.get(0);
    }

    @Deprecated
    public void setHost(InetAddress s) {
        setHostAddresses(Collections.singletonList(s));
    }

    public int getPort() {
        return this.mPort;
    }

    public void setPort(int p) {
        this.mPort = p;
    }

    public List<InetAddress> getHostAddresses() {
        return new ArrayList(this.mHostAddresses);
    }

    public void setHostAddresses(List<InetAddress> addresses) {
        this.mHostAddresses.clear();
        this.mHostAddresses.addAll(addresses);
    }

    public String getHostname() {
        return this.mHostname;
    }

    public void setHostname(String hostname) {
        this.mHostname = hostname;
    }

    public void setPublicKey(byte[] publicKey) {
        if (publicKey == null) {
            this.mPublicKey = null;
        } else {
            this.mPublicKey = Arrays.copyOf(publicKey, publicKey.length);
        }
    }

    public byte[] getPublicKey() {
        if (this.mPublicKey == null) {
            return null;
        }
        return Arrays.copyOf(this.mPublicKey, this.mPublicKey.length);
    }

    public void setTxtRecords(byte[] txtRecordsRawBytes) {
        String key;
        byte[] value;
        int pos = 0;
        while (pos < txtRecordsRawBytes.length) {
            int recordLen = txtRecordsRawBytes[pos] & 255;
            int pos2 = pos + 1;
            if (recordLen == 0) {
                throw new IllegalArgumentException("Zero sized txt record");
            }
            try {
                if (pos2 + recordLen > txtRecordsRawBytes.length) {
                    Log.w(TAG, "Corrupt record length (pos = " + pos2 + "): " + recordLen);
                    recordLen = txtRecordsRawBytes.length - pos2;
                }
                key = null;
                value = null;
                int valueLen = 0;
                for (int i = pos2; i < pos2 + recordLen; i++) {
                    if (key == null) {
                        if (txtRecordsRawBytes[i] == 61) {
                            key = new String(txtRecordsRawBytes, pos2, i - pos2, StandardCharsets.US_ASCII);
                        }
                    } else {
                        if (value == null) {
                            value = new byte[(recordLen - key.length()) - 1];
                        }
                        value[valueLen] = txtRecordsRawBytes[i];
                        valueLen++;
                    }
                }
                if (key == null) {
                    key = new String(txtRecordsRawBytes, pos2, recordLen, StandardCharsets.US_ASCII);
                }
            } catch (IllegalArgumentException e) {
                Log.e(TAG, "While parsing txt records (pos = " + pos2 + "): " + e.getMessage());
            }
            if (TextUtils.isEmpty(key)) {
                throw new IllegalArgumentException("Invalid txt record (key is empty)");
            }
            if (getAttributes().containsKey(key)) {
                throw new IllegalArgumentException("Invalid txt record (duplicate key \"" + key + "\")");
            }
            setAttribute(key, value);
            pos = pos2 + recordLen;
        }
    }

    public void setAttribute(String key, byte[] value) {
        if (TextUtils.isEmpty(key)) {
            throw new IllegalArgumentException("Key cannot be empty");
        }
        for (int i = 0; i < key.length(); i++) {
            char character = key.charAt(i);
            if (character < ' ' || character > '~') {
                throw new IllegalArgumentException("Key strings must be printable US-ASCII");
            }
            if (character == '=') {
                throw new IllegalArgumentException("Key strings must not include '='");
            }
        }
        int i2 = key.length();
        if (i2 + (value == null ? 0 : value.length) >= 255) {
            throw new IllegalArgumentException("Key length + value length must be < 255 bytes");
        }
        if (key.length() > 9) {
            Log.w(TAG, "Key lengths > 9 are discouraged: " + key);
        }
        int txtRecordSize = getTxtRecordSize();
        int futureSize = key.length() + txtRecordSize + (value != null ? value.length : 0) + 2;
        if (futureSize > 1300) {
            throw new IllegalArgumentException("Total length of attributes must be < 1300 bytes");
        }
        if (futureSize > 400) {
            Log.w(TAG, "Total length of all attributes exceeds 400 bytes; truncation may occur");
        }
        this.mTxtRecord.put(key, value);
    }

    public void setAttribute(String key, String value) {
        byte[] bytes;
        try {
            if (value == null) {
                bytes = null;
            } else {
                bytes = value.getBytes("UTF-8");
            }
            setAttribute(key, bytes);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException("Value must be UTF-8");
        }
    }

    public void removeAttribute(String key) {
        this.mTxtRecord.remove(key);
    }

    public Map<String, byte[]> getAttributes() {
        return Collections.unmodifiableMap(this.mTxtRecord);
    }

    private int getTxtRecordSize() {
        int txtRecordSize = 0;
        for (Map.Entry<String, byte[]> entry : this.mTxtRecord.entrySet()) {
            int txtRecordSize2 = txtRecordSize + 2 + entry.getKey().length();
            byte[] value = entry.getValue();
            txtRecordSize = txtRecordSize2 + (value == null ? 0 : value.length);
        }
        return txtRecordSize;
    }

    public byte[] getTxtRecord() {
        int txtRecordSize = getTxtRecordSize();
        if (txtRecordSize == 0) {
            return new byte[0];
        }
        byte[] txtRecord = new byte[txtRecordSize];
        int ptr = 0;
        for (Map.Entry<String, byte[]> entry : this.mTxtRecord.entrySet()) {
            String key = entry.getKey();
            byte[] value = entry.getValue();
            int ptr2 = ptr + 1;
            txtRecord[ptr] = (byte) (key.length() + (value == null ? 0 : value.length) + 1);
            System.arraycopy(key.getBytes(StandardCharsets.US_ASCII), 0, txtRecord, ptr2, key.length());
            int ptr3 = ptr2 + key.length();
            ptr = ptr3 + 1;
            txtRecord[ptr3] = 61;
            if (value != null) {
                System.arraycopy(value, 0, txtRecord, ptr, value.length);
                ptr += value.length;
            }
        }
        return txtRecord;
    }

    public Network getNetwork() {
        return this.mNetwork;
    }

    public void setNetwork(Network network) {
        this.mNetwork = network;
    }

    public int getInterfaceIndex() {
        return this.mInterfaceIndex;
    }

    public void setInterfaceIndex(int interfaceIndex) {
        this.mInterfaceIndex = interfaceIndex;
    }

    public void setSubtypes(Set<String> subtypes) {
        this.mSubtypes.clear();
        this.mSubtypes.addAll(subtypes);
    }

    public Set<String> getSubtypes() {
        return Collections.unmodifiableSet(this.mSubtypes);
    }

    public void setExpirationTime(Instant expirationTime) {
        if (expirationTime == null) {
            this.mExpirationTime = null;
        } else {
            this.mExpirationTime = Instant.ofEpochSecond(expirationTime.getEpochSecond());
        }
    }

    public Instant getExpirationTime() {
        return this.mExpirationTime;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("name: ").append(this.mServiceName).append(", type: ").append(this.mServiceType).append(", subtypes: ").append(TextUtils.join(", ", this.mSubtypes)).append(", hostAddresses: ").append(TextUtils.join(", ", this.mHostAddresses)).append(", hostname: ").append(this.mHostname).append(", port: ").append(this.mPort).append(", network: ").append(this.mNetwork).append(", expirationTime: ").append(this.mExpirationTime);
        StringJoiner txtJoiner = new StringJoiner(", ", "{", "}");
        sb.append(", txtRecord: ");
        for (int i = 0; i < this.mTxtRecord.size(); i++) {
            txtJoiner.add(this.mTxtRecord.keyAt(i) + "=" + getPrintableTxtValue(this.mTxtRecord.valueAt(i)));
        }
        sb.append(txtJoiner.toString());
        return sb.toString();
    }

    private static String getPrintableTxtValue(byte[] txtValue) {
        if (txtValue == null) {
            return "(null)";
        }
        if (containsNonPrintableChars(txtValue)) {
            return "0x" + HexDump.toHexString(txtValue);
        }
        return new String(txtValue, StandardCharsets.US_ASCII);
    }

    private static boolean containsNonPrintableChars(byte[] txtValue) {
        for (int i = 0; i < txtValue.length; i++) {
            if (txtValue[i] < 32 || txtValue[i] > 126) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mServiceName);
        dest.writeString(this.mServiceType);
        dest.writeStringList(new ArrayList(this.mSubtypes));
        dest.writeInt(this.mPort);
        dest.writeInt(this.mTxtRecord.size());
        for (String key : this.mTxtRecord.keySet()) {
            byte[] value = this.mTxtRecord.get(key);
            if (value != null) {
                dest.writeInt(1);
                dest.writeInt(value.length);
                dest.writeByteArray(value);
            } else {
                dest.writeInt(0);
            }
            dest.writeString(key);
        }
        dest.writeParcelable(this.mNetwork, 0);
        dest.writeInt(this.mInterfaceIndex);
        dest.writeInt(this.mHostAddresses.size());
        for (InetAddress address : this.mHostAddresses) {
            InetAddressUtils.parcelInetAddress(dest, address, flags);
        }
        dest.writeString(this.mHostname);
        dest.writeLong(this.mExpirationTime != null ? this.mExpirationTime.getEpochSecond() : -1L);
        dest.writeByteArray(this.mPublicKey);
    }
}
