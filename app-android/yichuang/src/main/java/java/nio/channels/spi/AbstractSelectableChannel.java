package java.nio.channels.spi;

import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.IllegalBlockingModeException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class AbstractSelectableChannel extends SelectableChannel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private volatile boolean nonBlocking;
    private final SelectorProvider provider;
    private SelectionKey[] keys = null;
    private int keyCount = 0;
    private final Object keyLock = new Object();
    private final Object regLock = new Object();

    protected abstract void implCloseSelectableChannel() throws IOException;

    protected abstract void implConfigureBlocking(boolean z) throws IOException;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractSelectableChannel(SelectorProvider provider) {
        this.provider = provider;
    }

    @Override // java.nio.channels.SelectableChannel
    public final SelectorProvider provider() {
        return this.provider;
    }

    private void addKey(SelectionKey k) {
        int i = 0;
        if (this.keys != null && this.keyCount < this.keys.length) {
            i = 0;
            while (i < this.keys.length && this.keys[i] != null) {
                i++;
            }
        } else if (this.keys == null) {
            this.keys = new SelectionKey[2];
        } else {
            int n = this.keys.length * 2;
            SelectionKey[] ks = new SelectionKey[n];
            for (int i2 = 0; i2 < this.keys.length; i2++) {
                ks[i2] = this.keys[i2];
            }
            this.keys = ks;
            i = this.keyCount;
        }
        this.keys[i] = k;
        this.keyCount++;
    }

    private SelectionKey findKey(Selector sel) {
        if (this.keys == null) {
            return null;
        }
        for (int i = 0; i < this.keys.length; i++) {
            if (this.keys[i] != null && this.keys[i].selector() == sel) {
                return this.keys[i];
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeKey(SelectionKey k) {
        synchronized (this.keyLock) {
            for (int i = 0; i < this.keys.length; i++) {
                if (this.keys[i] == k) {
                    this.keys[i] = null;
                    this.keyCount--;
                }
            }
            ((AbstractSelectionKey) k).invalidate();
        }
    }

    private boolean haveValidKeys() {
        synchronized (this.keyLock) {
            if (this.keyCount == 0) {
                return false;
            }
            for (int i = 0; i < this.keys.length; i++) {
                if (this.keys[i] != null && this.keys[i].isValid()) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // java.nio.channels.SelectableChannel
    public final boolean isRegistered() {
        boolean z;
        synchronized (this.keyLock) {
            z = this.keyCount != 0;
        }
        return z;
    }

    @Override // java.nio.channels.SelectableChannel
    public final SelectionKey keyFor(Selector sel) {
        SelectionKey findKey;
        synchronized (this.keyLock) {
            findKey = findKey(sel);
        }
        return findKey;
    }

    @Override // java.nio.channels.SelectableChannel
    public final SelectionKey register(Selector sel, int ops, Object att) throws ClosedChannelException {
        SelectionKey k;
        if (((~validOps()) & ops) != 0) {
            throw new IllegalArgumentException();
        }
        if (!isOpen()) {
            throw new ClosedChannelException();
        }
        synchronized (this.regLock) {
            if (isBlocking()) {
                throw new IllegalBlockingModeException();
            }
            synchronized (this.keyLock) {
                if (!isOpen()) {
                    throw new ClosedChannelException();
                }
                k = findKey(sel);
                if (k != null) {
                    k.attach(att);
                    k.interestOps(ops);
                } else {
                    k = ((AbstractSelector) sel).register(this, ops, att);
                    addKey(k);
                }
            }
        }
        return k;
    }

    @Override // java.nio.channels.spi.AbstractInterruptibleChannel
    protected final void implCloseChannel() throws IOException {
        implCloseSelectableChannel();
        SelectionKey[] copyOfKeys = null;
        synchronized (this.keyLock) {
            if (this.keys != null) {
                copyOfKeys = (SelectionKey[]) this.keys.clone();
            }
        }
        if (copyOfKeys != null) {
            for (SelectionKey k : copyOfKeys) {
                if (k != null) {
                    k.cancel();
                }
            }
        }
    }

    @Override // java.nio.channels.SelectableChannel
    public final boolean isBlocking() {
        return !this.nonBlocking;
    }

    @Override // java.nio.channels.SelectableChannel
    public final Object blockingLock() {
        return this.regLock;
    }

    @Override // java.nio.channels.SelectableChannel
    public final SelectableChannel configureBlocking(boolean block) throws IOException {
        synchronized (this.regLock) {
            if (!isOpen()) {
                throw new ClosedChannelException();
            }
            boolean z = true;
            boolean blocking = !this.nonBlocking;
            if (block != blocking) {
                if (block && haveValidKeys()) {
                    throw new IllegalBlockingModeException();
                }
                implConfigureBlocking(block);
                if (block) {
                    z = false;
                }
                this.nonBlocking = z;
            }
        }
        return this;
    }
}
