package sun.nio.ch;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.nio.channels.MembershipKey;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class MembershipRegistry {
    private Map<InetAddress, List<MembershipKeyImpl>> groups;

    /* JADX INFO: Access modifiers changed from: package-private */
    @FunctionalInterface
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface ThrowingConsumer<T, X extends Throwable> {
        void accept(T t) throws Throwable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MembershipKey checkMembership(InetAddress group, NetworkInterface interf, InetAddress source) {
        List<MembershipKeyImpl> keys;
        if (this.groups != null && (keys = this.groups.get(group)) != null) {
            for (MembershipKeyImpl key : keys) {
                if (key.networkInterface().equals(interf)) {
                    if (source == null) {
                        if (key.sourceAddress() == null) {
                            return key;
                        }
                        throw new IllegalStateException("Already a member to receive all packets");
                    }
                    if (key.sourceAddress() == null) {
                        throw new IllegalStateException("Already have source-specific membership");
                    }
                    if (source.equals(key.sourceAddress())) {
                        return key;
                    }
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void add(MembershipKeyImpl key) {
        List<MembershipKeyImpl> keys;
        InetAddress group = key.group();
        if (this.groups == null) {
            this.groups = new HashMap();
            keys = null;
        } else {
            keys = this.groups.get(group);
        }
        if (keys == null) {
            keys = new LinkedList();
            this.groups.put(group, keys);
        }
        keys.add(key);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void remove(MembershipKeyImpl key) {
        InetAddress group = key.group();
        List<MembershipKeyImpl> keys = this.groups.get(group);
        if (keys != null) {
            Iterator<MembershipKeyImpl> i = keys.iterator();
            while (true) {
                if (!i.hasNext()) {
                    break;
                } else if (i.next() == key) {
                    i.remove();
                    break;
                }
            }
            if (keys.isEmpty()) {
                this.groups.remove(group);
            }
        }
    }

    <X extends Throwable> void forEach(ThrowingConsumer<MembershipKeyImpl, X> action) throws Throwable {
        if (this.groups != null) {
            for (List<MembershipKeyImpl> keys : this.groups.values()) {
                for (MembershipKeyImpl key : keys) {
                    action.accept(key);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void invalidateAll() {
        forEach(new ThrowingConsumer() { // from class: sun.nio.ch.MembershipRegistry$$ExternalSyntheticLambda0
            @Override // sun.nio.ch.MembershipRegistry.ThrowingConsumer
            public final void accept(Object obj) {
                ((MembershipKeyImpl) obj).invalidate();
            }
        });
    }
}
