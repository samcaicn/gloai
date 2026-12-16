package android.media;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public final class Session2CommandGroup implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<Session2CommandGroup> CREATOR = new Parcelable.Creator<Session2CommandGroup>() { // from class: android.media.Session2CommandGroup.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Session2CommandGroup createFromParcel(Parcel parcel) {
            return new Session2CommandGroup(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Session2CommandGroup[] newArray(int i) {
            return new Session2CommandGroup[i];
        }
    };
    private static final String TAG = "Session2CommandGroup";
    Set<Session2Command> mCommands;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    Session2CommandGroup(@Nullable Collection<Session2Command> collection) {
        HashSet hashSet = new HashSet();
        this.mCommands = hashSet;
        if (collection != null) {
            hashSet.addAll(collection);
        }
    }

    Session2CommandGroup(Parcel parcel) {
        this.mCommands = new HashSet();
        Parcelable[] readParcelableArray = parcel.readParcelableArray(Session2Command.class.getClassLoader());
        if (readParcelableArray != null) {
            for (Parcelable parcelable : readParcelableArray) {
                this.mCommands.add((Session2Command) parcelable);
            }
        }
    }

    public boolean hasCommand(@NonNull Session2Command session2Command) {
        if (session2Command == null) {
            throw new IllegalArgumentException("command shouldn't be null");
        }
        return this.mCommands.contains(session2Command);
    }

    public boolean hasCommand(int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Use hasCommand(Command) for custom command");
        }
        Iterator<Session2Command> it = this.mCommands.iterator();
        while (it.hasNext()) {
            if (it.next().getCommandCode() == i) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public Set<Session2Command> getCommands() {
        return new HashSet(this.mCommands);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        if (parcel == null) {
            throw new IllegalArgumentException("parcel shouldn't be null");
        }
        parcel.writeParcelableArray((Session2Command[]) this.mCommands.toArray(new Session2Command[0]), 0);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class Builder {
        private Set<Session2Command> mCommands;

        public Builder() {
            this.mCommands = new HashSet();
        }

        public Builder(@NonNull Session2CommandGroup session2CommandGroup) {
            if (session2CommandGroup == null) {
                throw new IllegalArgumentException("command group shouldn't be null");
            }
            this.mCommands = session2CommandGroup.getCommands();
        }

        @NonNull
        public Builder addCommand(@NonNull Session2Command session2Command) {
            if (session2Command == null) {
                throw new IllegalArgumentException("command shouldn't be null");
            }
            this.mCommands.add(session2Command);
            return this;
        }

        @NonNull
        public Builder removeCommand(@NonNull Session2Command session2Command) {
            if (session2Command == null) {
                throw new IllegalArgumentException("command shouldn't be null");
            }
            this.mCommands.remove(session2Command);
            return this;
        }

        @NonNull
        public Session2CommandGroup build() {
            return new Session2CommandGroup(this.mCommands);
        }
    }
}
