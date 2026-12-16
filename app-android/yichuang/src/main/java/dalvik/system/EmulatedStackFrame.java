package dalvik.system;

import dalvik.bytecode.Opcodes;
import java.lang.invoke.MethodType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import sun.invoke.util.Wrapper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class EmulatedStackFrame {
    private final Object[] references;
    private final byte[] stackFrame;
    private final MethodType type;

    private EmulatedStackFrame(MethodType type, Object[] references, byte[] stackFrame) {
        this.type = type;
        this.references = references;
        this.stackFrame = stackFrame;
    }

    public final MethodType getMethodType() {
        return this.type;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static final class Range {
        private static Range EMPTY_RANGE = new Range(0, 0, 0, 0);
        public final int numBytes;
        public final int numReferences;
        public final int referencesStart;
        public final int stackFrameStart;

        private Range(int referencesStart, int numReferences, int stackFrameStart, int numBytes) {
            this.referencesStart = referencesStart;
            this.numReferences = numReferences;
            this.stackFrameStart = stackFrameStart;
            this.numBytes = numBytes;
        }

        public static Range all(MethodType frameType) {
            return of(frameType, 0, frameType.parameterCount());
        }

        public static Range of(MethodType frameType, int startArg, int endArg) {
            if (startArg >= endArg) {
                return EMPTY_RANGE;
            }
            int referencesStart = 0;
            int numReferences = 0;
            int stackFrameStart = 0;
            int numBytes = 0;
            Class<?>[] ptypes = frameType.ptypes();
            for (int i = 0; i < startArg; i++) {
                Class<?> cl = ptypes[i];
                if (!cl.isPrimitive()) {
                    referencesStart++;
                } else {
                    stackFrameStart += EmulatedStackFrame.getSize(cl);
                }
            }
            for (int i2 = startArg; i2 < endArg; i2++) {
                Class<?> cl2 = ptypes[i2];
                if (!cl2.isPrimitive()) {
                    numReferences++;
                } else {
                    numBytes += EmulatedStackFrame.getSize(cl2);
                }
            }
            return new Range(referencesStart, numReferences, stackFrameStart, numBytes);
        }

        public static Range from(MethodType frameType, int startArg) {
            return of(frameType, startArg, frameType.parameterCount());
        }
    }

    public static EmulatedStackFrame create(MethodType frameType) {
        int numRefs = 0;
        int frameSize = 0;
        for (Class<?> ptype : frameType.ptypes()) {
            if (!ptype.isPrimitive()) {
                numRefs++;
            } else {
                frameSize += getSize(ptype);
            }
        }
        Class<?> rtype = frameType.rtype();
        if (!rtype.isPrimitive()) {
            numRefs++;
        } else {
            frameSize += getSize(rtype);
        }
        return new EmulatedStackFrame(frameType, new Object[numRefs], new byte[frameSize]);
    }

    int getReferenceIndex(int parameterIndex) {
        Class[] ptypes = this.type.ptypes();
        int refIndex = 0;
        for (int i = 0; i < parameterIndex; i++) {
            if (!ptypes[i].isPrimitive()) {
                refIndex++;
            }
        }
        return refIndex;
    }

    public void setReference(int idx, Object reference) {
        Class<?>[] ptypes = this.type.ptypes();
        if (idx < 0 || idx >= ptypes.length) {
            throw new IllegalArgumentException("Invalid index: " + idx);
        }
        if (reference != null && !ptypes[idx].isInstance(reference)) {
            throw new IllegalStateException("reference is not of type: " + this.type.ptypes()[idx]);
        }
        int referenceIndex = getReferenceIndex(idx);
        this.references[referenceIndex] = reference;
    }

    public <T> T getReference(int i, Class<T> cls) {
        if (cls != this.type.ptypes()[i]) {
            throw new IllegalArgumentException("Argument: " + i + " is of type " + this.type.ptypes()[i] + " expected " + cls + "");
        }
        return (T) this.references[getReferenceIndex(i)];
    }

    public void copyRangeTo(EmulatedStackFrame other, Range fromRange, int referencesStart, int primitivesStart) {
        if (fromRange.numReferences > 0) {
            System.arraycopy(this.references, fromRange.referencesStart, other.references, referencesStart, fromRange.numReferences);
        }
        if (fromRange.numBytes > 0) {
            System.arraycopy(this.stackFrame, fromRange.stackFrameStart, other.stackFrame, primitivesStart, fromRange.numBytes);
        }
    }

    public void copyReturnValueTo(EmulatedStackFrame other) {
        Class<?> returnType = this.type.returnType();
        if (!returnType.isPrimitive()) {
            other.references[other.references.length - 1] = this.references[this.references.length - 1];
        } else if (!is64BitPrimitive(returnType)) {
            System.arraycopy(this.stackFrame, this.stackFrame.length - 4, other.stackFrame, other.stackFrame.length - 4, 4);
        } else {
            System.arraycopy(this.stackFrame, this.stackFrame.length - 8, other.stackFrame, other.stackFrame.length - 8, 8);
        }
    }

    public void setReturnValueTo(Object reference) {
        Class<?> returnType = this.type.returnType();
        if (returnType.isPrimitive()) {
            throw new IllegalStateException("return type is not a reference type: " + returnType);
        }
        if (reference != null && !returnType.isInstance(reference)) {
            throw new IllegalArgumentException("reference is not of type " + returnType);
        }
        this.references[this.references.length - 1] = reference;
    }

    private static boolean is64BitPrimitive(Class<?> type) {
        return type == Double.TYPE || type == Long.TYPE;
    }

    public static int getSize(Class<?> type) {
        if (!type.isPrimitive()) {
            throw new IllegalArgumentException("type.isPrimitive() == false: " + type);
        }
        if (is64BitPrimitive(type)) {
            return 8;
        }
        return 4;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class StackFrameAccessor {
        private static final int RETURN_VALUE_IDX = -2;
        protected EmulatedStackFrame frame;
        protected int referencesOffset = 0;
        protected int argumentIdx = 0;
        protected ByteBuffer frameBuf = null;
        private int numArgs = 0;

        protected StackFrameAccessor() {
        }

        public StackFrameAccessor attach(EmulatedStackFrame stackFrame) {
            return attach(stackFrame, 0, 0, 0);
        }

        public StackFrameAccessor attach(EmulatedStackFrame stackFrame, int argumentIdx, int referencesOffset, int frameOffset) {
            if (this.frame != stackFrame) {
                this.frame = stackFrame;
                this.frameBuf = ByteBuffer.wrap(this.frame.stackFrame).order(ByteOrder.LITTLE_ENDIAN);
                this.numArgs = this.frame.type.ptypes().length;
            }
            this.frameBuf.position(frameOffset);
            this.referencesOffset = referencesOffset;
            this.argumentIdx = argumentIdx;
            return this;
        }

        private Class<?> getCurrentArgumentType() {
            if (this.argumentIdx >= this.numArgs || this.argumentIdx == -1) {
                throw new IllegalArgumentException("Invalid argument index: " + this.argumentIdx);
            }
            return this.argumentIdx == RETURN_VALUE_IDX ? this.frame.type.rtype() : this.frame.type.ptypes()[this.argumentIdx];
        }

        private static void checkAssignable(Class<?> expectedType, Class<?> actualType) {
            if (!expectedType.isAssignableFrom(actualType)) {
                throw new IllegalArgumentException("Incorrect type: " + actualType + ", expected: " + expectedType);
            }
        }

        protected void checkWriteType(Class<?> type) {
            checkAssignable(getCurrentArgumentType(), type);
        }

        protected void checkReadType(Class<?> expectedType) {
            checkAssignable(expectedType, getCurrentArgumentType());
        }

        public void makeReturnValueAccessor() {
            Class<?> rtype = this.frame.type.rtype();
            this.argumentIdx = RETURN_VALUE_IDX;
            if (rtype.isPrimitive()) {
                this.frameBuf.position(this.frameBuf.capacity() - EmulatedStackFrame.getSize(rtype));
            } else {
                this.referencesOffset = this.frame.references.length - 1;
            }
        }

        public static void copyNext(StackFrameReader reader, StackFrameWriter writer, Class<?> type) {
            switch (Wrapper.basicTypeChar(type)) {
                case 'B':
                    writer.putNextByte(reader.nextByte());
                    return;
                case 'C':
                    writer.putNextChar(reader.nextChar());
                    return;
                case Opcodes.OP_AGET /* 68 */:
                    writer.putNextDouble(reader.nextDouble());
                    return;
                case Opcodes.OP_AGET_OBJECT /* 70 */:
                    writer.putNextFloat(reader.nextFloat());
                    return;
                case Opcodes.OP_AGET_CHAR /* 73 */:
                    writer.putNextInt(reader.nextInt());
                    return;
                case Opcodes.OP_AGET_SHORT /* 74 */:
                    writer.putNextLong(reader.nextLong());
                    return;
                case Opcodes.OP_APUT_WIDE /* 76 */:
                    writer.putNextReference(reader.nextReference(type), type);
                    return;
                case Opcodes.OP_IGET_WIDE /* 83 */:
                    writer.putNextShort(reader.nextShort());
                    return;
                case Opcodes.OP_IPUT_WIDE /* 90 */:
                    writer.putNextBoolean(reader.nextBoolean());
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class StackFrameWriter extends StackFrameAccessor {
        public void putNextByte(byte value) {
            checkWriteType(Byte.TYPE);
            this.argumentIdx++;
            this.frameBuf.putInt(value);
        }

        public void putNextInt(int value) {
            checkWriteType(Integer.TYPE);
            this.argumentIdx++;
            this.frameBuf.putInt(value);
        }

        public void putNextLong(long value) {
            checkWriteType(Long.TYPE);
            this.argumentIdx++;
            this.frameBuf.putLong(value);
        }

        public void putNextChar(char value) {
            checkWriteType(Character.TYPE);
            this.argumentIdx++;
            this.frameBuf.putInt(value);
        }

        public void putNextBoolean(boolean z) {
            checkWriteType(Boolean.TYPE);
            this.argumentIdx++;
            this.frameBuf.putInt(z ? 1 : 0);
        }

        public void putNextShort(short value) {
            checkWriteType(Short.TYPE);
            this.argumentIdx++;
            this.frameBuf.putInt(value);
        }

        public void putNextFloat(float value) {
            checkWriteType(Float.TYPE);
            this.argumentIdx++;
            this.frameBuf.putFloat(value);
        }

        public void putNextDouble(double value) {
            checkWriteType(Double.TYPE);
            this.argumentIdx++;
            this.frameBuf.putDouble(value);
        }

        public void putNextReference(Object value, Class<?> expectedType) {
            checkWriteType(expectedType);
            this.argumentIdx++;
            Object[] objArr = this.frame.references;
            int i = this.referencesOffset;
            this.referencesOffset = i + 1;
            objArr[i] = value;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class StackFrameReader extends StackFrameAccessor {
        public byte nextByte() {
            checkReadType(Byte.TYPE);
            this.argumentIdx++;
            return (byte) this.frameBuf.getInt();
        }

        public int nextInt() {
            checkReadType(Integer.TYPE);
            this.argumentIdx++;
            return this.frameBuf.getInt();
        }

        public long nextLong() {
            checkReadType(Long.TYPE);
            this.argumentIdx++;
            return this.frameBuf.getLong();
        }

        public char nextChar() {
            checkReadType(Character.TYPE);
            this.argumentIdx++;
            return (char) this.frameBuf.getInt();
        }

        public boolean nextBoolean() {
            checkReadType(Boolean.TYPE);
            this.argumentIdx++;
            return this.frameBuf.getInt() != 0;
        }

        public short nextShort() {
            checkReadType(Short.TYPE);
            this.argumentIdx++;
            return (short) this.frameBuf.getInt();
        }

        public float nextFloat() {
            checkReadType(Float.TYPE);
            this.argumentIdx++;
            return this.frameBuf.getFloat();
        }

        public double nextDouble() {
            checkReadType(Double.TYPE);
            this.argumentIdx++;
            return this.frameBuf.getDouble();
        }

        public <T> T nextReference(Class<T> cls) {
            checkReadType(cls);
            this.argumentIdx++;
            Object[] objArr = this.frame.references;
            int i = this.referencesOffset;
            this.referencesOffset = i + 1;
            return (T) objArr[i];
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class RandomOrderStackFrameReader extends StackFrameReader {
        int[] frameOffsets;
        int[] referencesOffsets;

        private void buildTables(MethodType methodType) {
            Class<?>[] ptypes = methodType.parameterArray();
            this.frameOffsets = new int[ptypes.length];
            this.referencesOffsets = new int[ptypes.length];
            int frameOffset = 0;
            int referenceOffset = 0;
            for (int i = 0; i < ptypes.length; i++) {
                this.frameOffsets[i] = frameOffset;
                this.referencesOffsets[i] = referenceOffset;
                Class<?> ptype = ptypes[i];
                if (ptype.isPrimitive()) {
                    frameOffset += EmulatedStackFrame.getSize(ptype);
                } else {
                    referenceOffset++;
                }
            }
        }

        @Override // dalvik.system.EmulatedStackFrame.StackFrameAccessor
        public StackFrameAccessor attach(EmulatedStackFrame stackFrame, int argumentIdx, int referencesOffset, int frameOffset) {
            super.attach(stackFrame, argumentIdx, referencesOffset, frameOffset);
            buildTables(stackFrame.getMethodType());
            return this;
        }

        public RandomOrderStackFrameReader moveTo(int argumentIndex) {
            this.referencesOffset = this.referencesOffsets[argumentIndex];
            this.frameBuf.position(this.frameOffsets[argumentIndex]);
            this.argumentIdx = argumentIndex;
            return this;
        }
    }
}
