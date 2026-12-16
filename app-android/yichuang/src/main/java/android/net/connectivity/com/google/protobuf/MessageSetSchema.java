package android.net.connectivity.com.google.protobuf;

import android.net.connectivity.com.google.protobuf.FieldSet;
import android.net.connectivity.com.google.protobuf.LazyField;
import android.net.connectivity.com.google.protobuf.WireFormat;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

@CheckReturnValue
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
final class MessageSetSchema<T> implements Schema<T> {
    private final MessageLite defaultInstance;
    private final ExtensionSchema<?> extensionSchema;
    private final boolean hasExtensions;
    private final UnknownFieldSchema<?, ?> unknownFieldSchema;

    private MessageSetSchema(UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MessageLite defaultInstance) {
        this.unknownFieldSchema = unknownFieldSchema;
        this.hasExtensions = extensionSchema.hasExtensions(defaultInstance);
        this.extensionSchema = extensionSchema;
        this.defaultInstance = defaultInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> MessageSetSchema<T> newSchema(UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MessageLite defaultInstance) {
        return new MessageSetSchema<>(unknownFieldSchema, extensionSchema, defaultInstance);
    }

    @Override // android.net.connectivity.com.google.protobuf.Schema
    public T newInstance() {
        if (this.defaultInstance instanceof GeneratedMessageLite) {
            return (T) ((GeneratedMessageLite) this.defaultInstance).newMutableInstance();
        }
        return (T) this.defaultInstance.newBuilderForType().buildPartial();
    }

    @Override // android.net.connectivity.com.google.protobuf.Schema
    public boolean equals(T message, T other) {
        Object messageUnknown = this.unknownFieldSchema.getFromMessage(message);
        Object otherUnknown = this.unknownFieldSchema.getFromMessage(other);
        if (!messageUnknown.equals(otherUnknown)) {
            return false;
        }
        if (this.hasExtensions) {
            FieldSet<?> messageExtensions = this.extensionSchema.getExtensions(message);
            FieldSet<?> otherExtensions = this.extensionSchema.getExtensions(other);
            return messageExtensions.equals(otherExtensions);
        }
        return true;
    }

    @Override // android.net.connectivity.com.google.protobuf.Schema
    public int hashCode(T message) {
        int hashCode = this.unknownFieldSchema.getFromMessage(message).hashCode();
        if (this.hasExtensions) {
            FieldSet<?> extensions = this.extensionSchema.getExtensions(message);
            return (hashCode * 53) + extensions.hashCode();
        }
        return hashCode;
    }

    @Override // android.net.connectivity.com.google.protobuf.Schema
    public void mergeFrom(T message, T other) {
        SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, message, other);
        if (this.hasExtensions) {
            SchemaUtil.mergeExtensions(this.extensionSchema, message, other);
        }
    }

    @Override // android.net.connectivity.com.google.protobuf.Schema
    public void writeTo(T message, Writer writer) throws IOException {
        FieldSet<?> extensions = this.extensionSchema.getExtensions(message);
        Iterator<?> iterator = extensions.iterator();
        while (iterator.hasNext()) {
            Map.Entry<?, Object> extension = iterator.next();
            FieldSet.FieldDescriptorLite<?> fd = (FieldSet.FieldDescriptorLite) extension.getKey();
            if (fd.getLiteJavaType() != WireFormat.JavaType.MESSAGE || fd.isRepeated() || fd.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (extension instanceof LazyField.LazyEntry) {
                writer.writeMessageSetItem(fd.getNumber(), ((LazyField.LazyEntry) extension).getField().toByteString());
            } else {
                writer.writeMessageSetItem(fd.getNumber(), extension.getValue());
            }
        }
        writeUnknownFieldsHelper(this.unknownFieldSchema, message, writer);
    }

    private <UT, UB> void writeUnknownFieldsHelper(UnknownFieldSchema<UT, UB> unknownFieldSchema, T message, Writer writer) throws IOException {
        unknownFieldSchema.writeAsMessageSetTo(unknownFieldSchema.getFromMessage(message), writer);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0097. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ee A[SYNTHETIC] */
    @Override // android.net.connectivity.com.google.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mergeFrom(T r18, byte[] r19, int r20, int r21, android.net.connectivity.com.google.protobuf.ArrayDecoders.Registers r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.connectivity.com.google.protobuf.MessageSetSchema.mergeFrom(java.lang.Object, byte[], int, int, android.net.connectivity.com.google.protobuf.ArrayDecoders$Registers):void");
    }

    @Override // android.net.connectivity.com.google.protobuf.Schema
    public void mergeFrom(T message, Reader reader, ExtensionRegistryLite extensionRegistry) throws IOException {
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, message, reader, extensionRegistry);
    }

    private <UT, UB, ET extends FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(UnknownFieldSchema<UT, UB> unknownFieldSchema, ExtensionSchema<ET> extensionSchema, T message, Reader reader, ExtensionRegistryLite extensionRegistry) throws IOException {
        UB unknownFields = unknownFieldSchema.getBuilderFromMessage(message);
        FieldSet<ET> extensions = extensionSchema.getMutableExtensions(message);
        do {
            try {
                int number = reader.getFieldNumber();
                if (number == Integer.MAX_VALUE) {
                    return;
                }
            } finally {
                unknownFieldSchema.setBuilderToMessage(message, unknownFields);
            }
        } while (parseMessageSetItemOrUnknownField(reader, extensionRegistry, extensionSchema, extensions, unknownFieldSchema, unknownFields));
    }

