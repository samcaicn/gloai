package glide.r_.a.i.f;

import android.util.Log;
import io.netty.bootstrap.ServerBootstrap;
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
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.timeout.IdleStateHandler;
import java.util.concurrent.TimeUnit;

/* compiled from: NettyServer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {
    public final glide.r_.a.i.e.b a;
    public final glide.r_.a.i.e.a b;
    public EventLoopGroup c;
    public d d;
    public int e;

    /* compiled from: NettyServer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {

        /* compiled from: NettyServer.java */
        /* renamed from: glide.r_.a.i.f.c$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0190a extends ChannelInitializer<SocketChannel> {
            public C0190a() {
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void initChannel(SocketChannel socketChannel) {
                ChannelPipeline pipeline = socketChannel.pipeline();
                socketChannel.config().setOption(ChannelOption.SO_SNDBUF, 2097152);
                socketChannel.config().setOption(ChannelOption.SO_RCVBUF, 2097152);
                Log.d("aaav", "childHandler，");
                d dVar = c.this.d;
                if (dVar != null) {
                    dVar.j();
                    c.this.d = null;
                }
                c.this.d = new d();
                if (c.this.a != null) {
                    c cVar = c.this;
                    cVar.d.m(cVar.a);
                }
                if (c.this.b != null) {
                    c cVar2 = c.this;
                    cVar2.d.l(cVar2.b);
                }
                pipeline.addLast(new ChannelHandler[]{new C0191c()});
                pipeline.addLast(new ChannelHandler[]{new IdleStateHandler(60L, 60L, 90L, TimeUnit.SECONDS)});
                pipeline.addLast(new ChannelHandler[]{c.this.d});
            }
        }

        /* compiled from: NettyServer.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements ChannelFutureListener {
            public b() {
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void operationComplete(ChannelFuture channelFuture) {
                if (channelFuture.isSuccess()) {
                    Log.d("NETTY", "启动Netty服务成功，端口号：" + c.this.e);
                }
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.c = new NioEventLoopGroup();
            NioEventLoopGroup nioEventLoopGroup = new NioEventLoopGroup();
            try {
                try {
                    ServerBootstrap serverBootstrap = new ServerBootstrap();
                    ServerBootstrap channel = serverBootstrap.group(c.this.c, nioEventLoopGroup).channel(NioServerSocketChannel.class);
                    ChannelOption channelOption = ChannelOption.SO_REUSEADDR;
                    Boolean bool = Boolean.TRUE;
                    channel.option(channelOption, bool).option(ChannelOption.SO_BACKLOG, 1024).option(ChannelOption.SO_KEEPALIVE, bool).option(ChannelOption.TCP_NODELAY, bool).option(ChannelOption.ALLOCATOR, PooledByteBufAllocator.DEFAULT).childHandler(new C0190a());
                    ChannelFuture sync = serverBootstrap.bind(c.this.e).sync();
                    sync.channel().closeFuture().sync();
                    sync.addListener(new b());
                } catch (Exception e) {
                    Log.d("NETTY", "异常信息：" + e.getMessage());
                    e.printStackTrace();
                }
            } finally {
                Log.d("NETTY", "finally：");
            }
        }
    }

    /* compiled from: NettyServer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class b {
        public glide.r_.a.i.e.b a;
        public glide.r_.a.i.e.a b;
        public int c;

        public c a() {
            return new c(this, null);
        }

        public b b(glide.r_.a.i.e.a aVar) {
            this.b = aVar;
            return this;
        }

        public b c(glide.r_.a.i.e.b bVar) {
            this.a = bVar;
            return this;
        }

        public b d(int i) {
            this.c = i;
            return this;
        }
    }

    /* compiled from: NettyServer.java */
    /* renamed from: glide.r_.a.i.f.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class C0191c extends ChannelDuplexHandler {
        public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) {
            glide.w_.a.m.a.b("NETTY", "NettyServer_连接异常断开: " + channelHandlerContext.channel().remoteAddress());
            glide.w_.a.m.a.b("NETTY", "NettyServer_连接异常断开: " + th.getMessage());
            channelHandlerContext.close();
        }
    }

    public c(b bVar) {
        this.e = bVar.c;
        this.a = bVar.a;
        this.b = bVar.b;
        d();
    }

    public /* synthetic */ c(b bVar, a aVar) {
        this(bVar);
    }

    public void c() {
        d dVar = this.d;
        if (dVar != null) {
            dVar.destroy();
        }
        EventLoopGroup eventLoopGroup = this.c;
        if (eventLoopGroup != null) {
            eventLoopGroup.shutdownGracefully();
        }
    }

    public final void d() {
        glide.r_.a.i.c.a().a(new a());
    }

    public void e(String str, Object obj) {
        d dVar = this.d;
        if (dVar == null) {
            return;
        }
        dVar.k(str, obj);
    }
}
