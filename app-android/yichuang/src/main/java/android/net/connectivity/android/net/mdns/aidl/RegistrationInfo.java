package android.net.connectivity.android.net.mdns.aidl;

import android.net.connectivity.com.google.protobuf.Reader;
import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.StringJoiner;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class RegistrationInfo implements Parcelable {
    public static final Parcelable.Creator<RegistrationInfo> CREATOR = new Parcelable.Creator<RegistrationInfo>() { // from class: android.net.connectivity.android.net.mdns.aidl.RegistrationInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RegistrationInfo createFromParcel(Parcel _aidl_source) {
            return RegistrationInfo.internalCreateFromParcel(_aidl_source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RegistrationInfo[] newArray(int _aidl_size) {
            return new RegistrationInfo[_aidl_size];
        }
    };
    public final int id;
    public final int interfaceIdx;
    public final int port;
    public final String registrationType;
    public final int result;
    public final String serviceName;
    public final byte[] txtRecord;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class Builder {
        private String registrationType;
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

        public RegistrationInfo build() {
            return new RegistrationInfo(this.id, this.result, this.serviceName, this.registrationType, this.port, this.txtRecord, this.interfaceIdx);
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
        _aidl_parcel.writeInt(this.port);
        _aidl_parcel.writeByteArray(this.txtRecord);
        _aidl_parcel.writeInt(this.interfaceIdx);
        int _aidl_end_pos = _aidl_parcel.dataPosition();
        _aidl_parcel.setDataPosition(_aidl_start_pos);
        _aidl_parcel.writeInt(_aidl_end_pos - _aidl_start_pos);
        _aidl_parcel.setDataPosition(_aidl_end_pos);
    }

    public RegistrationInfo(int id, int result, String serviceName, String registrationType, int port, byte[] txtRecord, int interfaceIdx) {
        this.id = id;
        this.result = result;
        this.serviceName = serviceName;
        this.registrationType = registrationType;
        this.port = port;
        this.txtRecord = txtRecord;
        this.interfaceIdx = interfaceIdx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static RegistrationInfo internalCreateFromParcel(Parcel _aidl_parcel) {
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
        _aidl_sj.add("port: " + this.port);
        _aidl_sj.add("txtRecord: " + Arrays.toString(this.txtRecord));
        _aidl_sj.add("interfaceIdx: " + this.interfaceIdx);
        return "RegistrationInfo" + _aidl_sj.toString();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof RegistrationInfo)) {
            return false;
        }
        RegistrationInfo that = (RegistrationInfo) other;
        if (Objects.deepEquals(Integer.valueOf(this.id), Integer.valueOf(that.id)) && Objects.deepEquals(Integer.valueOf(this.result), Integer.valueOf(that.result)) && Objects.deepEquals(this.serviceName, that.serviceName) && Objects.deepEquals(this.registrationType, that.registrationType) && Objects.deepEquals(Integer.valueOf(this.port), Integer.valueOf(that.port)) && Objects.deepEquals(this.txtRecord, that.txtRecord) && Objects.deepEquals(Integer.valueOf(this.interfaceIdx), Integer.valueOf(that.interfaceIdx))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        return Arrays.deepHashCode(Arrays.asList(Integer.valueOf(this.id), Integer.valueOf(this.result), this.serviceName, this.registrationType, Integer.valueOf(this.port), this.txtRecord, Integer.valueOf(this.interfaceIdx)).toArray());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
