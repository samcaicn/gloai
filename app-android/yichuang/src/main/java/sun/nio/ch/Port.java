package sun.nio.ch;

import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.channels.Channel;
import java.nio.channels.ShutdownChannelGroupException;
import java.nio.channels.spi.AsynchronousChannelProvider;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
abstract class Port extends AsynchronousChannelGroupImpl {
    protected final Map<Integer, PollableChannel> fdToChannel;
    protected final ReadWriteLock fdToChannelLock;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface PollableChannel extends Closeable {
        void onEvent(int i, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void startPoll(int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public Port(AsynchronousChannelProvider provider, ThreadPool pool) {
        super(provider, pool);
        this.fdToChannelLock = new ReentrantReadWriteLock();
        this.fdToChannel = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void register(int fd, PollableChannel ch) {
        this.fdToChannelLock.writeLock().lock();
        try {
            if (isShutdown()) {
                throw new ShutdownChannelGroupException();
            }
            this.fdToChannel.put(Integer.valueOf(fd), ch);
        } finally {
            this.fdToChannelLock.writeLock().unlock();
        }
    }

    protected void preUnregister(int fd) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void unregister(int fd) {
        boolean checkForShutdown = false;
        preUnregister(fd);
        this.fdToChannelLock.writeLock().lock();
        try {
            this.fdToChannel.remove(Integer.valueOf(fd));
            if (this.fdToChannel.isEmpty()) {
                checkForShutdown = true;
            }
            if (checkForShutdown && isShutdown()) {
                try {
                    shutdownNow();
                } catch (IOException e) {
                }
            }
        } finally {
            this.fdToChannelLock.writeLock().unlock();
        }
    }

    @Override // sun.nio.ch.AsynchronousChannelGroupImpl
    final boolean isEmpty() {
        this.fdToChannelLock.writeLock().lock();
        try {
            return this.fdToChannel.isEmpty();
        } finally {
            this.fdToChannelLock.writeLock().unlock();
        }
    }

    @Override // sun.nio.ch.AsynchronousChannelGroupImpl
    final Object attachForeignChannel(final Channel channel, FileDescriptor fd) {
        int fdVal = IOUtil.fdVal(fd);
        register(fdVal, new PollableChannel() { // from class: sun.nio.ch.Port.1
            @Override // sun.nio.ch.Port.PollableChannel
            public void onEvent(int events, boolean mayInvokeDirect) {
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                channel.close();
            }
        });
        return Integer.valueOf(fdVal);
    }

    @Override // sun.nio.ch.AsynchronousChannelGroupImpl
    final void detachForeignChannel(Object key) {
        unregister(((Integer) key).intValue());
    }

    @Override // sun.nio.ch.AsynchronousChannelGroupImpl
    final void closeAllChannels() {
        int count;
        PollableChannel[] channels = new PollableChannel[128];
        do {
            this.fdToChannelLock.writeLock().lock();
            count = 0;
            try {
                Iterator<Integer> it = this.fdToChannel.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Integer fd = it.next();
                    int count2 = count + 1;
                    try {
                        channels[count] = this.fdToChannel.get(fd);
                        if (count2 >= 128) {
                            count = count2;
                            break;
                        }
                        count = count2;
                    } catch (Throwable th) {
                        th = th;
                        this.fdToChannelLock.writeLock().unlock();
                        throw th;
                    }
                }
                this.fdToChannelLock.writeLock().unlock();
                for (int i = 0; i < count; i++) {
                    try {
                        channels[i].close();
                    } catch (IOException e) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } while (count > 0);
    }
}
