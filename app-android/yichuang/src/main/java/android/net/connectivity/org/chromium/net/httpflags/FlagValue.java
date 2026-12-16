package android.net.connectivity.org.chromium.net.httpflags;

import android.net.ProxyInfo;
import android.net.connectivity.com.google.protobuf.AbstractMessageLite;
import android.net.connectivity.com.google.protobuf.ByteString;
import android.net.connectivity.com.google.protobuf.CodedInputStream;
import android.net.connectivity.com.google.protobuf.ExtensionRegistryLite;
import android.net.connectivity.com.google.protobuf.GeneratedMessageLite;
import android.net.connectivity.com.google.protobuf.Internal;
import android.net.connectivity.com.google.protobuf.InvalidProtocolBufferException;
import android.net.connectivity.com.google.protobuf.MessageLiteOrBuilder;
import android.net.connectivity.com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class FlagValue extends GeneratedMessageLite<FlagValue, Builder> implements FlagValueOrBuilder {
    public static final int CONSTRAINED_VALUES_FIELD_NUMBER = 8;
    private static final FlagValue DEFAULT_INSTANCE;
    private static volatile Parser<FlagValue> PARSER;
    private Internal.ProtobufList<ConstrainedValue> constrainedValues_ = emptyProtobufList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface ConstrainedValueOrBuilder extends MessageLiteOrBuilder {
        String getAppId();

        ByteString getAppIdBytes();

        boolean getBoolValue();

        ByteString getBytesValue();

        float getFloatValue();

        long getIntValue();

        String getMinVersion();

        ByteString getMinVersionBytes();

        String getStringValue();

        ByteString getStringValueBytes();

        ConstrainedValue.ValueCase getValueCase();

        boolean hasAppId();

        boolean hasBoolValue();

        boolean hasBytesValue();

        boolean hasFloatValue();

        boolean hasIntValue();

        boolean hasMinVersion();

        boolean hasStringValue();
    }

    private FlagValue() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class ConstrainedValue extends GeneratedMessageLite<ConstrainedValue, Builder> implements ConstrainedValueOrBuilder {
        public static final int APP_ID_FIELD_NUMBER = 1;
        public static final int BOOL_VALUE_FIELD_NUMBER = 3;
        public static final int BYTES_VALUE_FIELD_NUMBER = 7;
        private static final ConstrainedValue DEFAULT_INSTANCE;
        public static final int FLOAT_VALUE_FIELD_NUMBER = 5;
        public static final int INT_VALUE_FIELD_NUMBER = 4;
        public static final int MIN_VERSION_FIELD_NUMBER = 2;
        private static volatile Parser<ConstrainedValue> PARSER = null;
        public static final int STRING_VALUE_FIELD_NUMBER = 6;
        private int bitField0_;
        private Object value_;
        private int valueCase_ = 0;
        private String appId_ = ProxyInfo.LOCAL_EXCL_LIST;
        private String minVersion_ = ProxyInfo.LOCAL_EXCL_LIST;

        private ConstrainedValue() {
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        public enum ValueCase {
            BOOL_VALUE(3),
            INT_VALUE(4),
            FLOAT_VALUE(5),
            STRING_VALUE(6),
            BYTES_VALUE(7),
            VALUE_NOT_SET(0);

            private final int value;

            ValueCase(int value) {
                this.value = value;
            }

            @Deprecated
            public static ValueCase valueOf(int value) {
                return forNumber(value);
            }

            public static ValueCase forNumber(int value) {
                switch (value) {
                    case 0:
                        return VALUE_NOT_SET;
                    case 1:
                    case 2:
                    default:
                        return null;
                    case 3:
                        return BOOL_VALUE;
                    case 4:
                        return INT_VALUE;
                    case 5:
                        return FLOAT_VALUE;
                    case 6:
                        return STRING_VALUE;
                    case 7:
                        return BYTES_VALUE;
                }
            }

            public int getNumber() {
                return this.value;
            }
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public ValueCase getValueCase() {
            return ValueCase.forNumber(this.valueCase_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.valueCase_ = 0;
            this.value_ = null;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasAppId() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public String getAppId() {
            return this.appId_;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public ByteString getAppIdBytes() {
            return ByteString.copyFromUtf8(this.appId_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppId(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.appId_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppId() {
            this.bitField0_ &= -2;
            this.appId_ = getDefaultInstance().getAppId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppIdBytes(ByteString value) {
            this.appId_ = value.toStringUtf8();
            this.bitField0_ |= 1;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasMinVersion() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public String getMinVersion() {
            return this.minVersion_;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public ByteString getMinVersionBytes() {
            return ByteString.copyFromUtf8(this.minVersion_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinVersion(String value) {
            value.getClass();
            this.bitField0_ |= 2;
            this.minVersion_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMinVersion() {
            this.bitField0_ &= -3;
            this.minVersion_ = getDefaultInstance().getMinVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMinVersionBytes(ByteString value) {
            this.minVersion_ = value.toStringUtf8();
            this.bitField0_ |= 2;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasBoolValue() {
            return this.valueCase_ == 3;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean getBoolValue() {
            if (this.valueCase_ == 3) {
                return ((Boolean) this.value_).booleanValue();
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBoolValue(boolean value) {
            this.valueCase_ = 3;
            this.value_ = Boolean.valueOf(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBoolValue() {
            if (this.valueCase_ == 3) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasIntValue() {
            return this.valueCase_ == 4;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public long getIntValue() {
            if (this.valueCase_ == 4) {
                return ((Long) this.value_).longValue();
            }
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIntValue(long value) {
            this.valueCase_ = 4;
            this.value_ = Long.valueOf(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIntValue() {
            if (this.valueCase_ == 4) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasFloatValue() {
            return this.valueCase_ == 5;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public float getFloatValue() {
            if (this.valueCase_ == 5) {
                return ((Float) this.value_).floatValue();
            }
            return 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFloatValue(float value) {
            this.valueCase_ = 5;
            this.value_ = Float.valueOf(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFloatValue() {
            if (this.valueCase_ == 5) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasStringValue() {
            return this.valueCase_ == 6;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public String getStringValue() {
            if (this.valueCase_ != 6) {
                return ProxyInfo.LOCAL_EXCL_LIST;
            }
            String ref = (String) this.value_;
            return ref;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public ByteString getStringValueBytes() {
            String ref = ProxyInfo.LOCAL_EXCL_LIST;
            if (this.valueCase_ == 6) {
                ref = (String) this.value_;
            }
            return ByteString.copyFromUtf8(ref);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStringValue(String value) {
            value.getClass();
            this.valueCase_ = 6;
            this.value_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStringValue() {
            if (this.valueCase_ == 6) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStringValueBytes(ByteString value) {
            this.value_ = value.toStringUtf8();
            this.valueCase_ = 6;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public boolean hasBytesValue() {
            return this.valueCase_ == 7;
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
        public ByteString getBytesValue() {
            if (this.valueCase_ == 7) {
                return (ByteString) this.value_;
            }
            return ByteString.EMPTY;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBytesValue(ByteString value) {
            value.getClass();
            this.valueCase_ = 7;
            this.value_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBytesValue() {
            if (this.valueCase_ == 7) {
                this.valueCase_ = 0;
                this.value_ = null;
            }
        }

        public static ConstrainedValue parseFrom(ByteBuffer data) throws InvalidProtocolBufferException {
            return (ConstrainedValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static ConstrainedValue parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return (ConstrainedValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static ConstrainedValue parseFrom(ByteString data) throws InvalidProtocolBufferException {
            return (ConstrainedValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static ConstrainedValue parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return (ConstrainedValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static ConstrainedValue parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return (ConstrainedValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static ConstrainedValue parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return (ConstrainedValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static ConstrainedValue parseFrom(InputStream input) throws IOException {
            return (ConstrainedValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static ConstrainedValue parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return (ConstrainedValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static ConstrainedValue parseDelimitedFrom(InputStream input) throws IOException {
            return (ConstrainedValue) parseDelimitedFrom(DEFAULT_INSTANCE, input);
        }

        public static ConstrainedValue parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return (ConstrainedValue) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static ConstrainedValue parseFrom(CodedInputStream input) throws IOException {
            return (ConstrainedValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static ConstrainedValue parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
            return (ConstrainedValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ConstrainedValue prototype) {
            return DEFAULT_INSTANCE.createBuilder(prototype);
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ConstrainedValue, Builder> implements ConstrainedValueOrBuilder {
            private Builder() {
                super(ConstrainedValue.DEFAULT_INSTANCE);
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public ValueCase getValueCase() {
                return ((ConstrainedValue) this.instance).getValueCase();
            }

            public Builder clearValue() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearValue();
                return this;
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasAppId() {
                return ((ConstrainedValue) this.instance).hasAppId();
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public String getAppId() {
                return ((ConstrainedValue) this.instance).getAppId();
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public ByteString getAppIdBytes() {
                return ((ConstrainedValue) this.instance).getAppIdBytes();
            }

            public Builder setAppId(String value) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setAppId(value);
                return this;
            }

            public Builder clearAppId() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearAppId();
                return this;
            }

            public Builder setAppIdBytes(ByteString value) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setAppIdBytes(value);
                return this;
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasMinVersion() {
                return ((ConstrainedValue) this.instance).hasMinVersion();
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public String getMinVersion() {
                return ((ConstrainedValue) this.instance).getMinVersion();
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public ByteString getMinVersionBytes() {
                return ((ConstrainedValue) this.instance).getMinVersionBytes();
            }

            public Builder setMinVersion(String value) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setMinVersion(value);
                return this;
            }

            public Builder clearMinVersion() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearMinVersion();
                return this;
            }

            public Builder setMinVersionBytes(ByteString value) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setMinVersionBytes(value);
                return this;
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasBoolValue() {
                return ((ConstrainedValue) this.instance).hasBoolValue();
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean getBoolValue() {
                return ((ConstrainedValue) this.instance).getBoolValue();
            }

            public Builder setBoolValue(boolean value) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setBoolValue(value);
                return this;
            }

            public Builder clearBoolValue() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearBoolValue();
                return this;
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasIntValue() {
                return ((ConstrainedValue) this.instance).hasIntValue();
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public long getIntValue() {
                return ((ConstrainedValue) this.instance).getIntValue();
            }

            public Builder setIntValue(long value) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setIntValue(value);
                return this;
            }

            public Builder clearIntValue() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearIntValue();
                return this;
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasFloatValue() {
                return ((ConstrainedValue) this.instance).hasFloatValue();
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public float getFloatValue() {
                return ((ConstrainedValue) this.instance).getFloatValue();
            }

            public Builder setFloatValue(float value) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setFloatValue(value);
                return this;
            }

            public Builder clearFloatValue() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearFloatValue();
                return this;
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasStringValue() {
                return ((ConstrainedValue) this.instance).hasStringValue();
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public String getStringValue() {
                return ((ConstrainedValue) this.instance).getStringValue();
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public ByteString getStringValueBytes() {
                return ((ConstrainedValue) this.instance).getStringValueBytes();
            }

            public Builder setStringValue(String value) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setStringValue(value);
                return this;
            }

            public Builder clearStringValue() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearStringValue();
                return this;
            }

            public Builder setStringValueBytes(ByteString value) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setStringValueBytes(value);
                return this;
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public boolean hasBytesValue() {
                return ((ConstrainedValue) this.instance).hasBytesValue();
            }

            @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValue.ConstrainedValueOrBuilder
            public ByteString getBytesValue() {
                return ((ConstrainedValue) this.instance).getBytesValue();
            }

            public Builder setBytesValue(ByteString value) {
                copyOnWrite();
                ((ConstrainedValue) this.instance).setBytesValue(value);
                return this;
            }

            public Builder clearBytesValue() {
                copyOnWrite();
                ((ConstrainedValue) this.instance).clearBytesValue();
                return this;
            }
        }

        @Override // android.net.connectivity.com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE:
                    return new ConstrainedValue();
                case NEW_BUILDER:
                    return new Builder();
                case BUILD_MESSAGE_INFO:
                    Object[] objects = {"value_", "valueCase_", "bitField0_", "appId_", "minVersion_"};
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003်\u0000\u0004ဵ\u0000\u0005ဴ\u0000\u0006ျ\u0000\u0007ွ\u0000", objects);
                case GET_DEFAULT_INSTANCE:
                    return DEFAULT_INSTANCE;
                case GET_PARSER:
                    Parser<ConstrainedValue> parser = PARSER;
                    if (parser == null) {
                        synchronized (ConstrainedValue.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case GET_MEMOIZED_IS_INITIALIZED:
                    return (byte) 1;
                case SET_MEMOIZED_IS_INITIALIZED:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            ConstrainedValue defaultInstance = new ConstrainedValue();
            DEFAULT_INSTANCE = defaultInstance;
            GeneratedMessageLite.registerDefaultInstance(ConstrainedValue.class, defaultInstance);
        }

        public static ConstrainedValue getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ConstrainedValue> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValueOrBuilder
    public List<ConstrainedValue> getConstrainedValuesList() {
        return this.constrainedValues_;
    }

    public List<? extends ConstrainedValueOrBuilder> getConstrainedValuesOrBuilderList() {
        return this.constrainedValues_;
    }

    @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValueOrBuilder
    public int getConstrainedValuesCount() {
        return this.constrainedValues_.size();
    }

    @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValueOrBuilder
    public ConstrainedValue getConstrainedValues(int index) {
        return this.constrainedValues_.get(index);
    }

    public ConstrainedValueOrBuilder getConstrainedValuesOrBuilder(int index) {
        return this.constrainedValues_.get(index);
    }

    private void ensureConstrainedValuesIsMutable() {
        Internal.ProtobufList<ConstrainedValue> tmp = this.constrainedValues_;
        if (!tmp.isModifiable()) {
            this.constrainedValues_ = GeneratedMessageLite.mutableCopy(tmp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConstrainedValues(int index, ConstrainedValue value) {
        value.getClass();
        ensureConstrainedValuesIsMutable();
        this.constrainedValues_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addConstrainedValues(ConstrainedValue value) {
        value.getClass();
        ensureConstrainedValuesIsMutable();
        this.constrainedValues_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addConstrainedValues(int index, ConstrainedValue value) {
        value.getClass();
        ensureConstrainedValuesIsMutable();
        this.constrainedValues_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllConstrainedValues(Iterable<? extends ConstrainedValue> values) {
        ensureConstrainedValuesIsMutable();
        AbstractMessageLite.addAll((Iterable) values, (List) this.constrainedValues_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConstrainedValues() {
        this.constrainedValues_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeConstrainedValues(int index) {
        ensureConstrainedValuesIsMutable();
        this.constrainedValues_.remove(index);
    }

    public static FlagValue parseFrom(ByteBuffer data) throws InvalidProtocolBufferException {
        return (FlagValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static FlagValue parseFrom(ByteBuffer data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return (FlagValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static FlagValue parseFrom(ByteString data) throws InvalidProtocolBufferException {
        return (FlagValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static FlagValue parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return (FlagValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static FlagValue parseFrom(byte[] data) throws InvalidProtocolBufferException {
        return (FlagValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static FlagValue parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
        return (FlagValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static FlagValue parseFrom(InputStream input) throws IOException {
        return (FlagValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static FlagValue parseFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
        return (FlagValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static FlagValue parseDelimitedFrom(InputStream input) throws IOException {
        return (FlagValue) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static FlagValue parseDelimitedFrom(InputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
        return (FlagValue) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static FlagValue parseFrom(CodedInputStream input) throws IOException {
        return (FlagValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static FlagValue parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws IOException {
        return (FlagValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(FlagValue prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<FlagValue, Builder> implements FlagValueOrBuilder {
        private Builder() {
            super(FlagValue.DEFAULT_INSTANCE);
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValueOrBuilder
        public List<ConstrainedValue> getConstrainedValuesList() {
            return Collections.unmodifiableList(((FlagValue) this.instance).getConstrainedValuesList());
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValueOrBuilder
        public int getConstrainedValuesCount() {
            return ((FlagValue) this.instance).getConstrainedValuesCount();
        }

        @Override // android.net.connectivity.org.chromium.net.httpflags.FlagValueOrBuilder
        public ConstrainedValue getConstrainedValues(int index) {
            return ((FlagValue) this.instance).getConstrainedValues(index);
        }

        public Builder setConstrainedValues(int index, ConstrainedValue value) {
            copyOnWrite();
            ((FlagValue) this.instance).setConstrainedValues(index, value);
            return this;
        }

        public Builder setConstrainedValues(int index, ConstrainedValue.Builder builderForValue) {
            copyOnWrite();
            ((FlagValue) this.instance).setConstrainedValues(index, builderForValue.build());
            return this;
        }

        public Builder addConstrainedValues(ConstrainedValue value) {
            copyOnWrite();
            ((FlagValue) this.instance).addConstrainedValues(value);
            return this;
        }

        public Builder addConstrainedValues(int index, ConstrainedValue value) {
            copyOnWrite();
            ((FlagValue) this.instance).addConstrainedValues(index, value);
            return this;
        }

        public Builder addConstrainedValues(ConstrainedValue.Builder builderForValue) {
            copyOnWrite();
            ((FlagValue) this.instance).addConstrainedValues(builderForValue.build());
            return this;
        }

        public Builder addConstrainedValues(int index, ConstrainedValue.Builder builderForValue) {
            copyOnWrite();
            ((FlagValue) this.instance).addConstrainedValues(index, builderForValue.build());
            return this;
        }

        public Builder addAllConstrainedValues(Iterable<? extends ConstrainedValue> values) {
            copyOnWrite();
            ((FlagValue) this.instance).addAllConstrainedValues(values);
            return this;
        }

        public Builder clearConstrainedValues() {
            copyOnWrite();
            ((FlagValue) this.instance).clearConstrainedValues();
            return this;
        }

        public Builder removeConstrainedValues(int index) {
            copyOnWrite();
            ((FlagValue) this.instance).removeConstrainedValues(index);
            return this;
        }
    }

    @Override // android.net.connectivity.com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
        switch (method) {
            case NEW_MUTABLE_INSTANCE:
                return new FlagValue();
            case NEW_BUILDER:
                return new Builder();
            case BUILD_MESSAGE_INFO:
                Object[] objects = {"constrainedValues_", ConstrainedValue.class};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\b\b\u0001\u0000\u0001\u0000\b\u001b", objects);
            case GET_DEFAULT_INSTANCE:
                return DEFAULT_INSTANCE;
            case GET_PARSER:
                Parser<FlagValue> parser = PARSER;
                if (parser == null) {
                    synchronized (FlagValue.class) {
                        parser = PARSER;
                        if (parser == null) {
                            parser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = parser;
                        }
                    }
                }
                return parser;
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        FlagValue defaultInstance = new FlagValue();
        DEFAULT_INSTANCE = defaultInstance;
        GeneratedMessageLite.registerDefaultInstance(FlagValue.class, defaultInstance);
    }

    public static FlagValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<FlagValue> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
