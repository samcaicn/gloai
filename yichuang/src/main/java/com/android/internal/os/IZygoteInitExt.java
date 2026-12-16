package com.android.internal.os;

import android.content.res.Resources;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IZygoteInitExt {
    default void hookPreloadResources(Resources resources, String tag) {
    }

    default void beginHookPreload() {
    }

    default void endHookPreload() {
    }

    default void beginHookGcAndFinalize(boolean enableLazyPreload) {
    }

    default void endHookGcAndFinalize(boolean enableLazyPreload) {
    }

    default void addBootEvent(String bootevent) {
    }

    default void hookStartSystemServer() {
    }

    default ZygoteServer createOcompZygote(String zygoteSocketName) {
        return null;
    }

    default boolean hookProfileSystemServer() {
        return false;
    }
}
