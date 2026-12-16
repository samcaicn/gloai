package android.net.connectivity.android.net;

import android.net.NetworkIdentity;
import android.util.proto.ProtoOutputStream;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public class NetworkIdentitySet extends HashSet<NetworkIdentity> {
    private static final int VERSION_ADD_DEFAULT_NETWORK = 5;
    private static final int VERSION_ADD_METERED = 4;
    private static final int VERSION_ADD_NETWORK_ID = 3;
    private static final int VERSION_ADD_OEM_MANAGED_NETWORK = 6;
    private static final int VERSION_ADD_ROAMING = 2;
    private static final int VERSION_ADD_SUB_ID = 7;
    private static final int VERSION_INIT = 1;

    public NetworkIdentitySet() {
    }

    public NetworkIdentitySet(Set<NetworkIdentity> ident) {
        super(ident);
    }

    public NetworkIdentitySet(DataInput in) throws IOException {
        String networkId;
        boolean roaming;
        boolean defaultNetwork;
        int oemNetCapabilities;
        int subId;
        int version = in.readInt();
        int size = in.readInt();
        int i = 0;
        while (i < size) {
            boolean metered = true;
            if (version <= 1) {
                in.readInt();
            }
            int type = in.readInt();
            int ratType = in.readInt();
            String subscriberId = readOptionalString(in);
            if (version >= 3) {
                networkId = readOptionalString(in);
            } else {
                networkId = null;
            }
            if (version >= 2) {
                roaming = in.readBoolean();
            } else {
                roaming = false;
            }
            if (version >= 4) {
                metered = in.readBoolean();
            } else if (type != 0) {
                metered = false;
            }
            if (version >= 5) {
                defaultNetwork = in.readBoolean();
            } else {
                defaultNetwork = true;
            }
            if (version >= 6) {
                oemNetCapabilities = in.readInt();
            } else {
                oemNetCapabilities = 0;
            }
            if (version >= 7) {
                subId = in.readInt();
            } else {
                subId = -1;
            }
            add(new NetworkIdentity(type, ratType, subscriberId, networkId, roaming, metered, defaultNetwork, oemNetCapabilities, subId));
            i++;
            version = version;
        }
    }

    public void writeToStream(DataOutput out) throws IOException {
        out.writeInt(7);
        out.writeInt(size());
        Iterator<NetworkIdentity> it = iterator();
        while (it.hasNext()) {
            NetworkIdentity ident = it.next();
            out.writeInt(ident.getType());
            out.writeInt(ident.getRatType());
            writeOptionalString(out, ident.getSubscriberId());
            writeOptionalString(out, ident.getWifiNetworkKey());
            out.writeBoolean(ident.isRoaming());
            out.writeBoolean(ident.isMetered());
            out.writeBoolean(ident.isDefaultNetwork());
            out.writeInt(ident.getOemManaged());
            out.writeInt(ident.getSubId());
        }
    }

    public boolean isAnyMemberMetered() {
        if (isEmpty()) {
            return false;
        }
        Iterator<NetworkIdentity> it = iterator();
        while (it.hasNext()) {
            NetworkIdentity ident = it.next();
            if (ident.isMetered()) {
                return true;
            }
        }
        return false;
    }

    public boolean isAnyMemberRoaming() {
        if (isEmpty()) {
            return false;
        }
        Iterator<NetworkIdentity> it = iterator();
        while (it.hasNext()) {
            NetworkIdentity ident = it.next();
            if (ident.isRoaming()) {
                return true;
            }
        }
        return false;
    }

    public boolean areAllMembersOnDefaultNetwork() {
        if (isEmpty()) {
            return true;
        }
        Iterator<NetworkIdentity> it = iterator();
        while (it.hasNext()) {
            NetworkIdentity ident = it.next();
            if (!ident.isDefaultNetwork()) {
                return false;
            }
        }
        return true;
    }

    private static void writeOptionalString(DataOutput out, String value) throws IOException {
        if (value != null) {
            out.writeByte(1);
            out.writeUTF(value);
        } else {
            out.writeByte(0);
        }
    }

    private static String readOptionalString(DataInput in) throws IOException {
        if (in.readByte() != 0) {
            return in.readUTF();
        }
        return null;
    }

    public static int compare(NetworkIdentitySet left, NetworkIdentitySet right) {
        Objects.requireNonNull(left);
        Objects.requireNonNull(right);
        if (left.isEmpty() && right.isEmpty()) {
            return 0;
        }
        if (left.isEmpty()) {
            return -1;
        }
        if (right.isEmpty()) {
            return 1;
        }
        NetworkIdentity leftIdent = left.iterator().next();
        NetworkIdentity rightIdent = right.iterator().next();
        return NetworkIdentity.compare(leftIdent, rightIdent);
    }

    public void dumpDebug(ProtoOutputStream proto, long tag) {
        long start = proto.start(tag);
        Iterator<NetworkIdentity> it = iterator();
        while (it.hasNext()) {
            NetworkIdentity ident = it.next();
            ident.dumpDebug(proto, 2246267895809L);
        }
        proto.end(start);
    }
}
