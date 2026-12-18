package glide.r_.a.i.f;

import android.util.Log;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.PooledByteBufAllocator;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.timeout.IdleStateHandler;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

/* compiled from: NettyClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public final glide.r_.a.i.e.a a;
    public EventLoopGroup b;
    public glide.r_.a.i.f.b c;
    public final String d;
    public final int e;

    /* compiled from: NettyClient.java */
    /* renamed from: glide.r_.a.i.f.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class RunnableC0186a implements Runnable {

        /* compiled from: NettyClient.java */
        /* renamed from: glide.r_.a.i.f.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0187a extends ChannelInitializer<SocketChannel> {
            public C0187a() {
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void initChannel(SocketChannel socketChannel) {
                ChannelPipeline pipeline = socketChannel.pipeline();
                socketChannel.config().setOption(ChannelOption.SO_SNDBUF, 2097152);
                socketChannel.config().setOption(ChannelOption.SO_RCVBUF, 2097152);
                pipeline.addLast(new ChannelHandler[]{new c()});
                pipeline.addLast(new ChannelHandler[]{new IdleStateHandler(60L, 60L, 90L, TimeUnit.SECONDS)});
                pipeline.addLast(new ChannelHandler[]{a.this.c});
            }
        }

        /* compiled from: NettyClient.java */
        /* renamed from: glide.r_.a.i.f.a$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements ChannelFutureListener {

            /* compiled from: NettyClient.java */
            /* renamed from: glide.r_.a.i.f.a$a$b$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0188a extends TimerTask {
                public final /* synthetic */ int[] a;
                public final /* synthetic */ Timer[] b;

                public C0188a(int[] iArr, Timer[] timerArr) {
                    this.a = iArr;
                    this.b = timerArr;
                }

                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    a.this.f("005", "and");
                    int[] iArr = this.a;
                    iArr[0] = iArr[0] + 1;
                    if (iArr[0] == 5) {
                        this.b[0].cancel();
                        this.b[0] = null;
                    }
                }
            }

            public b() {
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void operationComplete(ChannelFuture channelFuture) {
                if (channelFuture.isSuccess()) {
                    Log.d("NETTY", "连接服务器成功");
                    Timer[] timerArr = {new Timer()};
                    timerArr[0].schedule(new C0188a(new int[]{0}, timerArr), 0L, 200L);
                }
            }
        }

        public RunnableC0186a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b = new NioEventLoopGroup();
            try {
                try {
                    Bootstrap bootstrap = new Bootstrap();
                    Bootstrap channel = bootstrap.group(a.this.b).channel(NioSocketChannel.class);
                    ChannelOption channelOption = ChannelOption.SO_REUSEADDR;
                    Boolean bool = Boolean.TRUE;
                    channel.option(channelOption, bool).option(ChannelOption.SO_BACKLOG, 1024).option(ChannelOption.SO_KEEPALIVE, bool).option(ChannelOption.TCP_NODELAY, bool).option(ChannelOption.ALLOCATOR, PooledByteBufAllocator.DEFAULT).handler(new C0187a());
                    Log.d("NETTY", "targetIp:" + a.this.d);
                    Log.d("NETTY", "targetport:" + a.this.e);
                    ChannelFuture connect = bootstrap.connect(a.this.d, a.this.e);
                    connect.addListener(new b());
                    connect.get();
                } catch (Exception e) {
                    Log.d("NETTY", "异常信息：" + e.getMessage());
                    if (a.this.a != null) {
                        a.this.a.b();
                    }
                    e.printStackTrace();
                }
            } finally {
                Log.d("NETTY", "finally：");
            }
        }
    }

    /* compiled from: NettyClient.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class b {
        public glide.r_.a.i.e.a a;
        public String b;
        public int c;

        public a a() {
            return new a(this, null);
        }

        public b b(glide.r_.a.i.e.a aVar) {
            this.a = aVar;
            return this;
        }

        public b c(String str) {
            this.b = str;
            return this;
        }

        public b d(int i) {
            this.c = i;
            return this;
        }
    }

    /* compiled from: NettyClient.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class c extends ChannelDuplexHandler {
        public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) {
            glide.w_.a.m.a.b("NETTY", "NettyClient_连接异常断开: " + channelHandlerContext.channel().remoteAddress());
            glide.w_.a.m.a.b("NETTY", "NettyClient_连接异常断开: " + th.getMessage());
            channelHandlerContext.close();
        }
    }

    public a(b bVar) {
        this.d = bVar.b;
        this.e = bVar.c;
        this.a = bVar.a;
        e();
    }

    public /* synthetic */ a(b bVar, RunnableC0186a runnableC0186a) {
        this(bVar);
    }

    public void d() {
        glide.r_.a.i.f.b bVar = this.c;
        if (bVar != null) {
            bVar.destroy();
        }
        EventLoopGroup eventLoopGroup = this.b;
        if (eventLoopGroup != null) {
            eventLoopGroup.shutdownGracefully();
        }
    }

    public final void e() {
        glide.r_.a.i.f.b bVar = new glide.r_.a.i.f.b();
        this.c = bVar;
        glide.r_.a.i.e.a aVar = this.a;
        if (aVar != null) {
            bVar.i(aVar);
        }
        glide.r_.a.i.c.a().a(new RunnableC0186a());
    }

    public void f(String str, Object obj) {
        glide.r_.a.i.f.b bVar = this.c;
        if (bVar == null) {
            return;
        }
        bVar.h(this.d, this.e, str, obj);
    }
}
