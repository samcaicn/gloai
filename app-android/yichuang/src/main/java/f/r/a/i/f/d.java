package f.r.a.i.f;

import android.text.TextUtils;
import com.luxin.yichuang.netty.udp.NettyMessage;
import f.w.a.m.f;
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

/* compiled from: NettyServiceHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d extends ChannelInboundHandlerAdapter {
    public f.r.a.i.e.a b;
    public f.r.a.i.e.b c;
    public Timer d;
    public Timer e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f362f;
    public volatile boolean h;
    public boolean j;
    public Timer k;
    public long l;
    public final List<ChannelHandlerContext> a = new ArrayList();
    public final Vector<ByteBuf> g = new Vector<>();
    public final List<byte[]> i = new ArrayList();

    /* compiled from: NettyServiceHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            f.w.a.m.a.b("NETTY", "NettyServiceHandler_netty 发送一条心跳消息到客户端");
            d.this.k("003", "心跳");
        }
    }

    /* compiled from: NettyServiceHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            d.this.h();
        }
    }

    /* compiled from: NettyServiceHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TimerTask {
        public c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (System.currentTimeMillis() - d.this.l < 14000) {
                d.this.n();
                return;
            }
            if (d.this.d != null) {
                d.this.d.cancel();
                d.this.d = null;
            }
            f.w.a.m.a.b("NETTY", "NettyServiceHandler_14秒没收到心跳关闭");
            d.this.j();
            if (d.this.b != null) {
                d.this.b.b();
                d.this.f362f = false;
            }
        }
    }

    public void channelActive(ChannelHandlerContext channelHandlerContext) {
        super.channelActive(channelHandlerContext);
        f.w.a.m.a.b("NETTY", "NettyServiceHandler_netty 启动");
        Timer timer = new Timer();
        this.e = timer;
        timer.schedule(new a(), 0L, 6000L);
        Timer timer2 = this.k;
        if (timer2 != null) {
            timer2.cancel();
            this.k = null;
        }
        Timer timer3 = new Timer();
        this.k = timer3;
        timer3.schedule(new b(), 0L, 5L);
        n();
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) {
        super.channelInactive(channelHandlerContext);
        f.w.a.m.a.b("NETTY", "NettyServiceHandler_channelInactive_连接关闭:");
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) {
        try {
            this.l = System.currentTimeMillis();
            if (!this.a.contains(channelHandlerContext)) {
                this.a.add(channelHandlerContext);
            }
            this.g.add((ByteBuf) obj);
        } catch (Exception e) {
            channelHandlerContext.fireExceptionCaught(e);
            f.w.a.m.a.b("NETTY", "NettyServiceHandler_channelRead_异常:" + e.getMessage());
        }
    }

    public void destroy() {
        f.w.a.m.a.b("NETTY", "destroy()");
        j();
        this.c = null;
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) {
        th.printStackTrace();
        channelHandlerContext.fireExceptionCaught(th);
        f.w.a.m.a.b("NETTY", "NettyServiceHandler_通道异常关闭:" + th.getMessage());
        j();
        f.r.a.i.e.a aVar = this.b;
        if (aVar != null) {
            aVar.e();
            this.f362f = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02ec A[Catch: Exception -> 0x0381, all -> 0x0389, TryCatch #2 {Exception -> 0x0381, blocks: (B:12:0x001d, B:20:0x002f, B:25:0x004f, B:28:0x0062, B:33:0x0081, B:35:0x00f6, B:37:0x00fb, B:39:0x00ff, B:42:0x0107, B:43:0x011f, B:45:0x0125, B:47:0x012e, B:49:0x0132, B:51:0x01ee, B:55:0x0141, B:57:0x0145, B:58:0x0188, B:60:0x01a0, B:61:0x01d4, B:63:0x01e4, B:66:0x01f3, B:70:0x0212, B:71:0x0250, B:77:0x0283, B:79:0x02ad, B:80:0x02ba, B:82:0x02c5, B:83:0x02ca, B:85:0x02d8, B:86:0x02df, B:88:0x02e3, B:89:0x0254, B:92:0x025e, B:95:0x0268, B:98:0x0272, B:101:0x02ec, B:103:0x02ef, B:105:0x02f3, B:113:0x008f, B:115:0x00a8, B:116:0x00db, B:118:0x00ea, B:120:0x02f8, B:124:0x0342, B:126:0x034a, B:127:0x034d, B:128:0x0369, B:130:0x0374, B:132:0x0378, B:135:0x0356, B:137:0x035e, B:138:0x0361), top: B:11:0x001d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0212 A[Catch: Exception -> 0x0381, all -> 0x0389, TRY_ENTER, TryCatch #2 {Exception -> 0x0381, blocks: (B:12:0x001d, B:20:0x002f, B:25:0x004f, B:28:0x0062, B:33:0x0081, B:35:0x00f6, B:37:0x00fb, B:39:0x00ff, B:42:0x0107, B:43:0x011f, B:45:0x0125, B:47:0x012e, B:49:0x0132, B:51:0x01ee, B:55:0x0141, B:57:0x0145, B:58:0x0188, B:60:0x01a0, B:61:0x01d4, B:63:0x01e4, B:66:0x01f3, B:70:0x0212, B:71:0x0250, B:77:0x0283, B:79:0x02ad, B:80:0x02ba, B:82:0x02c5, B:83:0x02ca, B:85:0x02d8, B:86:0x02df, B:88:0x02e3, B:89:0x0254, B:92:0x025e, B:95:0x0268, B:98:0x0272, B:101:0x02ec, B:103:0x02ef, B:105:0x02f3, B:113:0x008f, B:115:0x00a8, B:116:0x00db, B:118:0x00ea, B:120:0x02f8, B:124:0x0342, B:126:0x034a, B:127:0x034d, B:128:0x0369, B:130:0x0374, B:132:0x0378, B:135:0x0356, B:137:0x035e, B:138:0x0361), top: B:11:0x001d, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void h() {
        /*
            Method dump skipped, instructions count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.r.a.i.f.d.h():void");
    }

    public byte[] i(List<byte[]> list) {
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

    public void j() {
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
        Timer timer2 = this.e;
        if (timer2 != null) {
            timer2.cancel();
            this.e = null;
        }
        Timer timer3 = this.k;
        if (timer3 != null) {
            timer3.cancel();
            this.k = null;
        }
        this.f362f = false;
        this.h = false;
        this.g.clear();
        this.i.clear();
    }

    public void k(String str, Object obj) {
        if (TextUtils.equals(str, "004")) {
            this.f362f = false;
        }
        if (this.a.size() > 0) {
            for (ChannelHandlerContext channelHandlerContext : this.a) {
                NettyMessage nettyMessage = null;
                if (!(obj instanceof byte[]) && (obj instanceof String)) {
                    nettyMessage = new NettyMessage();
                    nettyMessage.setMsgtype(str);
                    nettyMessage.setMsgBody((String) obj);
                }
                if (channelHandlerContext != null && nettyMessage != null) {
                    byte[] bytes = f.a(nettyMessage).getBytes(StandardCharsets.UTF_8);
                    ByteBuf buffer = Unpooled.buffer(bytes.length + 8 + 4);
                    if (this.j) {
                        buffer.writeBytes(f.r.a.i.b.b(bytes.length));
                        buffer.writeBytes(f.r.a.i.b.a(5));
                    } else {
                        buffer.writeLong(bytes.length);
                        buffer.writeInt(5);
                    }
                    buffer.writeBytes(bytes);
                    boolean isActive = channelHandlerContext.channel().isActive();
                    if (isActive) {
                        channelHandlerContext.writeAndFlush(buffer);
                    } else {
                        f.w.a.m.a.b("aaay", "服务端状态有问题：isActive：" + isActive);
                    }
                }
            }
        }
    }

    public void l(f.r.a.i.e.a aVar) {
        this.b = aVar;
    }

    public void m(f.r.a.i.e.b bVar) {
        this.c = bVar;
    }

    public final void n() {
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
        Timer timer2 = new Timer();
        this.d = timer2;
        timer2.schedule(new c(), 14000L);
    }
}
