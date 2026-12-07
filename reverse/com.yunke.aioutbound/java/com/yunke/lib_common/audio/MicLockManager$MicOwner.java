package com.yunke.lib_common.audio;
public interface MicLockManager$MicOwner {

    public abstract String getOwnerId();

    public abstract void onForceReleased(String p0, String p1);
}