    @Override // android.net.connectivity.com.google.protobuf.Schema
    public void makeImmutable(T message) {
        this.unknownFieldSchema.makeImmutable(message);
        this.extensionSchema.makeImmutable(message);
    }

    /* JADX WARN: Incorrect condition in loop: B:16:0x0034 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <UT, UB, ET extends android.net.connectivity.com.google.protobuf.FieldSet.FieldDescriptorLite<ET>> boolean parseMessageSetItemOrUnknownField(android.net.connectivity.com.google.protobuf.Reader r9, android.net.connectivity.com.google.protobuf.ExtensionRegistryLite r10, android.net.connectivity.com.google.protobuf.ExtensionSchema<ET> r11, android.net.connectivity.com.google.protobuf.FieldSet<ET> r12, android.net.connectivity.com.google.protobuf.UnknownFieldSchema<UT, UB> r13, UB r14) throws java.io.IOException {
        /*
            r8 = this;
            int r0 = r9.getTag()
            int r1 = android.net.connectivity.com.google.protobuf.WireFormat.MESSAGE_SET_ITEM_TAG
            r2 = 1
            if (r0 == r1) goto L2a
            int r1 = android.net.connectivity.com.google.protobuf.WireFormat.getTagWireType(r0)
            r3 = 2
            if (r1 != r3) goto L25
            android.net.connectivity.com.google.protobuf.MessageLite r1 = r8.defaultInstance
            int r3 = android.net.connectivity.com.google.protobuf.WireFormat.getTagFieldNumber(r0)
            java.lang.Object r1 = r11.findExtensionByNumber(r10, r1, r3)
            if (r1 == 0) goto L20
            r11.parseLengthPrefixedMessageSetItem(r9, r1, r10, r12)
            return r2
        L20:
            boolean r2 = r13.mergeOneFieldFrom(r14, r9)
            return r2
        L25:
            boolean r1 = r9.skipField()
            return r1
        L2a:
            r1 = 0
            r3 = 0
            r4 = 0
        L2d:
            int r5 = r9.getFieldNumber()
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 != r6) goto L37
            goto L60
        L37:
            int r6 = r9.getTag()
            int r7 = android.net.connectivity.com.google.protobuf.WireFormat.MESSAGE_SET_TYPE_ID_TAG
            if (r6 != r7) goto L4a
            int r1 = r9.readUInt32()
            android.net.connectivity.com.google.protobuf.MessageLite r7 = r8.defaultInstance
            java.lang.Object r4 = r11.findExtensionByNumber(r10, r7, r1)
            goto L2d
        L4a:
            int r7 = android.net.connectivity.com.google.protobuf.WireFormat.MESSAGE_SET_MESSAGE_TAG
            if (r6 != r7) goto L59
            if (r4 == 0) goto L54
            r11.parseLengthPrefixedMessageSetItem(r9, r4, r10, r12)
            goto L2d
        L54:
            android.net.connectivity.com.google.protobuf.ByteString r3 = r9.readBytes()
            goto L2d
        L59:
            boolean r7 = r9.skipField()
            if (r7 != 0) goto L79
        L60:
            int r5 = r9.getTag()
            int r6 = android.net.connectivity.com.google.protobuf.WireFormat.MESSAGE_SET_ITEM_END_TAG
            if (r5 != r6) goto L74
            if (r3 == 0) goto L73
            if (r4 == 0) goto L70
            r11.parseMessageSetItem(r3, r4, r10, r12)
            goto L73
        L70:
            r13.addLengthDelimited(r14, r1, r3)
        L73:
            return r2
        L74:
            android.net.connectivity.com.google.protobuf.InvalidProtocolBufferException r2 = android.net.connectivity.com.google.protobuf.InvalidProtocolBufferException.invalidEndTag()
            throw r2
        L79:
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.connectivity.com.google.protobuf.MessageSetSchema.parseMessageSetItemOrUnknownField(android.net.connectivity.com.google.protobuf.Reader, android.net.connectivity.com.google.protobuf.ExtensionRegistryLite, android.net.connectivity.com.google.protobuf.ExtensionSchema, android.net.connectivity.com.google.protobuf.FieldSet, android.net.connectivity.com.google.protobuf.UnknownFieldSchema, java.lang.Object):boolean");
    }

    @Override // android.net.connectivity.com.google.protobuf.Schema
    public final boolean isInitialized(T message) {
        FieldSet<?> extensions = this.extensionSchema.getExtensions(message);
        return extensions.isInitialized();
    }

    @Override // android.net.connectivity.com.google.protobuf.Schema
    public int getSerializedSize(T message) {
        int size = 0 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, message);
        if (this.hasExtensions) {
            return size + this.extensionSchema.getExtensions(message).getMessageSetSerializedSize();
        }
        return size;
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(UnknownFieldSchema<UT, UB> schema, T message) {
        UT unknowns = schema.getFromMessage(message);
        return schema.getSerializedSizeAsMessageSet(unknowns);
    }
}
