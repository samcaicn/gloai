package io.netty.handler.codec.json;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.TooLongFrameException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class JsonObjectDecoder extends ByteToMessageDecoder {
    private static final int ST_CORRUPTED = -1;
    private static final int ST_DECODING_ARRAY_STREAM = 2;
    private static final int ST_DECODING_NORMAL = 1;
    private static final int ST_INIT = 0;
    private int idx;
    private boolean insideString;
    private int lastReaderIndex;
    private final int maxObjectLength;
    private int openBraces;
    private int state;
    private final boolean streamArrayElements;

    public JsonObjectDecoder() {
        this(1048576);
    }

    private void decodeByte(byte b, ByteBuf byteBuf, int i2) {
        if ((b == 123 || b == 91) && !this.insideString) {
            this.openBraces++;
            return;
        }
        if ((b == 125 || b == 93) && !this.insideString) {
            this.openBraces--;
            return;
        }
        if (b == 34) {
            if (!this.insideString) {
                this.insideString = true;
                return;
            }
            int i3 = 0;
            for (int i4 = i2 - 1; i4 >= 0 && byteBuf.getByte(i4) == 92; i4--) {
                i3++;
            }
            if (i3 % 2 == 0) {
                this.insideString = false;
            }
        }
    }

    private void initDecoding(byte b) {
        this.openBraces = 1;
        if (b == 91 && this.streamArrayElements) {
            this.state = 2;
        } else {
            this.state = 1;
        }
    }

    private void reset() {
        this.insideString = false;
        this.state = 0;
        this.openBraces = 0;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        int i2;
        if (this.state == -1) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            return;
        }
        if (this.idx > byteBuf.readerIndex() && this.lastReaderIndex != byteBuf.readerIndex()) {
            this.idx = byteBuf.readerIndex() + (this.idx - this.lastReaderIndex);
        }
        int i3 = this.idx;
        int writerIndex = byteBuf.writerIndex();
        if (writerIndex <= this.maxObjectLength) {
            while (i3 < writerIndex) {
                byte b = byteBuf.getByte(i3);
                int i4 = this.state;
                if (i4 == 1) {
                    decodeByte(b, byteBuf, i3);
                    if (this.openBraces == 0) {
                        int i5 = i3 + 1;
                        ByteBuf extractObject = extractObject(channelHandlerContext, byteBuf, byteBuf.readerIndex(), i5 - byteBuf.readerIndex());
                        if (extractObject != null) {
                            list.add(extractObject);
                        }
                        byteBuf.readerIndex(i5);
                        reset();
                    }
                } else if (i4 == 2) {
                    decodeByte(b, byteBuf, i3);
                    if (!this.insideString && (((i2 = this.openBraces) == 1 && b == 44) || (i2 == 0 && b == 93))) {
                        for (int readerIndex = byteBuf.readerIndex(); Character.isWhitespace(byteBuf.getByte(readerIndex)); readerIndex++) {
                            byteBuf.skipBytes(1);
                        }
                        int i6 = i3 - 1;
                        while (i6 >= byteBuf.readerIndex() && Character.isWhitespace(byteBuf.getByte(i6))) {
                            i6--;
                        }
                        ByteBuf extractObject2 = extractObject(channelHandlerContext, byteBuf, byteBuf.readerIndex(), (i6 + 1) - byteBuf.readerIndex());
                        if (extractObject2 != null) {
                            list.add(extractObject2);
                        }
                        byteBuf.readerIndex(i3 + 1);
                        if (b == 93) {
                            reset();
                        }
                    }
                } else if (b != 123 && b != 91) {
                    if (Character.isWhitespace(b)) {
                        byteBuf.skipBytes(1);
                    } else {
                        this.state = -1;
                        throw new CorruptedFrameException("invalid JSON received at byte position " + i3 + ": " + ByteBufUtil.hexDump(byteBuf));
                    }
                } else {
                    initDecoding(b);
                    if (this.state == 2) {
                        byteBuf.skipBytes(1);
                    }
                }
                i3++;
            }
            if (byteBuf.readableBytes() == 0) {
                this.idx = 0;
            } else {
                this.idx = i3;
            }
            this.lastReaderIndex = byteBuf.readerIndex();
            return;
        }
        byteBuf.skipBytes(byteBuf.readableBytes());
        reset();
        throw new TooLongFrameException("object length exceeds " + this.maxObjectLength + ": " + writerIndex + " bytes discarded");
    }

    public ByteBuf extractObject(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, int i2, int i3) {
        return byteBuf.retainedSlice(i2, i3);
    }

    public JsonObjectDecoder(int i2) {
        this(i2, false);
    }

    public JsonObjectDecoder(boolean z) {
        this(1048576, z);
    }

    public JsonObjectDecoder(int i2, boolean z) {
        if (i2 >= 1) {
            this.maxObjectLength = i2;
            this.streamArrayElements = z;
            return;
        }
        throw new IllegalArgumentException("maxObjectLength must be a positive int");
    }
}
