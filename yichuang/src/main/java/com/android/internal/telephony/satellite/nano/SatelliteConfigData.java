package com.android.internal.telephony.satellite.nano;

import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.protobuf.nano.CodedInputByteBufferNano;
import com.android.internal.telephony.protobuf.nano.CodedOutputByteBufferNano;
import com.android.internal.telephony.protobuf.nano.ExtendableMessageNano;
import com.android.internal.telephony.protobuf.nano.InternalNano;
import com.android.internal.telephony.protobuf.nano.InvalidProtocolBufferNanoException;
import com.android.internal.telephony.protobuf.nano.MessageNano;
import com.android.internal.telephony.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface SatelliteConfigData {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class TelephonyConfigProto extends ExtendableMessageNano<TelephonyConfigProto> {
        private static volatile TelephonyConfigProto[] _emptyArray;
        public SatelliteConfigProto satellite;

        public static TelephonyConfigProto[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new TelephonyConfigProto[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public TelephonyConfigProto() {
            clear();
        }

        public TelephonyConfigProto clear() {
            this.satellite = null;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            SatelliteConfigProto satelliteConfigProto = this.satellite;
            if (satelliteConfigProto != null) {
                codedOutputByteBufferNano.writeMessage(1, satelliteConfigProto);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            SatelliteConfigProto satelliteConfigProto = this.satellite;
            return satelliteConfigProto != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, satelliteConfigProto) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public TelephonyConfigProto mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag != 10) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    if (this.satellite == null) {
                        this.satellite = new SatelliteConfigProto();
                    }
                    codedInputByteBufferNano.readMessage(this.satellite);
                }
            }
        }

        public static TelephonyConfigProto parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (TelephonyConfigProto) MessageNano.mergeFrom(new TelephonyConfigProto(), bArr);
        }

        public static TelephonyConfigProto parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new TelephonyConfigProto().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteConfigProto extends ExtendableMessageNano<SatelliteConfigProto> {
        private static volatile SatelliteConfigProto[] _emptyArray;
        public CarrierSupportedSatelliteServicesProto[] carrierSupportedSatelliteServices;
        public SatelliteRegionProto deviceSatelliteRegion;
        public int version;

        public static SatelliteConfigProto[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SatelliteConfigProto[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SatelliteConfigProto() {
            clear();
        }

        public SatelliteConfigProto clear() {
            this.version = 0;
            this.carrierSupportedSatelliteServices = CarrierSupportedSatelliteServicesProto.emptyArray();
            this.deviceSatelliteRegion = null;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.version;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            CarrierSupportedSatelliteServicesProto[] carrierSupportedSatelliteServicesProtoArr = this.carrierSupportedSatelliteServices;
            if (carrierSupportedSatelliteServicesProtoArr != null && carrierSupportedSatelliteServicesProtoArr.length > 0) {
                int i2 = 0;
                while (true) {
                    CarrierSupportedSatelliteServicesProto[] carrierSupportedSatelliteServicesProtoArr2 = this.carrierSupportedSatelliteServices;
                    if (i2 >= carrierSupportedSatelliteServicesProtoArr2.length) {
                        break;
                    }
                    CarrierSupportedSatelliteServicesProto carrierSupportedSatelliteServicesProto = carrierSupportedSatelliteServicesProtoArr2[i2];
                    if (carrierSupportedSatelliteServicesProto != null) {
                        codedOutputByteBufferNano.writeMessage(2, carrierSupportedSatelliteServicesProto);
                    }
                    i2++;
                }
            }
            SatelliteRegionProto satelliteRegionProto = this.deviceSatelliteRegion;
            if (satelliteRegionProto != null) {
                codedOutputByteBufferNano.writeMessage(3, satelliteRegionProto);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.version;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            CarrierSupportedSatelliteServicesProto[] carrierSupportedSatelliteServicesProtoArr = this.carrierSupportedSatelliteServices;
            if (carrierSupportedSatelliteServicesProtoArr != null && carrierSupportedSatelliteServicesProtoArr.length > 0) {
                int i2 = 0;
                while (true) {
                    CarrierSupportedSatelliteServicesProto[] carrierSupportedSatelliteServicesProtoArr2 = this.carrierSupportedSatelliteServices;
                    if (i2 >= carrierSupportedSatelliteServicesProtoArr2.length) {
                        break;
                    }
                    CarrierSupportedSatelliteServicesProto carrierSupportedSatelliteServicesProto = carrierSupportedSatelliteServicesProtoArr2[i2];
                    if (carrierSupportedSatelliteServicesProto != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, carrierSupportedSatelliteServicesProto);
                    }
                    i2++;
                }
            }
            SatelliteRegionProto satelliteRegionProto = this.deviceSatelliteRegion;
            return satelliteRegionProto != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, satelliteRegionProto) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SatelliteConfigProto mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.version = codedInputByteBufferNano.readInt32();
                } else if (readTag == 18) {
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                    CarrierSupportedSatelliteServicesProto[] carrierSupportedSatelliteServicesProtoArr = this.carrierSupportedSatelliteServices;
                    int length = carrierSupportedSatelliteServicesProtoArr == null ? 0 : carrierSupportedSatelliteServicesProtoArr.length;
                    int i = repeatedFieldArrayLength + length;
                    CarrierSupportedSatelliteServicesProto[] carrierSupportedSatelliteServicesProtoArr2 = new CarrierSupportedSatelliteServicesProto[i];
                    if (length != 0) {
                        System.arraycopy(carrierSupportedSatelliteServicesProtoArr, 0, carrierSupportedSatelliteServicesProtoArr2, 0, length);
                    }
                    while (length < i - 1) {
                        CarrierSupportedSatelliteServicesProto carrierSupportedSatelliteServicesProto = new CarrierSupportedSatelliteServicesProto();
                        carrierSupportedSatelliteServicesProtoArr2[length] = carrierSupportedSatelliteServicesProto;
                        codedInputByteBufferNano.readMessage(carrierSupportedSatelliteServicesProto);
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    CarrierSupportedSatelliteServicesProto carrierSupportedSatelliteServicesProto2 = new CarrierSupportedSatelliteServicesProto();
                    carrierSupportedSatelliteServicesProtoArr2[length] = carrierSupportedSatelliteServicesProto2;
                    codedInputByteBufferNano.readMessage(carrierSupportedSatelliteServicesProto2);
                    this.carrierSupportedSatelliteServices = carrierSupportedSatelliteServicesProtoArr2;
                } else if (readTag != 26) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    if (this.deviceSatelliteRegion == null) {
                        this.deviceSatelliteRegion = new SatelliteRegionProto();
                    }
                    codedInputByteBufferNano.readMessage(this.deviceSatelliteRegion);
                }
            }
        }

        public static SatelliteConfigProto parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SatelliteConfigProto) MessageNano.mergeFrom(new SatelliteConfigProto(), bArr);
        }

        public static SatelliteConfigProto parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SatelliteConfigProto().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class CarrierSupportedSatelliteServicesProto extends ExtendableMessageNano<CarrierSupportedSatelliteServicesProto> {
        private static volatile CarrierSupportedSatelliteServicesProto[] _emptyArray;
        public int carrierId;
        public SatelliteProviderCapabilityProto[] supportedSatelliteProviderCapabilities;

        public static CarrierSupportedSatelliteServicesProto[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new CarrierSupportedSatelliteServicesProto[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public CarrierSupportedSatelliteServicesProto() {
            clear();
        }

        public CarrierSupportedSatelliteServicesProto clear() {
            this.carrierId = 0;
            this.supportedSatelliteProviderCapabilities = SatelliteProviderCapabilityProto.emptyArray();
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            int i = this.carrierId;
            if (i != 0) {
                codedOutputByteBufferNano.writeInt32(1, i);
            }
            SatelliteProviderCapabilityProto[] satelliteProviderCapabilityProtoArr = this.supportedSatelliteProviderCapabilities;
            if (satelliteProviderCapabilityProtoArr != null && satelliteProviderCapabilityProtoArr.length > 0) {
                int i2 = 0;
                while (true) {
                    SatelliteProviderCapabilityProto[] satelliteProviderCapabilityProtoArr2 = this.supportedSatelliteProviderCapabilities;
                    if (i2 >= satelliteProviderCapabilityProtoArr2.length) {
                        break;
                    }
                    SatelliteProviderCapabilityProto satelliteProviderCapabilityProto = satelliteProviderCapabilityProtoArr2[i2];
                    if (satelliteProviderCapabilityProto != null) {
                        codedOutputByteBufferNano.writeMessage(2, satelliteProviderCapabilityProto);
                    }
                    i2++;
                }
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            int i = this.carrierId;
            if (i != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i);
            }
            SatelliteProviderCapabilityProto[] satelliteProviderCapabilityProtoArr = this.supportedSatelliteProviderCapabilities;
            if (satelliteProviderCapabilityProtoArr != null && satelliteProviderCapabilityProtoArr.length > 0) {
                int i2 = 0;
                while (true) {
                    SatelliteProviderCapabilityProto[] satelliteProviderCapabilityProtoArr2 = this.supportedSatelliteProviderCapabilities;
                    if (i2 >= satelliteProviderCapabilityProtoArr2.length) {
                        break;
                    }
                    SatelliteProviderCapabilityProto satelliteProviderCapabilityProto = satelliteProviderCapabilityProtoArr2[i2];
                    if (satelliteProviderCapabilityProto != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, satelliteProviderCapabilityProto);
                    }
                    i2++;
                }
            }
            return computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public CarrierSupportedSatelliteServicesProto mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 8) {
                    this.carrierId = codedInputByteBufferNano.readInt32();
                } else if (readTag != 18) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                    SatelliteProviderCapabilityProto[] satelliteProviderCapabilityProtoArr = this.supportedSatelliteProviderCapabilities;
                    int length = satelliteProviderCapabilityProtoArr == null ? 0 : satelliteProviderCapabilityProtoArr.length;
                    int i = repeatedFieldArrayLength + length;
                    SatelliteProviderCapabilityProto[] satelliteProviderCapabilityProtoArr2 = new SatelliteProviderCapabilityProto[i];
                    if (length != 0) {
                        System.arraycopy(satelliteProviderCapabilityProtoArr, 0, satelliteProviderCapabilityProtoArr2, 0, length);
                    }
                    while (length < i - 1) {
                        SatelliteProviderCapabilityProto satelliteProviderCapabilityProto = new SatelliteProviderCapabilityProto();
                        satelliteProviderCapabilityProtoArr2[length] = satelliteProviderCapabilityProto;
                        codedInputByteBufferNano.readMessage(satelliteProviderCapabilityProto);
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    SatelliteProviderCapabilityProto satelliteProviderCapabilityProto2 = new SatelliteProviderCapabilityProto();
                    satelliteProviderCapabilityProtoArr2[length] = satelliteProviderCapabilityProto2;
                    codedInputByteBufferNano.readMessage(satelliteProviderCapabilityProto2);
                    this.supportedSatelliteProviderCapabilities = satelliteProviderCapabilityProtoArr2;
                }
            }
        }

        public static CarrierSupportedSatelliteServicesProto parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (CarrierSupportedSatelliteServicesProto) MessageNano.mergeFrom(new CarrierSupportedSatelliteServicesProto(), bArr);
        }

        public static CarrierSupportedSatelliteServicesProto parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new CarrierSupportedSatelliteServicesProto().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteProviderCapabilityProto extends ExtendableMessageNano<SatelliteProviderCapabilityProto> {
        private static volatile SatelliteProviderCapabilityProto[] _emptyArray;
        public int[] allowedServices;
        public String carrierPlmn;

        public static SatelliteProviderCapabilityProto[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SatelliteProviderCapabilityProto[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SatelliteProviderCapabilityProto() {
            clear();
        }

        public SatelliteProviderCapabilityProto clear() {
            this.carrierPlmn = PhoneConfigurationManager.SSSS;
            this.allowedServices = WireFormatNano.EMPTY_INT_ARRAY;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            if (!this.carrierPlmn.equals(PhoneConfigurationManager.SSSS)) {
                codedOutputByteBufferNano.writeString(1, this.carrierPlmn);
            }
            int[] iArr = this.allowedServices;
            if (iArr != null && iArr.length > 0) {
                int i = 0;
                while (true) {
                    int[] iArr2 = this.allowedServices;
                    if (i >= iArr2.length) {
                        break;
                    }
                    codedOutputByteBufferNano.writeInt32(2, iArr2[i]);
                    i++;
                }
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            if (!this.carrierPlmn.equals(PhoneConfigurationManager.SSSS)) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.carrierPlmn);
            }
            int[] iArr = this.allowedServices;
            if (iArr == null || iArr.length <= 0) {
                return computeSerializedSize;
            }
            int i = 0;
            int i2 = 0;
            while (true) {
                int[] iArr2 = this.allowedServices;
                if (i < iArr2.length) {
                    i2 += CodedOutputByteBufferNano.computeInt32SizeNoTag(iArr2[i]);
                    i++;
                } else {
                    return computeSerializedSize + i2 + iArr2.length;
                }
            }
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SatelliteProviderCapabilityProto mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 10) {
                    this.carrierPlmn = codedInputByteBufferNano.readString();
                } else if (readTag == 16) {
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 16);
                    int[] iArr = this.allowedServices;
                    int length = iArr == null ? 0 : iArr.length;
                    int i = repeatedFieldArrayLength + length;
                    int[] iArr2 = new int[i];
                    if (length != 0) {
                        System.arraycopy(iArr, 0, iArr2, 0, length);
                    }
                    while (length < i - 1) {
                        iArr2[length] = codedInputByteBufferNano.readInt32();
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    iArr2[length] = codedInputByteBufferNano.readInt32();
                    this.allowedServices = iArr2;
                } else if (readTag != 18) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    int pushLimit = codedInputByteBufferNano.pushLimit(codedInputByteBufferNano.readRawVarint32());
                    int position = codedInputByteBufferNano.getPosition();
                    int i2 = 0;
                    while (codedInputByteBufferNano.getBytesUntilLimit() > 0) {
                        codedInputByteBufferNano.readInt32();
                        i2++;
                    }
                    codedInputByteBufferNano.rewindToPosition(position);
                    int[] iArr3 = this.allowedServices;
                    int length2 = iArr3 == null ? 0 : iArr3.length;
                    int i3 = i2 + length2;
                    int[] iArr4 = new int[i3];
                    if (length2 != 0) {
                        System.arraycopy(iArr3, 0, iArr4, 0, length2);
                    }
                    while (length2 < i3) {
                        iArr4[length2] = codedInputByteBufferNano.readInt32();
                        length2++;
                    }
                    this.allowedServices = iArr4;
                    codedInputByteBufferNano.popLimit(pushLimit);
                }
            }
        }

        public static SatelliteProviderCapabilityProto parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SatelliteProviderCapabilityProto) MessageNano.mergeFrom(new SatelliteProviderCapabilityProto(), bArr);
        }

        public static SatelliteProviderCapabilityProto parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SatelliteProviderCapabilityProto().mergeFrom(codedInputByteBufferNano);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteRegionProto extends ExtendableMessageNano<SatelliteRegionProto> {
        private static volatile SatelliteRegionProto[] _emptyArray;
        public String[] countryCodes;
        public boolean isAllowed;
        public byte[] s2CellFile;

        public static SatelliteRegionProto[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new SatelliteRegionProto[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public SatelliteRegionProto() {
            clear();
        }

        public SatelliteRegionProto clear() {
            this.s2CellFile = WireFormatNano.EMPTY_BYTES;
            this.countryCodes = WireFormatNano.EMPTY_STRING_ARRAY;
            this.isAllowed = false;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
            if (!Arrays.equals(this.s2CellFile, WireFormatNano.EMPTY_BYTES)) {
                codedOutputByteBufferNano.writeBytes(1, this.s2CellFile);
            }
            String[] strArr = this.countryCodes;
            if (strArr != null && strArr.length > 0) {
                int i = 0;
                while (true) {
                    String[] strArr2 = this.countryCodes;
                    if (i >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i];
                    if (str != null) {
                        codedOutputByteBufferNano.writeString(2, str);
                    }
                    i++;
                }
            }
            boolean z = this.isAllowed;
            if (z) {
                codedOutputByteBufferNano.writeBool(3, z);
            }
            super.writeTo(codedOutputByteBufferNano);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.internal.telephony.protobuf.nano.ExtendableMessageNano, com.android.internal.telephony.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            if (!Arrays.equals(this.s2CellFile, WireFormatNano.EMPTY_BYTES)) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.s2CellFile);
            }
            String[] strArr = this.countryCodes;
            if (strArr != null && strArr.length > 0) {
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    String[] strArr2 = this.countryCodes;
                    if (i >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i];
                    if (str != null) {
                        i3++;
                        i2 += CodedOutputByteBufferNano.computeStringSizeNoTag(str);
                    }
                    i++;
                }
                computeSerializedSize = computeSerializedSize + i2 + i3;
            }
            boolean z = this.isAllowed;
            return z ? computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(3, z) : computeSerializedSize;
        }

        @Override // com.android.internal.telephony.protobuf.nano.MessageNano
        public SatelliteRegionProto mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            while (true) {
                int readTag = codedInputByteBufferNano.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 10) {
                    this.s2CellFile = codedInputByteBufferNano.readBytes();
                } else if (readTag == 18) {
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                    String[] strArr = this.countryCodes;
                    int length = strArr == null ? 0 : strArr.length;
                    int i = repeatedFieldArrayLength + length;
                    String[] strArr2 = new String[i];
                    if (length != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length);
                    }
                    while (length < i - 1) {
                        strArr2[length] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    strArr2[length] = codedInputByteBufferNano.readString();
                    this.countryCodes = strArr2;
                } else if (readTag != 24) {
                    if (!storeUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                } else {
                    this.isAllowed = codedInputByteBufferNano.readBool();
                }
            }
        }

        public static SatelliteRegionProto parseFrom(byte[] bArr) throws InvalidProtocolBufferNanoException {
            return (SatelliteRegionProto) MessageNano.mergeFrom(new SatelliteRegionProto(), bArr);
        }

        public static SatelliteRegionProto parseFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
            return new SatelliteRegionProto().mergeFrom(codedInputByteBufferNano);
        }
    }
}
