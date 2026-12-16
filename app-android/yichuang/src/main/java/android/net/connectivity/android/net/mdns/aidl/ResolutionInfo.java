package android.net.connectivity.android.net.mdns.aidl;

import android.net.connectivity.com.google.protobuf.Reader;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.StringJoiner;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ResolutionInfo implements Parcelable {
    public static final Parcelable.Creator<ResolutionInfo> CREATOR = new Parcelable.Creator<ResolutionInfo>() { // from class: android.net.connectivity.android.net.mdns.aidl.ResolutionInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ResolutionInfo createFromParcel(Parcel _aidl_source) {
            return ResolutionInfo.internalCreateFromParcel(_aidl_source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ResolutionInfo[] newArray(int _aidl_size) {
            return new ResolutionInfo[_aidl_size];
        }
    };
    public final String domain;
    public final String hostname;
    public final int id;
    public final int interfaceIdx;
    public final int port;
    public final String registrationType;
    public final int result;
    public final String serviceFullName;
    public final String serviceName;
    public final byte[] txtRecord;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class Builder {
        private String domain;
        private String hostname;
        private String registrationType;
        private String serviceFullName;
        private String serviceName;
        private byte[] txtRecord;
        private int id = 0;
        private int result = 0;
        private int port = 0;
        private int interfaceIdx = 0;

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

        public Builder setDomain(String domain) {
            this.domain = domain;
            return this;
        }

        public Builder setServiceFullName(String serviceFullName) {
            this.serviceFullName = serviceFullName;
            return this;
        }

        public Builder setHostname(String hostname) {
            this.hostname = hostname;
            return this;
        }

        public Builder setPort(int port) {
            this.port = port;
            return this;
        }

        public Builder setTxtRecord(byte[] txtRecord) {
            this.txtRecord = txtRecord;
            return this;
        }

        public Builder setInterfaceIdx(int interfaceIdx) {
            this.interfaceIdx = interfaceIdx;
            return this;
        }

        public ResolutionInfo build() {
            return new ResolutionInfo(this.id, this.result, this.serviceName, this.registrationType, this.domain, this.serviceFullName, this.hostname, this.port, this.txtRecord, this.interfaceIdx);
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
        _aidl_parcel.writeString(this.domain);
        _aidl_parcel.writeString(this.serviceFullName);
        _aidl_parcel.writeString(this.hostname);
        _aidl_parcel.writeInt(this.port);
        _aidl_parcel.writeByteArray(this.txtRecord);
        _aidl_parcel.writeInt(this.interfaceIdx);
        int _aidl_end_pos = _aidl_parcel.dataPosition();
        _aidl_parcel.setDataPosition(_aidl_start_pos);
        _aidl_parcel.writeInt(_aidl_end_pos - _aidl_start_pos);
        _aidl_parcel.setDataPosition(_aidl_end_pos);
    }

    public ResolutionInfo(int id, int result, String serviceName, String registrationType, String domain, String serviceFullName, String hostname, int port, byte[] txtRecord, int interfaceIdx) {
        this.id = id;
        this.result = result;
        this.serviceName = serviceName;
        this.registrationType = registrationType;
        this.domain = domain;
        this.serviceFullName = serviceFullName;
        this.hostname = hostname;
        this.port = port;
        this.txtRecord = txtRecord;
        this.interfaceIdx = interfaceIdx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ResolutionInfo internalCreateFromParcel(Parcel _aidl_parcel) {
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
            String _aidl_temp_domain = _aidl_parcel.readString();
            _aidl_parcelable_builder.setDomain(_aidl_temp_domain);
            if (_aidl_parcel.dataPosition() - _aidl_start_pos >= _aidl_parcelable_size) {
                _aidl_parcelable_builder.build();
                if (_aidl_start_pos > Reader.READ_DONE - _aidl_parcelable_size) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                _aidl_parcel.setDataPosition(_aidl_start_pos + _aidl_parcelable_size);
                return _aidl_parcelable_builder.build();
            }
            String _aidl_temp_serviceFullName = _aidl_parcel.readString();
            _aidl_parcelable_builder.setServiceFullName(_aidl_temp_serviceFullName);
            if (_aidl_parcel.dataPosition() - _aidl_start_pos >= _aidl_parcelable_size) {
                _aidl_parcelable_builder.build();
                if (_aidl_start_pos > Reader.READ_DONE - _aidl_parcelable_size) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                _aidl_parcel.setDataPosition(_aidl_start_pos + _aidl_parcelable_size);
                return _aidl_parcelable_builder.build();
            }
            String _aidl_temp_hostname = _aidl_parcel.readString();
            _aidl_parcelable_builder.setHostname(_aidl_temp_hostname);
            if (_aidl_parcel.dataPosition() - _aidl_start_pos >= _aidl_parcelable_size) {
                _aidl_parcelable_builder.build();
                if (_aidl_start_pos > Reader.READ_DONE - _aidl_parcelable_size) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                _aidl_parcel.setDataPosition(_aidl_start_pos + _aidl_parcelable_size);
                return _aidl_parcelable_builder.build();
            }
            int _aidl_temp_port = _aidl_parcel.readInt();
            _aidl_parcelable_builder.setPort(_aidl_temp_port);
            if (_aidl_parcel.dataPosition() - _aidl_start_pos >= _aidl_parcelable_size) {
                _aidl_parcelable_builder.build();
                if (_aidl_start_pos > Reader.READ_DONE - _aidl_parcelable_size) {
                    throw new BadParcelableException("Overflow in the size of parcelable");
                }
                _aidl_parcel.setDataPosition(_aidl_start_pos + _aidl_parcelable_size);
                return _aidl_parcelable_builder.build();
            }
            byte[] _aidl_temp_txtRecord = _aidl_parcel.createByteArray();
            _aidl_parcelable_builder.setTxtRecord(_aidl_temp_txtRecord);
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
        _aidl_sj.add("domain: " + Objects.toString(this.domain));
        _aidl_sj.add("serviceFullName: " + Objects.toString(this.serviceFullName));
        _aidl_sj.add("hostname: " + Objects.toString(this.hostname));
        _aidl_sj.add("port: " + this.port);
        _aidl_sj.add("txtRecord: " + Arrays.toString(this.txtRecord));
        _aidl_sj.add("interfaceIdx: " + this.interfaceIdx);
        return "ResolutionInfo" + _aidl_sj.toString();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof ResolutionInfo)) {
            return false;
        }
        ResolutionInfo that = (ResolutionInfo) other;
        if (Objects.deepEquals(Integer.valueOf(this.id), Integer.valueOf(that.id)) && Objects.deepEquals(Integer.valueOf(this.result), Integer.valueOf(that.result)) && Objects.deepEquals(this.serviceName, that.serviceName) && Objects.deepEquals(this.registrationType, that.registrationType) && Objects.deepEquals(this.domain, that.domain) && Objects.deepEquals(this.serviceFullName, that.serviceFullName) && Objects.deepEquals(this.hostname, that.hostname) && Objects.deepEquals(Integer.valueOf(this.port), Integer.valueOf(that.port)) && Objects.deepEquals(this.txtRecord, that.txtRecord) && Objects.deepEquals(Integer.valueOf(this.interfaceIdx), Integer.valueOf(that.interfaceIdx))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        return Arrays.deepHashCode(Arrays.asList(Integer.valueOf(this.id), Integer.valueOf(this.result), this.serviceName, this.registrationType, this.domain, this.serviceFullName, this.hostname, Integer.valueOf(this.port), this.txtRecord, Integer.valueOf(this.interfaceIdx)).toArray());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
