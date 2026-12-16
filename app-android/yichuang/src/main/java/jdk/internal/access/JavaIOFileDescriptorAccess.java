package jdk.internal.access;

import java.io.FileDescriptor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface JavaIOFileDescriptorAccess {
    int get(FileDescriptor fileDescriptor);

    boolean getAppend(FileDescriptor fileDescriptor);

    long getHandle(FileDescriptor fileDescriptor);

    void set(FileDescriptor fileDescriptor, int i);

    void setHandle(FileDescriptor fileDescriptor, long j);
}
