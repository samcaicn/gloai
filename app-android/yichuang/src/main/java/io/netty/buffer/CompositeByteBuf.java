package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.RecyclableArrayList;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.zip.ZipUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class CompositeByteBuf extends AbstractReferenceCountedByteBuf implements Iterable<ByteBuf> {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    private final ByteBufAllocator alloc;
    private int componentCount;
    private Component[] components;
    private final boolean direct;
    private boolean freed;
    private Component lastAccessed;
    private final int maxNumComponents;
    private static final ByteBuffer EMPTY_NIO_BUFFER = Unpooled.EMPTY_BUFFER.nioBuffer();
    private static final Iterator<ByteBuf> EMPTY_ITERATOR = Collections.emptyList().iterator2();
    public static final ByteWrapper<byte[]> BYTE_ARRAY_WRAPPER = new ByteWrapper<byte[]>() { // from class: io.netty.buffer.CompositeByteBuf.1
        @Override // io.netty.buffer.CompositeByteBuf.ByteWrapper
        public boolean isEmpty(byte[] bArr) {
            return bArr.length == 0;
        }

        @Override // io.netty.buffer.CompositeByteBuf.ByteWrapper
        public ByteBuf wrap(byte[] bArr) {
            return Unpooled.wrappedBuffer(bArr);
        }
    };
    public static final ByteWrapper<ByteBuffer> BYTE_BUFFER_WRAPPER = new ByteWrapper<ByteBuffer>() { // from class: io.netty.buffer.CompositeByteBuf.2
        @Override // io.netty.buffer.CompositeByteBuf.ByteWrapper
        public boolean isEmpty(ByteBuffer byteBuffer) {
            return !byteBuffer.hasRemaining();
        }

        @Override // io.netty.buffer.CompositeByteBuf.ByteWrapper
        public ByteBuf wrap(ByteBuffer byteBuffer) {
            return Unpooled.wrappedBuffer(byteBuffer);
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface ByteWrapper<T> {
        boolean isEmpty(T t2);

        ByteBuf wrap(T t2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class Component {
        public int adjustment;
        public final ByteBuf buf;
        public int endOffset;
        public int offset;
        private ByteBuf slice;

        public Component(ByteBuf byteBuf, int i2, int i3, int i4, ByteBuf byteBuf2) {
            this.buf = byteBuf;
            this.offset = i3;
            this.endOffset = i4 + i3;
            this.adjustment = i2 - i3;
            this.slice = byteBuf2;
        }

        public ByteBuf duplicate() {
            return this.buf.duplicate().setIndex(idx(this.offset), idx(this.endOffset));
        }

        public void freeIfNecessary() {
            ByteBuf byteBuf = this.slice;
            if (byteBuf != null) {
                byteBuf.release();
            } else {
                this.buf.release();
            }
            this.slice = null;
        }

        public int idx(int i2) {
            return i2 + this.adjustment;
        }

        public int length() {
            return this.endOffset - this.offset;
        }

        public void reposition(int i2) {
            int i3 = i2 - this.offset;
            this.endOffset += i3;
            this.adjustment -= i3;
            this.offset = i2;
        }

        public ByteBuf slice() {
            ByteBuf byteBuf = this.slice;
            if (byteBuf != null) {
                return byteBuf;
            }
            ByteBuf slice = this.buf.slice(idx(this.offset), length());
            this.slice = slice;
            return slice;
        }

        public void transferTo(ByteBuf byteBuf) {
            byteBuf.writeBytes(this.buf, idx(this.offset), length());
            freeIfNecessary();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class CompositeByteBufIterator implements Iterator<ByteBuf> {
        private int index;
        private final int size;

        private CompositeByteBufIterator() {
            this.size = CompositeByteBuf.this.numComponents();
        }

        @Override // java.util.Iterator
        /* renamed from: hasNext */
        public boolean getHasNext() {
            return this.size > this.index;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public ByteBuf next() {
            if (this.size != CompositeByteBuf.this.numComponents()) {
                throw new ConcurrentModificationException();
            }
            if (!getHasNext()) {
                throw new NoSuchElementException();
            }
            try {
                Component[] componentArr = CompositeByteBuf.this.components;
                int i2 = this.index;
                this.index = i2 + 1;
                return componentArr[i2].slice();
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-Only");
        }
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator) {
        super(Integer.MAX_VALUE);
        this.alloc = byteBufAllocator;
        this.direct = false;
        this.maxNumComponents = 0;
        this.components = null;
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i2) {
        this(byteBufAllocator, z, i2, 0);
    }

    private CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i2, int i3) {
        super(Integer.MAX_VALUE);
        Objects.requireNonNull(byteBufAllocator, "alloc");
        if (i2 >= 2) {
            this.alloc = byteBufAllocator;
            this.direct = z;
            this.maxNumComponents = i2;
            this.components = newCompArray(i3, i2);
            return;
        }
        throw new IllegalArgumentException("maxNumComponents: " + i2 + " (expected: >= 2)");
    }

    public <T> CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i2, ByteWrapper<T> byteWrapper, T[] tArr, int i3) {
        this(byteBufAllocator, z, i2, tArr.length - i3);
        addComponents0(false, 0, byteWrapper, tArr, i3);
        consolidateIfNeeded();
        setIndex(0, capacity());
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i2, Iterable<ByteBuf> iterable) {
        this(byteBufAllocator, z, i2, iterable instanceof Collection ? ((Collection) iterable).size() : 0);
        addComponents0(false, 0, iterable);
        consolidateIfNeeded();
        setIndex(0, capacity());
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i2, ByteBuf... byteBufArr) {
        this(byteBufAllocator, z, i2, byteBufArr, 0);
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i2, ByteBuf[] byteBufArr, int i3) {
        this(byteBufAllocator, z, i2, byteBufArr.length - i3);
        addComponents0(false, 0, byteBufArr, i3);
        consolidateIfNeeded();
        setIndex0(0, capacity());
    }

    private void addComp(int i2, Component component) {
        shiftComps(i2, 1);
        this.components[i2] = component;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002d A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #1 {all -> 0x001b, blocks: (B:18:0x0012, B:20:0x0017, B:8:0x002d, B:6:0x0020), top: B:17:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int addComponent0(boolean r6, int r7, io.netty.buffer.ByteBuf r8) {
        /*
            r5 = this;
            r0 = 0
            r1 = 1
            r5.checkComponentIndex(r7)     // Catch: java.lang.Throwable -> L36
            io.netty.buffer.CompositeByteBuf$Component r2 = r5.newComponent(r8, r0)     // Catch: java.lang.Throwable -> L36
            int r3 = r2.length()     // Catch: java.lang.Throwable -> L36
            r5.addComp(r7, r2)     // Catch: java.lang.Throwable -> L36
            if (r3 <= 0) goto L1e
            int r0 = r5.componentCount     // Catch: java.lang.Throwable -> L1b
            int r0 = r0 - r1
            if (r7 >= r0) goto L1e
            r5.updateComponentOffsets(r7)     // Catch: java.lang.Throwable -> L1b
            goto L2b
        L1b:
            r6 = move-exception
            r0 = 1
            goto L37
        L1e:
            if (r7 <= 0) goto L2b
            io.netty.buffer.CompositeByteBuf$Component[] r0 = r5.components     // Catch: java.lang.Throwable -> L1b
            int r4 = r7 + (-1)
            r0 = r0[r4]     // Catch: java.lang.Throwable -> L1b
            int r0 = r0.endOffset     // Catch: java.lang.Throwable -> L1b
            r2.reposition(r0)     // Catch: java.lang.Throwable -> L1b
        L2b:
            if (r6 == 0) goto L35
            int r6 = r5.writerIndex()     // Catch: java.lang.Throwable -> L1b
            int r6 = r6 + r3
            r5.writerIndex(r6)     // Catch: java.lang.Throwable -> L1b
        L35:
            return r7
        L36:
            r6 = move-exception
        L37:
            if (r0 != 0) goto L3c
            r8.release()
        L3c:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.addComponent0(boolean, int, io.netty.buffer.ByteBuf):int");
    }

    private <T> int addComponents0(boolean z, int i2, ByteWrapper<T> byteWrapper, T[] tArr, int i3) {
        int i4;
        ObjectUtil.checkNotNull(tArr, "buffers");
        checkComponentIndex(i2);
        int length = tArr.length;
        while (i3 < length) {
            T t2 = tArr[i3];
            if (t2 == null) {
                break;
            }
            if (!byteWrapper.isEmpty(t2) && (i2 = addComponent0(z, i2, byteWrapper.wrap(t2)) + 1) > (i4 = this.componentCount)) {
                i2 = i4;
            }
            i3++;
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int addComponents0(boolean z, int i2, Iterable<ByteBuf> iterable) {
        ByteBuf byteBuf;
        if (iterable instanceof ByteBuf) {
            return addComponent0(z, i2, (ByteBuf) iterable);
        }
        ObjectUtil.checkNotNull(iterable, "buffers");
        Iterator iterator2 = iterable.iterator2();
        try {
            checkComponentIndex(i2);
            while (iterator2.getHasNext() && (byteBuf = (ByteBuf) iterator2.next()) != null) {
                i2 = Math.min(addComponent0(z, i2, byteBuf) + 1, this.componentCount);
            }
            return i2;
        } finally {
            while (iterator2.getHasNext()) {
                ReferenceCountUtil.safeRelease(iterator2.next());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int addComponents0(boolean r7, int r8, io.netty.buffer.ByteBuf[] r9, int r10) {
        /*
            r6 = this;
            int r0 = r9.length
            int r1 = r0 - r10
            r2 = 2147483647(0x7fffffff, float:NaN)
            r6.checkComponentIndex(r8)     // Catch: java.lang.Throwable -> L6c
            r6.shiftComps(r8, r1)     // Catch: java.lang.Throwable -> L6c
            if (r8 <= 0) goto L1a
            io.netty.buffer.CompositeByteBuf$Component[] r2 = r6.components     // Catch: java.lang.Throwable -> L17
            int r3 = r8 + (-1)
            r2 = r2[r3]     // Catch: java.lang.Throwable -> L17
            int r2 = r2.endOffset     // Catch: java.lang.Throwable -> L17
            goto L1b
        L17:
            r2 = move-exception
            r3 = r8
            goto L71
        L1a:
            r2 = 0
        L1b:
            r3 = r2
            r2 = r8
        L1d:
            if (r10 >= r0) goto L37
            r4 = r9[r10]     // Catch: java.lang.Throwable -> L32
            if (r4 == 0) goto L37
            io.netty.buffer.CompositeByteBuf$Component r3 = r6.newComponent(r4, r3)     // Catch: java.lang.Throwable -> L32
            io.netty.buffer.CompositeByteBuf$Component[] r4 = r6.components     // Catch: java.lang.Throwable -> L32
            r4[r2] = r3     // Catch: java.lang.Throwable -> L32
            int r3 = r3.endOffset     // Catch: java.lang.Throwable -> L32
            int r10 = r10 + 1
            int r2 = r2 + 1
            goto L1d
        L32:
            r3 = move-exception
            r5 = r3
            r3 = r2
            r2 = r5
            goto L71
        L37:
            int r3 = r6.componentCount
            if (r2 >= r3) goto L4e
            int r1 = r1 + r8
            if (r2 >= r1) goto L4b
            r6.removeCompRange(r2, r1)
        L41:
            if (r10 >= r0) goto L4b
            r1 = r9[r10]
            io.netty.util.ReferenceCountUtil.safeRelease(r1)
            int r10 = r10 + 1
            goto L41
        L4b:
            r6.updateComponentOffsets(r2)
        L4e:
            if (r7 == 0) goto L6b
            if (r2 <= r8) goto L6b
            int r7 = r6.componentCount
            if (r2 > r7) goto L6b
            int r7 = r6.writerIndex()
            io.netty.buffer.CompositeByteBuf$Component[] r9 = r6.components
            int r10 = r2 + (-1)
            r10 = r9[r10]
            int r10 = r10.endOffset
            int r7 = r7 + r10
            r8 = r9[r8]
            int r8 = r8.offset
            int r7 = r7 - r8
            r6.writerIndex(r7)
        L6b:
            return r2
        L6c:
            r3 = move-exception
            r2 = r3
            r3 = 2147483647(0x7fffffff, float:NaN)
        L71:
            int r4 = r6.componentCount
            if (r3 >= r4) goto L88
            int r1 = r1 + r8
            if (r3 >= r1) goto L85
            r6.removeCompRange(r3, r1)
        L7b:
            if (r10 >= r0) goto L85
            r1 = r9[r10]
            io.netty.util.ReferenceCountUtil.safeRelease(r1)
            int r10 = r10 + 1
            goto L7b
        L85:
            r6.updateComponentOffsets(r3)
        L88:
            if (r7 == 0) goto La5
            if (r3 <= r8) goto La5
            int r7 = r6.componentCount
            if (r3 > r7) goto La5
            int r7 = r6.writerIndex()
            io.netty.buffer.CompositeByteBuf$Component[] r9 = r6.components
            int r3 = r3 + (-1)
            r10 = r9[r3]
            int r10 = r10.endOffset
            int r7 = r7 + r10
            r8 = r9[r8]
            int r8 = r8.offset
            int r7 = r7 - r8
            r6.writerIndex(r7)
        La5:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.addComponents0(boolean, int, io.netty.buffer.ByteBuf[], int):int");
    }

    private ByteBuf allocBuffer(int i2) {
        return this.direct ? alloc().directBuffer(i2) : alloc().heapBuffer(i2);
    }

    private void checkComponentIndex(int i2) {
        ensureAccessible();
        if (i2 < 0 || i2 > this.componentCount) {
            throw new IndexOutOfBoundsException(String.format("cIndex: %d (expected: >= 0 && <= numComponents(%d))", Integer.valueOf(i2), Integer.valueOf(this.componentCount)));
        }
    }

    private void checkComponentIndex(int i2, int i3) {
        ensureAccessible();
        if (i2 < 0 || i2 + i3 > this.componentCount) {
            throw new IndexOutOfBoundsException(String.format("cIndex: %d, numComponents: %d (expected: cIndex >= 0 && cIndex + numComponents <= totalNumComponents(%d))", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(this.componentCount)));
        }
    }

    private void clearComps() {
        removeCompRange(0, this.componentCount);
    }

    private void consolidateIfNeeded() {
        int i2 = this.componentCount;
        if (i2 > this.maxNumComponents) {
            int i3 = this.components[i2 - 1].endOffset;
            ByteBuf allocBuffer = allocBuffer(i3);
            this.lastAccessed = null;
            for (int i4 = 0; i4 < i2; i4++) {
                this.components[i4].transferTo(allocBuffer);
            }
            this.components[0] = new Component(allocBuffer, 0, 0, i3, allocBuffer);
            removeCompRange(1, i2);
        }
    }

    private void copyTo(int i2, int i3, int i4, ByteBuf byteBuf) {
        int i5 = 0;
        while (i3 > 0) {
            Component component = this.components[i4];
            int min = Math.min(i3, component.endOffset - i2);
            component.buf.getBytes(component.idx(i2), byteBuf, i5, min);
            i2 += min;
            i5 += min;
            i3 -= min;
            i4++;
        }
        byteBuf.writerIndex(byteBuf.capacity());
    }

    private Component findComponent(int i2) {
        Component component = this.lastAccessed;
        if (component == null || i2 < component.offset || i2 >= component.endOffset) {
            checkIndex(i2);
            return findIt(i2);
        }
        ensureAccessible();
        return component;
    }

    private Component findComponent0(int i2) {
        Component component = this.lastAccessed;
        return (component == null || i2 < component.offset || i2 >= component.endOffset) ? findIt(i2) : component;
    }

    private Component findIt(int i2) {
        int i3 = this.componentCount;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            Component component = this.components[i5];
            if (i2 >= component.endOffset) {
                i4 = i5 + 1;
            } else {
                if (i2 >= component.offset) {
                    this.lastAccessed = component;
                    return component;
                }
                i3 = i5 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    private static Component[] newCompArray(int i2, int i3) {
        return new Component[Math.max(i2, Math.min(16, i3))];
    }

    private Component newComponent(ByteBuf byteBuf, int i2) {
        int i3;
        ByteBuf byteBuf2;
        int i4;
        ByteBuf unwrap;
        if (AbstractByteBuf.checkAccessible && byteBuf.refCnt() == 0) {
            throw new IllegalReferenceCountException(0);
        }
        int readerIndex = byteBuf.readerIndex();
        int readableBytes = byteBuf.readableBytes();
        if (byteBuf instanceof AbstractUnpooledSlicedByteBuf) {
            i4 = readerIndex + ((AbstractUnpooledSlicedByteBuf) byteBuf).idx(0);
            unwrap = byteBuf.unwrap();
        } else {
            if (!(byteBuf instanceof PooledSlicedByteBuf)) {
                i3 = readerIndex;
                byteBuf2 = null;
                return new Component(byteBuf.order(ByteOrder.BIG_ENDIAN), i3, i2, readableBytes, byteBuf2);
            }
            i4 = readerIndex + ((PooledSlicedByteBuf) byteBuf).adjustment;
            unwrap = byteBuf.unwrap();
        }
        byteBuf2 = byteBuf;
        i3 = i4;
        byteBuf = unwrap;
        return new Component(byteBuf.order(ByteOrder.BIG_ENDIAN), i3, i2, readableBytes, byteBuf2);
    }

    private void removeComp(int i2) {
        removeCompRange(i2, i2 + 1);
    }

    private void removeCompRange(int i2, int i3) {
        if (i2 >= i3) {
            return;
        }
        int i4 = this.componentCount;
        if (i3 < i4) {
            Component[] componentArr = this.components;
            System.arraycopy(componentArr, i3, componentArr, i2, i4 - i3);
        }
        int i5 = (i4 - i3) + i2;
        for (int i6 = i5; i6 < i4; i6++) {
            this.components[i6] = null;
        }
        this.componentCount = i5;
    }

    private void shiftComps(int i2, int i3) {
        Component[] componentArr;
        int i4 = this.componentCount;
        int i5 = i4 + i3;
        Component[] componentArr2 = this.components;
        if (i5 > componentArr2.length) {
            int max = Math.max((i4 >> 1) + i4, i5);
            if (i2 == i4) {
                componentArr = (Component[]) Arrays.copyOf(this.components, max, Component[].class);
            } else {
                Component[] componentArr3 = new Component[max];
                if (i2 > 0) {
                    System.arraycopy(this.components, 0, componentArr3, 0, i2);
                }
                if (i2 < i4) {
                    System.arraycopy(this.components, i2, componentArr3, i3 + i2, i4 - i2);
                }
                componentArr = componentArr3;
            }
            this.components = componentArr;
        } else if (i2 < i4) {
            System.arraycopy(componentArr2, i2, componentArr2, i3 + i2, i4 - i2);
        }
        this.componentCount = i5;
    }

    private int toComponentIndex0(int i2) {
        int i3 = this.componentCount;
        int i4 = 0;
        if (i2 == 0) {
            for (int i5 = 0; i5 < i3; i5++) {
                if (this.components[i5].endOffset > 0) {
                    return i5;
                }
            }
        }
        while (i4 <= i3) {
            int i6 = (i4 + i3) >>> 1;
            Component component = this.components[i6];
            if (i2 >= component.endOffset) {
                i4 = i6 + 1;
            } else {
                if (i2 >= component.offset) {
                    return i6;
                }
                i3 = i6 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    private void updateComponentOffsets(int i2) {
        int i3 = this.componentCount;
        if (i3 <= i2) {
            return;
        }
        int i4 = i2 > 0 ? this.components[i2].endOffset : 0;
        while (i2 < i3) {
            Component component = this.components[i2];
            component.reposition(i4);
            i4 = component.endOffset;
            i2++;
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public byte _getByte(int i2) {
        Component findComponent0 = findComponent0(i2);
        return findComponent0.buf.getByte(findComponent0.idx(i2));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getInt(int i2) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 4 <= findComponent0.endOffset) {
            return findComponent0.buf.getInt(findComponent0.idx(i2));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getShort(i2 + 2) & 65535) | ((_getShort(i2) & 65535) << 16);
        }
        return ((_getShort(i2 + 2) & 65535) << 16) | (_getShort(i2) & 65535);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getIntLE(int i2) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 4 <= findComponent0.endOffset) {
            return findComponent0.buf.getIntLE(findComponent0.idx(i2));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getShortLE(i2 + 2) & 65535) << 16) | (_getShortLE(i2) & 65535);
        }
        return (_getShortLE(i2 + 2) & 65535) | ((_getShortLE(i2) & 65535) << 16);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLong(int i2) {
        Component findComponent0 = findComponent0(i2);
        return i2 + 8 <= findComponent0.endOffset ? findComponent0.buf.getLong(findComponent0.idx(i2)) : order() == ByteOrder.BIG_ENDIAN ? ((_getInt(i2) & 4294967295L) << 32) | (_getInt(i2 + 4) & 4294967295L) : (_getInt(i2) & 4294967295L) | ((4294967295L & _getInt(i2 + 4)) << 32);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public long _getLongLE(int i2) {
        Component findComponent0 = findComponent0(i2);
        return i2 + 8 <= findComponent0.endOffset ? findComponent0.buf.getLongLE(findComponent0.idx(i2)) : order() == ByteOrder.BIG_ENDIAN ? (_getIntLE(i2) & 4294967295L) | ((4294967295L & _getIntLE(i2 + 4)) << 32) : ((_getIntLE(i2) & 4294967295L) << 32) | (_getIntLE(i2 + 4) & 4294967295L);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShort(int i2) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 2 <= findComponent0.endOffset) {
            return findComponent0.buf.getShort(findComponent0.idx(i2));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) ((_getByte(i2 + 1) & 255) | ((_getByte(i2) & 255) << 8));
        }
        return (short) (((_getByte(i2 + 1) & 255) << 8) | (_getByte(i2) & 255));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public short _getShortLE(int i2) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 2 <= findComponent0.endOffset) {
            return findComponent0.buf.getShortLE(findComponent0.idx(i2));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) (((_getByte(i2 + 1) & 255) << 8) | (_getByte(i2) & 255));
        }
        return (short) ((_getByte(i2 + 1) & 255) | ((_getByte(i2) & 255) << 8));
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMedium(int i2) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 3 <= findComponent0.endOffset) {
            return findComponent0.buf.getUnsignedMedium(findComponent0.idx(i2));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getByte(i2 + 2) & 255) | ((_getShort(i2) & 65535) << 8);
        }
        return ((_getByte(i2 + 2) & 255) << 16) | (_getShort(i2) & 65535);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int _getUnsignedMediumLE(int i2) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 3 <= findComponent0.endOffset) {
            return findComponent0.buf.getUnsignedMediumLE(findComponent0.idx(i2));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getByte(i2 + 2) & 255) << 16) | (_getShortLE(i2) & 65535);
        }
        return (_getByte(i2 + 2) & 255) | ((_getShortLE(i2) & 65535) << 8);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setByte(int i2, int i3) {
        Component findComponent0 = findComponent0(i2);
        findComponent0.buf.setByte(findComponent0.idx(i2), i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setInt(int i2, int i3) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 4 <= findComponent0.endOffset) {
            findComponent0.buf.setInt(findComponent0.idx(i2), i3);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShort(i2, (short) (i3 >>> 16));
            _setShort(i2 + 2, (short) i3);
        } else {
            _setShort(i2, (short) i3);
            _setShort(i2 + 2, (short) (i3 >>> 16));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setIntLE(int i2, int i3) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 4 <= findComponent0.endOffset) {
            findComponent0.buf.setIntLE(findComponent0.idx(i2), i3);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShortLE(i2, (short) i3);
            _setShortLE(i2 + 2, (short) (i3 >>> 16));
        } else {
            _setShortLE(i2, (short) (i3 >>> 16));
            _setShortLE(i2 + 2, (short) i3);
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLong(int i2, long j2) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 8 <= findComponent0.endOffset) {
            findComponent0.buf.setLong(findComponent0.idx(i2), j2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setInt(i2, (int) (j2 >>> 32));
            _setInt(i2 + 4, (int) j2);
        } else {
            _setInt(i2, (int) j2);
            _setInt(i2 + 4, (int) (j2 >>> 32));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setLongLE(int i2, long j2) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 8 <= findComponent0.endOffset) {
            findComponent0.buf.setLongLE(findComponent0.idx(i2), j2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setIntLE(i2, (int) j2);
            _setIntLE(i2 + 4, (int) (j2 >>> 32));
        } else {
            _setIntLE(i2, (int) (j2 >>> 32));
            _setIntLE(i2 + 4, (int) j2);
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMedium(int i2, int i3) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 3 <= findComponent0.endOffset) {
            findComponent0.buf.setMedium(findComponent0.idx(i2), i3);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShort(i2, (short) (i3 >> 8));
            _setByte(i2 + 2, (byte) i3);
        } else {
            _setShort(i2, (short) i3);
            _setByte(i2 + 2, (byte) (i3 >>> 16));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setMediumLE(int i2, int i3) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 3 <= findComponent0.endOffset) {
            findComponent0.buf.setMediumLE(findComponent0.idx(i2), i3);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShortLE(i2, (short) i3);
            _setByte(i2 + 2, (byte) (i3 >>> 16));
        } else {
            _setShortLE(i2, (short) (i3 >> 8));
            _setByte(i2 + 2, (byte) i3);
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShort(int i2, int i3) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 2 <= findComponent0.endOffset) {
            findComponent0.buf.setShort(findComponent0.idx(i2), i3);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setByte(i2, (byte) (i3 >>> 8));
            _setByte(i2 + 1, (byte) i3);
        } else {
            _setByte(i2, (byte) i3);
            _setByte(i2 + 1, (byte) (i3 >>> 8));
        }
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public void _setShortLE(int i2, int i3) {
        Component findComponent0 = findComponent0(i2);
        if (i2 + 2 <= findComponent0.endOffset) {
            findComponent0.buf.setShortLE(findComponent0.idx(i2), i3);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setByte(i2, (byte) i3);
            _setByte(i2 + 1, (byte) (i3 >>> 8));
        } else {
            _setByte(i2, (byte) (i3 >>> 8));
            _setByte(i2 + 1, (byte) i3);
        }
    }

    public CompositeByteBuf addComponent(int i2, ByteBuf byteBuf) {
        return addComponent(false, i2, byteBuf);
    }

    public CompositeByteBuf addComponent(ByteBuf byteBuf) {
        return addComponent(false, byteBuf);
    }

    public CompositeByteBuf addComponent(boolean z, int i2, ByteBuf byteBuf) {
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        addComponent0(z, i2, byteBuf);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponent(boolean z, ByteBuf byteBuf) {
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        addComponent0(z, this.componentCount, byteBuf);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(int i2, Iterable<ByteBuf> iterable) {
        addComponents0(false, i2, iterable);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(int i2, ByteBuf... byteBufArr) {
        ObjectUtil.checkNotNull(byteBufArr, "buffers");
        addComponents0(false, i2, byteBufArr, 0);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(Iterable<ByteBuf> iterable) {
        return addComponents(false, iterable);
    }

    public CompositeByteBuf addComponents(boolean z, Iterable<ByteBuf> iterable) {
        addComponents0(z, this.componentCount, iterable);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(boolean z, ByteBuf... byteBufArr) {
        ObjectUtil.checkNotNull(byteBufArr, "buffers");
        addComponents0(z, this.componentCount, byteBufArr, 0);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(ByteBuf... byteBufArr) {
        return addComponents(false, byteBufArr);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBufAllocator alloc() {
        return this.alloc;
    }

    @Override // io.netty.buffer.ByteBuf
    public byte[] array() {
        int i2 = this.componentCount;
        if (i2 == 0) {
            return EmptyArrays.EMPTY_BYTES;
        }
        if (i2 == 1) {
            return this.components[0].buf.array();
        }
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        int i2 = this.componentCount;
        if (i2 == 0) {
            return 0;
        }
        if (i2 != 1) {
            throw new UnsupportedOperationException();
        }
        Component component = this.components[0];
        return component.idx(component.buf.arrayOffset());
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        int i2 = this.componentCount;
        if (i2 > 0) {
            return this.components[i2 - 1].endOffset;
        }
        return 0;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf capacity(int i2) {
        checkNewCapacity(i2);
        int i3 = this.componentCount;
        int capacity = capacity();
        if (i2 > capacity) {
            int i4 = i2 - capacity;
            addComponent0(false, i3, allocBuffer(i4).setIndex(0, i4));
            if (this.componentCount >= this.maxNumComponents) {
                consolidateIfNeeded();
            }
        } else if (i2 < capacity) {
            int i5 = i3 - 1;
            int i6 = capacity - i2;
            while (true) {
                if (i5 < 0) {
                    break;
                }
                Component component = this.components[i5];
                int length = component.length();
                if (i6 < length) {
                    component.endOffset -= i6;
                    component.slice = null;
                    break;
                }
                component.freeIfNecessary();
                i6 -= length;
                i5--;
            }
            removeCompRange(i5 + 1, i3);
            if (readerIndex() > i2) {
                setIndex(i2, i2);
            } else if (writerIndex() > i2) {
                writerIndex(i2);
            }
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf clear() {
        super.clear();
        return this;
    }

    public ByteBuf component(int i2) {
        checkComponentIndex(i2);
        return this.components[i2].duplicate();
    }

    public ByteBuf componentAtOffset(int i2) {
        return findComponent(i2).duplicate();
    }

    public CompositeByteBuf consolidate() {
        ensureAccessible();
        int i2 = this.componentCount;
        if (i2 <= 1) {
            return this;
        }
        int i3 = this.components[i2 - 1].endOffset;
        ByteBuf allocBuffer = allocBuffer(i3);
        for (int i4 = 0; i4 < i2; i4++) {
            this.components[i4].transferTo(allocBuffer);
        }
        this.lastAccessed = null;
        this.components[0] = new Component(allocBuffer, 0, 0, i3, allocBuffer);
        removeCompRange(1, i2);
        return this;
    }

    public CompositeByteBuf consolidate(int i2, int i3) {
        checkComponentIndex(i2, i3);
        if (i3 <= 1) {
            return this;
        }
        int i4 = i3 + i2;
        Component[] componentArr = this.components;
        int i5 = componentArr[i4 - 1].endOffset - componentArr[i2].offset;
        ByteBuf allocBuffer = allocBuffer(i5);
        for (int i6 = i2; i6 < i4; i6++) {
            this.components[i6].transferTo(allocBuffer);
        }
        this.lastAccessed = null;
        removeCompRange(i2 + 1, i4);
        this.components[i2] = new Component(allocBuffer, 0, 0, i5, allocBuffer);
        updateComponentOffsets(i2);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i2, int i3) {
        checkIndex(i2, i3);
        ByteBuf allocBuffer = allocBuffer(i3);
        if (i3 != 0) {
            copyTo(i2, i3, toComponentIndex0(i2), allocBuffer);
        }
        return allocBuffer;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf
    public void deallocate() {
        if (this.freed) {
            return;
        }
        this.freed = true;
        int i2 = this.componentCount;
        for (int i3 = 0; i3 < i2; i3++) {
            this.components[i3].freeIfNecessary();
        }
    }

    public List<ByteBuf> decompose(int i2, int i3) {
        checkIndex(i2, i3);
        if (i3 == 0) {
            return Collections.emptyList();
        }
        int componentIndex0 = toComponentIndex0(i2);
        Component component = this.components[componentIndex0];
        ByteBuf slice = component.buf.slice(component.idx(i2), Math.min(component.endOffset - i2, i3));
        int readableBytes = i3 - slice.readableBytes();
        if (readableBytes == 0) {
            return Collections.singletonList(slice);
        }
        ArrayList arrayList = new ArrayList(this.componentCount - componentIndex0);
        arrayList.add(slice);
        do {
            componentIndex0++;
            Component component2 = this.components[componentIndex0];
            ByteBuf slice2 = component2.buf.slice(component2.idx(component2.offset), Math.min(component2.length(), readableBytes));
            readableBytes -= slice2.readableBytes();
            arrayList.add(slice2);
        } while (readableBytes > 0);
        return arrayList;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf discardReadBytes() {
        ensureAccessible();
        int readerIndex = readerIndex();
        if (readerIndex == 0) {
            return this;
        }
        int writerIndex = writerIndex();
        if (readerIndex == writerIndex && writerIndex == capacity()) {
            int i2 = this.componentCount;
            for (int i3 = 0; i3 < i2; i3++) {
                this.components[i3].freeIfNecessary();
            }
            this.lastAccessed = null;
            clearComps();
            setIndex(0, 0);
            adjustMarkers(readerIndex);
            return this;
        }
        int componentIndex0 = toComponentIndex0(readerIndex);
        for (int i4 = 0; i4 < componentIndex0; i4++) {
            Component component = this.components[i4];
            component.freeIfNecessary();
            if (this.lastAccessed == component) {
                this.lastAccessed = null;
            }
        }
        Component component2 = this.components[componentIndex0];
        int i5 = component2.endOffset;
        if (readerIndex == i5) {
            component2.freeIfNecessary();
            if (this.lastAccessed == component2) {
                this.lastAccessed = null;
            }
            componentIndex0++;
        } else {
            component2.offset = 0;
            component2.endOffset = i5 - readerIndex;
            component2.adjustment += readerIndex;
            component2.slice = null;
        }
        removeCompRange(0, componentIndex0);
        updateComponentOffsets(0);
        setIndex(0, writerIndex - readerIndex);
        adjustMarkers(readerIndex);
        return this;
    }

    public CompositeByteBuf discardReadComponents() {
        ensureAccessible();
        int readerIndex = readerIndex();
        if (readerIndex == 0) {
            return this;
        }
        int writerIndex = writerIndex();
        if (readerIndex == writerIndex && writerIndex == capacity()) {
            int i2 = this.componentCount;
            for (int i3 = 0; i3 < i2; i3++) {
                this.components[i3].freeIfNecessary();
            }
            this.lastAccessed = null;
            clearComps();
            setIndex(0, 0);
            adjustMarkers(readerIndex);
            return this;
        }
        int componentIndex0 = toComponentIndex0(readerIndex);
        for (int i4 = 0; i4 < componentIndex0; i4++) {
            this.components[i4].freeIfNecessary();
        }
        this.lastAccessed = null;
        removeCompRange(0, componentIndex0);
        int i5 = this.components[0].offset;
        updateComponentOffsets(0);
        setIndex(readerIndex - i5, writerIndex - i5);
        adjustMarkers(i5);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf discardSomeReadBytes() {
        return discardReadComponents();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf ensureWritable(int i2) {
        super.ensureWritable(i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int forEachByteAsc0(int i2, int i3, ByteProcessor byteProcessor) {
        if (i3 <= i2) {
            return -1;
        }
        int componentIndex0 = toComponentIndex0(i2);
        int i4 = i3 - i2;
        while (i4 > 0) {
            Component component = this.components[componentIndex0];
            if (component.offset != component.endOffset) {
                ByteBuf byteBuf = component.buf;
                int idx = component.idx(i2);
                int min = Math.min(i4, component.endOffset - i2);
                int forEachByteAsc0 = byteBuf instanceof AbstractByteBuf ? ((AbstractByteBuf) byteBuf).forEachByteAsc0(idx, idx + min, byteProcessor) : byteBuf.forEachByte(idx, min, byteProcessor);
                if (forEachByteAsc0 != -1) {
                    return forEachByteAsc0 - component.adjustment;
                }
                i2 += min;
                i4 -= min;
            }
            componentIndex0++;
        }
        return -1;
    }

    @Override // io.netty.buffer.AbstractByteBuf
    public int forEachByteDesc0(int i2, int i3, ByteProcessor byteProcessor) {
        if (i3 > i2) {
            return -1;
        }
        int componentIndex0 = toComponentIndex0(i2);
        int i4 = (i2 + 1) - i3;
        while (i4 > 0) {
            Component component = this.components[componentIndex0];
            if (component.offset != component.endOffset) {
                ByteBuf byteBuf = component.buf;
                int idx = component.idx(i4 + i3);
                int min = Math.min(i4, idx);
                int i5 = idx - min;
                int forEachByteDesc0 = byteBuf instanceof AbstractByteBuf ? ((AbstractByteBuf) byteBuf).forEachByteDesc0(idx - 1, i5, byteProcessor) : byteBuf.forEachByteDesc(i5, min, byteProcessor);
                if (forEachByteDesc0 != -1) {
                    return forEachByteDesc0 - component.adjustment;
                }
                i4 -= min;
            }
            componentIndex0--;
        }
        return -1;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public byte getByte(int i2) {
        Component findComponent = findComponent(i2);
        return findComponent.buf.getByte(findComponent.idx(i2));
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i2, FileChannel fileChannel, long j2, int i3) {
        if (nioBufferCount() == 1) {
            return fileChannel.write(internalNioBuffer(i2, i3), j2);
        }
        long j3 = 0;
        for (int i4 = 0; i4 < nioBuffers(i2, i3).length; i4++) {
            j3 += fileChannel.write(r7[i4], j2 + j3);
        }
        if (j3 > ZipUtils.UPPER_UNIXTIME_BOUND) {
            return Integer.MAX_VALUE;
        }
        return (int) j3;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i2, GatheringByteChannel gatheringByteChannel, int i3) {
        if (nioBufferCount() == 1) {
            return gatheringByteChannel.write(internalNioBuffer(i2, i3));
        }
        long write = gatheringByteChannel.write(nioBuffers(i2, i3));
        if (write > ZipUtils.UPPER_UNIXTIME_BOUND) {
            return Integer.MAX_VALUE;
        }
        return (int) write;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i2, ByteBuf byteBuf) {
        return getBytes(i2, byteBuf, byteBuf.writableBytes());
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i2, ByteBuf byteBuf, int i3) {
        getBytes(i2, byteBuf, byteBuf.writerIndex(), i3);
        byteBuf.writerIndex(byteBuf.writerIndex() + i3);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i2, ByteBuf byteBuf, int i3, int i4) {
        checkDstIndex(i2, i4, i3, byteBuf.capacity());
        if (i4 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i2);
        while (i4 > 0) {
            Component component = this.components[componentIndex0];
            int min = Math.min(i4, component.endOffset - i2);
            component.buf.getBytes(component.idx(i2), byteBuf, i3, min);
            i2 += min;
            i3 += min;
            i4 -= min;
            componentIndex0++;
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i2, OutputStream outputStream, int i3) {
        checkIndex(i2, i3);
        if (i3 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i2);
        while (i3 > 0) {
            Component component = this.components[componentIndex0];
            int min = Math.min(i3, component.endOffset - i2);
            component.buf.getBytes(component.idx(i2), outputStream, min);
            i2 += min;
            i3 -= min;
            componentIndex0++;
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i2, ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int remaining = byteBuffer.remaining();
        checkIndex(i2, remaining);
        if (remaining == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i2);
        while (remaining > 0) {
            try {
                Component component = this.components[componentIndex0];
                int min = Math.min(remaining, component.endOffset - i2);
                byteBuffer.limit(byteBuffer.position() + min);
                component.buf.getBytes(component.idx(i2), byteBuffer);
                i2 += min;
                remaining -= min;
                componentIndex0++;
            } finally {
                byteBuffer.limit(limit);
            }
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i2, byte[] bArr) {
        return getBytes(i2, bArr, 0, bArr.length);
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf getBytes(int i2, byte[] bArr, int i3, int i4) {
        checkDstIndex(i2, i4, i3, bArr.length);
        if (i4 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i2);
        while (i4 > 0) {
            Component component = this.components[componentIndex0];
            int min = Math.min(i4, component.endOffset - i2);
            component.buf.getBytes(component.idx(i2), bArr, i3, min);
            i2 += min;
            i3 += min;
            i4 -= min;
            componentIndex0++;
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasArray() {
        int i2 = this.componentCount;
        if (i2 == 0) {
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        return this.components[0].buf.hasArray();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        int i2 = this.componentCount;
        if (i2 == 0) {
            return Unpooled.EMPTY_BUFFER.hasMemoryAddress();
        }
        if (i2 != 1) {
            return false;
        }
        return this.components[0].buf.hasMemoryAddress();
    }

    public ByteBuf internalComponent(int i2) {
        checkComponentIndex(i2);
        return this.components[i2].slice();
    }

    public ByteBuf internalComponentAtOffset(int i2) {
        return findComponent(i2).slice();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer internalNioBuffer(int i2, int i3) {
        int i4 = this.componentCount;
        if (i4 == 0) {
            return EMPTY_NIO_BUFFER;
        }
        if (i4 != 1) {
            throw new UnsupportedOperationException();
        }
        Component component = this.components[0];
        return component.buf.internalNioBuffer(component.idx(i2), i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isDirect() {
        int i2 = this.componentCount;
        if (i2 == 0) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (!this.components[i3].buf.isDirect()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: iterator */
    public Iterator<ByteBuf> iterator2() {
        ensureAccessible();
        return this.componentCount == 0 ? EMPTY_ITERATOR : new CompositeByteBufIterator();
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf markReaderIndex() {
        super.markReaderIndex();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf markWriterIndex() {
        super.markWriterIndex();
        return this;
    }

    public int maxNumComponents() {
        return this.maxNumComponents;
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        int i2 = this.componentCount;
        if (i2 == 0) {
            return Unpooled.EMPTY_BUFFER.memoryAddress();
        }
        if (i2 != 1) {
            throw new UnsupportedOperationException();
        }
        return this.components[0].buf.memoryAddress() + r0.adjustment;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i2, int i3) {
        checkIndex(i2, i3);
        int i4 = this.componentCount;
        if (i4 == 0) {
            return EMPTY_NIO_BUFFER;
        }
        if (i4 == 1) {
            Component component = this.components[0];
            ByteBuf byteBuf = component.buf;
            if (byteBuf.nioBufferCount() == 1) {
                return byteBuf.nioBuffer(component.idx(i2), i3);
            }
        }
        ByteBuffer[] nioBuffers = nioBuffers(i2, i3);
        if (nioBuffers.length == 1) {
            return nioBuffers[0].duplicate();
        }
        ByteBuffer order = ByteBuffer.allocate(i3).order(order());
        for (ByteBuffer byteBuffer : nioBuffers) {
            order.put(byteBuffer);
        }
        order.flip();
        return order;
    }

    @Override // io.netty.buffer.ByteBuf
    public int nioBufferCount() {
        int i2 = this.componentCount;
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return this.components[0].buf.nioBufferCount();
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += this.components[i4].buf.nioBufferCount();
        }
        return i3;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers() {
        return nioBuffers(readerIndex(), readableBytes());
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i2, int i3) {
        checkIndex(i2, i3);
        if (i3 == 0) {
            return new ByteBuffer[]{EMPTY_NIO_BUFFER};
        }
        RecyclableArrayList newInstance = RecyclableArrayList.newInstance(this.componentCount);
        try {
            int componentIndex0 = toComponentIndex0(i2);
            while (i3 > 0) {
                Component component = this.components[componentIndex0];
                ByteBuf byteBuf = component.buf;
                int min = Math.min(i3, component.endOffset - i2);
                int nioBufferCount = byteBuf.nioBufferCount();
                if (nioBufferCount == 0) {
                    throw new UnsupportedOperationException();
                }
                if (nioBufferCount != 1) {
                    Collections.addAll(newInstance, byteBuf.nioBuffers(component.idx(i2), min));
                } else {
                    newInstance.add(byteBuf.nioBuffer(component.idx(i2), min));
                }
                i2 += min;
                i3 -= min;
                componentIndex0++;
            }
            return (ByteBuffer[]) newInstance.toArray(new ByteBuffer[0]);
        } finally {
            newInstance.recycle();
        }
    }

    public int numComponents() {
        return this.componentCount;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuf byteBuf) {
        super.readBytes(byteBuf, byteBuf.writableBytes());
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuf byteBuf, int i2) {
        super.readBytes(byteBuf, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuf byteBuf, int i2, int i3) {
        super.readBytes(byteBuf, i2, i3);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(OutputStream outputStream, int i2) {
        super.readBytes(outputStream, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(ByteBuffer byteBuffer) {
        super.readBytes(byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(byte[] bArr) {
        super.readBytes(bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readBytes(byte[] bArr, int i2, int i3) {
        super.readBytes(bArr, i2, i3);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf readerIndex(int i2) {
        super.readerIndex(i2);
        return this;
    }

    public CompositeByteBuf removeComponent(int i2) {
        checkComponentIndex(i2);
        Component component = this.components[i2];
        if (this.lastAccessed == component) {
            this.lastAccessed = null;
        }
        component.freeIfNecessary();
        removeComp(i2);
        if (component.length() > 0) {
            updateComponentOffsets(i2);
        }
        return this;
    }

    public CompositeByteBuf removeComponents(int i2, int i3) {
        checkComponentIndex(i2, i3);
        if (i3 == 0) {
            return this;
        }
        int i4 = i3 + i2;
        boolean z = false;
        for (int i5 = i2; i5 < i4; i5++) {
            Component component = this.components[i5];
            if (component.length() > 0) {
                z = true;
            }
            if (this.lastAccessed == component) {
                this.lastAccessed = null;
            }
            component.freeIfNecessary();
        }
        removeCompRange(i2, i4);
        if (z) {
            updateComponentOffsets(i2);
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf resetReaderIndex() {
        super.resetReaderIndex();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf resetWriterIndex() {
        super.resetWriterIndex();
        return this;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf retain() {
        super.retain();
        return this;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf retain(int i2) {
        super.retain(i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBoolean(int i2, boolean z) {
        return setByte(i2, z ? 1 : 0);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setByte(int i2, int i3) {
        Component findComponent = findComponent(i2);
        findComponent.buf.setByte(findComponent.idx(i2), i3);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c A[EDGE_INSN: B:12:0x003c->B:13:0x003c BREAK  A[LOOP:0: B:7:0x0011->B:14:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[LOOP:0: B:7:0x0011->B:14:?, LOOP_END, SYNTHETIC] */
    @Override // io.netty.buffer.ByteBuf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int setBytes(int r6, java.io.InputStream r7, int r8) {
        /*
            r5 = this;
            r5.checkIndex(r6, r8)
            if (r8 != 0) goto Lc
            byte[] r6 = io.netty.util.internal.EmptyArrays.EMPTY_BYTES
            int r6 = r7.read(r6)
            return r6
        Lc:
            int r0 = r5.toComponentIndex0(r6)
            r1 = 0
        L11:
            io.netty.buffer.CompositeByteBuf$Component[] r2 = r5.components
            r2 = r2[r0]
            int r3 = r2.endOffset
            int r3 = r3 - r6
            int r3 = java.lang.Math.min(r8, r3)
            if (r3 != 0) goto L21
        L1e:
            int r0 = r0 + 1
            goto L3a
        L21:
            io.netty.buffer.ByteBuf r4 = r2.buf
            int r2 = r2.idx(r6)
            int r2 = r4.setBytes(r2, r7, r3)
            if (r2 >= 0) goto L31
            if (r1 != 0) goto L3c
            r6 = -1
            return r6
        L31:
            if (r2 != r3) goto L37
            int r6 = r6 + r3
            int r8 = r8 - r3
            int r1 = r1 + r3
            goto L1e
        L37:
            int r6 = r6 + r2
            int r8 = r8 - r2
            int r1 = r1 + r2
        L3a:
            if (r8 > 0) goto L11
        L3c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.setBytes(int, java.io.InputStream, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044 A[EDGE_INSN: B:12:0x0044->B:13:0x0044 BREAK  A[LOOP:0: B:7:0x0011->B:14:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[LOOP:0: B:7:0x0011->B:14:?, LOOP_END, SYNTHETIC] */
    @Override // io.netty.buffer.ByteBuf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int setBytes(int r11, java.nio.channels.FileChannel r12, long r13, int r15) {
        /*
            r10 = this;
            r10.checkIndex(r11, r15)
            if (r15 != 0) goto Lc
            java.nio.ByteBuffer r11 = io.netty.buffer.CompositeByteBuf.EMPTY_NIO_BUFFER
            int r11 = r12.read(r11, r13)
            return r11
        Lc:
            int r0 = r10.toComponentIndex0(r11)
            r1 = 0
        L11:
            io.netty.buffer.CompositeByteBuf$Component[] r2 = r10.components
            r2 = r2[r0]
            int r3 = r2.endOffset
            int r3 = r3 - r11
            int r3 = java.lang.Math.min(r15, r3)
            if (r3 != 0) goto L21
        L1e:
            int r0 = r0 + 1
            goto L42
        L21:
            io.netty.buffer.ByteBuf r4 = r2.buf
            int r5 = r2.idx(r11)
            long r6 = (long) r1
            long r7 = r13 + r6
            r6 = r12
            r9 = r3
            int r2 = r4.setBytes(r5, r6, r7, r9)
            if (r2 != 0) goto L33
            goto L44
        L33:
            if (r2 >= 0) goto L39
            if (r1 != 0) goto L44
            r11 = -1
            return r11
        L39:
            if (r2 != r3) goto L3f
            int r11 = r11 + r3
            int r15 = r15 - r3
            int r1 = r1 + r3
            goto L1e
        L3f:
            int r11 = r11 + r2
            int r15 = r15 - r2
            int r1 = r1 + r2
        L42:
            if (r15 > 0) goto L11
        L44:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.setBytes(int, java.nio.channels.FileChannel, long, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f A[EDGE_INSN: B:12:0x003f->B:13:0x003f BREAK  A[LOOP:0: B:7:0x0011->B:14:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[LOOP:0: B:7:0x0011->B:14:?, LOOP_END, SYNTHETIC] */
    @Override // io.netty.buffer.ByteBuf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int setBytes(int r6, java.nio.channels.ScatteringByteChannel r7, int r8) {
        /*
            r5 = this;
            r5.checkIndex(r6, r8)
            if (r8 != 0) goto Lc
            java.nio.ByteBuffer r6 = io.netty.buffer.CompositeByteBuf.EMPTY_NIO_BUFFER
            int r6 = r7.read(r6)
            return r6
        Lc:
            int r0 = r5.toComponentIndex0(r6)
            r1 = 0
        L11:
            io.netty.buffer.CompositeByteBuf$Component[] r2 = r5.components
            r2 = r2[r0]
            int r3 = r2.endOffset
            int r3 = r3 - r6
            int r3 = java.lang.Math.min(r8, r3)
            if (r3 != 0) goto L21
        L1e:
            int r0 = r0 + 1
            goto L3d
        L21:
            io.netty.buffer.ByteBuf r4 = r2.buf
            int r2 = r2.idx(r6)
            int r2 = r4.setBytes(r2, r7, r3)
            if (r2 != 0) goto L2e
            goto L3f
        L2e:
            if (r2 >= 0) goto L34
            if (r1 != 0) goto L3f
            r6 = -1
            return r6
        L34:
            if (r2 != r3) goto L3a
            int r6 = r6 + r3
            int r8 = r8 - r3
            int r1 = r1 + r3
            goto L1e
        L3a:
            int r6 = r6 + r2
            int r8 = r8 - r2
            int r1 = r1 + r2
        L3d:
            if (r8 > 0) goto L11
        L3f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.buffer.CompositeByteBuf.setBytes(int, java.nio.channels.ScatteringByteChannel, int):int");
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i2, ByteBuf byteBuf) {
        super.setBytes(i2, byteBuf, byteBuf.readableBytes());
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i2, ByteBuf byteBuf, int i3) {
        super.setBytes(i2, byteBuf, i3);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i2, ByteBuf byteBuf, int i3, int i4) {
        checkSrcIndex(i2, i4, i3, byteBuf.capacity());
        if (i4 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i2);
        while (i4 > 0) {
            Component component = this.components[componentIndex0];
            int min = Math.min(i4, component.endOffset - i2);
            component.buf.setBytes(component.idx(i2), byteBuf, i3, min);
            i2 += min;
            i3 += min;
            i4 -= min;
            componentIndex0++;
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i2, ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int remaining = byteBuffer.remaining();
        checkIndex(i2, remaining);
        if (remaining == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i2);
        while (remaining > 0) {
            try {
                Component component = this.components[componentIndex0];
                int min = Math.min(remaining, component.endOffset - i2);
                byteBuffer.limit(byteBuffer.position() + min);
                component.buf.setBytes(component.idx(i2), byteBuffer);
                i2 += min;
                remaining -= min;
                componentIndex0++;
            } finally {
                byteBuffer.limit(limit);
            }
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i2, byte[] bArr) {
        return setBytes(i2, bArr, 0, bArr.length);
    }

    @Override // io.netty.buffer.ByteBuf
    public CompositeByteBuf setBytes(int i2, byte[] bArr, int i3, int i4) {
        checkSrcIndex(i2, i4, i3, bArr.length);
        if (i4 == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i2);
        while (i4 > 0) {
            Component component = this.components[componentIndex0];
            int min = Math.min(i4, component.endOffset - i2);
            component.buf.setBytes(component.idx(i2), bArr, i3, min);
            i2 += min;
            i3 += min;
            i4 -= min;
            componentIndex0++;
        }
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setChar(int i2, int i3) {
        return setShort(i2, i3);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setDouble(int i2, double d2) {
        return setLong(i2, Double.doubleToRawLongBits(d2));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setFloat(int i2, float f2) {
        return setInt(i2, Float.floatToRawIntBits(f2));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setIndex(int i2, int i3) {
        super.setIndex(i2, i3);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setInt(int i2, int i3) {
        super.setInt(i2, i3);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setLong(int i2, long j2) {
        super.setLong(i2, j2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setMedium(int i2, int i3) {
        super.setMedium(i2, i3);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setShort(int i2, int i3) {
        super.setShort(i2, i3);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf setZero(int i2, int i3) {
        super.setZero(i2, i3);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf skipBytes(int i2) {
        super.skipBytes(i2);
        return this;
    }

    public int toByteIndex(int i2) {
        checkComponentIndex(i2);
        return this.components[i2].offset;
    }

    public int toComponentIndex(int i2) {
        checkIndex(i2);
        return toComponentIndex(i2);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public String toString() {
        return super.toString().substring(0, r0.length() - 1) + ", components=" + this.componentCount + ')';
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf touch() {
        return this;
    }

    @Override // io.netty.buffer.AbstractReferenceCountedByteBuf, io.netty.buffer.ByteBuf, io.netty.util.ReferenceCounted
    public CompositeByteBuf touch(Object obj) {
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf unwrap() {
        return null;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBoolean(boolean z) {
        writeByte(z ? 1 : 0);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeByte(int i2) {
        ensureWritable0(1);
        int i3 = this.writerIndex;
        this.writerIndex = i3 + 1;
        _setByte(i3, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuf byteBuf) {
        super.writeBytes(byteBuf, byteBuf.readableBytes());
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuf byteBuf, int i2) {
        super.writeBytes(byteBuf, i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuf byteBuf, int i2, int i3) {
        super.writeBytes(byteBuf, i2, i3);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(ByteBuffer byteBuffer) {
        super.writeBytes(byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(byte[] bArr) {
        writeBytes(bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeBytes(byte[] bArr, int i2, int i3) {
        super.writeBytes(bArr, i2, i3);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeChar(int i2) {
        super.writeShort(i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeDouble(double d2) {
        super.writeLong(Double.doubleToRawLongBits(d2));
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeFloat(float f2) {
        super.writeInt(Float.floatToRawIntBits(f2));
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeInt(int i2) {
        super.writeInt(i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeLong(long j2) {
        super.writeLong(j2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeMedium(int i2) {
        super.writeMedium(i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeShort(int i2) {
        super.writeShort(i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writeZero(int i2) {
        super.writeZero(i2);
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public CompositeByteBuf writerIndex(int i2) {
        super.writerIndex(i2);
        return this;
    }
}
