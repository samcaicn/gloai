package android.net.connectivity.android.net.mdns.aidl;

import android.net.connectivity.com.google.protobuf.Reader;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.StringJoiner;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class DiscoveryInfo implements Parcelable {
    public static final Parcelable.Creator<DiscoveryInfo> CREATOR = new Parcelable.Creator<DiscoveryInfo>() { // from class: android.net.connectivity.android.net.mdns.aidl.DiscoveryInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DiscoveryInfo createFromParcel(Parcel _aidl_source) {
            return DiscoveryInfo.internalCreateFromParcel(_aidl_source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DiscoveryInfo[] newArray(int _aidl_size) {
            return new DiscoveryInfo[_aidl_size];
        }
    };
    public final String domainName;
    public final int id;
    public final int interfaceIdx;
    public final int netId;
    public final String registrationType;
    public final int result;
    public final String serviceName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class Builder {
        private String domainName;
        private String registrationType;
        private String serviceName;
        private int id = 0;
        private int result = 0;
        private int interfaceIdx = 0;
        private int netId = 0;

        public Builder setId(int id) {
            this.id = id;
            return this;
        }

        public Builder setResult(int result) {
            this.result = result;
            return this;
        }

        public Builder setServiceName(String serviceName) {
            this.serviceName = serviceName;
            return this;
        }

        public Builder setRegistrationType(String registrationType) {
            this.registrationType = registrationType;
            return this;
        }

        public Builder setDomainName(String domainName) {
            this.domainName = domainName;
            return this;
        }

        public Builder setInterfaceIdx(int interfaceIdx) {
            this.interfaceIdx = interfaceIdx;
            return this;
        }

        public Builder setNetId(int netId) {
            this.netId = netId;
            return this;
        }

        public DiscoveryInfo build() {
            return new DiscoveryInfo(this.id, this.result, this.serviceName, this.registrationType, this.domainName, this.interfaceIdx, this.netId);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel _aidl_parcel, int _aidl_flag) {
        int _aidl_start_pos = _aidl_parcel.dataPosition();
        _aidl_parcel.writeInt(0);
        _aidl_parcel.writeInt(this.id);
        _aidl_parcel.writeInt(this.result);
        _aidl_parcel.writeString(this.serviceName);
        _aidl_parcel.writeString(this.registrationType);
        _aidl_parcel.writeString(this.domainName);
        _aidl_parcel.writeInt(this.interfaceIdx);
        _aidl_parcel.writeInt(this.netId);
        int _aidl_end_pos = _aidl_parcel.dataPosition();
        _aidl_parcel.setDataPosition(_aidl_start_pos);
        _aidl_parcel.writeInt(_aidl_end_pos - _aidl_start_pos);
        _aidl_parcel.setDataPosition(_aidl_end_pos);
    }

    public DiscoveryInfo(int id, int result, String serviceName, String registrationType, String domainName, int interfaceIdx, int netId) {
        this.id = id;
        this.result = result;
        this.serviceName = serviceName;
        this.registrationType = registrationType;
        this.domainName = domainName;
        this.interfaceIdx = interfaceIdx;
        this.netId = netId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DiscoveryInfo internalCreateFromParcel(Parcel _aidl_parcel) {
        int i;
        Builder _aidl_parcelable_builder = new Builder();
        int _aidl_start_pos = _aidl_parcel.dataPosition();
        int _aidl_parcelable_size = _aidl_parcel.readInt();
        try {
        } finally {
            if (_aidl_start_pos > Reader.READ_DONE - _aidl_parcelable_size) {
                BadParcelableException badParcelableException = new BadParcelableException("Overflow in the size of parcelable");
            }
            _aidl_parcel.setDataPosition(_aidl_start_pos + _aidl_parcelable_size);
            return _aidl_parcelable_builder.build();
        }
        if (_aidl_parcelable_size < 4) {
            throw new BadParcelableException("Parcelable too small");
        }
        _aidl_parcelable_builder.build();
        if (_aidl_parcel.dataPosition() - _aidl_start_pos >= _aidl_parcelable_size) {
            _aidl_parcelable_builder.build();
            if (_aidl_start_pos > Reader.READ_DONE - _aidl_parcelable_size) {
                throw new BadParcelableException("Overflow in the size of parcelable");
            }
        } else {
            int _aidl_temp_id = _aidl_parcel.readInt();
            _aidl_parcelable_builder.setId(_aidl_temp_id);
            if (_aidl_parcel.dataPosition() - _aidl_start_pos >= _aidl_parcelable_size) {
                _aidl_parcelable_builder.build();
                if (_aidl_start_pos > Reader.READ_DONE - _aidl_parcelable_size) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                _aidl_parcel.setDataPosition(_aidl_start_pos + _aidl_parcelable_size);
                return _aidl_parcelable_builder.build();
            }
            int _aidl_temp_result = _aidl_parcel.readInt();
            _aidl_parcelable_builder.setResult(_aidl_temp_result);
            if (_aidl_parcel.dataPosition() - _aidl_start_pos >= _aidl_parcelable_size) {
                _aidl_parcelable_builder.build();
                if (_aidl_start_pos > Reader.READ_DONE - _aidl_parcelable_size) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                _aidl_parcel.setDataPosition(_aidl_start_pos + _aidl_parcelable_size);
                return _aidl_parcelable_builder.build();
            }
            String _aidl_temp_serviceName = _aidl_parcel.readString();
            _aidl_parcelable_builder.setServiceName(_aidl_temp_serviceName);
            if (_aidl_parcel.dataPosition() - _aidl_start_pos >= _aidl_parcelable_size) {
                _aidl_parcelable_builder.build();
                if (_aidl_start_pos > Reader.READ_DONE - _aidl_parcelable_size) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                _aidl_parcel.setDataPosition(_aidl_start_pos + _aidl_parcelable_size);
                return _aidl_parcelable_builder.build();
            }
            String _aidl_temp_registrationType = _aidl_parcel.readString();
            _aidl_parcelable_builder.setRegistrationType(_aidl_temp_registrationType);
            if (_aidl_parcel.dataPosition() - _aidl_start_pos >= _aidl_parcelable_size) {
                _aidl_parcelable_builder.build();
                if (_aidl_start_pos > Reader.READ_DONE - _aidl_parcelable_size) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                _aidl_parcel.setDataPosition(_aidl_start_pos + _aidl_parcelable_size);
                return _aidl_parcelable_builder.build();
            }
            String _aidl_temp_domainName = _aidl_parcel.readString();
            _aidl_parcelable_builder.setDomainName(_aidl_temp_domainName);
            if (_aidl_parcel.dataPosition() - _aidl_start_pos >= _aidl_parcelable_size) {
                _aidl_parcelable_builder.build();
                if (_aidl_start_pos > Reader.READ_DONE - _aidl_parcelable_size) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                _aidl_parcel.setDataPosition(_aidl_start_pos + _aidl_parcelable_size);
                return _aidl_parcelable_builder.build();
            }
            int _aidl_temp_interfaceIdx = _aidl_parcel.readInt();
            _aidl_parcelable_builder.setInterfaceIdx(_aidl_temp_interfaceIdx);
            if (_aidl_parcel.dataPosition() - _aidl_start_pos >= _aidl_parcelable_size) {
                _aidl_parcelable_builder.build();
                if (_aidl_start_pos > Reader.READ_DONE - _aidl_parcelable_size) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                _aidl_parcel.setDataPosition(_aidl_start_pos + _aidl_parcelable_size);
                return _aidl_parcelable_builder.build();
            }
            int _aidl_temp_netId = _aidl_parcel.readInt();
            _aidl_parcelable_builder.setNetId(_aidl_temp_netId);
            if (_aidl_start_pos > i) {
                throw new BadParcelableException(r4);
            }
        }
        _aidl_parcel.setDataPosition(_aidl_start_pos + _aidl_parcelable_size);
        return _aidl_parcelable_builder.build();
    }

    public String toString() {
        StringJoiner _aidl_sj = new StringJoiner(", ", "{", "}");
        _aidl_sj.add("id: " + this.id);
        _aidl_sj.add("result: " + this.result);
        _aidl_sj.add("serviceName: " + Objects.toString(this.serviceName));
        _aidl_sj.add("registrationType: " + Objects.toString(this.registrationType));
        _aidl_sj.add("domainName: " + Objects.toString(this.domainName));
        _aidl_sj.add("interfaceIdx: " + this.interfaceIdx);
        _aidl_sj.add("netId: " + this.netId);
        return "DiscoveryInfo" + _aidl_sj.toString();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof DiscoveryInfo)) {
            return false;
        }
        DiscoveryInfo that = (DiscoveryInfo) other;
        if (Objects.deepEquals(Integer.valueOf(this.id), Integer.valueOf(that.id)) && Objects.deepEquals(Integer.valueOf(this.result), Integer.valueOf(that.result)) && Objects.deepEquals(this.serviceName, that.serviceName) && Objects.deepEquals(this.registrationType, that.registrationType) && Objects.deepEquals(this.domainName, that.domainName) && Objects.deepEquals(Integer.valueOf(this.interfaceIdx), Integer.valueOf(that.interfaceIdx)) && Objects.deepEquals(Integer.valueOf(this.netId), Integer.valueOf(that.netId))) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(Arrays.asList(Integer.valueOf(this.id), Integer.valueOf(this.result), this.serviceName, this.registrationType, this.domainName, Integer.valueOf(this.interfaceIdx), Integer.valueOf(this.netId)).toArray());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
