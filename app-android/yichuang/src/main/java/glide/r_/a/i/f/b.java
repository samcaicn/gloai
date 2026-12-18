package glide.r_.a.i.f;

import android.text.TextUtils;
import com.luxin.yichuang.netty.udp.NettyMessage;
import glide.w_.a.m.f;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;

/* compiled from: NettyClientHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b extends ChannelInboundHandlerAdapter {
    public ChannelHandlerContext a;
    public glide.r_.a.i.e.a b;
    public Timer c;
    public volatile boolean d;
    public String e;

    /* renamed from: f, reason: collision with root package name */
    public int f361f;
    public volatile boolean h;
    public Timer j;
    public final Vector<ByteBuf> g = new Vector<>();
    public final List<byte[]> i = new ArrayList();

    /* compiled from: NettyClientHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            b.this.f();
        }
    }

    /* compiled from: NettyClientHandler.java */
    /* renamed from: glide.r_.a.i.f.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class C0189b extends TimerTask {
        public C0189b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (b.this.c != null) {
                b.this.c.cancel();
                b.this.c = null;
            }
            glide.w_.a.m.a.b("NETTY", "NettyClientHandler_14秒没收到心跳关闭");
            if (b.this.b != null) {
                b.this.b.b();
                b.this.d = false;
            }
        }
    }

    public void channelActive(ChannelHandlerContext channelHandlerContext) {
        super.channelActive(channelHandlerContext);
        this.a = channelHandlerContext;
        j();
        glide.w_.a.m.a.b("NETTY", "NettyClientHandler_netty 启动");
        Timer timer = this.j;
        if (timer != null) {
            timer.cancel();
            this.j = null;
        }
        Timer timer2 = new Timer();
        this.j = timer2;
        timer2.schedule(new a(), 0L, 5L);
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) {
        super.channelInactive(channelHandlerContext);
        glide.w_.a.m.a.b("NETTY", "NettyClientHandler_channelInactive_连接关闭:");
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) {
        try {
            j();
            this.g.add((ByteBuf) obj);
        } catch (Exception e) {
            channelHandlerContext.fireExceptionCaught(e);
            glide.w_.a.m.a.b("NETTY", "NettyClientHandler_channelRead_异常:" + e.getMessage());
        }
    }

    public void destroy() {
        glide.w_.a.m.a.b("NETTY", "NettyClientHandler_destroy()");
        Timer timer = this.c;
        if (timer != null) {
            timer.cancel();
            this.c = null;
        }
        Timer timer2 = this.j;
        if (timer2 != null) {
            timer2.cancel();
            this.j = null;
        }
        this.b = null;
        this.d = false;
        this.h = false;
        this.g.clear();
        this.i.clear();
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) {
        super.exceptionCaught(channelHandlerContext, th);
        glide.w_.a.m.a.b("NETTY", "NettyClientHandler_通道异常关闭:" + th.getMessage());
        glide.r_.a.i.e.a aVar = this.b;
        if (aVar != null) {
            aVar.b();
            this.d = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0102 A[Catch: Exception -> 0x02d9, all -> 0x02df, TRY_ENTER, TryCatch #0 {Exception -> 0x02d9, blocks: (B:12:0x001d, B:18:0x0028, B:23:0x0048, B:26:0x005b, B:31:0x007a, B:33:0x00ef, B:35:0x00f4, B:37:0x00f8, B:39:0x0102, B:40:0x011a, B:42:0x0120, B:44:0x0129, B:46:0x012d, B:49:0x01a1, B:51:0x013b, B:53:0x0155, B:54:0x0188, B:56:0x0197, B:63:0x01a6, B:67:0x01de, B:68:0x01e9, B:74:0x021c, B:76:0x0246, B:77:0x0253, B:78:0x0267, B:80:0x0272, B:81:0x027a, B:83:0x028d, B:84:0x028f, B:86:0x029b, B:87:0x029d, B:89:0x02a1, B:91:0x02a5, B:92:0x02ad, B:94:0x02b8, B:95:0x01ed, B:98:0x01f7, B:101:0x0201, B:104:0x020b, B:112:0x01d9, B:115:0x0088, B:117:0x00a1, B:118:0x00d4, B:120:0x00e3, B:122:0x02be), top: B:11:0x001d, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01de A[Catch: Exception -> 0x02d9, all -> 0x02df, TryCatch #0 {Exception -> 0x02d9, blocks: (B:12:0x001d, B:18:0x0028, B:23:0x0048, B:26:0x005b, B:31:0x007a, B:33:0x00ef, B:35:0x00f4, B:37:0x00f8, B:39:0x0102, B:40:0x011a, B:42:0x0120, B:44:0x0129, B:46:0x012d, B:49:0x01a1, B:51:0x013b, B:53:0x0155, B:54:0x0188, B:56:0x0197, B:63:0x01a6, B:67:0x01de, B:68:0x01e9, B:74:0x021c, B:76:0x0246, B:77:0x0253, B:78:0x0267, B:80:0x0272, B:81:0x027a, B:83:0x028d, B:84:0x028f, B:86:0x029b, B:87:0x029d, B:89:0x02a1, B:91:0x02a5, B:92:0x02ad, B:94:0x02b8, B:95:0x01ed, B:98:0x01f7, B:101:0x0201, B:104:0x020b, B:112:0x01d9, B:115:0x0088, B:117:0x00a1, B:118:0x00d4, B:120:0x00e3, B:122:0x02be), top: B:11:0x001d, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void f() {
        /*
            Method dump skipped, instructions count: 752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.r_.a.i.f.b_.f():void");
    }

    public byte[] g(List<byte[]> list) {
        Iterator<byte[]> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().length;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (byte[] bArr2 : list) {
            System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
            i2 += bArr2.length;
        }
        return bArr;
    }

    public synchronized void h(String str, int i, String str2, Object obj) {
        this.e = str;
        this.f361f = i;
        if (TextUtils.equals(str2, "004")) {
            this.d = false;
        }
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.a != null && TextUtils.equals(str2, "005")) {
            ByteBuf buffer = Unpooled.buffer(1);
            buffer.writeByte(1);
            boolean isActive = this.a.channel().isActive();
            if (!isActive) {
                glide.w_.a.m.a.b("aaay", "客户端状态有问题：isActive：" + isActive);
            } else if (!this.d) {
                glide.w_.a.m.a.b("NETTY", "发送_MES_TYPE_CONNECT_VERIFY_一个字节");
                this.a.writeAndFlush(buffer);
            }
            return;
        }
        if (glide.r_.a.i.a.g == 0) {
            return;
        }
        if (!TextUtils.equals(str2, "002") && !(obj instanceof byte[])) {
            if (obj instanceof String) {
                NettyMessage nettyMessage = new NettyMessage();
                nettyMessage.setMsgtype(str2);
                nettyMessage.setMsgBody((String) obj);
                if (this.a != null) {
                    byte[] bytes = glide.a(nettyMessage).getBytes(StandardCharsets.UTF_8);
                    if (TextUtils.equals(str2, "001")) {
                        glide.w_.a.m.a.b("NETTY", "摄像头参数发生变化消息_bytes.length：" + bytes.length);
                    }
                    ByteBuf buffer2 = Unpooled.buffer(bytes.length + 8 + 4);
                    int i2 = glide.r_.a.i.a.g;
                    if (i2 == 1) {
                        buffer2.writeBytes(glide.r_.a.i.b.b(bytes.length));
                        buffer2.writeBytes(glide.r_.a.i.b.a(5));
                    } else if (i2 == 2) {
                        buffer2.writeLong(bytes.length);
                        buffer2.writeInt(5);
                    }
                    buffer2.writeBytes(bytes);
                    boolean isActive2 = this.a.channel().isActive();
                    if (isActive2) {
                        this.a.writeAndFlush(buffer2);
                    } else {
                        glide.w_.a.m.a.b("aaay", "客户端状态有问题：isActive：" + isActive2);
                    }
                    glide.w_.a.m.a.b("NETTY", "客户端发送消息_msgType：" + nettyMessage.getMsgtype());
                    glide.w_.a.m.a.b("NETTY", "客户端发送消息_msgBody：" + nettyMessage.getMsgBody());
                }
            }
        }
        byte[] bArr = (byte[]) obj;
        if (this.a != null) {
            ByteBuf buffer3 = Unpooled.buffer(bArr.length + 8 + 4);
            int i3 = glide.r_.a.i.a.g;
            if (i3 == 1) {
                buffer3.writeBytes(glide.r_.a.i.b.b(bArr.length));
                buffer3.writeBytes(glide.r_.a.i.b.a(0));
            } else if (i3 == 2) {
                buffer3.writeLong(bArr.length);
                buffer3.writeInt(0);
            }
            buffer3.writeBytes(bArr);
            boolean isActive3 = this.a.channel().isActive();
            if (isActive3) {
                this.a.writeAndFlush(buffer3);
            } else {
                glide.w_.a.m.a.b("aaay", "客户端状态有问题：isActive：" + isActive3);
            }
        }
    }

    public void i(glide.r_.a.i.e.a aVar) {
        this.b = aVar;
    }

    public final void j() {
        Timer timer = this.c;
        if (timer != null) {
            timer.cancel();
            this.c = null;
        }
        Timer timer2 = new Timer();
        this.c = timer2;
        timer2.schedule(new C0189b(), 14000L);
    }
}
