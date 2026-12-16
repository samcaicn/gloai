package com.ss.mediakit.medialoader;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AVMDLCopyOperation {
    public String mCustomDir;
    String mDestPath;
    String mFileKey;
    public final AVMDLCopyOperationListener mListener;
    boolean mWaitIfCaching;

    public AVMDLCopyOperation(String str, String str2, AVMDLCopyOperationListener aVMDLCopyOperationListener) {
        AVMDLCopyOperationListener aVMDLCopyOperationListener2 = (AVMDLCopyOperationListener) ZeusTransformUtils.wrapperContextForParams(aVMDLCopyOperationListener, AVMDLCopyOperationListener.class, "com.byted.broadcast.lite");
        this.mFileKey = str;
        this.mDestPath = str2;
        this.mListener = aVMDLCopyOperationListener2;
        this.mCustomDir = null;
        this.mWaitIfCaching = false;
    }

    public AVMDLCopyOperation(String str, String str2, boolean z, AVMDLCopyOperationListener aVMDLCopyOperationListener) {
        AVMDLCopyOperationListener aVMDLCopyOperationListener2 = (AVMDLCopyOperationListener) ZeusTransformUtils.wrapperContextForParams(aVMDLCopyOperationListener, AVMDLCopyOperationListener.class, "com.byted.broadcast.lite");
        this.mFileKey = str;
        this.mDestPath = str2;
        this.mListener = aVMDLCopyOperationListener2;
        this.mCustomDir = null;
        this.mWaitIfCaching = z;
    }
}
